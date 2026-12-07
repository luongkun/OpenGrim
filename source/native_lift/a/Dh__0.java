package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Dh
public class Dh {

    public static String b; // Ljava/lang/String;
    private Map r; // Ljava/util/Map;
    private static long a; // J
    private static String[] c; // [Ljava/lang/String;
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map e; // Ljava/util/Map;
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] g; // [Ljava/lang/String;

    public Dh() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef38058200  (()La/Dh;)
    // lift confidence: low
    public static Dh i() {
            long v5;
            long v7;
            long v11;
            long v16;
            long v19;
            long v21;
            long v24;
            long v26;
            long v27;
            long v28;
            long v30;

        v5 = NativeSupport.exceptionOccurred();
        v7 = env;
        if (IllegalStateException.class != 0) {
            if ((NativeSupport.raw(a1, v5, IllegalStateException.class)) != 0) {
                // label LABEL_7:
                // goto LABEL_8;
            }
        } else {
            NativeSupport.raw(a1);
        }
        // label LABEL_14:
        v11 = env;
        // goto LABEL_15;
        if (((int)v5) == 0) {
            v19 = env;
            if (IllegalStateException.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_14;
            }
            v21 = NativeSupport.raw(a1, IllegalStateException.class);
            if (v21 == 0) {
                v24 = NativeSupport.exceptionOccurred();
                if ((v24 instanceof IllegalStateException) == 0) {
                    v11 = env;
                    // goto LABEL_15;
                }
                // label LABEL_8:
                v30 = Dh.a(v24);
                if (v30 != 0) {
                    v11 = env;
                    // label LABEL_15:
                    NativeSupport.raw(a1);
                    return null;
                }
                // goto LABEL_29;
                return null;
            }
            if (v21 != 0) {
                super.<init>(0);
                Throw(v30);
            } else {
                v26 = env;
                if (NullPointerException.class == 0) {
                    v27 = NativeSupport.raw(a1);
                    // label LABEL_37:
                    v28 = env;
                    if (IllegalStateException.class != 0) {
                        if ((NativeSupport.raw(a1, v27)) != 0) {
                            // goto LABEL_7;
                        }
                    } else {
                        NativeSupport.raw(a1);
                    }
                    // goto LABEL_14;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v27 = NativeSupport.exceptionOccurred();
            // goto LABEL_37;
        }
        v16 = new Dh();
        if (v16 != 0) {
            if (v16 != 0) {
                super.<init>();
                return null;
            }
            // label LABEL_29:
        }
    }

    // native EA: 0x46ef38058720  ((Ljava/lang/String;)La/Dm;)
    // lift confidence: medium
    public Dm V(String arg0) {
            long v13;
            long v17;
            long v21;
            long v26;
            long v30;
            long v35;
            long v45;
            long v46;
            long v49;
            long v52;
            long v57;
            long v60;
            long v67;
            long v73;
            long v76;
            long v80;
            long v86;
            long v91;
            long v98;
            long v100;
            long v101;
            long v102;
            long v106;
            long v108;

        v108 = Dh.a ^ 0x4C468F6A2BA6;
        if (((int)(NativeSupport.raw(85281, v100))) == 0) {
            v26 = Object.lookup();
            v30 = new Class[1];
            v30[0] = Object.class;
            v35 = MethodType.methodType();
            v98 = new Class[2];
            v45 = env;
            v46 = NativeSupport.raw(a1, Long.class);
            v98[0] = v46;
            v49 = env;
            NativeSupport.raw(a1, v98, 1);
            v91 = (int)(((int)(v98 >>> 32)) >>> 32);
            v101 = MethodType.methodType();
            v91 = 6;
            v102 = MethodHandleNatives.linkMethodHandleConstant();
            v52 = new Class[1];
            v52[0] = String.class;
            v101 = MethodType.methodType();
            v57 = new Class[6];
            v60 = env;
            NativeSupport.raw(a1, v57, 0, MethodHandles.Lookup.class);
            v57[1] = String.class;
            v57[2] = MethodType.class;
            v57[3] = MethodType.class;
            v57[4] = MethodHandle.class;
            v57[5] = MethodType.class;
            v67 = MethodType.methodType();
            v26.findStatic();
            return null;
            v73 = new Class[1];
            v73[0] = Long.TYPE;
            v76 = MethodType.methodType();
            v80 = new Object[6];
            v80[0] = v26;
            v80[1] = "apply";
            v80[2] = v76;
            v80[3] = v35;
            v80[4] = v102;
            v80[5] = v101;
            v100 = InternalUtil.invokeMethodHandle();
            v100 = InternalUtil.spreadOf();
            v86 = NewGlobalRef(v100);
            v100 = sub_46EF4360ED20(a1, 85281, v86);
        }
        v13 = new Object[1];
        v17 = Long.valueOf();
        v13[0] = v17;
        v21 = InternalUtil.invokeSpread();
        if (self.r != 0) {
            v106 = self.r.computeIfAbsent(arg0);
            if ((Dm.class == 0) || ((v106 instanceof Dm) != 0)) {
                return null;
            }
        }
    }

    // native EA: 0x46ef380596e0  (([Ljava/lang/Object;)La/Dm;)
    // lift confidence: low
    private static Dm y(Object[] arg0) {
            byte v10;
            long v20;
            long v21;
            long v23;
            long v27;
            long v31;
            long v35;
            long v39;
            long v41;
            long v46;
            long v47;
            long v51;
            long v54;
            long v58;
            long v62;
            long v66;
            long v69;
            long v71;
            long v78;
            long v83;
            long v93;
            long v95;
            long v101;
            long v103;
            long v105;
            long v111;
            long v119;
            long v125;
            long v128;
            long v130;
            long v136;
            long v138;
            long v140;
            long v143;
            long v148;
            long v163;
            long v165;
            long v169;
            long v173;
            int v174;
            long v181;
            long v182;
            long v183;
            long v187;
            long v191;
            long v193;
            long v195;
            long v202;
            long v207;
            long v217;
            long v219;
            long v225;
            long v227;
            long v231;
            long v235;
            long v239;
            long v247;
            long v248;
            long v249;
            long v257;
            long v258;
            long v260;
            long v262;
            long v265;
            long v266;
            long v269;
            long v273;
            long v276;
            long v278;
            long v279;
            long v282;
            long v286;
            long v288;
            long v293;
            long v294;
            long v299;
            long v301;
            long v304;
            long v306;
            long v312;
            long v314;
            long v315;
            long v317;
            long v319;
            long v321;
            long v328;
            long v333;
            long v342;
            long v344;
            long v350;
            long v352;
            long v354;
            long v355;
            long v357;
            long v358;
            long v359;
            long v363;
            long v365;
            long v367;
            long v373;
            long v374;
            long v378;
            byte v379;
            long v381;
            long v383;
            long v390;
            long v395;
            long v404;
            long v406;
            long v412;
            long v414;
            long v418;
            long v421;
            long v423;
            long v430;
            long v435;
            long v444;
            long v446;
            long v452;
            long v457;
            long v458;
            long v462;
            long v468;
            long v475;
            long v477;
            long v478;

        if (arg0 == 0) {
            // goto LABEL_58;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_59;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // label LABEL_63:
            // label LABEL_59:
            // goto LABEL_60;
        }
        if (arg0[1] == 0) {
            // goto LABEL_58;
        }
        if (arg0 == 0) {
            // label LABEL_58:
            // goto LABEL_59;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof C0E) == 0) {
            // goto LABEL_63;
        }
        v20 = Dh.a ^ (*(arg0 + 1));
        v21 = (Dh.a ^ (*(arg0 + 1))) ^ 0x4086324BCA5D;
        if (((int)(NativeSupport.raw(85282, v475))) == 0) {
            v69 = Object.lookup();
            return null;
            v71 = new Class[3];
            v71[0] = MethodHandles.Lookup.class;
            v71[1] = String.class;
            v71[2] = MethodType.class;
            v78 = MethodType.methodType();
            v478 = v69.findStatic();
            return null;
            v83 = new Class[2];
            v83[0] = Integer.TYPE;
            v83[1] = Long.TYPE;
            v93 = MethodType.methodType();
            v95 = new Object[3];
            v95[0] = v69;
            v95[1] = "k";
            v95[2] = v93;
            v475 = InternalUtil.invokeMethodHandle();
            v475 = InternalUtil.spreadOf();
            v101 = NewGlobalRef(v475);
            v475 = sub_46EF4360ED20(a1, 85282, v101);
        }
        v23 = new Object[2];
        v27 = Integer.valueOf();
        v23[0] = v27;
        v31 = Long.valueOf();
        v23[1] = v31;
        v35 = InternalUtil.invokeSpread();
        v39 = kd.q(arg0[0], v35, 0);
        if (((int)(NativeSupport.raw(85283, v475))) == 0) {
            v103 = Object.lookup();
            return null;
            v105 = new Class[3];
            v105[0] = MethodHandles.Lookup.class;
            v105[1] = String.class;
            v105[2] = MethodType.class;
            v111 = MethodType.methodType();
            return null;
            v103.findStatic();
            v119 = new Class[2];
            v125 = GetStaticObjectField(Long.class);
            v119[0] = v125;
            v119[1] = Long.TYPE;
            v128 = MethodType.methodType();
            v130 = new Object[3];
            v130[0] = v103;
            v130[1] = "\u00e1";
            v130[2] = v128;
            v475 = InternalUtil.invokeMethodHandle();
            v475 = InternalUtil.spreadOf();
            v136 = NewGlobalRef(v475);
            v475 = sub_46EF4360ED20(a1, 85283, v136);
        }
        v41 = new Object[2];
        v46 = Long.valueOf();
        v41[0] = v46;
        v47 = Long.valueOf();
        v41[1] = v47;
        v51 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(85284, v475))) == 0) {
            v138 = Object.lookup();
            return null;
            v140 = new Class[3];
            v143 = env;
            NativeSupport.raw(a1, v140, 0, MethodHandles.Lookup.class);
            v140[1] = String.class;
            v140[2] = MethodType.class;
            v148 = MethodType.methodType();
            v138.findStatic();
            return null;
            v477 = new Class[2];
            v477[0] = Integer.TYPE;
            v477[1] = Long.TYPE;
            v163 = MethodType.methodType();
            v165 = new Object[3];
            v165[0] = v138;
            v165[1] = "k";
            v165[2] = v163;
            v475 = InternalUtil.invokeMethodHandle();
            v475 = InternalUtil.spreadOf();
            v169 = NewGlobalRef(v475);
            v475 = sub_46EF4360ED20(a1, 85284, v169);
        }
        v54 = new Object[2];
        v58 = Integer.valueOf();
        v54[0] = v58;
        v62 = Long.valueOf();
        v54[1] = v62;
        v66 = InternalUtil.invokeSpread();
        v173 = kd.v(arg0[0], v66);
        v174 = (int)(v51.booleanValue());
        if (v174 == 0) {
            if (v173 == 0) {
                // goto LABEL_246;
            }
            if ((kd.v(arg0[0], v66)) != 0) {
                if (((int)((int)(kd.v(arg0[0], v66).G()))) != 0) {
                    // goto LABEL_160;
                }
                // label LABEL_246:
                v260 = env;
                if (IllegalStateException.class == 0) {
                    // label LABEL_331:
                    v354 = NativeSupport.raw(a1);
                    // label LABEL_341:
                    // goto LABEL_342;
                }
                v262 = NativeSupport.raw(a1, IllegalStateException.class);
                if (v262 != 0) {
                    if (v262 != 0) {
                        super.<init>(0);
                        Throw(v262);
                    } else {
                        v314 = env;
                        if (NullPointerException.class == 0) {
                            v315 = NativeSupport.raw(a1);
                            // goto LABEL_362;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    v315 = NativeSupport.exceptionOccurred();
                    // label LABEL_362:
                    v359 = env;
                    if (IllegalStateException.class == 0) {
                        // goto LABEL_406;
                    }
                    // goto LABEL_364;
                }
                // goto LABEL_292;
            } else {
                v257 = env;
                if (NullPointerException.class == 0) {
                    v258 = NativeSupport.raw(a1);
                    // label LABEL_262:
                    v273 = env;
                    if (IllegalStateException.class == 0) {
                        NativeSupport.raw(a1);
                        // label LABEL_342:
                        v359 = env;
                        // goto LABEL_406;
                    }
                    if ((NativeSupport.raw(a1, v258, IllegalStateException.class)) == 0) {
                        v359 = env;
                        // label LABEL_364:
                        v379 = NativeSupport.raw(a1, v258, IllegalStateException.class);
                        // label LABEL_410:
                        if (v379 == 0) {
                            // goto LABEL_455;
                        }
                        // label LABEL_412:
                        if (((int)(NativeSupport.raw(85289, v475))) == 0) {
                            v421 = Object.lookup();
                            return null;
                            v423 = new Class[3];
                            v423[0] = MethodHandles.Lookup.class;
                            v423[1] = String.class;
                            v423[2] = MethodType.class;
                            v430 = MethodType.methodType();
                            return null;
                            v421.findStatic();
                            return null;
                            v435 = new Class[3];
                            v435[0] = Object.class;
                            v435[1] = Long.TYPE;
                            v435[2] = Long.TYPE;
                            v444 = MethodType.methodType();
                            v446 = new Object[3];
                            v446[0] = v421;
                            v446[1] = "\u00e1";
                            v446[2] = v444;
                            v475 = InternalUtil.invokeMethodHandle();
                            v475 = InternalUtil.spreadOf();
                            v452 = NewGlobalRef(v475);
                            v475 = sub_46EF4360ED20(a1, 85289, v452);
                        }
                        v352 = new Object[3];
                        v352[0] = v258;
                        // goto LABEL_443;
                    }
                    if (((int)(NativeSupport.raw(85287, v475))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_405;
                        }
                        if (lookup == 0) {
                            // goto LABEL_405;
                        }
                        v276 = Object.lookup();
                        // goto LABEL_405;
                        v278 = env;
                        if (Class.class == 0) {
                            // goto LABEL_402;
                        }
                        v279 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v278 = env;
                        // label LABEL_402:
                        v363 = NativeSupport.raw(a1);
                        // goto LABEL_408;
                        NativeSupport.raw(a1, v279, 2, v282);
                        if (methodType == 0) {
                            // goto LABEL_405;
                        }
                        v286 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_405;
                        }
                        // goto LABEL_405;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_405;
                        }
                        v288 = env;
                        if (self.findStatic == 0) {
                            v363 = NativeSupport.raw(a1);
                            // label LABEL_408:
                            v317 = env;
                            if (IllegalStateException.class == 0) {
                                // goto LABEL_454;
                            }
                            v379 = NativeSupport.raw(a1, v363, IllegalStateException.class);
                            // goto LABEL_410;
                        }
                        v468 = NativeSupport.raw(a1, aBxes);
                        v276.findStatic();
                        if (NativeSupport.hasException()) {
                            // label LABEL_405:
                            v363 = NativeSupport.exceptionOccurred();
                            // goto LABEL_408;
                        }
                        if (IllegalStateException.class == 0) {
                            v354 = NativeSupport.exceptionOccurred();
                            // goto LABEL_341;
                        }
                        v293 = env;
                        if (Class.class == 0) {
                            // goto LABEL_344;
                        }
                        v294 = NativeSupport.raw(a1, 3, Class.class, 0, v468, v286, MethodHandles.Lookup.class);
                        v293 = env;
                        if (Object.class == 0) {
                            // goto LABEL_344;
                        }
                        NativeSupport.raw(a1, v294, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_292;
                        }
                        v299 = env;
                        if (Long.TYPE == 0) {
                            v312 = NativeSupport.raw(a1);
                            // goto LABEL_345;
                        }
                        v301 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v294[1] = v301;
                        v294[2] = Long.TYPE;
                        // label LABEL_292:
                        // label LABEL_345:
                        if ((v312 instanceof IllegalStateException) == 0) {
                            // goto LABEL_401;
                        }
                        // goto LABEL_412;
                        v293 = env;
                        if (Object.class == 0) {
                            // label LABEL_344:
                            v312 = NativeSupport.raw(a1);
                            // goto LABEL_345;
                        }
                        v306 = NativeSupport.raw(a1, 3, Object.class, 0, v294);
                        v306[0] = v276;
                        v306[1] = "\u00e1";
                        v306[2] = v304;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_292;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_292;
                        }
                        v475 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_292;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_292;
                        }
                        v475 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_292;
                        }
                        v365 = NewGlobalRef(v475);
                        v475 = sub_46EF4360ED20(a1, 85287, v365);
                    }
                    v278 = env;
                    v367 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v367[0] = v312;
                    v373 = Long.valueOf();
                    v367[1] = v373;
                    v374 = Long.valueOf();
                    v367[2] = v374;
                    v378 = InternalUtil.invokeSpread();
                    if (v378 != 0) {
                        Throw();
                    } else {
                        v418 = env;
                        if (NullPointerException.class == 0) {
                            v363 = NativeSupport.raw(a1);
                            // goto LABEL_408;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_405;
                    // goto LABEL_402;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v258 = NativeSupport.exceptionOccurred();
            // goto LABEL_262;
        }
        // label LABEL_160:
        if (v378 == 0) {
            // goto LABEL_452;
        }
        return null;
        v181 = Long.valueOf(v21);
        v21[0] = /*value unresolved*/ null;
        v182 = v378.n();
        v183 = v378.n();
        if ((v378.n()) == 0) {
            // goto LABEL_452;
        }
        v183[0] = /*value unresolved*/ null;
        v187 = Dh.q(v378.n());
        if (List.class == 0) {
            // goto LABEL_254;
        }
        if (self.isEmpty == 0) {
            // goto LABEL_254;
        }
        if ((Dh.q(v378.n())) == 0) {
            v265 = env;
            if (NullPointerException.class == 0) {
                v266 = NativeSupport.raw(a1);
                // label LABEL_297:
                v317 = env;
                if ((NativeSupport.raw(a1, v266, IllegalStateException.class)) == 0) {
                    // goto LABEL_455;
                }
                if (((int)(NativeSupport.raw(85291, v475))) == 0) {
                    v319 = Object.lookup();
                    return null;
                    v321 = new Class[3];
                    v321[0] = MethodHandles.Lookup.class;
                    v321[1] = String.class;
                    v321[2] = MethodType.class;
                    v328 = MethodType.methodType();
                    return null;
                    v319.findStatic();
                    return null;
                    v333 = new Class[3];
                    v333[0] = Object.class;
                    v333[1] = Long.TYPE;
                    v333[2] = Long.TYPE;
                    v342 = MethodType.methodType();
                    v344 = new Object[3];
                    v344[0] = v319;
                    v344[1] = "\u00e1";
                    v344[2] = v342;
                    v475 = InternalUtil.invokeMethodHandle();
                    v475 = InternalUtil.spreadOf();
                    v350 = NewGlobalRef(v475);
                    v475 = sub_46EF4360ED20(a1, 85291, v350);
                }
                v352 = new Object[3];
                v352[0] = v266;
                // label LABEL_443:
                v457 = Long.valueOf();
                v352[1] = v457;
                v458 = Long.valueOf();
                v352[2] = v458;
                v462 = InternalUtil.invokeSpread();
                if (v462 != 0) {
                    v414 = env;
                    // goto LABEL_456;
                }
                // label LABEL_452:
                // goto LABEL_60;
                return null;
                // label LABEL_454:
                NativeSupport.raw(a1);
                // goto LABEL_455;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_254:
            v266 = NativeSupport.exceptionOccurred();
            // goto LABEL_297;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_254;
        }
        if (((int)((int)(v462.isEmpty()))) != ((int)(v39 == 0))) {
            v260 = env;
            v269 = NativeSupport.raw(a1, IllegalStateException.class);
            if (v269 != 0) {
                if (v269 != 0) {
                    super.<init>(0);
                    Throw(v269);
                } else {
                    v357 = env;
                    if (NullPointerException.class == 0) {
                        v358 = NativeSupport.raw(a1);
                        // label LABEL_366:
                        v359 = env;
                        if ((NativeSupport.raw(a1, v358)) != 0) {
                            // goto LABEL_369;
                        }
                        // label LABEL_455:
                        v414 = env;
                        // goto LABEL_456;
                        // label LABEL_406:
                        NativeSupport.raw(a1);
                        // goto LABEL_455;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                v358 = NativeSupport.exceptionOccurred();
                // goto LABEL_366;
            }
            v355 = NativeSupport.exceptionOccurred();
            if ((v355 instanceof IllegalStateException) != 0) {
                // label LABEL_369:
                if (((int)(NativeSupport.raw(85293, v475))) == 0) {
                    v381 = Object.lookup();
                    return null;
                    v383 = new Class[3];
                    v383[0] = MethodHandles.Lookup.class;
                    v383[1] = String.class;
                    v383[2] = MethodType.class;
                    v390 = MethodType.methodType();
                    return null;
                    v381.findStatic();
                    return null;
                    v395 = new Class[3];
                    v395[0] = Object.class;
                    v395[1] = Long.TYPE;
                    v395[2] = Long.TYPE;
                    v404 = MethodType.methodType();
                    v406 = new Object[3];
                    v406[0] = v381;
                    v406[1] = "\u00e1";
                    v406[2] = v404;
                    v475 = InternalUtil.invokeMethodHandle();
                    v475 = InternalUtil.spreadOf();
                    v412 = NewGlobalRef(v475);
                    v475 = sub_46EF4360ED20(a1, 85293, v412);
                }
                v352 = new Object[3];
                v352[0] = v355;
                // goto LABEL_443;
            }
            // label LABEL_401:
            v414 = env;
            // label LABEL_456:
            NativeSupport.raw(a1, v355);
            return null;
            // goto LABEL_331;
        }
        v191 = new Dm();
        if (v191 != 0) {
            if (((int)(NativeSupport.raw(85294, v475))) == 0) {
                v193 = Object.lookup();
                return null;
                v195 = new Class[3];
                v195[0] = MethodHandles.Lookup.class;
                v195[1] = String.class;
                v195[2] = MethodType.class;
                v202 = MethodType.methodType();
                return null;
                v193.findStatic();
                return null;
                v207 = new Class[2];
                v207[0] = Integer.TYPE;
                v207[1] = Long.TYPE;
                v217 = MethodType.methodType();
                v219 = new Object[3];
                v219[0] = v193;
                v219[1] = "k";
                v219[2] = v217;
                v475 = InternalUtil.invokeMethodHandle();
                v475 = InternalUtil.spreadOf();
                v225 = NewGlobalRef(v475);
                v475 = sub_46EF4360ED20(a1, 85294, v225);
            }
            v227 = new Object[2];
            v231 = Integer.valueOf();
            v227[0] = v231;
            v235 = Long.valueOf();
            v227[1] = v235;
            v239 = InternalUtil.invokeSpread();
            v247 = Long.valueOf(v20 ^ 0x1D20FAB8D795);
        // [invalid target] v20 ^ 0x1D20FAB8D795[0] = /*value unresolved*/ null;
            v248 = kd.X(arg0[0], v239);
            v249 = kd.X(arg0[0], v239);
            if ((kd.X(arg0[0], v239)) == 0) {
                // goto LABEL_241;
            }
            v249[0] = /*value unresolved*/ null;
            if (v191 != 0) {
                super.<init>(v39, v187, Dh.K(kd.X(arg0[0], v239)));
                return null;
            }
            // label LABEL_241:
            // label LABEL_60:
        }
    }

    // native EA: 0x46ef3805ef00  (([Ljava/lang/Object;)Ljava/util/List;)
    // lift confidence: low
    private static List q(Object[] arg0) {
            byte v10;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            long v37;
            int v43;
            int v44;
            int v45;
            int v48;
            long v55;
            long v57;
            long v64;
            long v69;
            long v79;
            long v81;
            long v87;
            long v89;
            long v93;
            long v97;
            long v101;
            long v106;
            long v108;
            long v115;
            long v120;
            long v130;
            long v132;
            long v138;
            long v140;
            long v144;
            long v148;
            long v152;
            long v157;
            long v159;
            long v166;
            long v171;
            long v181;
            long v183;
            long v189;
            long v191;
            long v195;
            long v199;
            long v203;
            long v208;
            long v210;
            long v217;
            long v222;
            long v232;
            long v234;
            long v240;
            long v242;
            long v246;
            long v250;
            long v254;
            long v263;
            long v268;
            int v278;
            long v283;
            long v285;
            long v288;
            long v293;
            long v300;
            long v306;
            long v309;
            long v311;
            long v317;
            long v322;
            long v324;
            long v327;
            long v328;
            long v332;
            long v333;
            long v339;
            long v340;
            long v344;
            long v345;
            long v348;
            long v350;
            long v353;
            long v354;
            long v357;
            long v359;
            long v366;
            long v368;
            long v373;
            long v374;
            long v379;
            long v381;
            long v384;
            long v386;
            long v392;
            long v394;
            long v396;
            byte v397;
            long v399;
            long v400;
            long v402;
            long v407;
            long v408;
            long v412;
            long v414;
            long v416;
            long v423;
            long v428;
            long v437;
            long v439;
            long v445;
            long v447;
            long v449;
            long v452;
            long v453;
            long v456;
            long v461;
            long v462;
            long v466;
            long v468;
            long v470;
            long v477;
            long v482;
            long v491;
            long v493;
            long v499;
            long v501;
            long v502;
            long v504;
            long v509;
            long v510;
            long v514;
            long v516;
            long v518;
            long v525;
            long v530;
            long v539;
            long v541;
            long v547;
            long v549;
            long v550;
            long v559;
            long v566;
            long v567;
            long v568;
            long v569;
            long v570;
            long v572;
            long v593;
            long v594;
            long v595;
            long v596;
            long v597;

        v569 = 1;
        if (arg0 == 0) {
            // label LABEL_488:
            // label LABEL_489:
            if (NullPointerException.class == 0) {
                // goto LABEL_491;
            }
            // goto LABEL_490;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_489;
        }
        if (Long.class == 0) {
            // goto LABEL_491;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // label LABEL_309:
            // goto LABEL_489;
        }
        if (Long.class == 0) {
            // goto LABEL_491;
        }
        if (self.longValue == 0) {
            // goto LABEL_491;
        }
        if (arg0[1] == 0) {
            // goto LABEL_488;
        }
        v568 = arg0[1].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_491;
        }
        v569 = 0;
        if (arg0 == 0) {
            // goto LABEL_488;
        }
        if ((((int)v569) >= arg0.length) || ((v569 & 0x80000000) != 0)) {
            // goto LABEL_3;
        }
        v568 = arg0[v569];
        if (CJG.class == 0) {
            // goto LABEL_491;
        }
        if ((v568 instanceof CJG) == 0) {
            // label LABEL_310:
            // goto LABEL_309;
        }
        if (Dh.class == 0) {
            // goto LABEL_491;
        }
        if (Dh.a == 0) {
            // goto LABEL_491;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_491;
        }
        v21 = Dh.a ^ v568;
        if (((int)(NativeSupport.raw(85286, v566))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_491;
            }
            if (lookup == 0) {
                // goto LABEL_491;
            }
            v283 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            // goto LABEL_491;
            if (Class.class == 0) {
                // goto LABEL_491;
            }
            v285 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_491;
            }
            v288 = env;
            NativeSupport.raw(a1, v285, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_491;
            }
            v285[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_491;
            }
            v285[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_491;
            }
            v293 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_491;
            }
            if (self.findStatic == 0) {
                // goto LABEL_491;
            }
            v283.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            if (Boolean.class == 0) {
                // goto LABEL_491;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_491;
            }
            if (Class.class == 0) {
                // goto LABEL_491;
            }
            v300 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_491;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_491;
            }
            v306 = GetStaticObjectField(Long.class);
            v300[0] = v306;
            v300[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_491;
            }
            v309 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            if (Object.class == 0) {
                // goto LABEL_491;
            }
            v311 = new Object[3];
            v311[0] = v283;
            v311[1] = "\u00e1";
            v311[2] = v309;
            if (InternalUtil.class == 0) {
                // goto LABEL_491;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_491;
            }
            v566 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_491;
            }
            v566 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            v317 = NewGlobalRef(v566);
            v566 = sub_46EF4360ED20(a1, 85286, v317);
        }
        if (Object.class == 0) {
            // goto LABEL_491;
        }
        v23 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_491;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_491;
        }
        v28 = Long.valueOf();
        v23[0] = v28;
        if (NativeSupport.hasException()) {
            // goto LABEL_491;
        }
        v29 = Long.valueOf();
        v23[1] = v29;
        if (NativeSupport.hasException()) {
            // goto LABEL_491;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_491;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_491;
        }
        v33 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_491;
        }
        if (Boolean.class == 0) {
            // goto LABEL_491;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_491;
        }
        v567 = (int)(v33.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_491;
        }
        if (ArrayList.class == 0) {
            // goto LABEL_491;
        }
        v37 = new ArrayList();
        if (v37 == 0) {
            // goto LABEL_491;
        }
        if (CJG.class == 0) {
            // goto LABEL_491;
        }
        if (self.G == 0) {
            // goto LABEL_491;
        }
        if (v568 == 0) {
            // goto LABEL_488;
        }
        v570 = v568.G();
        if (NativeSupport.hasException()) {
            // goto LABEL_491;
        }
        if (self. >= init>) {
            // goto LABEL_491;
        }
        if (v37 == 0) {
            // goto LABEL_488;
        }
        super.<init>(v570);
        if (NativeSupport.hasException()) {
            // goto LABEL_491;
        }
        v572 = v567;
        if (CJG.class == 0) {
            // goto LABEL_491;
        }
        if (self.iterator == 0) {
            // goto LABEL_491;
        }
        if (v568 == 0) {
            // goto LABEL_488;
        }
        v567 = v568.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_491;
        }
        if (Iterator.class == 0) {
            // goto LABEL_491;
        }
        v593 = v21 ^ 0x33C1EC20B0A4;
        v43 = -(v21 != 0x43E22C6A348B8F84);
        if (v21 > 0x43E22C6A348B8F84) {
        }
        v44 = -(v21 != 0);
        if (v21 < 0) {
        }
        v45 = -(v21 != 0x764089E7833DBAE5);
        if (v21 > 0x764089E7833DBAE5) {
        }
        v597 = v21 ^ 0x601CC2A41AF95E06;
        v596 = v21 ^ 0x6C63402BD81129A6;
        v595 = v21 ^ 0x6A5FF26BEDC20EB;
        v594 = v21 ^ 0x1FE6EA5874538018;
        // label LABEL_51:
        if (self.hasNext == 0) {
            // goto LABEL_491;
        }
        if (v567 == 0) {
            // goto LABEL_488;
        }
        v567 = (int)(v567.hasNext());
        if (NativeSupport.hasException()) {
            // goto LABEL_491;
        }
        if (((int)v567) != 0) {
            if (self.next == 0) {
                // goto LABEL_491;
            }
            if (v567 != 0) {
                v567 = v567.next();
                // goto LABEL_58;
                // goto LABEL_491;
            }
            if (NullPointerException.class == 0) {
                // goto LABEL_491;
            }
            // goto LABEL_490;
        }
        while (1) {
            v568 = __PAIR64__((int)(v21 >>> 32), 1);
            if (v21 < 0x764089E7833DBAE6) {
                break;
            }
            if ((0 + 1) >= 0x100) {
            } else {
                ++v48;
            }
            // label LABEL_58:
            if (CJQ.class == 0) {
                // goto LABEL_491;
            }
            if ((v37 instanceof CJQ) == 0) {
                // goto LABEL_310;
            }
            v568 = v572;
            if (((int)v572) != 0) {
                if (CJQ.class == 0) {
                    v322 = NativeSupport.exceptionOccurred();
                    v324 = env;
                    if (IllegalStateException.class == 0) {
                        // goto LABEL_368;
                    }
                    if ((NativeSupport.raw(a1, v322, IllegalStateException.class)) == 0) {
                        if ((v322 instanceof IllegalStateException) == 0) {
                            // goto LABEL_550;
                        }
                        // goto LABEL_424;
                    }
                    // label LABEL_354:
                    if (((int)(NativeSupport.raw(85288, v566))) != 0) {
                        // label LABEL_355:
                        v332 = env;
                        v333 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v333[0] = v322;
                        v339 = Long.valueOf();
                        v333[1] = v339;
                        v340 = Long.valueOf();
                        v333[2] = v340;
                        v344 = InternalUtil.invokeSpread();
                        if (v344 != 0) {
                            Throw();
                            // goto LABEL_380;
                        }
                        v549 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_380;
                        v354 = NativeSupport.raw(a1);
                        // label LABEL_413:
                        v396 = env;
                        if (IllegalStateException.class == 0) {
                            // goto LABEL_494;
                        }
                        v397 = NativeSupport.raw(a1, v354, IllegalStateException.class);
                        // goto LABEL_423;
                        // label LABEL_380:
                        v354 = NativeSupport.exceptionOccurred();
                        // goto LABEL_413;
                    } else {
                        if (Object.class == 0) {
                            // goto LABEL_380;
                        }
                        if (lookup == 0) {
                            // goto LABEL_380;
                        }
                        v353 = Object.lookup();
                        // goto LABEL_380;
                        v332 = env;
                        v359 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v332 = env;
                        NativeSupport.raw(a1, v359, 0, MethodHandles.Lookup.class);
                        v332 = env;
                        NativeSupport.raw(a1, v359, 1, String.class);
                        v332 = env;
                        NativeSupport.raw(a1, v359, 2, MethodType.class);
                        v366 = MethodType.methodType();
                        v368 = env;
                        if (self.findStatic == 0) {
                            v354 = NativeSupport.raw(a1);
                            // goto LABEL_413;
                        }
                        v559 = NativeSupport.raw(a1, aBxes);
                        v353.findStatic();
                        if (IllegalStateException.class == 0) {
                            v357 = NativeSupport.exceptionOccurred();
                            // goto LABEL_384;
                        }
                        v373 = env;
                        v374 = NativeSupport.raw(a1, 3, Class.class, 0, v559, v366, MethodHandles.Lookup.class, v566);
                        v373 = env;
                        NativeSupport.raw(a1, v374, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_409;
                        }
                        v379 = env;
                        if (Long.TYPE == 0) {
                            v392 = NativeSupport.raw(a1);
                            // goto LABEL_410;
                        }
                        v381 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v374[1] = v381;
                        v374[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_409;
                        }
                        v384 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_409;
                        }
                        v373 = env;
                        v386 = NativeSupport.raw(a1, 3, Object.class, 0, v374);
                        v386[0] = v353;
                        v386[1] = "\u00e1";
                        v386[2] = v384;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_409;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_409;
                        }
                        v566 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_409;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_409;
                        }
                        v566 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_409;
                        }
                        v550 = NewGlobalRef(v566);
                        v566 = sub_46EF4360ED20(a1, 85288, v550);
                        // goto LABEL_355;
                        v392 = NativeSupport.raw(a1);
                        // goto LABEL_410;
                        // goto LABEL_380;
                    }
                    v354 = NativeSupport.raw(a1);
                    // goto LABEL_413;
                }
                if (self.p == 0) {
                    // goto LABEL_351;
                }
                if (v344 == 0) {
                    v327 = env;
                    if (NullPointerException.class != 0) {
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_351:
                        v328 = NativeSupport.exceptionOccurred();
                    } else {
                        v328 = NativeSupport.raw(a1);
                    }
                    v324 = env;
                    if ((NativeSupport.raw(a1, v328, IllegalStateException.class)) == 0) {
                        v345 = env;
                        // goto LABEL_422;
                    }
                    // goto LABEL_354;
                    // label LABEL_368:
                    NativeSupport.raw(a1);
                    // goto LABEL_369;
                }
                v567 = (int)(v344.p());
                if (NativeSupport.hasException()) {
                    // goto LABEL_351;
                }
                if (((int)v567) == 0) {
                    v348 = env;
                    v350 = NativeSupport.raw(a1, IllegalStateException.class);
                    if (v350 != 0) {
                        if (self. >= init>) {
                            // goto LABEL_419;
                        }
                        if (v350 != 0) {
                            super.<init>(&0);
                            Throw(v350);
                            // label LABEL_419:
                            v400 = NativeSupport.exceptionOccurred();
                        } else {
                            v399 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_419;
                            v400 = NativeSupport.raw(a1);
                        }
                        v345 = env;
                        // label LABEL_422:
                        v397 = NativeSupport.raw(a1, v400, IllegalStateException.class);
                        // label LABEL_423:
                        if (v397 == 0) {
                            // goto LABEL_550;
                        }
                        // label LABEL_424:
                        // label LABEL_425:
                        if (((int)(NativeSupport.raw(85290, v566))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_491;
                            }
                            if (lookup == 0) {
                                // goto LABEL_491;
                            }
                            v414 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_491;
                            }
                            // goto LABEL_491;
                            if (Class.class == 0) {
                                // goto LABEL_491;
                            }
                            v416 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_491;
                            }
                            v416[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_491;
                            }
                            v416[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_491;
                            }
                            v416[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_491;
                            }
                            v423 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_491;
                            }
                            // goto LABEL_491;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_491;
                            }
                            if (self.findStatic == 0) {
                                // goto LABEL_491;
                            }
                            v414.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_491;
                            }
                            // goto LABEL_491;
                            if (Class.class == 0) {
                                // goto LABEL_491;
                            }
                            v428 = new Class[3];
                            if (Object.class == 0) {
                                // goto LABEL_491;
                            }
                            v428[0] = Object.class;
                            if (Long.class == 0) {
                                // goto LABEL_491;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_491;
                            }
                            v428[1] = Long.TYPE;
                            v428[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_491;
                            }
                            v437 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_491;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_491;
                            }
                            v439 = new Object[3];
                            v439[0] = v414;
                            v439[1] = "\u00e1";
                            v439[2] = v437;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_491;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_491;
                            }
                            v566 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_491;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_491;
                            }
                            v566 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_491;
                            }
                            v445 = NewGlobalRef(v566);
                            v566 = sub_46EF4360ED20(a1, 85290, v445);
                        }
                        if (Object.class == 0) {
                            // goto LABEL_491;
                        }
                        v402 = new Object[3];
                        v402[0] = v400;
                        if (Long.class == 0) {
                            // goto LABEL_491;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_491;
                        }
                        v407 = Long.valueOf();
                        v402[1] = v407;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_491;
                        }
                        v408 = Long.valueOf();
                        v402[2] = v408;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_491;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_491;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_491;
                        }
                        v412 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_491;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_491;
                        }
                        if (v412 != 0) {
                            // goto LABEL_436;
                        }
                        // label LABEL_490:
                        // goto LABEL_491;
                        // label LABEL_549:
                        NativeSupport.raw(a1);
                        // goto LABEL_550;
                    }
                    // label LABEL_409:
                    v392 = NativeSupport.exceptionOccurred();
                    // label LABEL_410:
                    if ((v392 instanceof IllegalStateException) != 0) {
                        // goto LABEL_425;
                    }
                    // label LABEL_528:
                    Throw(v392);
                    // goto LABEL_491;
                    v357 = NativeSupport.raw(a1);
                    // label LABEL_384:
                    // label LABEL_369:
                    v345 = env;
                    // goto LABEL_549;
                }
            }
            if (CJQ.class == 0) {
                // goto LABEL_491;
            }
            if (self.e == 0) {
                // goto LABEL_491;
            }
            if (v37 == 0) {
                // goto LABEL_488;
            }
            v567 = v37.e();
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            v568 = 19971;
            if (((int)(NativeSupport.raw(85292, v566))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_491;
                }
                if (lookup == 0) {
                    // goto LABEL_491;
                }
                v55 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_491;
                }
                // goto LABEL_491;
                if (Class.class == 0) {
                    // goto LABEL_491;
                }
                v57 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_491;
                }
                v57[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_491;
                }
                v57[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_491;
                }
                v57[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_491;
                }
                v64 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_491;
                }
                // goto LABEL_491;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_491;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_491;
                }
                v55.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_491;
                }
                // goto LABEL_491;
                if (Class.class == 0) {
                    // goto LABEL_491;
                }
                v69 = new Class[2];
                if (Integer.class == 0) {
                    // goto LABEL_491;
                }
                if (Integer.TYPE == 0) {
                    // goto LABEL_491;
                }
                v69[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_491;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_491;
                }
                v69[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_491;
                }
                v79 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_491;
                }
                if (Object.class == 0) {
                    // goto LABEL_491;
                }
                v81 = new Object[3];
                v81[0] = v55;
                v81[1] = "k";
                v81[2] = v79;
                if (InternalUtil.class == 0) {
                    // goto LABEL_491;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_491;
                }
                v566 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_491;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_491;
                }
                v566 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_491;
                }
                v87 = NewGlobalRef(v566);
                v566 = sub_46EF4360ED20(a1, 85292, v87);
            }
            if (Object.class == 0) {
                // goto LABEL_491;
            }
            v89 = new Object[2];
            if (Integer.class == 0) {
                // goto LABEL_491;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_491;
            }
            v93 = Integer.valueOf();
            v89[0] = v93;
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            if (Long.class == 0) {
                // goto LABEL_491;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_491;
            }
            v97 = Long.valueOf();
            v89[1] = v97;
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_491;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_491;
            }
            v101 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            if (kd.class == 0) {
                // goto LABEL_491;
            }
            if (kd.X == 0) {
                // goto LABEL_491;
            }
            v567 = kd.X(v567);
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            v568 = 14756;
            if (((int)(NativeSupport.raw(85295, v566))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_491;
                }
                if (lookup == 0) {
                    // goto LABEL_491;
                }
                v106 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_491;
                }
                // goto LABEL_491;
                if (Class.class == 0) {
                    // goto LABEL_491;
                }
                v108 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_491;
                }
                v108[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_491;
                }
                v108[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_491;
                }
                v108[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_491;
                }
                v115 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_491;
                }
                // goto LABEL_491;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_491;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_491;
                }
                v106.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_491;
                }
                // goto LABEL_491;
                if (Class.class == 0) {
                    // goto LABEL_491;
                }
                v120 = new Class[2];
                if (Integer.class == 0) {
                    // goto LABEL_491;
                }
                if (Integer.TYPE == 0) {
                    // goto LABEL_491;
                }
                v120[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_491;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_491;
                }
                v120[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_491;
                }
                v130 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_491;
                }
                if (Object.class == 0) {
                    // goto LABEL_491;
                }
                v132 = new Object[3];
                v132[0] = v106;
                v132[1] = "k";
                v132[2] = v130;
                if (InternalUtil.class == 0) {
                    // goto LABEL_491;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_491;
                }
                v566 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_491;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_491;
                }
                v566 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_491;
                }
                v138 = NewGlobalRef(v566);
                v566 = sub_46EF4360ED20(a1, 85295, v138);
            }
            if (Object.class == 0) {
                // goto LABEL_491;
            }
            v140 = new Object[2];
            if (Integer.class == 0) {
                // goto LABEL_491;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_491;
            }
            v144 = Integer.valueOf();
            v140[0] = v144;
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            if (Long.class == 0) {
                // goto LABEL_491;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_491;
            }
            v148 = Long.valueOf();
            v140[1] = v148;
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_491;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_491;
            }
            v152 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            v569 = -1;
            if (kd.class == 0) {
                // goto LABEL_491;
            }
            if (kd.q == 0) {
                // goto LABEL_491;
            }
            v567 = kd.q(v567);
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            v568 = 12524;
            if (((int)(NativeSupport.raw(85296, v566))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_491;
                }
                if (lookup == 0) {
                    // goto LABEL_491;
                }
                v157 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_491;
                }
                // goto LABEL_491;
                if (Class.class == 0) {
                    // goto LABEL_491;
                }
                v159 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_491;
                }
                v159[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_491;
                }
                v159[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_491;
                }
                v159[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_491;
                }
                v166 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_491;
                }
                // goto LABEL_491;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_491;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_491;
                }
                v157.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_491;
                }
                // goto LABEL_491;
                if (Class.class == 0) {
                    // goto LABEL_491;
                }
                v171 = new Class[2];
                if (Integer.class == 0) {
                    // goto LABEL_491;
                }
                if (Integer.TYPE == 0) {
                    // goto LABEL_491;
                }
                v171[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_491;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_491;
                }
                v171[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_491;
                }
                v181 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_491;
                }
                if (Object.class == 0) {
                    // goto LABEL_491;
                }
                v183 = new Object[3];
                v183[0] = v157;
                v183[1] = "k";
                v183[2] = v181;
                if (InternalUtil.class == 0) {
                    // goto LABEL_491;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_491;
                }
                v566 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_491;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_491;
                }
                v566 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_491;
                }
                v189 = NewGlobalRef(v566);
                v566 = sub_46EF4360ED20(a1, 85296, v189);
            }
            if (Object.class == 0) {
                // goto LABEL_491;
            }
            v191 = new Object[2];
            if (Integer.class == 0) {
                // goto LABEL_491;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_491;
            }
            v195 = Integer.valueOf();
            v191[0] = v195;
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            if (Long.class == 0) {
                // goto LABEL_491;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_491;
            }
            v199 = Long.valueOf();
            v191[1] = v199;
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_491;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_491;
            }
            v203 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            v569 = -1;
            if (kd.class == 0) {
                // goto LABEL_491;
            }
            if (kd.q == 0) {
                // goto LABEL_491;
            }
            v567 = kd.q(v567);
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            v568 = 4126;
            if (((int)(NativeSupport.raw(85297, v566))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_491;
                }
                if (lookup == 0) {
                    // goto LABEL_491;
                }
                v208 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_491;
                }
                // goto LABEL_491;
                if (Class.class == 0) {
                    // goto LABEL_491;
                }
                v210 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_491;
                }
                v210[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_491;
                }
                v210[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_491;
                }
                v210[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_491;
                }
                v217 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_491;
                }
                // goto LABEL_491;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_491;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_491;
                }
                v208.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_491;
                }
                // goto LABEL_491;
                if (Class.class == 0) {
                    // goto LABEL_491;
                }
                v222 = new Class[2];
                if (Integer.class == 0) {
                    // goto LABEL_491;
                }
                if (Integer.TYPE == 0) {
                    // goto LABEL_491;
                }
                v222[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_491;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_491;
                }
                v222[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_491;
                }
                v232 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_491;
                }
                if (Object.class == 0) {
                    // goto LABEL_491;
                }
                v234 = new Object[3];
                v234[0] = v208;
                v234[1] = "k";
                v234[2] = v232;
                if (InternalUtil.class == 0) {
                    // goto LABEL_491;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_491;
                }
                v566 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_491;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_491;
                }
                v566 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_491;
                }
                v240 = NewGlobalRef(v566);
                v566 = sub_46EF4360ED20(a1, 85297, v240);
            }
            if (Object.class == 0) {
                // goto LABEL_491;
            }
            v242 = new Object[2];
            if (Integer.class == 0) {
                // goto LABEL_491;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_491;
            }
            v246 = Integer.valueOf();
            v242[0] = v246;
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            if (Long.class == 0) {
                // goto LABEL_491;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_491;
            }
            v250 = Long.valueOf();
            v242[1] = v250;
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_491;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_491;
            }
            v254 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            v569 = -1;
            if (kd.class == 0) {
                // goto LABEL_491;
            }
            if (kd.q == 0) {
                // goto LABEL_491;
            }
            v567 = kd.q(v567);
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            if (String.class == 0) {
                // goto LABEL_474;
            }
            if (self.isBlank == 0) {
                // goto LABEL_474;
            }
            if (v567 == 0) {
                v452 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_474:
                    v453 = NativeSupport.exceptionOccurred();
                } else {
                    v453 = NativeSupport.raw(a1);
                }
                v396 = env;
                if ((NativeSupport.raw(a1, v453, IllegalStateException.class)) != 0) {
                    if (((int)(NativeSupport.raw(85298, v566))) != 0) {
                        // label LABEL_478:
                        v456 = new Object[3];
                        v456[0] = v453;
                        v461 = Long.valueOf();
                        v456[1] = v461;
                        v462 = Long.valueOf();
                        v456[2] = v462;
                        v466 = InternalUtil.invokeSpread();
                        if (v466 == 0) {
                            // goto LABEL_488;
                        }
                        // label LABEL_436:
                        Throw();
                        // goto LABEL_491;
                    } else {
                        v468 = Object.lookup();
                        v470 = new Class[3];
                        v470[0] = MethodHandles.Lookup.class;
                        v470[1] = String.class;
                        v470[2] = MethodType.class;
                        v477 = MethodType.methodType();
                        v468.findStatic();
                        v482 = new Class[3];
                        v482[0] = Object.class;
                        v482[1] = Long.TYPE;
                        v482[2] = Long.TYPE;
                        v491 = MethodType.methodType();
                        v493 = new Object[3];
                        v493[0] = v468;
                        v493[1] = "\u00e1";
                        v493[2] = v491;
                        v566 = InternalUtil.invokeMethodHandle();
                        v566 = InternalUtil.spreadOf();
                        v499 = NewGlobalRef(v566);
                        v566 = sub_46EF4360ED20(a1, 85298, v499);
                        // goto LABEL_478;
                    }
                    // goto LABEL_491;
                }
                // label LABEL_550:
                Throw(v453);
                // goto LABEL_491;
                // label LABEL_494:
                NativeSupport.raw(a1);
                // goto LABEL_550;
            }
            v567 = (int)(v466.isBlank());
            if (NativeSupport.hasException()) {
                // goto LABEL_474;
            }
            v568 = __PAIR64__((int)(v21 >>> 32), v572);
            if (v21 <= 0x69FB0E84423923C7) {
                if (((int)v572) == 0) {
                    if (1 >= 0) {
                        if (1 >= 0) {
                            // label LABEL_264:
                            // goto LABEL_274;
                        }
                        // goto LABEL_270;
                    }
                    // goto LABEL_265;
                }
                if (((int)v567) != 0) {
                    // goto LABEL_466;
                }
                v567 = v567;
                if (1 >= 0) {
                    v569 = __PAIR64__((int)(v21 >>> 32), 1);
                    if (1 >= 0) {
                        // goto LABEL_264;
                    }
                    // label LABEL_268:
                    v568 = 1;
                    if (((int)v567) <= 0) {
                        // goto LABEL_466;
                    }
                    v567 = v567;
                    // goto LABEL_270;
                }
                // goto LABEL_260;
            }
            if (1 < 0) {
                if (((int)v572) != 0) {
                    // label LABEL_260:
                    if (v567 < 0) {
                        // goto LABEL_466;
                    }
                    v567 = v567;
                }
                // label LABEL_265:
                v568 = v572;
            }
            v569 = __PAIR64__((int)(v21 >>> 32), 1);
            if (1 < 0) {
                if (((int)v572) != 0) {
                    // goto LABEL_268;
                }
                // label LABEL_270:
                v568 = v572;
            }
            if (1 < 0) {
                if (((int)v572) == 0) {
                    v567 = 0;
                    // goto LABEL_300;
                }
                v568 = 1;
            }
            // label LABEL_274:
            if (((int)v567) < 1) {
                // label LABEL_466:
                v447 = env;
                if (IllegalStateException.class == 0) {
                    v322 = NativeSupport.raw(a1);
                    v345 = env;
                    // goto LABEL_549;
                }
                v449 = NativeSupport.raw(a1, IllegalStateException.class);
                if (v449 != 0) {
                    if (self. >= init>) {
                        // goto LABEL_531;
                    }
                    if (v449 != 0) {
                        super.<init>(&0);
                        Throw(v449);
                        // label LABEL_531:
                        v502 = NativeSupport.exceptionOccurred();
                    } else {
                        v501 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_531;
                        v502 = NativeSupport.raw(a1);
                    }
                    v345 = env;
                    if (IllegalStateException.class == 0) {
                        // goto LABEL_549;
                    }
                    if ((NativeSupport.raw(a1, v502)) == 0) {
                        // goto LABEL_550;
                    }
                } else {
                    v394 = NativeSupport.exceptionOccurred();
                    if ((v394 instanceof IllegalStateException) == 0) {
                        // goto LABEL_528;
                    }
                }
                if (((int)(NativeSupport.raw(85303, v566))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_491;
                    }
                    if (lookup == 0) {
                        // goto LABEL_491;
                    }
                    v516 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_491;
                    }
                    // goto LABEL_491;
                    if (Class.class == 0) {
                        // goto LABEL_491;
                    }
                    v518 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_491;
                    }
                    v518[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_491;
                    }
                    v518[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_491;
                    }
                    v518[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_491;
                    }
                    v525 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_491;
                    }
                    // goto LABEL_491;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_491;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_491;
                    }
                    v516.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_491;
                    }
                    // goto LABEL_491;
                    if (Class.class == 0) {
                        // goto LABEL_491;
                    }
                    v530 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_491;
                    }
                    v530[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_491;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_491;
                    }
                    v530[1] = Long.TYPE;
                    v530[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_491;
                    }
                    v539 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_491;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_491;
                    }
                    v541 = new Object[3];
                    v541[0] = v516;
                    v541[1] = "\u00e1";
                    v541[2] = v539;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_491;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_491;
                    }
                    v566 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_491;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_491;
                    }
                    v566 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_491;
                    }
                    v547 = NewGlobalRef(v566);
                    v566 = sub_46EF4360ED20(a1, 85303, v547);
                }
                if (Object.class == 0) {
                    // goto LABEL_491;
                }
                v504 = new Object[3];
                v504[0] = v394;
                if (Long.class == 0) {
                    // goto LABEL_491;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_491;
                }
                v509 = Long.valueOf();
                v504[1] = v509;
                if (NativeSupport.hasException()) {
                    // goto LABEL_491;
                }
                v510 = Long.valueOf();
                v504[2] = v510;
                if (NativeSupport.hasException()) {
                    // goto LABEL_491;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_491;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_491;
                }
                v514 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_491;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_491;
                }
                if (v514 != 0) {
                    // goto LABEL_436;
                }
                // label LABEL_547:
                if (NullPointerException.class == 0) {
                    // goto LABEL_491;
                }
                // goto LABEL_490;
            }
            if (LO.class == 0) {
                // goto LABEL_491;
            }
            v263 = new LO();
            if (v263 == 0) {
                // goto LABEL_491;
            }
            if (Object.class == 0) {
                // goto LABEL_491;
            }
            // goto LABEL_491;
            if (Long.class == 0) {
                // goto LABEL_491;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_491;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            v268 = Long.valueOf(v593);
            v593[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            if (v567 == 0) {
                // goto LABEL_547;
            }
            v567[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            if (Dh.class == 0) {
                // goto LABEL_491;
            }
            if (Dh.B == 0) {
                // goto LABEL_491;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            if (LO.class == 0) {
                // goto LABEL_491;
            }
            if (self. >= init>) {
                // goto LABEL_491;
            }
            if (v263 == 0) {
                // goto LABEL_547;
            }
            super.<init>(v567);
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            if (List.class == 0) {
                // goto LABEL_491;
            }
            if (self.add == 0) {
                // goto LABEL_491;
            }
            if (v37 == 0) {
                // goto LABEL_547;
            }
            v567 = v37.add(v263);
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            v567 = v572;
            if (((int)v572) != 0) {
                v278 = 0 + 1;
                if ((0 + 1) >= 0x100) {
        }
                if (Iterator.class == 0) {
                    // goto LABEL_491;
                }
                // goto LABEL_51;
            }
            // label LABEL_300:
        }
        if (List.class == 0) {
            // goto LABEL_491;
        }
        if (List.copyOf == 0) {
            // goto LABEL_491;
        }
        v567 = List.copyOf(v567);
        if (NativeSupport.hasException()) {
            // goto LABEL_491;
        }
        if (0 != 0) {
            PopLocalFrame(v567);
        }
            return PopLocalFrame(v567);
    }

    // native EA: 0x46ef38065b70  (([Ljava/lang/Object;)La/SU;)
    // lift confidence: low
    private static SU B(Object[] arg0) {
            byte v10;
            long v21;
            long v23;
            long v27;
            long v31;
            long v35;
            long v40;
            long v45;
            long v46;
            long v50;
            long v53;
            long v57;
            long v61;
            long v64;
            long v66;
            long v73;
            long v78;
            long v88;
            long v90;
            long v96;
            long v98;
            long v100;
            long v107;
            long v115;
            long v123;
            long v125;
            long v131;
            long v133;
            long v135;
            long v142;
            long v156;
            long v158;
            long v162;
            long v166;
            long v173;
            long v175;
            long v182;
            long v187;
            long v197;
            long v199;
            long v205;
            long v207;
            long v211;
            long v215;
            long v219;
            long v224;
            long v226;
            long v233;
            long v238;
            long v248;
            long v250;
            long v256;
            long v258;
            long v262;
            long v266;
            long v270;
            long v275;
            long v277;
            long v284;
            long v289;
            long v299;
            long v301;
            long v307;
            long v309;
            long v313;
            long v317;
            long v321;
            int v328;
            long v331;
            long v332;
            long v334;
            long v336;
            long v340;
            long v342;
            long v344;
            long v345;
            long v348;
            long v352;
            long v354;
            long v360;
            long v361;
            long v366;
            long v368;
            long v371;
            long v373;
            long v379;
            long v382;
            long v384;
            long v385;
            long v387;
            long v388;
            long v389;
            long v392;
            long v394;
            long v395;
            long v398;
            long v402;
            long v404;
            long v410;
            long v411;
            long v416;
            long v418;
            long v421;
            long v423;
            long v429;
            long v430;
            long v432;
            long v438;
            long v439;
            long v443;
            long v444;
            long v446;
            long v448;
            long v455;
            long v460;
            long v469;
            long v471;
            long v477;
            long v479;
            long v481;
            long v484;
            long v486;
            long v487;
            long v490;
            long v494;
            long v496;
            long v502;
            long v503;
            long v508;
            long v510;
            long v513;
            long v515;
            long v521;
            long v522;
            long v524;
            long v530;
            long v531;
            long v535;
            long v537;
            long v539;
            long v541;
            long v543;
            long v549;
            long v550;
            long v554;
            long v556;
            long v558;
            long v562;
            long v565;
            long v567;
            long v574;
            long v579;
            long v588;
            long v590;
            long v596;
            long v601;
            long v602;
            long v606;
            long v613;
            long v615;
            long v618;
            long v623;
            long v624;
            long v625;
            long v626;
            long v627;
            long v628;
            long v631;

        v626 = 1;
        if (arg0 == 0) {
            // goto LABEL_54;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_55;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // label LABEL_59:
            // label LABEL_55:
            // goto LABEL_56;
        }
        if (arg0[1] == 0) {
            // goto LABEL_54;
        }
        v625 = arg0[1].longValue();
        v626 = 0;
        if (arg0 == 0) {
            // label LABEL_54:
            // goto LABEL_55;
        }
        if ((((int)v626) >= arg0.length) || (((int)v626) < 0)) {
            // goto LABEL_3;
        }
        v625 = arg0[v626];
        if ((v625 instanceof C0E) == 0) {
            // goto LABEL_59;
        }
        v625 = (int)(((int)(v625 >>> 32)) >>> 32);
        v21 = Dh.a ^ v625;
        v625 = 14935;
        v626 = v21 ^ 0x5CA1D76BBE4C52DC;
        if (((int)(NativeSupport.raw(85304, v623))) == 0) {
            v64 = Object.lookup();
            return null;
            v66 = new Class[3];
            v66[0] = MethodHandles.Lookup.class;
            v66[1] = String.class;
            v66[2] = MethodType.class;
            v73 = MethodType.methodType();
            v64.findStatic();
            return null;
            v78 = new Class[2];
            v78[0] = Integer.TYPE;
            v78[1] = Long.TYPE;
            v88 = MethodType.methodType();
            v90 = new Object[3];
            v90[0] = v64;
            v90[1] = "k";
            v90[2] = v88;
            v623 = InternalUtil.invokeMethodHandle();
            v623 = InternalUtil.spreadOf();
            v96 = NewGlobalRef(v623);
            v623 = sub_46EF4360ED20(a1, 85304, v96);
        }
        v23 = new Object[2];
        v27 = Integer.valueOf();
        v23[0] = v27;
        v31 = Long.valueOf();
        v23[1] = v31;
        v35 = InternalUtil.invokeSpread();
        v624 = kd.X(v625);
        if (((int)(NativeSupport.raw(85305, v623))) == 0) {
            v98 = Object.lookup();
            return null;
            v100 = new Class[3];
            v100[0] = MethodHandles.Lookup.class;
            v100[1] = String.class;
            v100[2] = MethodType.class;
            v107 = MethodType.methodType();
            return null;
            v98.findStatic();
            v115 = new Class[2];
            v115[0] = Long.TYPE;
            v115[1] = Long.TYPE;
            v123 = MethodType.methodType();
            v125 = new Object[3];
            v125[0] = v98;
            v125[1] = "\u00e1";
            v125[2] = v123;
            v623 = InternalUtil.invokeMethodHandle();
            v623 = InternalUtil.spreadOf();
            v131 = NewGlobalRef(v623);
            v623 = sub_46EF4360ED20(a1, 85305, v131);
        }
        v40 = new Object[2];
        v45 = Long.valueOf();
        v40[0] = v45;
        v46 = Long.valueOf();
        v40[1] = v46;
        v50 = InternalUtil.invokeSpread();
        v624 = (int)(v50.booleanValue());
        v626 = 17852;
        v627 = v21 ^ 0x3B4A7B790BFAAD39;
        if (((int)(NativeSupport.raw(85307, v623))) == 0) {
            v133 = Object.lookup();
            return null;
            v135 = new Class[3];
            v135[0] = MethodHandles.Lookup.class;
            v135[1] = String.class;
            v135[2] = MethodType.class;
            v142 = MethodType.methodType();
            return null;
            v133.findStatic();
            return null;
            v631 = new Class[2];
            v631[0] = Integer.TYPE;
            v631[1] = Long.TYPE;
            v156 = MethodType.methodType();
            v158 = new Object[3];
            v158[0] = v133;
            v158[1] = "k";
            v158[2] = v156;
            v623 = InternalUtil.invokeMethodHandle();
            v623 = InternalUtil.spreadOf();
            v162 = NewGlobalRef(v623);
            v623 = sub_46EF4360ED20(a1, 85307, v162);
        }
        v53 = new Object[2];
        v57 = Integer.valueOf();
        v53[0] = v57;
        v61 = Long.valueOf();
        v53[1] = v61;
        v166 = InternalUtil.invokeSpread();
        v625 = kd.x(v625);
        if ((v625 instanceof a4) == 0) {
            // goto LABEL_56;
        }
        v626 = 13386;
        v627 = v21 ^ 0x2BF43B6624955CC8;
        if (((int)(NativeSupport.raw(85309, v623))) == 0) {
            v173 = Object.lookup();
            return null;
            v175 = new Class[3];
            v175[0] = MethodHandles.Lookup.class;
            v175[1] = String.class;
            v175[2] = MethodType.class;
            v182 = MethodType.methodType();
            return null;
            v631 = v173.findStatic();
            return null;
            v187 = new Class[2];
            v187[0] = Integer.TYPE;
            v187[1] = Long.TYPE;
            v197 = MethodType.methodType();
            v199 = new Object[3];
            v199[0] = v173;
            v199[1] = "k";
            v199[2] = v197;
            v623 = InternalUtil.invokeMethodHandle();
            v623 = InternalUtil.spreadOf();
            v205 = NewGlobalRef(v623);
            v623 = sub_46EF4360ED20(a1, 85309, v205);
        }
        v207 = new Object[2];
        v211 = Integer.valueOf();
        v207[0] = v211;
        v215 = Long.valueOf();
        v207[1] = v215;
        v219 = InternalUtil.invokeSpread();
        v627 = -1;
        v625 = kd.q(v625);
        v631 = v625;
        v625 = 17188;
        v626 = v21 ^ 0x4B9BA5A947AE2BA5;
        if (((int)(NativeSupport.raw(85310, v623))) == 0) {
            v224 = Object.lookup();
            return null;
            v226 = new Class[3];
            v226[0] = MethodHandles.Lookup.class;
            v226[1] = String.class;
            v226[2] = MethodType.class;
            v233 = MethodType.methodType();
            return null;
            v224.findStatic();
            return null;
            v238 = new Class[2];
            v238[0] = Integer.TYPE;
            v238[1] = Long.TYPE;
            v248 = MethodType.methodType();
            v250 = new Object[3];
            v250[0] = v224;
            v250[1] = "k";
            v250[2] = v248;
            v623 = InternalUtil.invokeMethodHandle();
            v623 = InternalUtil.spreadOf();
            v256 = NewGlobalRef(v623);
            v623 = sub_46EF4360ED20(a1, 85310, v256);
        }
        v258 = new Object[2];
        v262 = Integer.valueOf();
        v258[0] = v262;
        v266 = Long.valueOf();
        v258[1] = v266;
        v270 = InternalUtil.invokeSpread();
        v626 = -1;
        v624 = kd.q(v625);
        v625 = 20953;
        v626 = v21 ^ 0x7F2E01EE8436395F;
        if (((int)(NativeSupport.raw(85311, v623))) == 0) {
            v275 = Object.lookup();
            return null;
            v277 = new Class[3];
            v277[0] = MethodHandles.Lookup.class;
            v277[1] = String.class;
            v277[2] = MethodType.class;
            v284 = MethodType.methodType();
            return null;
            v275.findStatic();
            return null;
            v289 = new Class[2];
            v289[0] = Integer.TYPE;
            v289[1] = Long.TYPE;
            v299 = MethodType.methodType();
            v301 = new Object[3];
            v301[0] = v275;
            v301[1] = "k";
            v301[2] = v299;
            v623 = InternalUtil.invokeMethodHandle();
            v623 = InternalUtil.spreadOf();
            v307 = NewGlobalRef(v623);
            v623 = sub_46EF4360ED20(a1, 85311, v307);
        }
        v309 = new Object[2];
        v313 = Integer.valueOf();
        v309[0] = v313;
        v317 = Long.valueOf();
        v309[1] = v317;
        v321 = InternalUtil.invokeSpread();
        v626 = -1;
        v624 = kd.q(v625);
        if (String.class == 0) {
            // goto LABEL_308;
        }
        if (self.isBlank == 0) {
            // goto LABEL_308;
        }
        if (v624 != 0) {
            v624 = (int)(v624.isBlank());
            if (((int)v624) != 0) {
                // goto LABEL_311;
            }
            if (v625 == 0) {
                // goto LABEL_311;
            }
            v624 = v631;
            if (v21 >= 0) {
                if (v624 == 0) {
                    v625 = 1;
                    if (((int)v631) <= 0) {
                        // goto LABEL_311;
                    }
                    v624 = v624;
                }
            }
            v625 = v624;
            if (v21 > 0) {
                v328 = -(v21 != 1);
            }
            v626 = v328;
            if (v21 <= 0) {
                // label LABEL_310:
                if (v624 >= v624) {
                    v382 = new SU();
                    if (v382 != 0) {
                        v628 = v631;
                        if (v382 != 0) {
                            super.<init>(v624);
                            return null;
                        }
                        // label LABEL_577:
                        // label LABEL_56:
                        return null;
                    }
                    return null;
                }
                // goto LABEL_311;
            }
            if (v624 != 0) {
                // label LABEL_303:
                v625 = 1;
                // goto LABEL_310;
            }
            if (v624 >= 0) {
                v624 = v624;
                // goto LABEL_303;
            }
            // label LABEL_311:
            v334 = env;
            v336 = NativeSupport.raw(a1, IllegalStateException.class);
            if (v336 != 0) {
                if (v336 != 0) {
                    super.<init>(&0);
                    Throw(v336);
                } else {
                    v387 = env;
                    if (NullPointerException.class == 0) {
                        v388 = NativeSupport.raw(a1);
                        // label LABEL_411:
                        v444 = env;
                        if (IllegalStateException.class != 0) {
                            if ((NativeSupport.raw(a1, v388)) != 0) {
                                // goto LABEL_414;
                            }
                        } else {
                            NativeSupport.raw(a1);
                        }
                        // label LABEL_580:
                        v558 = env;
                        // goto LABEL_581;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                v388 = NativeSupport.exceptionOccurred();
                // goto LABEL_411;
            }
            v385 = NativeSupport.exceptionOccurred();
            if ((v385 instanceof IllegalStateException) != 0) {
                // label LABEL_414:
                if (((int)(NativeSupport.raw(85320, v623))) != 0) {
                    // label LABEL_443:
                    v479 = new Object[3];
                    v479[0] = v385;
                    // label LABEL_568:
                    v601 = Long.valueOf();
                    v479[1] = v601;
                    v602 = Long.valueOf();
                    v479[2] = v602;
                    v606 = InternalUtil.invokeSpread();
                    if (v606 != 0) {
                        v558 = env;
                        // goto LABEL_581;
                    }
                    // goto LABEL_577;
                }
                v446 = Object.lookup();
                v448 = new Class[3];
                v448[0] = MethodHandles.Lookup.class;
                v448[1] = String.class;
                v448[2] = MethodType.class;
                v455 = MethodType.methodType();
                v446.findStatic();
                v460 = new Class[3];
                v460[0] = Object.class;
                v460[1] = Long.TYPE;
                v460[2] = Long.TYPE;
                v469 = MethodType.methodType();
                v471 = new Object[3];
                v471[0] = v446;
                v471[1] = "\u00e1";
                v471[2] = v469;
                v623 = InternalUtil.invokeMethodHandle();
                v623 = InternalUtil.spreadOf();
                v477 = NewGlobalRef(v623);
                v623 = sub_46EF4360ED20(a1, 85320, v477);
                // goto LABEL_443;
                return null;
            }
            // label LABEL_530:
            v558 = env;
            // label LABEL_581:
            NativeSupport.raw(a1, v385);
            return null;
            v384 = NativeSupport.raw(a1);
            // label LABEL_503:
            // goto LABEL_580;
            // goto LABEL_308;
        }
        v331 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_308:
        v332 = NativeSupport.exceptionOccurred();
        // goto LABEL_318;
        v332 = NativeSupport.raw(a1);
        // label LABEL_318:
        v340 = env;
        if (IllegalStateException.class == 0) {
            // goto LABEL_579;
        }
        if ((NativeSupport.raw(a1, v332, IllegalStateException.class)) == 0) {
            // goto LABEL_580;
        }
        if (((int)(NativeSupport.raw(85312, v623))) != 0) {
            // goto LABEL_396;
        }
        if (Object.class == 0) {
            // goto LABEL_497;
        }
        if (lookup == 0) {
            // goto LABEL_497;
        }
        v342 = Object.lookup();
        // goto LABEL_497;
        v344 = env;
        if (Class.class == 0) {
            // goto LABEL_409;
        }
        v345 = NativeSupport.raw(a1, 3, Class.class, 0);
        v344 = env;
        // label LABEL_409:
        v389 = NativeSupport.raw(a1);
        // goto LABEL_498;
        NativeSupport.raw(a1, v345, 2, v348);
        // label LABEL_497:
        v389 = NativeSupport.exceptionOccurred();
        // goto LABEL_498;
        v354 = env;
        v613 = NativeSupport.raw(a1, aBxes);
        v342.findStatic();
        if (IllegalStateException.class == 0) {
            // goto LABEL_502;
        }
        v360 = env;
        v361 = NativeSupport.raw(a1, 3, Class.class, 0, v613, v352, v348);
        v360 = env;
        NativeSupport.raw(a1, v361, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_348;
        }
        v366 = env;
        if (Long.TYPE == 0) {
            v379 = NativeSupport.raw(a1);
            // goto LABEL_363;
        }
        v368 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v361[1] = v368;
        v361[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_348;
        }
        v371 = MethodType.class.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_348;
        }
        v360 = env;
        v373 = NativeSupport.raw(a1, 3, Object.class, 0, v361);
        v373[0] = v342;
        v373[1] = "\u00e1";
        v373[2] = v371;
        // label LABEL_348:
        v379 = NativeSupport.exceptionOccurred();
        // label LABEL_363:
        if ((v379 instanceof IllegalStateException) == 0) {
            // goto LABEL_530;
        }
        // goto LABEL_365;
        v430 = NewGlobalRef(v623);
        v623 = sub_46EF4360ED20(a1, 85312, v430);
        // label LABEL_396:
        v344 = env;
        v432 = NativeSupport.raw(a1, 3, Object.class, 0);
        v432[0] = v379;
        v438 = Long.valueOf();
        v432[1] = v438;
        v439 = Long.valueOf();
        v432[2] = v439;
        v443 = InternalUtil.invokeSpread();
        if (v443 != 0) {
            Throw();
        } else {
            v537 = env;
            if (NullPointerException.class == 0) {
                v389 = NativeSupport.raw(a1);
                // goto LABEL_498;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_497;
        // goto LABEL_409;
        v379 = NativeSupport.raw(a1);
        // goto LABEL_363;
        // goto LABEL_497;
        v389 = NativeSupport.raw(a1);
        // label LABEL_498:
        v340 = env;
        if (IllegalStateException.class == 0) {
            // goto LABEL_579;
        }
        if ((NativeSupport.raw(a1, v389, IllegalStateException.class)) == 0) {
            // goto LABEL_580;
        }
        // label LABEL_365:
        if (((int)(NativeSupport.raw(85313, v623))) != 0) {
            // goto LABEL_481;
        }
        if (Object.class == 0) {
            // goto LABEL_525;
        }
        if (lookup == 0) {
            // goto LABEL_525;
        }
        v392 = Object.lookup();
        // goto LABEL_525;
        v394 = env;
        if (Class.class == 0) {
            // goto LABEL_494;
        }
        v395 = NativeSupport.raw(a1, 3, Class.class, 0);
        v394 = env;
        // label LABEL_494:
        v481 = NativeSupport.raw(a1);
        // goto LABEL_526;
        NativeSupport.raw(a1, v395, 2, v398);
        // label LABEL_525:
        v481 = NativeSupport.exceptionOccurred();
        // goto LABEL_526;
        v404 = env;
        v615 = NativeSupport.raw(a1, aBxes);
        v392.findStatic();
        if (IllegalStateException.class == 0) {
            // goto LABEL_502;
        }
        v410 = env;
        v411 = NativeSupport.raw(a1, 3, Class.class, 0, v615, v402, v398);
        v410 = env;
        NativeSupport.raw(a1, v411, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_393;
        }
        v416 = env;
        if (Long.TYPE == 0) {
            v429 = NativeSupport.raw(a1);
            // goto LABEL_449;
        }
        v418 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v411[1] = v418;
        v411[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_393;
        }
        v421 = MethodType.class.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_393;
        }
        v410 = env;
        v423 = NativeSupport.raw(a1, 3, Object.class, 0, v411);
        v423[0] = v392;
        v423[1] = "\u00e1";
        v423[2] = v421;
        // label LABEL_393:
        v429 = NativeSupport.exceptionOccurred();
        // label LABEL_449:
        if ((v429 instanceof IllegalStateException) == 0) {
            // goto LABEL_530;
        }
        // goto LABEL_451;
        v522 = NewGlobalRef(v623);
        v623 = sub_46EF4360ED20(a1, 85313, v522);
        // label LABEL_481:
        v394 = env;
        v524 = NativeSupport.raw(a1, 3, Object.class, 0);
        v524[0] = v429;
        v530 = Long.valueOf();
        v524[1] = v530;
        v531 = Long.valueOf();
        v524[2] = v531;
        v535 = InternalUtil.invokeSpread();
        if (v535 != 0) {
            Throw();
        } else {
            v556 = env;
            if (NullPointerException.class == 0) {
                v481 = NativeSupport.raw(a1);
                // goto LABEL_526;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_525;
        // goto LABEL_494;
        v429 = NativeSupport.raw(a1);
        // goto LABEL_449;
        // goto LABEL_525;
        v481 = NativeSupport.raw(a1);
        // label LABEL_526:
        v340 = env;
        if (IllegalStateException.class == 0) {
            // goto LABEL_579;
        }
        if ((NativeSupport.raw(a1, v481, IllegalStateException.class)) == 0) {
            // goto LABEL_580;
        }
        // label LABEL_451:
        if (((int)(NativeSupport.raw(85314, v623))) != 0) {
            // goto LABEL_509;
        }
        if (Object.class == 0) {
            // goto LABEL_533;
        }
        if (lookup == 0) {
            // goto LABEL_533;
        }
        v484 = Object.lookup();
        // goto LABEL_533;
        v486 = env;
        if (Class.class == 0) {
            // goto LABEL_522;
        }
        v487 = NativeSupport.raw(a1, 3, Class.class, 0);
        v486 = env;
        // label LABEL_522:
        v539 = NativeSupport.raw(a1);
        // goto LABEL_534;
        NativeSupport.raw(a1, v487, 2, v490);
        if (methodType == 0) {
            // goto LABEL_533;
        }
        v494 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_533;
        }
        // goto LABEL_533;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_533;
        }
        v496 = env;
        if (self.findStatic == 0) {
            v539 = NativeSupport.raw(a1);
            // goto LABEL_534;
        }
        v618 = NativeSupport.raw(a1, aBxes);
        v484.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_533;
        }
        if (IllegalStateException.class == 0) {
            // label LABEL_502:
            v384 = NativeSupport.exceptionOccurred();
            // goto LABEL_503;
        }
        v502 = env;
        if (Class.class == 0) {
            // goto LABEL_505;
        }
        v503 = NativeSupport.raw(a1, 3, Class.class, 0, v618, v494, MethodHandles.Lookup.class);
        v502 = env;
        if (Object.class == 0) {
            // goto LABEL_505;
        }
        NativeSupport.raw(a1, v503, 0, Object.class);
        v508 = env;
        if (Long.TYPE == 0) {
            v521 = NativeSupport.raw(a1);
            // goto LABEL_506;
        }
        v510 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v503[1] = v510;
        v503[2] = Long.TYPE;
        v513 = Object.methodType();
        v502 = env;
        v515 = NativeSupport.raw(a1, 3, Object.class, 0, v503);
        v515[0] = v484;
        v515[1] = "\u00e1";
        v515[2] = v513;
        if (InternalUtil.class == 0) {
            // goto LABEL_479;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_479;
        }
        v623 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_479;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_479;
        }
        v623 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_479;
        }
        v541 = NewGlobalRef(v623);
        v623 = sub_46EF4360ED20(a1, 85314, v541);
        // label LABEL_509:
        v486 = env;
        v543 = NativeSupport.raw(a1, 3, Object.class, 0);
        v543[0] = v481;
        v549 = Long.valueOf();
        v543[1] = v549;
        v550 = Long.valueOf();
        v543[2] = v550;
        v554 = InternalUtil.invokeSpread();
        if (v554 != 0) {
            Throw();
        } else {
            v562 = env;
            if (NullPointerException.class == 0) {
                v539 = NativeSupport.raw(a1);
                // label LABEL_534:
                v340 = env;
                if ((NativeSupport.raw(a1, v539, IllegalStateException.class)) == 0) {
                    // goto LABEL_580;
                }
                // goto LABEL_537;
                // label LABEL_579:
                NativeSupport.raw(a1);
                // goto LABEL_580;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // label LABEL_533:
        v539 = NativeSupport.exceptionOccurred();
        // goto LABEL_534;
        // goto LABEL_522;
        // label LABEL_505:
        v521 = NativeSupport.raw(a1);
        // goto LABEL_506;
        // label LABEL_479:
        v521 = NativeSupport.exceptionOccurred();
        // label LABEL_506:
        if ((v521 instanceof IllegalStateException) == 0) {
            // goto LABEL_530;
        }
        // label LABEL_537:
        if (((int)(NativeSupport.raw(85317, v623))) == 0) {
            v565 = Object.lookup();
            return null;
            v567 = new Class[3];
            v567[0] = MethodHandles.Lookup.class;
            v567[1] = String.class;
            v567[2] = MethodType.class;
            v574 = MethodType.methodType();
            return null;
            v565.findStatic();
            return null;
            v579 = new Class[3];
            v579[0] = Object.class;
            v579[1] = Long.TYPE;
            v579[2] = Long.TYPE;
            v588 = MethodType.methodType();
            v590 = new Object[3];
            v590[0] = v565;
            v590[1] = "\u00e1";
            v590[2] = v588;
            v623 = InternalUtil.invokeMethodHandle();
            v623 = InternalUtil.spreadOf();
            v596 = NewGlobalRef(v623);
            v623 = sub_46EF4360ED20(a1, 85317, v596);
        }
        v479 = new Object[3];
        v479[0] = v521;
        // goto LABEL_568;
    }

    // native EA: 0x46ef3806caa0  (([Ljava/lang/Object;)Ljava/util/Map;)
    // lift confidence: low
    private static Map K(Object[] arg0) {
            long v4;
            byte v10;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            long v39;
            int v45;
            long v51;
            long i;
            byte v62;
            int v71;
            int v72;
            long v74;
            long v76;
            long v79;
            long v84;
            long v91;
            long v97;
            long v100;
            long v102;
            long v108;
            long v112;
            long v114;
            long v116;
            long v121;
            long v122;
            long v126;
            long v129;
            long v131;
            long v138;
            long v143;
            long v152;
            long v154;
            long v160;
            long v163;
            long v167;
            long v169;
            long v176;
            long v179;
            long v180;
            long v182;
            long v185;
            long v186;
            long v192;
            long v193;
            long v197;
            long v199;
            long v200;
            long v201;
            byte v205;
            long v206;
            long v208;
            long v215;
            long v217;
            long v222;
            long v223;
            long v228;
            long v230;
            long v233;
            long v235;
            long v241;
            long v244;
            long v248;
            long v250;
            long v257;
            long v262;
            long v271;
            long v273;
            long v283;
            long v285;
            long v286;
            long v288;
            long v293;
            long v294;
            Object[] v295 = new Object[3];
            long v296;
            long v297;
            int v300;

        if (arg0 == 0) {
            // goto LABEL_147;
        }
        if (arg0.length <= 1) {
            // goto LABEL_3;
        }
        if (Long.class == 0) {
            // goto LABEL_150;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // label LABEL_99:
            // label LABEL_100:
            // goto LABEL_148;
        }
        if (Long.class == 0) {
            // goto LABEL_150;
        }
        if (self.longValue == 0) {
            // goto LABEL_150;
        }
        if (arg0[1] == 0) {
            // goto LABEL_147;
        }
        v294 = arg0[1].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_150;
        }
        if (arg0 == 0) {
            // label LABEL_147:
            // label LABEL_148:
            // goto LABEL_150;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // label LABEL_3:
            // goto LABEL_148;
        }
        if (C0E.class == 0) {
            // goto LABEL_150;
        }
        if ((arg0[0] instanceof C0E) == 0) {
            // label LABEL_101:
            // goto LABEL_100;
        }
        if (Dh.class == 0) {
            // goto LABEL_150;
        }
        if (Dh.a == 0) {
            // goto LABEL_150;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_150;
        }
        v21 = Dh.a ^ v294;
        if (((int)(NativeSupport.raw(85306, v296))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_150;
            }
            if (lookup == 0) {
                // goto LABEL_150;
            }
            v74 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_150;
            }
            // goto LABEL_150;
            if (Class.class == 0) {
                // goto LABEL_150;
            }
            v76 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_150;
            }
            v79 = env;
            NativeSupport.raw(a1, v76, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_150;
            }
            v76[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_150;
            }
            v76[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_150;
            }
            v84 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_150;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_150;
            }
            if (self.findStatic == 0) {
                // goto LABEL_150;
            }
            v74.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_150;
            }
            if (Boolean.class == 0) {
                // goto LABEL_150;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_150;
            }
            if (Class.class == 0) {
                // goto LABEL_150;
            }
            v91 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_150;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_150;
            }
            v97 = GetStaticObjectField(Long.class);
            v91[0] = v97;
            v91[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_150;
            }
            v100 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_150;
            }
            if (Object.class == 0) {
                // goto LABEL_150;
            }
            v102 = new Object[3];
            v102[0] = v74;
            v102[1] = "\u00e1";
            v102[2] = v100;
            if (InternalUtil.class == 0) {
                // goto LABEL_150;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_150;
            }
            v296 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_150;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_150;
            }
            v296 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_150;
            }
            v108 = NewGlobalRef(v296);
            v296 = sub_46EF4360ED20(a1, 85306, v108);
        }
        if (Object.class == 0) {
            // goto LABEL_150;
        }
        v23 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_150;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_150;
        }
        v28 = Long.valueOf();
        v23[0] = v28;
        if (NativeSupport.hasException()) {
            // goto LABEL_150;
        }
        v29 = Long.valueOf();
        v23[1] = v29;
        if (NativeSupport.hasException()) {
            // goto LABEL_150;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_150;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_150;
        }
        v33 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_150;
        }
        if (Boolean.class == 0) {
            // goto LABEL_150;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_150;
        }
        v293 = (int)(v33.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_150;
        }
        if (arg0[0] != 0) {
            if (LinkedHashMap.class == 0) {
                // goto LABEL_150;
            }
            v39 = new LinkedHashMap();
            if (v39 == 0) {
                // goto LABEL_150;
            }
            if (self. >= init>) {
                // goto LABEL_150;
            }
            if (v39 == 0) {
                // goto LABEL_147;
            }
            super.<init>();
            if (NativeSupport.hasException()) {
                // goto LABEL_150;
            }
            if (C0E.class == 0) {
                // goto LABEL_150;
            }
            if (self.O == 0) {
                // goto LABEL_150;
            }
            if (arg0[0] == 0) {
                // goto LABEL_147;
            }
            v293 = arg0[0].O();
            if (NativeSupport.hasException()) {
                // goto LABEL_150;
            }
            if (Set.class == 0) {
                // goto LABEL_150;
            }
            if (self.iterator == 0) {
                // goto LABEL_150;
            }
            if (v293 == 0) {
                // goto LABEL_147;
            }
            v293 = v293.iterator();
            if (NativeSupport.hasException()) {
                // goto LABEL_150;
            }
            if (Iterator.class == 0) {
                // goto LABEL_150;
            }
            if (v21 > 0) {
                v45 = -(v21 != 1);
            }
            // label LABEL_48:
            if (self.hasNext == 0) {
                // goto LABEL_150;
            }
            if (v293 == 0) {
                // goto LABEL_147;
            }
            v293 = (int)(v293.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_150;
            }
            if (((int)v293) == 0) {
                // [for] for ( i = v4; ; i = v297 )       {         v293 = v51;         v295[0] = v21;         v294 = v300;         if ( v21 > 0 )         {           v163 = sub_46EF4360EF00(a1, *(_QWORD *)off_46EF43DC8B80 + 
                if (v21 > 0) {
                    if (Map.class == 0) {
                        // goto LABEL_150;
                    }
                    if (Map.copyOf == 0) {
                        // goto LABEL_150;
                    }
                    v293 = Map.copyOf(v39);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_150;
                    }
                    // goto LABEL_185;
                }
                v72 = 0 + 1;
                if (v72 >= 0x100) {
        }
                // label LABEL_57:
                if (Map.Entry.class == 0) {
                    // goto LABEL_150;
                }
                if ((v39 instanceof Map.Entry) == 0) {
                    // goto LABEL_101;
                }
                if (Map.Entry.class == 0) {
                    // goto LABEL_150;
                }
                if (self.getKey == 0) {
                    // goto LABEL_150;
                }
                if (v39 == 0) {
                    // goto LABEL_147;
                }
                v294 = v39.getKey();
                if (NativeSupport.hasException()) {
                    // goto LABEL_150;
                }
                if (String.class == 0) {
                    // goto LABEL_150;
                }
                v62 = v294 instanceof String;
                if (v62 == 0) {
                    // goto LABEL_99;
                }
                if (kd.class == 0) {
                    // goto LABEL_150;
                }
                if (kd.v == 0) {
                    // goto LABEL_150;
                }
                v293 = kd.v(arg0[0]);
                if (NativeSupport.hasException()) {
                    // goto LABEL_150;
                }
                v294 = __PAIR64__((int)(v21 >>> 32), v293);
                if (v21 <= 0x32A85726B924F534) {
                    if (v293 != 0) {
                        if (v293 == 0) {
                            // goto LABEL_188;
                        }
                        // label LABEL_73:
                        if (Integer.class == 0) {
                            v112 = NativeSupport.exceptionOccurred();
                            v176 = env;
                            if (IllegalStateException.class == 0) {
                                NativeSupport.raw(a1);
                                // goto LABEL_268;
                            }
                            if ((NativeSupport.raw(a1, v112, IllegalStateException.class)) == 0) {
                                if ((v112 instanceof IllegalStateException) == 0) {
                                    // goto LABEL_268;
                                }
                                // goto LABEL_266;
                            }
                            // goto LABEL_210;
                        }
                        if (self.intValue == 0) {
                            // goto LABEL_207;
                        }
                        if (v293 == 0) {
                            v179 = env;
                            if (NullPointerException.class != 0) {
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // label LABEL_207:
                                v180 = NativeSupport.exceptionOccurred();
                            } else {
                                v180 = NativeSupport.raw(a1);
                            }
                            v182 = env;
                            if (IllegalStateException.class == 0) {
                                NativeSupport.raw(a1);
                                // goto LABEL_233;
                            }
                            if ((NativeSupport.raw(a1, v180, IllegalStateException.class)) == 0) {
                                v201 = env;
                                // goto LABEL_230;
                            }
                            // label LABEL_210:
                            if (((int)(NativeSupport.raw(85316, v296))) != 0) {
                                // label LABEL_211:
                                v185 = env;
                                v186 = NativeSupport.raw(a1, 3, Object.class, 0);
                                v186[0] = v180;
                                v192 = Long.valueOf();
                                v186[1] = v192;
                                v193 = Long.valueOf();
                                v186[2] = v193;
                                v197 = InternalUtil.invokeSpread();
                                if (v197 == 0) {
                                    // goto LABEL_306;
                                }
                                Throw();
                                // goto LABEL_228;
                                // label LABEL_262:
                                v200 = NativeSupport.raw(a1);
                                // goto LABEL_263;
                            }
                            v199 = Object.lookup();
                            v185 = env;
                            if (Class.class == 0) {
                                // goto LABEL_262;
                            }
                            v208 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v185 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_262;
                            }
                            NativeSupport.raw(a1, v208, 0, MethodHandles.Lookup.class);
                            v185 = env;
                            if (String.class == 0) {
                                // goto LABEL_262;
                            }
                            NativeSupport.raw(a1, v208, 1, String.class);
                            v185 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_262;
                            }
                            NativeSupport.raw(a1, v208, 2, MethodType.class);
                            v215 = MethodType.methodType();
                            v217 = env;
                            if (self.findStatic == 0) {
                                v200 = NativeSupport.raw(a1);
                                // goto LABEL_263;
                            }
                            v288 = NativeSupport.raw(a1, aBxes);
                            v297 = v199.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_228;
                            }
                            if (IllegalStateException.class == 0) {
                                // goto LABEL_308;
                            }
                            v222 = env;
                            v223 = NativeSupport.raw(a1, 3, Class.class, 0, v288, v215);
                            v222 = env;
                            NativeSupport.raw(a1, v223, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_271;
                            }
                            v228 = env;
                            if (Long.TYPE == 0) {
                                // goto LABEL_304;
                            }
                            v230 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v223[1] = v230;
                            v223[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_271;
                            }
                            v233 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_271;
                            }
                            v222 = env;
                            v235 = NativeSupport.raw(a1, 3, Object.class, 0, v223);
                            v235[0] = v199;
                            v235[1] = "\u00e1";
                            v235[2] = v233;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_271;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_271;
                            }
                            v296 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_271;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_271;
                            }
                            v296 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_271;
                            }
                            v241 = NewGlobalRef(v296);
                            v296 = sub_46EF4360ED20(a1, 85316, v241);
                            // goto LABEL_211;
                            v244 = NativeSupport.raw(a1);
                            // goto LABEL_272;
                            // label LABEL_228:
                            v200 = NativeSupport.exceptionOccurred();
                            // goto LABEL_263;
                        }
                        v293 = v197.intValue();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_207;
                        }
                        if (((int)v293) < 0) {
                            // label LABEL_188:
                            v167 = env;
                            if (IllegalStateException.class == 0) {
                                v206 = NativeSupport.raw(a1);
                                // goto LABEL_232;
                            }
                            v169 = NativeSupport.raw(a1, IllegalStateException.class);
                            if (v169 == 0) {
                                // goto LABEL_271;
                            }
                            if (Map.Entry.class == 0) {
                                // goto LABEL_271;
                            }
                            if (self.getKey == 0) {
                                // goto LABEL_271;
                            }
                            if (v39 != 0) {
                                if (String.class == 0) {
                                    // goto LABEL_228;
                                }
                                if ((v39.getKey() instanceof String) != 0) {
                                    if (self. >= init>) {
                                        // goto LABEL_312;
                                    }
                                    if (v169 != 0) {
                                        super.<init>(0);
                                        Throw(v169);
                                        // label LABEL_312:
                                        v286 = NativeSupport.exceptionOccurred();
                                    } else {
                                        v285 = env;
                                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                        // goto LABEL_312;
                                        v286 = NativeSupport.raw(a1);
                                    }
                                    v201 = env;
                                    // label LABEL_230:
                                    v205 = NativeSupport.raw(a1, v286, IllegalStateException.class);
                                    // label LABEL_265:
                                    if (v205 != 0) {
                                        // label LABEL_266:
                                        // goto LABEL_274;
                                    }
                                    // label LABEL_268:
                                    Throw(v286);
                                    // goto LABEL_150;
                                    // label LABEL_234:
                                    NativeSupport.raw(a1);
                                    // goto LABEL_268;
                                    // label LABEL_308:
                                    v206 = NativeSupport.exceptionOccurred();
                                    // label LABEL_232:
                                    // label LABEL_233:
                                    v201 = env;
                                    // goto LABEL_234;
                                }
                                // label LABEL_306:
                                v283 = env;
                                NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
                                // goto LABEL_228;
                                v200 = NativeSupport.raw(a1);
                                // label LABEL_263:
                                v114 = env;
                                v205 = NativeSupport.raw(a1, v200, IllegalStateException.class);
                                // goto LABEL_265;
                                // label LABEL_267:
                                NativeSupport.raw(a1);
                                // goto LABEL_268;
                                // label LABEL_271:
                                v244 = NativeSupport.exceptionOccurred();
                                // label LABEL_272:
                                if ((v244 instanceof IllegalStateException) == 0) {
                                    Throw(v244);
                                    // goto LABEL_150;
                                }
                                // label LABEL_274:
                                if (((int)(NativeSupport.raw(85318, v296))) == 0) {
                                    if (Object.class == 0) {
                                        // goto LABEL_150;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_150;
                                    }
                                    v248 = Object.lookup();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_150;
                                    }
                                    // goto LABEL_150;
                                    if (Class.class == 0) {
                                        // goto LABEL_150;
                                    }
                                    v250 = new Class[3];
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_150;
                                    }
                                    v250[0] = MethodHandles.Lookup.class;
                                    if (String.class == 0) {
                                        // goto LABEL_150;
                                    }
                                    v250[1] = String.class;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_150;
                                    }
                                    v250[2] = MethodType.class;
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_150;
                                    }
                                    v257 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_150;
                                    }
                                    // goto LABEL_150;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_150;
                                    }
                                    if (self.findStatic == 0) {
                                        // goto LABEL_150;
                                    }
                                    v248.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_150;
                                    }
                                    // goto LABEL_150;
                                    if (Class.class == 0) {
                                        // goto LABEL_150;
                                    }
                                    v262 = new Class[3];
                                    if (Object.class == 0) {
                                        // goto LABEL_150;
                                    }
                                    v262[0] = Object.class;
                                    if (Long.class == 0) {
                                        // goto LABEL_150;
                                    }
                                    if (Long.TYPE == 0) {
                                        // goto LABEL_150;
                                    }
                                    v262[1] = Long.TYPE;
                                    v262[2] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_150;
                                    }
                                    v271 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_150;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_150;
                                    }
                                    v273 = new Object[3];
                                    v273[0] = v248;
                                    v273[1] = "\u00e1";
                                    v273[2] = v271;
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_150;
                                    }
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_150;
                                    }
                                    v296 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_150;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_150;
                                    }
                                    v296 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_150;
                                    }
                                    v160 = NewGlobalRef(v296);
                                    // goto LABEL_181;
                                }
                                // goto LABEL_136;
                            }
                            v228 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_271;
                            // label LABEL_304:
                            v244 = NativeSupport.raw(a1);
                            // goto LABEL_272;
                        }
                        if (Map.Entry.class == 0) {
                            // goto LABEL_150;
                        }
                        if (self.getKey == 0) {
                            // goto LABEL_150;
                        }
                        if (v39 == 0) {
                            // goto LABEL_147;
                        }
                        v294 = v39.getKey();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_150;
                        }
                        if (String.class == 0) {
                            // goto LABEL_150;
                        }
                        if ((v294 instanceof String) == 0) {
                            // goto LABEL_101;
                        }
                        if (Map.class == 0) {
                            // goto LABEL_150;
                        }
                        if (self.put == 0) {
                            // goto LABEL_150;
                        }
                        if (v39 == 0) {
                            // goto LABEL_147;
                        }
                        v293 = v39.put(v294);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_150;
                        }
                        v293 = v293;
                        v71 = v72 + 1;
                        if (v71 >= 0x100) {
        }
                        // goto LABEL_48;
                    }
                    v294 = 0;
                } else {
                    if (v293 != 0) {
                        // goto LABEL_73;
                    }
                }
                v293 = 0;
            }
            if (self.next == 0) {
                // goto LABEL_150;
            }
            if (v293 != 0) {
                v293 = v293.next();
                // goto LABEL_57;
                // goto LABEL_150;
            }
            // goto LABEL_147;
        }
        v112 = NativeSupport.exceptionOccurred();
        v114 = env;
        if (IllegalStateException.class == 0) {
            // goto LABEL_267;
        }
        if ((NativeSupport.raw(a1, v112, IllegalStateException.class)) == 0) {
            // goto LABEL_268;
        }
        if (((int)(NativeSupport.raw(85308, v296))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_150;
            }
            if (lookup == 0) {
                // goto LABEL_150;
            }
            v129 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_150;
            }
            // goto LABEL_150;
            if (Class.class == 0) {
                // goto LABEL_150;
            }
            v131 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_150;
            }
            v131[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_150;
            }
            v131[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_150;
            }
            v131[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_150;
            }
            v138 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_150;
            }
            // goto LABEL_150;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_150;
            }
            if (self.findStatic == 0) {
                // goto LABEL_150;
            }
            v129.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_150;
            }
            // goto LABEL_150;
            if (Class.class == 0) {
                // goto LABEL_150;
            }
            v143 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_150;
            }
            v143[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_150;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_150;
            }
            v143[1] = Long.TYPE;
            v143[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_150;
            }
            v152 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_150;
            }
            if (Object.class == 0) {
                // goto LABEL_150;
            }
            v154 = new Object[3];
            v154[0] = v129;
            v154[1] = "\u00e1";
            v154[2] = v152;
            if (InternalUtil.class == 0) {
                // goto LABEL_150;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_150;
            }
            v296 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_150;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_150;
            }
            v296 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_150;
            }
            v160 = NewGlobalRef(v296);
            // label LABEL_181:
            v296 = sub_46EF4360ED20(a1, 85308, v160);
        }
        // label LABEL_136:
        if (Object.class == 0) {
            // goto LABEL_150;
        }
        v116 = new Object[3];
        v116[0] = v112;
        if (Long.class == 0) {
            // goto LABEL_150;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_150;
        }
        v121 = Long.valueOf();
        v116[1] = v121;
        if (NativeSupport.hasException()) {
            // goto LABEL_150;
        }
        v122 = Long.valueOf();
        v116[2] = v122;
        if (NativeSupport.hasException()) {
            // goto LABEL_150;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_150;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_150;
        }
        v126 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_150;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_150;
        }
        if (v126 != 0) {
            Throw();
            // goto LABEL_150;
        }
        // goto LABEL_147;
        // label LABEL_185:
        if (0 != 0) {
            PopLocalFrame(v126);
        }
            return PopLocalFrame(v126);
    }

    // native EA: 0x46ef3806fec0  ((JLjava/lang/String;)La/Dm;)
    // lift confidence: low
    private static Dm lambda$require$0(long arg0, String arg1) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v27;
            int v28;
            long v31;
            long v32;
            long v33;
            long v36;
            long v37;
            long v42;
            long v45;
            long v53;
            long v61;
            long v67;
            long v70;
            long v72;
            long v78;
            long v80;
            long v82;
            long v84;
            long v85;
            long v87;
            long v94;
            long v95;
            long v102;
            long v103;
            long v104;
            long v105;
            long v113;
            long v114;
            long v117;
            long v122;
            long v123;
            long v127;
            long v128;
            long v131;
            long v133;
            long v140;
            long v145;
            long v154;
            long v156;
            long v162;
            long v169;
            long v170;
            long v172;
            long v175;
            long v180;
            long v181;
            long v185;
            long v186;
            long v189;
            long v190;
            long v196;
            long v197;
            long v201;
            long v203;
            long v205;
            long v212;
            long v214;
            long v218;
            long v223;
            long v225;
            long v229;
            long v231;
            long v237;
            long v239;
            long v240;
            long v242;
            long v244;
            long v246;
            long v248;
            long v251;
            long v255;
            long v257;
            long v262;
            long v263;
            long v268;
            long v270;
            long v274;
            long v275;
            long v277;
            byte v278;
            long v279;
            byte v280;
            long v282;
            long v283;
            long v286;
            long v288;
            long v294;
            byte v295;
            long v298;
            long v300;
            Object[] v304 = new Object[5];
            long v305;

        v10 = Dh.a ^ arg0;
        if (((int)(NativeSupport.raw(85321, v305))) == 0) {
            v42 = Object.lookup();
            v45 = new Class[3];
            v45[0] = MethodHandles.Lookup.class;
            v45[1] = String.class;
            v45[2] = MethodType.class;
            v53 = MethodType.methodType();
            v42.findStatic();
            v61 = new Class[2];
            v67 = GetStaticObjectField(Long.class);
            v61[0] = v67;
            v61[1] = Long.TYPE;
            v70 = MethodType.methodType();
            v72 = new Object[3];
            v72[0] = v42;
            v72[1] = "\u00e1";
            v72[2] = v70;
            v305 = InternalUtil.invokeMethodHandle();
            v305 = InternalUtil.spreadOf();
            v78 = NewGlobalRef(v305);
            v305 = sub_46EF4360ED20(a1, 85321, v78);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v27 = OU.L(arg1);
        v28 = (int)(v22.booleanValue());
        if ((OU.L(arg1)) == 0) {
            v80 = env;
            if (IllegalStateException.class == 0) {
                NativeSupport.raw(a1);
                v85 = env;
                // goto LABEL_116;
            }
            v82 = NativeSupport.raw(a1, IllegalStateException.class);
            if (v82 == 0) {
                v87 = NativeSupport.exceptionOccurred();
                if ((v87 instanceof IllegalStateException) == 0) {
                    v128 = env;
                    // goto LABEL_156;
                }
                // label LABEL_104:
                if (((int)(NativeSupport.raw(85322, v305))) == 0) {
                    v131 = Object.lookup();
                    return null;
                    v133 = new Class[3];
                    v133[0] = MethodHandles.Lookup.class;
                    v133[1] = String.class;
                    v133[2] = MethodType.class;
                    v140 = MethodType.methodType();
                    return null;
                    v131.findStatic();
                    return null;
                    v145 = new Class[3];
                    v145[0] = Object.class;
                    v145[1] = Long.TYPE;
                    v145[2] = Long.TYPE;
                    v154 = MethodType.methodType();
                    v156 = new Object[3];
                    v156[0] = v131;
                    v156[1] = "\u00e1";
                    v156[2] = v154;
                    v305 = InternalUtil.invokeMethodHandle();
                    v305 = InternalUtil.spreadOf();
                    v162 = NewGlobalRef(v305);
                    v305 = sub_46EF4360ED20(a1, 85322, v162);
                }
                v117 = new Object[3];
                v117[0] = v87;
                v122 = Long.valueOf();
                v117[1] = v122;
                v123 = Long.valueOf();
                v117[2] = v123;
                v127 = InternalUtil.invokeSpread();
                if (v127 == 0) {
                    // goto LABEL_158;
                }
                v128 = env;
                // label LABEL_156:
                NativeSupport.raw(a1);
                return null;
            }
            if (v82 != 0) {
                super.<init>(0);
                Throw(v127);
            } else {
                v113 = env;
                if (NullPointerException.class == 0) {
                    v114 = NativeSupport.raw(a1);
                    // label LABEL_101:
                    v85 = env;
                    if ((NativeSupport.raw(a1, v114)) != 0) {
                        // goto LABEL_104;
                    }
                    // label LABEL_155:
                    v128 = env;
                    // goto LABEL_156;
                    // label LABEL_116:
                    NativeSupport.raw(a1);
                    // goto LABEL_155;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v114 = NativeSupport.exceptionOccurred();
            // goto LABEL_101;
        }
        v31 = env;
        if (String.class == 0) {
            v84 = NativeSupport.raw(a1);
            // label LABEL_150:
            // goto LABEL_151;
        }
        v32 = NativeSupport.raw(a1, String.class);
        // label LABEL_149:
        v84 = NativeSupport.exceptionOccurred();
        // goto LABEL_150;
        v36 = env;
        if (UTF_8 == 0) {
            // label LABEL_157:
            v84 = NativeSupport.raw(a1);
            // goto LABEL_150;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_26:
            v37 = NativeSupport.exceptionOccurred();
            // label LABEL_27:
            // label LABEL_28:
            // label LABEL_151:
            Arrays.fill(v27, 0);
            if (v37 != 0) {
                // goto LABEL_155;
            }
            // label LABEL_158:
            return null;
        }
        if (String.class == 0) {
            // goto LABEL_149;
        }
        if (self. >= init>) {
            // goto LABEL_149;
        }
        if (0 == 0) {
            // label LABEL_147:
            v36 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_149;
            // goto LABEL_157;
        }
        super.<init>(0, NativeSupport.raw(a1, v33, UTF_8));
        if (NativeSupport.hasException()) {
            // goto LABEL_26;
        }
        if (e0.class == 0) {
            // goto LABEL_149;
        }
        v94 = env;
        if (e0.i == 0) {
            v84 = NativeSupport.raw(a1);
            // goto LABEL_150;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_26;
        }
        v95 = NativeSupport.raw(a1, e0.class, e0.i, stack);
        if (v28 != 0) {
            if ((NativeSupport.raw(a1, e0.class, e0.i, stack)) != 0) {
                if (((int)((int)(NativeSupport.raw(a1, e0.class, e0.i, stack).p()))) != 0) {
                    // goto LABEL_80;
                }
                v242 = env;
                v244 = NativeSupport.raw(a1, IllegalStateException.class);
                if (v244 == 0) {
                    v279 = NativeSupport.exceptionOccurred();
                    v280 = v279 instanceof IllegalStateException;
                    if (v280 == 0) {
                        // goto LABEL_151;
                    }
                    // goto LABEL_167;
                }
                if (v244 != 0) {
                    super.<init>(0);
                    Throw(v279);
                } else {
                    v282 = env;
                    if (NullPointerException.class == 0) {
                        v283 = NativeSupport.raw(a1);
                        // label LABEL_269:
                        v186 = env;
                        v278 = NativeSupport.raw(a1, v283);
                        // label LABEL_261:
                        if (v278 == 0) {
                            // goto LABEL_181;
                        }
                        // goto LABEL_166;
                        // goto LABEL_180;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                v283 = NativeSupport.exceptionOccurred();
                // goto LABEL_269;
                v246 = NativeSupport.raw(a1);
                // label LABEL_238:
                // goto LABEL_28;
            } else {
                v169 = env;
                if (NullPointerException.class == 0) {
                    v170 = NativeSupport.raw(a1);
                    // label LABEL_164:
                    v172 = env;
                    if (IllegalStateException.class == 0) {
                        NativeSupport.raw(a1);
                        v186 = env;
                        // label LABEL_180:
                        NativeSupport.raw(a1);
                        // goto LABEL_181;
                    }
                    if ((NativeSupport.raw(a1, v170, IllegalStateException.class)) != 0) {
                        // label LABEL_166:
                        // label LABEL_167:
                        if (((int)(NativeSupport.raw(85324, v305))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_26;
                            }
                            if (lookup == 0) {
                                // goto LABEL_26;
                            }
                            v203 = Object.lookup();
                            // goto LABEL_26;
                            v102 = env;
                            if (Class.class == 0) {
                                // goto LABEL_225;
                            }
                            v205 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v102 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_225;
                            }
                            NativeSupport.raw(a1, v205, 0, MethodHandles.Lookup.class);
                            v102 = env;
                            if (String.class == 0) {
                                // goto LABEL_225;
                            }
                            NativeSupport.raw(a1, v205, 1, String.class);
                            v102 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_225;
                            }
                            NativeSupport.raw(a1, v205, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_26;
                            }
                            v212 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_26;
                            }
                            // goto LABEL_26;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_26;
                            }
                            v214 = env;
                            if (self.findStatic == 0) {
                                v37 = NativeSupport.raw(a1);
                                // goto LABEL_27;
                            }
                            v298 = NativeSupport.raw(a1, aBxes);
                            v203.findStatic();
                            // goto LABEL_26;
                            v102 = env;
                            if (Class.class == 0) {
                                // goto LABEL_225;
                            }
                            v218 = NativeSupport.raw(a1, 3, Class.class, 0, v298, v212);
                            v102 = env;
                            if (Object.class == 0) {
                                // goto LABEL_225;
                            }
                            NativeSupport.raw(a1, v218, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_26;
                            }
                            v223 = env;
                            if (Long.TYPE == 0) {
                                // label LABEL_274:
                                v37 = NativeSupport.raw(a1);
                                // goto LABEL_27;
                            }
                            v225 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v218[1] = v225;
                            v218[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_26;
                            }
                            v229 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_26;
                            }
                            v102 = env;
                            if (Object.class == 0) {
                                // goto LABEL_225;
                            }
                            v231 = NativeSupport.raw(a1, 3, Object.class, 0, v218);
                            v231[0] = v203;
                            v231[1] = "\u00e1";
                            v231[2] = v229;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_26;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_26;
                            }
                            v305 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_26;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_26;
                            }
                            v305 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_26;
                            }
                            v237 = NewGlobalRef(v305);
                            v305 = sub_46EF4360ED20(a1, 85324, v237);
                        }
                        v102 = env;
                        if (Object.class == 0) {
                            // goto LABEL_225;
                        }
                        v175 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v175[0] = v170;
                        if (Long.class == 0) {
                            // goto LABEL_26;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_26;
                        }
                        v180 = Long.valueOf();
                        v175[1] = v180;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_26;
                        }
                        v181 = Long.valueOf();
                        v175[2] = v181;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_26;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_26;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_26;
                        }
                        v185 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_26;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_26;
                        }
                        if (v185 != 0) {
                            Throw();
                            // goto LABEL_26;
                        }
                        // label LABEL_272:
                        v223 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_26;
                        // goto LABEL_274;
                    }
                    if ((v170 instanceof IllegalStateException) == 0) {
                        // label LABEL_181:
                        // goto LABEL_151;
                    }
                    if (((int)(NativeSupport.raw(85323, v305))) != 0) {
                        // label LABEL_184:
                        v189 = env;
                        v190 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v190[0] = v170;
                        v196 = Long.valueOf();
                        v190[1] = v196;
                        v197 = Long.valueOf();
                        v190[2] = v197;
                        v201 = InternalUtil.invokeSpread();
                        if (v201 != 0) {
                            Throw();
                        } else {
                            v286 = env;
                            if (NullPointerException.class == 0) {
                                v240 = NativeSupport.raw(a1);
                                // goto LABEL_259;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_229;
                        // goto LABEL_258;
                    }
                    // label LABEL_229:
                    v240 = NativeSupport.exceptionOccurred();
                    // label LABEL_259:
                    v277 = env;
                    v278 = NativeSupport.raw(a1, v240, IllegalStateException.class);
                    // goto LABEL_261;
                    NativeSupport.raw(a1);
                    // goto LABEL_181;
                    v189 = env;
                    if (Class.class == 0) {
                        // goto LABEL_258;
                    }
                    v248 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v189 = env;
                    // label LABEL_258:
                    v240 = NativeSupport.raw(a1);
                    // goto LABEL_259;
                    NativeSupport.raw(a1, v248, 2, v251);
                    if (methodType == 0) {
                        // goto LABEL_229;
                    }
                    v255 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_229;
                    }
                    // goto LABEL_229;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_229;
                    }
                    v257 = env;
                    if (self.findStatic == 0) {
                        v240 = NativeSupport.raw(a1);
                        // goto LABEL_259;
                    }
                    v300 = NativeSupport.raw(a1, aBxes);
                    v239.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_229;
                    }
                    if (IllegalStateException.class == 0) {
                        v246 = NativeSupport.exceptionOccurred();
                        // goto LABEL_238;
                    }
                    v262 = env;
                    v263 = NativeSupport.raw(a1, 3, Class.class, 0, v300, v255);
                    v262 = env;
                    NativeSupport.raw(a1, v263, 0, Object.class);
                    if (Long.class == 0) {
                        // label LABEL_257:
                        v275 = NativeSupport.exceptionOccurred();
                        // goto LABEL_290;
                    }
                    v268 = env;
                    if (Long.TYPE == 0) {
                        v275 = NativeSupport.raw(a1);
                        // goto LABEL_290;
                    }
                    v270 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v263[1] = v270;
                    v263[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_257;
                    }
                    v274 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_257;
                    }
                    v262 = env;
                    v288 = NativeSupport.raw(a1, 3, Object.class, 0, v263);
                    v288[0] = v239;
                    v288[1] = "\u00e1";
                    v288[2] = v274;
                    v305 = InternalUtil.invokeMethodHandle();
                    v305 = InternalUtil.spreadOf();
                    v294 = NewGlobalRef(v305);
                    v305 = sub_46EF4360ED20(a1, 85323, v294);
                    // goto LABEL_184;
                    // goto LABEL_257;
                    v275 = NativeSupport.raw(a1);
                    // label LABEL_290:
                    v295 = v275 instanceof IllegalStateException;
                    if (v295 == 0) {
                        // goto LABEL_151;
                    }
                    // goto LABEL_167;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v170 = NativeSupport.exceptionOccurred();
            // goto LABEL_164;
        }
        // label LABEL_80:
        if (CJQ.class == 0) {
            // goto LABEL_149;
        }
        if (self.e == 0) {
            // goto LABEL_149;
        }
        if (v275 == 0) {
            // goto LABEL_147;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_26;
        }
        if (Object.class == 0) {
            // goto LABEL_149;
        }
        // goto LABEL_149;
        if (Long.class == 0) {
            // goto LABEL_149;
        }
        v102 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_225;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_26;
        }
        v103 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] v10 ^ 0x5F3DF744F663[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_26;
        }
        v104 = v275.e();
        v105 = v275.e();
        if ((v275.e()) == 0) {
            // goto LABEL_272;
        }
        v105[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_26;
        }
        if (Dh.class == 0) {
            // goto LABEL_26;
        }
        v102 = env;
        if (Dh.y == 0) {
            // label LABEL_225:
            v37 = NativeSupport.raw(a1);
            // goto LABEL_27;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_26;
        }
        Arrays.fill(v27, 0);
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef38073110  ((Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;)
    // lift confidence: high
    private static IllegalStateException a(IllegalStateException arg0) {
        return arg0;
    }

    // native EA: 0x46ef38073120  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef380738b0  ((IJ)Ljava/lang/String;)
    // lift confidence: low
    private static String a(int arg0, long arg1) {
            int v6;
            long v9;
            long v22;
            long v25;
            long v29;
            long v30;
            long v36;
            long v41;
            long v47;
            int v50;
            long v51;
            long v56;
            long v58;
            int v59;
            long v71;
            long v73;
            long v76;
            long v77;
            long v84;
            long v87;
            byte v98;
            long v106;
            long v108;
            long v110;
            long v112;
            long v129;
            long v130;
            long v131;
            long v132;
            long v133;
            long v136;
            long v139;
            long v140;
            long v141;
            long v142;
            Object[] v156 = new Object[2];
            Object[] v158 = new Object[13];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x796;
        v129 = v6;
        if (UUID.class == 0) {
            // goto LABEL_186;
        }
        v9 = new UUID();
        if (v9 == 0) {
            // goto LABEL_186;
        }
        if (self. >= init>) {
            // goto LABEL_186;
        }
        if (v9 == 0) {
            // goto LABEL_183;
        }
        super.<init>(v6);
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        if (Dh.class == 0) {
            // goto LABEL_186;
        }
        if (Dh.d == 0) {
            // goto LABEL_186;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        if (Map.class == 0) {
            // goto LABEL_186;
        }
        if (self.get == 0) {
            // goto LABEL_186;
        }
        if (Dh.d == 0) {
            // goto LABEL_183;
        }
        v129 = Dh.d.get(v9);
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        if (v129 != 0) {
            // label LABEL_15:
            if (String.class == 0) {
                // goto LABEL_186;
            }
            if ((v129 instanceof String) != 0) {
                if (0 != 0) {
                    PopLocalFrame(v129);
                }
                return null;
            }
            // label LABEL_189:
            // label LABEL_190:
            // goto LABEL_184;
        }
        if (Thread.class == 0) {
            // goto LABEL_23;
        }
        if (Thread.class == 0) {
            // goto LABEL_23;
        }
        if (Thread.currentThread == 0) {
            // goto LABEL_23;
        }
        v129 = Thread.currentThread();
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (self.threadId == 0) {
            // goto LABEL_23;
        }
        if (v129 == 0) {
            // goto LABEL_106;
        }
        v129 = v129.threadId();
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (Long.class == 0) {
            // goto LABEL_23;
        }
        if (Long.class == 0) {
            // goto LABEL_23;
        }
        v36 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_110;
        }
        v129 = NativeSupport.raw(a1, Long.class, Long.valueOf, v129);
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (Dh.class == 0) {
            // goto LABEL_23;
        }
        if (Dh.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (Dh.e == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, Dh.class, Dh.e);
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (Map.class == 0) {
            // goto LABEL_23;
        }
        if (self.get == 0) {
            // goto LABEL_23;
        }
        if (v129 == 0) {
            // goto LABEL_106;
        }
        v129 = v129.get(v129);
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (Object[].class == 0) {
            // goto LABEL_23;
        }
        if ((v129 instanceof Object[]) == 0) {
            // goto LABEL_107;
        }
        if (v129 != 0) {
            // goto LABEL_55;
        }
        v129 = 3;
        if (Object.class == 0) {
            // goto LABEL_23;
        }
        v129 = new Object[(int)v129];
        if (v129 == 0) {
            // goto LABEL_23;
        }
        v130 = 0;
        if (((int)(NativeSupport.raw(85325, v142))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v136 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_23;
            }
            if (self.intern == 0) {
                // goto LABEL_23;
            }
            v142 = v136.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            v84 = NewGlobalRef(v142);
            v71 = sub_46EF4360ED20(a1, 85325, v84);
        }
        if (Cipher.class == 0) {
            // goto LABEL_23;
        }
        if (Cipher.class == 0) {
            // goto LABEL_23;
        }
        v36 = env;
        if (Cipher.getInstance == 0) {
            // goto LABEL_110;
        }
        v131 = NativeSupport.raw(a1, Cipher.class, Cipher.getInstance, v71);
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (v129 == 0) {
            // goto LABEL_106;
        }
        v129[(int)v130] = v131;
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        v130 = 1;
        if (((int)(NativeSupport.raw(85370, v141))) != 0) {
        } else {
            __rdtsc();
            v136 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_23;
            }
            if (self.intern == 0) {
                // goto LABEL_23;
            }
            v141 = v136.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            v108 = NewGlobalRef(v141);
            v73 = sub_46EF4360ED20(a1, 85370, v108);
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_23;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_23;
        }
        v36 = env;
        if (SecretKeyFactory.getInstance != 0) {
            v131 = NativeSupport.raw(a1, SecretKeyFactory.class, SecretKeyFactory.getInstance, v73);
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            if (v129 == 0) {
                // goto LABEL_106;
            }
            v129[(int)v130] = v131;
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            v130 = 2;
            v76 = env;
            v77 = NativeSupport.raw(a1, IvParameterSpec.class);
            if (v77 == 0) {
                // goto LABEL_23;
            }
            v133 = 8;
            v133 = new byte[8];
            if (v133 == 0) {
                // goto LABEL_23;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_23;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_23;
            }
            if (self. >= init>) {
                // goto LABEL_23;
            }
            if (v77 != 0) {
                super.<init>(v133, IvParameterSpec.class);
                if (NativeSupport.hasException()) {
                    // goto LABEL_23;
                }
                if (v129 != 0) {
                    v129[(int)v130] = v77;
                    v41 = env;
                    v129 = NativeSupport.raw(a1, Dh.class, Dh.e);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_23;
                    }
                    if (Map.class == 0) {
                        // goto LABEL_23;
                    }
                    if (self.put == 0) {
                        // goto LABEL_23;
                    }
                    if (v129 != 0) {
                        v129 = v129.put(v129);
                        // label LABEL_55:
                        v129 = 8;
                        v47 = new byte[8];
                        if (v47 != 0) {
                            v130 = 0;
                            v132 = 56;
                            v131 = (int)(SHIBYTE(arg1));
                            if ((((int)v130) >= v47.length) || (((int)v130) < 0)) {
                                // label LABEL_191:
                                // label LABEL_184:
                                // goto LABEL_186;
                            }
                            NativeSupport.setByteArrayRegion(v47, (int)v130, 1, v131, Map.class, v47);
                            while (1) {
                                v130 = 1;
                                v133 = 8;
                                v132 = 56;
                                v131 = (int)((byte)(((long)(arg1 << 8)) >> 56));
                                if (v47 == 0) {
                                    break;
                                }
                                if ((((int)v130) >= v47.length) || (((int)v130) < 0)) {
                                    // goto LABEL_191;
                                }
                                NativeSupport.setByteArrayRegion(v47, (int)v130, 1, v131);
                                if (0 < 0xFF) {
                                    v59 = 0 + 1;
        }
                                v50 = 1 + 1;
                                v129 = 1 + 1;
                                v130 = 8;
                                v51 = 8 + 8;
                                if (8 == 56) {
                                    if (DESKeySpec.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    v87 = new DESKeySpec();
                                    if (v87 == 0) {
                                        // goto LABEL_186;
                                    }
                                    if (self. >= init>) {
                                        // goto LABEL_186;
                                    }
                                    if (v87 == 0) {
                                        break;
                                    }
                                    super.<init>(v47);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_186;
                                    }
                                    v130 = 1;
                                    if (v129 == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= v129.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    v129 = v129[v130];
                                    if (SecretKeyFactory.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    if ((v129 instanceof SecretKeyFactory) == 0) {
                                        // goto LABEL_189;
                                    }
                                    if (v129 == 0) {
                                        break;
                                    }
                                    v129 = v129.generateSecret(v87);
                                    v130 = 0;
                                    if ((((int)v130) >= v129.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    v129 = v129[v130];
                                    if (Cipher.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    if ((v129 instanceof Cipher) == 0) {
                                        // goto LABEL_189;
                                    }
                                    v130 = 2;
                                    v133 = 2;
                                    if ((((int)v133) >= v129.length) || (((int)v133) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    v132 = v129[v133];
                                    if (IvParameterSpec.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    v98 = v132 instanceof IvParameterSpec;
                                    if (v98 == 0) {
                                        // goto LABEL_190;
                                    }
                                    if (v129 == 0) {
                                        break;
                                    }
                                    v129.init(v130);
                                    v130 = v6;
                                    if (Dh.c == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= Dh.c.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(85372, v139))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v110 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_186;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_186;
                                        }
                                        v139 = v110.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_186;
                                        }
                                        v112 = NewGlobalRef(v139);
                                        v106 = sub_46EF4360ED20(a1, 85372, v112);
                                    }
                                    if (Dh.c[0] == 0) {
                                        break;
                                    }
                                    v129 = Dh.c[0].getBytes(v106);
                                    v130 = 0;
                                    if ((((int)v130) >= v129.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    v129 = v129[v130];
                                    if (Cipher.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    if ((v129 instanceof Cipher) == 0) {
                                        // goto LABEL_189;
                                    }
                                    if (v129 == 0) {
                                        break;
                                    }
                                    v129 = v129.doFinal(v129);
                                    v129 = Dh.a(v129);
                                    if (Dh.d == 0) {
                                        break;
                                    }
                                    v129 = Dh.d.putIfAbsent(v9);
                                    if (v129 == 0) {
                                    }
                                    // goto LABEL_15;
                                    // goto LABEL_186;
                                }
                            }
                            // label LABEL_183:
                            // goto LABEL_184;
                        }
                        // goto LABEL_186;
                        // goto LABEL_23;
                    }
                    // goto LABEL_106;
                    // label LABEL_109:
                    v22 = NativeSupport.raw(a1);
                    // goto LABEL_24;
                    // label LABEL_23:
                    v22 = NativeSupport.exceptionOccurred();
                    // goto LABEL_24;
                }
            }
            // label LABEL_106:
            // label LABEL_107:
            v41 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_23;
            // goto LABEL_109;
            v22 = NativeSupport.raw(a1);
        } else {
            // label LABEL_110:
            v22 = NativeSupport.raw(a1);
        }
        // label LABEL_24:
        v25 = env;
        if (Exception.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_35;
        }
        if ((NativeSupport.raw(a1, v22, Exception.class)) == 0) {
            // label LABEL_35:
            Throw(v22);
            // goto LABEL_186;
        }
        v29 = new RuntimeException();
        if (v29 != 0) {
            if (((int)(NativeSupport.raw(85371, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x680044002F0061);
                if (String.class == 0) {
                    // goto LABEL_186;
                }
                if (self.intern == 0) {
                    // goto LABEL_186;
                }
                v140 = v56.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_186;
                }
                v58 = NewGlobalRef(v140);
                v30 = sub_46EF4360ED20(a1, 85371, v58);
            }
            if (v29 != 0) {
                super.<init>(v30);
                Throw(v29);
                // goto LABEL_186;
            }
            // goto LABEL_183;
        }
        // label LABEL_186:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef380755b0  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
    // lift confidence: low
    private static String a(int arg0, long arg1, String arg2, int arg3, long arg4) {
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

    // native EA: 0x46ef38075680  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
    // lift confidence: low
    private static Object a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
            byte v10;
            byte v16;
            long v29;
            long v48;
            long v50;
            long v63;
            long v67;
            long v68;
            long v70;

        v68 = 0;
        if (arg3 == 0) {
            // goto LABEL_53;
        }
        if (arg3.length <= 0) {
            // goto LABEL_54;
        }
        v10 = arg3[0] instanceof Integer;
        if (v10 == 0) {
            // label LABEL_55:
            // label LABEL_56:
            return null;
        }
        if (arg3[0] == 0) {
            // label LABEL_53:
            // goto LABEL_56;
        }
        v67 = arg3[0].intValue();
        v68 = 1;
        if ((((int)v68) >= arg3.length) || (((int)v68) < 0)) {
            // label LABEL_54:
            // goto LABEL_56;
        }
        v67 = arg3[v68];
        v16 = v67 instanceof Long;
        if (v16 == 0) {
            // goto LABEL_55;
        }
        if (v67 == 0) {
            // goto LABEL_53;
        }
        v67 = v67.longValue();
        v67 = v67;
        v67 = Dh.a(v67);
        v29 = new Class[5];
        v29[0] = Integer.TYPE;
        v29[1] = Long.TYPE;
        v29[2] = String.class;
        v29[3] = Integer.TYPE;
        v29[4] = Long.TYPE;
        v63 = (int)(((int)(v29 >>> 32)) >>> 32);
        v48 = MethodType.methodType();
        v63 = 6;
        v68 = MethodHandleNatives.linkMethodHandleConstant();
        v70 = 3;
        v50 = new Object[(int)v70];
        if (v50 != 0) {
            v50[0] = Integer.valueOf(v67);
            v50[1] = Long.valueOf(v67);
            v50[0] = /*value unresolved*/ null;
            v68 = Object.insertArguments(v68);
            arg1.setTarget(v68);
            return null;
            // goto LABEL_53;
        }
    }

    // native EA: 0x46ef380761c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite a(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
            long v10;
            long v18;
            long v21;
            long v22;
            long v24;
            long v30;
            long v31;
            long v32;
            long v35;
            long v38;
            long v41;
            long v43;
            long v45;
            long v48;
            long v57;
            long v60;
            long v62;
            long v64;
            long v67;
            long v75;
            long v77;
            long v79;
            long v80;
            long v82;
            long v84;
            long v88;
            long v89;
            long v90;
            long v94;
            long v95;
            long v96;
            Object[] v108 = new Object[9];

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_62:
            return null;
        }
        super.<init>(arg2);
        if (Dh.class == 0) {
            // goto LABEL_19;
        }
        if (MethodHandleNatives.class == 0) {
            // goto LABEL_19;
        }
        v21 = env;
        v22 = NativeSupport.raw(a1, 4, Class.class, 0);
        v24 = env;
        NativeSupport.raw(a1, v22, 0, MethodHandles.Lookup.class);
        v24 = env;
        NativeSupport.raw(a1, v22, 1, MutableCallSite.class);
        v24 = env;
        NativeSupport.raw(a1, v22, 2, String.class);
        v24 = env;
        NativeSupport.raw(a1, v22, 3, Object[].class);
        if (MethodType.class == 0) {
            // goto LABEL_18;
        }
        if (MethodType.methodType == 0) {
            // goto LABEL_18;
        }
        v30 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        v64 = env;
        if (Dh.class == 0) {
            v31 = NativeSupport.raw(a1);
            // goto LABEL_94;
        }
        v84 = NativeSupport.raw(a1, "a");
        v88 = MethodHandleNatives.class.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        if (self.parameterCount == 0) {
            // goto LABEL_18;
        }
        if (arg2 == 0) {
            // goto LABEL_106;
        }
        v90 = arg2.parameterCount();
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        if (MethodHandle.class == 0) {
            // goto LABEL_18;
        }
        if (self.asCollector == 0) {
            // goto LABEL_18;
        }
        if (v88 == 0) {
            // label LABEL_106:
            v79 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_18;
            v31 = NativeSupport.raw(a1);
            // label LABEL_94:
            v35 = env;
            if ((NativeSupport.raw(a1, v31, Exception.class)) != 0) {
                // goto LABEL_23;
            }
            // label LABEL_98:
            v57 = env;
            // label LABEL_99:
            NativeSupport.raw(a1, v31);
            return null;
            // label LABEL_97:
            NativeSupport.raw(a1);
            // goto LABEL_98;
        }
        v88 = v88.asCollector(Object[].class);
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        v89 = 0;
        v90 = 3;
        v67 = new v18[3];
        if (v67 == 0) {
            // goto LABEL_18;
        }
        v67[0] = arg0;
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        v67[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        v67[2] = arg1;
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        if (Object.class == 0) {
            // goto LABEL_18;
        }
        if (Object.class == 0) {
            // goto LABEL_18;
        }
        v24 = env;
        v88 = NativeSupport.raw(a1, Object.class, insertArguments, v88);
        if (NativeSupport.hasException()) {
            // label LABEL_18:
            v31 = NativeSupport.exceptionOccurred();
            // goto LABEL_94;
        }
        v24 = env;
        v88 = NativeSupport.raw(a1, Object.class, explicitCastArguments, v88);
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        if (MutableCallSite.class == 0) {
            // goto LABEL_18;
        }
        if (self.setTarget == 0) {
            // goto LABEL_18;
        }
        if (v31 != 0) {
            v31.setTarget(v88);
            return null;
            // goto LABEL_18;
        }
        // goto LABEL_106;
        v31 = NativeSupport.raw(a1);
        // goto LABEL_94;
        v32 = NativeSupport.raw(a1);
        v35 = env;
        if (Exception.class == 0) {
            // goto LABEL_97;
        }
        if ((NativeSupport.raw(a1, v32, Exception.class)) == 0) {
            // goto LABEL_98;
        }
        // label LABEL_23:
        v38 = new RuntimeException();
        if (v38 == 0) {
            return null;
        }
        v41 = new StringBuilder();
        if (v41 == 0) {
            return null;
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        super.<init>();
        if (((int)(NativeSupport.raw(85326, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 85326, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(85327, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 85327, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(85328, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 85328, v82);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v48);
        if (arg2 == 0) {
            // goto LABEL_62;
        }
        v90 = arg2.toString();
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v90);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.toString();
        if (v38 != 0) {
            super.<init>(v89, Dh.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef38077370  ((JJ)I)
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
        if (Dh.class == 0) {
            // goto LABEL_138;
        }
        if (Dh.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Dh.g == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Dh.g.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Dh.g[0] != 0) {
            // goto LABEL_7;
        }
        if (Dh.class == 0) {
            // goto LABEL_138;
        }
        if (Dh.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Dh.f == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Dh.f.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Dh.f[0] != 0) && ((Dh.f[0] instanceof String) != 0)) {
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
                    v62 = ((-29) + ((v5 >> 35) & 0x7F)) + ((((-29) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = Dh.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Dh.f[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Dh.f[0].toCharArray();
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
                        if (Dh.class == 0) {
                            break;
                        }
                        if (Dh.g == 0) {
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
                        if (Dh.g == 0) {
                            // goto LABEL_135;
                        }
                        Dh.g[(int)v6] = v50;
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

    // native EA: 0x46ef38078230  (()V)
    // lift confidence: low
    private static void a() {
            long v20;
            long v22;
            long v24;
            long v26;
            long v27;
            long v29;
            long v30;
            long v32;
            long v33;
            long v35;
            long v36;
            long v38;
            long v39;
            long v41;
            long v42;
            long v44;
            long v46;
            long v47;
            long v48;
            long v49;
            long v50;
            long v51;
            long v52;
            long v53;
            Object[] v64 = new Object[4];
            Object[] v66 = new Object[5];
            Object[] v69 = new Object[5];
            Object[] v72 = new Object[7];
            Object[] v75 = new Object[8];
            Object[] v78 = new Object[9];

        if (((int)(NativeSupport.raw(85329, v53))) != 0) {
            if (Dh.f == 0) {
                // goto LABEL_40;
            }
        } else {
            __rdtsc();
            v20 = NativeSupport.newString(&0x52006B00060064);
            v53 = v20.intern();
            v22 = NewGlobalRef(v53);
            v53 = sub_46EF4360ED20(env, 85329, v22);
            if (Dh.f == 0) {
                // goto LABEL_40;
            }
        }
        Dh.f[0] = v53;
        Dh.f[1] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(85330, v52))) != 0) {
            if (Dh.g != 0) {
                // goto LABEL_17;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v24 = NativeSupport.newString(stack);
            v52 = v24.intern();
            v26 = NewGlobalRef(v52);
            v52 = sub_46EF4360ED20(env, 85330, v26);
            if (Dh.g != 0) {
                // label LABEL_17:
                Dh.g[1] = v52;
                if (((int)(NativeSupport.raw(85331, v51))) != 0) {
                } else {
                    __rdtsc();
                    v27 = NativeSupport.newString(&0x6F003500420043);
                    v51 = v27.intern();
                    v29 = NewGlobalRef(v51);
                    v51 = sub_46EF4360ED20(env, 85331, v29);
                }
                Dh.f[2] = v51;
                if (((int)(NativeSupport.raw(85332, v50))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v30 = NativeSupport.newString(stack);
                    v50 = v30.intern();
                    v32 = NewGlobalRef(v50);
                    v50 = sub_46EF4360ED20(env, 85332, v32);
                }
                Dh.f[3] = v50;
                if (((int)(NativeSupport.raw(85333, v49))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v33 = NativeSupport.newString(stack);
                    v49 = v33.intern();
                    v35 = NewGlobalRef(v49);
                    v49 = sub_46EF4360ED20(env, 85333, v35);
                }
                Dh.f[4] = v49;
                if (((int)(NativeSupport.raw(85334, v48))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v36 = NativeSupport.newString(stack);
                    v48 = v36.intern();
                    v38 = NewGlobalRef(v48);
                    v48 = sub_46EF4360ED20(env, 85334, v38);
                }
                Dh.f[5] = v48;
                if (((int)(NativeSupport.raw(85335, v47))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v39 = NativeSupport.newString(stack);
                    v47 = v39.intern();
                    v41 = NewGlobalRef(v47);
                    v47 = sub_46EF4360ED20(env, 85335, v41);
                }
                Dh.f[6] = v47;
                if (((int)(NativeSupport.raw(85336, v46))) != 0) {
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
                    v42 = NativeSupport.newString(stack);
                    v46 = v42.intern();
                    v44 = NewGlobalRef(v46);
                    v46 = sub_46EF4360ED20(env, 85336, v44);
                }
                Dh.f[7] = v46;
                return;
            }
        }
        // label LABEL_40:
    }

    // native EA: 0x46ef38079090  ((JJ)Ljava/lang/Class;)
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

        v53 = Dh.a(arg0);
        v54 = v53;
        if (Dh.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Dh.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Dh.f[0] == 0) || (v15 = Dh.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Dh.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Dh.class == 0) {
            // goto LABEL_41;
        }
        if (Dh.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Dh.g == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Dh.class, Dh.g);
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
        if (Dh.class == 0) {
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
        if (Dh.class == 0) {
            // goto LABEL_41;
        }
        if (Dh.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Dh.class, Dh.f);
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

    // native EA: 0x46ef38079870  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef38079cf0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Dh.class == 0) {
            // goto LABEL_4;
        }
        if (Dh.a == 0) {
            // goto LABEL_4;
        }
        v30 = Dh.a(arg0);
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
                if (Dh.class == 0) {
                    // goto LABEL_4;
                }
                if (Dh.b == 0) {
                    // goto LABEL_4;
                }
                v30 = Dh.b(v30);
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

    // native EA: 0x46ef3807a0d0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Dh.class == 0) {
            // goto LABEL_4;
        }
        if (Dh.a == 0) {
            // goto LABEL_4;
        }
        v150 = Dh.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Dh.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Dh.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Dh.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Dh.f[0] != 0) {
            v16 = Dh.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Dh.g == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Dh.g == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Dh.g.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Dh.g[0] != 0) {
                        v150 = Dh.g[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Dh.g[0] != 0) {
                            v150 = Dh.g[0].substring(v151);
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
                            if (Dh.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Dh.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Dh.b(v150);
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
                            if (Dh.g[0] != 0) {
                                v150 = Dh.g[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Dh.g[0] != 0) {
                                    v150 = Dh.g[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Dh.g[0] != 0) {
                                        v150 = Dh.g[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Dh.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Dh.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Dh.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Dh.f == 0) {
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
                                                if (Dh.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Dh.f[(int)v151] = v124;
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
                                                        if (Dh.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Dh.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Dh.b(v150);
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
                                            if (Dh.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Dh.g[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(85337, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 85337, v94);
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
                                                if (((int)(NativeSupport.raw(85338, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 85338, v148);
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
                                            if (Dh.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Dh.g[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Dh.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Dh.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Dh.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Dh.b(&0x11C4BEE4F1B9D);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Dh.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Dh.class == 0) {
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
        v108 = Dh.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Dh.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Dh.f[0].getKey();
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

    // native EA: 0x46ef3807c0b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3807c830  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Dh.class == 0) {
            // goto LABEL_4;
        }
        if (Dh.a == 0) {
            // goto LABEL_4;
        }
        v37 = Dh.a(arg0);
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
                if (Dh.class == 0) {
                    // goto LABEL_4;
                }
                if (Dh.b == 0) {
                    // goto LABEL_4;
                }
                v37 = Dh.b(v37);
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

    // native EA: 0x46ef3807cc90  ((JJ)Ljava/lang/reflect/Method;)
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

        if (Dh.class == 0) {
            // goto LABEL_4;
        }
        if (Dh.a == 0) {
            // goto LABEL_4;
        }
        v315 = Dh.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Dh.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Dh.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Dh.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Dh.f[0] == 0) || (v16 = Dh.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Dh.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Dh.f[0] != 0) {
                v315 = Dh.f[0].getKey();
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
        if (Dh.class == 0) {
            // goto LABEL_4;
        }
        if (Dh.b == 0) {
            // goto LABEL_4;
        }
        v315 = Dh.b(v315);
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
                if (Dh.class == 0) {
                    // goto LABEL_4;
                }
                if (Dh.b == 0) {
                    // goto LABEL_4;
                }
                v315 = Dh.b(v315);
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
        if (Dh.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Dh.a == 0) {
                // goto LABEL_4;
            }
            v315 = Dh.a(&AbstractMap.SimpleImmutableEntry.g[0]);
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
            if (((int)(NativeSupport.raw(85339, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 85339, v105);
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
                v315 = Dh.b(&0x11C4BEE4F1B9D);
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
                            if (Dh.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Dh.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Dh.b(v315);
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
                        if (Dh.f == 0) {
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
                        if (Dh.f == 0) {
                            // goto LABEL_289;
                        }
                        Dh.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(85340, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 85340, v172);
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
                        if (((int)(NativeSupport.raw(85341, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 85341, v197);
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
                        if (Dh.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Dh.f[0].getName();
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
                        if (Dh.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Dh.f[0].getName();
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
                                if (((int)(NativeSupport.raw(85342, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 85342, v223);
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
                        if (Dh.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Dh.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Dh.b(&0x11C4BEE4F1B9D);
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
            if (Dh.class == 0) {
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

    // native EA: 0x46ef380801b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 102)) > 0xB) || (, !(_bittest(&2561, (int)(v139 - 102))))) {
            if (((int)v139) != 254) {
                if (Dh.class == 0) {
                    // goto LABEL_19;
                }
                if (Dh.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (Dh.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, Dh.class, Dh.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (Dh.f == 0) {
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
                v139 = NativeSupport.raw(a1, Dh.class, Dh.f);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (Dh.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, Dh.class, Dh.a, arg4);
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
                                    if (v139 == 225) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 192) {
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
        if (Dh.class == 0) {
            // goto LABEL_19;
        }
        if (Dh.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, Dh.class, Dh.c, arg4);
        v20 = env;
        if (Dh.f == 0) {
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
        v139 = NativeSupport.raw(a1, Dh.class, Dh.f);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (Dh.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, Dh.class, Dh.a, arg4);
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
                            case 254:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 113:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 102:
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
        if (((int)(NativeSupport.raw(85343, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 85343, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(85344, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 85344, v111);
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
        if (((int)(NativeSupport.raw(85345, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 85345, v114);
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

    // native EA: 0x46ef38081fc0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Dh.a(arg0);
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

    // native EA: 0x46ef38082640  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Dh.class == 0) {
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
        if (Dh.class == 0) {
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
        if (((int)(NativeSupport.raw(85346, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 85346, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(85347, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 85347, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(85348, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 85348, v79);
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
            super.<init>(v86, Dh.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef380837f0  (()V)
    // lift confidence: low
    private static void _2f5f36de1978c27e0f722ac6c2936150() {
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
            int v56;
            long v66;
            long v73;
            long v75;
            long v76;
            long v78;
            int v83;
            int v86;
            int v90;
            long v91;
            int v97;
            long v103;
            long v104;
            long v106;
            long v115;
            int v117;
            long v120;
            int v128;
            long v129;
            long v131;
            int v134;
            long v135;
            int v140;
            long v147;
            long v153;
            long v155;
            long v162;
            long v167;
            long v177;
            long v179;
            long v185;
            long v187;
            long v191;
            long v195;
            long v199;
            long v206;
            long v207;
            long v208;
            long v209;
            long v210;
            long v217;
            long v220;
            long v223;
            long v224;
            long v225;
            long v226;
            long v227;
            int v252;
            Object[] v253 = new Object[2];
            Object[] v255 = new Object[8];
            Object[] v257 = new Object[6];
            Object[] v258 = new Object[54];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v207 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v207 == 0) {
            // goto LABEL_212;
        }
        v207 = v207.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.jt == 0) {
            // goto LABEL_4;
        }
        v207 = odd.jt(v207);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Dh.class == 0) {
            // goto LABEL_4;
        }
        if (Dh.a == 0) {
            // goto LABEL_4;
        }
        Dh.a = v207;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v207 = 8;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v207 = new Object[(int)v207];
        if (v207 == 0) {
            // goto LABEL_4;
        }
        if (Dh.f == 0) {
            // goto LABEL_4;
        }
        Dh.f = v207;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v207 = 8;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v207 = new String[(int)v207];
        if (v207 == 0) {
            // goto LABEL_4;
        }
        if (Dh.g == 0) {
            // goto LABEL_4;
        }
        Dh.g = v207;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Dh.a == 0) {
            // goto LABEL_4;
        }
        Dh.a();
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
        v209.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_212;
        }
        super.<init>(v209);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Dh.class == 0) {
            // goto LABEL_4;
        }
        if (Dh.e == 0) {
            // goto LABEL_4;
        }
        Dh.e = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Dh.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v29 = Dh.a ^ 0x2875C81279D9;
        if (((int)(NativeSupport.raw(85349, v227))) != 0) {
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
            v227 = v47.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v49 = NewGlobalRef(v227);
            v30 = sub_46EF4360ED20(env, 85349, v49);
        }
        v207 = Cipher.getInstance(v30);
        v208 = (int)(((int)(v207 >>> 32)) >>> 32);
        v208 = 2;
        if (((int)(NativeSupport.raw(85350, v226))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v226 = v50.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v52 = NewGlobalRef(v226);
            v35 = sub_46EF4360ED20(env, 85350, v52);
        }
        v209.m256i_i64[0] = v35;
        v209.m256i_i64[0] = SecretKeyFactory.getInstance(v209);
        v209.m256i_i32[2] = 8;
        v39 = new byte[8];
        v209.m256i_i64[1] = v39;
        if (v39 != 0) {
            v209.m256i_i64[2] = v39;
            v209.m256i_i32[6] = 0;
            v210 = (int)(SHIBYTE(Dh.a));
            if ((v209.m256i_i32[6] >= v39.length) || (v209.m256i_i32[6] < 0)) {
                // label LABEL_66:
                // goto LABEL_213;
            }
            NativeSupport.setByteArrayRegion(v39, v209.m256i_u32[6], 1, v210);
            while (1) {
                v209.m256i_i64[2] = v209.m256i_i64[1];
                v209.m256i_i32[6] = 1;
                v210 = (int)((byte)(((long)(v29 << 8)) >> 56));
                if (v209.m256i_i64[1] == 0) {
                    break;
                }
                v56 = v209.m256i_i64[1].length;
                if ((v209.m256i_i32[6] >= v56) || (v209.m256i_i32[6] < 0)) {
                    // goto LABEL_66;
                }
                NativeSupport.setByteArrayRegion(v209.m256i_i64[1], v209.m256i_u32[6], 1, v210);
                if (0 >= 0xFF) {
                    v252 = *v209.m256i_i8;
                    *v209.m256i_i8 = v252;
                } else {
                    v54 = 0 + 1;
                }
                v209.m256i_i32[4] = ++v44;
                v209.m256i_i32[6] = 8;
                if (8 == 64) {
                    v209.m256i_i64[2] = new DESKeySpec();
                    if (v209.m256i_i64[2] != 0) {
                        *(v209.m256i_u64[2]) = *(v209.m256i_u64[1]);
                        v209.m256i_i64[1] = v209.m256i_i64[3];
                        v209.m256i_i64[2] = v209.m256i_i64[3];
                        v209.m256i_i64[3] = v209.m256i_i64[2];
                        if (v209.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v209.m256i_u64[3]);
                        if (v209.m256i_i64[0] == 0) {
                            break;
                        }
                        v209.m256i_i64[0] = v209.m256i_i64[0].generateSecret(v209.m256i_u64[1]);
                        v66 = new IvParameterSpec();
                        v209.m256i_i64[1] = v66;
                        if (v66 != 0) {
                            v209.m256i_i64[2] = v66;
                            v209.m256i_i32[6] = 8;
                            v209.m256i_i64[3] = new byte[8];
                            if (v209.m256i_i64[3] != 0) {
                                if (v209.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v209.m256i_u64[3]);
                                if (v207 == 0) {
                                    break;
                                }
                                v207.init(v208);
                                v207 = 13;
                                v73 = new String[(int)v207];
                                if (v73 != 0) {
                                    v207 = 0;
                                    if (((int)(NativeSupport.raw(85351, v225))) != 0) {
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
                                        v76 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v225 = v76.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v78 = NewGlobalRef(v225);
                                        v75 = sub_46EF4360ED20(env, 85351, v78);
                                    }
                                    v207 = sub_46EF4360F510(env, v75);
                                    // label LABEL_96:
                                    v206 = v54;
                                    v90 = (-1) + 1;
                                    v208 = (-1) + 1;
                                    v91 = (int)(((int)(v208 >>> 32)) >>> 32);
                                    v209.m256i_i32[2] = 24;
                                    v91 = (24 + (-1)) + 1;
                                    v209.m256i_i64[0] = v91;
                                    if (v75 == 0) {
                                        break;
                                    }
                                    v207 = v75.substring(v208);
                                    while (1) {
                                        v217 = v207;
                                        v208 = -1;
                                        if (((int)(NativeSupport.raw(85354, v223))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v104 = NativeSupport.newString(stack);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v223 = v104.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v106 = NewGlobalRef(v223);
                                            v103 = sub_46EF4360ED20(env, 85354, v106);
                                        }
                                        v209.m256i_i64[0] = v103;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.getBytes == 0) {
                                            break;
                                        }
                                        if (v207 == 0) {
                                            // goto LABEL_212;
                                        }
                                        v208 = v207.getBytes(v209);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v209.m256i_i64[0] = v208;
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v207 == 0) {
                                            // goto LABEL_212;
                                        }
                                        v208 = v207.doFinal(v209);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (Dh.class == 0) {
                                            break;
                                        }
                                        if (Dh.a == 0) {
                                            break;
                                        }
                                        v208 = Dh.a(v208);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.intern == 0) {
                                            break;
                                        }
                                        if (v208 == 0) {
                                            // goto LABEL_212;
                                        }
                                        v208 = v208.intern();
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (v206 >= 0xFF) {
                                            v115 = v208;
                                        } else {
                                            v117 = v206 + 1;
                                        }
                                        v209.m256i_i32[0] = 0;
                                        v209.m256i_i64[0] = v208;
                                        if (((int)v115) != 0) {
                                            if (v73 == 0) {
                                                // goto LABEL_212;
                                            }
                                            v73[0] = /*value unresolved*/ null;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v207 = v90 + 24;
                                            v208 = __PAIR64__((int)(v207 >>> 32), v217);
                                            if ((v90 + 24) < ((int)v217)) {
                                                v208 = v90 + 24;
                                                if (v75 == 0) {
                                                    // goto LABEL_212;
                                                }
                                                v207 = v75.charAt(v208);
                                                v140 = 0 + 1;
                                                v83 = v117 + 1;
                                                v86 = 0 + 1;
                                                if (v117 == 255) {
                                                }
                                                // goto LABEL_96;
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(85352, v224))) != 0) {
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
                                                v129 = NativeSupport.newString(stack);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v224 = v129.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v131 = NewGlobalRef(v224);
                                                v120 = sub_46EF4360ED20(env, 85352, v131);
                                            }
                                            v207 = sub_46EF4360F510(env, v120);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                        } else {
                                            if (v73 == 0) {
                                                // goto LABEL_212;
                                            }
                                            v73[0] = /*value unresolved*/ null;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v207 = v90 + 24;
                                            v208 = __PAIR64__((int)(v207 >>> 32), v217);
                                            if ((v90 + 24) >= ((int)v217)) {
                                                Dh.c = v73;
                                                v147 = new ConcurrentHashMap();
                                                if (v147 != 0) {
                                                    if (v147 == 0) {
                                                        // goto LABEL_212;
                                                    }
                                                    super.<init>();
                                                    Dh.d = v147;
                                                    v207 = 16103;
                                                    v209.m256i_i64[0] = v29;
                                                    v208 = Dh.a ^ 0x242AEBA995CFF15C;
                                                    if (((int)(NativeSupport.raw(85353, v220))) == 0) {
                                                        if (Object.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (lookup == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v153 = Object.lookup();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        // goto LABEL_4;
                                                        if (Class.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v155 = new Class[3];
                                                        if (MethodHandles.Lookup.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v155[0] = MethodHandles.Lookup.class;
                                                        if (String.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v155[1] = String.class;
                                                        if (MethodType.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v155[2] = MethodType.class;
                                                        if (MethodType.methodType == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v162 = MethodType.methodType();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (MethodHandles.Lookup.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (self.findStatic == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v153.findStatic();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        // goto LABEL_4;
                                                        if (Class.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v167 = new Class[2];
                                                        if (Integer.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Integer.TYPE == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v167[0] = Integer.TYPE;
                                                        if (Long.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Long.TYPE == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v167[1] = Long.TYPE;
                                                        if (MethodType.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v177 = MethodType.methodType();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Object.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v179 = new Object[3];
                                                        v179[0] = v153;
                                                        v179[1] = "k";
                                                        v179[2] = v177;
                                                        if (InternalUtil.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (InternalUtil.invokeMethodHandle == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v220 = InternalUtil.invokeMethodHandle();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (InternalUtil.spreadOf == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v220 = InternalUtil.spreadOf();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v185 = NewGlobalRef(v220);
                                                        v220 = sub_46EF4360ED20(env, 85353, v185);
                                                    }
                                                    v187 = new Object[2];
                                                    v191 = Integer.valueOf();
                                                    v187[0] = v191;
                                                    v195 = Long.valueOf();
                                                    v187[1] = v195;
                                                    v199 = InternalUtil.invokeSpread();
                                                    Dh.b = v199;
                                                }
                                                // goto LABEL_4;
                                            }
                                            v208 = v90 + 24;
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.charAt == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (v75 == 0) {
                                                // goto LABEL_212;
                                            }
                                            v207 = v75.charAt(v208);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v117 == 255) {
                                            } else {
                                                v128 = v117 + 1;
                                            }
                                        }
                                        v134 = v199 + 1;
                                        v208 = v134;
                                        v135 = (int)(((int)(v208 >>> 32)) >>> 32);
                                        v209.m256i_i32[2] = v207;
                                        v135 = v207 + v134;
                                        v209.m256i_i64[0] = v135;
                                        if (v75 == 0) {
                                            // goto LABEL_212;
                                        }
                                        v207 = v75.substring(v208);
                                        v97 = 0 + 1;
                                        continue;
                                        // goto LABEL_4;
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_212:
            // label LABEL_213:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
