package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/j2
public class j2 {

    private static int F; // I
    private static int N; // I
    private NL i; // La/NL;
    private au b; // La/au;
    private jB T; // La/jB;
    private wg E; // La/wg;
    private static long a; // J
    private static long[] c; // [J
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map e; // Ljava/util/Map;
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] g; // [Ljava/lang/String;

    public j2(NL arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3b5bf020  (([Ljava/lang/Object;)Z)
    // lift confidence: low
     boolean h(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, CallObjectMethodA x1, CallStaticBooleanMethodA x1, CallStaticObjectMethodA x12, ExceptionCheck x202, ExceptionClear x30, ExceptionOccurred x65, GetArrayLength x6, GetObjectArrayElement x6, GetStaticLongField x1, GetStaticObjectField x34, IsInstanceOf x36, NewGlobalRef x15, NewObjectArray x66, NewStringUTF x30, SetObjectArrayElement x222, Throw x7, ThrowNew x13
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

     boolean J(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef3b5cad30  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean x(Object[] arg0) {
            byte v10;
            long v25;
            long v27;
            long v32;
            long v33;
            long v37;
            long v39;
            long v44;
            long v45;
            long v49;
            long v52;
            long v54;
            long v61;
            long v66;
            long v72;
            long v75;
            long v77;
            long v83;
            long v85;
            long v87;
            long v93;
            long v98;
            long v101;
            long v107;
            long v111;
            long v113;
            long v117;
            long v119;
            long v120;
            long v126;
            long v127;
            long v131;
            long v133;
            long v135;
            long v136;
            long v139;
            long v142;
            long v144;
            long v150;
            long v152;
            long v159;
            long v162;
            long v164;
            long v170;
            long v172;
            long v178;
            long v179;
            long v183;
            long v192;
            long v193;
            long v194;
            long v195;
            long v197;
            long v199;
            long v206;
            long v211;
            long v220;
            long v222;
            long v228;
            long v230;
            long v233;
            long v234;
            long v238;
            long v240;
            long v242;
            long v243;
            long v250;
            long v252;
            long v258;
            long v261;
            long v267;
            long v269;
            long v275;
            long v277;
            long v283;
            long v284;
            long v288;
            long v291;
            long v293;
            long v296;
            long v300;
            long v308;
            long v314;
            long v319;
            long v321;
            long v327;
            long v329;
            long v335;
            long v336;
            long v337;
            long v341;
            long v343;
            long v345;
            long v346;
            long v349;
            long v350;
            long v352;
            long v354;
            long v359;
            long v360;
            long v364;
            long v365;
            long v369;
            long v371;
            long v378;
            long v383;
            long v392;
            long v394;
            long v400;
            long v402;
            long v409;
            long v415;
            long v420;
            long v423;
            long v425;
            long v431;
            long v435;
            long v437;
            long v444;
            long v449;
            long v458;
            long v460;
            long v466;
            long v468;
            long v473;
            long v474;
            long v478;
            long v488;
            long v494;
            Object[] v495 = new Object[5];
            long v496;
            long v497;
            long v500;

        if (arg0 == 0) {
            // goto LABEL_321;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_322;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // label LABEL_51:
            // goto LABEL_322;
        }
        if (arg0[1] == 0) {
            // goto LABEL_321;
        }
        if (arg0 == 0) {
            // goto LABEL_321;
        }
        if ((((int)3) >= arg0.length) || (((int)3) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[3] instanceof wX) == 0) {
            // goto LABEL_52;
        }
        if (arg0 == 0) {
            // goto LABEL_321;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof bf) == 0) {
            // goto LABEL_52;
        }
        if (arg0 == 0) {
            // goto LABEL_321;
        }
        if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[2] instanceof tt) == 0) {
            // label LABEL_52:
            // goto LABEL_51;
        }
        v25 = j2.a ^ (*(arg0 + 1));
        if (((int)(NativeSupport.raw(33394, v494))) == 0) {
            v52 = Object.lookup();
            return false;
            v54 = new Class[3];
            v54[0] = MethodHandles.Lookup.class;
            v54[1] = String.class;
            v54[2] = MethodType.class;
            v61 = MethodType.methodType();
            v497 = v52.findStatic();
            return false;
            v66 = new Class[2];
            v72 = GetStaticObjectField(Long.class);
            v66[0] = v72;
            v66[1] = Long.TYPE;
            v75 = MethodType.methodType();
            v77 = new Object[3];
            v77[0] = v52;
            v77[1] = "\u00c6";
            v77[2] = v75;
            v494 = InternalUtil.invokeMethodHandle();
            v494 = InternalUtil.spreadOf();
            v83 = NewGlobalRef(v494);
            v494 = sub_46EF4360ED20(a1, 33394, v83);
        }
        v27 = new Object[2];
        v32 = Long.valueOf();
        v27[0] = v32;
        v33 = Long.valueOf();
        v27[1] = v33;
        v37 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(33395, v494))) != 0) {
            // label LABEL_39:
            v39 = new Object[4];
            v39[0] = arg0[2];
            v39[1] = *(arg0 + 1);
            v44 = Long.valueOf();
            v39[2] = v44;
            v45 = Long.valueOf();
            v39[3] = v45;
            v49 = InternalUtil.invokeSpread();
            if ((v37 | v49) == 0) {
                return false;
            }
            if (((int)(NativeSupport.raw(33398, v494))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_301;
                }
                if (lookup == 0) {
                    // goto LABEL_301;
                }
                v345 = Object.lookup();
                // goto LABEL_301;
                v135 = env;
                if (Class.class == 0) {
                    // goto LABEL_380;
                }
                v402 = NativeSupport.raw(a1, 3, Class.class, 0);
                v135 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_380;
                }
                NativeSupport.raw(a1, v402, 0, MethodHandles.Lookup.class);
                v135 = env;
                if (String.class == 0) {
                    // goto LABEL_380;
                }
                NativeSupport.raw(a1, v402, 1, String.class);
                v135 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_380;
                }
                NativeSupport.raw(a1, v402, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_301;
                }
                v409 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_301;
                }
                if (j2.class == 0) {
                    // goto LABEL_301;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_301;
                }
                v144 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_381;
                }
                v488 = NativeSupport.raw(a1, aBxes);
                v497 = v345.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_301;
                }
                if (CNM.class == 0) {
                    // goto LABEL_301;
                }
                v135 = env;
                if (Class.class == 0) {
                    // goto LABEL_380;
                }
                v415 = NativeSupport.raw(a1, 2, Class.class, 0, v488, v409, MethodHandles.Lookup.class);
                if (Long.class == 0) {
                    // goto LABEL_301;
                }
                v150 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_383;
                }
                v420 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v415[0] = v420;
                v415[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_301;
                }
                v423 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_301;
                }
                v135 = env;
                if (Object.class == 0) {
                    // goto LABEL_380;
                }
                v425 = NativeSupport.raw(a1, 3, Object.class, 0, v415);
                v425[0] = v345;
                v425[1] = "\u00cc";
                v425[2] = v423;
                if (InternalUtil.class == 0) {
                    // goto LABEL_301;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_301;
                }
                v494 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_301;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_301;
                }
                v494 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_301;
                }
                v431 = NewGlobalRef(v494);
                v494 = sub_46EF4360ED20(a1, 33398, v431);
            }
            v119 = env;
            if (Object.class == 0) {
                // goto LABEL_306;
            }
            v120 = NativeSupport.raw(a1, 2, Object.class, 0, v39);
            if (Long.class == 0) {
                // goto LABEL_305;
            }
            if (Long.class == 0) {
                // goto LABEL_305;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_305;
            }
            v126 = Long.valueOf();
            v120[0] = v126;
            if (NativeSupport.hasException()) {
                // goto LABEL_301;
            }
            v127 = Long.valueOf();
            v120[1] = v127;
            if (NativeSupport.hasException()) {
                // goto LABEL_301;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_305;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_305;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_305;
            }
            v131 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_301;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_301;
            }
            if (((int)(NativeSupport.raw(33400, v494))) != 0) {
                // label LABEL_148:
                v119 = env;
                v172 = NativeSupport.raw(a1, 4, Object.class, 0, v120);
                v172[0] = v49;
                v172[1] = v131;
                v178 = Long.valueOf();
                v172[2] = v178;
                if (NativeSupport.hasException()) {
                    // goto LABEL_301;
                }
                v179 = Long.valueOf();
                v172[3] = v179;
                if (NativeSupport.hasException()) {
                    // goto LABEL_301;
                }
                v183 = InternalUtil.invokeSpread();
                if (v37 != 0) {
                    return false;
                }
                if (((int)((int)(v183.booleanValue()))) == 0) {
                    return false;
                }
                return false;
                v496 = 2;
                if (arg0[2] != 0) {
                    arg0[2][0] = /*value unresolved*/ null;
                    v192 = env;
                    v193 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] v25 ^ 0x6E05E5E09EE3[0] = /*value unresolved*/ null;
                    v194 = *(arg0 + 1);
                    v195 = *(arg0 + 1);
                    if ((*(arg0 + 1)) == 0) {
                        // goto LABEL_323;
                    }
                    v195[0] = /*value unresolved*/ null;
                    if (((int)(NativeSupport.raw(33402, v494))) == 0) {
                        v197 = Object.lookup();
                        return false;
                        v199 = new Class[3];
                        v199[0] = MethodHandles.Lookup.class;
                        v199[1] = String.class;
                        v199[2] = MethodType.class;
                        v206 = MethodType.methodType();
                        return false;
                        v497 = v197.findStatic();
                        return false;
                        v211 = new Class[3];
                        v211[0] = Object.class;
                        v211[1] = Long.TYPE;
                        v211[2] = Long.TYPE;
                        v220 = MethodType.methodType();
                        v222 = new Object[3];
                        v222[0] = v197;
                        v222[1] = "\u00c6";
                        v222[2] = v220;
                        v494 = InternalUtil.invokeMethodHandle();
                        v494 = InternalUtil.spreadOf();
                        v228 = NewGlobalRef(v494);
                        v494 = sub_46EF4360ED20(a1, 33402, v228);
                    }
                    v230 = new Object[3];
                    v230[0] = *(arg0 + 1);
                    v233 = Long.valueOf();
                    v230[1] = v233;
                    v234 = Long.valueOf();
                    v230[2] = v234;
                    v238 = InternalUtil.invokeSpread();
                    return false;
                    if (((int)(NativeSupport.raw(33405, v494))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_297;
                        }
                        if (lookup == 0) {
                            // goto LABEL_297;
                        }
                        v240 = Object.lookup();
                        // goto LABEL_297;
                        v242 = env;
                        if (Class.class == 0) {
                            // goto LABEL_382;
                        }
                        v243 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v242 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_382;
                        }
                        NativeSupport.raw(a1, v243, 0, MethodHandles.Lookup.class);
                        v242 = env;
                        if (String.class == 0) {
                            // goto LABEL_382;
                        }
                        NativeSupport.raw(a1, v243, 1, String.class);
                        v242 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_382;
                        }
                        NativeSupport.raw(a1, v243, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_297;
                        }
                        v250 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_297;
                        }
                        // goto LABEL_297;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_297;
                        }
                        v252 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_384;
                        }
                        NativeSupport.raw(a1, aBxes);
                        v240.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_297;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_297;
                        }
                        v258 = env;
                        if (Long.TYPE == 0) {
                            // label LABEL_388:
                            v343 = NativeSupport.raw(a1);
                            // label LABEL_389:
                            v349 = env;
                            if ((NativeSupport.raw(a1, v343, Pl.class)) != 0) {
                                if (((int)(NativeSupport.raw(33407, v494))) == 0) {
                                    v435 = Object.lookup();
                                    return false;
                                    v437 = new Class[3];
                                    v437[0] = MethodHandles.Lookup.class;
                                    v437[1] = String.class;
                                    v437[2] = MethodType.class;
                                    v444 = MethodType.methodType();
                                    return false;
                                    v435.findStatic();
                                    return false;
                                    v449 = new Class[3];
                                    v449[0] = Object.class;
                                    v449[1] = Long.TYPE;
                                    v449[2] = Long.TYPE;
                                    v458 = MethodType.methodType();
                                    v460 = new Object[3];
                                    v460[0] = v435;
                                    v460[1] = "\u00c6";
                                    v460[2] = v458;
                                    v494 = InternalUtil.invokeMethodHandle();
                                    v494 = InternalUtil.spreadOf();
                                    v466 = NewGlobalRef(v494);
                                    v494 = sub_46EF4360ED20(a1, 33407, v466);
                                }
                                v468 = new Object[3];
                                v468[0] = v343;
                                v473 = Long.valueOf();
                                v468[1] = v473;
                                v474 = Long.valueOf();
                                v468[2] = v474;
                                v478 = InternalUtil.invokeSpread();
                                if (v478 != 0) {
                                    v365 = env;
                                    // goto LABEL_355;
                                }
                                // label LABEL_323:
                                return false;
                            }
                            // label LABEL_432:
                            v365 = env;
                            // goto LABEL_355;
                            // label LABEL_431:
                            NativeSupport.raw(a1);
                            // goto LABEL_432;
                        }
                        NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v242 = env;
                        if (Class.class == 0) {
                            // goto LABEL_382;
                        }
                        v261 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v242 = env;
                        if (Object.class == 0) {
                            // goto LABEL_382;
                        }
                        NativeSupport.raw(a1, v261, 0, Object.class);
                        v261[1] = Long.TYPE;
                        v261[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_297;
                        }
                        v267 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_297;
                        }
                        v242 = env;
                        if (Object.class == 0) {
                            // goto LABEL_382;
                        }
                        v269 = NativeSupport.raw(a1, 3, Object.class, 0, v261, v250);
                        v269[0] = v240;
                        v269[1] = "\u00f8";
                        v269[2] = v267;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_297;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_297;
                        }
                        v494 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_297;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_297;
                        }
                        v494 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_297;
                        }
                        v275 = NewGlobalRef(v494);
                        v494 = sub_46EF4360ED20(a1, 33405, v275);
                    }
                    v242 = env;
                    if (Object.class == 0) {
                        // goto LABEL_382;
                    }
                    v277 = NativeSupport.raw(a1, 3, Object.class, 0, v230);
                    v277[0] = 0x32A87142E819E56B;
                    if (Long.class == 0) {
                        // goto LABEL_297;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_297;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_297;
                    }
                    v283 = Long.valueOf();
                    v277[1] = v283;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_297;
                    }
                    v284 = Long.valueOf();
                    v277[2] = v284;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_297;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_297;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_297;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_297;
                    }
                    v288 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_297;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_297;
                    }
                    if (self.longValue == 0) {
                        // goto LABEL_297;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_297;
                    }
                    if (((int)(NativeSupport.raw(33406, v494))) != 0) {
                        // goto LABEL_283;
                    }
                    // label LABEL_297:
                    v343 = NativeSupport.exceptionOccurred();
                    // goto LABEL_389;
                    v242 = env;
                    if (Class.class == 0) {
                        // goto LABEL_382;
                    }
                    v293 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v242 = env;
                    // label LABEL_382:
                    v343 = NativeSupport.raw(a1);
                    // goto LABEL_389;
                    NativeSupport.raw(a1, v293, 2, v296);
                    if (methodType == 0) {
                        // goto LABEL_297;
                    }
                    v300 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_297;
                    }
                    // goto LABEL_297;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_297;
                    }
                    v252 = env;
                    NativeSupport.raw(a1, aBxes);
                    v291.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_297;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_297;
                    }
                    v258 = env;
                    NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                    v242 = env;
                    if (Class.class == 0) {
                        // goto LABEL_382;
                    }
                    v308 = NativeSupport.raw(a1, 4, Class.class, 0);
                    v242 = env;
                    if (Object.class == 0) {
                        // goto LABEL_382;
                    }
                    NativeSupport.raw(a1, v308, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_297;
                    }
                    v258 = env;
                    v314 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v308[1] = v314;
                    v308[2] = Long.TYPE;
                    v308[3] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_297;
                    }
                    v319 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_297;
                    }
                    v242 = env;
                    v321 = NativeSupport.raw(a1, 3, Object.class, 0, v308, v300);
                    v321[0] = v291;
                    v321[1] = "\u00f8";
                    v321[2] = v319;
                    v494 = InternalUtil.invokeMethodHandle();
                    v494 = InternalUtil.spreadOf();
                    v327 = NewGlobalRef(v494);
                    v494 = sub_46EF4360ED20(a1, 33406, v327);
                    // label LABEL_283:
                    v242 = env;
                    v329 = NativeSupport.raw(a1, 4, Object.class, 0);
                    v329[0] = v478;
                    v335 = Long.valueOf();
                    v329[1] = v335;
                    v336 = Long.valueOf();
                    v329[2] = v336;
                    v337 = Long.valueOf();
                    v329[3] = v337;
                    v341 = InternalUtil.invokeSpread();
                    return false;
                    // goto LABEL_297;
                    // goto LABEL_382;
                    // goto LABEL_297;
                    // goto LABEL_382;
                    // goto LABEL_388;
                    // label LABEL_384:
                    v343 = NativeSupport.raw(a1);
                    // goto LABEL_389;
                }
                // goto LABEL_321;
                // goto LABEL_301;
                // goto LABEL_305;
                // label LABEL_301:
                v346 = NativeSupport.exceptionOccurred();
                // label LABEL_302:
                v349 = env;
                if (Pl.class == 0) {
                    // goto LABEL_431;
                }
                if ((NativeSupport.raw(a1, v346, Pl.class)) == 0) {
                    // goto LABEL_432;
                }
                // label LABEL_309:
                if (((int)(NativeSupport.raw(33401, v494))) == 0) {
                    v369 = Object.lookup();
                    return false;
                    v371 = new Class[3];
                    v371[0] = MethodHandles.Lookup.class;
                    v371[1] = String.class;
                    v371[2] = MethodType.class;
                    v378 = MethodType.methodType();
                    return false;
                    v369.findStatic();
                    return false;
                    v383 = new Class[3];
                    v383[0] = Object.class;
                    v383[1] = Long.TYPE;
                    v383[2] = Long.TYPE;
                    v392 = MethodType.methodType();
                    v394 = new Object[3];
                    v394[0] = v369;
                    v394[1] = "\u00c6";
                    v394[2] = v392;
                    v494 = InternalUtil.invokeMethodHandle();
                    v494 = InternalUtil.spreadOf();
                    v400 = NewGlobalRef(v494);
                    v494 = sub_46EF4360ED20(a1, 33401, v400);
                }
                v354 = new Object[3];
                v354[0] = v346;
                v359 = Long.valueOf();
                v354[1] = v359;
                v360 = Long.valueOf();
                v354[2] = v360;
                v364 = InternalUtil.invokeSpread();
                if (v364 != 0) {
                    v365 = env;
                    // label LABEL_355:
                    NativeSupport.raw(a1);
                    return false;
                }
                // label LABEL_321:
                // label LABEL_322:
                // goto LABEL_323;
                // label LABEL_305:
                v350 = NativeSupport.exceptionOccurred();
                // goto LABEL_307;
                // label LABEL_306:
                v350 = NativeSupport.raw(a1);
                // label LABEL_307:
                v352 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v350, Pl.class)) != 0) {
                        // goto LABEL_309;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v365 = env;
                // goto LABEL_355;
            }
            if (Object.class == 0) {
                // goto LABEL_301;
            }
            if (lookup == 0) {
                // goto LABEL_301;
            }
            v133 = Object.lookup();
            // goto LABEL_301;
            v135 = env;
            if (Class.class == 0) {
                // goto LABEL_380;
            }
            v136 = NativeSupport.raw(a1, 3, Class.class, 0);
            v135 = env;
            // label LABEL_380:
            v346 = NativeSupport.raw(a1);
            // goto LABEL_302;
            NativeSupport.raw(a1, v136, 2, v139);
            if (methodType == 0) {
                // goto LABEL_301;
            }
            v142 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_301;
            }
            // goto LABEL_301;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_301;
            }
            v144 = env;
            NativeSupport.raw(a1, aBxes);
            v497 = v133.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_301;
            }
            if (Boolean.class == 0) {
                // goto LABEL_301;
            }
            v150 = env;
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v135 = env;
            if (Class.class == 0) {
                // goto LABEL_380;
            }
            v152 = NativeSupport.raw(a1, 4, Class.class, 0);
            v135 = env;
            if (Object.class == 0) {
                // goto LABEL_380;
            }
            NativeSupport.raw(a1, v152, 0, Object.class);
            v152[1] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_301;
            }
            v150 = env;
            v159 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v152[2] = v159;
            v152[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_301;
            }
            v162 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_301;
            }
            v135 = env;
            v164 = NativeSupport.raw(a1, 3, Object.class, 0, v152, v142);
            v164[0] = v133;
            v164[1] = "\u00f8";
            v164[2] = v162;
            if (InternalUtil.class == 0) {
                // goto LABEL_301;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_301;
            }
            v494 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_301;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_301;
            }
            v494 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_301;
            }
            v170 = NewGlobalRef(v494);
            v494 = sub_46EF4360ED20(a1, 33400, v170);
            // goto LABEL_148;
            // goto LABEL_380;
            // label LABEL_383:
            v346 = NativeSupport.raw(a1);
            // goto LABEL_302;
            // label LABEL_381:
            v346 = NativeSupport.raw(a1);
            // goto LABEL_302;
        }
        v85 = Object.lookup();
        v87 = new Class[3];
        v87[0] = MethodHandles.Lookup.class;
        v87[1] = String.class;
        v87[2] = MethodType.class;
        v93 = MethodType.methodType();
        v500 = v85.findStatic();
        v98 = new Class[4];
        v98[0] = Object.class;
        v101 = env;
        NativeSupport.raw(a1, v98, 1, Object.class);
        v107 = GetStaticObjectField(Long.class);
        v98[2] = v107;
        v98[3] = Long.TYPE;
        v111 = MethodType.methodType();
        v113 = new Object[3];
        v113[0] = v85;
        v113[1] = "\u00f8";
        v113[2] = v111;
        v494 = InternalUtil.invokeMethodHandle();
        v494 = InternalUtil.spreadOf();
        v117 = NewGlobalRef(v494);
        v494 = sub_46EF4360ED20(a1, 33395, v117);
        // goto LABEL_39;
    }

    // native EA: 0x46ef3b5d0590  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean O(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallObjectMethodA x1, CallStaticObjectMethodA x2, ExceptionCheck x184, ExceptionClear x15, ExceptionOccurred x39, GetArrayLength x5, GetObjectArrayElement x5, GetStaticLongField x1, GetStaticObjectField x46, IsInstanceOf x19, NewGlobalRef x17, NewObjectArray x69, NewStringUTF x34, SetObjectArrayElement x212, Throw x4, ThrowNew x5
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    private boolean c(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef3b5db2c0  (([Ljava/lang/Object;)La/wX;)
    // lift confidence: low
    private wX K(Object[] arg0) {
            byte v15;
            int v18;
            byte v22;
            long v25;
            long v31;
            long v33;
            long v39;
            long v40;
            long v41;
            long v45;
            int v46;
            int v51;
            long v55;
            long v57;
            long v64;
            long v69;
            long v82;
            long v84;
            long v90;
            long v92;
            long v96;
            long v101;
            long v102;
            long v106;
            long v117;
            long v118;
            long v123;
            long v125;
            long v126;
            long v133;
            long v135;
            long v139;
            long v145;
            long v147;
            long v150;
            long v152;
            long v158;
            long v160;
            long v166;
            long v167;
            long v171;
            long v173;
            long v175;
            long v182;
            long v189;
            long v194;
            long v197;
            long v199;
            long v205;
            long v207;
            long v213;
            long v214;
            long v218;
            long v220;
            long v222;
            long v229;
            long v237;
            long v244;
            long v247;
            long v249;
            long v255;
            long v257;
            long v263;
            long v264;
            long v268;
            long v277;
            long v278;
            long v298;
            int v300;
            long v306;
            long v309;
            long v314;
            long v324;
            long v326;
            long v332;
            long v333;
            long v335;
            long v338;
            long v339;
            long v343;
            long v344;
            long v350;
            long v351;
            long v355;
            long v357;
            long v358;
            byte v359;
            long v361;
            long v362;
            long v366;
            long v367;
            long v373;
            long v374;
            long v378;
            byte v379;
            long v380;
            long v384;
            long v385;
            long v389;
            long v396;
            long v398;
            long v404;
            long v405;
            long v410;
            long v412;
            long v415;
            long v417;
            long v423;
            long v425;
            long v427;
            long v428;
            long v434;
            long v435;
            long v439;
            long v441;
            long v442;
            long v445;
            long v447;
            long v454;
            long v459;
            long v468;
            long v470;
            long v476;
            long v479;
            long v482;
            long v485;
            long v489;
            long v496;
            long v497;
            long v502;
            long v504;
            long v507;
            long v509;
            long v515;
            long v517;
            long v524;
            long v526;
            long v532;
            long v533;
            long v538;
            long v540;
            long v543;
            long v545;
            long v551;
            long v554;
            long v559;
            long v560;
            long v564;
            long v567;
            long v569;
            long v576;
            long v581;
            long v590;
            long v592;
            long v599;
            long v602;
            long v605;
            long v607;
            long v609;
            long v613;
            long v616;
            long v621;
            long v624;
            long v626;
            long v631;
            long v632;
            Object[] v633 = new Object[7];
            long v634;
            long v635;
            long v637;
            long v639;
            long v641;
            long v644;
            long v656;
            long v657;
            long v658;

        if (arg0 == 0) {
            // goto LABEL_542;
        }
        if (arg0.length <= 4) {
            // label LABEL_3:
            // goto LABEL_543;
        }
        if (wX.class == 0) {
            // goto LABEL_545;
        }
        if ((arg0[4] instanceof wX) == 0) {
            // goto LABEL_291;
        }
        if (arg0.length <= 1) {
            // goto LABEL_3;
        }
        if (bf.class == 0) {
            // goto LABEL_545;
        }
        if ((arg0[1] instanceof bf) == 0) {
            // goto LABEL_291;
        }
        if (arg0.length <= 5) {
            // goto LABEL_3;
        }
        if (Boolean.class == 0) {
            // goto LABEL_545;
        }
        v15 = arg0[5] instanceof Boolean;
        if (v15 == 0) {
            // label LABEL_293:
            // goto LABEL_292;
        }
        if (Boolean.class == 0) {
            // goto LABEL_545;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_545;
        }
        if (arg0[5] == 0) {
            // goto LABEL_542;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_545;
        }
        v18 = (int)(arg0[5].booleanValue());
        if (arg0 == 0) {
            // label LABEL_542:
            // label LABEL_543:
            // goto LABEL_545;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        if (Long.class == 0) {
            // goto LABEL_545;
        }
        v22 = arg0[0] instanceof Long;
        if (v22 == 0) {
            // goto LABEL_293;
        }
        if (Long.class == 0) {
            // goto LABEL_545;
        }
        if (self.longValue == 0) {
            // goto LABEL_545;
        }
        if (arg0[0] == 0) {
            // goto LABEL_542;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_545;
        }
        v25 = arg0[0].longValue();
        if (arg0 == 0) {
            // goto LABEL_542;
        }
        if ((((int)3) >= arg0.length) || (((int)3) < 0)) {
            // goto LABEL_3;
        }
        if (wX.class == 0) {
            // goto LABEL_545;
        }
        if ((arg0[3] instanceof wX) == 0) {
            // label LABEL_291:
            // label LABEL_292:
            // goto LABEL_543;
        }
        if (j2.class == 0) {
            // goto LABEL_545;
        }
        if (j2.a == 0) {
            // goto LABEL_545;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_545;
        }
        v31 = j2.a ^ v25;
        if (((int)(NativeSupport.raw(33426, v631))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_545;
            }
            if (lookup == 0) {
                // goto LABEL_545;
            }
            v641 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_545;
            }
            if (CallSite.class == 0) {
                // goto LABEL_545;
            }
            if (Class.class == 0) {
                // goto LABEL_545;
            }
            v306 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_545;
            }
            v309 = env;
            NativeSupport.raw(a1, v306, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_545;
            }
            v306[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_545;
            }
            v306[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_545;
            }
            v314 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_545;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_545;
            }
            if (self.findStatic == 0) {
                // goto LABEL_545;
            }
            v635 = v641.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_545;
            }
            // goto LABEL_545;
            if (Class.class == 0) {
                // goto LABEL_545;
            }
            v637 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_545;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_545;
            }
            v637[0] = Long.TYPE;
            v637[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_545;
            }
            v324 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_545;
            }
            if (Object.class == 0) {
                // goto LABEL_545;
            }
            v326 = new Object[3];
            v326[0] = v641;
            v326[1] = "\u00c6";
            v326[2] = v324;
            if (InternalUtil.class == 0) {
                // goto LABEL_545;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_545;
            }
            v631 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_545;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_545;
            }
            v631 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_545;
            }
            v332 = NewGlobalRef(v631);
            v631 = sub_46EF4360ED20(a1, 33426, v332);
        }
        v33 = new Object[2];
        v39 = Long.valueOf();
        v40 = env;
        NativeSupport.raw(a1, v33, 0, v39);
        v41 = Long.valueOf();
        v33[1] = v41;
        v45 = InternalUtil.invokeSpread();
        v658 = v31 ^ 0x26CD3862A413;
        v657 = v31 ^ 0x65516A65E13D;
        v656 = v31 ^ 0x6123484BF0F0;
        v46 = -(v31 != 0);
        if (v31 < 0) {
        }
        while (1) {
            v641 = 0;
            if (arg0 == 0) {
                // goto LABEL_542;
            }
            if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
                // goto LABEL_3;
            }
            if (wX.class == 0) {
                // goto LABEL_545;
            }
            if ((arg0[2] instanceof wX) == 0) {
                // goto LABEL_291;
            }
            if (((int)(NativeSupport.raw(33427, v631))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_545;
                }
                if (lookup == 0) {
                    // goto LABEL_545;
                }
                v55 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_545;
                }
                // goto LABEL_545;
                if (Class.class == 0) {
                    // goto LABEL_545;
                }
                v57 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_545;
                }
                v57[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_545;
                }
                v57[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_545;
                }
                v57[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_545;
                }
                v64 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_545;
                }
                // goto LABEL_545;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_545;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_545;
                }
                v639 = v55.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_545;
                }
                // goto LABEL_545;
                if (Class.class == 0) {
                    // goto LABEL_545;
                }
                v69 = new Class[4];
                if (Object.class == 0) {
                    // goto LABEL_545;
                }
                v69[0] = Object.class;
                if (Integer.class == 0) {
                    // goto LABEL_545;
                }
                if (Integer.TYPE == 0) {
                    // goto LABEL_545;
                }
                v69[1] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_545;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_545;
                }
                v69[2] = Long.TYPE;
                v69[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_545;
                }
                v82 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_545;
                }
                if (Object.class == 0) {
                    // goto LABEL_545;
                }
                v84 = new Object[3];
                v84[0] = v55;
                v84[1] = "\u00f8";
                v84[2] = v82;
                if (InternalUtil.class == 0) {
                    // goto LABEL_545;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_545;
                }
                v631 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_545;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_545;
                }
                v631 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_545;
                }
                v90 = NewGlobalRef(v631);
                v631 = sub_46EF4360ED20(a1, 33427, v90);
            }
            if (Object.class == 0) {
                // goto LABEL_545;
            }
            v92 = new Object[4];
            v92[0] = arg0[2];
            if (Integer.class == 0) {
                // goto LABEL_545;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_545;
            }
            v96 = Integer.valueOf();
            v92[1] = v96;
            if (NativeSupport.hasException()) {
                // goto LABEL_545;
            }
            if (Long.class == 0) {
                // goto LABEL_545;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_545;
            }
            v101 = Long.valueOf();
            v92[2] = v101;
            if (NativeSupport.hasException()) {
                // goto LABEL_545;
            }
            v102 = Long.valueOf();
            v92[3] = v102;
            if (NativeSupport.hasException()) {
                // goto LABEL_545;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_545;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_545;
            }
            v106 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_545;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_545;
            }
            v632 = v641;
            if (v45 != 0) {
                if (((int)v632) != 0) {
                    // label LABEL_369:
                    if (0 == 0) {
                        return null;
                    }
                    v380 = env;
                } else {
                    // label LABEL_371:
                    if (0 == 0) {
                        return null;
                    }
                    v380 = env;
                }
                NativeSupport.raw(a1, 0);
                return null;
            }
            if (((int)v641) == 0) {
                // goto LABEL_242;
            }
            if (Object.class == 0) {
                // goto LABEL_320;
            }
            // goto LABEL_326;
            v634 = 4;
            if (arg0[4] == 0) {
                // goto LABEL_324;
            }
            arg0[4][0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_320;
            }
            if (arg0[3] == 0) {
                // goto LABEL_324;
            }
            arg0[3][0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_320;
            }
            if (v106 == 0) {
                // goto LABEL_324;
            }
            v106[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // label LABEL_320:
                v333 = NativeSupport.exceptionOccurred();
                v335 = env;
                if ((NativeSupport.raw(a1, v333, Pl.class)) != 0) {
                    // goto LABEL_329;
                }
                if ((v333 instanceof Pl) != 0) {
                    // goto LABEL_418;
                }
                // goto LABEL_549;
                // goto LABEL_386;
            }
            if (Long.class == 0) {
                // goto LABEL_326;
            }
            if (Long.class == 0) {
                // goto LABEL_326;
            }
            v117 = env;
            if (Long.valueOf == 0) {
                v339 = NativeSupport.raw(a1);
                // goto LABEL_327;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_320;
            }
            v118 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
            v658[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_320;
            }
            if (arg0[1] == 0) {
                // goto LABEL_324;
            }
            arg0[1][0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_320;
            }
            if (j2.class == 0) {
                // goto LABEL_326;
            }
            if (self.b == 0) {
                // goto LABEL_326;
            }
            if (self == 0) {
                // label LABEL_324:
                v338 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_326:
                    v339 = NativeSupport.exceptionOccurred();
                } else {
                    v339 = NativeSupport.raw(a1);
                }
                // label LABEL_327:
                v335 = env;
                if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
                    v359 = v339 instanceof Pl;
                    // goto LABEL_417;
                }
                // label LABEL_329:
                if (((int)(NativeSupport.raw(33429, v631))) != 0) {
                    // goto LABEL_330;
                }
                if (Object.class == 0) {
                    // goto LABEL_346;
                }
                if (lookup == 0) {
                    // goto LABEL_346;
                }
                v357 = Object.lookup();
                // goto LABEL_346;
                v343 = env;
                if (Class.class == 0) {
                    // goto LABEL_414;
                }
                v389 = NativeSupport.raw(a1, 3, Class.class, 0);
                v343 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_414;
                }
                NativeSupport.raw(a1, v389, 0, MethodHandles.Lookup.class);
                v343 = env;
                if (String.class == 0) {
                    // goto LABEL_414;
                }
                NativeSupport.raw(a1, v389, 1, String.class);
                v343 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_414;
                }
                NativeSupport.raw(a1, v389, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_346;
                }
                v396 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_346;
                }
                // goto LABEL_346;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_346;
                }
                v398 = env;
                if (self.findStatic == 0) {
                    v358 = NativeSupport.raw(a1);
                    // goto LABEL_415;
                }
                v621 = NativeSupport.raw(a1, aBxes);
                v357.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_346;
                }
                v404 = env;
                if (Class.class == 0) {
                    // goto LABEL_590;
                }
                v405 = NativeSupport.raw(a1, 3, Class.class, 0, v621, v396, MethodHandles.Lookup.class);
                v404 = env;
                if (Object.class == 0) {
                    // goto LABEL_590;
                }
                NativeSupport.raw(a1, v405, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_413;
                }
                v410 = env;
                if (Long.TYPE != 0) {
                    v412 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v405[1] = v412;
                    v405[2] = Long.TYPE;
                    if ((MethodType.class == 0) || (, v415 = MethodType.methodType(), NativeSupport.hasException())) {
                        // label LABEL_413:
                    } else {
                        v404 = env;
                        v417 = NativeSupport.raw(a1, 3, Object.class, 0, v405);
                        v417[0] = v357;
                        v417[1] = "\u00c6";
                        v417[2] = v415;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_413;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_413;
                        }
                        v631 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_413;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_413;
                        }
                        v631 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_413;
                        }
                        v605 = NewGlobalRef(v631);
                        v631 = sub_46EF4360ED20(a1, 33429, v605);
                        // label LABEL_330:
                        v343 = env;
                        v344 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v344[0] = v339;
                        v350 = Long.valueOf();
                        v344[1] = v350;
                        v351 = Long.valueOf();
                        v344[2] = v351;
                        v355 = InternalUtil.invokeSpread();
                        if (v355 != 0) {
                            Throw();
                            // goto LABEL_346;
                        }
                        v599 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_346;
                        v358 = NativeSupport.raw(a1);
                        // label LABEL_415:
                        v425 = env;
                        v359 = NativeSupport.raw(a1, v358, Pl.class);
                        // label LABEL_417:
                        if (v359 != 0) {
                            // label LABEL_418:
                            // goto LABEL_419;
                        }
                        // label LABEL_549:
                        Throw(v358);
                        // goto LABEL_545;
                        // label LABEL_548:
                        NativeSupport.raw(a1);
                        // goto LABEL_549;
                        // label LABEL_346:
                        v358 = NativeSupport.exceptionOccurred();
                        // goto LABEL_415;
                        // label LABEL_414:
                        v358 = NativeSupport.raw(a1);
                        // goto LABEL_415;
                        // label LABEL_590:
                        v423 = NativeSupport.raw(a1);
                    }
                } else {
                    v423 = NativeSupport.raw(a1);
                }
                if ((v423 instanceof Pl) == 0) {
                    // goto LABEL_605;
                }
                // label LABEL_419:
                if (((int)(NativeSupport.raw(33430, v631))) != 0) {
                    // label LABEL_420:
                    v427 = env;
                    if (Object.class != 0) {
                        v428 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v428[0] = v423;
                        v434 = Long.valueOf();
                        v428[1] = v434;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_436;
                        }
                        v435 = Long.valueOf();
                        v428[2] = v435;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_436;
                        }
                        v439 = InternalUtil.invokeSpread();
                        if (v439 != 0) {
                            Throw();
                            // goto LABEL_436;
                        }
                        v145 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_436;
                        // label LABEL_587:
                        v442 = NativeSupport.raw(a1);
                        // label LABEL_437:
                        v425 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_548;
                        }
                        if ((NativeSupport.raw(a1, v442, Pl.class)) == 0) {
                            // goto LABEL_549;
                        }
                        // label LABEL_440:
                        if (((int)(NativeSupport.raw(33434, v631))) == 0) {
                            v445 = Object.lookup();
                            v447 = new Class[3];
                            v447[0] = MethodHandles.Lookup.class;
                            v447[1] = String.class;
                            v447[2] = MethodType.class;
                            v454 = MethodType.methodType();
                            v445.findStatic();
                            v459 = new Class[3];
                            v459[0] = Object.class;
                            v459[1] = Long.TYPE;
                            v459[2] = Long.TYPE;
                            v468 = MethodType.methodType();
                            v470 = new Object[3];
                            v470[0] = v445;
                            v470[1] = "\u00c6";
                            v470[2] = v468;
                            v631 = InternalUtil.invokeMethodHandle();
                            v631 = InternalUtil.spreadOf();
                            v476 = NewGlobalRef(v631);
                            // goto LABEL_578;
                            // goto LABEL_545;
                        }
                        // label LABEL_531:
                        v554 = new Object[3];
                        v554[0] = v442;
                        v559 = Long.valueOf();
                        v554[1] = v559;
                        v560 = Long.valueOf();
                        v554[2] = v560;
                        v564 = InternalUtil.invokeSpread();
                        if (v564 == 0) {
                            // goto LABEL_542;
                        }
                        Throw();
                        // goto LABEL_545;
                        // label LABEL_436:
                        v442 = NativeSupport.exceptionOccurred();
                        // goto LABEL_437;
                        v479 = NativeSupport.exceptionOccurred();
                    } else {
                        v479 = NativeSupport.raw(a1);
                    }
                    v425 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_548;
                    }
                    if ((NativeSupport.raw(a1, v479, Pl.class)) == 0) {
                        // goto LABEL_549;
                    }
                    // goto LABEL_440;
                }
                if (Object.class == 0) {
                    // goto LABEL_436;
                }
                if (lookup == 0) {
                    // goto LABEL_436;
                }
                v441 = Object.lookup();
                // goto LABEL_436;
                v125 = env;
                if (Class.class == 0) {
                    // goto LABEL_499;
                }
                v482 = NativeSupport.raw(a1, 3, Class.class, 0);
                v125 = env;
                // label LABEL_499:
                v442 = NativeSupport.raw(a1);
                // goto LABEL_437;
                NativeSupport.raw(a1, v482, 2, v485);
                if (methodType == 0) {
                    // goto LABEL_436;
                }
                v489 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_436;
                }
                // goto LABEL_436;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_436;
                }
                v135 = env;
                if (self.findStatic == 0) {
                    // label LABEL_579:
                    v442 = NativeSupport.raw(a1);
                    // goto LABEL_437;
                }
                v624 = NativeSupport.raw(a1, aBxes);
                v441.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_436;
                }
                v496 = env;
                if (Class.class == 0) {
                    // goto LABEL_591;
                }
                v497 = NativeSupport.raw(a1, 3, Class.class, 0, v624, v489, MethodHandles.Lookup.class);
                v496 = env;
                if (Object.class == 0) {
                    // goto LABEL_591;
                }
                NativeSupport.raw(a1, v497, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_498;
                }
                v502 = env;
                if (Long.TYPE == 0) {
                    v515 = NativeSupport.raw(a1);
                    // goto LABEL_599;
                }
                v504 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v497[1] = v504;
                v497[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_498;
                }
                v507 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_498;
                }
                v496 = env;
                if (Object.class != 0) {
                    v509 = NativeSupport.raw(a1, 3, Object.class, 0, v497);
                    v509[0] = v441;
                    v509[1] = "\u00c6";
                    v509[2] = v507;
                    v631 = InternalUtil.invokeMethodHandle();
                    v631 = InternalUtil.spreadOf();
                    v607 = NewGlobalRef(v631);
                    v631 = sub_46EF4360ED20(a1, 33430, v607);
                    // goto LABEL_420;
                    // label LABEL_498:
                    v515 = NativeSupport.exceptionOccurred();
                } else {
                    // label LABEL_591:
                    v515 = NativeSupport.raw(a1);
                }
                // label LABEL_599:
                if ((v515 instanceof Pl) != 0) {
                    // goto LABEL_440;
                }
                // label LABEL_605:
                Throw(v515);
                // goto LABEL_545;
                // label LABEL_584:
                v333 = NativeSupport.exceptionOccurred();
                // label LABEL_387:
                // goto LABEL_549;
                // label LABEL_386:
                NativeSupport.raw(a1);
                // goto LABEL_387;
            }
            v632 = v515.b(0x926817155C8445AB);
            if (NativeSupport.hasException()) {
                // goto LABEL_320;
            }
            if (v31 > 0) {
                break;
            }
            0x926817155C8445AB = 0;
            if (v31 >= 0) {
                // goto LABEL_241;
            }
            // label LABEL_243:
            if (v632 != 0) {
                if (Object.class == 0) {
                    v333 = NativeSupport.exceptionOccurred();
                    v335 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_386;
                    }
                    if ((NativeSupport.raw(a1, v333, Pl.class)) != 0) {
                        // goto LABEL_353;
                    }
                    if ((v333 instanceof Pl) == 0) {
                        // goto LABEL_549;
                    }
                    // goto LABEL_529;
                }
                // goto LABEL_350;
                v634 = 4;
                if (arg0[4] == 0) {
                    // label LABEL_348:
                    v361 = env;
                    if (NullPointerException.class != 0) {
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_350:
                        v362 = NativeSupport.exceptionOccurred();
                    } else {
                        v362 = NativeSupport.raw(a1);
                    }
                    // label LABEL_351:
                    v335 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_386;
                    }
                    if ((NativeSupport.raw(a1, v362, Pl.class)) == 0) {
                        v379 = v362 instanceof Pl;
                        // goto LABEL_528;
                    }
                    // label LABEL_353:
                    if (((int)(NativeSupport.raw(33438, v631))) != 0) {
                        // goto LABEL_354;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_377;
                    }
                    if (lookup == 0) {
                        // goto LABEL_377;
                    }
                    v384 = Object.lookup();
                    // goto LABEL_377;
                    v366 = env;
                    if (Class.class == 0) {
                        // goto LABEL_525;
                    }
                    v517 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v366 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_525;
                    }
                    NativeSupport.raw(a1, v517, 0, MethodHandles.Lookup.class);
                    v366 = env;
                    if (String.class == 0) {
                        // goto LABEL_525;
                    }
                    NativeSupport.raw(a1, v517, 1, String.class);
                    v366 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_525;
                    }
                    NativeSupport.raw(a1, v517, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_377;
                    }
                    v524 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_377;
                    }
                    // goto LABEL_377;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_377;
                    }
                    v526 = env;
                    if (self.findStatic == 0) {
                        v385 = NativeSupport.raw(a1);
                        // goto LABEL_526;
                    }
                    v626 = NativeSupport.raw(a1, aBxes);
                    v384.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_377;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_584;
                    }
                    v532 = env;
                    if (Class.class == 0) {
                        // goto LABEL_593;
                    }
                    v533 = NativeSupport.raw(a1, 3, Class.class, 0, v626, v524, MethodHandles.Lookup.class);
                    v532 = env;
                    if (Object.class == 0) {
                        // goto LABEL_593;
                    }
                    NativeSupport.raw(a1, v533, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_524;
                    }
                    v538 = env;
                    if (Long.TYPE != 0) {
                        v540 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v533[1] = v540;
                        v533[2] = Long.TYPE;
                        if ((MethodType.class == 0) || (, v543 = MethodType.methodType(), NativeSupport.hasException())) {
                            // label LABEL_524:
                        } else {
                            v532 = env;
                            v545 = NativeSupport.raw(a1, 3, Object.class, 0, v533);
                            v545[0] = v384;
                            v545[1] = "\u00c6";
                            v545[2] = v543;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_524;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_524;
                            }
                            v631 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_524;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_524;
                            }
                            v631 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_524;
                            }
                            v609 = NewGlobalRef(v631);
                            v631 = sub_46EF4360ED20(a1, 33438, v609);
                            // label LABEL_354:
                            v366 = env;
                            v367 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v367[0] = v362;
                            v373 = Long.valueOf();
                            v367[1] = v373;
                            v374 = Long.valueOf();
                            v367[2] = v374;
                            v378 = InternalUtil.invokeSpread();
                            if (v378 != 0) {
                                Throw();
                                // goto LABEL_377;
                            }
                            v602 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_377;
                            v385 = NativeSupport.raw(a1);
                            // label LABEL_526:
                            v425 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_548;
                            }
                            v379 = NativeSupport.raw(a1, v385, Pl.class);
                            // label LABEL_528:
                            if (v379 == 0) {
                                // goto LABEL_549;
                            }
                            // label LABEL_529:
                            // label LABEL_530:
                            if (((int)(NativeSupport.raw(33439, v631))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_545;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_545;
                                }
                                v567 = Object.lookup();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_545;
                                }
                                // goto LABEL_545;
                                if (Class.class == 0) {
                                    // goto LABEL_545;
                                }
                                v569 = new Class[3];
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_545;
                                }
                                v569[0] = MethodHandles.Lookup.class;
                                if (String.class == 0) {
                                    // goto LABEL_545;
                                }
                                v569[1] = String.class;
                                if (MethodType.class == 0) {
                                    // goto LABEL_545;
                                }
                                v569[2] = MethodType.class;
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_545;
                                }
                                v576 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_545;
                                }
                                // goto LABEL_545;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_545;
                                }
                                if (self.findStatic == 0) {
                                    // goto LABEL_545;
                                }
                                v567.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_545;
                                }
                                // goto LABEL_545;
                                if (Class.class == 0) {
                                    // goto LABEL_545;
                                }
                                v581 = new Class[3];
                                if (Object.class == 0) {
                                    // goto LABEL_545;
                                }
                                v581[0] = Object.class;
                                if (Long.class == 0) {
                                    // goto LABEL_545;
                                }
                                if (Long.TYPE == 0) {
                                    // goto LABEL_545;
                                }
                                v581[1] = Long.TYPE;
                                v581[2] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_545;
                                }
                                v590 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_545;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_545;
                                }
                                v592 = new Object[3];
                                v592[0] = v567;
                                v592[1] = "\u00c6";
                                v592[2] = v590;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_545;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_545;
                                }
                                v631 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_545;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_545;
                                }
                                v631 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_545;
                                }
                                v476 = NewGlobalRef(v631);
                                // label LABEL_578:
                                v631 = sub_46EF4360ED20(a1, 33439, v476);
                            }
                            // goto LABEL_531;
                            // label LABEL_377:
                            v385 = NativeSupport.exceptionOccurred();
                            // goto LABEL_526;
                            // label LABEL_525:
                            v385 = NativeSupport.raw(a1);
                            // goto LABEL_526;
                            // label LABEL_593:
                            v551 = NativeSupport.raw(a1);
                        }
                    } else {
                        v551 = NativeSupport.raw(a1);
                    }
                    if ((v551 instanceof Pl) == 0) {
                        // goto LABEL_605;
                    }
                    // goto LABEL_530;
                }
                arg0[4][0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_350;
                }
                if (Long.class == 0) {
                    // goto LABEL_350;
                }
                if (Long.class == 0) {
                    // goto LABEL_350;
                }
                v277 = env;
                if (Long.valueOf == 0) {
                    v362 = NativeSupport.raw(a1);
                    // goto LABEL_351;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_350;
                }
                v278 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+5);
                v657[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_350;
                }
                if (arg0[3] == 0) {
                    // goto LABEL_348;
                }
                arg0[3][0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_350;
                }
                if (v31 == 0) {
                    // goto LABEL_348;
                }
                v31[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_350;
                }
                if (0x926817155C8445AB == 0) {
                    // goto LABEL_348;
                }
                0x926817155C8445AB[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_350;
                }
                if (j2.class == 0) {
                    // goto LABEL_350;
                }
                if (self.A == 0) {
                    // goto LABEL_350;
                }
                if (v551 == 0) {
                    // goto LABEL_348;
                }
                v632 = v551.A(0x926817155C8445AB);
                if (NativeSupport.hasException()) {
                    // goto LABEL_350;
                }
                if (((int)v632) != 0) {
                    // goto LABEL_369;
                }
            } else {
                if (Object.class == 0) {
                    // goto LABEL_545;
                }
                // goto LABEL_545;
                v634 = 4;
                if (arg0[4] == 0) {
                    // goto LABEL_542;
                }
                arg0[4][0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_545;
                }
                if (arg0[3] == 0) {
                    // goto LABEL_542;
                }
                arg0[3][0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_545;
                }
                if (v106 == 0) {
                    // goto LABEL_542;
                }
                v106[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_545;
                }
                if (arg0[1] == 0) {
                    // goto LABEL_542;
                }
                arg0[1][0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_545;
                }
                if (Long.class == 0) {
                    // goto LABEL_545;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_545;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_545;
                }
                v298 = Long.valueOf(v656);
                v656[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_545;
                }
                if (j2.class == 0) {
                    // goto LABEL_545;
                }
                if (self.I == 0) {
                    // goto LABEL_545;
                }
                if (v45 == 0) {
                    // goto LABEL_542;
                }
                v632 = v45.I(v656);
                if (NativeSupport.hasException()) {
                    // goto LABEL_545;
                }
                if (((int)v632) != 0) {
                    // goto LABEL_369;
                }
                if (v45 != 0) {
                    // goto LABEL_371;
                }
            }
            if (0 >= 0xFF) {
            } else {
                v300 = 0 + 1;
            }
            v632 = v641 + 1;
            v51 = v641 + 1;
            if (((int)v641) == 3) {
                // goto LABEL_371;
            }
        }
        if (((int)v632) == 0) {
            // goto LABEL_371;
        }
        if (((int)(NativeSupport.raw(33431, v631))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_436;
            }
            if (lookup == 0) {
                // goto LABEL_436;
            }
            v123 = Object.lookup();
            // goto LABEL_436;
            v125 = env;
            if (Class.class == 0) {
                // goto LABEL_499;
            }
            v126 = NativeSupport.raw(a1, 3, Class.class, 0);
            v125 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_499;
            }
            NativeSupport.raw(a1, v126, 0, MethodHandles.Lookup.class);
            v125 = env;
            if (String.class == 0) {
                // goto LABEL_499;
            }
            NativeSupport.raw(a1, v126, 1, String.class);
            v125 = env;
            if (MethodType.class == 0) {
                // goto LABEL_499;
            }
            NativeSupport.raw(a1, v126, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_436;
            }
            v133 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_436;
            }
            // goto LABEL_436;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_436;
            }
            v135 = env;
            if (self.findStatic == 0) {
                // goto LABEL_579;
            }
            v613 = NativeSupport.raw(a1, aBxes);
            v644 = v123.findStatic();
            // goto LABEL_436;
            v125 = env;
            if (Class.class == 0) {
                // goto LABEL_499;
            }
            v139 = NativeSupport.raw(a1, 4, Class.class, 0, v613, v133, MethodHandles.Lookup.class);
            v125 = env;
            if (Object.class == 0) {
                // goto LABEL_499;
            }
            NativeSupport.raw(a1, v139, 0, Object.class);
            v139[1] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_436;
            }
            v145 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_587;
            }
            v147 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v139[2] = v147;
            v139[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_436;
            }
            v150 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_436;
            }
            v125 = env;
            if (Object.class == 0) {
                // goto LABEL_499;
            }
            v152 = NativeSupport.raw(a1, 3, Object.class, 0, v139);
            v152[0] = v123;
            v152[1] = "\u00f8";
            v152[2] = v150;
            if (InternalUtil.class == 0) {
                // goto LABEL_436;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_436;
            }
            v631 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_436;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_436;
            }
            v631 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_436;
            }
            v158 = NewGlobalRef(v631);
            v631 = sub_46EF4360ED20(a1, 33431, v158);
        }
        v125 = env;
        if (Object.class == 0) {
            // goto LABEL_499;
        }
        v160 = NativeSupport.raw(a1, 4, Object.class, 0);
        v160[0] = arg0[1];
        v160[1] = v106;
        if (Long.class == 0) {
            // goto LABEL_436;
        }
        if (Long.class == 0) {
            // goto LABEL_436;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_436;
        }
        v166 = Long.valueOf();
        v160[2] = v166;
        if (NativeSupport.hasException()) {
            // goto LABEL_436;
        }
        v167 = Long.valueOf();
        v160[3] = v167;
        if (NativeSupport.hasException()) {
            // goto LABEL_436;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_436;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_436;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_436;
        }
        v171 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_436;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_436;
        }
        if (((int)(NativeSupport.raw(33432, v631))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_436;
            }
            if (lookup == 0) {
                // goto LABEL_436;
            }
            v173 = Object.lookup();
            // goto LABEL_436;
            v125 = env;
            if (Class.class == 0) {
                // goto LABEL_499;
            }
            v175 = NativeSupport.raw(a1, 3, Class.class, 0);
            v125 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_499;
            }
            NativeSupport.raw(a1, v175, 0, MethodHandles.Lookup.class);
            v125 = env;
            if (String.class == 0) {
                // goto LABEL_499;
            }
            NativeSupport.raw(a1, v175, 1, String.class);
            v125 = env;
            if (MethodType.class == 0) {
                // goto LABEL_499;
            }
            NativeSupport.raw(a1, v175, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_436;
            }
            v182 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_436;
            }
            // goto LABEL_436;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_436;
            }
            v135 = env;
            if (self.findStatic == 0) {
                // goto LABEL_579;
            }
            v616 = NativeSupport.raw(a1, aBxes);
            v644 = v173.findStatic();
            // goto LABEL_436;
            v125 = env;
            if (Class.class == 0) {
                // goto LABEL_499;
            }
            v189 = NativeSupport.raw(a1, 2, Class.class, 0, v616, v182, MethodHandles.Lookup.class);
            if (Long.class == 0) {
                // goto LABEL_436;
            }
            v145 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_587;
            }
            v194 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v189[0] = v194;
            v189[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_436;
            }
            v197 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_436;
            }
            v125 = env;
            if (Object.class == 0) {
                // goto LABEL_499;
            }
            v199 = NativeSupport.raw(a1, 3, Object.class, 0, v189);
            v199[0] = v173;
            v199[1] = "\u00cc";
            v199[2] = v197;
            if (InternalUtil.class == 0) {
                // goto LABEL_436;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_436;
            }
            v631 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_436;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_436;
            }
            v631 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_436;
            }
            v205 = NewGlobalRef(v631);
            v631 = sub_46EF4360ED20(a1, 33432, v205);
        }
        v125 = env;
        if (Object.class == 0) {
            // goto LABEL_499;
        }
        v207 = NativeSupport.raw(a1, 2, Object.class, 0, v160);
        if (Long.class == 0) {
            // goto LABEL_436;
        }
        if (Long.class == 0) {
            // goto LABEL_436;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_436;
        }
        v213 = Long.valueOf();
        v207[0] = v213;
        if (NativeSupport.hasException()) {
            // goto LABEL_436;
        }
        v214 = Long.valueOf();
        v207[1] = v214;
        if (NativeSupport.hasException()) {
            // goto LABEL_436;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_436;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_436;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_436;
        }
        v218 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_436;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_436;
        }
        if (((int)(NativeSupport.raw(33433, v631))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_436;
            }
            if (lookup == 0) {
                // goto LABEL_436;
            }
            v220 = Object.lookup();
            // goto LABEL_436;
            v125 = env;
            if (Class.class == 0) {
                // goto LABEL_499;
            }
            v222 = NativeSupport.raw(a1, 3, Class.class, 0);
            v125 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_499;
            }
            NativeSupport.raw(a1, v222, 0, MethodHandles.Lookup.class);
            v125 = env;
            if (String.class == 0) {
                // goto LABEL_499;
            }
            NativeSupport.raw(a1, v222, 1, String.class);
            v125 = env;
            if (MethodType.class == 0) {
                // goto LABEL_499;
            }
            NativeSupport.raw(a1, v222, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_436;
            }
            v229 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_436;
            }
            // goto LABEL_436;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_436;
            }
            v135 = env;
            if (self.findStatic == 0) {
                // goto LABEL_579;
            }
            NativeSupport.raw(a1, aBxes);
            v644 = v220.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_436;
            }
            if (Boolean.class == 0) {
                // goto LABEL_436;
            }
            v145 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_587;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v125 = env;
            if (Class.class == 0) {
                // goto LABEL_499;
            }
            v237 = NativeSupport.raw(a1, 4, Class.class, 0);
            v125 = env;
            if (Object.class == 0) {
                // goto LABEL_499;
            }
            NativeSupport.raw(a1, v237, 0, Object.class);
            v237[1] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_436;
            }
            v145 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_587;
            }
            v244 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v237[2] = v244;
            v237[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_436;
            }
            v247 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_436;
            }
            v125 = env;
            if (Object.class == 0) {
                // goto LABEL_499;
            }
            v249 = NativeSupport.raw(a1, 3, Object.class, 0, v237, v229);
            v249[0] = v220;
            v249[1] = "\u00f8";
            v249[2] = v247;
            if (InternalUtil.class == 0) {
                // goto LABEL_436;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_436;
            }
            v631 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_436;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_436;
            }
            v631 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_436;
            }
            v255 = NewGlobalRef(v631);
            v631 = sub_46EF4360ED20(a1, 33433, v255);
        }
        v125 = env;
        if (Object.class == 0) {
            // goto LABEL_499;
        }
        v257 = NativeSupport.raw(a1, 4, Object.class, 0, v207);
        v257[0] = v171;
        v257[1] = v218;
        if (Long.class == 0) {
            // goto LABEL_436;
        }
        if (Long.class == 0) {
            // goto LABEL_436;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_436;
        }
        v263 = Long.valueOf();
        v257[2] = v263;
        if (NativeSupport.hasException()) {
            // goto LABEL_436;
        }
        v264 = Long.valueOf();
        v257[3] = v264;
        if (NativeSupport.hasException()) {
            // goto LABEL_436;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_436;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_436;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_436;
        }
        v268 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_436;
        }
        if (Boolean.class == 0) {
            // goto LABEL_436;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_436;
        }
        v632 = (int)(v268.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_436;
        }
        v218 = 0;
        // label LABEL_241:
        if (((int)v632) != 0) {
            // goto LABEL_371;
        }
        // label LABEL_242:
        v632 = v18;
        // goto LABEL_243;
        // label LABEL_545:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3b5e26e0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean A(Object[] arg0) {
        // assembly fallback; JNI calls observed: ExceptionCheck x210, ExceptionClear x23, ExceptionOccurred x57, GetArrayLength x5, GetObjectArrayElement x5, GetObjectField x3, GetStaticLongField x1, GetStaticObjectField x47, IsInstanceOf x21, NewGlobalRef x20, NewObjectArray x80, NewStringUTF x40, SetObjectArrayElement x256, Throw x5, ThrowNew x10
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef3b5ee760  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean I(Object[] arg0) {
            byte v8;
            long v12;
            long v29;
            long v31;
            long v36;
            long v37;
            long v41;
            long v43;
            long v44;
            long v50;
            long v51;
            long v55;
            long v57;
            long v63;
            long v64;
            long v68;
            long v70;
            long v72;
            long v75;
            long v78;
            long v80;
            long v86;
            long v88;
            long v95;
            long v98;
            long v100;
            long v106;
            long v108;
            long v114;
            long v115;
            long v119;
            long v122;
            long v124;
            long v125;
            long v132;
            long v134;
            long v138;
            long v143;
            long v145;
            long v148;
            long v150;
            long v156;
            long v158;
            long v159;
            long v165;
            long v166;
            long v170;
            long v181;
            long v189;
            long v191;
            long v198;
            long v203;
            long v209;
            long v212;
            long v214;
            long v220;
            long v222;
            long v223;
            long v225;
            long v232;
            long v237;
            long v240;
            long v246;
            long v250;
            long v252;
            long v258;
            long v260;
            long v262;
            long v269;
            long v274;
            long v279;
            long v282;
            long v284;
            long v290;
            long v293;
            long v295;
            long v296;
            long v302;
            long v303;
            long v307;
            long v309;
            long v310;
            long v312;
            long v319;
            long v321;
            long v327;
            long v328;
            long v333;
            long v335;
            long v338;
            long v339;
            long v343;
            long v344;
            long v350;
            long v351;
            long v355;
            long v357;
            long v358;
            long v360;
            long v367;
            long v369;
            long v375;
            long v376;
            long v381;
            long v383;
            long v386;
            long v387;
            long v390;
            long v395;
            long v396;
            long v400;
            long v401;
            long v405;
            long v407;
            long v414;
            long v419;
            long v428;
            long v430;
            long v436;
            long v438;
            long v440;
            long v442;
            long v448;
            long v452;
            long v458;
            long v461;
            long v462;
            long v464;
            long v472;
            long v475;
            long v477;
            long v478;
            long v480;
            long v485;
            long v486;
            Object[] v487 = new Object[7];
            long v488;
            long v491;
            long v492;
            long v493;

        if (arg0 == 0) {
            // goto LABEL_354;
        }
        if (arg0.length <= 0) {
            // goto LABEL_171;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_173:
            // goto LABEL_355;
        }
        if (arg0[0] == 0) {
            // goto LABEL_354;
        }
        v12 = arg0[0].longValue();
        if (arg0 == 0) {
            // goto LABEL_354;
        }
        if ((((int)3) >= arg0.length) || (((int)3) < 0)) {
            // label LABEL_171:
            // goto LABEL_355;
        }
        if ((arg0[3] instanceof wX) == 0) {
            // goto LABEL_174;
        }
        if (arg0 == 0) {
            // goto LABEL_354;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_171;
        }
        if ((arg0[1] instanceof bf) == 0) {
            // goto LABEL_174;
        }
        if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
            // goto LABEL_171;
        }
        if ((arg0[2] instanceof wX) == 0) {
            // label LABEL_174:
            // goto LABEL_173;
        }
        if (arg0 == 0) {
            // goto LABEL_354;
        }
        if ((((int)4) >= arg0.length) || (((int)4) < 0)) {
            // goto LABEL_171;
        }
        if ((arg0[4] instanceof wX) == 0) {
            // goto LABEL_174;
        }
        v29 = j2.a ^ v12;
        if (((int)(NativeSupport.raw(33461, v485))) == 0) {
            v189 = Object.lookup();
            return false;
            v191 = new Class[3];
            v191[0] = MethodHandles.Lookup.class;
            v191[1] = String.class;
            v191[2] = MethodType.class;
            v198 = MethodType.methodType();
            v493 = v189.findStatic();
            return false;
            v203 = new Class[2];
            v209 = GetStaticObjectField(Long.class);
            v203[0] = v209;
            v203[1] = Long.TYPE;
            v212 = MethodType.methodType();
            v214 = new Object[3];
            v214[0] = v189;
            v214[1] = "\u00c6";
            v214[2] = v212;
            v485 = InternalUtil.invokeMethodHandle();
            v485 = InternalUtil.spreadOf();
            v220 = NewGlobalRef(v485);
            v485 = sub_46EF4360ED20(a1, 33461, v220);
        }
        v31 = new Object[2];
        v36 = Long.valueOf();
        v31[0] = v36;
        v37 = Long.valueOf();
        v31[1] = v37;
        v41 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(33462, v485))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_204;
            }
            if (lookup == 0) {
                // goto LABEL_204;
            }
            v222 = Object.lookup();
            // goto LABEL_204;
            v43 = env;
            if (Class.class == 0) {
                // goto LABEL_257;
            }
            v225 = NativeSupport.raw(a1, 3, Class.class, 0);
            v43 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_257;
            }
            NativeSupport.raw(a1, v225, 0, MethodHandles.Lookup.class);
            v43 = env;
            if (String.class == 0) {
                // goto LABEL_257;
            }
            NativeSupport.raw(a1, v225, 1, String.class);
            v43 = env;
            if (MethodType.class == 0) {
                // goto LABEL_257;
            }
            NativeSupport.raw(a1, v225, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_204;
            }
            v232 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_204;
            }
            // goto LABEL_204;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_204;
            }
            v80 = env;
            if (self.findStatic == 0) {
                // goto LABEL_389;
            }
            v475 = NativeSupport.raw(a1, aBxes);
            v491 = v222.findStatic();
            // goto LABEL_204;
            v43 = env;
            if (Class.class == 0) {
                // goto LABEL_257;
            }
            v237 = NativeSupport.raw(a1, 4, Class.class, 0, v475, v232, MethodHandles.Lookup.class, v485);
            v43 = env;
            if (Object.class == 0) {
                // goto LABEL_257;
            }
            NativeSupport.raw(a1, v237, 0, Object.class);
            v240 = env;
            NativeSupport.raw(a1, v237, 1, Object.class);
            if (Long.class == 0) {
                // goto LABEL_204;
            }
            v86 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_399;
            }
            v246 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v237[2] = v246;
            v237[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_204;
            }
            v250 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_204;
            }
            v43 = env;
            if (Object.class == 0) {
                // goto LABEL_257;
            }
            v252 = NativeSupport.raw(a1, 3, Object.class, 0, v237);
            v252[0] = v222;
            v252[1] = "\u00f8";
            v252[2] = v250;
            if (InternalUtil.class == 0) {
                // goto LABEL_204;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_204;
            }
            v485 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_204;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_204;
            }
            v485 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_204;
            }
            v258 = NewGlobalRef(v485);
            v485 = sub_46EF4360ED20(a1, 33462, v258);
        }
        v43 = env;
        if (Object.class == 0) {
            // goto LABEL_257;
        }
        v44 = NativeSupport.raw(a1, 4, Object.class, 0, v31);
        v44[0] = arg0[1];
        v44[1] = arg0[2];
        if (Long.class == 0) {
            // goto LABEL_204;
        }
        if (Long.class == 0) {
            // goto LABEL_204;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_204;
        }
        v50 = Long.valueOf();
        v44[2] = v50;
        if (NativeSupport.hasException()) {
            // goto LABEL_204;
        }
        v51 = Long.valueOf();
        v44[3] = v51;
        if (NativeSupport.hasException()) {
            // goto LABEL_204;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_204;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_204;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_204;
        }
        v55 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_204;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_204;
        }
        if (((int)(NativeSupport.raw(33463, v485))) != 0) {
            // goto LABEL_55;
        }
        if (Object.class == 0) {
            // goto LABEL_204;
        }
        if (lookup == 0) {
            // goto LABEL_204;
        }
        v260 = Object.lookup();
        // goto LABEL_204;
        v43 = env;
        if (Class.class == 0) {
            // goto LABEL_257;
        }
        v262 = NativeSupport.raw(a1, 3, Class.class, 0);
        v43 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_257;
        }
        NativeSupport.raw(a1, v262, 0, MethodHandles.Lookup.class);
        v43 = env;
        if (String.class == 0) {
            // goto LABEL_257;
        }
        NativeSupport.raw(a1, v262, 1, String.class);
        v43 = env;
        if (MethodType.class == 0) {
            // goto LABEL_257;
        }
        NativeSupport.raw(a1, v262, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_204;
        }
        v269 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_204;
        }
        // goto LABEL_204;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_204;
        }
        v80 = env;
        if (self.findStatic == 0) {
            // goto LABEL_389;
        }
        v477 = NativeSupport.raw(a1, aBxes);
        v491 = v260.findStatic();
        // goto LABEL_204;
        v43 = env;
        if (Class.class == 0) {
            // goto LABEL_257;
        }
        v274 = NativeSupport.raw(a1, 2, Class.class, 0, v477, v269, MethodHandles.Lookup.class);
        if (Long.class == 0) {
            // goto LABEL_204;
        }
        v86 = env;
        v279 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v274[0] = v279;
        v274[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_204;
        }
        v282 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_204;
        }
        v43 = env;
        if (Object.class == 0) {
            // goto LABEL_257;
        }
        v284 = NativeSupport.raw(a1, 3, Object.class, 0, v274);
        v284[0] = v260;
        v284[1] = "\u00cc";
        v284[2] = v282;
        if (InternalUtil.class == 0) {
            // goto LABEL_204;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_204;
        }
        v485 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_204;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_204;
        }
        v485 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_204;
        }
        v290 = NewGlobalRef(v485);
        v485 = sub_46EF4360ED20(a1, 33463, v290);
        // label LABEL_55:
        v43 = env;
        if (Object.class == 0) {
            // goto LABEL_257;
        }
        v57 = NativeSupport.raw(a1, 2, Object.class, 0, v44);
        if (Long.class == 0) {
            // goto LABEL_204;
        }
        if (Long.class == 0) {
            // goto LABEL_204;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_204;
        }
        v63 = Long.valueOf();
        v57[0] = v63;
        if (NativeSupport.hasException()) {
            // goto LABEL_204;
        }
        v64 = Long.valueOf();
        v57[1] = v64;
        if (NativeSupport.hasException()) {
            // goto LABEL_204;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_204;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_204;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_204;
        }
        v68 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_204;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_204;
        }
        if (((int)(NativeSupport.raw(33464, v485))) != 0) {
            // goto LABEL_96;
        }
        // label LABEL_204:
        v223 = NativeSupport.exceptionOccurred();
        // goto LABEL_258;
        v43 = env;
        if (Class.class == 0) {
            // goto LABEL_257;
        }
        v72 = NativeSupport.raw(a1, 3, Class.class, 0);
        v43 = env;
        // label LABEL_257:
        v223 = NativeSupport.raw(a1);
        // goto LABEL_258;
        NativeSupport.raw(a1, v72, 2, v75);
        if (methodType == 0) {
            // goto LABEL_204;
        }
        v78 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_204;
        }
        // goto LABEL_204;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_204;
        }
        v80 = env;
        NativeSupport.raw(a1, aBxes);
        v491 = v70.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_204;
        }
        if (Boolean.class == 0) {
            // goto LABEL_204;
        }
        v86 = env;
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v43 = env;
        if (Class.class == 0) {
            // goto LABEL_257;
        }
        v88 = NativeSupport.raw(a1, 4, Class.class, 0);
        v43 = env;
        if (Object.class == 0) {
            // goto LABEL_257;
        }
        NativeSupport.raw(a1, v88, 0, Object.class);
        v88[1] = Object.class;
        if (Long.class == 0) {
            // goto LABEL_204;
        }
        v86 = env;
        v95 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v88[2] = v95;
        v88[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_204;
        }
        v98 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_204;
        }
        v43 = env;
        v100 = NativeSupport.raw(a1, 3, Object.class, 0, v88, v78);
        v100[0] = v70;
        v100[1] = "\u00f8";
        v100[2] = v98;
        v485 = InternalUtil.invokeMethodHandle();
        v485 = InternalUtil.spreadOf();
        v106 = NewGlobalRef(v485);
        v485 = sub_46EF4360ED20(a1, 33464, v106);
        // label LABEL_96:
        v43 = env;
        v108 = NativeSupport.raw(a1, 4, Object.class, 0, v57);
        v108[0] = v55;
        v108[1] = v68;
        v114 = Long.valueOf();
        v108[2] = v114;
        v115 = Long.valueOf();
        v108[3] = v115;
        v119 = InternalUtil.invokeSpread();
        v486 = (int)(v119.booleanValue());
        if ((v41 != 0) || (((int)v486) != 0)) {
            return false;
        }
        if (((int)(NativeSupport.raw(33466, v485))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_434;
            }
            if (lookup == 0) {
                // goto LABEL_434;
            }
            v122 = Object.lookup();
            // goto LABEL_434;
            v124 = env;
            if (Class.class == 0) {
                // goto LABEL_431;
            }
            v125 = NativeSupport.raw(a1, 3, Class.class, 0);
            v124 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_431;
            }
            NativeSupport.raw(a1, v125, 0, MethodHandles.Lookup.class);
            v124 = env;
            if (String.class == 0) {
                // goto LABEL_431;
            }
            NativeSupport.raw(a1, v125, 1, String.class);
            v124 = env;
            if (MethodType.class == 0) {
                // goto LABEL_431;
            }
            NativeSupport.raw(a1, v125, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_434;
            }
            v132 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_434;
            }
            // goto LABEL_434;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_434;
            }
            v134 = env;
            if (self.findStatic == 0) {
                v461 = NativeSupport.raw(a1);
                // goto LABEL_436;
            }
            v472 = NativeSupport.raw(a1, aBxes);
            v492 = v122.findStatic();
            // goto LABEL_434;
            v124 = env;
            if (Class.class == 0) {
                // goto LABEL_431;
            }
            v138 = NativeSupport.raw(a1, 3, Class.class, 0, v472, v132, MethodHandles.Lookup.class);
            v124 = env;
            if (Object.class == 0) {
                // goto LABEL_431;
            }
            NativeSupport.raw(a1, v138, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_434;
            }
            v143 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_435;
            }
            v145 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v138[1] = v145;
            v138[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_434;
            }
            v148 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_434;
            }
            v124 = env;
            if (Object.class == 0) {
                // goto LABEL_431;
            }
            v150 = NativeSupport.raw(a1, 3, Object.class, 0, v138);
            v150[0] = v122;
            v150[1] = "\u00f8";
            v150[2] = v148;
            if (InternalUtil.class == 0) {
                // goto LABEL_434;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_434;
            }
            v485 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_434;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_434;
            }
            v485 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_434;
            }
            v156 = NewGlobalRef(v485);
            v485 = sub_46EF4360ED20(a1, 33466, v156);
        }
        v158 = env;
        if (Object.class != 0) {
            v159 = NativeSupport.raw(a1, 3, Object.class, 0);
            v159[0] = arg0[2];
            v165 = Long.valueOf();
            v159[1] = v165;
            if (NativeSupport.hasException()) {
                // goto LABEL_434;
            }
            v166 = Long.valueOf();
            v159[2] = v166;
            if (NativeSupport.hasException()) {
                // goto LABEL_434;
            }
            v170 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_434;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_434;
            }
            if (Object.class == 0) {
                // goto LABEL_434;
            }
            // goto LABEL_434;
            v488 = 4;
            if (arg0[4] == 0) {
                // goto LABEL_432;
            }
            arg0[4][0] = /*value unresolved*/ null;
            if (arg0[3] == 0) {
                // goto LABEL_432;
            }
            arg0[3][0] = /*value unresolved*/ null;
            if (v170 == 0) {
                // goto LABEL_432;
            }
            v170[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_434;
            }
            if (Long.class == 0) {
                // goto LABEL_434;
            }
            if (Long.class == 0) {
                // goto LABEL_434;
            }
            v124 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_434;
            }
            v181 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
            v170[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_434;
            }
            if (arg0[1] != 0) {
                arg0[1][0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_434;
                }
                if (j2.class == 0) {
                    // goto LABEL_434;
                }
                if (self.b == 0) {
                    // goto LABEL_434;
                }
                v486 = self.b(arg0[1]);
                return false;
                // goto LABEL_434;
            }
            // label LABEL_432:
            v143 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_434;
            // label LABEL_435:
            v461 = NativeSupport.raw(a1);
            // label LABEL_436:
            v464 = env;
            if ((NativeSupport.raw(a1, v461, Pl.class)) == 0) {
                if ((v461 instanceof Pl) == 0) {
                    // goto LABEL_359;
                }
                // goto LABEL_341;
            }
            // goto LABEL_300;
            // label LABEL_440:
            NativeSupport.raw(a1);
            // goto LABEL_395;
            // label LABEL_431:
            v461 = NativeSupport.raw(a1);
            // goto LABEL_436;
            // label LABEL_434:
            v461 = NativeSupport.exceptionOccurred();
            // goto LABEL_436;
            v462 = NativeSupport.exceptionOccurred();
        } else {
            v462 = NativeSupport.raw(a1);
        }
        v464 = env;
        if (Pl.class == 0) {
            // goto LABEL_440;
        }
        if ((NativeSupport.raw(a1, v462, Pl.class)) == 0) {
            if ((v462 instanceof Pl) != 0) {
                // goto LABEL_341;
            }
            // label LABEL_359:
            v401 = env;
            // goto LABEL_360;
        }
        // label LABEL_300:
        // goto LABEL_301;
        // goto LABEL_204;
        // goto LABEL_257;
        // goto LABEL_204;
        // goto LABEL_257;
        // goto LABEL_399;
        // label LABEL_389:
        v223 = NativeSupport.raw(a1);
        // goto LABEL_258;
        // label LABEL_399:
        v223 = NativeSupport.raw(a1);
        // label LABEL_258:
        v293 = env;
        if (Pl.class == 0) {
            // goto LABEL_358;
        }
        if ((NativeSupport.raw(a1, v223, Pl.class)) == 0) {
            // goto LABEL_359;
        }
        if (((int)(NativeSupport.raw(33465, v485))) != 0) {
            // label LABEL_261:
            v295 = env;
            v296 = NativeSupport.raw(a1, 3, Object.class, 0);
            v296[0] = v223;
            if (Long.class == 0) {
                // goto LABEL_277;
            }
            if (Long.class == 0) {
                // goto LABEL_277;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_277;
            }
            v302 = Long.valueOf();
            v296[1] = v302;
            if (NativeSupport.hasException()) {
                // goto LABEL_277;
            }
            v303 = Long.valueOf();
            v296[2] = v303;
            if (NativeSupport.hasException()) {
                // goto LABEL_277;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_277;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_277;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_277;
            }
            v307 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_277;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_277;
            }
            if (v307 != 0) {
                Throw();
                // label LABEL_277:
                v310 = NativeSupport.exceptionOccurred();
                // goto LABEL_298;
            }
            v438 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_277;
            v310 = NativeSupport.raw(a1);
            // label LABEL_298:
            v293 = env;
            if ((NativeSupport.raw(a1, v310, Pl.class)) == 0) {
                // goto LABEL_359;
            }
            // goto LABEL_300;
            // label LABEL_358:
            NativeSupport.raw(a1);
            // goto LABEL_359;
            // label LABEL_297:
            v310 = NativeSupport.raw(a1);
            // goto LABEL_298;
        }
        if (Object.class == 0) {
            // goto LABEL_277;
        }
        if (lookup == 0) {
            // goto LABEL_277;
        }
        v309 = Object.lookup();
        // goto LABEL_277;
        v295 = env;
        if (Class.class == 0) {
            // goto LABEL_297;
        }
        v312 = NativeSupport.raw(a1, 3, Class.class, 0);
        v295 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_297;
        }
        NativeSupport.raw(a1, v312, 0, MethodHandles.Lookup.class);
        v295 = env;
        if (String.class == 0) {
            // goto LABEL_297;
        }
        NativeSupport.raw(a1, v312, 1, String.class);
        v295 = env;
        if (MethodType.class == 0) {
            // goto LABEL_297;
        }
        NativeSupport.raw(a1, v312, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_277;
        }
        v319 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_277;
        }
        // goto LABEL_277;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_277;
        }
        v321 = env;
        if (self.findStatic == 0) {
            v310 = NativeSupport.raw(a1);
            // goto LABEL_298;
        }
        v478 = NativeSupport.raw(a1, aBxes);
        v309.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_277;
        }
        if (Pl.class == 0) {
            // label LABEL_394:
            NativeSupport.exceptionOccurred();
            // label LABEL_395:
            // goto LABEL_359;
        }
        v327 = env;
        if (Class.class == 0) {
            // goto LABEL_409;
        }
        v328 = NativeSupport.raw(a1, 3, Class.class, 0, v478, v319, MethodHandles.Lookup.class);
        v327 = env;
        if (Object.class == 0) {
            // goto LABEL_409;
        }
        NativeSupport.raw(a1, v328, 0, Object.class);
        v333 = env;
        if (Long.TYPE == 0) {
            v339 = NativeSupport.raw(a1);
            // goto LABEL_410;
        }
        v335 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v328[1] = v335;
        v328[2] = Long.TYPE;
        v338 = MethodType.methodType();
        v327 = env;
        v442 = NativeSupport.raw(a1, 3, Object.class, 0, v328);
        v442[0] = v309;
        v442[1] = "\u00c6";
        v442[2] = v338;
        v485 = InternalUtil.invokeMethodHandle();
        v485 = InternalUtil.spreadOf();
        v448 = NewGlobalRef(v485);
        v485 = sub_46EF4360ED20(a1, 33465, v448);
        // goto LABEL_261;
        // goto LABEL_296;
        // label LABEL_409:
        v339 = NativeSupport.raw(a1);
        // goto LABEL_410;
        // label LABEL_296:
        v339 = NativeSupport.exceptionOccurred();
        // label LABEL_410:
        if ((v339 instanceof Pl) == 0) {
            // goto LABEL_423;
        }
        // label LABEL_301:
        if (((int)(NativeSupport.raw(33467, v485))) != 0) {
            // goto LABEL_302;
        }
        if (Object.class == 0) {
            // goto LABEL_318;
        }
        if (lookup == 0) {
            // goto LABEL_318;
        }
        v357 = Object.lookup();
        // goto LABEL_318;
        v343 = env;
        if (Class.class == 0) {
            // goto LABEL_338;
        }
        v360 = NativeSupport.raw(a1, 3, Class.class, 0);
        v343 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_338;
        }
        NativeSupport.raw(a1, v360, 0, MethodHandles.Lookup.class);
        v343 = env;
        if (String.class == 0) {
            // goto LABEL_338;
        }
        NativeSupport.raw(a1, v360, 1, String.class);
        v343 = env;
        if (MethodType.class == 0) {
            // goto LABEL_338;
        }
        NativeSupport.raw(a1, v360, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_318;
        }
        v367 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_318;
        }
        // goto LABEL_318;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_318;
        }
        v369 = env;
        if (self.findStatic == 0) {
            v358 = NativeSupport.raw(a1);
            // goto LABEL_339;
        }
        v480 = NativeSupport.raw(a1, aBxes);
        v357.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_318;
        }
        if (Pl.class == 0) {
            // goto LABEL_394;
        }
        v375 = env;
        if (Class.class == 0) {
            // goto LABEL_420;
        }
        v376 = NativeSupport.raw(a1, 3, Class.class, 0, v480, v367, MethodHandles.Lookup.class);
        v375 = env;
        if (Object.class == 0) {
            // goto LABEL_420;
        }
        NativeSupport.raw(a1, v376, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_337:
            v387 = NativeSupport.exceptionOccurred();
            // goto LABEL_421;
        }
        v381 = env;
        if (Long.TYPE == 0) {
            v387 = NativeSupport.raw(a1);
            // goto LABEL_421;
        }
        v383 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v376[1] = v383;
        v376[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_337;
        }
        v386 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_337;
        }
        v375 = env;
        if (Object.class == 0) {
            // label LABEL_420:
            v387 = NativeSupport.raw(a1);
            // label LABEL_421:
            if ((v387 instanceof Pl) != 0) {
                // goto LABEL_342;
            }
            // label LABEL_423:
            v401 = env;
            // goto LABEL_360;
        }
        v452 = NativeSupport.raw(a1, 3, Object.class, 0, v376);
        v452[0] = v357;
        v452[1] = "\u00c6";
        v452[2] = v386;
        if (InternalUtil.class == 0) {
            // goto LABEL_337;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_337;
        }
        v485 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_337;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_337;
        }
        v485 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_337;
        }
        v458 = NewGlobalRef(v485);
        v485 = sub_46EF4360ED20(a1, 33467, v458);
        // label LABEL_302:
        v343 = env;
        if (Object.class == 0) {
            // label LABEL_338:
            v358 = NativeSupport.raw(a1);
            // goto LABEL_339;
        }
        v344 = NativeSupport.raw(a1, 3, Object.class, 0);
        v344[0] = v387;
        if (Long.class == 0) {
            // goto LABEL_318;
        }
        if (Long.class == 0) {
            // goto LABEL_318;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_318;
        }
        v350 = Long.valueOf();
        v344[1] = v350;
        if (NativeSupport.hasException()) {
            // goto LABEL_318;
        }
        v351 = Long.valueOf();
        v344[2] = v351;
        if (NativeSupport.hasException()) {
            // goto LABEL_318;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_318;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_318;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_318;
        }
        v355 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_318;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_318;
        }
        if (v355 != 0) {
            Throw();
            // label LABEL_318:
            v358 = NativeSupport.exceptionOccurred();
            // goto LABEL_339;
        }
        v440 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_318;
        v358 = NativeSupport.raw(a1);
        // label LABEL_339:
        v293 = env;
        if (Pl.class == 0) {
            // goto LABEL_358;
        }
        if ((NativeSupport.raw(a1, v358, Pl.class)) == 0) {
            // goto LABEL_359;
        }
        // label LABEL_341:
        // label LABEL_342:
        if (((int)(NativeSupport.raw(33468, v485))) == 0) {
            v405 = Object.lookup();
            return false;
            v407 = new Class[3];
            v407[0] = MethodHandles.Lookup.class;
            v407[1] = String.class;
            v407[2] = MethodType.class;
            v414 = MethodType.methodType();
            return false;
            v405.findStatic();
            return false;
            v419 = new Class[3];
            v419[0] = Object.class;
            v419[1] = Long.TYPE;
            v419[2] = Long.TYPE;
            v428 = MethodType.methodType();
            v430 = new Object[3];
            v430[0] = v405;
            v430[1] = "\u00c6";
            v430[2] = v428;
            v485 = InternalUtil.invokeMethodHandle();
            v485 = InternalUtil.spreadOf();
            v436 = NewGlobalRef(v485);
            v485 = sub_46EF4360ED20(a1, 33468, v436);
        }
        v390 = new Object[3];
        v390[0] = v358;
        v395 = Long.valueOf();
        v390[1] = v395;
        v396 = Long.valueOf();
        v390[2] = v396;
        v400 = InternalUtil.invokeSpread();
        if (v400 != 0) {
            v401 = env;
            // label LABEL_360:
            NativeSupport.raw(a1);
            return false;
        }
        // goto LABEL_354;
    }

    // native EA: 0x46ef3b5f3b50  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean Q(Object[] arg0) {
            byte v13;
            long v20;
            long v21;
            long v23;
            long v25;
            long v31;
            long v32;
            long v36;
            byte v38;
            long v41;
            long v43;
            long v44;
            long v50;
            long v52;
            long v54;
            long v56;
            long v58;
            long v64;
            long v68;
            long v75;
            long v78;
            long v83;
            long v87;
            long v89;
            long v95;
            long v98;
            long v100;
            long v101;
            long v107;
            long v108;
            long v112;
            long v114;
            long v115;
            long v117;
            long v119;
            long v126;
            long v128;
            long v133;
            long v134;
            long v139;
            long v141;
            long v145;
            long v146;
            byte v148;
            long v150;
            long v156;
            long v157;
            long v161;
            long v162;
            long v167;
            long v169;
            long v176;
            long v181;
            long v184;
            long v192;
            long v194;
            long v200;
            long v202;
            long v207;
            long v213;
            long v216;
            long v218;
            long v220;
            long v221;
            long v227;
            long v229;
            long v233;
            long v236;
            long v242;
            long v246;
            long v248;
            long v254;
            long v256;
            long v261;
            long v264;
            long v266;
            long v270;
            long v274;
            long v276;
            long v277;

        if (arg0 == 0) {
            // goto LABEL_135;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_136;
        }
        if ((arg0[1] instanceof wX) == 0) {
            // label LABEL_47:
            // goto LABEL_136;
        }
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        v13 = arg0[2] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_47;
        }
        if (arg0[2] == 0) {
            // label LABEL_135:
            // label LABEL_136:
            return false;
        }
        arg0[2].longValue();
        if (self == 0) {
            v20 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_81;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_51;
            }
        }
        if (j2.class == 0) {
            // goto LABEL_51;
        }
        v20 = env;
        if (self.i == 0) {
            // goto LABEL_81;
        }
        v21 = NativeSupport.raw(a1, self, self.i);
        if (NativeSupport.hasException()) {
            // goto LABEL_51;
        }
        if (((int)(NativeSupport.raw(33469, v274))) != 0) {
            // goto LABEL_21;
        }
        if (Object.class == 0) {
            // goto LABEL_51;
        }
        if (lookup == 0) {
            // goto LABEL_51;
        }
        v56 = Object.lookup();
        // goto LABEL_51;
        v23 = env;
        if (Class.class == 0) {
            // goto LABEL_170;
        }
        v58 = NativeSupport.raw(a1, 3, Class.class, 0);
        v23 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_170;
        }
        NativeSupport.raw(a1, v58, 0, MethodHandles.Lookup.class);
        v23 = env;
        if (String.class == 0) {
            // goto LABEL_170;
        }
        NativeSupport.raw(a1, v58, 1, String.class);
        v23 = env;
        if (MethodType.class == 0) {
            // goto LABEL_170;
        }
        NativeSupport.raw(a1, v58, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_51;
        }
        v64 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_51;
        }
        if (j2.class == 0) {
            // goto LABEL_51;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_51;
        }
        v68 = env;
        if (self.findStatic == 0) {
            v54 = NativeSupport.raw(a1);
            // label LABEL_82:
            v98 = env;
            if (Pl.class == 0) {
                // goto LABEL_139;
            }
            if ((NativeSupport.raw(a1, v54, Pl.class)) != 0) {
                // label LABEL_84:
                if (((int)(NativeSupport.raw(33471, v274))) != 0) {
                    // goto LABEL_85;
                }
                if (Object.class == 0) {
                    // goto LABEL_99;
                }
                if (lookup == 0) {
                    // goto LABEL_99;
                }
                v117 = Object.lookup();
                // goto LABEL_99;
                v100 = env;
                if (Class.class == 0) {
                    // goto LABEL_119;
                }
                v119 = NativeSupport.raw(a1, 3, Class.class, 0);
                v100 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_119;
                }
                NativeSupport.raw(a1, v119, 0, MethodHandles.Lookup.class);
                v100 = env;
                if (String.class == 0) {
                    // goto LABEL_119;
                }
                NativeSupport.raw(a1, v119, 1, String.class);
                v100 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_119;
                }
                NativeSupport.raw(a1, v119, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_99;
                }
                v126 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_99;
                }
                // goto LABEL_99;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_99;
                }
                v128 = env;
                if (self.findStatic == 0) {
                    v115 = NativeSupport.raw(a1);
                    // goto LABEL_120;
                }
                v266 = NativeSupport.raw(a1, aBxes);
                v117.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_99:
                    v115 = NativeSupport.exceptionOccurred();
                    // goto LABEL_120;
                }
                if (Pl.class == 0) {
                    v161 = NativeSupport.exceptionOccurred();
                    // goto LABEL_134;
                }
                v133 = env;
                v134 = NativeSupport.raw(a1, 3, Class.class, 0, v266, v126);
                v133 = env;
                NativeSupport.raw(a1, v134, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_118;
                }
                v139 = env;
                if (Long.TYPE == 0) {
                    v146 = NativeSupport.raw(a1);
                    // goto LABEL_190;
                }
                v141 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v134[1] = v141;
                v134[2] = Long.TYPE;
                // label LABEL_118:
                // label LABEL_190:
                v148 = v146 instanceof Pl;
                // goto LABEL_122;
                v133 = env;
                v207 = NativeSupport.raw(a1, 3, Object.class, 0, v134);
                v207[0] = v117;
                v207[1] = "\u00c6";
                v207[2] = v145;
                v274 = InternalUtil.invokeMethodHandle();
                v274 = InternalUtil.spreadOf();
                v213 = NewGlobalRef(v274);
                v274 = sub_46EF4360ED20(a1, 33471, v213);
                // label LABEL_85:
                v100 = env;
                v101 = NativeSupport.raw(a1, 3, Object.class, 0);
                v101[0] = v146;
                if (Long.class == 0) {
                    // goto LABEL_99;
                }
                if (Long.class == 0) {
                    // goto LABEL_99;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_99;
                }
                v107 = Long.valueOf();
                v101[1] = v107;
                if (NativeSupport.hasException()) {
                    // goto LABEL_99;
                }
                v108 = Long.valueOf();
                v101[2] = v108;
                if (NativeSupport.hasException()) {
                    // goto LABEL_99;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_99;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_99;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_99;
                }
                v112 = InternalUtil.invokeSpread();
                v114 = env;
                if (NativeSupport.hasException()) {
                    v115 = NativeSupport.raw(a1);
                    // goto LABEL_120;
                }
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_99;
                }
                if (v112 != 0) {
                    Throw(v112);
                    // goto LABEL_99;
                }
                v202 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_99;
                v115 = NativeSupport.raw(a1);
                // label LABEL_120:
                v98 = env;
                v148 = NativeSupport.raw(a1, v115, Pl.class);
                // goto LABEL_122;
                // label LABEL_139:
                NativeSupport.raw(a1);
                // goto LABEL_140;
                // label LABEL_119:
                v115 = NativeSupport.raw(a1);
                // goto LABEL_120;
                // goto LABEL_118;
                v146 = NativeSupport.raw(a1);
                // goto LABEL_190;
            }
            // goto LABEL_140;
        }
        NativeSupport.raw(a1, aBxes);
        v276 = v56.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_51;
        }
        if (Boolean.class == 0) {
            // goto LABEL_51;
        }
        v20 = env;
        if (Boolean.TYPE == 0) {
            // label LABEL_81:
            v54 = NativeSupport.raw(a1);
            // goto LABEL_82;
        }
        v277 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v23 = env;
        if (Class.class == 0) {
            // goto LABEL_170;
        }
        v75 = NativeSupport.raw(a1, 4, Class.class, 0);
        v23 = env;
        if (Object.class == 0) {
            // goto LABEL_170;
        }
        NativeSupport.raw(a1, v75, 0, Object.class);
        v78 = env;
        NativeSupport.raw(a1, v75, 1, Object.class);
        if (Long.class == 0) {
            // label LABEL_51:
            v54 = NativeSupport.exceptionOccurred();
            // goto LABEL_82;
        }
        v20 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_81;
        }
        v83 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v75[2] = v83;
        v75[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_51;
        }
        v87 = MethodType.class.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_51;
        }
        v23 = env;
        if (Object.class == 0) {
            // goto LABEL_170;
        }
        v89 = NativeSupport.raw(a1, 3, Object.class, 0, v75, v64);
        v89[0] = v56;
        v89[1] = "\u00f8";
        v89[2] = v87;
        if (InternalUtil.class == 0) {
            // goto LABEL_51;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_51;
        }
        v274 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_51;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_51;
        }
        v274 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_51;
        }
        v95 = NewGlobalRef(v274);
        v274 = sub_46EF4360ED20(a1, 33469, v95);
        // label LABEL_21:
        v23 = env;
        if (Object.class == 0) {
            // label LABEL_170:
            v54 = NativeSupport.raw(a1);
            // goto LABEL_82;
        }
        v25 = NativeSupport.raw(a1, 4, Object.class, 0);
        v25[0] = v21;
        v25[1] = arg0[1];
        if (Long.class == 0) {
            // goto LABEL_51;
        }
        if (Long.class == 0) {
            // goto LABEL_51;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_51;
        }
        v31 = Long.valueOf();
        v25[2] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_51;
        }
        v32 = Long.valueOf();
        v25[3] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_51;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_51;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_51;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_51;
        }
        v36 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_51;
        }
        if (Boolean.class == 0) {
            // goto LABEL_51;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_51;
        }
        v38 = v36.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_51;
        }
        if (v38 != 0) {
            return false;
        }
        if (arg0.length <= 0) {
            // goto LABEL_192;
        }
        v41 = env;
        if (tt.class == 0) {
            // goto LABEL_223;
        }
        if ((NativeSupport.raw(a1, arg0[0], tt.class)) == 0) {
            // label LABEL_192:
            v41 = env;
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // goto LABEL_194;
            // label LABEL_223:
            v216 = NativeSupport.raw(a1);
            // goto LABEL_224;
        }
        if (((int)(NativeSupport.raw(33470, v274))) != 0) {
            // goto LABEL_39;
        }
        if (Object.class == 0) {
            // goto LABEL_194;
        }
        if (lookup == 0) {
            // goto LABEL_194;
        }
        v218 = Object.lookup();
        // goto LABEL_194;
        v220 = env;
        if (Class.class == 0) {
            // goto LABEL_233;
        }
        v221 = NativeSupport.raw(a1, 3, Class.class, 0);
        v220 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_233;
        }
        NativeSupport.raw(a1, v221, 0, MethodHandles.Lookup.class);
        v220 = env;
        if (String.class == 0) {
            // goto LABEL_233;
        }
        NativeSupport.raw(a1, v221, 1, String.class);
        v220 = env;
        if (MethodType.class == 0) {
            // goto LABEL_233;
        }
        NativeSupport.raw(a1, v221, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_194;
        }
        v227 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_194;
        }
        // goto LABEL_194;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_194;
        }
        v229 = env;
        if (self.findStatic == 0) {
            v216 = NativeSupport.raw(a1);
            // goto LABEL_224;
        }
        v270 = NativeSupport.raw(a1, aBxes);
        v276 = v218.findStatic();
        // goto LABEL_194;
        v220 = env;
        if (Class.class == 0) {
            // goto LABEL_233;
        }
        v233 = NativeSupport.raw(a1, 4, Class.class, 0, v270, v227);
        v220 = env;
        if (Object.class == 0) {
            // goto LABEL_233;
        }
        NativeSupport.raw(a1, v233, 0, Object.class);
        v236 = env;
        NativeSupport.raw(a1, v233, 1, Object.class);
        if (Long.class == 0) {
            // label LABEL_194:
            v216 = NativeSupport.exceptionOccurred();
            // label LABEL_224:
            v256 = env;
            if (Pl.class == 0) {
                // label LABEL_232:
                NativeSupport.raw(a1);
                // goto LABEL_140;
            }
            if ((NativeSupport.raw(a1, v216, Pl.class)) != 0) {
                // goto LABEL_84;
            }
            if ((v216 instanceof Pl) != 0) {
                // goto LABEL_123;
            }
            // label LABEL_140:
            v162 = env;
            // goto LABEL_141;
        }
        v41 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_223;
        }
        v242 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v233[2] = v242;
        v233[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_194;
        }
        v246 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_194;
        }
        v220 = env;
        if (Object.class == 0) {
            // label LABEL_233:
            v216 = NativeSupport.raw(a1);
            // goto LABEL_224;
        }
        v248 = NativeSupport.raw(a1, 3, Object.class, 0, v233);
        v248[0] = v218;
        v248[1] = "\u00f8";
        v248[2] = v246;
        if (InternalUtil.class == 0) {
            // goto LABEL_194;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_194;
        }
        v274 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_45;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_45;
        }
        v274 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_45;
        }
        v254 = NewGlobalRef(v274);
        v274 = sub_46EF4360ED20(a1, 33470, v254);
        // label LABEL_39:
        v43 = env;
        if (Object.class == 0) {
            v52 = NativeSupport.raw(a1);
            // goto LABEL_229;
        }
        v44 = NativeSupport.raw(a1, 4, Object.class, 0);
        v44[0] = arg0[0];
        v44[1] = arg0[1];
        if (Long.class == 0) {
            // goto LABEL_45;
        }
        if (Long.class == 0) {
            // goto LABEL_45;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_45;
        }
        v50 = Long.valueOf();
        v44[2] = v50;
        // label LABEL_45:
        v52 = NativeSupport.exceptionOccurred();
        // goto LABEL_229;
        v261.method();
        v264 = env;
        if ((NativeSupport.raw(a1)) == 0) {
            return false;
        }
        // goto LABEL_45;
        v52 = NativeSupport.raw(a1);
        // label LABEL_229:
        v256 = env;
        if (Pl.class == 0) {
            // goto LABEL_232;
        }
        if ((NativeSupport.raw(a1, v52, Pl.class)) != 0) {
            // goto LABEL_84;
        }
        v148 = v52 instanceof Pl;
        // label LABEL_122:
        if (v148 == 0) {
            // goto LABEL_140;
        }
        // label LABEL_123:
        if (((int)(NativeSupport.raw(33472, v274))) == 0) {
            v167 = Object.lookup();
            return false;
            v169 = new Class[3];
            v169[0] = MethodHandles.Lookup.class;
            v169[1] = String.class;
            v169[2] = MethodType.class;
            v176 = MethodType.methodType();
            return false;
            v167.findStatic();
            return false;
            v181 = new Class[3];
            v184 = env;
            NativeSupport.raw(a1, v181, 0, Object.class);
            v181[1] = Long.TYPE;
            v181[2] = Long.TYPE;
            v192 = MethodType.methodType();
            v194 = new Object[3];
            v194[0] = v167;
            v194[1] = "\u00c6";
            v194[2] = v192;
            v274 = InternalUtil.invokeMethodHandle();
            v274 = InternalUtil.spreadOf();
            v200 = NewGlobalRef(v274);
            v274 = sub_46EF4360ED20(a1, 33472, v200);
        }
        v150 = new Object[3];
        v150[0] = v52;
        v156 = Long.valueOf();
        v150[1] = v156;
        v157 = Long.valueOf();
        v150[2] = v157;
        v161 = InternalUtil.invokeSpread();
        if (v161 != 0) {
            // label LABEL_134:
            v162 = env;
            // label LABEL_141:
            NativeSupport.raw(a1, v161);
            return false;
        }
        // goto LABEL_135;
    }

    // native EA: 0x46ef3b5f66a0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void p(Object[] arg0) {
            byte v13;
            long v20;
            long v25;
            long v26;
            long v30;
            long v34;
            long v40;
            long v41;
            long v45;
            long v49;
            long v55;
            long v57;
            long v58;
            long v64;
            long v67;
            long v72;
            long v76;
            long v82;
            long v85;
            long v87;
            long v93;
            long v95;
            long v96;
            long v98;
            long v99;
            long v105;
            long v106;
            long v110;
            long v114;
            long v119;
            long v120;
            long v121;
            long v125;
            byte v127;
            long v130;
            long v133;
            long v135;
            long v139;
            long v140;
            long v146;
            long v147;
            long v151;
            long v153;
            long v154;
            long v156;
            long v157;
            byte v161;
            long v163;
            long v165;
            long v171;
            long v180;
            long v186;
            long v188;
            long v194;
            long v196;
            long v198;
            long v199;
            long v205;
            long v209;
            long v215;
            long v218;
            long v223;
            long v225;
            long v231;
            long v233;
            long v236;
            long v240;
            long v242;
            long v247;
            long v248;
            long v253;
            long v255;
            long v259;
            long v260;
            long v262;
            long v264;
            long v270;
            long v271;
            long v275;
            long v278;
            long v280;
            long v287;
            long v292;
            long v295;
            long v303;
            long v305;
            long v311;
            long v313;
            long v315;
            long v317;
            long v320;
            long v325;
            long v334;
            long v337;
            long v342;
            long v345;
            long v350;
            long v352;
            long v356;
            long v359;
            long v365;
            long v371;
            long v378;
            long v383;
            long v385;
            long v391;
            long v393;
            long v399;
            long v402;
            long v412;
            long v413;
            long v414;
            long v415;
            long v416;

        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_5;
        }
        if ((arg0[1] instanceof wX) == 0) {
            // label LABEL_58:
            // label LABEL_5:
            return;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v13 = arg0[0] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_58;
        }
        if (arg0[0] == 0) {
            // goto LABEL_245;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(33473, v412))) == 0) {
            v413 = Object.lookup();
            return;
            v64 = new Class[3];
            v67 = env;
            NativeSupport.raw(a1, v64, 0, MethodHandles.Lookup.class);
            v64[1] = String.class;
            v64[2] = MethodType.class;
            v72 = MethodType.methodType();
            v413 = v413.findStatic();
            return;
            v76 = new Class[2];
            v82 = GetStaticObjectField(Long.class);
            v76[0] = v82;
            v76[1] = Long.TYPE;
            v85 = MethodType.methodType();
            v87 = new Object[3];
            v87[0] = v413;
            v87[1] = "\u00c6";
            v87[2] = v85;
            v412 = InternalUtil.invokeMethodHandle();
            v412 = InternalUtil.spreadOf();
            v93 = NewGlobalRef(v412);
            v412 = sub_46EF4360ED20(a1, 33473, v93);
        }
        v20 = new Object[2];
        v25 = Long.valueOf();
        v20[0] = v25;
        v26 = Long.valueOf();
        v20[1] = v26;
        v30 = InternalUtil.invokeSpread();
        if (v30 != 0) {
            // goto LABEL_30;
        }
        if (self == 0) {
            v95 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_131;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
        }
        if (j2.class == 0) {
            // label LABEL_132:
            v135 = NativeSupport.exceptionOccurred();
            // goto LABEL_133;
        }
        v95 = env;
        if (self.T == 0) {
            // label LABEL_131:
            v135 = NativeSupport.raw(a1);
            // goto LABEL_133;
        }
        v96 = NativeSupport.raw(a1, self, self.T);
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        if (((int)(NativeSupport.raw(33474, v412))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_126;
            }
            if (lookup == 0) {
                // goto LABEL_126;
            }
            v196 = Object.lookup();
            // goto LABEL_126;
            v198 = env;
            if (Class.class == 0) {
                // goto LABEL_344;
            }
            v199 = NativeSupport.raw(a1, 3, Class.class, 0);
            v198 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_344;
            }
            NativeSupport.raw(a1, v199, 0, MethodHandles.Lookup.class);
            v198 = env;
            if (String.class == 0) {
                // goto LABEL_344;
            }
            NativeSupport.raw(a1, v199, 1, String.class);
            v198 = env;
            if (MethodType.class == 0) {
                // goto LABEL_344;
            }
            NativeSupport.raw(a1, v199, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_126;
            }
            v205 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            if (j2.class == 0) {
                // goto LABEL_126;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_126;
            }
            v209 = env;
            if (self.findStatic == 0) {
                // goto LABEL_345;
            }
            NativeSupport.raw(a1, aBxes);
            v414 = v196.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            if (Long.class == 0) {
                // goto LABEL_126;
            }
            v215 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_346;
            }
            v415 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v198 = env;
            if (Class.class == 0) {
                // goto LABEL_344;
            }
            v218 = NativeSupport.raw(a1, 3, Class.class, 0);
            v198 = env;
            if (Object.class == 0) {
                // goto LABEL_344;
            }
            NativeSupport.raw(a1, v218, 0, Object.class);
            v218[1] = Long.TYPE;
            v218[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_126;
            }
            v223 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            v198 = env;
            if (Object.class == 0) {
                // goto LABEL_344;
            }
            v225 = NativeSupport.raw(a1, 3, Object.class, 0, v218, v205);
            v225[0] = v196;
            v225[1] = "\u00f8";
            v225[2] = v223;
            if (InternalUtil.class == 0) {
                // goto LABEL_126;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_126;
            }
            v412 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_126;
            }
            v412 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            v231 = NewGlobalRef(v412);
            v412 = sub_46EF4360ED20(a1, 33474, v231);
        }
        v98 = env;
        if (Object.class == 0) {
            // label LABEL_278:
            v135 = NativeSupport.raw(a1);
            // label LABEL_133:
            v133 = env;
            if ((NativeSupport.raw(a1, v135, Pl.class)) == 0) {
                v157 = env;
                // label LABEL_153:
                v161 = NativeSupport.raw(a1, v135, Pl.class);
                // goto LABEL_232;
            }
            // label LABEL_135:
            if (((int)(NativeSupport.raw(33476, v412))) != 0) {
                // goto LABEL_136;
            }
            if (Object.class == 0) {
                // goto LABEL_151;
            }
            if (lookup == 0) {
                // goto LABEL_151;
            }
            v156 = Object.lookup();
            // goto LABEL_151;
            v139 = env;
            if (Class.class == 0) {
                // goto LABEL_229;
            }
            v233 = NativeSupport.raw(a1, 3, Class.class, 0);
            v139 = env;
            // label LABEL_229:
            v154 = NativeSupport.raw(a1);
            // goto LABEL_230;
            NativeSupport.raw(a1, v233, 2, v236);
            if (methodType == 0) {
                // goto LABEL_151;
            }
            v240 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_151;
            }
            // goto LABEL_151;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_151;
            }
            v242 = env;
            if (self.findStatic == 0) {
                v154 = NativeSupport.raw(a1);
                // goto LABEL_230;
            }
            v402 = NativeSupport.raw(a1, aBxes);
            v156.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_151;
            }
            if (Pl.class == 0) {
                v275 = NativeSupport.exceptionOccurred();
                // goto LABEL_244;
            }
            v247 = env;
            v248 = NativeSupport.raw(a1, 3, Class.class, 0, v402, v240);
            v247 = env;
            NativeSupport.raw(a1, v248, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_228;
            }
            v253 = env;
            if (Long.TYPE == 0) {
                v260 = NativeSupport.raw(a1);
                // goto LABEL_356;
            }
            v255 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v248[1] = v255;
            v248[2] = Long.TYPE;
            // label LABEL_228:
            // label LABEL_356:
            v157 = env;
            // goto LABEL_153;
            v247 = env;
            v393 = NativeSupport.raw(a1, 3, Object.class, 0, v248);
            v393[0] = v156;
            v393[1] = "\u00c6";
            v393[2] = v259;
            v412 = InternalUtil.invokeMethodHandle();
            v412 = InternalUtil.spreadOf();
            v399 = NewGlobalRef(v412);
            v412 = sub_46EF4360ED20(a1, 33476, v399);
            // label LABEL_136:
            v139 = env;
            v140 = NativeSupport.raw(a1, 3, Object.class, 0);
            v140[0] = v260;
            v146 = Long.valueOf();
            v140[1] = v146;
            v147 = Long.valueOf();
            v140[2] = v147;
            v151 = InternalUtil.invokeSpread();
            v153 = env;
            if (NativeSupport.hasException()) {
                v154 = NativeSupport.raw(a1);
                // label LABEL_230:
                v262 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_155;
                }
                v161 = NativeSupport.raw(a1, v154, Pl.class);
                // label LABEL_232:
                if (v161 == 0) {
                    // goto LABEL_155;
                }
                // goto LABEL_233;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v151 != 0) {
                    Throw(v151);
                } else {
                    v313 = env;
                    if (NullPointerException.class == 0) {
                        v154 = NativeSupport.raw(a1);
                        // goto LABEL_230;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_151:
            v154 = NativeSupport.exceptionOccurred();
            // goto LABEL_230;
            // goto LABEL_229;
            // goto LABEL_228;
            v260 = NativeSupport.raw(a1);
            // goto LABEL_356;
            // label LABEL_154:
            NativeSupport.raw(a1);
            // label LABEL_155:
            Throw(v154);
            return;
        }
        v99 = NativeSupport.raw(a1, 3, Object.class, 0);
        v99[0] = arg0[1];
        if (Long.class == 0) {
            // goto LABEL_132;
        }
        if (Long.class == 0) {
            // goto LABEL_132;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_132;
        }
        v105 = Long.valueOf();
        v99[1] = v105;
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        v106 = Long.valueOf();
        v99[2] = v106;
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_132;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_132;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_132;
        }
        v110 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        if (Long.class == 0) {
            // goto LABEL_132;
        }
        if (self.longValue == 0) {
            // goto LABEL_132;
        }
        v110.longValue();
        if (NativeSupport.hasException()) {
            // label LABEL_126:
            v130 = NativeSupport.exceptionOccurred();
            // goto LABEL_127;
        }
        if (((int)(NativeSupport.raw(33475, v412))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_126;
            }
            if (lookup == 0) {
                // goto LABEL_126;
            }
            v413 = Object.lookup();
            // goto LABEL_126;
            v198 = env;
            if (Class.class == 0) {
                // goto LABEL_344;
            }
            v359 = NativeSupport.raw(a1, 3, Class.class, 0);
            v198 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_344;
            }
            NativeSupport.raw(a1, v359, 0, MethodHandles.Lookup.class);
            v198 = env;
            if (String.class == 0) {
                // goto LABEL_344;
            }
            NativeSupport.raw(a1, v359, 1, String.class);
            v198 = env;
            if (MethodType.class == 0) {
                // goto LABEL_344;
            }
            NativeSupport.raw(a1, v359, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_126;
            }
            v365 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            // goto LABEL_126;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_126;
            }
            v209 = env;
            NativeSupport.raw(a1, aBxes);
            v415 = v413.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            if (Boolean.class == 0) {
                // goto LABEL_126;
            }
            v215 = env;
            v416 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v198 = env;
            v371 = NativeSupport.raw(a1, 4, Class.class, 0);
            v198 = env;
            NativeSupport.raw(a1, v371, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_126;
            }
            v215 = env;
            v378 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v371[1] = v378;
            v371[2] = Long.TYPE;
            v371[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_126;
            }
            v383 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            v198 = env;
            v385 = NativeSupport.raw(a1, 3, Object.class, 0, v371, v365);
            v385[0] = v413;
            v385[1] = "\u00f8";
            v385[2] = v383;
            if (InternalUtil.class == 0) {
                // goto LABEL_126;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_126;
            }
            v412 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_126;
            }
            v412 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            v391 = NewGlobalRef(v412);
            v412 = sub_46EF4360ED20(a1, 33475, v391);
            // goto LABEL_105;
            // goto LABEL_344;
            // goto LABEL_346;
            // label LABEL_344:
            v130 = NativeSupport.raw(a1);
            // goto LABEL_127;
            // label LABEL_346:
            v130 = NativeSupport.raw(a1);
            // label LABEL_127:
            v133 = env;
            if ((NativeSupport.raw(a1, v130, Pl.class)) == 0) {
                if ((v130 instanceof Pl) == 0) {
                    // goto LABEL_155;
                }
                // label LABEL_233:
                if (((int)(NativeSupport.raw(33477, v412))) == 0) {
                    v278 = Object.lookup();
                    return;
                    v280 = new Class[3];
                    v280[0] = MethodHandles.Lookup.class;
                    v280[1] = String.class;
                    v280[2] = MethodType.class;
                    v287 = MethodType.methodType();
                    return;
                    v278.findStatic();
                    return;
                    v292 = new Class[3];
                    v295 = env;
                    NativeSupport.raw(a1, v292, 0, Object.class);
                    v292[1] = Long.TYPE;
                    v292[2] = Long.TYPE;
                    v303 = MethodType.methodType();
                    v305 = new Object[3];
                    v305[0] = v278;
                    v305[1] = "\u00c6";
                    v305[2] = v303;
                    v412 = InternalUtil.invokeMethodHandle();
                    v412 = InternalUtil.spreadOf();
                    v311 = NewGlobalRef(v412);
                    v412 = sub_46EF4360ED20(a1, 33477, v311);
                }
                v264 = new Object[3];
                v264[0] = v130;
                v270 = Long.valueOf();
                v264[1] = v270;
                v271 = Long.valueOf();
                v264[2] = v271;
                v275 = InternalUtil.invokeSpread();
                if (v275 != 0) {
                    // label LABEL_244:
                    Throw(v275);
                    return;
                }
                // label LABEL_245:
                return;
            }
            // goto LABEL_135;
            // goto LABEL_154;
            // label LABEL_345:
            v130 = NativeSupport.raw(a1);
            // goto LABEL_127;
        }
        // label LABEL_105:
        v98 = env;
        if (Object.class == 0) {
            // goto LABEL_278;
        }
        v114 = NativeSupport.raw(a1, 4, Object.class, 0);
        v114[0] = v96;
        if (Long.class == 0) {
            // goto LABEL_132;
        }
        if (Long.class == 0) {
            // goto LABEL_132;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_132;
        }
        v119 = Long.valueOf();
        v114[1] = v119;
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        v120 = Long.valueOf();
        v114[2] = v120;
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        v121 = Long.valueOf();
        v114[3] = v121;
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_132;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_132;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_132;
        }
        v125 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        if (Boolean.class == 0) {
            // goto LABEL_132;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_132;
        }
        v127 = v125.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        if (v127 == 0) {
            return;
        }
        // label LABEL_30:
        if (((int)(NativeSupport.raw(33478, v412))) == 0) {
            v163 = Object.lookup();
            return;
            v165 = new Class[3];
            v165[0] = MethodHandles.Lookup.class;
            v165[1] = String.class;
            v165[2] = MethodType.class;
            v171 = MethodType.methodType();
            return;
            v414 = v163.findStatic();
            v180 = new Class[3];
            v180[0] = Object.class;
            v180[1] = Long.TYPE;
            v180[2] = Long.TYPE;
            v186 = MethodType.methodType();
            v188 = new Object[3];
            v188[0] = v163;
            v188[1] = "\u00f8";
            v188[2] = v186;
            v412 = InternalUtil.invokeMethodHandle();
            v412 = InternalUtil.spreadOf();
            v194 = NewGlobalRef(v412);
            v412 = sub_46EF4360ED20(a1, 33478, v194);
        }
        v34 = new Object[3];
        v34[0] = arg0[1];
        v40 = Long.valueOf();
        v34[1] = v40;
        v41 = Long.valueOf();
        v34[2] = v41;
        v45 = InternalUtil.invokeSpread();
        v45.longValue();
        if (((int)(NativeSupport.raw(33479, v412))) == 0) {
            v315 = Object.lookup();
            return;
            v317 = new Class[3];
            v320 = env;
            NativeSupport.raw(a1, v317, 0, MethodHandles.Lookup.class);
            v317[1] = String.class;
            v317[2] = MethodType.class;
            v325 = MethodType.methodType();
            v315.findStatic();
            v334 = new Class[4];
            v337 = env;
            NativeSupport.raw(a1, v334, 0, Object.class);
            v342 = env;
            v345 = NativeSupport.raw(a1, Long.class);
            v334[1] = v345;
            v334[2] = Long.TYPE;
            v334[3] = Long.TYPE;
            v350 = MethodType.methodType();
            v352 = new Object[3];
            v352[0] = v315;
            v352[1] = "\u00f8";
            v352[2] = v350;
            v412 = InternalUtil.invokeMethodHandle();
            v412 = InternalUtil.spreadOf();
            v356 = NewGlobalRef(v412);
            v412 = sub_46EF4360ED20(a1, 33479, v356);
        }
        v49 = new Object[4];
        v49[0] = self.b;
        v55 = Long.valueOf();
        v49[1] = v55;
        v57 = Long.valueOf();
        v49[2] = v57;
        v58 = Long.valueOf();
        v49[3] = v58;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3b5fac80  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean b(Object[] arg0) {
            byte v11;
            long v14;
            byte v19;
            long v25;
            long v31;
            long v32;
            long v33;
            long v37;
            long v39;
            long v42;
            long v45;
            long v54;
            long v59;
            long v61;
            long v63;
            long v69;
            long v72;
            long v73;
            long v79;
            long v80;
            long v81;
            long v85;
            byte v87;
            long v89;
            long v91;
            long v97;
            long v99;
            long v104;
            long v106;
            long v112;
            long v115;
            long v117;
            long v122;
            long v123;
            long v125;
            long v127;
            long v128;
            long v134;
            long v135;
            long v139;
            long v141;
            long v142;
            long v144;
            long v146;
            long v149;
            long v153;
            long v155;
            long v160;
            long v161;
            long v166;
            long v168;
            long v171;
            long v172;
            long v175;
            long v176;
            long v182;
            long v183;
            long v187;
            long v189;
            long v190;
            long v192;
            long v193;
            byte v195;
            long v197;
            long v198;
            long v200;
            long v201;
            long v205;
            long v207;
            long v212;
            long v213;
            long v218;
            long v220;
            long v223;
            long v224;
            long v226;
            long v227;
            long v229;
            long v232;
            long v238;
            long v239;
            long v243;
            long v248;
            long v250;
            long v257;
            long v262;
            long v269;
            long v272;
            long v274;
            long v280;
            long v282;
            long v285;
            long v287;
            long v293;
            long v294;
            long v298;
            byte v300;
            long v304;
            long v307;
            long v313;
            long v318;
            long v328;
            long v330;
            long v336;
            long v339;
            long v345;
            long v346;
            long v352;
            long v354;
            long v360;
            long v366;
            long v376;
            long v378;
            long v384;
            long v387;
            long v392;
            long v393;
            long v399;
            long v401;
            long v407;
            long v412;
            long v422;
            long v424;
            long v430;
            long v434;
            long v440;
            long v441;
            long v445;
            long v447;
            long v454;
            long v462;
            long v471;
            long v473;
            long v477;
            long v480;
            long v485;
            long v486;
            long v490;
            long v493;
            long v495;
            long v497;
            long v504;
            long v510;
            long v513;
            long v519;
            long v522;
            long v528;
            long v532;
            long v538;
            long v540;
            long v543;
            long v548;
            long v552;
            long v554;
            long v560;
            long v565;
            long v566;
            long v580;
            long v581;
            long v582;
            long v583;
            long v584;
            long v585;

        if (arg0 == 0) {
            // goto LABEL_220;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_221;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // goto LABEL_32;
        }
        if (arg0[1] == 0) {
            // label LABEL_220:
            // label LABEL_221:
            return false;
        }
        v14 = arg0[1].longValue();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof bf) == 0) {
            // goto LABEL_33;
        }
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        v19 = arg0[2] instanceof wX;
        if (v19 == 0) {
            // label LABEL_32:
            // label LABEL_33:
            // goto LABEL_221;
        }
        if (((int)(NativeSupport.raw(33480, v580))) == 0) {
            v581 = Object.lookup();
            v42 = new Class[3];
            v45 = env;
            NativeSupport.raw(a1, v42, 0, MethodHandles.Lookup.class);
            v42[1] = String.class;
            v42[2] = MethodType.class;
            v583 = MethodType.methodType();
            v581 = v581.findStatic();
            return false;
            v54 = new Class[2];
            v54[0] = Long.TYPE;
            v59 = env;
            NativeSupport.raw(a1, v54, 1, Long.TYPE);
            v61 = MethodType.methodType();
            v63 = new Object[3];
            v63[0] = v581;
            v63[1] = "\u00c6";
            v63[2] = v61;
            v580 = InternalUtil.invokeMethodHandle();
            v580 = InternalUtil.spreadOf();
            v69 = NewGlobalRef(v580);
            v580 = sub_46EF4360ED20(a1, 33480, v69);
        }
        v25 = new Object[2];
        v31 = Long.valueOf();
        v32 = env;
        NativeSupport.raw(a1, v25, 0, v31);
        v33 = Long.valueOf();
        v25[1] = v33;
        v37 = InternalUtil.invokeSpread();
        if (arg0.length <= 3) {
            v39 = env;
            NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
            // label LABEL_81:
            v89 = NativeSupport.exceptionOccurred();
            // goto LABEL_110;
            // goto LABEL_108;
        }
        if (((int)(NativeSupport.raw(33481, v580))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_81;
            }
            if (lookup == 0) {
                // goto LABEL_81;
            }
            v581 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            if (CallSite.class == 0) {
                // goto LABEL_81;
            }
            v72 = env;
            if (Class.class == 0) {
                // goto LABEL_109;
            }
            v91 = NativeSupport.raw(a1, 3, Class.class, 0);
            v72 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_109;
            }
            NativeSupport.raw(a1, v91, 0, MethodHandles.Lookup.class);
            v72 = env;
            if (String.class == 0) {
                // goto LABEL_109;
            }
            NativeSupport.raw(a1, v91, 1, String.class);
            v72 = env;
            if (MethodType.class == 0) {
                // goto LABEL_109;
            }
            NativeSupport.raw(a1, v91, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_81;
            }
            v97 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            if (j2.class == 0) {
                // goto LABEL_81;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_81;
            }
            v99 = env;
            if (self.findStatic == 0) {
                v89 = NativeSupport.raw(a1);
                // label LABEL_110:
                v125 = env;
                if (Pl.class == 0) {
                    // goto LABEL_224;
                }
                if ((NativeSupport.raw(a1, v89, Pl.class)) == 0) {
                    // goto LABEL_225;
                }
                if (((int)(NativeSupport.raw(33482, v580))) != 0) {
                    // label LABEL_113:
                    v127 = env;
                    v128 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v128[0] = v89;
                    v134 = Long.valueOf();
                    v128[1] = v134;
                    v135 = Long.valueOf();
                    v128[2] = v135;
                    v139 = InternalUtil.invokeSpread();
                    v141 = env;
                    if (NativeSupport.hasException()) {
                        v142 = NativeSupport.raw(a1);
                        // label LABEL_148:
                        v125 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_224;
                        }
                        if ((NativeSupport.raw(a1, v142, Pl.class)) == 0) {
                            // goto LABEL_225;
                        }
                        // goto LABEL_150;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (v139 != 0) {
                            Throw(v139);
                        } else {
                            v226 = env;
                            if (NullPointerException.class == 0) {
                                v142 = NativeSupport.raw(a1);
                                // goto LABEL_148;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                    }
                    // label LABEL_127:
                    v142 = NativeSupport.exceptionOccurred();
                    // goto LABEL_148;
                    // goto LABEL_147;
                }
                if (Object.class == 0) {
                    // goto LABEL_127;
                }
                if (lookup == 0) {
                    // goto LABEL_127;
                }
                v144 = Object.lookup();
                // goto LABEL_127;
                v127 = env;
                if (Class.class == 0) {
                    // goto LABEL_147;
                }
                v146 = NativeSupport.raw(a1, 3, Class.class, 0);
                v127 = env;
                // label LABEL_147:
                v142 = NativeSupport.raw(a1);
                // goto LABEL_148;
                NativeSupport.raw(a1, v146, 2, v149);
                if (methodType == 0) {
                    // goto LABEL_127;
                }
                v153 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_127;
                }
                // goto LABEL_127;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_127;
                }
                v155 = env;
                if (self.findStatic == 0) {
                    v142 = NativeSupport.raw(a1);
                    // goto LABEL_148;
                }
                v565 = NativeSupport.raw(a1, aBxes);
                v144.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_127;
                }
                if (Pl.class == 0) {
                    // goto LABEL_202;
                }
                v160 = env;
                v161 = NativeSupport.raw(a1, 3, Class.class, 0, v565, v153, MethodHandles.Lookup.class);
                v160 = env;
                NativeSupport.raw(a1, v161, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_146:
                    v172 = NativeSupport.exceptionOccurred();
                    // goto LABEL_464;
                }
                v166 = env;
                if (Long.TYPE == 0) {
                    v172 = NativeSupport.raw(a1);
                    // goto LABEL_464;
                }
                v168 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v161[1] = v168;
                v161[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_146;
                }
                v171 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_146;
                }
                v160 = env;
                v504 = NativeSupport.raw(a1, 3, Object.class, 0, v161);
                v504[0] = v144;
                v504[1] = "\u00c6";
                v504[2] = v171;
                v580 = InternalUtil.invokeMethodHandle();
                v580 = InternalUtil.spreadOf();
                v510 = NewGlobalRef(v580);
                v580 = sub_46EF4360ED20(a1, 33482, v510);
                // goto LABEL_113;
                // goto LABEL_146;
                v172 = NativeSupport.raw(a1);
                // label LABEL_464:
                if ((v172 instanceof Pl) == 0) {
                    // goto LABEL_225;
                }
                // goto LABEL_150;
            }
            NativeSupport.raw(a1, aBxes);
            v582 = Pl.class.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            if (Boolean.class == 0) {
                // goto LABEL_81;
            }
            v39 = env;
            if (Boolean.TYPE == 0) {
                // label LABEL_108:
                v89 = NativeSupport.raw(a1);
                // goto LABEL_110;
            }
            v584 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v72 = env;
            if (Class.class == 0) {
                // goto LABEL_109;
            }
            v104 = NativeSupport.raw(a1, 4, Class.class, 0);
            v72 = env;
            if (Object.class == 0) {
                // goto LABEL_109;
            }
            NativeSupport.raw(a1, v104, 0, Object.class);
            v106 = env;
            NativeSupport.raw(a1, v104, 1, Object.class);
            if (Long.class == 0) {
                // goto LABEL_81;
            }
            v39 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_108;
            }
            v112 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v104[2] = v112;
            v104[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_81;
            }
            v115 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            v72 = env;
            if (Object.class == 0) {
                // label LABEL_109:
                v89 = NativeSupport.raw(a1);
                // goto LABEL_110;
            }
            v117 = NativeSupport.raw(a1, 3, Object.class, 0, v104, v97);
            v117[0] = Pl.class;
            v117[1] = "\u00f8";
            v117[2] = v115;
            if (InternalUtil.class == 0) {
                // goto LABEL_81;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_81;
            }
            v580 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_81;
            }
            v580 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            v122 = NewGlobalRef(v580);
            v580 = sub_46EF4360ED20(a1, 33481, v122);
        }
        v72 = env;
        if (Object.class == 0) {
            // goto LABEL_109;
        }
        v73 = NativeSupport.raw(a1, 4, Object.class, 0, v25);
        v73[0] = arg0[2];
        v73[1] = arg0[3];
        if (Long.class == 0) {
            // goto LABEL_81;
        }
        if (Long.class == 0) {
            // goto LABEL_81;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_81;
        }
        v79 = Long.valueOf();
        v80 = env;
        NativeSupport.raw(a1, v73, 2, v79);
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        v81 = Long.valueOf();
        v73[3] = v81;
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_81;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_81;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_81;
        }
        v85 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        if (Boolean.class == 0) {
            // goto LABEL_81;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_81;
        }
        v87 = v85.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        if ((v37 != 0) || (v87 != 0)) {
            return false;
        }
        if (arg0.length <= 4) {
            v282 = env;
            if (ArrayIndexOutOfBoundsException.class == 0) {
                v123 = NativeSupport.raw(a1);
                v495 = env;
                if ((NativeSupport.raw(a1, v123, Pl.class)) == 0) {
                    if ((v123 instanceof Pl) != 0) {
                        // goto LABEL_208;
                    }
                    // goto LABEL_225;
                }
                // goto LABEL_150;
                // goto LABEL_455;
            }
            NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
            // goto LABEL_447;
        }
        if (((int)(NativeSupport.raw(33483, v580))) != 0) {
            // goto LABEL_261;
        }
        if (Object.class == 0) {
            // goto LABEL_447;
        }
        if (lookup == 0) {
            // goto LABEL_447;
        }
        v581 = Object.lookup();
        // goto LABEL_447;
        v285 = env;
        if (Class.class == 0) {
            // goto LABEL_503;
        }
        v522 = NativeSupport.raw(a1, 3, Class.class, 0);
        v285 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_503;
        }
        NativeSupport.raw(a1, v522, 0, MethodHandles.Lookup.class);
        v285 = env;
        if (String.class == 0) {
            // goto LABEL_503;
        }
        NativeSupport.raw(a1, v522, 1, String.class);
        v285 = env;
        if (MethodType.class == 0) {
            // goto LABEL_503;
        }
        NativeSupport.raw(a1, v522, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_447;
        }
        v528 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_447;
        }
        if (j2.class == 0) {
            // goto LABEL_447;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_447;
        }
        v532 = env;
        if (self.findStatic == 0) {
            v493 = NativeSupport.raw(a1);
            // goto LABEL_448;
        }
        NativeSupport.raw(a1, aBxes);
        v581 = v581.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_447;
        }
        if (Boolean.class == 0) {
            // goto LABEL_447;
        }
        v538 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_506;
        }
        v585 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v285 = env;
        if (Class.class == 0) {
            // goto LABEL_503;
        }
        v540 = NativeSupport.raw(a1, 4, Class.class, 0);
        v285 = env;
        if (Object.class == 0) {
            // goto LABEL_503;
        }
        NativeSupport.raw(a1, v540, 0, Object.class);
        v543 = env;
        NativeSupport.raw(a1, v540, 1, Object.class);
        if (Long.class == 0) {
            // label LABEL_447:
            v493 = NativeSupport.exceptionOccurred();
            // goto LABEL_448;
        }
        v538 = env;
        if (Long.TYPE == 0) {
            // label LABEL_506:
            v493 = NativeSupport.raw(a1);
            // label LABEL_448:
            v495 = env;
            if ((NativeSupport.raw(a1, v493, Pl.class)) == 0) {
                v497 = env;
                // label LABEL_476:
                v195 = NativeSupport.raw(a1, v493, Pl.class);
                // goto LABEL_168;
            }
            // label LABEL_150:
            if (((int)(NativeSupport.raw(33484, v580))) != 0) {
                // goto LABEL_151;
            }
            if (Object.class == 0) {
                // goto LABEL_205;
            }
            if (lookup == 0) {
                // goto LABEL_205;
            }
            v192 = Object.lookup();
            // goto LABEL_205;
            v175 = env;
            // label LABEL_189:
            v190 = NativeSupport.raw(a1);
            // goto LABEL_206;
            NativeSupport.raw(a1, v197, 0, v198);
            v200 = env;
            v193 = NativeSupport.raw(a1);
            // goto LABEL_166;
            NativeSupport.raw(a1, v197, 2, v201);
            v205 = Object.methodType();
            v207 = env;
            if (self.findStatic == 0) {
                v193 = NativeSupport.raw(a1);
                // goto LABEL_166;
            }
            v566 = NativeSupport.raw(a1, aBxes);
            v192.findStatic();
            v212 = env;
            v213 = NativeSupport.raw(a1, 3, Class.class, 0, v566, v205, MethodHandles.Lookup.class);
            v212 = env;
            NativeSupport.raw(a1, v213, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_188;
            }
            v218 = env;
            if (Long.TYPE == 0) {
                v224 = NativeSupport.raw(a1);
                // goto LABEL_475;
            }
            v220 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v213[1] = v220;
            v213[2] = Long.TYPE;
            // label LABEL_188:
            v224 = NativeSupport.exceptionOccurred();
            // label LABEL_475:
            v497 = env;
            // goto LABEL_476;
            v212 = env;
            v513 = NativeSupport.raw(a1, 3, Object.class, 0, v213);
            v513[0] = v192;
            v513[1] = "\u00c6";
            v513[2] = v223;
            v580 = InternalUtil.invokeMethodHandle();
            v580 = InternalUtil.spreadOf();
            v519 = NewGlobalRef(v580);
            v580 = sub_46EF4360ED20(a1, 33484, v519);
            // label LABEL_151:
            v175 = env;
            v176 = NativeSupport.raw(a1, 3, Object.class, 0);
            v176[0] = v224;
            v182 = Long.valueOf();
            v176[1] = v182;
            v183 = Long.valueOf();
            v176[2] = v183;
            v187 = InternalUtil.invokeSpread();
            v189 = env;
            if (NativeSupport.hasException()) {
                v190 = NativeSupport.raw(a1);
                // goto LABEL_206;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v187 != 0) {
                    Throw(v187);
                } else {
                    v229 = env;
                    if (NullPointerException.class == 0) {
                        v190 = NativeSupport.raw(a1);
                        // label LABEL_206:
                        v125 = env;
                        if ((NativeSupport.raw(a1, v190, Pl.class)) != 0) {
                            // goto LABEL_208;
                        }
                        // goto LABEL_225;
                        // label LABEL_224:
                        NativeSupport.raw(a1);
                        // goto LABEL_225;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_205:
            v190 = NativeSupport.exceptionOccurred();
            // goto LABEL_206;
            // goto LABEL_189;
            // goto LABEL_188;
            v224 = NativeSupport.raw(a1);
            // goto LABEL_475;
            // label LABEL_202:
            v227 = NativeSupport.exceptionOccurred();
            // label LABEL_219:
            v243 = env;
            // label LABEL_226:
            NativeSupport.raw(a1, v227);
            return false;
            v193 = NativeSupport.exceptionOccurred();
            // label LABEL_166:
            v125 = env;
            if (Pl.class == 0) {
                // goto LABEL_224;
            }
            v195 = NativeSupport.raw(a1, v193, Pl.class);
            // label LABEL_168:
            if (v195 != 0) {
                // label LABEL_208:
                if (((int)(NativeSupport.raw(33593, v580))) == 0) {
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
                    v262[0] = Object.class;
                    v269 = GetStaticObjectField(Long.class);
                    v262[1] = v269;
                    v262[2] = Long.TYPE;
                    v272 = MethodType.methodType();
                    v274 = new Object[3];
                    v274[0] = v248;
                    v274[1] = "\u00c6";
                    v274[2] = v272;
                    v580 = InternalUtil.invokeMethodHandle();
                    v580 = InternalUtil.spreadOf();
                    v280 = NewGlobalRef(v580);
                    v580 = sub_46EF4360ED20(a1, 33593, v280);
                }
                v232 = new Object[3];
                v232[0] = v193;
                v238 = Long.valueOf();
                v232[1] = v238;
                v239 = Long.valueOf();
                v232[2] = v239;
                v227 = InternalUtil.invokeSpread();
                if (v227 != 0) {
                    // goto LABEL_219;
                }
                // goto LABEL_220;
                return false;
            }
            // label LABEL_225:
            v243 = env;
            // goto LABEL_226;
            // label LABEL_455:
            NativeSupport.raw(a1);
            // goto LABEL_225;
        }
        v548 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v540[2] = v548;
        v540[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_447;
        }
        v552 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_447;
        }
        v285 = env;
        if (Object.class == 0) {
            // goto LABEL_503;
        }
        v554 = NativeSupport.raw(a1, 3, Object.class, 0, v540, v528);
        v554[0] = v581;
        v554[1] = "\u00f8";
        v554[2] = v552;
        if (InternalUtil.class == 0) {
            // goto LABEL_447;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_447;
        }
        v580 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_447;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_447;
        }
        v580 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_447;
        }
        v560 = NewGlobalRef(v580);
        v580 = sub_46EF4360ED20(a1, 33483, v560);
        // label LABEL_261:
        v285 = env;
        if (Object.class == 0) {
            // label LABEL_503:
            v493 = NativeSupport.raw(a1);
            // goto LABEL_448;
        }
        v287 = NativeSupport.raw(a1, 4, Object.class, 0);
        v287[0] = arg0[2];
        v287[1] = arg0[4];
        if (Long.class == 0) {
            // goto LABEL_447;
        }
        if (Long.class == 0) {
            // goto LABEL_447;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_447;
        }
        v293 = Long.valueOf();
        v287[2] = v293;
        if (NativeSupport.hasException()) {
            // goto LABEL_447;
        }
        v294 = Long.valueOf();
        v287[3] = v294;
        if (NativeSupport.hasException()) {
            // goto LABEL_447;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_447;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_447;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_447;
        }
        v298 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_447;
        }
        if (Boolean.class == 0) {
            // goto LABEL_447;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_447;
        }
        v300 = v298.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_447;
        }
        if (v300 == 0) {
            v304 = env;
            v583 = NativeSupport.raw(a1, self);
            if (((int)(NativeSupport.raw(33596, v580))) == 0) {
                v582 = Object.lookup();
                return false;
                v307 = new Class[3];
                v307[0] = MethodHandles.Lookup.class;
                v307[1] = String.class;
                v307[2] = MethodType.class;
                v313 = MethodType.methodType();
                return false;
                v582 = v582.findStatic();
                v318 = new Class[4];
                v318[0] = Object.class;
                v318[1] = Object.class;
                v318[2] = Long.TYPE;
                v318[3] = Long.TYPE;
                v328 = MethodType.methodType();
                v330 = new Object[3];
                v330[0] = v582;
                v330[1] = "\u00f8";
                v330[2] = v328;
                v580 = InternalUtil.invokeMethodHandle();
                v580 = InternalUtil.spreadOf();
                v336 = NewGlobalRef(v580);
                v580 = sub_46EF4360ED20(a1, 33596, v336);
            }
            v339 = new Object[4];
            v339[0] = v583;
            v339[1] = arg0[2];
            v345 = Long.valueOf();
            v339[2] = v345;
            v346 = Long.valueOf();
            v339[3] = v346;
            InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(33599, v580))) == 0) {
                v352 = Object.lookup();
                return false;
                v354 = new Class[3];
                v354[0] = MethodHandles.Lookup.class;
                v354[1] = String.class;
                v354[2] = MethodType.class;
                v360 = MethodType.methodType();
                return false;
                v582 = v352.findStatic();
                return false;
                v366 = new Class[4];
                v366[0] = Object.class;
                v366[1] = Object.class;
                v366[2] = Long.TYPE;
                v366[3] = Long.TYPE;
                v376 = MethodType.methodType();
                v378 = new Object[3];
                v378[0] = v352;
                v378[1] = "\u00f8";
                v378[2] = v376;
                v580 = InternalUtil.invokeMethodHandle();
                v580 = InternalUtil.spreadOf();
                v384 = NewGlobalRef(v580);
                v580 = sub_46EF4360ED20(a1, 33599, v384);
            }
            v387 = new Object[4];
            v387[0] = arg0[0];
            v387[1] = self.E;
            v392 = Long.valueOf();
            v387[2] = v392;
            v393 = Long.valueOf();
            v387[3] = v393;
            v583 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(33600, v580))) == 0) {
                v399 = Object.lookup();
                return false;
                v401 = new Class[3];
                v401[0] = MethodHandles.Lookup.class;
                v401[1] = String.class;
                v401[2] = MethodType.class;
                v407 = MethodType.methodType();
                return false;
                v582 = v399.findStatic();
                return false;
                v412 = new Class[5];
                v412[0] = Object.class;
                v412[1] = Object.class;
                v412[2] = Object.class;
                v412[3] = Long.TYPE;
                v412[4] = Long.TYPE;
                v422 = MethodType.methodType();
                v424 = new Object[3];
                v424[0] = v399;
                v424[1] = "\u00f8";
                v424[2] = v422;
                v580 = InternalUtil.invokeMethodHandle();
                v580 = InternalUtil.spreadOf();
                v430 = NewGlobalRef(v580);
                v580 = sub_46EF4360ED20(a1, 33600, v430);
            }
            v434 = new Object[5];
            v434[0] = v583;
            v434[1] = arg0[0];
            v434[2] = self.E;
            v440 = Long.valueOf();
            v434[3] = v440;
            v441 = Long.valueOf();
            v434[4] = v441;
            v583 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(33601, v580))) == 0) {
                v445 = Object.lookup();
                return false;
                v447 = new Class[3];
                v447[0] = MethodHandles.Lookup.class;
                v447[1] = String.class;
                v447[2] = MethodType.class;
                v454 = MethodType.methodType();
                return false;
                v582 = v445.findStatic();
                v462 = new Class[3];
                v462[0] = Object.class;
                v462[1] = Long.TYPE;
                v462[2] = Long.TYPE;
                v471 = MethodType.methodType();
                v473 = new Object[3];
                v473[0] = v445;
                v473[1] = "\u00f8";
                v473[2] = v471;
                v580 = InternalUtil.invokeMethodHandle();
                v580 = InternalUtil.spreadOf();
                v477 = NewGlobalRef(v580);
                v580 = sub_46EF4360ED20(a1, 33601, v477);
            }
            v480 = new Object[3];
            v480[0] = v583;
            v485 = Long.valueOf();
            v480[1] = v485;
            v486 = Long.valueOf();
            v480[2] = v486;
            v490 = InternalUtil.invokeSpread();
            v490.booleanValue();
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3b600fa0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3b600fb0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x57EE;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (j2.d == 0) {
            // goto LABEL_206;
        }
        v158 = j2.d.get(v9);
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
        if (j2.c == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= j2.c.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(j2.c, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(j2.c, v40, 2);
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
        if (j2.e == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = j2.e.get(v158);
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
            if (((int)(NativeSupport.raw(33485, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 33485, v119);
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
            if (((int)(NativeSupport.raw(33486, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 33486, v125);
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
                        if (((int)(NativeSupport.raw(33487, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x32006A002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 33487, v155);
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
            if (j2.class == 0) {
                // goto LABEL_185;
            }
            if (j2.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (j2.e == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, j2.class, j2.e);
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
        if (j2.d == 0) {
            // goto LABEL_206;
        }
        v158 = j2.d.putIfAbsent(v9);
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

    // native EA: 0x46ef3b603290  ((IJIIJ)I)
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

    // native EA: 0x46ef3b603390  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = j2.a(v73);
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

    // native EA: 0x46ef3b603f90  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (j2.class == 0) {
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
        if (((int)(NativeSupport.raw(33488, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 33488, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(33489, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 33489, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(33490, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 33490, v86);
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

    // native EA: 0x46ef3b605200  ((JJ)I)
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
        if (j2.class == 0) {
            // goto LABEL_138;
        }
        if (j2.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (j2.g == 0) {
            // goto LABEL_135;
        }
        if (v6 >= j2.g.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (j2.g[0] != 0) {
            // goto LABEL_7;
        }
        if (j2.class == 0) {
            // goto LABEL_138;
        }
        if (j2.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (j2.f == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= j2.f.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((j2.f[0] != 0) && ((j2.f[0] instanceof String) != 0)) {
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
                    v62 = ((-63) + ((v5 >> 35) & 0x7F)) + ((((-63) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = j2.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (j2.f[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = j2.f[0].toCharArray();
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
                        if (j2.class == 0) {
                            break;
                        }
                        if (j2.g == 0) {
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
                        if (j2.g == 0) {
                            // goto LABEL_135;
                        }
                        j2.g[(int)v6] = v50;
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

    // native EA: 0x46ef3b6060c0  (()V)
    // lift confidence: low
    private static void a() {
            long v40;
            long v42;
            long v44;
            long v46;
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
            long v84;
            long v86;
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
            long v150;
            long v152;
            long v154;
            long v156;
            long v158;
            long v160;
            long v162;
            long v164;
            long v166;
            long v168;
            long v170;
            long v172;
            long v174;
            long v176;
            long v178;
            long v180;
            long v182;
            long v184;
            long v186;
            long v188;
            long v190;
            long v192;
            long v194;
            long v196;
            long v198;
            long v200;
            long v202;
            long v204;
            long v206;
            long v208;
            long v210;
            long v212;
            long v214;
            long v216;
            long v218;
            long v220;
            long v222;
            long v224;
            long v226;
            long v228;
            long v230;
            long v232;
            long v234;
            long v236;
            long v238;
            long v240;
            long v242;
            long v244;
            long v246;
            long v248;
            long v250;
            long v252;
            long v254;
            long v256;
            long v258;
            long v260;
            long v262;
            long v264;
            long v266;
            long v268;
            long v270;
            long v272;
            long v274;
            long v276;
            long v278;
            long v280;
            long v282;
            long v284;
            long v286;
            long v288;
            long v290;
            long v292;
            long v294;
            long v296;
            long v298;
            long v300;
            long v302;
            long v304;
            long v306;
            long v308;
            long v310;
            long v312;
            long v314;
            long v316;
            long v318;
            long v320;
            long v322;
            long v324;
            long v326;
            long v328;
            long v330;
            long v332;
            long v334;
            long v336;
            long v338;
            long v340;
            long v342;
            long v344;
            long v346;
            long v348;
            long v350;
            long v352;
            long v354;
            long v356;
            long v358;
            long v359;
            long v360;
            long v361;
            long v362;
            long v363;
            long v364;
            long v365;
            long v366;
            long v367;
            long v368;
            long v369;
            long v370;
            long v371;
            long v372;
            long v373;
            long v374;
            long v375;
            long v376;
            long v377;
            long v378;
            long v379;
            long v380;
            long v381;
            long v382;
            long v383;
            long v384;
            long v385;
            long v386;
            long v387;
            long v388;
            long v389;
            long v390;
            long v391;
            long v392;
            long v393;
            long v394;
            long v395;
            long v396;
            long v397;
            long v398;
            long v399;
            long v400;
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
            Object[] v542 = new Object[4];
            Object[] v545 = new Object[4];
            Object[] v548 = new Object[4];
            Object[] v551 = new Object[3];
            Object[] v553 = new Object[3];
            Object[] v555 = new Object[4];
            Object[] v557 = new Object[4];
            Object[] v559 = new Object[5];
            Object[] v562 = new Object[5];
            Object[] v565 = new Object[5];
            Object[] v568 = new Object[5];
            Object[] v571 = new Object[5];
            Object[] v574 = new Object[5];
            Object[] v577 = new Object[5];
            Object[] v580 = new Object[5];
            Object[] v583 = new Object[5];
            Object[] v586 = new Object[5];
            Object[] v589 = new Object[5];
            Object[] v592 = new Object[4];
            Object[] v594 = new Object[7];
            Object[] v609 = new Object[8];
            Object[] v622 = new Object[8];
            Object[] v625 = new Object[8];
            Object[] v628 = new Object[8];
            Object[] v631 = new Object[8];
            Object[] v634 = new Object[8];
            Object[] v637 = new Object[8];
            Object[] v640 = new Object[8];
            Object[] v643 = new Object[4];
            Object[] v644 = new Object[4];
            Object[] v645 = new Object[9];
            Object[] v648 = new Object[8];
            Object[] v650 = new Object[8];
            Object[] v652 = new Object[8];
            Object[] v654 = new Object[8];
            Object[] v656 = new Object[8];
            Object[] v658 = new Object[8];
            Object[] v660 = new Object[8];
            Object[] v662 = new Object[8];
            Object[] v664 = new Object[6];
            Object[] v665 = new Object[6];
            Object[] v666 = new Object[6];
            Object[] v667 = new Object[6];
            Object[] v668 = new Object[6];
            Object[] v669 = new Object[6];
            Object[] v670 = new Object[6];
            Object[] v671 = new Object[6];
            Object[] v672 = new Object[6];
            Object[] v673 = new Object[6];
            Object[] v674 = new Object[13];
            Object[] v677 = new Object[14];
            Object[] v679 = new Object[15];

        if (((int)(NativeSupport.raw(33491, v436))) != 0) {
            if (j2.f != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v44 = NativeSupport.newString(&0x4600060033000C);
            v436 = v44.intern();
            v46 = NewGlobalRef(v436);
            v436 = sub_46EF4360ED20(env, 33491, v46);
            if (j2.f != 0) {
                // label LABEL_7:
                j2.f[0] = v436;
                if (((int)(NativeSupport.raw(33492, v435))) != 0) {
                } else {
                    __rdtsc();
                    v48 = NativeSupport.newString(&0x7E005800610052);
                    v435 = v48.intern();
                    v50 = NewGlobalRef(v435);
                    v435 = sub_46EF4360ED20(env, 33492, v50);
                }
                j2.f[1] = v435;
                if (((int)(NativeSupport.raw(33493, v434))) != 0) {
                } else {
                    __rdtsc();
                    v51 = NativeSupport.newString(&0x50007600320076);
                    v434 = v51.intern();
                    v53 = NewGlobalRef(v434);
                    v434 = sub_46EF4360ED20(env, 33493, v53);
                }
                j2.f[2] = v434;
                if (((int)(NativeSupport.raw(33494, v433))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v54 = NativeSupport.newString(&0x7004A00250069);
                    v433 = v54.intern();
                    v56 = NewGlobalRef(v433);
                    v433 = sub_46EF4360ED20(env, 33494, v56);
                }
                j2.f[3] = v433;
                j2.f[4] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(33495, v432))) != 0) {
                    if (j2.g != 0) {
                        // goto LABEL_26;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v57 = NativeSupport.newString(stack);
                    v432 = v57.intern();
                    v59 = NewGlobalRef(v432);
                    v432 = sub_46EF4360ED20(env, 33495, v59);
                    if (j2.g != 0) {
                        // label LABEL_26:
                        j2.g[4] = v432;
                        j2.f[5] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(33496, v431))) != 0) {
                            if (j2.g != 0) {
                                // label LABEL_36:
                                j2.g[5] = v431;
                                if (((int)(NativeSupport.raw(33497, v430))) != 0) {
                                } else {
                                    __rdtsc();
                                    v63 = NativeSupport.newString(&0x37005100180033);
                                    v430 = v63.intern();
                                    v65 = NewGlobalRef(v430);
                                    v430 = sub_46EF4360ED20(env, 33497, v65);
                                }
                                j2.f[6] = v430;
                                if (((int)(NativeSupport.raw(33498, v429))) != 0) {
                                } else {
                                    __rdtsc();
                                    v66 = NativeSupport.newString(&0x1600280052002E);
                                    v429 = v66.intern();
                                    v68 = NewGlobalRef(v429);
                                    v429 = sub_46EF4360ED20(env, 33498, v68);
                                }
                                j2.f[7] = v429;
                                if (((int)(NativeSupport.raw(33499, v428))) != 0) {
                                } else {
                                    __rdtsc();
                                    v69 = NativeSupport.newString(&0x4E002E0068006F);
                                    v428 = v69.intern();
                                    v71 = NewGlobalRef(v428);
                                    v428 = sub_46EF4360ED20(env, 33499, v71);
                                }
                                j2.f[8] = v428;
                                if (((int)(NativeSupport.raw(33500, v427))) != 0) {
                                } else {
                                    __rdtsc();
                                    v72 = NativeSupport.newString(&0x530046006F002F);
                                    v427 = v72.intern();
                                    v74 = NewGlobalRef(v427);
                                    v427 = sub_46EF4360ED20(env, 33500, v74);
                                }
                                j2.f[9] = v427;
                                if (((int)(NativeSupport.raw(33501, v426))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v75 = NativeSupport.newString(stack);
                                    v426 = v75.intern();
                                    v77 = NewGlobalRef(v426);
                                    v426 = sub_46EF4360ED20(env, 33501, v77);
                                }
                                j2.f[10] = v426;
                                if (((int)(NativeSupport.raw(33502, v425))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v78 = NativeSupport.newString(stack);
                                    v425 = v78.intern();
                                    v80 = NewGlobalRef(v425);
                                    v425 = sub_46EF4360ED20(env, 33502, v80);
                                }
                                j2.f[11] = v425;
                                if (((int)(NativeSupport.raw(33503, v424))) != 0) {
                                } else {
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&0x27004300460048);
                                    v424 = v81.intern();
                                    v83 = NewGlobalRef(v424);
                                    v424 = sub_46EF4360ED20(env, 33503, v83);
                                }
                                j2.f[12] = v424;
                                j2.f[13] = Long.TYPE;
                                if (((int)(NativeSupport.raw(33504, v423))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v40 = NativeSupport.newString(stack);
                                    v423 = v40.intern();
                                    v42 = NewGlobalRef(v423);
                                    v423 = sub_46EF4360ED20(env, 33504, v42);
                                }
                                if (j2.g != 0) {
                                    j2.g[13] = v423;
                                    if (((int)(NativeSupport.raw(33505, v422))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v84 = NativeSupport.newString(&0x3F0006007D002E);
                                        v422 = v84.intern();
                                        v86 = NewGlobalRef(v422);
                                        v422 = sub_46EF4360ED20(env, 33505, v86);
                                    }
                                    j2.f[14] = v422;
                                    j2.f[15] = Void.TYPE;
                                    if (((int)(NativeSupport.raw(33506, v421))) == 0) {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v95 = NativeSupport.newString(stack);
                                        v421 = v95.intern();
                                        v97 = NewGlobalRef(v421);
                                        v421 = sub_46EF4360ED20(env, 33506, v97);
                                    }
                                    if (j2.g != 0) {
                                        j2.g[15] = v421;
                                        if (((int)(NativeSupport.raw(33507, v420))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v99 = NativeSupport.newString(&0x2C005B0043003C);
                                            v420 = v99.intern();
                                            v101 = NewGlobalRef(v420);
                                            v420 = sub_46EF4360ED20(env, 33507, v101);
                                        }
                                        j2.f[16] = v420;
                                        if (((int)(NativeSupport.raw(33508, v419))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v103 = NativeSupport.newString(&0x48005300700077);
                                            v419 = v103.intern();
                                            v105 = NewGlobalRef(v419);
                                            v419 = sub_46EF4360ED20(env, 33508, v105);
                                        }
                                        j2.f[17] = v419;
                                        if (((int)(NativeSupport.raw(33509, v418))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v107 = NativeSupport.newString(&0x32004500530075);
                                            v418 = v107.intern();
                                            v109 = NewGlobalRef(v418);
                                            v418 = sub_46EF4360ED20(env, 33509, v109);
                                        }
                                        j2.f[18] = v418;
                                        if (((int)(NativeSupport.raw(33510, v417))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v111 = NativeSupport.newString(&0x35002A00630035);
                                            v417 = v111.intern();
                                            v113 = NewGlobalRef(v417);
                                            v417 = sub_46EF4360ED20(env, 33510, v113);
                                        }
                                        j2.f[19] = v417;
                                        if (((int)(NativeSupport.raw(33511, v416))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v115 = NativeSupport.newString(stack);
                                            v416 = v115.intern();
                                            v117 = NewGlobalRef(v416);
                                            v416 = sub_46EF4360ED20(env, 33511, v117);
                                        }
                                        j2.f[20] = v416;
                                        if (((int)(NativeSupport.raw(33512, v415))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v119 = NativeSupport.newString(&0x2007B004F000A);
                                            v415 = v119.intern();
                                            v121 = NewGlobalRef(v415);
                                            v415 = sub_46EF4360ED20(env, 33512, v121);
                                        }
                                        j2.f[21] = v415;
                                        if (((int)(NativeSupport.raw(33513, v414))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v123 = NativeSupport.newString(&0x370012003E007A);
                                            v414 = v123.intern();
                                            v125 = NewGlobalRef(v414);
                                            v414 = sub_46EF4360ED20(env, 33513, v125);
                                        }
                                        j2.f[22] = v414;
                                        if (((int)(NativeSupport.raw(33514, v413))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v127 = NativeSupport.newString(stack);
                                            v413 = v127.intern();
                                            v129 = NewGlobalRef(v413);
                                            v413 = sub_46EF4360ED20(env, 33514, v129);
                                        }
                                        j2.f[23] = v413;
                                        if (((int)(NativeSupport.raw(33515, v412))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v131 = NativeSupport.newString(&0x1B003700790028);
                                            v412 = v131.intern();
                                            v133 = NewGlobalRef(v412);
                                            v412 = sub_46EF4360ED20(env, 33515, v133);
                                        }
                                        j2.f[24] = v412;
                                        if (((int)(NativeSupport.raw(33516, v411))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v135 = NativeSupport.newString(&0x1A000600030024);
                                            v411 = v135.intern();
                                            v137 = NewGlobalRef(v411);
                                            v411 = sub_46EF4360ED20(env, 33516, v137);
                                        }
                                        j2.f[25] = v411;
                                        if (((int)(NativeSupport.raw(33517, v410))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v139 = NativeSupport.newString(&0x2B00120012005C);
                                            v410 = v139.intern();
                                            v141 = NewGlobalRef(v410);
                                            v410 = sub_46EF4360ED20(env, 33517, v141);
                                        }
                                        j2.f[26] = v410;
                                        j2.f[27] = Double.TYPE;
                                        if (((int)(NativeSupport.raw(33518, v409))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v150 = NativeSupport.newString(stack);
                                            v409 = v150.intern();
                                            v152 = NewGlobalRef(v409);
                                            v409 = sub_46EF4360ED20(env, 33518, v152);
                                        }
                                        if (j2.g != 0) {
                                            j2.g[27] = v409;
                                            if (((int)(NativeSupport.raw(33519, v408))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v154 = NativeSupport.newString(&0x68005C006E0063);
                                                v408 = v154.intern();
                                                v156 = NewGlobalRef(v408);
                                                v408 = sub_46EF4360ED20(env, 33519, v156);
                                            }
                                            j2.f[28] = v408;
                                            if (((int)(NativeSupport.raw(33520, v407))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v158 = NativeSupport.newString(&0x500044005E0014);
                                                v407 = v158.intern();
                                                v160 = NewGlobalRef(v407);
                                                v407 = sub_46EF4360ED20(env, 33520, v160);
                                            }
                                            j2.f[29] = v407;
                                            if (((int)(NativeSupport.raw(33521, v406))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v162 = NativeSupport.newString(&0x77000E000F004B);
                                                v406 = v162.intern();
                                                v164 = NewGlobalRef(v406);
                                                v406 = sub_46EF4360ED20(env, 33521, v164);
                                            }
                                            j2.f[30] = v406;
                                            if (((int)(NativeSupport.raw(33522, v405))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v166 = NativeSupport.newString(stack);
                                                v405 = v166.intern();
                                                v168 = NewGlobalRef(v405);
                                                v405 = sub_46EF4360ED20(env, 33522, v168);
                                            }
                                            j2.f[31] = v405;
                                            if (((int)(NativeSupport.raw(33523, v404))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v170 = NativeSupport.newString(&0x43001E007F0050);
                                                v404 = v170.intern();
                                                v172 = NewGlobalRef(v404);
                                                v404 = sub_46EF4360ED20(env, 33523, v172);
                                            }
                                            j2.f[32] = v404;
                                            if (((int)(NativeSupport.raw(33524, v403))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v174 = NativeSupport.newString(&0xC000800700065);
                                                v403 = v174.intern();
                                                v176 = NewGlobalRef(v403);
                                                v403 = sub_46EF4360ED20(env, 33524, v176);
                                            }
                                            j2.f[33] = v403;
                                            if (((int)(NativeSupport.raw(33525, v402))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v178 = NativeSupport.newString(stack);
                                                v402 = v178.intern();
                                                v180 = NewGlobalRef(v402);
                                                v402 = sub_46EF4360ED20(env, 33525, v180);
                                            }
                                            j2.f[34] = v402;
                                            if (((int)(NativeSupport.raw(33526, v401))) != 0) {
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
                                                v182 = NativeSupport.newString(stack);
                                                v401 = v182.intern();
                                                v184 = NewGlobalRef(v401);
                                                v401 = sub_46EF4360ED20(env, 33526, v184);
                                            }
                                            j2.f[35] = v401;
                                            if (((int)(NativeSupport.raw(33527, v400))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v186 = NativeSupport.newString(stack);
                                                v400 = v186.intern();
                                                v188 = NewGlobalRef(v400);
                                                v400 = sub_46EF4360ED20(env, 33527, v188);
                                            }
                                            j2.f[36] = v400;
                                            if (((int)(NativeSupport.raw(33528, v399))) != 0) {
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
                                                v190 = NativeSupport.newString(stack);
                                                v399 = v190.intern();
                                                v192 = NewGlobalRef(v399);
                                                v399 = sub_46EF4360ED20(env, 33528, v192);
                                            }
                                            j2.f[37] = v399;
                                            if (((int)(NativeSupport.raw(33529, v398))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v194 = NativeSupport.newString(stack);
                                                v398 = v194.intern();
                                                v196 = NewGlobalRef(v398);
                                                v398 = sub_46EF4360ED20(env, 33529, v196);
                                            }
                                            j2.f[38] = v398;
                                            if (((int)(NativeSupport.raw(33530, v397))) != 0) {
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
                                                v198 = NativeSupport.newString(stack);
                                                v397 = v198.intern();
                                                v200 = NewGlobalRef(v397);
                                                v397 = sub_46EF4360ED20(env, 33530, v200);
                                            }
                                            j2.f[39] = v397;
                                            if (((int)(NativeSupport.raw(33531, v396))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v202 = NativeSupport.newString(stack);
                                                v396 = v202.intern();
                                                v204 = NewGlobalRef(v396);
                                                v396 = sub_46EF4360ED20(env, 33531, v204);
                                            }
                                            j2.f[40] = v396;
                                            if (((int)(NativeSupport.raw(33532, v395))) != 0) {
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
                                                v206 = NativeSupport.newString(stack);
                                                v395 = v206.intern();
                                                v208 = NewGlobalRef(v395);
                                                v395 = sub_46EF4360ED20(env, 33532, v208);
                                            }
                                            j2.f[41] = v395;
                                            if (((int)(NativeSupport.raw(33533, v394))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v210 = NativeSupport.newString(stack);
                                                v394 = v210.intern();
                                                v212 = NewGlobalRef(v394);
                                                v394 = sub_46EF4360ED20(env, 33533, v212);
                                            }
                                            j2.f[42] = v394;
                                            if (((int)(NativeSupport.raw(33534, v393))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v214 = NativeSupport.newString(stack);
                                                v393 = v214.intern();
                                                v216 = NewGlobalRef(v393);
                                                v393 = sub_46EF4360ED20(env, 33534, v216);
                                            }
                                            j2.f[43] = v393;
                                            if (((int)(NativeSupport.raw(33535, v392))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v218 = NativeSupport.newString(stack);
                                                v392 = v218.intern();
                                                v220 = NewGlobalRef(v392);
                                                v392 = sub_46EF4360ED20(env, 33535, v220);
                                            }
                                            j2.f[44] = v392;
                                            if (((int)(NativeSupport.raw(33536, v391))) != 0) {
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
                                                v222 = NativeSupport.newString(stack);
                                                v391 = v222.intern();
                                                v224 = NewGlobalRef(v391);
                                                v391 = sub_46EF4360ED20(env, 33536, v224);
                                            }
                                            j2.f[45] = v391;
                                            if (((int)(NativeSupport.raw(33537, v390))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v226 = NativeSupport.newString(stack);
                                                v390 = v226.intern();
                                                v228 = NewGlobalRef(v390);
                                                v390 = sub_46EF4360ED20(env, 33537, v228);
                                            }
                                            j2.f[46] = v390;
                                            if (((int)(NativeSupport.raw(33538, v389))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v230 = NativeSupport.newString(stack);
                                                v389 = v230.intern();
                                                v232 = NewGlobalRef(v389);
                                                v389 = sub_46EF4360ED20(env, 33538, v232);
                                            }
                                            j2.f[47] = v389;
                                            if (((int)(NativeSupport.raw(33539, v388))) != 0) {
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
                                                v234 = NativeSupport.newString(stack);
                                                v388 = v234.intern();
                                                v236 = NewGlobalRef(v388);
                                                v388 = sub_46EF4360ED20(env, 33539, v236);
                                            }
                                            j2.f[48] = v388;
                                            if (((int)(NativeSupport.raw(33540, v387))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v238 = NativeSupport.newString(stack);
                                                v387 = v238.intern();
                                                v240 = NewGlobalRef(v387);
                                                v387 = sub_46EF4360ED20(env, 33540, v240);
                                            }
                                            j2.f[49] = v387;
                                            if (((int)(NativeSupport.raw(33541, v386))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v242 = NativeSupport.newString(&0x6E00650036003B);
                                                v386 = v242.intern();
                                                v244 = NewGlobalRef(v386);
                                                v386 = sub_46EF4360ED20(env, 33541, v244);
                                            }
                                            j2.f[50] = v386;
                                            if (((int)(NativeSupport.raw(33543, v385))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v246 = NativeSupport.newString(stack);
                                                v385 = v246.intern();
                                                v248 = NewGlobalRef(v385);
                                                v385 = sub_46EF4360ED20(env, 33543, v248);
                                            }
                                            j2.f[51] = v385;
                                            if (((int)(NativeSupport.raw(33544, v384))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v250 = NativeSupport.newString(stack);
                                                v384 = v250.intern();
                                                v252 = NewGlobalRef(v384);
                                                v384 = sub_46EF4360ED20(env, 33544, v252);
                                            }
                                            j2.f[52] = v384;
                                            if (((int)(NativeSupport.raw(33545, v383))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v254 = NativeSupport.newString(stack);
                                                v383 = v254.intern();
                                                v256 = NewGlobalRef(v383);
                                                v383 = sub_46EF4360ED20(env, 33545, v256);
                                            }
                                            j2.f[53] = v383;
                                            if (((int)(NativeSupport.raw(33546, v382))) != 0) {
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
                                                v258 = NativeSupport.newString(stack);
                                                v382 = v258.intern();
                                                v260 = NewGlobalRef(v382);
                                                v382 = sub_46EF4360ED20(env, 33546, v260);
                                            }
                                            j2.f[54] = v382;
                                            if (((int)(NativeSupport.raw(33547, v381))) != 0) {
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
                                                v262 = NativeSupport.newString(stack);
                                                v381 = v262.intern();
                                                v264 = NewGlobalRef(v381);
                                                v381 = sub_46EF4360ED20(env, 33547, v264);
                                            }
                                            j2.f[55] = v381;
                                            if (((int)(NativeSupport.raw(33548, v380))) != 0) {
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
                                                v266 = NativeSupport.newString(stack);
                                                v380 = v266.intern();
                                                v268 = NewGlobalRef(v380);
                                                v380 = sub_46EF4360ED20(env, 33548, v268);
                                            }
                                            j2.f[56] = v380;
                                            if (((int)(NativeSupport.raw(33549, v379))) != 0) {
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
                                                v270 = NativeSupport.newString(stack);
                                                v379 = v270.intern();
                                                v272 = NewGlobalRef(v379);
                                                v379 = sub_46EF4360ED20(env, 33549, v272);
                                            }
                                            j2.f[57] = v379;
                                            if (((int)(NativeSupport.raw(33550, v378))) != 0) {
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
                                                v274 = NativeSupport.newString(stack);
                                                v378 = v274.intern();
                                                v276 = NewGlobalRef(v378);
                                                v378 = sub_46EF4360ED20(env, 33550, v276);
                                            }
                                            j2.f[58] = v378;
                                            if (((int)(NativeSupport.raw(33551, v377))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v278 = NativeSupport.newString(stack);
                                                v377 = v278.intern();
                                                v280 = NewGlobalRef(v377);
                                                v377 = sub_46EF4360ED20(env, 33551, v280);
                                            }
                                            j2.f[59] = v377;
                                            if (((int)(NativeSupport.raw(33552, v376))) != 0) {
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
                                                v282 = NativeSupport.newString(stack);
                                                v376 = v282.intern();
                                                v284 = NewGlobalRef(v376);
                                                v376 = sub_46EF4360ED20(env, 33552, v284);
                                            }
                                            j2.f[60] = v376;
                                            if (((int)(NativeSupport.raw(33554, v375))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v286 = NativeSupport.newString(stack);
                                                v375 = v286.intern();
                                                v288 = NewGlobalRef(v375);
                                                v375 = sub_46EF4360ED20(env, 33554, v288);
                                            }
                                            j2.f[61] = v375;
                                            if (((int)(NativeSupport.raw(33555, v374))) != 0) {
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
                                                v290 = NativeSupport.newString(stack);
                                                v374 = v290.intern();
                                                v292 = NewGlobalRef(v374);
                                                v374 = sub_46EF4360ED20(env, 33555, v292);
                                            }
                                            j2.f[62] = v374;
                                            if (((int)(NativeSupport.raw(33556, v373))) != 0) {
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
                                                v294 = NativeSupport.newString(stack);
                                                v373 = v294.intern();
                                                v296 = NewGlobalRef(v373);
                                                v373 = sub_46EF4360ED20(env, 33556, v296);
                                            }
                                            j2.f[63] = v373;
                                            if (((int)(NativeSupport.raw(33558, v372))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v298 = NativeSupport.newString(stack);
                                                v372 = v298.intern();
                                                v300 = NewGlobalRef(v372);
                                                v372 = sub_46EF4360ED20(env, 33558, v300);
                                            }
                                            j2.f[64] = v372;
                                            if (((int)(NativeSupport.raw(33559, v371))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v302 = NativeSupport.newString(stack);
                                                v371 = v302.intern();
                                                v304 = NewGlobalRef(v371);
                                                v371 = sub_46EF4360ED20(env, 33559, v304);
                                            }
                                            j2.f[65] = v371;
                                            if (((int)(NativeSupport.raw(33560, v370))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v306 = NativeSupport.newString(stack);
                                                v370 = v306.intern();
                                                v308 = NewGlobalRef(v370);
                                                v370 = sub_46EF4360ED20(env, 33560, v308);
                                            }
                                            j2.f[66] = v370;
                                            if (((int)(NativeSupport.raw(33561, v369))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v310 = NativeSupport.newString(stack);
                                                v369 = v310.intern();
                                                v312 = NewGlobalRef(v369);
                                                v369 = sub_46EF4360ED20(env, 33561, v312);
                                            }
                                            j2.f[67] = v369;
                                            if (((int)(NativeSupport.raw(33562, v368))) != 0) {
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
                                                v314 = NativeSupport.newString(stack);
                                                v368 = v314.intern();
                                                v316 = NewGlobalRef(v368);
                                                v368 = sub_46EF4360ED20(env, 33562, v316);
                                            }
                                            j2.f[68] = v368;
                                            if (((int)(NativeSupport.raw(33564, v367))) != 0) {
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
                                                v318 = NativeSupport.newString(stack);
                                                v367 = v318.intern();
                                                v320 = NewGlobalRef(v367);
                                                v367 = sub_46EF4360ED20(env, 33564, v320);
                                            }
                                            j2.f[69] = v367;
                                            if (((int)(NativeSupport.raw(33565, v366))) != 0) {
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
                                                v322 = NativeSupport.newString(&0x68003900680043);
                                                v366 = v322.intern();
                                                v324 = NewGlobalRef(v366);
                                                v366 = sub_46EF4360ED20(env, 33565, v324);
                                            }
                                            j2.f[70] = v366;
                                            if (((int)(NativeSupport.raw(33566, v365))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v326 = NativeSupport.newString(stack);
                                                v365 = v326.intern();
                                                v328 = NewGlobalRef(v365);
                                                v365 = sub_46EF4360ED20(env, 33566, v328);
                                            }
                                            j2.f[71] = v365;
                                            if (((int)(NativeSupport.raw(33567, v364))) != 0) {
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
                                                v330 = NativeSupport.newString(stack);
                                                v364 = v330.intern();
                                                v332 = NewGlobalRef(v364);
                                                v364 = sub_46EF4360ED20(env, 33567, v332);
                                            }
                                            j2.f[72] = v364;
                                            if (((int)(NativeSupport.raw(33568, v363))) != 0) {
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
                                                v334 = NativeSupport.newString(stack);
                                                v363 = v334.intern();
                                                v336 = NewGlobalRef(v363);
                                                v363 = sub_46EF4360ED20(env, 33568, v336);
                                            }
                                            j2.f[73] = v363;
                                            if (((int)(NativeSupport.raw(33569, v362))) != 0) {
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
                                                v338 = NativeSupport.newString(stack);
                                                v362 = v338.intern();
                                                v340 = NewGlobalRef(v362);
                                                v362 = sub_46EF4360ED20(env, 33569, v340);
                                            }
                                            j2.f[74] = v362;
                                            if (((int)(NativeSupport.raw(33570, v361))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v342 = NativeSupport.newString(stack);
                                                v361 = v342.intern();
                                                v344 = NewGlobalRef(v361);
                                                v361 = sub_46EF4360ED20(env, 33570, v344);
                                            }
                                            j2.f[75] = v361;
                                            if (((int)(NativeSupport.raw(33572, v360))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v346 = NativeSupport.newString(&0x60026006A0057);
                                                v360 = v346.intern();
                                                v348 = NewGlobalRef(v360);
                                                v360 = sub_46EF4360ED20(env, 33572, v348);
                                            }
                                            j2.f[76] = v360;
                                            if (((int)(NativeSupport.raw(33573, v359))) != 0) {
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
                                                v350 = NativeSupport.newString(stack);
                                                v359 = v350.intern();
                                                v352 = NewGlobalRef(v359);
                                                v359 = sub_46EF4360ED20(env, 33573, v352);
                                            }
                                            j2.f[77] = v359;
                                            if (((int)(NativeSupport.raw(33574, v358))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v354 = NativeSupport.newString(stack);
                                                v358 = v354.intern();
                                                v356 = NewGlobalRef(v358);
                                                v358 = sub_46EF4360ED20(env, 33574, v356);
                                            }
                                            j2.f[78] = v358;
                                            return;
                                        }
        }
        }
                                // label LABEL_249:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v60 = NativeSupport.newString(stack);
                            v431 = v60.intern();
                            v62 = NewGlobalRef(v431);
                            v431 = sub_46EF4360ED20(env, 33496, v62);
                            if (j2.g != 0) {
                                // goto LABEL_36;
                            }
                        }
                        // goto LABEL_249;
                    }
                }
                // goto LABEL_249;
            }
        }
        // goto LABEL_249;
    }

    // native EA: 0x46ef3b60e6b0  ((JJ)Ljava/lang/Class;)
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

        v53 = j2.a(arg0);
        v54 = v53;
        if (j2.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= j2.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((j2.f[0] == 0) || (v15 = j2.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((j2.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (j2.class == 0) {
            // goto LABEL_41;
        }
        if (j2.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (j2.g == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, j2.class, j2.g);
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
        if (j2.class == 0) {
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
        if (j2.class == 0) {
            // goto LABEL_41;
        }
        if (j2.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, j2.class, j2.f);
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

    // native EA: 0x46ef3b60ee90  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3b60f310  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (j2.class == 0) {
            // goto LABEL_4;
        }
        if (j2.a == 0) {
            // goto LABEL_4;
        }
        v30 = j2.a(arg0);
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
                if (j2.class == 0) {
                    // goto LABEL_4;
                }
                if (j2.b == 0) {
                    // goto LABEL_4;
                }
                v30 = j2.b(v30);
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

    private static Field c(long arg0, long arg1) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3b60f6f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3b60fe70  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (j2.class == 0) {
            // goto LABEL_4;
        }
        if (j2.a == 0) {
            // goto LABEL_4;
        }
        v37 = j2.a(arg0);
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
                if (j2.class == 0) {
                    // goto LABEL_4;
                }
                if (j2.b == 0) {
                    // goto LABEL_4;
                }
                v37 = j2.b(v37);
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

    // native EA: 0x46ef3b6102d0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (j2.class == 0) {
            // goto LABEL_4;
        }
        if (j2.a == 0) {
            // goto LABEL_4;
        }
        v315 = j2.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (j2.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (j2.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= j2.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((j2.f[0] == 0) || (v16 = j2.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = j2.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (j2.f[0] != 0) {
                v315 = j2.f[0].getKey();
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
        if (j2.class == 0) {
            // goto LABEL_4;
        }
        if (j2.b == 0) {
            // goto LABEL_4;
        }
        v315 = j2.b(v315);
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
                if (j2.class == 0) {
                    // goto LABEL_4;
                }
                if (j2.b == 0) {
                    // goto LABEL_4;
                }
                v315 = j2.b(v315);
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
        if (j2.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (j2.a == 0) {
                // goto LABEL_4;
            }
            v315 = j2.a(&AbstractMap.SimpleImmutableEntry.g[0]);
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
            if (((int)(NativeSupport.raw(33576, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 33576, v105);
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
                v315 = j2.b(&0x5E474CBAABC9A);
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
                            if (j2.class == 0) {
                                // goto LABEL_4;
                            }
                            if (j2.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = j2.b(v315);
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
                        if (j2.f == 0) {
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
                        if (j2.f == 0) {
                            // goto LABEL_289;
                        }
                        j2.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(33577, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 33577, v172);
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
                        if (((int)(NativeSupport.raw(33578, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 33578, v197);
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
                        if (j2.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = j2.f[0].getName();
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
                        if (j2.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = j2.f[0].getName();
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
                                if (((int)(NativeSupport.raw(33579, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 33579, v223);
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
                        if (j2.class == 0) {
                            // goto LABEL_4;
                        }
                        if (j2.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = j2.b(&0x5E474CBAABC9A);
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
            if (j2.class == 0) {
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

    // native EA: 0x46ef3b6137f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((((int)(v138 - 79)) >= 2) && (((int)v138) != 244)) && (((int)v138) != 204)) {
            if (j2.class == 0) {
                // goto LABEL_19;
            }
            if (j2.class == 0) {
                // goto LABEL_19;
            }
            v15 = env;
            if (j2.d == 0) {
                // goto LABEL_45;
            }
            v138 = NativeSupport.raw(a1, j2.class, j2.d, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_19:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_20;
            }
            v45 = env;
            if (j2.f == 0) {
                // label LABEL_219:
                v46 = NativeSupport.raw(a1);
                // label LABEL_220:
                v27 = env;
                if ((NativeSupport.raw(a1, v46, Exception.class)) != 0) {
                    // goto LABEL_24;
                }
                // goto LABEL_224;
                // goto LABEL_223;
            }
            v138 = NativeSupport.raw(a1, j2.class, j2.f);
            if (NativeSupport.hasException()) {
                // label LABEL_48:
                v46 = NativeSupport.exceptionOccurred();
                // goto LABEL_220;
            }
            v66 = env;
            if (j2.a == 0) {
                // goto LABEL_106;
            }
            v139 = NativeSupport.raw(a1, j2.class, j2.a, arg4);
            if (NativeSupport.hasException()) {
                // goto LABEL_48;
            }
            if (v138 == 0) {
                // goto LABEL_216;
            }
            if ((((int)v139) >= v138.length) || (((int)v139) < 0)) {
                // goto LABEL_217;
            }
            v138 = v138[v139];
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_48;
            }
            v70 = v138 instanceof AbstractMap.SimpleImmutableEntry;
            if (v70 != 0) {
                if (AbstractMap.SimpleImmutableEntry.class == 0) {
                    // goto LABEL_48;
                }
                if (self.getValue == 0) {
                    // goto LABEL_48;
                }
                if (v138 == 0) {
                    // goto LABEL_216;
                }
                v138 = v138.getValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_48;
                }
                if (Class.class == 0) {
                    // goto LABEL_48;
                }
                if ((v138 instanceof Class) != 0) {
                    if (Method.class == 0) {
                        // goto LABEL_48;
                    }
                    if (self.getName == 0) {
                        // goto LABEL_48;
                    }
                    if (v138 != 0) {
                        v138 = v138.getName();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_48;
                        }
                        if (self.getReturnType == 0) {
                            // goto LABEL_48;
                        }
                        if (v138 != 0) {
                            v138 = v138.getReturnType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_48;
                            }
                            if (self.getParameterTypes == 0) {
                                // goto LABEL_48;
                            }
                            if (v138 != 0) {
                                v139 = v138.getParameterTypes();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_48;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_48;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_48;
                                }
                                v66 = env;
                                v138 = NativeSupport.raw(a1, MethodType.class, MethodType.methodType, v138);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_48;
                                }
                                if (v138 == 198) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_48;
                                    }
                                } else {
                                    if (v138 == 248) {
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
                                v138 = arg0.findSpecial(v138);
                                // goto LABEL_176;
                                // goto LABEL_48;
                                // goto LABEL_216;
                                // label LABEL_106:
                                v46 = NativeSupport.raw(a1);
                                // goto LABEL_220;
                            }
                        }
                    }
                    // label LABEL_216:
                    // label LABEL_217:
                    v45 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_48;
                    // goto LABEL_219;
                }
        }
            // goto LABEL_217;
        }
        if (j2.class == 0) {
            // goto LABEL_19;
        }
        if (j2.class == 0) {
            // goto LABEL_19;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, j2.class, j2.c, arg4);
        v19 = env;
        if (j2.f == 0) {
            // label LABEL_197:
            v20 = NativeSupport.raw(a1);
            // label LABEL_198:
            v27 = env;
            if ((NativeSupport.raw(a1, v20, Exception.class)) != 0) {
                // goto LABEL_23;
            }
            // label LABEL_224:
            v105 = env;
            // label LABEL_225:
            NativeSupport.raw(a1, v20);
            return null;
            // goto LABEL_223;
        }
        v138 = NativeSupport.raw(a1, j2.class, j2.f);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v20 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v49 = env;
        if (j2.a == 0) {
            v20 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v139 = NativeSupport.raw(a1, j2.class, j2.a, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_14;
        }
        if (v138 == 0) {
            // goto LABEL_194;
        }
        if ((((int)v139) >= v138.length) || (((int)v139) < 0)) {
            // goto LABEL_195;
        }
        v138 = v138[v139];
        if (AbstractMap.SimpleImmutableEntry.class == 0) {
            // goto LABEL_14;
        }
        v53 = v138 instanceof AbstractMap.SimpleImmutableEntry;
        if (v53 != 0) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_14;
            }
            if (self.getValue == 0) {
                // goto LABEL_14;
            }
            if (v138 == 0) {
                // label LABEL_194:
                // label LABEL_195:
                v19 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_14;
                // goto LABEL_197;
            }
            v138 = v138.getValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_14;
            }
            if (Class.class == 0) {
                // goto LABEL_14;
            }
            if ((v138 instanceof Class) != 0) {
                if (Field.class == 0) {
                    // goto LABEL_14;
                }
                if (self.getName == 0) {
                    // goto LABEL_14;
                }
                if (v138 != 0) {
                    v138 = v138.getName();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_14;
                    }
                    if (self.getType == 0) {
                        // goto LABEL_14;
                    }
                    if (v138 != 0) {
                        v138 = v138.getType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_14;
                        }
                        switch (v138) {
                            case 244:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 204:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 79:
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
                        v138 = arg0.findStaticSetter(v138);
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
                            v139 = arg3.parameterCount();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_203;
                            }
                            v139 = v139 - 2;
                            v140 = 2;
                            if (Class.class == 0) {
                                // goto LABEL_203;
                            }
                            v119 = new Class[(int)v140];
                            if (v119 == 0) {
                                // goto LABEL_203;
                            }
                            v142 = 0;
                            if (Long.class == 0) {
                                // goto LABEL_203;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_203;
                            }
                            v123 = env;
                            v143 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v119[(int)v142] = v143;
                            v142 = 1;
                            v119[(int)v142] = Long.TYPE;
                            v129 = env;
                            v138 = NativeSupport.raw(a1, Object.class, dropArguments, v138);
                            return null;
                            // goto LABEL_203;
                            v133 = NativeSupport.raw(a1);
                            // label LABEL_204:
                            v27 = env;
                            if ((NativeSupport.raw(a1, v133, Exception.class)) != 0) {
                                // goto LABEL_24;
                            }
                            // goto LABEL_224;
                            // label LABEL_223:
                            NativeSupport.raw(a1);
                            // goto LABEL_224;
                            // label LABEL_203:
                            v133 = NativeSupport.exceptionOccurred();
                            // goto LABEL_204;
                        } else {
                            v123 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_203;
                        }
                        v133 = NativeSupport.raw(a1);
                        // goto LABEL_204;
                    }
                }
                // goto LABEL_194;
            }
        }
        // goto LABEL_195;
        // goto LABEL_19;
        // label LABEL_45:
        v24 = NativeSupport.raw(a1);
        // label LABEL_20:
        v27 = env;
        if (Exception.class == 0) {
            // goto LABEL_223;
        }
        if ((NativeSupport.raw(a1, v24, Exception.class)) == 0) {
            // goto LABEL_224;
        }
        // label LABEL_23:
        // label LABEL_24:
        v34 = new StringBuilder();
        if (v34 == 0) {
            return null;
        }
        if (v34 == 0) {
            // goto LABEL_156;
        }
        super.<init>();
        v139 = sub_46EF4360F4C0(a1, v24);
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.getName();
        if (v34 == 0) {
            // goto LABEL_156;
        }
        v138 = v34.append(v139);
        if (((int)(NativeSupport.raw(33585, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 33585, v92);
        }
        if (v138 == 0) {
            // goto LABEL_156;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(33586, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 33586, v110);
                }
                // goto LABEL_129;
            }
        }
        if (v93 == 0) {
            // goto LABEL_156;
        }
        v139 = v93.toString();
        // label LABEL_129:
        if (v138 == 0) {
            // goto LABEL_156;
        }
        v138 = v138.append(v139);
        if (((int)(NativeSupport.raw(33587, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 33587, v113);
        }
        if (v138 == 0) {
            // goto LABEL_156;
        }
        v138 = v138.append(v95);
        if (v24 == 0) {
            // goto LABEL_156;
        }
        v139 = v24.toString();
        if (v138 == 0) {
            // goto LABEL_156;
        }
        v138 = v138.append(v139);
        v101 = new RuntimeException();
        if (v101 == 0) {
            return null;
        }
        if (v34 == 0) {
            // goto LABEL_156;
        }
        v140 = v34.toString();
        if (v101 != 0) {
            super.<init>(v140);
            v105 = env;
            // goto LABEL_225;
        }
        // goto LABEL_156;
    }

    // native EA: 0x46ef3b615600  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = j2.a(arg0);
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

    // native EA: 0x46ef3b615c80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (j2.class == 0) {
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
        if (j2.class == 0) {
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
        if (((int)(NativeSupport.raw(33588, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 33588, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(33589, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 33589, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(33590, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 33590, v79);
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
            super.<init>(v86, j2.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3b616e30  (()V)
    // lift confidence: low
    private static void _7935192444257030812c11668d75ea5f() {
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
            int v76;
            long v81;
            long v82;
            long v84;
            long v88;
            long v90;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v102;
            long v104;
            int v108;
            int v110;
            long v112;
            int v113;
            long v115;
            int v116;
            long v118;
            int v119;
            long v121;
            int v122;
            int v124;
            int v128;
            long v129;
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
            int v152;
            int v154;
            long v163;
            long v169;
            long v171;
            long v178;
            long v187;
            long v194;
            long v196;
            long v202;
            long v204;
            long v208;
            long v212;
            long v216;
            long v222;
            long v224;
            long v231;
            long v240;
            long v247;
            long v249;
            long v255;
            long v257;
            long v261;
            long v265;
            long v269;
            long v278;
            long v279;
            long v280;
            long v281;
            long v294;
            long v299;
            long v300;
            long v301;
            long v302;
            int v325;
            Object[] v326 = new Object[2];
            Object[] v328 = new Object[4];
            Object[] v330 = new Object[15];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v278 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v278 == 0) {
            // goto LABEL_274;
        }
        v278 = v278.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.xl == 0) {
            // goto LABEL_4;
        }
        v278 = odd.xl(v278);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (j2.class == 0) {
            // goto LABEL_4;
        }
        if (j2.a == 0) {
            // goto LABEL_4;
        }
        j2.a = v278;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v278 = 79;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v278 = new Object[(int)v278];
        if (v278 == 0) {
            // goto LABEL_4;
        }
        if (j2.f == 0) {
            // goto LABEL_4;
        }
        j2.f = v278;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v278 = 79;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v278 = new String[(int)v278];
        if (v278 == 0) {
            // goto LABEL_4;
        }
        if (j2.g == 0) {
            // goto LABEL_4;
        }
        j2.g = v278;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (j2.a == 0) {
            // goto LABEL_4;
        }
        j2.a();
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
        v280.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_274;
        }
        super.<init>(v280);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (j2.class == 0) {
            // goto LABEL_4;
        }
        if (j2.e == 0) {
            // goto LABEL_4;
        }
        j2.e = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (j2.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v29 = j2.a ^ 0x5C3DB6D0CAA2;
        if (((int)(NativeSupport.raw(33591, v302))) != 0) {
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
            v302 = v47.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v49 = NewGlobalRef(v302);
            v30 = sub_46EF4360ED20(env, 33591, v49);
        }
        v278 = Cipher.getInstance(v30);
        v279 = (int)(((int)(v278 >>> 32)) >>> 32);
        v279 = 2;
        if (((int)(NativeSupport.raw(33592, v301))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v301 = v50.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v52 = NewGlobalRef(v301);
            v35 = sub_46EF4360ED20(env, 33592, v52);
        }
        v280.m256i_i64[0] = v35;
        v280.m256i_i64[0] = SecretKeyFactory.getInstance(v280);
        v280.m256i_i32[2] = 8;
        v39 = new byte[8];
        v280.m256i_i64[1] = v39;
        if (v39 != 0) {
            v280.m256i_i64[2] = v39;
            v280.m256i_i32[6] = 0;
            v281 = (int)(SHIBYTE(j2.a));
            if ((v280.m256i_i32[6] >= v39.length) || (v280.m256i_i32[6] < 0)) {
                // label LABEL_174:
                // goto LABEL_275;
            }
            NativeSupport.setByteArrayRegion(v39, v280.m256i_u32[6], 1, v281);
            while (1) {
                v280.m256i_i64[2] = v280.m256i_i64[1];
                v280.m256i_i32[6] = 1;
                v281 = (int)((byte)(((long)(v29 << 8)) >> 56));
                if (v280.m256i_i64[1] == 0) {
                    break;
                }
                v57 = v280.m256i_i64[1].length;
                if ((v280.m256i_i32[6] >= v57) || (v280.m256i_i32[6] < 0)) {
                    // goto LABEL_174;
                }
                NativeSupport.setByteArrayRegion(v280.m256i_i64[1], v280.m256i_u32[6], 1, v281);
                if (0 >= 0xFF) {
                    v325 = *v280.m256i_i8;
                    *v280.m256i_i8 = v325;
                } else {
                    v54 = 0 + 1;
                }
                v280.m256i_i32[4] = ++v44;
                v280.m256i_i32[6] = 8;
                if (8 == 64) {
                    v280.m256i_i64[2] = new DESKeySpec();
                    if (v280.m256i_i64[2] != 0) {
                        *(v280.m256i_u64[2]) = *(v280.m256i_u64[1]);
                        v280.m256i_i64[1] = v280.m256i_i64[3];
                        v280.m256i_i64[2] = v280.m256i_i64[3];
                        v280.m256i_i64[3] = v280.m256i_i64[2];
                        if (v280.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v280.m256i_u64[3]);
                        if (v280.m256i_i64[0] == 0) {
                            break;
                        }
                        v280.m256i_i64[0] = v280.m256i_i64[0].generateSecret(v280.m256i_u64[1]);
                        v64 = new IvParameterSpec();
                        v280.m256i_i64[1] = v64;
                        if (v64 != 0) {
                            v280.m256i_i64[2] = v64;
                            v280.m256i_i32[6] = 8;
                            v280.m256i_i64[3] = new byte[8];
                            if (v280.m256i_i64[3] != 0) {
                                if (v280.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v280.m256i_u64[3]);
                                if (v278 == 0) {
                                    break;
                                }
                                v278.init(v279);
                                v278 = 3;
                                v69 = new long[3];
                                if (v69 != 0) {
                                    v278 = 0;
                                    if (((int)(NativeSupport.raw(33595, v300))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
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
                                        v300 = v72.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v74 = NewGlobalRef(v300);
                                        v71 = sub_46EF4360ED20(env, 33595, v74);
                                    }
                                    v278 = sub_46EF4360F510(env, v71);
                                    v279 = 0;
                                    v280.m256i_i32[0] = 8;
                                    while (1) {
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v71 == 0) {
                                            // goto LABEL_274;
                                        }
                                        v278 = v71.substring(v279);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)(NativeSupport.raw(33598, v299))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v82 = NativeSupport.newString(stack);
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v299 = v82.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v84 = NewGlobalRef(v299);
                                            v81 = sub_46EF4360ED20(env, 33598, v84);
                                        }
                                        if (self.getBytes == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v278 == 0) {
                                            // goto LABEL_274;
                                        }
                                        v278 = v278.getBytes(v81);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v279 = 0;
                                        v280.m256i_i64[0] = v278;
                                        v280.m256i_i32[2] = 0;
                                        if (v278 == 0) {
                                            // goto LABEL_274;
                                        }
                                        if (v280.m256i_i32[2] >= v278.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v280.m256i_i32[2] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v88 = GetPrimitiveArrayCritical(v278, 0);
                                        v280.m256i_i32[0] = *(v88 + v280.m256i_i32[2]);
                                        ReleasePrimitiveArrayCritical(v278, v88, 2);
                                        v280.m256i_i64[0] = ((long)v280.m256i_u32[0]) << 56;
                                        v280.m256i_i64[1] = v278;
                                        v280.m256i_i32[4] = 1;
                                        if (v280.m256i_i32[4] >= v278.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v280.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v90 = GetPrimitiveArrayCritical(v278, 0);
                                        v280.m256i_i32[2] = *(v90 + v280.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v278, v90, 2);
                                        v280.m256i_i64[2] = 2;
                                        v280.m256i_i64[0] = ((long)v280.m256i_u8[8]) << 48;
                                        v280.m256i_i64[1] = v278;
                                        if (v280.m256i_i32[4] >= v278.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v280.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v92 = GetPrimitiveArrayCritical(v278, 0);
                                        v280.m256i_i32[2] = *(v92 + v280.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v278, v92, 2);
                                        v280.m256i_i64[2] = 3;
                                        v280.m256i_i64[0] = ((long)v280.m256i_u8[8]) << 40;
                                        v280.m256i_i64[1] = v278;
                                        if (v280.m256i_i32[4] >= v278.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v280.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v94 = GetPrimitiveArrayCritical(v278, 0);
                                        v280.m256i_i32[2] = *(v94 + v280.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v278, v94, 2);
                                        v280.m256i_i64[2] = 4;
                                        v280.m256i_i64[0] = ((long)v280.m256i_u8[8]) << 32;
                                        v280.m256i_i64[1] = v278;
                                        if (v280.m256i_i32[4] >= v278.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v280.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v96 = GetPrimitiveArrayCritical(v278, 0);
                                        v280.m256i_i32[2] = *(v96 + v280.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v278, v96, 2);
                                        v280.m256i_i64[2] = 5;
                                        v280.m256i_i64[0] = (int)(v280.m256i_i32[2] << 24);
                                        v280.m256i_i64[1] = v278;
                                        if (v280.m256i_i32[4] >= v278.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v280.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v98 = GetPrimitiveArrayCritical(v278, 0);
                                        v280.m256i_i32[2] = *(v98 + v280.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v278, v98, 2);
                                        v280.m256i_i64[2] = 6;
                                        v280.m256i_i64[0] = v280.m256i_u8[8] << 16;
                                        v280.m256i_i64[1] = v278;
                                        if (v280.m256i_i32[4] >= v278.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v280.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v100 = GetPrimitiveArrayCritical(v278, 0);
                                        v280.m256i_i32[2] = *(v100 + v280.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v278, v100, 2);
                                        v280.m256i_i64[2] = 7;
                                        v280.m256i_i64[0] = (int)(v280.m256i_i16[4] << 8);
                                        v280.m256i_i64[1] = v278;
                                        if ((v280.m256i_i32[4] >= v278.length) || (v280.m256i_i32[4] < 0)) {
                                            // goto LABEL_174;
                                        }
                                        v102 = GetPrimitiveArrayCritical(v278, 0);
                                        v280.m256i_i32[2] = *(v102 + v280.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v278, v102, 2);
                                        v280.m256i_i64[0] = v280.m256i_u8[8];
                                        v280.m256i_i64[1] = 0xFFFFFFFF;
                                        *(v280.m256i_u64[1]) = *v280.m256i_i8;
                                        v280.m256i_i64[0] = v280.m256i_i64[2];
                                        v280.m256i_i32[2] = 8;
                                        v104 = new byte[8];
                                        v280.m256i_i64[1] = v104;
                                        if (v104 == 0) {
                                            // goto LABEL_4;
                                        }
                                        v280.m256i_i64[2] = v104;
                                        v280.m256i_i32[6] = 0;
                                        v281 = (int)(SHIBYTE(v280.m256i_u64[1]));
                                        if (v280.m256i_i32[6] >= v104.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v104, v280.m256i_u32[6], 1, v281);
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v280.m256i_i32[6] = 1;
                                        v281 = (int)(SBYTE6(v280.m256i_u64[1]));
                                        v108 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[6] >= v108) {
                                            // goto LABEL_174;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v280.m256i_i64[1], v280.m256i_u32[6], 1, v281);
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v280.m256i_i32[6] = 2;
                                        v281 = (int)(SBYTE5(v280.m256i_u64[1]));
                                        v110 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[6] >= v110) {
                                            // goto LABEL_174;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v280.m256i_i64[1], v280.m256i_u32[6], 1, v281);
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v280.m256i_i32[6] = 3;
                                        v112 = (int)(v280.m256i_u64[1] >>> 32);
                                        v112 = SBYTE4(v280.m256i_u64[1]);
                                        v113 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[6] >= v113) {
                                            // goto LABEL_174;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v280.m256i_i64[1], v280.m256i_u32[6], 1, v112);
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v280.m256i_i32[6] = 4;
                                        v115 = v280.m256i_u64[1] >> 24;
                                        v115 = SBYTE3(v280.m256i_u64[1]);
                                        v116 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[6] >= v116) {
                                            // goto LABEL_174;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v280.m256i_i64[1], v280.m256i_u32[6], 1, v115);
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v280.m256i_i32[6] = 5;
                                        v118 = v280.m256i_u64[1] >> 16;
                                        v118 = SBYTE2(v280.m256i_u64[1]);
                                        v119 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[6] >= v119) {
                                            // goto LABEL_174;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v280.m256i_i64[1], v280.m256i_u32[6], 1, v118);
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v280.m256i_i32[6] = 6;
                                        v121 = v280.m256i_u64[1] >> 8;
                                        v121 = SBYTE1(v280.m256i_u64[1]);
                                        v122 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[6] >= v122) {
                                            // goto LABEL_174;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v280.m256i_i64[1], v280.m256i_u32[6], 1, v121);
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v280.m256i_i32[6] = 7;
                                        v281 = (int)(((int)(v280.m256i_u64[1] >>> 32)) >>> 32);
                                        v281 = (byte)v280.m256i_u64[1];
                                        v124 = v280.m256i_i64[1].length;
                                        if ((v280.m256i_i32[6] >= v124) || (v280.m256i_i32[6] < 0)) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v280.m256i_i64[1], v280.m256i_u32[6], 1, v281);
                                        v280.m256i_i64[1] = v278;
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v280.m256i_i64[1] == 0) {
                                            // goto LABEL_274;
                                        }
                                        v280.m256i_i64[1] = v280.m256i_i64[1].doFinal(v280.m256i_u64[2]);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v280.m256i_i32[4] = 0;
                                        if (v280.m256i_i64[1] == 0) {
                                            // goto LABEL_274;
                                        }
                                        v128 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[4] >= v128) {
                                            // goto LABEL_174;
                                        }
                                        if (v280.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v129 = GetPrimitiveArrayCritical(v280.m256i_i64[1], 0);
                                        v280.m256i_i32[2] = *(v129 + v280.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v280.m256i_i64[1], v129, 2);
                                        v280.m256i_i64[1] = ((long)v280.m256i_u32[2]) << 56;
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v280.m256i_i32[6] = 1;
                                        v130 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[6] >= v130) {
                                            // goto LABEL_174;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v131 = GetPrimitiveArrayCritical(v280.m256i_i64[1], 0);
                                        v280.m256i_i32[4] = *(v131 + v280.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v280.m256i_i64[1], v131, 2);
                                        v280.m256i_i64[3] = 2;
                                        v280.m256i_i64[1] = ((long)v280.m256i_u8[16]) << 48;
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v132 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[6] >= v132) {
                                            // goto LABEL_174;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v133 = GetPrimitiveArrayCritical(v280.m256i_i64[1], 0);
                                        v280.m256i_i32[4] = *(v133 + v280.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v280.m256i_i64[1], v133, 2);
                                        v280.m256i_i64[3] = 3;
                                        v280.m256i_i64[1] = ((long)v280.m256i_u8[16]) << 40;
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v134 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[6] >= v134) {
                                            // goto LABEL_174;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v135 = GetPrimitiveArrayCritical(v280.m256i_i64[1], 0);
                                        v280.m256i_i32[4] = *(v135 + v280.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v280.m256i_i64[1], v135, 2);
                                        v280.m256i_i64[3] = 4;
                                        v280.m256i_i64[1] = ((long)v280.m256i_u8[16]) << 32;
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v136 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[6] >= v136) {
                                            // goto LABEL_174;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v137 = GetPrimitiveArrayCritical(v280.m256i_i64[1], 0);
                                        v280.m256i_i32[4] = *(v137 + v280.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v280.m256i_i64[1], v137, 2);
                                        v280.m256i_i64[3] = 5;
                                        v280.m256i_i64[1] = (int)(v280.m256i_i32[4] << 24);
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v138 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[6] >= v138) {
                                            // goto LABEL_174;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v139 = GetPrimitiveArrayCritical(v280.m256i_i64[1], 0);
                                        v280.m256i_i32[4] = *(v139 + v280.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v280.m256i_i64[1], v139, 2);
                                        v280.m256i_i64[3] = 6;
                                        v280.m256i_i64[1] = v280.m256i_u8[16] << 16;
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v140 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[6] >= v140) {
                                            // goto LABEL_174;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v141 = GetPrimitiveArrayCritical(v280.m256i_i64[1], 0);
                                        v280.m256i_i32[4] = *(v141 + v280.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v280.m256i_i64[1], v141, 2);
                                        v280.m256i_i64[3] = 7;
                                        v280.m256i_i64[1] = (int)(v280.m256i_i16[8] << 8);
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v142 = v280.m256i_i64[1].length;
                                        if ((v280.m256i_i32[6] >= v142) || (v280.m256i_i32[6] < 0)) {
                                            // goto LABEL_174;
                                        }
                                        v143 = GetPrimitiveArrayCritical(v280.m256i_i64[1], 0);
                                        v280.m256i_i32[4] = *(v143 + v280.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v280.m256i_i64[1], v143, 2);
                                        v280.m256i_i64[3] = 255;
                                        v280.m256i_i64[1] = v280.m256i_u8[16];
                                        *(v280.m256i_u64[1]) = *v280.m256i_i8;
                                        v280.m256i_i64[0] = v280.m256i_i64[2];
                                        v144 = v54 + 1;
                                        if ((v54 + 1) < 0x100) {
        }
                                        if (v69 == 0) {
                                            // goto LABEL_274;
                                        }
                                        if ((((int)v279) >= v69.length) || (((int)v279) < 0)) {
                                            // goto LABEL_174;
                                        }
                                        SetLongArrayRegion(v69, (int)v279, 1, v280.m256i_i64[0]);
                                        v278 = 8;
                                        v279 = v278;
                                        if (8 >= v278) {
                                            j2.c = v69;
                                            v163 = new ConcurrentHashMap();
                                            if (v163 != 0) {
                                                if (v163 == 0) {
                                                    // goto LABEL_274;
                                                }
                                                super.<init>();
                                                j2.d = v163;
                                                v278 = 26102;
                                                v280.m256i_i64[0] = 0x7B32AF3C9F7FFFB8;
                                                v279 = j2.a ^ 0x7B32F30129AF351A;
                                                if (((int)(NativeSupport.raw(33602, v294))) == 0) {
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (lookup == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v169 = Object.lookup();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v171 = new Class[3];
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v171[0] = MethodHandles.Lookup.class;
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v171[1] = String.class;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v171[2] = MethodType.class;
                                                    if (MethodType.methodType == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v178 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.findStatic == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v169.findStatic();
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
                                                    v187 = new Class[2];
                                                    v187[0] = Integer.TYPE;
                                                    if (Long.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Long.TYPE == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v187[1] = Long.TYPE;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v194 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v196 = new Object[3];
                                                    v196[0] = v169;
                                                    v196[1] = "u";
                                                    v196[2] = v194;
                                                    if (InternalUtil.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v294 = InternalUtil.invokeMethodHandle();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.spreadOf == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v294 = InternalUtil.spreadOf();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v202 = NewGlobalRef(v294);
                                                    v294 = sub_46EF4360ED20(env, 33602, v202);
                                                }
                                                v204 = new Object[2];
                                                v208 = Integer.valueOf();
                                                v204[0] = v208;
                                                v212 = Long.valueOf();
                                                v204[1] = v212;
                                                v216 = InternalUtil.invokeSpread();
                                                v278 = v216.intValue();
                                                j2.F = (int)v278;
                                                v278 = 29762;
                                                v280.m256i_i64[0] = 0x7B815ABB0C86EE0E;
                                                v279 = j2.a ^ 0x7B810686BA5624AC;
                                                if (((int)(NativeSupport.raw(33603, v294))) == 0) {
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (lookup == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v222 = Object.lookup();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v224 = new Class[3];
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v224[0] = MethodHandles.Lookup.class;
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v224[1] = String.class;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v224[2] = MethodType.class;
                                                    if (MethodType.methodType == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v231 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.findStatic == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v222.findStatic();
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
                                                    v240 = new Class[2];
                                                    v240[0] = Integer.TYPE;
                                                    if (Long.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Long.TYPE == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v240[1] = Long.TYPE;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v247 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v249 = new Object[3];
                                                    v249[0] = v222;
                                                    v249[1] = "u";
                                                    v249[2] = v247;
                                                    if (InternalUtil.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v294 = InternalUtil.invokeMethodHandle();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.spreadOf == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v294 = InternalUtil.spreadOf();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v255 = NewGlobalRef(v294);
                                                    v294 = sub_46EF4360ED20(env, 33603, v255);
                                                }
                                                v257 = new Object[2];
                                                v261 = Integer.valueOf();
                                                v257[0] = v261;
                                                v265 = Long.valueOf();
                                                v257[1] = v265;
                                                v269 = InternalUtil.invokeSpread();
                                                v278 = v269.intValue();
                                                j2.N = (int)v278;
                                            }
                                            // goto LABEL_4;
                                        }
                                        if (0 == 255) {
                                        } else {
                                            v152 = 0 + 1;
                                        }
                                        v279 = 8;
                                        v154 = 8 + 8;
                                        v280.m256i_i32[0] = 8 + 8;
                                        v76 = 0 + 1;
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
            // label LABEL_274:
            // label LABEL_275:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
