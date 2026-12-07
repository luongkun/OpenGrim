package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/iW
public class iW {

    public LA i; // La/LA;
    public HO D; // La/HO;
    public HO W; // La/HO;
    public Lu q; // La/Lu;
    public L0 Q; // La/L0;
    public L0 d; // La/L0;
    public L0 E; // La/L0;
    public Lu P; // La/Lu;
    public Lu y; // La/Lu;
    public LM N; // La/LM;
    public b1 G; // La/b1;
    public b1 R; // La/b1;
    private Map b; // Ljava/util/Map;
    private Set F; // Ljava/util/Set;
    private List O; // Ljava/util/List;
    private bD h; // La/bD;
    private RV K; // La/RV;
    private int s; // I
    private boolean J; // Z
    private static long a; // J
    private static long[] c; // [J
    private static ConcurrentMap e; // Ljava/util/concurrent/ConcurrentMap;
    private static Map f; // Ljava/util/Map;
    private static Object[] g; // [Ljava/lang/Object;
    private static String[] j; // [Ljava/lang/String;

    public iW(Uj arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3b4820e0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void M(Object[] arg0) {
            byte v12;
            long v15;
            long v19;
            long v21;
            long v26;
            long v27;
            long v31;
            long v36;
            long v39;
            int v42;
            long v54;
            long v61;
            long v63;
            long v70;
            long v78;
            long v91;
            long v93;
            long v99;
            long v101;
            long v105;
            long v110;
            long v111;
            long v119;
            long v124;
            long v125;
            long v129;
            long v132;
            long v134;
            long v141;
            long v149;
            long v162;
            long v164;
            long v168;
            long v170;
            long v174;
            long v179;
            long v180;
            long v185;
            long v187;
            long v194;
            long v199;
            long v205;
            long v208;
            long v210;
            long v216;
            long v217;
            long v219;
            long v220;
            long v223;
            long v226;
            long v228;
            long v233;
            long v234;
            long v238;
            long v241;
            long v243;
            long v250;
            long v255;
            long v264;
            long v266;
            long v272;
            long v276;
            long v278;
            long v285;
            long v293;
            long v302;
            long v304;
            long v310;
            long v312;
            long v314;
            long v315;
            long v317;
            long v321;
            long v322;
            long v327;
            long v329;
            long v330;
            long v332;
            long v336;
            long v337;
            long v344;
            long v346;
            long v351;
            long v353;
            long v354;
            long v356;
            long v361;
            long v365;
            long v367;
            long v373;
            long v374;
            long v380;
            long v381;
            long v388;
            long v397;
            long v408;
            long v414;
            long v417;
            long v425;
            long v432;
            long v443;
            long v446;
            long v452;
            long v454;
            long v458;
            long v462;
            long v465;
            long v468;
            long v474;
            long v481;
            long v491;
            long v493;
            long v497;
            long v499;
            long v504;
            long v505;
            long v509;
            long v514;
            long v538;
            long v539;
            Object[] v540 = new Object[5];
            long v541;
            long v542;
            long v543;
            long v544;
            long v545;
            long v547;
            long v548;
            long v549;
            long v551;

        if (arg0 == 0) {
            // goto LABEL_10;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_10;
        }
        if ((arg0[0] instanceof bD) == 0) {
            // label LABEL_9:
            // label LABEL_10:
            return;
        }
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v12 = arg0[1] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_9;
        }
        if (arg0[1] == 0) {
            // goto LABEL_238;
        }
        v15 = arg0[1].longValue();
        v19 = iW.a ^ v15;
        if (((int)(NativeSupport.raw(33683, v538))) == 0) {
            v185 = Object.lookup();
            return;
            v187 = new Class[3];
            v187[0] = MethodHandles.Lookup.class;
            v187[1] = String.class;
            v187[2] = MethodType.class;
            v194 = MethodType.methodType();
            v543 = v185.findStatic();
            return;
            v199 = new Class[2];
            v205 = GetStaticObjectField(Long.class);
            v199[0] = v205;
            v199[1] = Long.TYPE;
            v208 = MethodType.methodType();
            v210 = new Object[3];
            v210[0] = v185;
            v210[1] = "U";
            v210[2] = v208;
            v538 = InternalUtil.invokeMethodHandle();
            v538 = InternalUtil.spreadOf();
            v216 = NewGlobalRef(v538);
            v538 = sub_46EF4360ED20(a1, 33683, v216);
        }
        v21 = new Object[2];
        v26 = Long.valueOf();
        v21[0] = v26;
        v27 = Long.valueOf();
        v21[1] = v27;
        v31 = InternalUtil.invokeSpread();
        return;
        v36 = Long.valueOf(v19 ^ 0x1781DDBBAC53);
        // [invalid target] v19 ^ 0x1781DDBBAC53[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_238;
        }
        self.R(v19 ^ 0x1781DDBBAC53);
        if (self == 0) {
            v219 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_223;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_215;
            }
        }
        // label LABEL_212:
        v217 = NativeSupport.exceptionOccurred();
        // goto LABEL_224;
        field(v39) = arg0[0];
        if (NativeSupport.hasException()) {
            // goto LABEL_215;
        }
        if (v31 != 0) {
            // label LABEL_47:
            if (NativeSupport.hasException()) {
                // goto LABEL_215;
            }
            if (self.b == 0) {
                // goto LABEL_499;
            }
            self.b.clear();
            if (NativeSupport.hasException()) {
                // goto LABEL_215;
            }
            if (v19 < 2) {
                v42 = -(v19 != 1);
            }
            if (v19 < 2) {
                // goto LABEL_57;
                // goto LABEL_496;
            }
            if (self == 0) {
                v329 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_502;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_215;
                }
            }
            if (iW.class == 0) {
                // goto LABEL_501;
            }
            if (self.i == 0) {
                // goto LABEL_501;
            }
            if (NativeSupport.hasException()) {
                // label LABEL_215:
                v220 = NativeSupport.exceptionOccurred();
                // goto LABEL_216;
            }
            if (((int)(NativeSupport.raw(33741, v549))) != 0) {
            } else {
                v330 = NativeSupport.newString(0);
                if (String.class == 0) {
                    // goto LABEL_215;
                }
                if (self.intern == 0) {
                    // goto LABEL_215;
                }
                v549 = v330.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_215;
                }
                v332 = NewGlobalRef(v549);
                v312 = sub_46EF4360ED20(a1, 33741, v332);
            }
            if (((int)(NativeSupport.raw(33751, v538))) != 0) {
                // label LABEL_313:
                v314 = env;
                if (Object.class == 0) {
                    v374 = NativeSupport.raw(a1);
                    // label LABEL_503:
                    v223 = env;
                    if (Pl.class == 0) {
                        // label LABEL_506:
                        NativeSupport.raw(a1);
                        // goto LABEL_507;
                    }
                    if ((NativeSupport.raw(a1, v374, Pl.class)) == 0) {
                        // goto LABEL_507;
                    }
                    // label LABEL_226:
                    if (((int)(NativeSupport.raw(33755, v538))) == 0) {
                        v241 = Object.lookup();
                        return;
                        v243 = new Class[3];
                        v243[0] = MethodHandles.Lookup.class;
                        v243[1] = String.class;
                        v243[2] = MethodType.class;
                        v250 = MethodType.methodType();
                        return;
                        v241.findStatic();
                        return;
                        v255 = new Class[3];
                        v255[0] = Object.class;
                        v255[1] = Long.TYPE;
                        v255[2] = Long.TYPE;
                        v264 = MethodType.methodType();
                        v266 = new Object[3];
                        v266[0] = v241;
                        v266[1] = "U";
                        v266[2] = v264;
                        v538 = InternalUtil.invokeMethodHandle();
                        v538 = InternalUtil.spreadOf();
                        v272 = NewGlobalRef(v538);
                        v538 = sub_46EF4360ED20(a1, 33755, v272);
                    }
                    v228 = new Object[3];
                    v228[0] = v374;
                    v233 = Long.valueOf();
                    v228[1] = v233;
                    v234 = Long.valueOf();
                    v228[2] = v234;
                    v238 = InternalUtil.invokeSpread();
                    if (v238 != 0) {
                        Throw();
                        return;
                    }
                    // label LABEL_238:
                    return;
                }
                v315 = NativeSupport.raw(a1, 4, Object.class, 0);
                v315[0] = v238;
                v315[1] = 0x8153D7CEDF609C82;
                // label LABEL_501:
                v374 = NativeSupport.exceptionOccurred();
                // goto LABEL_503;
                v321 = v317.method();
                v315[2] = v321;
                v322 = InternalUtil.class.method();
                v315[3] = v322;
                if (InternalUtil.class == 0) {
                    // goto LABEL_501;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_501;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_501;
                }
                InternalUtil.invokeSpread();
                v327 = env;
                if (NativeSupport.hasException()) {
                    v220 = NativeSupport.raw(a1);
                    // goto LABEL_216;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    // goto LABEL_369;
                    v329 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_502;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_369:
                    if (iW.class == 0) {
                        // goto LABEL_501;
                    }
                    if (self.F == 0) {
                        // goto LABEL_501;
                    }
                    if (Set.class == 0) {
                        // goto LABEL_501;
                    }
                    if (self.add == 0) {
                        // goto LABEL_501;
                    }
                    if (self.F != 0) {
                        v539 = self.F.add(arg0[0]);
                        if (((int)v539) != 0) {
                            v380 = env;
                            v381 = NativeSupport.raw(a1);
                            if (v381 == 0) {
                                return;
                            }
                            if (v381 == 0) {
                                // goto LABEL_508;
                            }
                            super.<init>(self);
                            if (((int)(NativeSupport.raw(33757, v538))) == 0) {
                                v547 = Object.lookup();
                                v388 = env;
                                NativeSupport.raw(a1, Void.class);
                                new Class[0];
                                v548 = MethodType.methodType();
                                v397 = new Class[4];
                                v397[0] = Long.TYPE;
                                v397[1] = WeakReference.class;
                                v397[2] = bD.class;
                                v397[3] = Integer.TYPE;
                                v408 = MethodType.methodType();
                                v545 = MethodHandleNatives.linkMethodHandleConstant();
                                v414 = new Class[0];
                                v551 = MethodType.methodType();
                                return;
                                v417 = new Class[6];
                                v417[0] = MethodHandles.Lookup.class;
                                v417[1] = String.class;
                                v417[2] = MethodType.class;
                                v417[3] = MethodType.class;
                                v417[4] = MethodHandle.class;
                                v417[5] = MethodType.class;
                                v425 = MethodType.methodType();
                                v547 = v547.findStatic();
                                return;
                                v432 = new Class[4];
                                v432[0] = Long.TYPE;
                                v432[1] = WeakReference.class;
                                v432[2] = bD.class;
                                v432[3] = Integer.TYPE;
                                v443 = MethodType.methodType();
                                v446 = new Object[6];
                                v446[0] = v547;
                                v446[1] = "run";
                                v446[2] = v443;
                                v446[3] = v548;
                                v446[4] = v545;
                                v446[5] = v551;
                                v538 = InternalUtil.invokeMethodHandle();
                                v538 = InternalUtil.spreadOf();
                                v452 = NewGlobalRef(v538);
                                v538 = sub_46EF4360ED20(a1, 33757, v452);
                            }
                            v454 = new Object[4];
                            v458 = Long.valueOf();
                            v454[0] = v458;
                            v454[1] = v381;
                            v454[2] = arg0[0];
                            v462 = Integer.valueOf();
                            v454[3] = v462;
                            v465 = InternalUtil.invokeSpread();
                            if (((int)(NativeSupport.raw(33759, v538))) == 0) {
                                v542 = Object.lookup();
                                return;
                                v468 = new Class[3];
                                v468[0] = MethodHandles.Lookup.class;
                                v468[1] = String.class;
                                v468[2] = MethodType.class;
                                v474 = MethodType.methodType();
                                v542 = v542.findStatic();
                                v481 = new Class[4];
                                v481[0] = Object.class;
                                v481[1] = Object.class;
                                v481[2] = Long.TYPE;
                                v481[3] = Long.TYPE;
                                v491 = MethodType.methodType();
                                v493 = new Object[3];
                                v493[0] = v542;
                                v493[1] = "\u00d9";
                                v493[2] = v491;
                                v538 = InternalUtil.invokeMethodHandle();
                                v538 = InternalUtil.spreadOf();
                                v497 = NewGlobalRef(v538);
                                v538 = sub_46EF4360ED20(a1, 33759, v497);
                            }
                            v499 = new Object[4];
                            v499[0] = arg0[0];
                            v499[1] = v465;
                            v504 = Long.valueOf();
                            v499[2] = v504;
                            v505 = Long.valueOf();
                            v499[3] = v505;
                            v509 = InternalUtil.invokeSpread();
                        }
                        return;
                        v514 = Long.valueOf(v19 ^ 0x78B9F54CDF99);
        // [invalid target] v19 ^ 0x78B9F54CDF99[0] = /*value unresolved*/ null;
                        if (self == 0) {
                            // label LABEL_508:
                            return;
                        }
                        self.g(v19 ^ 0x78B9F54CDF99);
                        // label LABEL_57:
                        if (self == 0) {
                        }
                        return;
                        v541 = 2;
                        v541 = *((&1) + 1);
                        if (1 != 0) {
                            1[0] = /*value unresolved*/ null;
                            v54 = Long.valueOf(v19 ^ 0x866AFB81FA5);
        // [invalid target] v19 ^ 0x866AFB81FA5[0] = /*value unresolved*/ null;
                            if (self.O != 0) {
                                self.O[0] = /*value unresolved*/ null;
                                if (((int)(NativeSupport.raw(33764, v538))) == 0) {
                                    v61 = Object.lookup();
                                    return;
                                    v63 = new Class[3];
                                    v63[0] = MethodHandles.Lookup.class;
                                    v63[1] = String.class;
                                    v63[2] = MethodType.class;
                                    v70 = MethodType.methodType();
                                    return;
                                    v61.findStatic();
                                    v78 = new Class[4];
                                    v78[0] = Object.class;
                                    v78[1] = Float.TYPE;
                                    v78[2] = Long.TYPE;
                                    v78[3] = Long.TYPE;
                                    v91 = MethodType.methodType();
                                    v93 = new Object[3];
                                    v93[0] = v61;
                                    v93[1] = "\u00d9";
                                    v93[2] = v91;
                                    v538 = InternalUtil.invokeMethodHandle();
                                    v538 = InternalUtil.spreadOf();
                                    v99 = NewGlobalRef(v538);
                                    v538 = sub_46EF4360ED20(a1, 33764, v99);
                                }
                                v101 = new Object[4];
                                v101[0] = self.Q;
                                v105 = Float.valueOf();
                                v101[1] = v105;
                                v110 = Long.valueOf();
                                v101[2] = v110;
                                v111 = Long.valueOf();
                                v101[3] = v111;
                                InternalUtil.invokeSpread();
                                // goto LABEL_124;
                            }
                        }
                        // goto LABEL_508;
                        // label LABEL_496:
                        // goto LABEL_57;
                        // goto LABEL_215;
                    }
                    // label LABEL_499:
                    v329 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_501;
                    // label LABEL_502:
                    v374 = NativeSupport.raw(a1);
                    // goto LABEL_503;
                }
                // goto LABEL_215;
            }
            if (Object.class == 0) {
                // goto LABEL_215;
            }
            if (lookup == 0) {
                // goto LABEL_215;
            }
            v543 = Object.lookup();
            // goto LABEL_215;
            v336 = env;
            if (Class.class == 0) {
                // goto LABEL_364;
            }
            v337 = NativeSupport.raw(a1, 3, Class.class, 0);
            v336 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_364;
            }
            NativeSupport.raw(a1, v337, 0, MethodHandles.Lookup.class);
            v336 = env;
            if (String.class == 0) {
                // goto LABEL_364;
            }
            NativeSupport.raw(a1, v337, 1, String.class);
            v336 = env;
            if (MethodType.class == 0) {
                // goto LABEL_364;
            }
            NativeSupport.raw(a1, v337, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_215;
            }
            v344 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_215;
            }
            if (iW.class == 0) {
                // goto LABEL_215;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_215;
            }
            v346 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, aBxes);
                v542 = v543.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_215;
                }
                if (Void.class == 0) {
                    // goto LABEL_215;
                }
                v351 = env;
                v547 = NativeSupport.raw(a1, Void.class, Void.TYPE);
                v336 = env;
                // label LABEL_364:
                v220 = NativeSupport.raw(a1);
                // goto LABEL_216;
                NativeSupport.raw(a1, v353, 0, v354);
                v356 = env;
                NativeSupport.raw(a1, v353, 1, v354);
                if (Long.class == 0) {
                    // goto LABEL_215;
                }
                v351 = env;
                v361 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v353[2] = v361;
                v353[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_215;
                }
                v365 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_215;
                }
                v336 = env;
                v367 = NativeSupport.raw(a1, 3, Object.class, 0, v353, v344);
                v367[0] = v543;
                v367[1] = "\u00d9";
                v367[2] = v365;
                if (InternalUtil.class == 0) {
                    // goto LABEL_215;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_215;
                }
                v538 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_215;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_215;
                }
                v538 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_215;
                }
                v373 = NewGlobalRef(v538);
                v538 = sub_46EF4360ED20(a1, 33751, v373);
                // goto LABEL_313;
                // goto LABEL_364;
                v220 = NativeSupport.raw(a1);
            } else {
                v220 = NativeSupport.raw(a1);
            }
            // label LABEL_216:
            v223 = env;
            if ((NativeSupport.raw(a1, v220, Pl.class)) == 0) {
                // goto LABEL_507;
            }
            // goto LABEL_226;
            // goto LABEL_506;
            // goto LABEL_212;
            v219 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_215;
            }
            // goto LABEL_47;
            // label LABEL_223:
            v217 = NativeSupport.raw(a1);
            // label LABEL_224:
            v226 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_507;
            }
            if ((NativeSupport.raw(a1, v217, Pl.class)) == 0) {
                // label LABEL_507:
                Throw(v217);
                return;
            }
            // goto LABEL_226;
        }
        // label LABEL_124:
        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(33766, v538))) == 0) {
            v276 = Object.lookup();
            return;
            v278 = new Class[3];
            v278[0] = MethodHandles.Lookup.class;
            v278[1] = String.class;
            v278[2] = MethodType.class;
            v285 = MethodType.methodType();
            return;
            v276.findStatic();
            v293 = new Class[3];
            v293[0] = Object.class;
            v293[1] = Long.TYPE;
            v293[2] = Long.TYPE;
            v302 = MethodType.methodType();
            v304 = new Object[3];
            v304[0] = v276;
            v304[1] = "\u00d9";
            v304[2] = v302;
            v538 = InternalUtil.invokeMethodHandle();
            v538 = InternalUtil.spreadOf();
            v310 = NewGlobalRef(v538);
            v538 = sub_46EF4360ED20(a1, 33766, v310);
        }
        v119 = new Object[3];
        v119[0] = self.P;
        v124 = Long.valueOf();
        v119[1] = v124;
        v125 = Long.valueOf();
        v119[2] = v125;
        v129 = InternalUtil.invokeSpread();
        ++LODWORD(v540[0]);
        if (((int)(NativeSupport.raw(33767, v538))) == 0) {
            v132 = Object.lookup();
            return;
            v134 = new Class[3];
            v134[0] = MethodHandles.Lookup.class;
            v134[1] = String.class;
            v134[2] = MethodType.class;
            v141 = MethodType.methodType();
            return;
            v544 = v132.findStatic();
            v149 = new Class[4];
            v149[0] = Object.class;
            v149[1] = Integer.TYPE;
            v149[2] = Long.TYPE;
            v149[3] = Long.TYPE;
            v162 = MethodType.methodType();
            v164 = new Object[3];
            v164[0] = v132;
            v164[1] = "\u00d9";
            v164[2] = v162;
            v538 = InternalUtil.invokeMethodHandle();
            v538 = InternalUtil.spreadOf();
            v168 = NewGlobalRef(v538);
            v538 = sub_46EF4360ED20(a1, 33767, v168);
        }
        v170 = new Object[4];
        v170[0] = self.P;
        v174 = Integer.valueOf();
        v170[1] = v174;
        v179 = Long.valueOf();
        v170[2] = v179;
        v180 = Long.valueOf();
        v170[3] = v180;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3b488ab0  (([Ljava/lang/Object;)V)
    // lift confidence: medium
     void R(Object[] arg0) {
            byte v8;
            long v11;

        if (arg0 == 0) {
            // goto LABEL_20;
        }
        if (arg0.length <= 0) {
            // goto LABEL_20;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_20:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_22;
        }
        v11 = arg0[0].longValue();
        if (self != 0) {
            self.o((v11 ^ iW.a) ^ 0x53AC4DC7433B);
            self.h = 0;
        } else {
            // label LABEL_22:
        }
    }

    // native EA: 0x46ef3b488e00  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void g(Object[] arg0) {
            byte v7;
            long v14;
            long v16;
            long v21;
            long v22;
            long v26;
            long v32;
            long v37;
            long v38;
            long v42;
            long v47;
            long v52;
            long v53;
            long v57;
            int v60;
            int v61;
            int v65;
            long v77;
            long v81;
            long v92;
            long v96;
            long v98;
            long v100;
            long v102;
            long v110;
            long v116;
            long v118;
            long v123;
            long v129;
            long v131;
            long v135;
            byte v138;
            long v142;
            long v145;
            long v146;
            long v148;
            long v150;
            long v151;
            long v154;
            long v158;
            long v160;
            long v164;
            long v169;
            long v171;
            long v174;
            long v176;
            long v182;
            long v184;
            long v185;
            long v191;
            long v192;
            long v196;
            long v198;
            long v200;
            long v202;
            long v209;
            long v214;
            long v220;
            long v223;
            long v225;
            long v231;
            long v233;
            long v239;
            long v240;
            long v244;
            int v252;
            long v267;
            long v269;
            long v276;
            long v281;
            long v287;
            long v290;
            long v292;
            long v298;
            long v301;
            long v303;
            long v309;
            long v314;
            long v317;
            long v325;
            long v327;
            long v333;
            long v337;
            long v339;
            long v345;
            long v350;
            long v353;
            long v361;
            long v363;
            long v369;
            long v370;
            long v371;
            long v373;
            long v383;
            long v385;
            long v386;
            long v392;
            long v393;
            long v397;
            long v399;
            long v405;
            long v406;
            long v411;
            long v416;
            long v417;
            long v421;
            long v423;
            long v425;
            long v432;
            long v437;
            long v446;
            long v448;
            long v454;
            long v456;
            long v459;
            long v461;
            long v468;
            long v470;
            long v474;
            long v480;
            long v483;
            long v485;
            long v491;
            long v493;
            long v496;
            long v497;
            long v503;
            long v504;
            long v508;
            long v510;
            long v511;
            long v514;
            long v517;
            long v521;
            long v523;
            long v529;
            long v530;
            long v535;
            long v537;
            long v540;
            long v542;
            long v548;
            long v549;
            long v552;
            long v554;
            long v557;
            long v562;
            long v563;
            long v567;
            long v568;
            long v571;
            long v573;
            long v580;
            long v585;
            long v594;
            long v596;
            long v602;
            long v605;
            long v606;
            long v609;
            long v611;
            long v618;
            long v619;
            long v624;
            long v625;
            long v626;
            long v630;
            long v637;
            long v638;
            long v640;
            long v654;
            long v655;
            long v656;
            long v657;
            long v658;

        v626.m256i_i64[0] = arg0;
        v626.m256i_i32[2] = 0;
        if (arg0 == 0) {
            // goto LABEL_585;
        }
        if (arg0.length <= 0) {
            // goto LABEL_586;
        }
        v626.m256i_i64[0] = arg0[0];
        if (Long.class == 0) {
            // goto LABEL_588;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_269:
            // label LABEL_270:
            // goto LABEL_586;
        }
        if (Long.class == 0) {
            // goto LABEL_588;
        }
        if (self.longValue == 0) {
            // goto LABEL_588;
        }
        if (v626.m256i_i64[0] == 0) {
            // goto LABEL_585;
        }
        v626.m256i_i64[0] = v626.m256i_i64[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_588;
        }
        if (iW.class == 0) {
            // goto LABEL_588;
        }
        if (iW.a == 0) {
            // goto LABEL_588;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_588;
        }
        v14 = iW.a ^ v626.m256i_i64[0];
        v626.m256i_i64[1] = 0x3C94653030F1;
        v626.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(33675, v624))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_588;
            }
            if (lookup == 0) {
                // goto LABEL_588;
            }
            v267 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_588;
            }
            // goto LABEL_588;
            if (Class.class == 0) {
                // goto LABEL_588;
            }
            v269 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_588;
            }
            v269[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_588;
            }
            v269[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_588;
            }
            v269[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_588;
            }
            v276 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_588;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_588;
            }
            if (self.findStatic == 0) {
                // goto LABEL_588;
            }
            v637 = v267.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_588;
            }
            // goto LABEL_588;
            if (Class.class == 0) {
                // goto LABEL_588;
            }
            v281 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_588;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_588;
            }
            v287 = GetStaticObjectField(Long.class);
            v281[0] = v287;
            v281[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_588;
            }
            v290 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_588;
            }
            if (Object.class == 0) {
                // goto LABEL_588;
            }
            v292 = new Object[3];
            v292[0] = v267;
            v292[1] = "U";
            v292[2] = v290;
            if (InternalUtil.class == 0) {
                // goto LABEL_588;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_588;
            }
            v624 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_588;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_588;
            }
            v624 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_588;
            }
            v298 = NewGlobalRef(v624);
            v624 = sub_46EF4360ED20(a1, 33675, v298);
        }
        if (Object.class == 0) {
            // goto LABEL_588;
        }
        v16 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_588;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_588;
        }
        v21 = Long.valueOf();
        v16[0] = v21;
        if (NativeSupport.hasException()) {
            // goto LABEL_588;
        }
        v22 = Long.valueOf();
        v16[1] = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_588;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_588;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_588;
        }
        v26 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_588;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_588;
        }
        v626.m256i_i64[0] = self;
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_588;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_588;
            }
        }
        if (iW.class == 0) {
            // goto LABEL_588;
        }
        if (self.h == 0) {
            // goto LABEL_588;
        }
        v626.m256i_i64[0] = v626.m256i_i64[0].h;
        if (NativeSupport.hasException()) {
            // goto LABEL_588;
        }
        if (v26 != 0) {
            if (v626.m256i_i64[0] == 0) {
                // goto LABEL_588;
            }
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_588;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_588;
                }
            }
            if (iW.class == 0) {
                // goto LABEL_588;
            }
            if (self.b == 0) {
                // goto LABEL_588;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_588;
            }
            if (Map.class == 0) {
                // goto LABEL_588;
            }
            if (self.keySet == 0) {
                // goto LABEL_588;
            }
            if (self.b == 0) {
                // goto LABEL_331;
            }
            v625 = self.b.keySet();
            if (NativeSupport.hasException()) {
                // goto LABEL_588;
            }
            v626.m256i_i64[0] = v626.m256i_i64[0];
            v626.m256i_i64[1] = 0xB46B3A97EC0D7E38;
            v626.m256i_i64[2] = v14;
            if (((int)(NativeSupport.raw(33678, v624))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_588;
                }
                if (lookup == 0) {
                    // goto LABEL_588;
                }
                v337 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_588;
                }
                // goto LABEL_588;
                if (Class.class == 0) {
                    // goto LABEL_588;
                }
                v339 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_588;
                }
                v339[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_588;
                }
                v339[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_588;
                }
                v339[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_588;
                }
                v345 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_588;
                }
                // goto LABEL_588;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_588;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_588;
                }
                v337.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_588;
                }
                // goto LABEL_588;
                if (Class.class == 0) {
                    // goto LABEL_588;
                }
                v350 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_588;
                }
                v353 = env;
                NativeSupport.raw(a1, v350, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_588;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_588;
                }
                v350[1] = Long.TYPE;
                v350[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_588;
                }
                v361 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_588;
                }
                if (Object.class == 0) {
                    // goto LABEL_588;
                }
                v363 = new Object[3];
                v363[0] = v337;
                v363[1] = "\u00d9";
                v363[2] = v361;
                if (InternalUtil.class == 0) {
                    // goto LABEL_588;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_588;
                }
                v624 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_588;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_588;
                }
                v624 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_588;
                }
                v369 = NewGlobalRef(v624);
                v624 = sub_46EF4360ED20(a1, 33678, v369);
            }
            if (Object.class == 0) {
                // goto LABEL_588;
            }
            v32 = new Object[3];
            v32[0] = v626.m256i_i64[0];
            if (Long.class == 0) {
                // goto LABEL_588;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_588;
            }
            v37 = Long.valueOf();
            v32[1] = v37;
            if (NativeSupport.hasException()) {
                // goto LABEL_588;
            }
            v38 = Long.valueOf();
            v32[2] = v38;
            if (NativeSupport.hasException()) {
                // goto LABEL_588;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_588;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_588;
            }
            v42 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_588;
            }
            v626.m256i_i64[0] = v42;
            if (NativeSupport.hasException()) {
                // goto LABEL_588;
            }
            if (Set.class == 0) {
                // goto LABEL_588;
            }
            if (self.retainAll == 0) {
                // goto LABEL_588;
            }
            if (v625 == 0) {
                // goto LABEL_331;
            }
            v625 = v625.retainAll(v626);
            if (NativeSupport.hasException()) {
                // goto LABEL_588;
            }
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_588;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_588;
                }
            }
            if (iW.class == 0) {
                // goto LABEL_588;
            }
            if (self.O == 0) {
                // goto LABEL_588;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_588;
            }
            if (List.class == 0) {
                // goto LABEL_588;
            }
            if (self.clear == 0) {
                // goto LABEL_588;
            }
            if (self.O == 0) {
                // label LABEL_331:
                if (NullPointerException.class == 0) {
                    // goto LABEL_588;
                }
                // label LABEL_587:
                // goto LABEL_588;
            }
            self.O.clear();
            if (NativeSupport.hasException()) {
                // goto LABEL_588;
            }
        }
        v626.m256i_i64[0] = 0xB46B3A97EC0D7E38;
        v626.m256i_i64[1] = v14;
        if (((int)(NativeSupport.raw(33679, v624))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_588;
            }
            if (lookup == 0) {
                // goto LABEL_588;
            }
            v301 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_588;
            }
            // goto LABEL_588;
            if (Class.class == 0) {
                // goto LABEL_588;
            }
            v303 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_588;
            }
            v303[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_588;
            }
            v303[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_588;
            }
            v303[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_588;
            }
            v309 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_588;
            }
            // goto LABEL_588;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_588;
            }
            if (self.findStatic == 0) {
                // goto LABEL_588;
            }
            v301.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_588;
            }
            // goto LABEL_588;
            if (Class.class == 0) {
                // goto LABEL_588;
            }
            v314 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_588;
            }
            v317 = env;
            NativeSupport.raw(a1, v314, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_588;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_588;
            }
            v314[1] = Long.TYPE;
            v314[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_588;
            }
            v325 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_588;
            }
            if (Object.class == 0) {
                // goto LABEL_588;
            }
            v327 = new Object[3];
            v327[0] = v301;
            v327[1] = "\u00d9";
            v327[2] = v325;
            if (InternalUtil.class == 0) {
                // goto LABEL_588;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_588;
            }
            v624 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_588;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_588;
            }
            v624 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_588;
            }
            v333 = NewGlobalRef(v624);
            v624 = sub_46EF4360ED20(a1, 33679, v333);
        }
        if (Object.class == 0) {
            // goto LABEL_588;
        }
        v47 = new Object[3];
        v47[0] = v626.m256i_i64[0];
        if (Long.class == 0) {
            // goto LABEL_588;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_588;
        }
        v52 = Long.valueOf();
        v47[1] = v52;
        if (NativeSupport.hasException()) {
            // goto LABEL_588;
        }
        v53 = Long.valueOf();
        v47[2] = v53;
        if (NativeSupport.hasException()) {
            // goto LABEL_588;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_588;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_588;
        }
        v57 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_588;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_588;
        }
        if (List.class == 0) {
            // goto LABEL_588;
        }
        if (self.iterator == 0) {
            // goto LABEL_588;
        }
        if (v57 == 0) {
            // goto LABEL_585;
        }
        v625 = v57.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_588;
        }
        if (Iterator.class == 0) {
            // goto LABEL_588;
        }
        v658 = v14 ^ 0x733CD598885B;
        v657 = v14 ^ 0x1A17254A2722;
        v656 = v14 ^ 0x3C94653030F1;
        v60 = -(v14 != 0);
        if (v14 < 0) {
        }
        v640 = 1;
        v61 = -(v14 != 1);
        if (v14 >= 2) {
        }
        while (2) {
            if (self.hasNext == 0) {
                break;
            }
            if (v625 == 0) {
                // goto LABEL_585;
            }
            v625 = (int)(v625.hasNext());
            if (NativeSupport.hasException()) {
                break;
            }
            if (((int)v625) == 0) {
                // label LABEL_365:
                v626.m256i_i64[0] = v657;
                v626.m256i_i32[2] = 1;
                if (Object.class == 0) {
                    break;
                }
                v626.m256i_i64[1] = new Object[v626.m256i_u32[2]];
                if (v626.m256i_i64[1] == 0) {
                    break;
                }
                *(v626.m256i_u64[1]) = *v626.m256i_i8;
                v626.m256i_i64[0] = v626.m256i_i64[2];
                *(v626.m256i_u64[2]) = *(v626.m256i_u64[1]);
                v626.m256i_i64[1] = v626.m256i_i64[3];
                if (Long.class == 0) {
                    break;
                }
                if (Long.valueOf == 0) {
                    break;
                }
                v626.m256i_i64[2] = Long.valueOf(v626.m256i_u64[2]);
                if (NativeSupport.hasException()) {
                    break;
                }
                v626.m256i_i32[6] = 0;
                v626.m256i_i64[2] = v626.m256i_i64[3];
                v626.m256i_i64[3] = v626.m256i_i64[2];
                v626.m256i_i64[1][0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    break;
                }
                if (iW.class == 0) {
                    break;
                }
                if (self.F == 0) {
                    break;
                }
                self.F(v626);
                if (NativeSupport.hasException()) {
                    break;
                }
                // label LABEL_410:
                // goto LABEL_634;
                v456 = env;
                if (NullPointerException.class == 0) {
                    v371 = NativeSupport.raw(a1);
                    v459 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_591;
                    }
                    if ((NativeSupport.raw(a1, v371, Pl.class)) == 0) {
                        // goto LABEL_592;
                    }
                    // goto LABEL_509;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_634:
                // label LABEL_379:
                if (self.K == 0) {
                    break;
                }
                v626.m256i_i64[0] = 0xB46B3A97EC0D7E38;
                v626.m256i_i64[1] = v14;
                if (((int)(NativeSupport.raw(33685, v624))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_418;
                    }
                    if (lookup == 0) {
                        // goto LABEL_418;
                    }
                    v405 = Object.lookup();
                    // goto LABEL_418;
                    v385 = env;
                    if (Class.class == 0) {
                        // goto LABEL_506;
                    }
                    v461 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v385 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_506;
                    }
                    NativeSupport.raw(a1, v461, 0, MethodHandles.Lookup.class);
                    v385 = env;
                    if (String.class == 0) {
                        // goto LABEL_506;
                    }
                    NativeSupport.raw(a1, v461, 1, String.class);
                    v385 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_506;
                    }
                    NativeSupport.raw(a1, v461, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_418;
                    }
                    v468 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_418;
                    }
                    // goto LABEL_418;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_418;
                    }
                    v470 = env;
                    if (self.findStatic == 0) {
                        v406 = NativeSupport.raw(a1);
                        // goto LABEL_507;
                    }
                    v618 = NativeSupport.raw(a1, aBxes);
                    v638 = v405.findStatic();
                    // goto LABEL_418;
                    v385 = env;
                    if (Class.class == 0) {
                        // goto LABEL_506;
                    }
                    v474 = NativeSupport.raw(a1, 3, Class.class, 0, v618, v468);
                    v385 = env;
                    if (Object.class == 0) {
                        // goto LABEL_506;
                    }
                    NativeSupport.raw(a1, v474, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_418;
                    }
                    v399 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_628;
                    }
                    v480 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v474[1] = v480;
                    v474[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_418;
                    }
                    v483 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_418;
                    }
                    v385 = env;
                    if (Object.class == 0) {
                        // label LABEL_506:
                        v406 = NativeSupport.raw(a1);
                        // goto LABEL_507;
                    }
                    v485 = NativeSupport.raw(a1, 3, Object.class, 0, v474);
                    v485[0] = v405;
                    v485[1] = "\u00d9";
                    v485[2] = v483;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_418;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_418;
                    }
                    v624 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_418;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_418;
                    }
                    v624 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_418;
                    }
                    v491 = NewGlobalRef(v624);
                    v624 = sub_46EF4360ED20(a1, 33685, v491);
                }
                v385 = env;
                v386 = NativeSupport.raw(a1, 3, Object.class, 0);
                v386[0] = v626.m256i_i64[0];
                if (Long.class == 0) {
                    // goto LABEL_418;
                }
                if (Long.class == 0) {
                    // goto LABEL_418;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_418;
                }
                v392 = Long.valueOf();
                v386[1] = v392;
                if (NativeSupport.hasException()) {
                    // goto LABEL_418;
                }
                v393 = Long.valueOf();
                v386[2] = v393;
                if (NativeSupport.hasException()) {
                    // goto LABEL_418;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_418;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_418;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_418;
                }
                v397 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_418;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_418;
                }
                v626.m256i_i64[0] = self;
                if (self == 0) {
                    v399 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_628;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // label LABEL_418:
                        v406 = NativeSupport.exceptionOccurred();
                        // label LABEL_507:
                        v493 = env;
                        if (Pl.class == 0) {
                            NativeSupport.raw(a1);
                            // goto LABEL_524;
                        }
                        if ((NativeSupport.raw(a1, v406, Pl.class)) == 0) {
                            if ((v406 instanceof Pl) == 0) {
                                // goto LABEL_441;
                            }
                            // goto LABEL_572;
                        }
                        // label LABEL_509:
                        v626.m256i_i64[0] = 0xB474AEBD5BB5A9A5;
                        v626.m256i_i64[1] = v14;
                        if (((int)(NativeSupport.raw(33686, v624))) != 0) {
                            // goto LABEL_510;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_569;
                        }
                        if (lookup == 0) {
                            // goto LABEL_569;
                        }
                        v510 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_528;
                        }
                        // goto LABEL_569;
                        v496 = env;
                        if (Class.class == 0) {
                            // goto LABEL_560;
                        }
                        v514 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v496 = env;
                        // label LABEL_560:
                        v549 = NativeSupport.raw(a1);
                        // goto LABEL_570;
                        NativeSupport.raw(a1, v514, 2, v517);
                        if (methodType == 0) {
                            // goto LABEL_569;
                        }
                        v521 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_528;
                        }
                        // goto LABEL_569;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_528;
                        }
                        v523 = env;
                        if (self.findStatic == 0) {
                            v511 = NativeSupport.raw(a1);
                            // goto LABEL_529;
                        }
                        v619 = NativeSupport.raw(a1, aBxes);
                        v510.findStatic();
                        if (NativeSupport.hasException()) {
                            // label LABEL_528:
                            v511 = NativeSupport.exceptionOccurred();
                            // goto LABEL_529;
                        }
                        v529 = env;
                        v530 = NativeSupport.raw(a1, 3, Class.class, 0, v619, v521);
                        v529 = env;
                        NativeSupport.raw(a1, v530, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_559;
                        }
                        v535 = env;
                        if (Long.TYPE == 0) {
                            v548 = NativeSupport.raw(a1);
                            // goto LABEL_625;
                        }
                        v537 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v530[1] = v537;
                        v530[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_559;
                        }
                        v540 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_559;
                        }
                        v529 = env;
                        v542 = NativeSupport.raw(a1, 3, Object.class, 0, v530);
                        v542[0] = v510;
                        v542[1] = "U";
                        v542[2] = v540;
                        v624 = InternalUtil.invokeMethodHandle();
                        v624 = InternalUtil.spreadOf();
                        v605 = NewGlobalRef(v624);
                        v624 = sub_46EF4360ED20(a1, 33686, v605);
                        // label LABEL_510:
                        v496 = env;
                        v497 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v497[0] = v406;
                        v503 = Long.valueOf();
                        v497[1] = v503;
                        v504 = Long.valueOf();
                        v497[2] = v504;
                        v508 = InternalUtil.invokeSpread();
                        if (v508 != 0) {
                            Throw();
                        } else {
                            v554 = env;
                            if (NullPointerException.class == 0) {
                                v549 = NativeSupport.raw(a1);
                                // label LABEL_570:
                                v459 = env;
                                if ((NativeSupport.raw(a1, v549, Pl.class)) != 0) {
                                    // label LABEL_572:
                                    // goto LABEL_573;
                                }
                                // label LABEL_592:
                                v568 = env;
                                // goto LABEL_593;
                                // label LABEL_591:
                                NativeSupport.raw(a1);
                                // goto LABEL_592;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // label LABEL_569:
                        v549 = NativeSupport.exceptionOccurred();
                        // goto LABEL_570;
                        // goto LABEL_560;
                        // label LABEL_559:
                        v548 = NativeSupport.exceptionOccurred();
                        // label LABEL_625:
                        if ((v548 instanceof Pl) == 0) {
                            Throw(v548);
                            break;
                        }
                        // label LABEL_573:
                        v626.m256i_i64[0] = 0xB474AEBD5BB5A9A5;
                        v626.m256i_i64[1] = v14;
                        if (((int)(NativeSupport.raw(33687, v624))) == 0) {
                            if (Object.class == 0) {
                                break;
                            }
                            if (lookup == 0) {
                                break;
                            }
                            v571 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                break;
                            }
                            break;
                            if (Class.class == 0) {
                                break;
                            }
                            v573 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                break;
                            }
                            v573[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                break;
                            }
                            v573[1] = String.class;
                            if (MethodType.class == 0) {
                                break;
                            }
                            v573[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                break;
                            }
                            v580 = MethodType.methodType();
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
                            v571.findStatic();
                            if (NativeSupport.hasException()) {
                                break;
                            }
                            break;
                            if (Class.class == 0) {
                                break;
                            }
                            v585 = new Class[3];
                            if (Object.class == 0) {
                                break;
                            }
                            v585[0] = Object.class;
                            if (Long.class == 0) {
                                break;
                            }
                            if (Long.TYPE == 0) {
                                break;
                            }
                            v585[1] = Long.TYPE;
                            v585[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                break;
                            }
                            v594 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                break;
                            }
                            if (Object.class == 0) {
                                break;
                            }
                            v596 = new Object[3];
                            v596[0] = v571;
                            v596[1] = "U";
                            v596[2] = v594;
                            if (InternalUtil.class == 0) {
                                break;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                break;
                            }
                            v624 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                break;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                break;
                            }
                            v624 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                break;
                            }
                            v602 = NewGlobalRef(v624);
                            v624 = sub_46EF4360ED20(a1, 33687, v602);
                        }
                        if (Object.class == 0) {
                            break;
                        }
                        v557 = new Object[3];
                        v557[0] = v548;
                        if (Long.class == 0) {
                            break;
                        }
                        if (Long.valueOf == 0) {
                            break;
                        }
                        v562 = Long.valueOf();
                        v557[1] = v562;
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        v563 = Long.valueOf();
                        v557[2] = v563;
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (InternalUtil.class == 0) {
                            break;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            break;
                        }
                        v567 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (v567 != 0) {
                            v568 = env;
                            // label LABEL_593:
                            NativeSupport.raw(a1);
                            break;
                        }
                        // goto LABEL_585;
                        v548 = NativeSupport.raw(a1);
                        // goto LABEL_625;
                        v371 = NativeSupport.exceptionOccurred();
                        // label LABEL_524:
                        // goto LABEL_441;
                    }
                }
                if (iW.class == 0) {
                    // goto LABEL_418;
                }
                if (self.K == 0) {
                    // goto LABEL_418;
                }
                v626.m256i_i64[0] = v626.m256i_i64[0].K;
                if (NativeSupport.hasException()) {
                    // goto LABEL_418;
                }
                if (List.class == 0) {
                    // goto LABEL_418;
                }
                if (self.contains == 0) {
                    // goto LABEL_418;
                }
                if (v567 != 0) {
                    v625 = v567.contains(v626);
                    if (((int)v625) != 0) {
                        break;
                    }
                    v626.m256i_i64[0] = v656;
                    if (iW.class == 0) {
                        // goto LABEL_528;
                    }
                    if (self.o == 0) {
                        // goto LABEL_528;
                    }
                    self.o(v626);
                    break;
                    // goto LABEL_528;
                    v552 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_528;
                    v511 = NativeSupport.raw(a1);
                    // label LABEL_529:
                    v373 = env;
                    if ((NativeSupport.raw(a1, v511, Pl.class)) == 0) {
                        // goto LABEL_441;
                    }
                    // goto LABEL_572;
                    // goto LABEL_440;
                    // goto LABEL_418;
                }
                v399 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_418;
                // label LABEL_628:
                v406 = NativeSupport.raw(a1);
                // goto LABEL_507;
                // goto LABEL_506;
                v371 = NativeSupport.exceptionOccurred();
                v373 = env;
                if (Pl.class == 0) {
                    // label LABEL_440:
                    NativeSupport.raw(a1);
                    // label LABEL_441:
                    Throw(v371);
                    break;
                }
                if ((NativeSupport.raw(a1, v371, Pl.class)) == 0) {
                    // goto LABEL_441;
                }
                // goto LABEL_509;
                // label LABEL_585:
                // label LABEL_586:
                if (NullPointerException.class == 0) {
                    break;
                }
                // goto LABEL_587;
            }
            if (self.next == 0) {
                break;
            }
            if (v625 == 0) {
                // goto LABEL_585;
            }
            v625 = v625.next();
            if (NativeSupport.hasException()) {
                break;
            }
            if (RV.class == 0) {
                break;
            }
            if ((v625 instanceof RV) == 0) {
                // goto LABEL_270;
            }
            v626.m256i_i64[1] = v14;
            v626.m256i_i64[0] = (int)v640;
            if (((int)v640) >= 0) {
                // goto LABEL_379;
            }
            while (1) {
                v626.m256i_i64[0] = self;
                if (self == 0) {
                    if (NullPointerException.class == 0) {
                        // goto LABEL_588;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_588;
                    }
                }
                if (iW.class == 0) {
                    // goto LABEL_588;
                }
                if (self.b == 0) {
                    // goto LABEL_588;
                }
                v626.m256i_i64[0] = v626.m256i_i64[0].b;
                if (NativeSupport.hasException()) {
                    // goto LABEL_588;
                }
                v626.m256i_i64[1] = v625;
                v626.m256i_i64[2] = self;
                if (((int)(NativeSupport.raw(33680, v624))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_588;
                    }
                    if (lookup == 0) {
                        // goto LABEL_588;
                    }
                    v77 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_588;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_588;
                    }
                    if (Class.class == 0) {
                        // goto LABEL_588;
                    }
                    v81 = new Class[1];
                    v81[0] = Object.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_588;
                    }
                    if (MethodType.methodType == 0) {
                        // goto LABEL_588;
                    }
                    v655 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_588;
                    }
                    if (iW.class == 0) {
                        // goto LABEL_588;
                    }
                    if (MethodHandleNatives.class == 0) {
                        // goto LABEL_588;
                    }
                    if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                        // goto LABEL_588;
                    }
                    // goto LABEL_588;
                    if (Class.class == 0) {
                        // goto LABEL_588;
                    }
                    v92 = new Class[1];
                    if (RV.class == 0) {
                        // goto LABEL_588;
                    }
                    v92[0] = RV.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_588;
                    }
                    v606 = (int)(((int)(v92 >>> 32)) >>> 32);
                    v96 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_588;
                    }
                    v606 = 5;
                    v654 = MethodHandleNatives.linkMethodHandleConstant();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_588;
                    }
                    if (Class.class == 0) {
                        // goto LABEL_588;
                    }
                    v98 = new Class[1];
                    v98[0] = RV.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_588;
                    }
                    v100 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_588;
                    }
                    // goto LABEL_588;
                    if (Class.class == 0) {
                        // goto LABEL_588;
                    }
                    v102 = new Class[6];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_588;
                    }
                    v102[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_588;
                    }
                    v102[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_588;
                    }
                    v102[2] = MethodType.class;
                    v102[3] = MethodType.class;
                    if (MethodHandle.class == 0) {
                        // goto LABEL_588;
                    }
                    v102[4] = MethodHandle.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_588;
                    }
                    v102[5] = MethodType.class;
                    v110 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_588;
                    }
                    // goto LABEL_588;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_588;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_588;
                    }
                    v77.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_588;
                    }
                    // goto LABEL_588;
                    if (Class.class == 0) {
                        // goto LABEL_588;
                    }
                    v116 = new Class[1];
                    v116[0] = iW.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_588;
                    }
                    v118 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_588;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_588;
                    }
                    v123 = new Object[6];
                    v123[0] = v77;
                    v123[1] = "apply";
                    v123[2] = v118;
                    v123[3] = v655;
                    v123[4] = v654;
                    v123[5] = v100;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_588;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_588;
                    }
                    v624 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_588;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_588;
                    }
                    v624 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_588;
                    }
                    v129 = NewGlobalRef(v624);
                    v624 = sub_46EF4360ED20(a1, 33680, v129);
                }
                if (Object.class == 0) {
                    // goto LABEL_588;
                }
                v131 = new Object[1];
                v131[0] = v626.m256i_i64[2];
                if (InternalUtil.class == 0) {
                    // goto LABEL_588;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_588;
                }
                v135 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_588;
                }
                v626.m256i_i64[2] = v135;
                if (NativeSupport.hasException()) {
                    // goto LABEL_588;
                }
                if (Map.class == 0) {
                    // goto LABEL_588;
                }
                if (self.computeIfAbsent == 0) {
                    // goto LABEL_588;
                }
                if (v626.m256i_i64[0] == 0) {
                    // goto LABEL_585;
                }
                v626.m256i_i64[0] = v626.m256i_i64[0].computeIfAbsent(v626.m256i_u64[1]);
                if (NativeSupport.hasException()) {
                    // goto LABEL_588;
                }
                if (Integer.class == 0) {
                    // goto LABEL_588;
                }
                v138 = v626.m256i_i64[0] instanceof Integer;
                if (v138 == 0) {
                    // goto LABEL_269;
                }
                if (Integer.class == 0) {
                    // goto LABEL_588;
                }
                if (self.intValue == 0) {
                    // goto LABEL_588;
                }
                if (v626.m256i_i64[0] == 0) {
                    // goto LABEL_585;
                }
                v626.m256i_i32[0] = v626.m256i_i64[0].intValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_588;
                }
                if (v26 == 0) {
                    // goto LABEL_410;
                }
                if (self == 0) {
                    v142 = env;
                    if (NullPointerException.class == 0) {
                        v370 = NativeSupport.raw(a1);
                        // goto LABEL_362;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_425;
                    }
                }
                if (iW.class == 0) {
                    // goto LABEL_361;
                }
                if (self.O == 0) {
                    // goto LABEL_361;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_425;
                }
                v145 = env;
                if (CEn.class == 0) {
                    // label LABEL_408:
                    v370 = NativeSupport.raw(a1);
                    // goto LABEL_362;
                }
                v146 = NativeSupport.raw(a1, CEn.class);
                v626.m256i_i64[0] = v146;
                if (v146 == 0) {
                    // goto LABEL_361;
                }
                v626.m256i_i64[1] = v146;
                v626.m256i_i64[2] = v658;
                v626.m256i_i32[6] = v626.m256i_i32[0];
                if (((int)(NativeSupport.raw(33681, v624))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_425;
                    }
                    if (lookup == 0) {
                        // goto LABEL_425;
                    }
                    v148 = Object.lookup();
                    // goto LABEL_425;
                    v150 = env;
                    if (Class.class == 0) {
                        // goto LABEL_376;
                    }
                    v151 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v150 = env;
                    // label LABEL_376:
                    v383 = NativeSupport.raw(a1);
                    // goto LABEL_426;
                    NativeSupport.raw(a1, v151, 2, v154);
                    if (methodType == 0) {
                        // goto LABEL_425;
                    }
                    v158 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_425;
                    }
                    // goto LABEL_425;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_425;
                    }
                    v160 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_471;
                    }
                    v609 = NativeSupport.raw(a1, aBxes);
                    v148.findStatic();
                    // goto LABEL_425;
                    v150 = env;
                    if (Class.class == 0) {
                        // goto LABEL_376;
                    }
                    v164 = NativeSupport.raw(a1, 3, Class.class, 0, v609, v158);
                    v150 = env;
                    if (Object.class == 0) {
                        // goto LABEL_376;
                    }
                    NativeSupport.raw(a1, v164, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_425;
                    }
                    v169 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_470;
                    }
                    v171 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v164[1] = v171;
                    v164[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_425;
                    }
                    v174 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_425;
                    }
                    v150 = env;
                    if (Object.class == 0) {
                        // goto LABEL_376;
                    }
                    v176 = NativeSupport.raw(a1, 3, Object.class, 0, v164);
                    v176[0] = v148;
                    v176[1] = "\u00d9";
                    v176[2] = v174;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_425;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_425;
                    }
                    v624 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_425;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_425;
                    }
                    v624 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_425;
                    }
                    v182 = NewGlobalRef(v624);
                    v624 = sub_46EF4360ED20(a1, 33681, v182);
                }
                v184 = env;
                if (Object.class == 0) {
                    // goto LABEL_419;
                }
                v185 = NativeSupport.raw(a1, 3, Object.class, 0);
                v185[0] = v625;
                if (Long.class == 0) {
                    // goto LABEL_361;
                }
                if (Long.class == 0) {
                    // goto LABEL_361;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_361;
                }
                v191 = Long.valueOf();
                v185[1] = v191;
                if (NativeSupport.hasException()) {
                    // goto LABEL_425;
                }
                v192 = Long.valueOf();
                v185[2] = v192;
                if (NativeSupport.hasException()) {
                    // goto LABEL_425;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_361;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_361;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_361;
                }
                v196 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_425;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_425;
                }
                v145 = env;
                if (mt.class == 0) {
                    // goto LABEL_408;
                }
                v198 = NativeSupport.raw(a1, mt.class);
                if (v198 == 0) {
                    // label LABEL_361:
                    v370 = NativeSupport.exceptionOccurred();
                    // label LABEL_362:
                    v373 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_440;
                    }
                    if ((NativeSupport.raw(a1, v370, Pl.class)) == 0) {
                        // goto LABEL_441;
                    }
                    // label LABEL_428:
                    v626.m256i_i64[0] = 0xB474AEBD5BB5A9A5;
                    v626.m256i_i64[1] = v14;
                    if (((int)(NativeSupport.raw(33684, v624))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_588;
                        }
                        if (lookup == 0) {
                            // goto LABEL_588;
                        }
                        v423 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_588;
                        }
                        // goto LABEL_588;
                        if (Class.class == 0) {
                            // goto LABEL_588;
                        }
                        v425 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_588;
                        }
                        v425[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_588;
                        }
                        v425[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_588;
                        }
                        v425[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_588;
                        }
                        v432 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_588;
                        }
                        // goto LABEL_588;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_588;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_588;
                        }
                        v423.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_588;
                        }
                        // goto LABEL_588;
                        if (Class.class == 0) {
                            // goto LABEL_588;
                        }
                        v437 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_588;
                        }
                        v437[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_588;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_588;
                        }
                        v437[1] = Long.TYPE;
                        v437[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_588;
                        }
                        v446 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_588;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_588;
                        }
                        v448 = new Object[3];
                        v448[0] = v423;
                        v448[1] = "U";
                        v448[2] = v446;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_588;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_588;
                        }
                        v624 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_588;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_588;
                        }
                        v624 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_588;
                        }
                        v454 = NewGlobalRef(v624);
                        v624 = sub_46EF4360ED20(a1, 33684, v454);
                    }
                    v411 = new Object[3];
                    v411[0] = v370;
                    v416 = Long.valueOf();
                    v411[1] = v416;
                    v417 = Long.valueOf();
                    v411[2] = v417;
                    v421 = InternalUtil.invokeSpread();
                    if (v421 == 0) {
                        // goto LABEL_585;
                    }
                    Throw();
                    // goto LABEL_588;
                }
                if (((int)(NativeSupport.raw(33682, v624))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_425;
                    }
                    if (lookup == 0) {
                        // goto LABEL_425;
                    }
                    v200 = Object.lookup();
                    // goto LABEL_425;
                    v150 = env;
                    if (Class.class == 0) {
                        // goto LABEL_376;
                    }
                    v202 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v150 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_376;
                    }
                    NativeSupport.raw(a1, v202, 0, MethodHandles.Lookup.class);
                    v150 = env;
                    if (String.class == 0) {
                        // goto LABEL_376;
                    }
                    NativeSupport.raw(a1, v202, 1, String.class);
                    v150 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_376;
                    }
                    NativeSupport.raw(a1, v202, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_425;
                    }
                    v209 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_425;
                    }
                    // goto LABEL_425;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_425;
                    }
                    v160 = env;
                    if (self.findStatic == 0) {
                        // label LABEL_471:
                        v383 = NativeSupport.raw(a1);
                        // goto LABEL_426;
                    }
                    v611 = NativeSupport.raw(a1, aBxes);
                    v200.findStatic();
                    // goto LABEL_425;
                    v150 = env;
                    if (Class.class == 0) {
                        // goto LABEL_376;
                    }
                    v214 = NativeSupport.raw(a1, 3, Class.class, 0, v611, v209);
                    v150 = env;
                    if (Object.class == 0) {
                        // goto LABEL_376;
                    }
                    NativeSupport.raw(a1, v214, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_425;
                    }
                    v169 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_470;
                    }
                    v220 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v214[1] = v220;
                    v214[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_425;
                    }
                    v223 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_425;
                    }
                    v150 = env;
                    if (Object.class == 0) {
                        // goto LABEL_376;
                    }
                    v225 = NativeSupport.raw(a1, 3, Object.class, 0, v214);
                    v225[0] = v200;
                    v225[1] = "\u00d9";
                    v225[2] = v223;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_425;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_425;
                    }
                    v624 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_425;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_425;
                    }
                    v624 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_425;
                    }
                    v231 = NewGlobalRef(v624);
                    v624 = sub_46EF4360ED20(a1, 33682, v231);
                }
                v184 = env;
                if (Object.class == 0) {
                    // label LABEL_419:
                    v370 = NativeSupport.raw(a1);
                    // goto LABEL_362;
                }
                v233 = NativeSupport.raw(a1, 3, Object.class, 0, v185);
                v233[0] = v625;
                if (Long.class == 0) {
                    // goto LABEL_361;
                }
                if (Long.class == 0) {
                    // goto LABEL_361;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_425;
                }
                v239 = Long.valueOf();
                v233[1] = v239;
                if (NativeSupport.hasException()) {
                    // goto LABEL_425;
                }
                v240 = Long.valueOf();
                v233[2] = v240;
                if (NativeSupport.hasException()) {
                    // goto LABEL_425;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_425;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_425;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_425;
                }
                v244 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_425;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_425;
                }
                if (mt.class == 0) {
                    // goto LABEL_425;
                }
                if (mt.class == 0) {
                    // goto LABEL_425;
                }
                if (self. >= init>) {
                    // goto LABEL_425;
                }
                if (v198 == 0) {
                    // goto LABEL_423;
                }
                super.<init>(v244);
                if (NativeSupport.hasException()) {
                    // goto LABEL_425;
                }
                v630 = 1;
                if (CEn.class == 0) {
                    // goto LABEL_425;
                }
                if (CEn.class == 0) {
                    // goto LABEL_425;
                }
                if (self. >= init>) {
                    // goto LABEL_425;
                }
                if (v626.m256i_i64[1] == 0) {
                    // goto LABEL_423;
                }
                super.<init>(v626.m256i_u64[2]);
                if (NativeSupport.hasException()) {
                    // goto LABEL_425;
                }
                if (List.class == 0) {
                    // goto LABEL_425;
                }
                if (self.add == 0) {
                    // goto LABEL_425;
                }
                if (v421 == 0) {
                    // label LABEL_423:
                    v169 = env;
                    if (NullPointerException.class != 0) {
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_425:
                        v383 = NativeSupport.exceptionOccurred();
                    } else {
                        // label LABEL_470:
                        v383 = NativeSupport.raw(a1);
                    }
                    // label LABEL_426:
                    v373 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_440;
                    }
                    if ((NativeSupport.raw(a1, v383, Pl.class)) == 0) {
                        // goto LABEL_441;
                    }
                    // goto LABEL_428;
                }
                v625 = v421.add(v626);
                if (NativeSupport.hasException()) {
                    // goto LABEL_425;
                }
                if (v26 != 0) {
                    break;
                }
                v626.m256i_i64[0] = 1;
                v625 = __PAIR64__((int)(v14 >>> 32), 1);
                if (v14 > 1) {
                    // goto LABEL_365;
                }
                v65 = 0 + 1;
                if (0 >= 0xFF) {
                }
            }
            v252 = 0 + 1;
            if ((0 + 1) >= 0x100) {
        }
            continue;
            break;
        }
        // label LABEL_588:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3b4905e0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void P(Object[] arg0) {
            byte v8;
            long v11;
            long v28;
            long v31;
            long v36;
            long v37;
            long v46;
            long v51;
            long v52;
            long v56;
            int v58;
            long v61;
            long v65;
            long v70;
            long v71;
            long v79;
            long v82;
            long v84;
            long v87;
            long v92;
            long v102;
            long v105;
            long v114;
            long v116;
            long v122;
            long v126;
            long v128;
            long v131;
            long v136;
            long v145;
            long v148;
            long v156;
            long v158;
            long v164;
            long v167;
            long v170;
            long v185;
            long v188;
            long v201;
            long v203;
            long v207;
            long v214;
            long v215;
            long v216;

        if (arg0 == 0) {
            // goto LABEL_20;
        }
        if (arg0.length <= 0) {
            // goto LABEL_20;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_20:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_23;
        }
        v11 = arg0[0].longValue();
        if (self == 0) {
        }
        if (arg0.length <= 1) {
            // goto LABEL_23;
        }
        if ((arg0[1] instanceof CharSequence) == 0) {
            // label LABEL_23:
            return;
        }
        v28 = v11 ^ iW.a;
        if (((int)(NativeSupport.raw(33688, v214))) == 0) {
            v82 = Object.lookup();
            return;
            v84 = new Class[3];
            v87 = env;
            NativeSupport.raw(a1, v84, 0, MethodHandles.Lookup.class);
            v84[1] = String.class;
            v84[2] = MethodType.class;
            v92 = MethodType.methodType();
            v215 = v82.findStatic();
            v102 = new Class[4];
            v102[0] = Object.class;
            v105 = env;
            NativeSupport.raw(a1, v102, 1, Object.class);
            v102[2] = Long.TYPE;
            v102[3] = Long.TYPE;
            v114 = MethodType.methodType();
            v116 = new Object[3];
            v116[0] = v82;
            v116[1] = "\u00d9";
            v116[2] = v114;
            v214 = InternalUtil.invokeMethodHandle();
            v214 = InternalUtil.spreadOf();
            v122 = NewGlobalRef(v214);
            v214 = sub_46EF4360ED20(a1, 33688, v122);
        }
        v31 = new Object[4];
        v31[0] = self.i;
        v31[1] = arg0[1];
        v36 = Long.valueOf();
        v31[2] = v36;
        v37 = Long.valueOf();
        v31[3] = v37;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(33689, v214))) == 0) {
            v126 = Object.lookup();
            return;
            v128 = new Class[3];
            v131 = env;
            NativeSupport.raw(a1, v128, 0, MethodHandles.Lookup.class);
            v128[1] = String.class;
            v128[2] = MethodType.class;
            v136 = MethodType.methodType();
            v126.findStatic();
            v145 = new Class[3];
            v148 = env;
            NativeSupport.raw(a1, v145, 0, Object.class);
            v145[1] = Long.TYPE;
            v145[2] = Long.TYPE;
            v156 = MethodType.methodType();
            v158 = new Object[3];
            v158[0] = v126;
            v158[1] = "\u00d9";
            v158[2] = v156;
            v214 = InternalUtil.invokeMethodHandle();
            v214 = InternalUtil.spreadOf();
            v164 = NewGlobalRef(v214);
            v214 = sub_46EF4360ED20(a1, 33689, v164);
        }
        v46 = new Object[3];
        v46[0] = self.P;
        v51 = Long.valueOf();
        v46[1] = v51;
        v52 = Long.valueOf();
        v46[2] = v52;
        v56 = InternalUtil.invokeSpread();
        v58 = v56.intValue();
        if (((int)(NativeSupport.raw(33690, v214))) == 0) {
            v216 = Object.lookup();
            return;
            v167 = new Class[3];
            v170 = env;
            NativeSupport.raw(a1, v167, 0, MethodHandles.Lookup.class);
            v167[1] = String.class;
            v167[2] = MethodType.class;
            v215 = MethodType.methodType();
            v216 = v216.findStatic();
            v185 = new Class[4];
            v188 = env;
            NativeSupport.raw(a1, v185, 0, Object.class);
            v185[1] = Integer.TYPE;
            v185[2] = Long.TYPE;
            v185[3] = Long.TYPE;
            v201 = MethodType.methodType();
            v203 = new Object[3];
            v203[0] = v216;
            v203[1] = "\u00d9";
            v203[2] = v201;
            v214 = InternalUtil.invokeMethodHandle();
            v214 = InternalUtil.spreadOf();
            v207 = NewGlobalRef(v214);
            v214 = sub_46EF4360ED20(a1, 33690, v207);
        }
        v61 = new Object[4];
        v61[0] = self.P;
        v65 = Integer.valueOf();
        v61[1] = v65;
        v70 = Long.valueOf();
        v61[2] = v70;
        v71 = Long.valueOf();
        v61[3] = v71;
        InternalUtil.invokeSpread();
        v79 = Long.valueOf(v28 ^ 0x344BF2070761);
        // [invalid target] v28 ^ 0x344BF2070761[0] = /*value unresolved*/ null;
        self.F(v28 ^ 0x344BF2070761);
        return;
        // goto LABEL_23;
    }

    // native EA: 0x46ef3b492a00  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void F(Object[] arg0) {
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
            long v46;
            long v50;
            long v55;
            long v56;
            long v62;
            int v70;
            int v85;
            long v99;
            int v101;
            long v109;
            int v124;
            long v126;
            long v128;
            long v130;
            long v132;
            long v140;
            long v146;
            long v150;
            long v156;
            long v158;
            long v162;
            long v164;
            long v166;
            long v173;
            long v181;
            long v191;
            long v193;
            long v197;
            long v199;
            long v204;
            long v205;
            long v215;
            long v217;
            long v224;
            long v229;
            long v235;
            long v238;
            long v240;
            long v246;
            long v249;
            long v251;
            long v258;
            long v263;
            long v266;
            long v274;
            long v276;
            long v282;
            long v285;
            long v287;
            long v293;
            long v301;
            long v314;
            long v316;
            long v322;
            long v323;
            long v325;
            long v328;
            long v329;
            long v331;
            long v332;
            long v333;
            long v338;
            long v340;
            long v347;
            long v355;
            long v368;
            long v370;
            long v376;
            long v378;
            long v382;
            long v387;
            long v388;
            long v396;
            long v398;
            long v399;
            long v406;
            long v408;
            long v414;
            long v415;
            long v420;
            long v422;
            long v425;
            long v427;
            long v433;
            byte v436;
            byte v437;
            long v438;
            long v442;
            long v444;
            long v445;
            long v452;
            long v454;
            long v460;
            long v461;
            long v466;
            long v468;
            long v471;
            long v473;
            long v479;
            long v480;
            long v482;
            long v488;
            long v489;
            long v493;
            long v494;
            long v498;
            long v500;
            long v501;
            long v504;
            long v508;
            long v510;
            long v516;
            long v517;
            long v522;
            long v524;
            long v527;
            long v529;
            long v535;
            long v536;
            long v538;
            long v544;
            long v545;
            long v549;
            long v551;
            long v552;
            long v556;
            long v558;
            long v559;
            long v566;
            long v568;
            long v574;
            long v575;
            long v580;
            long v582;
            long v585;
            long v587;
            long v593;
            long v594;
            long v596;
            long v597;
            long v603;
            long v604;
            long v608;
            long v610;
            long v612;
            long v613;
            long v617;
            long v619;
            long v626;
            long v631;
            long v640;
            long v642;
            long v648;
            long v650;
            long v655;
            long v656;
            long v660;
            long v661;
            long v664;
            long v666;
            long v672;
            long v673;
            long v677;
            long v679;
            long v682;
            long v687;
            long v688;
            long v690;
            long v697;
            long v699;
            long v707;
            long v708;
            long v709;
            long v710;
            long v713;
            long v715;
            long v717;
            long v731;
            long v732;

        v710 = 0;
        if (arg0 == 0) {
            // goto LABEL_627;
        }
        if (arg0.length <= 0) {
            // goto LABEL_628;
        }
        if (Long.class == 0) {
            // goto LABEL_630;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_224:
            // goto LABEL_628;
        }
        if (Long.class == 0) {
            // goto LABEL_630;
        }
        if (self.longValue == 0) {
            // goto LABEL_630;
        }
        if (arg0[0] == 0) {
            // goto LABEL_627;
        }
        v709 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_630;
        }
        if (iW.class == 0) {
            // goto LABEL_630;
        }
        if (iW.a == 0) {
            // goto LABEL_630;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_630;
        }
        v15 = iW.a ^ v709;
        if (((int)(NativeSupport.raw(33691, v707))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_630;
            }
            if (lookup == 0) {
                // goto LABEL_630;
            }
            v215 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_630;
            }
            // goto LABEL_630;
            if (Class.class == 0) {
                // goto LABEL_630;
            }
            v217 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_630;
            }
            v217[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_630;
            }
            v217[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_630;
            }
            v217[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_630;
            }
            v224 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_630;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_630;
            }
            if (self.findStatic == 0) {
                // goto LABEL_630;
            }
            v713 = v215.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_630;
            }
            // goto LABEL_630;
            if (Class.class == 0) {
                // goto LABEL_630;
            }
            v229 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_630;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_630;
            }
            v235 = GetStaticObjectField(Long.class);
            v229[0] = v235;
            v229[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_630;
            }
            v238 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_630;
            }
            if (Object.class == 0) {
                // goto LABEL_630;
            }
            v240 = new Object[3];
            v240[0] = v215;
            v240[1] = "U";
            v240[2] = v238;
            if (InternalUtil.class == 0) {
                // goto LABEL_630;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_630;
            }
            v707 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_630;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_630;
            }
            v707 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_630;
            }
            v246 = NewGlobalRef(v707);
            v707 = sub_46EF4360ED20(a1, 33691, v246);
        }
        if (Object.class == 0) {
            // goto LABEL_630;
        }
        v17 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_630;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_630;
        }
        v22 = Long.valueOf();
        v17[0] = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_630;
        }
        v23 = Long.valueOf();
        v17[1] = v23;
        if (NativeSupport.hasException()) {
            // goto LABEL_630;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_630;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_630;
        }
        v27 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_630;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_630;
        }
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_630;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_630;
            }
        }
        // label LABEL_630:
        if (0 == 0) {
            return;
        }
        // goto LABEL_631;
        if (((int)(NativeSupport.raw(33692, v707))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_630;
            }
            if (lookup == 0) {
                // goto LABEL_630;
            }
            v249 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_630;
            }
            // goto LABEL_630;
            if (Class.class == 0) {
                // goto LABEL_630;
            }
            v251 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_630;
            }
            v251[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_630;
            }
            v251[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_630;
            }
            v251[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_630;
            }
            v258 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_630;
            }
            // goto LABEL_630;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_630;
            }
            if (self.findStatic == 0) {
                // goto LABEL_630;
            }
            v249.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_630;
            }
            // goto LABEL_630;
            if (Class.class == 0) {
                // goto LABEL_630;
            }
            v263 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_630;
            }
            v266 = env;
            NativeSupport.raw(a1, v263, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_630;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_630;
            }
            v263[1] = Long.TYPE;
            v263[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_630;
            }
            v274 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_630;
            }
            if (Object.class == 0) {
                // goto LABEL_630;
            }
            v276 = new Object[3];
            v276[0] = v249;
            v276[1] = "\u00d9";
            v276[2] = v274;
            if (InternalUtil.class == 0) {
                // goto LABEL_630;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_630;
            }
            v707 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_630;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_630;
            }
            v707 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_630;
            }
            v282 = NewGlobalRef(v707);
            v707 = sub_46EF4360ED20(a1, 33692, v282);
        }
        if (Object.class == 0) {
            // goto LABEL_630;
        }
        v30 = new Object[3];
        v30[0] = self;
        if (Long.class == 0) {
            // goto LABEL_630;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_630;
        }
        v35 = Long.valueOf();
        v30[1] = v35;
        if (NativeSupport.hasException()) {
            // goto LABEL_630;
        }
        v36 = Long.valueOf();
        v30[2] = v36;
        if (NativeSupport.hasException()) {
            // goto LABEL_630;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_630;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_630;
        }
        v40 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_630;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_630;
        }
        if (CharSequence.class == 0) {
            // goto LABEL_630;
        }
        if (self.toString == 0) {
            // goto LABEL_630;
        }
        if (v40 == 0) {
            // goto LABEL_627;
        }
        v709 = v40.toString();
        if (NativeSupport.hasException()) {
            // goto LABEL_630;
        }
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_630;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_630;
            }
        }
        if (iW.class == 0) {
            // goto LABEL_630;
        }
        if (self.D == 0) {
            // goto LABEL_630;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_630;
        }
        if (String.class == 0) {
            // goto LABEL_630;
        }
        if (self.isBlank == 0) {
            // goto LABEL_630;
        }
        if (v709 == 0) {
            // goto LABEL_627;
        }
        v710 = (int)(v709.isBlank());
        if (NativeSupport.hasException()) {
            // goto LABEL_630;
        }
        if (((int)(NativeSupport.raw(33693, v707))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_630;
            }
            if (lookup == 0) {
                // goto LABEL_630;
            }
            v285 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_630;
            }
            // goto LABEL_630;
            if (Class.class == 0) {
                // goto LABEL_630;
            }
            v287 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_630;
            }
            v287[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_630;
            }
            v287[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_630;
            }
            v287[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_630;
            }
            v293 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_630;
            }
            // goto LABEL_630;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_630;
            }
            if (self.findStatic == 0) {
                // goto LABEL_630;
            }
            v715 = v285.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_630;
            }
            if (Void.class == 0) {
                // goto LABEL_630;
            }
            if (Void.TYPE == 0) {
                // goto LABEL_630;
            }
            if (Class.class == 0) {
                // goto LABEL_630;
            }
            v301 = new Class[4];
            if (Object.class == 0) {
                // goto LABEL_630;
            }
            v301[0] = Object.class;
            if (Boolean.class == 0) {
                // goto LABEL_630;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_630;
            }
            v301[1] = Boolean.TYPE;
            if (Long.class == 0) {
                // goto LABEL_630;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_630;
            }
            v301[2] = Long.TYPE;
            v301[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_630;
            }
            v314 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_630;
            }
            if (Object.class == 0) {
                // goto LABEL_630;
            }
            v316 = new Object[3];
            v316[0] = v285;
            v316[1] = "\u00d9";
            v316[2] = v314;
            if (InternalUtil.class == 0) {
                // goto LABEL_630;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_630;
            }
            v707 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_630;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_630;
            }
            v707 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_630;
            }
            v322 = NewGlobalRef(v707);
            v707 = sub_46EF4360ED20(a1, 33693, v322);
        }
        if (Object.class == 0) {
            // goto LABEL_630;
        }
        v46 = new Object[4];
        v46[0] = self.D;
        if (Boolean.class == 0) {
            // goto LABEL_630;
        }
        if (Boolean.valueOf == 0) {
            // goto LABEL_630;
        }
        v50 = Boolean.valueOf();
        v46[1] = v50;
        if (NativeSupport.hasException()) {
            // goto LABEL_630;
        }
        if (Long.class == 0) {
            // goto LABEL_630;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_630;
        }
        v55 = Long.valueOf();
        v46[2] = v55;
        if (NativeSupport.hasException()) {
            // goto LABEL_630;
        }
        v56 = Long.valueOf();
        v46[3] = v56;
        if (NativeSupport.hasException()) {
            // goto LABEL_630;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_630;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_630;
        }
        InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_630;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_630;
        }
        if (ArrayList.class == 0) {
            // goto LABEL_630;
        }
        v62 = new ArrayList();
        if (v62 == 0) {
            // goto LABEL_630;
        }
        if (self. >= init>) {
            // goto LABEL_630;
        }
        if (v62 == 0) {
            // goto LABEL_627;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_630;
        }
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_630;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_630;
            }
        }
        if (iW.class == 0) {
            // goto LABEL_630;
        }
        if (self.O == 0) {
            // goto LABEL_630;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_630;
        }
        if (List.class == 0) {
            // goto LABEL_630;
        }
        if (self.iterator == 0) {
            // goto LABEL_630;
        }
        if (self.O == 0) {
            // goto LABEL_627;
        }
        v708 = self.O.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_630;
        }
        if (Iterator.class == 0) {
            // goto LABEL_630;
        }
        v70 = -(v15 != 0x8762939CAB33BE76);
        if (v15 < 0x8762939CAB33BE76) {
        }
        // label LABEL_80:
        if (self.hasNext == 0) {
            // goto LABEL_630;
        }
        if (v708 == 0) {
            // label LABEL_627:
            // label LABEL_628:
            // goto LABEL_630;
        }
        v708 = (int)(v708.hasNext());
        if (NativeSupport.hasException()) {
            // goto LABEL_630;
        }
        if (((int)v708) != 0) {
            if (self.next == 0) {
                // goto LABEL_630;
            }
            if (v708 != 0) {
                v708 = v708.next();
                // goto LABEL_89;
                // goto LABEL_630;
            }
            // label LABEL_381:
            if (NullPointerException.class == 0) {
                // goto LABEL_630;
            }
            if (0 == 0) {
                return;
            }
            // label LABEL_631:
            PopLocalFrame(0);
            return;
        }
        while (1) {
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_630;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_630;
                }
            }
            if (iW.class == 0) {
                // goto LABEL_630;
            }
            if (self.N == 0) {
                // goto LABEL_630;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_630;
            }
            if (((int)(NativeSupport.raw(33699, v707))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_630;
                }
                if (lookup == 0) {
                    // goto LABEL_630;
                }
                v717 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_630;
                }
                if (Object.class == 0) {
                    // goto LABEL_630;
                }
                if (Class.class == 0) {
                    // goto LABEL_630;
                }
                v109 = new Class[1];
                v109[0] = Object.class;
                if (MethodType.class == 0) {
                    // goto LABEL_630;
                }
                if (MethodType.methodType == 0) {
                    // goto LABEL_630;
                }
                v732 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_630;
                }
                if (CEn.class == 0) {
                    // goto LABEL_630;
                }
                if (MethodHandleNatives.class == 0) {
                    // goto LABEL_630;
                }
                if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                    // goto LABEL_630;
                }
                if (Integer.class == 0) {
                    // goto LABEL_630;
                }
                if (Integer.TYPE == 0) {
                    // goto LABEL_630;
                }
                if (Class.class == 0) {
                    // goto LABEL_630;
                }
                v124 = ((long)(new Class[0])) >> 32;
                if (MethodType.class == 0) {
                    // goto LABEL_630;
                }
                v688 = (int)(v124 >>> 32);
                v126 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_630;
                }
                // goto LABEL_630;
                v688 = 5;
                v731 = MethodHandleNatives.linkMethodHandleConstant();
                if (NativeSupport.hasException()) {
                    // goto LABEL_630;
                }
                if (Class.class == 0) {
                    // goto LABEL_630;
                }
                v128 = new Class[1];
                v128[0] = CEn.class;
                if (MethodType.class == 0) {
                    // goto LABEL_630;
                }
                v130 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_630;
                }
                // goto LABEL_630;
                if (Class.class == 0) {
                    // goto LABEL_630;
                }
                v132 = new Class[6];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_630;
                }
                v132[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_630;
                }
                v132[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_630;
                }
                v132[2] = MethodType.class;
                v132[3] = MethodType.class;
                if (MethodHandle.class == 0) {
                    // goto LABEL_630;
                }
                v132[4] = MethodHandle.class;
                if (MethodType.class == 0) {
                    // goto LABEL_630;
                }
                v132[5] = MethodType.class;
                v140 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_630;
                }
                // goto LABEL_630;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_630;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_630;
                }
                v717 = v717.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_630;
                }
                // goto LABEL_630;
                if (Class.class == 0) {
                    // goto LABEL_630;
                }
                v690 = new Class[0];
                v146 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_630;
                }
                if (Object.class == 0) {
                    // goto LABEL_630;
                }
                v150 = new Object[6];
                v150[0] = v717;
                v150[1] = "apply";
                v150[2] = v146;
                v150[3] = v732;
                v150[4] = v731;
                v150[5] = v130;
                if (InternalUtil.class == 0) {
                    // goto LABEL_630;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_630;
                }
                v707 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_630;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_630;
                }
                v707 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_630;
                }
                v156 = NewGlobalRef(v707);
                v707 = sub_46EF4360ED20(a1, 33699, v156);
            }
            if (Object.class == 0) {
                // goto LABEL_630;
            }
            v158 = new Object[0];
            if (InternalUtil.class == 0) {
                // goto LABEL_630;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_630;
            }
            v162 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_630;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_630;
            }
            if (((int)(NativeSupport.raw(33700, v707))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_630;
                }
                if (lookup == 0) {
                    // goto LABEL_630;
                }
                v164 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_630;
                }
                // goto LABEL_630;
                if (Class.class == 0) {
                    // goto LABEL_630;
                }
                v166 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_630;
                }
                v166[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_630;
                }
                v166[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_630;
                }
                v166[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_630;
                }
                v173 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_630;
                }
                // goto LABEL_630;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_630;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_630;
                }
                v717 = v164.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_630;
                }
                if (Void.class == 0) {
                    // goto LABEL_630;
                }
                if (Void.TYPE == 0) {
                    // goto LABEL_630;
                }
                if (Class.class == 0) {
                    // goto LABEL_630;
                }
                v181 = new Class[5];
                if (Object.class == 0) {
                    // goto LABEL_630;
                }
                v181[0] = Object.class;
                v181[1] = Object.class;
                v181[2] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_630;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_630;
                }
                v181[3] = Long.TYPE;
                v181[4] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_630;
                }
                v191 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_630;
                }
                if (Object.class == 0) {
                    // goto LABEL_630;
                }
                v193 = new Object[3];
                v193[0] = v164;
                v193[1] = "\u00d9";
                v193[2] = v191;
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_630;
                }
                v707 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_630;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_630;
                }
                v707 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_630;
                }
                v197 = NewGlobalRef(v707);
                v707 = sub_46EF4360ED20(a1, 33700, v197);
            }
            if (Object.class == 0) {
                // goto LABEL_630;
            }
            v199 = new Object[5];
            v199[0] = self.N;
            v199[1] = v62;
            v199[2] = v162;
            if (Long.class == 0) {
                // goto LABEL_630;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_630;
            }
            v204 = Long.valueOf();
            v199[3] = v204;
            if (NativeSupport.hasException()) {
                // goto LABEL_630;
            }
            v205 = Long.valueOf();
            v199[4] = v205;
            if (NativeSupport.hasException()) {
                // goto LABEL_630;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_630;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_630;
            }
            InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_630;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_630;
            }
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_630;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_630;
                }
            }
            if (iW.class == 0) {
                // goto LABEL_630;
            }
            if (self.W == 0) {
                // goto LABEL_630;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_630;
            }
            v709 = 1 | 0x8762939C00000000;
            if (1 < 0) {
                break;
            }
            v85 = 0 + 1;
            if ((0 + 1) >= 0x100) {
        }
            // label LABEL_89:
            v715 = 0;
            if (CEn.class == 0) {
                // goto LABEL_630;
            }
            if ((self.W instanceof CEn) == 0) {
                // goto LABEL_224;
            }
            if (v15 >= 0) {
                if (v27 == 0) {
                    // goto LABEL_630;
                }
            }
            if (String.class == 0) {
                // label LABEL_316:
                v323 = NativeSupport.exceptionOccurred();
                v325 = env;
                if (Pl.class == 0) {
                    // goto LABEL_421;
                }
                if ((NativeSupport.raw(a1, v323, Pl.class)) == 0) {
                    if ((v323 instanceof Pl) == 0) {
                        // goto LABEL_672;
                    }
                    // goto LABEL_582;
                }
                // label LABEL_387:
                if (((int)(NativeSupport.raw(33694, v707))) != 0) {
                    // goto LABEL_458;
                }
                if (Object.class == 0) {
                    // goto LABEL_523;
                }
                if (lookup == 0) {
                    // goto LABEL_523;
                }
                v396 = Object.lookup();
                // goto LABEL_523;
                v398 = env;
                if (Class.class == 0) {
                    // goto LABEL_520;
                }
                v399 = NativeSupport.raw(a1, 3, Class.class, 0);
                v398 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_520;
                }
                NativeSupport.raw(a1, v399, 0, MethodHandles.Lookup.class);
                v398 = env;
                if (String.class == 0) {
                    // goto LABEL_520;
                }
                NativeSupport.raw(a1, v399, 1, String.class);
                v398 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_520;
                }
                NativeSupport.raw(a1, v399, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_523;
                }
                v406 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_523;
                }
                // goto LABEL_523;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_523;
                }
                v408 = env;
                if (self.findStatic == 0) {
                    v438 = NativeSupport.raw(a1);
                    // goto LABEL_579;
                }
                v687 = NativeSupport.raw(a1, aBxes);
                v396.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_523;
                }
                if (Pl.class == 0) {
                    // goto LABEL_559;
                }
                v414 = env;
                if (Class.class == 0) {
                    // goto LABEL_416;
                }
                v415 = NativeSupport.raw(a1, 3, Class.class, 0, v687, v406);
                v414 = env;
                if (Object.class == 0) {
                    // goto LABEL_416;
                }
                NativeSupport.raw(a1, v415, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_415;
                }
                v420 = env;
                if (Long.TYPE != 0) {
                    v422 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v415[1] = v422;
                    v415[2] = Long.TYPE;
                    if ((MethodType.class == 0) || (, v425 = MethodType.methodType(), NativeSupport.hasException())) {
                        // label LABEL_415:
                    } else {
                        v414 = env;
                        v427 = NativeSupport.raw(a1, 3, Object.class, 0, v415);
                        v427[0] = v396;
                        v427[1] = "U";
                        v427[2] = v425;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_415;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_415;
                        }
                        v707 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_415;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_415;
                        }
                        v707 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_415;
                        }
                        v480 = NewGlobalRef(v707);
                        v707 = sub_46EF4360ED20(a1, 33694, v480);
                        // label LABEL_458:
                        v398 = env;
                        v482 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v482[0] = v323;
                        v488 = Long.valueOf();
                        v482[1] = v488;
                        v489 = Long.valueOf();
                        v482[2] = v489;
                        v493 = InternalUtil.invokeSpread();
                        if (v493 != 0) {
                            Throw();
                            // goto LABEL_523;
                        }
                        v551 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_523;
                        v438 = NativeSupport.raw(a1);
                        // label LABEL_579:
                        v612 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_671;
                        }
                        v437 = NativeSupport.raw(a1, v438, Pl.class);
                        // goto LABEL_581;
                        // label LABEL_523:
                        v438 = NativeSupport.exceptionOccurred();
                        // goto LABEL_579;
                        // label LABEL_520:
                        v438 = NativeSupport.raw(a1);
                        // goto LABEL_579;
                        // label LABEL_416:
                        v433 = NativeSupport.raw(a1);
                    }
                } else {
                    v433 = NativeSupport.raw(a1);
                }
                if ((v433 instanceof Pl) == 0) {
                    // goto LABEL_661;
                }
                // goto LABEL_427;
            }
            if (self.isBlank == 0) {
                // goto LABEL_323;
            }
            if (v433 == 0) {
                v328 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_323:
                    v329 = NativeSupport.exceptionOccurred();
                } else {
                    v329 = NativeSupport.raw(a1);
                }
                v325 = env;
                if (Pl.class == 0) {
                    // goto LABEL_421;
                }
                if ((NativeSupport.raw(a1, v329, Pl.class)) != 0) {
                    // goto LABEL_387;
                }
                v437 = v329 instanceof Pl;
                // label LABEL_581:
                if (v437 == 0) {
                    // goto LABEL_672;
                }
                // label LABEL_582:
                // label LABEL_427:
                if (((int)(NativeSupport.raw(33695, v707))) != 0) {
                    // goto LABEL_506;
                }
                if (Object.class == 0) {
                    // goto LABEL_577;
                }
                if (lookup == 0) {
                    // goto LABEL_577;
                }
                v442 = Object.lookup();
                // goto LABEL_577;
                v444 = env;
                if (Class.class == 0) {
                    // goto LABEL_519;
                }
                v445 = NativeSupport.raw(a1, 3, Class.class, 0);
                v444 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_519;
                }
                NativeSupport.raw(a1, v445, 0, MethodHandles.Lookup.class);
                v444 = env;
                if (String.class == 0) {
                    // goto LABEL_519;
                }
                NativeSupport.raw(a1, v445, 1, String.class);
                v444 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_519;
                }
                NativeSupport.raw(a1, v445, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_577;
                }
                v452 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_577;
                }
                // goto LABEL_577;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_577;
                }
                v454 = env;
                if (self.findStatic == 0) {
                    v494 = NativeSupport.raw(a1);
                    // goto LABEL_658;
                }
                v687 = NativeSupport.raw(a1, aBxes);
                v442.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_577;
                }
                if (Pl.class == 0) {
                    // goto LABEL_559;
                }
                v460 = env;
                if (Class.class == 0) {
                    // goto LABEL_456;
                }
                v461 = NativeSupport.raw(a1, 3, Class.class, 0, v687, v452);
                v460 = env;
                if (Object.class == 0) {
                    // goto LABEL_456;
                }
                NativeSupport.raw(a1, v461, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_455;
                }
                v466 = env;
                if (Long.TYPE != 0) {
                    v468 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v461[1] = v468;
                    v461[2] = Long.TYPE;
                    if ((MethodType.class == 0) || (, v471 = MethodType.methodType(), NativeSupport.hasException())) {
                        // label LABEL_455:
                    } else {
                        v460 = env;
                        v473 = NativeSupport.raw(a1, 3, Object.class, 0, v461);
                        v473[0] = v442;
                        v473[1] = "U";
                        v473[2] = v471;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_455;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_455;
                        }
                        v707 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_455;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_455;
                        }
                        v707 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_455;
                        }
                        v536 = NewGlobalRef(v707);
                        v707 = sub_46EF4360ED20(a1, 33695, v536);
                        // label LABEL_506:
                        v444 = env;
                        v538 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v538[0] = v329;
                        v544 = Long.valueOf();
                        v538[1] = v544;
                        v545 = Long.valueOf();
                        v538[2] = v545;
                        v549 = InternalUtil.invokeSpread();
                        if (v549 != 0) {
                            Throw();
                            // goto LABEL_577;
                        }
                        v610 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_577;
                        v494 = NativeSupport.raw(a1);
                        // label LABEL_658:
                        v612 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_671;
                        }
                        if ((NativeSupport.raw(a1, v494, Pl.class)) == 0) {
                            // goto LABEL_672;
                        }
                        // goto LABEL_660;
                        // label LABEL_577:
                        v494 = NativeSupport.exceptionOccurred();
                        // goto LABEL_658;
                        // label LABEL_519:
                        v494 = NativeSupport.raw(a1);
                        // goto LABEL_658;
                        // label LABEL_456:
                        v479 = NativeSupport.raw(a1);
                    }
                } else {
                    v479 = NativeSupport.raw(a1);
                }
                if ((v479 instanceof Pl) == 0) {
                    // goto LABEL_661;
                }
                // goto LABEL_475;
            }
            v708 = (int)(v479.isBlank());
            if (NativeSupport.hasException()) {
                // goto LABEL_316;
            }
            if (v27 != 0) {
                if (((int)v708) != 0) {
                    // label LABEL_110:
                    if (v62 == 0) {
                        // goto LABEL_647;
                    }
                    v708 = v62.add(self.W);
                    // goto LABEL_114;
                    // goto LABEL_649;
                }
                v709 = 0;
                v709 = new Object[(int)v709];
                if (v709 != 0) {
                    if (self.W != 0) {
                        v708 = self.W.f(v709);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_328;
                        }
                        v99 = env;
                        v708 = NativeSupport.raw(a1, pt.class, pt.R, v708);
                        if (((int)v708) != 0) {
                            // goto LABEL_110;
                        }
                        // label LABEL_114:
                        v101 = v715 + 1;
                        if (((int)(v715 + 1)) >= 0x100) {
                        }
                        // goto LABEL_80;
                        // goto LABEL_630;
                        // label LABEL_328:
                        v333 = NativeSupport.exceptionOccurred();
                        v325 = env;
                        if ((NativeSupport.raw(a1, v333, Pl.class)) == 0) {
                            if ((v333 instanceof Pl) == 0) {
                                // goto LABEL_672;
                            }
                            // label LABEL_670:
                            // label LABEL_529:
                            if (((int)(NativeSupport.raw(33697, v707))) != 0) {
                                // goto LABEL_634;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_649;
                            }
                            if (lookup == 0) {
                                // goto LABEL_649;
                            }
                            v556 = Object.lookup();
                            // goto LABEL_649;
                            v558 = env;
                            if (Class.class == 0) {
                                // goto LABEL_662;
                            }
                            v559 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v558 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_662;
                            }
                            NativeSupport.raw(a1, v559, 0, MethodHandles.Lookup.class);
                            v558 = env;
                            if (String.class == 0) {
                                // goto LABEL_662;
                            }
                            NativeSupport.raw(a1, v559, 1, String.class);
                            v558 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_662;
                            }
                            NativeSupport.raw(a1, v559, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_649;
                            }
                            v566 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_649;
                            }
                            // goto LABEL_649;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_649;
                            }
                            v568 = env;
                            if (self.findStatic == 0) {
                                v613 = NativeSupport.raw(a1);
                                // goto LABEL_663;
                            }
                            v699 = NativeSupport.raw(a1, aBxes);
                            v556.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_649;
                            }
                            v574 = env;
                            if (Class.class == 0) {
                                // goto LABEL_558;
                            }
                            v575 = NativeSupport.raw(a1, 3, Class.class, 0, v699, v566);
                            v574 = env;
                            if (Object.class == 0) {
                                // goto LABEL_558;
                            }
                            NativeSupport.raw(a1, v575, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_557;
                            }
                            v580 = env;
                            if (Long.TYPE != 0) {
                                v582 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v575[1] = v582;
                                v575[2] = Long.TYPE;
                                if ((MethodType.class == 0) || (, v585 = MethodType.methodType(), NativeSupport.hasException())) {
                                    // label LABEL_557:
                                } else {
                                    v574 = env;
                                    v587 = NativeSupport.raw(a1, 3, Object.class, 0, v575);
                                    v587[0] = v556;
                                    v587[1] = "U";
                                    v587[2] = v585;
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_557;
                                    }
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_557;
                                    }
                                    v707 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_557;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_557;
                                    }
                                    v707 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_557;
                                    }
                                    v664 = NewGlobalRef(v707);
                                    v707 = sub_46EF4360ED20(a1, 33697, v664);
                                    // label LABEL_634:
                                    v558 = env;
                                    v666 = NativeSupport.raw(a1, 3, Object.class, 0);
                                    v666[0] = v333;
                                    v672 = Long.valueOf();
                                    v666[1] = v672;
                                    v673 = Long.valueOf();
                                    v666[2] = v673;
                                    v677 = InternalUtil.invokeSpread();
                                    if (v677 != 0) {
                                        Throw();
                                        // goto LABEL_649;
                                    }
                                    // label LABEL_647:
                                    v679 = env;
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    // goto LABEL_649;
                                    v613 = NativeSupport.raw(a1);
                                    // label LABEL_663:
                                    v612 = env;
                                    if ((NativeSupport.raw(a1, v613, Pl.class)) == 0) {
                                        // goto LABEL_672;
                                    }
                                    // label LABEL_587:
                                    if (((int)(NativeSupport.raw(33698, v707))) == 0) {
                                        if (Object.class == 0) {
                                            // goto LABEL_630;
                                        }
                                        if (lookup == 0) {
                                            // goto LABEL_630;
                                        }
                                        v617 = Object.lookup();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_630;
                                        }
                                        // goto LABEL_630;
                                        if (Class.class == 0) {
                                            // goto LABEL_630;
                                        }
                                        v619 = new Class[3];
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_630;
                                        }
                                        v619[0] = MethodHandles.Lookup.class;
                                        if (String.class == 0) {
                                            // goto LABEL_630;
                                        }
                                        v619[1] = String.class;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_630;
                                        }
                                        v619[2] = MethodType.class;
                                        if (MethodType.methodType == 0) {
                                            // goto LABEL_630;
                                        }
                                        v626 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_630;
                                        }
                                        // goto LABEL_630;
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_630;
                                        }
                                        if (self.findStatic == 0) {
                                            // goto LABEL_630;
                                        }
                                        v617.findStatic();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_630;
                                        }
                                        // goto LABEL_630;
                                        if (Class.class == 0) {
                                            // goto LABEL_630;
                                        }
                                        v631 = new Class[3];
                                        if (Object.class == 0) {
                                            // goto LABEL_630;
                                        }
                                        v631[0] = Object.class;
                                        if (Long.class == 0) {
                                            // goto LABEL_630;
                                        }
                                        if (Long.TYPE == 0) {
                                            // goto LABEL_630;
                                        }
                                        v631[1] = Long.TYPE;
                                        v631[2] = Long.TYPE;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_630;
                                        }
                                        v640 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_630;
                                        }
                                        if (Object.class == 0) {
                                            // goto LABEL_630;
                                        }
                                        v642 = new Object[3];
                                        v642[0] = v617;
                                        v642[1] = "U";
                                        v642[2] = v640;
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_630;
                                        }
                                        if (InternalUtil.invokeMethodHandle == 0) {
                                            // goto LABEL_630;
                                        }
                                        v707 = InternalUtil.invokeMethodHandle();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_630;
                                        }
                                        if (InternalUtil.spreadOf == 0) {
                                            // goto LABEL_630;
                                        }
                                        v707 = InternalUtil.spreadOf();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_630;
                                        }
                                        v648 = NewGlobalRef(v707);
                                        v707 = sub_46EF4360ED20(a1, 33698, v648);
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_630;
                                    }
                                    v650 = new Object[3];
                                    v650[0] = v613;
                                    if (Long.class == 0) {
                                        // goto LABEL_630;
                                    }
                                    if (Long.valueOf == 0) {
                                        // goto LABEL_630;
                                    }
                                    v655 = Long.valueOf();
                                    v650[1] = v655;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_630;
                                    }
                                    v656 = Long.valueOf();
                                    v650[2] = v656;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_630;
                                    }
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_630;
                                    }
                                    if (InternalUtil.invokeSpread == 0) {
                                        // goto LABEL_630;
                                    }
                                    v660 = InternalUtil.invokeSpread();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_630;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_630;
                                    }
                                    if (v660 == 0) {
                                        // goto LABEL_627;
                                    }
                                    v661 = env;
                                    // label LABEL_673:
                                    NativeSupport.raw(a1);
                                    if (0 != 0) {
                                        // goto LABEL_631;
                                    }
                                    return;
                                    // goto LABEL_671;
                                    // label LABEL_649:
                                    v613 = NativeSupport.exceptionOccurred();
                                    // goto LABEL_663;
                                    // label LABEL_662:
                                    v613 = NativeSupport.raw(a1);
                                    // goto LABEL_663;
                                    // label LABEL_558:
                                    v593 = NativeSupport.raw(a1);
                                }
                            } else {
                                v593 = NativeSupport.raw(a1);
                            }
                            if ((v593 instanceof Pl) != 0) {
                                // goto LABEL_587;
                            }
                            // label LABEL_661:
                            v661 = env;
                            // goto LABEL_673;
                            // label LABEL_559:
                            NativeSupport.exceptionOccurred();
                            // label LABEL_560:
                            // goto LABEL_672;
                        }
                        // label LABEL_660:
                        // label LABEL_475:
                        if (((int)(NativeSupport.raw(33696, v707))) != 0) {
                            // goto LABEL_562;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_656;
                        }
                        if (lookup == 0) {
                            // goto LABEL_656;
                        }
                        v498 = Object.lookup();
                        // goto LABEL_656;
                        v500 = env;
                        if (Class.class == 0) {
                            // goto LABEL_524;
                        }
                        v501 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v500 = env;
                        // label LABEL_524:
                        v552 = NativeSupport.raw(a1);
                        // goto LABEL_667;
                        NativeSupport.raw(a1, v501, 2, v504);
                        if (methodType == 0) {
                            // goto LABEL_656;
                        }
                        v508 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_656;
                        }
                        // goto LABEL_656;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_656;
                        }
                        v510 = env;
                        if (self.findStatic == 0) {
                            v552 = NativeSupport.raw(a1);
                            // goto LABEL_667;
                        }
                        v697 = NativeSupport.raw(a1, aBxes);
                        v498.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_656;
                        }
                        if (Pl.class == 0) {
                            // goto LABEL_559;
                        }
                        v516 = env;
                        if (Class.class == 0) {
                            // goto LABEL_504;
                        }
                        v517 = NativeSupport.raw(a1, 3, Class.class, 0, v697, v508);
                        v516 = env;
                        if (Object.class == 0) {
                            // goto LABEL_504;
                        }
                        NativeSupport.raw(a1, v517, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_503;
                        }
                        v522 = env;
                        if (Long.TYPE != 0) {
                            v524 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v517[1] = v524;
                            v517[2] = Long.TYPE;
                            if ((MethodType.class == 0) || (, v527 = Object.methodType(), NativeSupport.hasException())) {
                                // label LABEL_503:
                            } else {
                                v516 = env;
                                v529 = NativeSupport.raw(a1, 3, Object.class, 0, v517);
                                v529[0] = v498;
                                v529[1] = "U";
                                v529[2] = v527;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_503;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_503;
                                }
                                v707 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_503;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_503;
                                }
                                v707 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_503;
                                }
                                v594 = NewGlobalRef(v707);
                                v707 = sub_46EF4360ED20(a1, 33696, v594);
                                // label LABEL_562:
                                v596 = env;
                                if (Object.class == 0) {
                                    v333 = NativeSupport.raw(a1);
                                    v612 = env;
                                    if ((NativeSupport.raw(a1, v333, Pl.class)) != 0) {
                                        // goto LABEL_670;
                                    }
                                    // label LABEL_672:
                                    v661 = env;
                                    // goto LABEL_673;
                                    // label LABEL_671:
                                    NativeSupport.raw(a1);
                                    // goto LABEL_672;
                                }
                                v597 = NativeSupport.raw(a1, 3, Object.class, 0, v538, v452);
                                v597[0] = v333;
                                v603 = Long.valueOf();
                                v597[1] = v603;
                                v604 = Long.valueOf();
                                v597[2] = v604;
                                v608 = InternalUtil.invokeSpread();
                                if (v608 != 0) {
                                    Throw();
                                    // goto LABEL_656;
                                }
                                v682 = env;
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // goto LABEL_656;
                                v552 = NativeSupport.raw(a1);
                                // label LABEL_667:
                                v612 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_671;
                                }
                                v436 = NativeSupport.raw(a1, v552, Pl.class);
                                // label LABEL_669:
                                if (v436 == 0) {
                                    // goto LABEL_672;
                                }
                                // goto LABEL_670;
                                // label LABEL_656:
                                v552 = NativeSupport.exceptionOccurred();
                                // goto LABEL_667;
                                // label LABEL_504:
                                v535 = NativeSupport.raw(a1);
                            }
                        } else {
                            v535 = NativeSupport.raw(a1);
                        }
                        if ((v535 instanceof Pl) != 0) {
                            // goto LABEL_529;
                        }
                        // goto LABEL_661;
                        // label LABEL_421:
                        NativeSupport.raw(a1);
                        // goto LABEL_560;
                        v332 = NativeSupport.raw(a1);
                        // label LABEL_418:
                        v325 = env;
                        if ((NativeSupport.raw(a1, v332, Pl.class)) != 0) {
                            // goto LABEL_660;
                        }
                        v436 = v332 instanceof Pl;
                        // goto LABEL_669;
                        // goto LABEL_421;
                    } else {
                        v331 = env;
                        if (NullPointerException.class == 0) {
                            v332 = NativeSupport.raw(a1);
                            // goto LABEL_418;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                }
                v332 = NativeSupport.exceptionOccurred();
                // goto LABEL_418;
            }
        }
        if (List.class == 0) {
            // goto LABEL_630;
        }
        if (self.isEmpty == 0) {
            // goto LABEL_630;
        }
        if (v709 == 0) {
            // goto LABEL_381;
        }
        v709 = (int)(v709.isEmpty());
        if (NativeSupport.hasException()) {
            // goto LABEL_630;
        }
        if (((int)(NativeSupport.raw(33701, v707))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_630;
            }
            if (lookup == 0) {
                // goto LABEL_630;
            }
            v338 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_630;
            }
            // goto LABEL_630;
            if (Class.class == 0) {
                // goto LABEL_630;
            }
            v340 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_630;
            }
            v340[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_630;
            }
            v340[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_630;
            }
            v340[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_630;
            }
            v347 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_630;
            }
            // goto LABEL_630;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_630;
            }
            if (self.findStatic == 0) {
                // goto LABEL_630;
            }
            v338.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_630;
            }
            if (Void.class == 0) {
                // goto LABEL_630;
            }
            if (Void.TYPE == 0) {
                // goto LABEL_630;
            }
            if (Class.class == 0) {
                // goto LABEL_630;
            }
            v355 = new Class[4];
            if (Object.class == 0) {
                // goto LABEL_630;
            }
            v355[0] = Object.class;
            if (Boolean.class == 0) {
                // goto LABEL_630;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_630;
            }
            v355[1] = Boolean.TYPE;
            if (Long.class == 0) {
                // goto LABEL_630;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_630;
            }
            v355[2] = Long.TYPE;
            v355[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_630;
            }
            v368 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_630;
            }
            if (Object.class == 0) {
                // goto LABEL_630;
            }
            v370 = new Object[3];
            v370[0] = v338;
            v370[1] = "\u00d9";
            v370[2] = v368;
            if (InternalUtil.class == 0) {
                // goto LABEL_630;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_630;
            }
            v707 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_630;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_630;
            }
            v707 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_630;
            }
            v376 = NewGlobalRef(v707);
            v707 = sub_46EF4360ED20(a1, 33701, v376);
        }
        if (Object.class == 0) {
            // goto LABEL_630;
        }
        v378 = new Object[4];
        v378[0] = 0;
        if (Boolean.class == 0) {
            // goto LABEL_630;
        }
        if (Boolean.valueOf == 0) {
            // goto LABEL_630;
        }
        v382 = Boolean.valueOf();
        v378[1] = v382;
        if (NativeSupport.hasException()) {
            // goto LABEL_630;
        }
        if (Long.class == 0) {
            // goto LABEL_630;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_630;
        }
        v387 = Long.valueOf();
        v378[2] = v387;
        if (NativeSupport.hasException()) {
            // goto LABEL_630;
        }
        v388 = Long.valueOf();
        v378[3] = v388;
        if (NativeSupport.hasException()) {
            // goto LABEL_630;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_630;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_630;
        }
        InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_630;
        }
        if (0 != 0) {
            // goto LABEL_631;
        }
    }

    // native EA: 0x46ef3b49a8b0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void y(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            boolean v30;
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
            long v72;
            long v81;
            long v83;
            long v90;
            long v98;
            long v111;
            long v113;
            long v119;
            long v121;
            long v125;
            long v130;
            long v131;
            long v140;
            long v142;
            long v149;
            long v154;
            long v160;
            long v163;
            long v165;
            long v171;
            long v174;
            long v176;
            long v183;
            long v197;
            long v199;
            long v205;
            long v207;
            long v209;
            long v212;
            long v217;
            long v223;
            long v230;
            long v232;
            long v236;
            long v238;
            long v240;
            long v243;
            long v248;
            long v254;
            long v264;
            long v266;
            long v270;
            long v284;
            long v285;
            long v286;

        if (arg0 == 0) {
            // goto LABEL_124;
        }
        if (arg0.length <= 0) {
            // goto LABEL_124;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_124:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_126;
        }
        v11 = arg0[0].longValue();
        v15 = iW.a ^ v11;
        if (((int)(NativeSupport.raw(33702, v284))) == 0) {
            v140 = Object.lookup();
            return;
            v142 = new Class[3];
            v142[0] = MethodHandles.Lookup.class;
            v142[1] = String.class;
            v142[2] = MethodType.class;
            v149 = MethodType.methodType();
            v285 = v140.findStatic();
            return;
            v154 = new Class[2];
            v160 = GetStaticObjectField(Long.class);
            v154[0] = v160;
            v154[1] = Long.TYPE;
            v163 = MethodType.methodType();
            v165 = new Object[3];
            v165[0] = v140;
            v165[1] = "U";
            v165[2] = v163;
            v284 = InternalUtil.invokeMethodHandle();
            v284 = InternalUtil.spreadOf();
            v171 = NewGlobalRef(v284);
            v284 = sub_46EF4360ED20(a1, 33702, v171);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v30 = v27 == 0;
        if (v30 || (self.h != 0)) {
            if (((int)(NativeSupport.raw(33704, v284))) == 0) {
                v174 = Object.lookup();
                return;
                v176 = new Class[3];
                v176[0] = MethodHandles.Lookup.class;
                v176[1] = String.class;
                v176[2] = MethodType.class;
                v183 = MethodType.methodType();
                v285 = v174.findStatic();
                return;
                v286 = new Class[2];
                v286[0] = Long.TYPE;
                v286[1] = Long.TYPE;
                v197 = MethodType.methodType();
                v199 = new Object[3];
                v199[0] = v174;
                v199[1] = "\u00cc";
                v199[2] = v197;
                v284 = InternalUtil.invokeMethodHandle();
                v284 = InternalUtil.spreadOf();
                v205 = NewGlobalRef(v284);
                v284 = sub_46EF4360ED20(a1, 33704, v205);
            }
            v32 = new Object[2];
            v37 = Long.valueOf();
            v32[0] = v37;
            v38 = Long.valueOf();
            v32[1] = v38;
            v42 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(33705, v284))) == 0) {
                v207 = Object.lookup();
                return;
                v209 = new Class[3];
                v212 = env;
                NativeSupport.raw(a1, v209, 0, MethodHandles.Lookup.class);
                v209[1] = String.class;
                v209[2] = MethodType.class;
                v217 = MethodType.methodType();
                v207.findStatic();
                return;
                v223 = new Class[3];
                v223[0] = Object.class;
                v223[1] = Long.TYPE;
                v223[2] = Long.TYPE;
                v230 = MethodType.methodType();
                v232 = new Object[3];
                v232[0] = v207;
                v232[1] = "U";
                v232[2] = v230;
                v284 = InternalUtil.invokeMethodHandle();
                v284 = InternalUtil.spreadOf();
                v236 = NewGlobalRef(v284);
                v284 = sub_46EF4360ED20(a1, 33705, v236);
            }
            v44 = new Object[3];
            v44[0] = v42;
            v49 = Long.valueOf();
            v44[1] = v49;
            v50 = Long.valueOf();
            v44[2] = v50;
            v54 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(33706, v284))) == 0) {
                v238 = Object.lookup();
                return;
                v240 = new Class[3];
                v243 = env;
                NativeSupport.raw(a1, v240, 0, MethodHandles.Lookup.class);
                v240[1] = String.class;
                v240[2] = MethodType.class;
                v248 = MethodType.methodType();
                v286 = v238.findStatic();
                v254 = new Class[4];
                v254[0] = Object.class;
                v254[1] = Object.class;
                v254[2] = Long.TYPE;
                v254[3] = Long.TYPE;
                v264 = MethodType.methodType();
                v266 = new Object[3];
                v266[0] = v238;
                v266[1] = "\u00d9";
                v266[2] = v264;
                v284 = InternalUtil.invokeMethodHandle();
                v284 = InternalUtil.spreadOf();
                v270 = NewGlobalRef(v284);
                v284 = sub_46EF4360ED20(a1, 33706, v270);
            }
            v56 = new Object[4];
            v56[0] = self.h;
            v56[1] = v54;
            v61 = Long.valueOf();
            v56[2] = v61;
            v62 = Long.valueOf();
            v56[3] = v62;
            v66 = InternalUtil.invokeSpread();
            return;
            v72 = Long.valueOf(v15 ^ 0x154B57AAC2D3);
        // [invalid target] v15 ^ 0x154B57AAC2D3[0] = /*value unresolved*/ null;
            if (v66 != 0) {
                v66[0] = /*value unresolved*/ null;
                if (self.h != 0) {
                    self.h[0] = /*value unresolved*/ null;
                    self.p(self.h);
                    if (((int)(NativeSupport.raw(33707, v284))) == 0) {
                        v81 = Object.lookup();
                        return;
                        v83 = new Class[3];
                        v83[0] = MethodHandles.Lookup.class;
                        v83[1] = String.class;
                        v83[2] = MethodType.class;
                        v90 = MethodType.methodType();
                        return;
                        v81.findStatic();
                        v98 = new Class[4];
                        v98[0] = Object.class;
                        v98[1] = Integer.TYPE;
                        v98[2] = Long.TYPE;
                        v98[3] = Long.TYPE;
                        v111 = MethodType.methodType();
                        v113 = new Object[3];
                        v113[0] = v81;
                        v113[1] = "\u00d9";
                        v113[2] = v111;
                        v284 = InternalUtil.invokeMethodHandle();
                        v284 = InternalUtil.spreadOf();
                        v119 = NewGlobalRef(v284);
                        v284 = sub_46EF4360ED20(a1, 33707, v119);
                    }
                    v121 = new Object[4];
                    v121[0] = self.q;
                    v125 = Integer.valueOf();
                    v121[1] = v125;
                    v130 = Long.valueOf();
                    v121[2] = v130;
                    v131 = Long.valueOf();
                    v121[3] = v131;
                    InternalUtil.invokeSpread();
                    return;
                }
            }
            // label LABEL_126:
        }
    }

    // native EA: 0x46ef3b49db10  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void s(Object[] arg0) {
            byte v8;
            long v12;
            byte v15;
            int v17;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            long v36;
            long v40;
            long v45;
            long v46;
            int v59;
            byte v69;
            long v78;
            long v80;
            long v83;
            long v89;
            long v92;
            long v98;
            long v101;
            long v103;
            long v109;
            long v112;
            long v114;
            long v120;
            long v128;
            long v139;
            long v142;
            long v144;
            long v150;
            long v157;
            long v158;
            long v161;
            long v164;
            long v166;
            long v167;
            long v174;
            long v176;
            long v182;
            long v183;
            long v188;
            long v190;
            long v193;
            long v195;
            long v201;
            byte v202;
            long v209;
            long v210;
            long v211;
            long v215;
            long v219;
            long v221;
            long v228;
            long v233;
            long v242;
            long v244;
            long v250;
            long v252;
            long v257;
            long v258;
            long v262;
            long v263;
            long v266;
            long v268;
            long v274;
            long v275;
            long v279;
            long v284;
            long v286;
            long v288;
            long v293;
            long v294;
            Object[] v295 = new Object[6];
            long v296;
            long v298;

        if (arg0 == 0) {
            // label LABEL_273:
            // label LABEL_274:
            // goto LABEL_276;
        }
        if (arg0.length <= 0) {
            // goto LABEL_95;
        }
        if (Long.class == 0) {
            // goto LABEL_276;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_96:
            // label LABEL_97:
            // goto LABEL_274;
        }
        if (Long.class == 0) {
            // goto LABEL_276;
        }
        if (self.longValue == 0) {
            // goto LABEL_276;
        }
        if (arg0[0] == 0) {
            // goto LABEL_273;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_276;
        }
        v12 = arg0[0].longValue();
        if (arg0 == 0) {
            // goto LABEL_273;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // label LABEL_95:
            // goto LABEL_274;
        }
        if (Integer.class == 0) {
            // goto LABEL_276;
        }
        v15 = arg0[1] instanceof Integer;
        if (v15 == 0) {
            // goto LABEL_96;
        }
        if (Integer.class == 0) {
            // goto LABEL_276;
        }
        if (self.intValue == 0) {
            // goto LABEL_276;
        }
        if (arg0[1] == 0) {
            // goto LABEL_273;
        }
        v17 = arg0[1].intValue();
        v21 = iW.a ^ v12;
        if (((int)(NativeSupport.raw(33708, v293))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_276;
            }
            if (lookup == 0) {
                // goto LABEL_276;
            }
            v78 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_276;
            }
            // goto LABEL_276;
            if (Class.class == 0) {
                // goto LABEL_276;
            }
            v80 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_276;
            }
            v83 = env;
            NativeSupport.raw(a1, v80, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_276;
            }
            v80[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_276;
            }
            v80[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_276;
            }
            v89 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_276;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_276;
            }
            if (self.findStatic == 0) {
                // goto LABEL_276;
            }
            v296 = v78.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_276;
            }
            // goto LABEL_276;
            if (Class.class == 0) {
                // goto LABEL_276;
            }
            v92 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_276;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_276;
            }
            v98 = GetStaticObjectField(Long.class);
            v92[0] = v98;
            v92[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_276;
            }
            v101 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_276;
            }
            if (Object.class == 0) {
                // goto LABEL_276;
            }
            v103 = new Object[3];
            v103[0] = v78;
            v103[1] = "U";
            v103[2] = v101;
            if (InternalUtil.class == 0) {
                // goto LABEL_276;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_276;
            }
            v293 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_276;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_276;
            }
            v293 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_276;
            }
            v109 = NewGlobalRef(v293);
            v293 = sub_46EF4360ED20(a1, 33708, v109);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = Long.valueOf();
        v23[1] = v29;
        v33 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(33709, v293))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_276;
            }
            if (lookup == 0) {
                // goto LABEL_276;
            }
            v112 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_276;
            }
            // goto LABEL_276;
            if (Class.class == 0) {
                // goto LABEL_276;
            }
            v114 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_276;
            }
            v114[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_276;
            }
            v114[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_276;
            }
            v114[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_276;
            }
            v120 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_276;
            }
            // goto LABEL_276;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_276;
            }
            if (self.findStatic == 0) {
                // goto LABEL_276;
            }
            v112.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_276;
            }
            if (Void.class == 0) {
                // goto LABEL_276;
            }
            if (Void.TYPE == 0) {
                // goto LABEL_276;
            }
            if (Class.class == 0) {
                // goto LABEL_276;
            }
            v128 = new Class[4];
            if (Object.class == 0) {
                // goto LABEL_276;
            }
            v128[0] = Object.class;
            if (Integer.class == 0) {
                // goto LABEL_276;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_276;
            }
            v128[1] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_276;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_276;
            }
            v139 = GetStaticObjectField(Long.class);
            v128[2] = v139;
            v128[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_276;
            }
            v142 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_276;
            }
            if (Object.class == 0) {
                // goto LABEL_276;
            }
            v144 = new Object[3];
            v144[0] = v112;
            v144[1] = "\u00d9";
            v144[2] = v142;
            if (InternalUtil.class == 0) {
                // goto LABEL_276;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_276;
            }
            v293 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_276;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_276;
            }
            v293 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_276;
            }
            v150 = NewGlobalRef(v293);
            v293 = sub_46EF4360ED20(a1, 33709, v150);
        }
        v36 = new Object[4];
        v36[0] = self.q;
        v40 = Integer.valueOf();
        v36[1] = v40;
        v45 = Long.valueOf();
        v36[2] = v45;
        v46 = Long.valueOf();
        v36[3] = v46;
        InternalUtil.invokeSpread();
        if (self.h != 0) {
            if (self.b != 0) {
                v294 = self.b.entrySet();
                if (NativeSupport.hasException()) {
                    // goto LABEL_276;
                }
                if (Set.class == 0) {
                    // goto LABEL_276;
                }
                if (self.iterator == 0) {
                    // goto LABEL_276;
                }
                if (v294 != 0) {
                    v294 = v294.iterator();
                    v298 = v21 ^ 0x11FA60A1992A;
                    while (1) {
                        if (self.hasNext == 0) {
                            // goto LABEL_276;
                        }
                        if (v294 == 0) {
                            // goto LABEL_273;
                        }
                        v294 = (int)(v294.hasNext());
                        if (NativeSupport.hasException()) {
                            // goto LABEL_276;
                        }
                        if (((int)v294) == 0) {
                            // goto LABEL_276;
                        }
                        if (self.next == 0) {
                            // goto LABEL_276;
                        }
                        if (v294 == 0) {
                            // goto LABEL_273;
                        }
                        v294 = v294.next();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_276;
                        }
                        if (Map.Entry.class == 0) {
                            // goto LABEL_276;
                        }
                        if ((v294 instanceof Map.Entry) == 0) {
                            // goto LABEL_97;
                        }
                        if (v21 > 0) {
                            if (v33 == 0) {
                                // goto LABEL_276;
                            }
                        }
                        if (Map.Entry.class == 0) {
                            // goto LABEL_169;
                        }
                        if (self.getValue == 0) {
                            // goto LABEL_169;
                        }
                        if (v294 == 0) {
                            // goto LABEL_164;
                        }
                        v294 = v294.getValue();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_169;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_169;
                        }
                        v69 = v294 instanceof Integer;
                        if (v69 == 0) {
                            break;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_169;
                        }
                        if (self.intValue == 0) {
                            // goto LABEL_169;
                        }
                        if (v294 == 0) {
                            // label LABEL_164:
                            // goto LABEL_167;
                        }
                        v294 = v294.intValue();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_169;
                        }
                        if (((int)v294) == v17) {
                            if (Map.Entry.class == 0) {
                                // goto LABEL_298;
                            }
                            if (self.getKey == 0) {
                                // goto LABEL_298;
                            }
                            if (v294 == 0) {
                                // goto LABEL_294;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_298;
                            }
                            if (RV.class == 0) {
                                // goto LABEL_298;
                            }
                            if ((v294.getKey() instanceof RV) == 0) {
                                // goto LABEL_296;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_298;
                            }
                            // goto LABEL_298;
                            if (Long.class == 0) {
                                // goto LABEL_298;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_298;
                            }
                            v166 = env;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_298;
                            }
                            v209 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+4);
                            v298[0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_298;
                            }
                            v210 = v294.getKey();
                            v211 = v294.getKey();
                            if ((v294.getKey()) != 0) {
                                v211[0] = /*value unresolved*/ null;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_298;
                                }
                                if (self.h != 0) {
                                    self.h[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_298;
                                    }
                                    if (iW.class == 0) {
                                        // goto LABEL_298;
                                    }
                                    if (self.p == 0) {
                                        // goto LABEL_298;
                                    }
                                    self.p(self.h);
                                    // goto LABEL_276;
                                    // label LABEL_298:
                                    v215 = NativeSupport.exceptionOccurred();
                                    // label LABEL_300:
                                    v286 = env;
                                    if (Pl.class != 0) {
                                        v202 = NativeSupport.raw(a1, v215, Pl.class);
                                        // label LABEL_302:
                                        if (v202 != 0) {
                                            // label LABEL_233:
                                            if (((int)(NativeSupport.raw(33712, v293))) == 0) {
                                                if (Object.class == 0) {
                                                    // goto LABEL_276;
                                                }
                                                if (lookup == 0) {
                                                    // goto LABEL_276;
                                                }
                                                v219 = Object.lookup();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_276;
                                                }
                                                // goto LABEL_276;
                                                if (Class.class == 0) {
                                                    // goto LABEL_276;
                                                }
                                                v221 = new Class[3];
                                                if (MethodHandles.Lookup.class == 0) {
                                                    // goto LABEL_276;
                                                }
                                                v221[0] = MethodHandles.Lookup.class;
                                                if (String.class == 0) {
                                                    // goto LABEL_276;
                                                }
                                                v221[1] = String.class;
                                                if (MethodType.class == 0) {
                                                    // goto LABEL_276;
                                                }
                                                v221[2] = MethodType.class;
                                                if (MethodType.methodType == 0) {
                                                    // goto LABEL_276;
                                                }
                                                v228 = MethodType.methodType();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_276;
                                                }
                                                // goto LABEL_276;
                                                if (MethodHandles.Lookup.class == 0) {
                                                    // goto LABEL_276;
                                                }
                                                if (self.findStatic == 0) {
                                                    // goto LABEL_276;
                                                }
                                                v219.findStatic();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_276;
                                                }
                                                // goto LABEL_276;
                                                if (Class.class == 0) {
                                                    // goto LABEL_276;
                                                }
                                                v233 = new Class[3];
                                                if (Object.class == 0) {
                                                    // goto LABEL_276;
                                                }
                                                v233[0] = Object.class;
                                                if (Long.class == 0) {
                                                    // goto LABEL_276;
                                                }
                                                if (Long.TYPE == 0) {
                                                    // goto LABEL_276;
                                                }
                                                v233[1] = Long.TYPE;
                                                v233[2] = Long.TYPE;
                                                if (MethodType.class == 0) {
                                                    // goto LABEL_276;
                                                }
                                                v242 = MethodType.methodType();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_276;
                                                }
                                                if (Object.class == 0) {
                                                    // goto LABEL_276;
                                                }
                                                v244 = new Object[3];
                                                v244[0] = v219;
                                                v244[1] = "U";
                                                v244[2] = v242;
                                                if (InternalUtil.class == 0) {
                                                    // goto LABEL_276;
                                                }
                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                    // goto LABEL_276;
                                                }
                                                v293 = InternalUtil.invokeMethodHandle();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_276;
                                                }
                                                if (InternalUtil.spreadOf == 0) {
                                                    // goto LABEL_276;
                                                }
                                                v293 = InternalUtil.spreadOf();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_276;
                                                }
                                                v250 = NewGlobalRef(v293);
                                                v293 = sub_46EF4360ED20(a1, 33712, v250);
                                            }
                                            if (Object.class == 0) {
                                                // goto LABEL_276;
                                            }
                                            v252 = new Object[3];
                                            v252[0] = v215;
                                            if (Long.class == 0) {
                                                // goto LABEL_276;
                                            }
                                            if (Long.valueOf == 0) {
                                                // goto LABEL_276;
                                            }
                                            v257 = Long.valueOf();
                                            v252[1] = v257;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_276;
                                            }
                                            v258 = Long.valueOf();
                                            v252[2] = v258;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_276;
                                            }
                                            if (InternalUtil.class == 0) {
                                                // goto LABEL_276;
                                            }
                                            if (InternalUtil.invokeSpread == 0) {
                                                // goto LABEL_276;
                                            }
                                            v262 = InternalUtil.invokeSpread();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_276;
                                            }
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_276;
                                            }
                                            if (v262 == 0) {
                                                // goto LABEL_273;
                                            }
                                            v263 = env;
                                            // goto LABEL_307;
                                        }
                                    } else {
                                        NativeSupport.raw(a1);
                                    }
                                    // label LABEL_305:
                                    v263 = env;
                                    // goto LABEL_307;
                                }
                            }
                            // label LABEL_294:
                            // label LABEL_296:
                            v284 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_298;
                            v215 = NativeSupport.raw(a1);
                            // goto LABEL_300;
                            // label LABEL_293:
                            v215 = NativeSupport.raw(a1);
                            // goto LABEL_300;
                        }
                        if (v33 != 0) {
                            if (0 >= 0xFF) {
                            } else {
                                ++v59;
                            }
                            continue;
                        }
                        // goto LABEL_276;
                    }
                    // label LABEL_167:
                    v157 = env;
                    if (ClassCastException.class != 0) {
                        NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
                        // label LABEL_169:
                        v158 = NativeSupport.exceptionOccurred();
                    } else {
                        v158 = NativeSupport.raw(a1);
                    }
                    v161 = env;
                    if (Pl.class != 0) {
                        if ((NativeSupport.raw(a1, v158, Pl.class)) == 0) {
                            v202 = v158 instanceof Pl;
                            // goto LABEL_302;
                        }
                        if (((int)(NativeSupport.raw(33711, v293))) != 0) {
                            // goto LABEL_280;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_298;
                        }
                        if (lookup == 0) {
                            // goto LABEL_298;
                        }
                        v164 = Object.lookup();
                        // goto LABEL_298;
                        v166 = env;
                        if (Class.class == 0) {
                            // goto LABEL_293;
                        }
                        v167 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v166 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_293;
                        }
                        NativeSupport.raw(a1, v167, 0, MethodHandles.Lookup.class);
                        v166 = env;
                        if (String.class == 0) {
                            // goto LABEL_293;
                        }
                        NativeSupport.raw(a1, v167, 1, String.class);
                        v166 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_293;
                        }
                        NativeSupport.raw(a1, v167, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_298;
                        }
                        v174 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_298;
                        }
                        // goto LABEL_298;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_298;
                        }
                        v176 = env;
                        if (self.findStatic == 0) {
                            v215 = NativeSupport.raw(a1);
                            // goto LABEL_300;
                        }
                        v288 = NativeSupport.raw(a1, aBxes);
                        v164.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_298;
                        }
                        v182 = env;
                        v183 = NativeSupport.raw(a1, 3, Class.class, 0, v288, v174, MethodHandles.Lookup.class, v293);
                        v182 = env;
                        NativeSupport.raw(a1, v183, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_201;
                        }
                        v188 = env;
                        if (Long.TYPE == 0) {
                            v201 = NativeSupport.raw(a1);
                            // goto LABEL_231;
                        }
                        v190 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v183[1] = v190;
                        v183[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_201;
                        }
                        v193 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_201;
                        }
                        v182 = env;
                        v195 = NativeSupport.raw(a1, 3, Object.class, 0, v183);
                        v195[0] = v164;
                        v195[1] = "U";
                        v195[2] = v193;
                        // label LABEL_201:
                        v201 = NativeSupport.exceptionOccurred();
                        // label LABEL_231:
                        if ((v201 instanceof Pl) != 0) {
                            // goto LABEL_233;
                        }
                        v263 = env;
                        // label LABEL_307:
                        NativeSupport.raw(a1);
                        if (0 != 0) {
                            // goto LABEL_277;
                        }
                        return;
                        v266 = NewGlobalRef(v293);
                        v293 = sub_46EF4360ED20(a1, 33711, v266);
                        // label LABEL_280:
                        v166 = env;
                        v268 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v268[0] = v201;
                        if (Long.class == 0) {
                            // goto LABEL_298;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_298;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_298;
                        }
                        v274 = Long.valueOf();
                        v268[1] = v274;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_298;
                        }
                        v275 = Long.valueOf();
                        v268[2] = v275;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_298;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_298;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_298;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_298;
                        }
                        v279 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_298;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_298;
                        }
                        if (v279 != 0) {
                            Throw();
                            // goto LABEL_298;
                        }
                        // goto LABEL_294;
                        // goto LABEL_293;
                        v201 = NativeSupport.raw(a1);
                        // goto LABEL_231;
                        NativeSupport.exceptionOccurred();
                    } else {
                        NativeSupport.raw(a1);
                    }
                    // goto LABEL_305;
                    // goto LABEL_276;
                }
            }
            // goto LABEL_273;
        }
        // label LABEL_276:
        if (0 != 0) {
            // label LABEL_277:
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3b4a10c0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void W(Object[] arg0) {
            byte v11;
            byte v18;
            long v25;
            long v39;
            long v43;
            long v48;
            long v49;
            long v59;
            long v61;
            long v68;
            long v76;
            long v89;
            long v91;
            long v97;
            long v101;
            long v102;
            Object[] v103 = new Object[9];

        v101.m256i_i64[0] = arg0;
        v101.m256i_i32[2] = 1;
        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // goto LABEL_5;
        }
        v101.m256i_i64[0] = arg0[1];
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // label LABEL_5:
            return;
        }
        if (v101.m256i_i64[0] == 0) {
            // goto LABEL_57;
        }
        v101.m256i_i64[0] = v101.m256i_i64[0].longValue();
        v101.m256i_i64[0] = arg0;
        v101.m256i_i32[2] = 0;
        if (arg0 == 0) {
            // goto LABEL_57;
        }
        if ((v101.m256i_i32[2] >= arg0.length) || (v101.m256i_i32[2] < 0)) {
            // goto LABEL_58;
        }
        v101.m256i_i64[0] = arg0[length];
        v18 = v101.m256i_i64[0] instanceof Integer;
        if (v18 == 0) {
            // label LABEL_58:
            return;
        }
        if (v101.m256i_i64[0] == 0) {
            // goto LABEL_57;
        }
        v101.m256i_i32[0] = v101.m256i_i64[0].intValue();
        v25 = iW.a ^ v101.m256i_i64[0];
        v101.m256i_i64[0] = v25 ^ 0x31042F168C4D;
        v101.m256i_i64[1] = v101.m256i_i32[0] | 0x310400000000;
        v101.m256i_i32[4] = 2;
        v101.m256i_i64[2] = new Object[v101.m256i_u32[4]];
        if (v101.m256i_i64[2] == 0) {
            return;
        }
        *(v101.m256i_u64[2]) = *(v101.m256i_u64[1]);
        v101.m256i_i64[1] = v101.m256i_i64[3];
        v101.m256i_i64[2] = v101.m256i_i64[3];
        v101.m256i_i64[3] = v101.m256i_i64[2];
        v101.m256i_i64[3] = Integer.valueOf(v101.m256i_u64[3]);
        v102 = 1;
        v101.m256i_i64[3] = v102;
        if (v101.m256i_i64[2] == 0) {
            // goto LABEL_57;
        }
        v101.m256i_i64[2][0] = /*value unresolved*/ null;
        *(v101.m256i_u64[1]) = *v101.m256i_i8;
        v101.m256i_i64[0] = v101.m256i_i64[2];
        *(v101.m256i_u64[2]) = *(v101.m256i_u64[1]);
        v101.m256i_i64[1] = v101.m256i_i64[3];
        v101.m256i_i64[2] = Long.valueOf(v101.m256i_u64[2]);
        v101.m256i_i32[6] = 0;
        v101.m256i_i64[2] = v101.m256i_i64[3];
        v101.m256i_i64[3] = v101.m256i_i64[2];
        v101.m256i_i64[1][0] = /*value unresolved*/ null;
        if (self == 0) {
            // label LABEL_57:
            // goto LABEL_58;
        }
        self.s(v101);
        v101.m256i_i32[0] = 2;
        v101.m256i_i64[1] = 0xED6BDDF310AED1C1;
        v101.m256i_i64[2] = v25;
        if (((int)(NativeSupport.raw(33713, stack))) == 0) {
            v59 = Object.lookup();
            return;
            v61 = new Class[3];
            v61[0] = MethodHandles.Lookup.class;
            v61[1] = String.class;
            v61[2] = MethodType.class;
            v68 = MethodType.methodType();
            return;
            v59.findStatic();
            v76 = new Class[4];
            v76[0] = Object.class;
            v76[1] = Integer.TYPE;
            v76[2] = Long.TYPE;
            v76[3] = Long.TYPE;
            v89 = MethodType.methodType();
            v91 = new Object[3];
            v91[0] = v59;
            v91[1] = "\u00d9";
            v91[2] = v89;
            v97 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v39 = new Object[4];
        v39[0] = self.q;
        v43 = Integer.valueOf();
        v39[1] = v43;
        v48 = Long.valueOf();
        v39[2] = v48;
        v49 = Long.valueOf();
        v39[3] = v49;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3b4a2280  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void p(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x3, CallBooleanMethodA x2, CallNonvirtualVoidMethodA x3, CallObjectMethodA x1, CallStaticFloatMethodA x1, CallStaticObjectMethodA x2, CallVoidMethodA x3, ExceptionCheck x603, ExceptionClear x1827, ExceptionOccurred x1827, GetArrayLength x26, GetBooleanField x3, GetObjectArrayElement x3, GetObjectField x6, GetStaticLongField x1, GetStaticObjectField x160, IsInstanceOf x1803, IsSameObjec
        return;
    }

    // native EA: 0x46ef3b4f1160  (([Ljava/lang/Object;)F)
    // lift confidence: low
    private static float o(Object[] arg0) {
        // assembly fallback; JNI calls observed: ExceptionCheck x193, ExceptionClear x23, ExceptionOccurred x37, GetArrayLength x3, GetObjectArrayElement x3, GetStaticLongField x1, GetStaticObjectField x42, IsInstanceOf x22, NewGlobalRef x19, NewObjectArray x76, NewStringUTF x38, PopLocalFrame x1, SetObjectArrayElement x222, Throw x8, ThrowNew x6
        // no recoverable value in 0-byte assembly body; defaulted
        return 0.0f;
    }

    // native EA: 0x46ef3b4fc780  ((J)V)
    // lift confidence: medium
     void o(long arg0) {
            long v9;
            long v17;
            long v21;
            long v26;
            long v27;
            long v37;
            long v39;
            long v46;
            long v54;
            long v67;
            long v69;
            long v75;
            long v78;

        v9 = iW.a ^ arg0;
        if (self.G == 0) {
            // goto LABEL_40;
        }
        self.G.Z(0);
        if (self == 0) {
        }
        if (self.R != 0) {
            self.R.Z(0);
            self.K = 0;
            if (((int)(NativeSupport.raw(33783, v78))) == 0) {
                v37 = Object.lookup();
                return;
                v39 = new Class[3];
                v39[0] = MethodHandles.Lookup.class;
                v39[1] = String.class;
                v39[2] = MethodType.class;
                v46 = MethodType.methodType();
                return;
                v37.findStatic();
                v54 = new Class[4];
                v54[0] = Object.class;
                v54[1] = Integer.TYPE;
                v54[2] = Long.TYPE;
                v54[3] = Long.TYPE;
                v67 = MethodType.methodType();
                v69 = new Object[3];
                v69[0] = v37;
                v69[1] = "\u00d9";
                v69[2] = v67;
                v78 = InternalUtil.invokeMethodHandle();
                v78 = InternalUtil.spreadOf();
                v75 = NewGlobalRef(v78);
                v78 = sub_46EF4360ED20(env, 33783, v75);
            }
            v17 = new Object[4];
            v17[0] = self.y;
            v21 = Integer.valueOf();
            v17[1] = v21;
            v26 = Long.valueOf();
            v17[2] = v26;
            v27 = Long.valueOf();
            v17[3] = v27;
            InternalUtil.invokeSpread();
        } else {
            // label LABEL_40:
        }
    }

    // native EA: 0x46ef3b4fd680  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void G(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallStaticObjectMethodA x1, CallStaticVoidMethodA x1, ExceptionCheck x181, ExceptionClear x30, ExceptionOccurred x76, GetArrayLength x2, GetObjectArrayElement x2, GetObjectField x4, GetStaticLongField x1, GetStaticObjectField x41, IsInstanceOf x30, NewGlobalRef x17, NewObjectArray x68, NewStringUTF x34, SetObjectArrayElement x202, Throw x9, ThrowNew x12
        return;
    }

    // native EA: 0x46ef3b508590  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private static void O(Object[] arg0) {
            byte v13;
            long v20;
            long v22;
            long v27;
            long v28;
            long v32;
            long v34;
            long v39;
            long v40;
            long v44;
            long v49;
            long v54;
            long v55;
            long v59;
            long v62;
            long v64;
            long v71;
            long v79;
            long v93;
            long v95;
            long v99;
            long v101;
            long v105;
            long v110;
            long v111;
            long v121;
            long v123;
            long v130;
            long v135;
            long v138;
            long v146;
            long v148;
            long v154;
            long v156;
            long v158;
            long v164;
            long v172;
            long v175;
            long v184;
            long v186;
            long v190;
            long v192;
            long v194;
            long v201;
            long v209;
            long v218;
            long v220;
            long v226;
            long v235;
            long v236;
            long v238;
            long v239;

        v239 = 1;
        if (arg0 == 0) {
            // goto LABEL_105;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_105;
        }
        if ((arg0[1] instanceof KU) == 0) {
            // goto LABEL_103;
        }
        v239 = 0;
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof bD) == 0) {
            // label LABEL_103:
            // label LABEL_104:
            // label LABEL_105:
            return;
        }
        v239 = 2;
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        v13 = arg0[2] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_104;
        }
        if (arg0[2] == 0) {
            // goto LABEL_108;
        }
        v238 = arg0[2].longValue();
        v20 = iW.a ^ v238;
        if (((int)(NativeSupport.raw(33802, v235))) == 0) {
            v121 = Object.lookup();
            return;
            v123 = new Class[3];
            v123[0] = MethodHandles.Lookup.class;
            v123[1] = String.class;
            v123[2] = MethodType.class;
            v130 = MethodType.methodType();
            v121.findStatic();
            return;
            v135 = new Class[3];
            v138 = env;
            NativeSupport.raw(a1, v135, 0, Object.class);
            v135[1] = Long.TYPE;
            v135[2] = Long.TYPE;
            v146 = MethodType.methodType();
            v148 = new Object[3];
            v148[0] = v121;
            v148[1] = "\u00d9";
            v148[2] = v146;
            v235 = InternalUtil.invokeMethodHandle();
            v235 = InternalUtil.spreadOf();
            v154 = NewGlobalRef(v235);
            v235 = sub_46EF4360ED20(a1, 33802, v154);
        }
        v22 = new Object[3];
        v22[0] = arg0[0];
        v27 = Long.valueOf();
        v22[1] = v27;
        v28 = Long.valueOf();
        v22[2] = v28;
        v32 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(33803, v235))) == 0) {
            v156 = Object.lookup();
            return;
            v158 = new Class[3];
            v158[0] = MethodHandles.Lookup.class;
            v158[1] = String.class;
            v158[2] = MethodType.class;
            v164 = MethodType.methodType();
            return;
            v156.findStatic();
            v172 = new Class[3];
            v175 = env;
            NativeSupport.raw(a1, v172, 0, Object.class);
            v172[1] = Long.TYPE;
            v172[2] = Long.TYPE;
            v184 = MethodType.methodType();
            v186 = new Object[3];
            v186[0] = v156;
            v186[1] = "\u00d9";
            v186[2] = v184;
            v235 = InternalUtil.invokeMethodHandle();
            v235 = InternalUtil.spreadOf();
            v190 = NewGlobalRef(v235);
            v235 = sub_46EF4360ED20(a1, 33803, v190);
        }
        v34 = new Object[3];
        v34[0] = arg0[1];
        v39 = Long.valueOf();
        v34[1] = v39;
        v40 = Long.valueOf();
        v34[2] = v40;
        v44 = InternalUtil.invokeSpread();
        v239 = v44.intValue();
        if (v32 == 0) {
            // label LABEL_108:
            // goto LABEL_109;
        }
        v238 = v32.get(v239);
        if ((v238 instanceof RV) == 0) {
            // label LABEL_109:
            return;
        }
        if (((int)(NativeSupport.raw(33804, v235))) == 0) {
            v192 = Object.lookup();
            return;
            v194 = new Class[3];
            v194[0] = MethodHandles.Lookup.class;
            v194[1] = String.class;
            v194[2] = MethodType.class;
            v201 = MethodType.methodType();
            return;
            v192.findStatic();
            v209 = new Class[3];
            v209[0] = Object.class;
            v209[1] = Long.TYPE;
            v209[2] = Long.TYPE;
            v218 = MethodType.methodType();
            v220 = new Object[3];
            v220[0] = v192;
            v220[1] = "\u00d9";
            v220[2] = v218;
            v235 = InternalUtil.invokeMethodHandle();
            v235 = InternalUtil.spreadOf();
            v226 = NewGlobalRef(v235);
            v235 = sub_46EF4360ED20(a1, 33804, v226);
        }
        v49 = new Object[3];
        v49[0] = arg0[1];
        v54 = Long.valueOf();
        v49[1] = v54;
        v55 = Long.valueOf();
        v49[2] = v55;
        v59 = InternalUtil.invokeSpread();
        v239 = v59.intValue();
        if (((int)(NativeSupport.raw(33805, v235))) == 0) {
            v62 = Object.lookup();
            return;
            v64 = new Class[3];
            v64[0] = MethodHandles.Lookup.class;
            v64[1] = String.class;
            v64[2] = MethodType.class;
            v71 = MethodType.methodType();
            return;
            v236 = v62.findStatic();
            v79 = new Class[5];
            v79[0] = Object.class;
            v79[1] = Object.class;
            v79[2] = Integer.TYPE;
            v79[3] = Long.TYPE;
            v79[4] = Long.TYPE;
            v93 = MethodType.methodType();
            v95 = new Object[3];
            v95[0] = v62;
            v95[1] = "\u00d9";
            v95[2] = v93;
            v235 = InternalUtil.invokeMethodHandle();
            v235 = InternalUtil.spreadOf();
            v99 = NewGlobalRef(v235);
            v235 = sub_46EF4360ED20(a1, 33805, v99);
        }
        v101 = new Object[5];
        v101[0] = arg0[0];
        v101[1] = v238;
        v105 = Integer.valueOf();
        v101[2] = v105;
        v110 = Long.valueOf();
        v101[3] = v110;
        v111 = Long.valueOf();
        v101[4] = v111;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3b50aed0  ((JLa/bD;La/RV;)V)
    // lift confidence: medium
    private static void lambda$openItem$1(long arg0, bD arg1, RV arg2) {
            long v11;
            long v17;
            long v18;
            long v23;
            long v25;
            long v32;
            long v41;
            long v44;
            long v50;
            long v54;
            long v56;
            long v62;
            long v66;

        if (((int)(NativeSupport.raw(33806, v66))) == 0) {
            v23 = Object.lookup();
            return;
            v25 = new Class[3];
            v25[0] = MethodHandles.Lookup.class;
            v25[1] = String.class;
            v25[2] = MethodType.class;
            v32 = MethodType.methodType();
            v23.findStatic();
            v41 = new Class[4];
            v41[0] = Object.class;
            v44 = env;
            NativeSupport.raw(a1, v41, 1, Object.class);
            v50 = GetStaticObjectField(Long.class);
            v41[2] = v50;
            v41[3] = Long.TYPE;
            v54 = MethodType.methodType();
            v56 = new Object[3];
            v56[0] = v23;
            v56[1] = "\u00d9";
            v56[2] = v54;
            v66 = InternalUtil.invokeMethodHandle();
            v66 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v66);
            v66 = sub_46EF4360ED20(a1, 33806, v62);
        }
        v11 = new Object[4];
        v11[0] = arg1;
        v11[1] = arg2;
        v17 = Long.valueOf();
        v11[2] = v17;
        v18 = Long.valueOf();
        v11[3] = v18;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3b50b860  ((JLa/bD;La/RV;Ljava/lang/String;I)V)
    // lift confidence: medium
    private static void lambda$openItem$0(long arg0, bD arg1, RV arg2, String arg3, int arg4) {
            long v12;
            long v17;
            long v22;
            long v23;
            long v28;
            long v30;
            long v37;
            long v46;
            long v49;
            long v59;
            long v63;
            long v65;
            long v71;
            long v75;

        if (((int)(NativeSupport.raw(33807, v75))) == 0) {
            v28 = Object.lookup();
            return;
            v30 = new Class[3];
            v30[0] = MethodHandles.Lookup.class;
            v30[1] = String.class;
            v30[2] = MethodType.class;
            v37 = MethodType.methodType();
            v28.findStatic();
            v46 = new Class[6];
            v46[0] = Object.class;
            v46[1] = Object.class;
            v49 = env;
            NativeSupport.raw(a1, v46, 2, Object.class);
            v46[3] = Integer.TYPE;
            v59 = GetStaticObjectField(Long.class);
            v46[4] = v59;
            v46[5] = Long.TYPE;
            v63 = MethodType.methodType();
            v65 = new Object[3];
            v65[0] = v28;
            v65[1] = "\u00d9";
            v65[2] = v63;
            v75 = InternalUtil.invokeMethodHandle();
            v75 = InternalUtil.spreadOf();
            v71 = NewGlobalRef(v75);
            v75 = sub_46EF4360ED20(a1, 33807, v71);
        }
        v12 = new Object[6];
        v12[0] = arg1;
        v12[1] = arg2;
        v12[2] = arg3;
        v17 = Integer.valueOf();
        v12[3] = v17;
        v22 = Long.valueOf();
        v12[4] = v22;
        v23 = Long.valueOf();
        v12[5] = v23;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3b50c360  ((La/RV;)Ljava/lang/Integer;)
    // lift confidence: high
    private Integer lambda$refresh$0(RV arg0) {
            return self.s = (int)self;
    }

    // native EA: 0x46ef3b50c550  ((JLjava/lang/ref/WeakReference;La/bD;I)V)
    // lift confidence: low
    private static void lambda$open$0(long arg0, WeakReference arg1, bD arg2, int arg3) {
            long v12;
            long v14;
            long v19;
            long v20;
            long v24;
            long v28;
            int v29;
            long v35;
            long v38;
            long v40;
            long v43;
            long v49;
            long v52;
            long v58;
            long v61;
            long v63;
            long v69;
            long v74;
            long v75;
            long v78;
            long v81;
            long v82;
            long v88;
            long v89;
            long v93;
            byte v94;
            long v96;
            long v97;
            long v99;
            long v102;
            long v106;
            long v108;
            long v113;
            long v114;
            long v119;
            long v121;
            long v124;
            long v125;
            long v127;
            long v129;
            long v134;
            long v135;
            long v139;
            long v140;
            long v144;
            long v146;
            long v153;
            long v158;
            long v167;
            long v169;
            long v175;
            long v177;
            long v179;
            long v185;
            long v189;
            long v193;
            long v194;
            long v195;

        v195 = arg3 | ((long)(arg0 << 32));
        v12 = v195 ^ iW.a;
        if (((int)(NativeSupport.raw(33808, v194))) == 0) {
            v38 = Object.lookup();
            return;
            v40 = new Class[3];
            v43 = env;
            NativeSupport.raw(a1, v40, 0, MethodHandles.Lookup.class);
            v40[1] = String.class;
            v40[2] = MethodType.class;
            v49 = MethodType.methodType();
            v193 = v38.findStatic();
            return;
            v52 = new Class[2];
            v58 = GetStaticObjectField(Long.class);
            v52[0] = v58;
            v52[1] = Long.TYPE;
            v61 = MethodType.methodType();
            v63 = new Object[3];
            v63[0] = v38;
            v63[1] = "U";
            v63[2] = v61;
            v194 = InternalUtil.invokeMethodHandle();
            v194 = InternalUtil.spreadOf();
            v69 = NewGlobalRef(v194);
            v194 = sub_46EF4360ED20(a1, 33808, v69);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        if (arg1 == 0) {
            // goto LABEL_133;
        }
        if ((arg1.get() instanceof iW) == 0) {
            // goto LABEL_134;
        }
        v28 = arg1.get();
        v195 = arg1.get();
        if ((v24 != 0) && ((arg1.get()) == 0)) {
            return;
        }
        if (arg0 > 0) {
            v29 = -(arg0 != 1);
        }
        if (arg0 <= 0) {
            // goto LABEL_39;
        }
        if (v24 == 0) {
            // label LABEL_33:
            return;
            v35 = Long.valueOf(v12 ^ 0xEAB6EE8C39B);
        // [invalid target] v12 ^ 0xEAB6EE8C39B[0] = /*value unresolved*/ null;
            // label LABEL_39:
            if (v195 != 0) {
                v195.g(v12 ^ 0xEAB6EE8C39B);
                return;
            }
            // label LABEL_133:
            // label LABEL_134:
            return;
        }
        if (v28 != 0) {
            // goto LABEL_28;
        }
        v74 = env;
        if (NullPointerException.class == 0) {
            v75 = NativeSupport.raw(a1);
            // label LABEL_73:
            v78 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v75, Pl.class)) == 0) {
                    v94 = v75 instanceof Pl;
                    // label LABEL_119:
                    if (v94 != 0) {
                        // label LABEL_121:
                        if (((int)(NativeSupport.raw(33811, v194))) == 0) {
                            v144 = Object.lookup();
                            return;
                            v146 = new Class[3];
                            v146[0] = MethodHandles.Lookup.class;
                            v146[1] = String.class;
                            v146[2] = MethodType.class;
                            v153 = MethodType.methodType();
                            return;
                            v144.findStatic();
                            return;
                            v158 = new Class[3];
                            v158[0] = Object.class;
                            v158[1] = Long.TYPE;
                            v158[2] = Long.TYPE;
                            v167 = MethodType.methodType();
                            v169 = new Object[3];
                            v169[0] = v144;
                            v169[1] = "U";
                            v169[2] = v167;
                            v194 = InternalUtil.invokeMethodHandle();
                            v194 = InternalUtil.spreadOf();
                            v175 = NewGlobalRef(v194);
                            v194 = sub_46EF4360ED20(a1, 33811, v175);
                        }
                        v129 = new Object[3];
                        v129[0] = v75;
                        v134 = Long.valueOf();
                        v129[1] = v134;
                        v135 = Long.valueOf();
                        v129[2] = v135;
                        v139 = InternalUtil.invokeSpread();
                        if (v139 == 0) {
                            // goto LABEL_133;
                        }
                        v140 = env;
                        // label LABEL_166:
                        NativeSupport.raw(a1);
                        return;
                    }
                    // label LABEL_165:
                    v140 = env;
                    // goto LABEL_166;
                }
                if (((int)(NativeSupport.raw(33810, v194))) != 0) {
                    // label LABEL_76:
                    v81 = env;
                    v82 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v82[0] = v75;
                    v88 = Long.valueOf();
                    v82[1] = v88;
                    v89 = Long.valueOf();
                    v82[2] = v89;
                    v93 = InternalUtil.invokeSpread();
                    if (v93 != 0) {
                        Throw();
                    } else {
                        v177 = env;
                        if (NullPointerException.class == 0) {
                            v97 = NativeSupport.raw(a1);
                            // goto LABEL_117;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_95;
                    // goto LABEL_116;
                }
                // label LABEL_95:
                v97 = NativeSupport.exceptionOccurred();
                // label LABEL_117:
                v127 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_165;
                }
                v94 = NativeSupport.raw(a1, v97, Pl.class);
                // goto LABEL_119;
                v81 = env;
                if (Class.class == 0) {
                    // goto LABEL_116;
                }
                v99 = NativeSupport.raw(a1, 3, Class.class, 0);
                v81 = env;
                // label LABEL_116:
                v97 = NativeSupport.raw(a1);
                // goto LABEL_117;
                NativeSupport.raw(a1, v99, 2, v102);
                if (methodType == 0) {
                    // goto LABEL_95;
                }
                v106 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_95;
                }
                // goto LABEL_95;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_95;
                }
                v108 = env;
                if (self.findStatic == 0) {
                    v97 = NativeSupport.raw(a1);
                    // goto LABEL_117;
                }
                v189 = NativeSupport.raw(a1, aBxes);
                v96.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_95;
                }
                v113 = env;
                v114 = NativeSupport.raw(a1, 3, Class.class, 0, v189, v106);
                v113 = env;
                NativeSupport.raw(a1, v114, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_115;
                }
                v119 = env;
                if (Long.TYPE == 0) {
                    v125 = NativeSupport.raw(a1);
                    // goto LABEL_181;
                }
                v121 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v114[1] = v121;
                v114[2] = Long.TYPE;
                // label LABEL_115:
                // label LABEL_181:
                if ((v125 instanceof Pl) == 0) {
                    v140 = env;
                    // goto LABEL_166;
                }
                // goto LABEL_121;
                v113 = env;
                v179 = NativeSupport.raw(a1, 3, Object.class, 0, v114);
                v179[0] = v96;
                v179[1] = "U";
                v179[2] = v124;
                v194 = InternalUtil.invokeMethodHandle();
                v194 = InternalUtil.spreadOf();
                v185 = NewGlobalRef(v194);
                v194 = sub_46EF4360ED20(a1, 33810, v185);
                // goto LABEL_76;
                // goto LABEL_115;
                v125 = NativeSupport.raw(a1);
                // goto LABEL_181;
                NativeSupport.exceptionOccurred();
            } else {
                NativeSupport.raw(a1);
            }
            // goto LABEL_165;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_28:
        if ((jni_c0(a1, v125.h)) == 0) {
            return;
        }
        // goto LABEL_33;
        v75 = NativeSupport.exceptionOccurred();
        // goto LABEL_73;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3b50e620  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3b50e630  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x462A;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (iW.e == 0) {
            // goto LABEL_206;
        }
        v158 = iW.e.get(v9);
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
        if (iW.c == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= iW.c.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(iW.c, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(iW.c, v40, 2);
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
        if (iW.f == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = iW.f.get(v158);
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
            if (((int)(NativeSupport.raw(33812, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 33812, v119);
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
            if (((int)(NativeSupport.raw(33813, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 33813, v125);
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
                        if (((int)(NativeSupport.raw(33814, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x570069002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 33814, v155);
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
            if (iW.class == 0) {
                // goto LABEL_185;
            }
            if (iW.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (iW.f == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, iW.class, iW.f);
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
        if (iW.e == 0) {
            // goto LABEL_206;
        }
        v158 = iW.e.putIfAbsent(v9);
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

    // native EA: 0x46ef3b510910  ((IJIIJ)I)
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

    // native EA: 0x46ef3b5109e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = iW.a(v73);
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

    // native EA: 0x46ef3b5115e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (iW.class == 0) {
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
        if (((int)(NativeSupport.raw(33815, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 33815, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(33816, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 33816, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(33817, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 33817, v86);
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

    // native EA: 0x46ef3b512850  ((JJ)I)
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
        if (iW.class == 0) {
            // goto LABEL_138;
        }
        if (iW.j == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (iW.j == 0) {
            // goto LABEL_135;
        }
        if (v6 >= iW.j.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (iW.j[0] != 0) {
            // goto LABEL_7;
        }
        if (iW.class == 0) {
            // goto LABEL_138;
        }
        if (iW.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (iW.g == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= iW.g.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((iW.g[0] != 0) && ((iW.g[0] instanceof String) != 0)) {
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
                    v62 = ((-26) + ((v5 >> 35) & 0x7F)) + ((((-26) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = iW.g[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (iW.g[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = iW.g[0].toCharArray();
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
                        if (iW.class == 0) {
                            break;
                        }
                        if (iW.j == 0) {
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
                        if (iW.j == 0) {
                            // goto LABEL_135;
                        }
                        iW.j[(int)v6] = v50;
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

    // native EA: 0x46ef3b513710  (()V)
    // lift confidence: low
    private static void a() {
            long v39;
            long v41;
            long v50;
            long v52;
            long v54;
            long v56;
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
            long v82;
            long v84;
            long v85;
            long v87;
            long v88;
            long v90;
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
            long v348;
            long v349;
            long v350;
            long v351;
            long v352;
            long v353;
            long v354;
            long v355;
            long v356;
            long v357;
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
            Object[] v535 = new Object[3];
            Object[] v538 = new Object[3];
            Object[] v540 = new Object[3];
            Object[] v542 = new Object[4];
            Object[] v544 = new Object[4];
            Object[] v546 = new Object[5];
            Object[] v549 = new Object[5];
            Object[] v552 = new Object[5];
            Object[] v555 = new Object[6];
            Object[] v558 = new Object[6];
            Object[] v561 = new Object[4];
            Object[] v563 = new Object[5];
            Object[] v565 = new Object[8];
            Object[] v578 = new Object[8];
            Object[] v581 = new Object[8];
            Object[] v584 = new Object[8];
            Object[] v587 = new Object[8];
            Object[] v590 = new Object[8];
            Object[] v593 = new Object[8];
            Object[] v606 = new Object[8];
            Object[] v609 = new Object[8];
            Object[] v612 = new Object[8];
            Object[] v615 = new Object[8];
            Object[] v618 = new Object[8];
            Object[] v621 = new Object[8];
            Object[] v624 = new Object[8];
            Object[] v627 = new Object[8];
            Object[] v630 = new Object[8];
            Object[] v643 = new Object[8];
            Object[] v646 = new Object[4];
            Object[] v647 = new Object[4];
            Object[] v648 = new Object[6];
            Object[] v649 = new Object[6];
            Object[] v650 = new Object[6];
            Object[] v651 = new Object[6];
            Object[] v652 = new Object[6];
            Object[] v653 = new Object[6];
            Object[] v654 = new Object[6];
            Object[] v655 = new Object[6];
            Object[] v656 = new Object[6];
            Object[] v657 = new Object[6];
            Object[] v658 = new Object[6];
            Object[] v659 = new Object[6];
            Object[] v660 = new Object[6];
            Object[] v661 = new Object[6];
            Object[] v662 = new Object[11];
            Object[] v664 = new Object[11];
            Object[] v666 = new Object[14];

        if (((int)(NativeSupport.raw(33818, v424))) != 0) {
            if (iW.g != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v54 = NativeSupport.newString(&0x3C003E00370023);
            v424 = v54.intern();
            v56 = NewGlobalRef(v424);
            v424 = sub_46EF4360ED20(env, 33818, v56);
            if (iW.g != 0) {
                // label LABEL_7:
                iW.g[0] = v424;
                iW.g[1] = Integer.TYPE;
                if (((int)(NativeSupport.raw(33819, v423))) != 0) {
                    if (iW.j != 0) {
                        // goto LABEL_17;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v58 = NativeSupport.newString(stack);
                    v423 = v58.intern();
                    v60 = NewGlobalRef(v423);
                    v423 = sub_46EF4360ED20(env, 33819, v60);
                    if (iW.j != 0) {
                        // label LABEL_17:
                        iW.j[1] = v423;
                        if (((int)(NativeSupport.raw(33820, v422))) != 0) {
                        } else {
                            __rdtsc();
                            v61 = NativeSupport.newString(&0x5007600030030);
                            v422 = v61.intern();
                            v63 = NewGlobalRef(v422);
                            v422 = sub_46EF4360ED20(env, 33820, v63);
                        }
                        iW.g[2] = v422;
                        if (((int)(NativeSupport.raw(33821, v421))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v64 = NativeSupport.newString(&0x7E0008000E006F);
                            v421 = v64.intern();
                            v66 = NewGlobalRef(v421);
                            v421 = sub_46EF4360ED20(env, 33821, v66);
                        }
                        iW.g[3] = v421;
                        if (((int)(NativeSupport.raw(33822, v420))) != 0) {
                        } else {
                            __rdtsc();
                            v67 = NativeSupport.newString(&0x400010001C0025);
                            v420 = v67.intern();
                            v69 = NewGlobalRef(v420);
                            v420 = sub_46EF4360ED20(env, 33822, v69);
                        }
                        iW.g[4] = v420;
                        if (((int)(NativeSupport.raw(33823, v419))) != 0) {
                        } else {
                            __rdtsc();
                            v70 = NativeSupport.newString(&0x75003D003F0074);
                            v419 = v70.intern();
                            v72 = NewGlobalRef(v419);
                            v419 = sub_46EF4360ED20(env, 33823, v72);
                        }
                        iW.g[5] = v419;
                        if (((int)(NativeSupport.raw(33824, v418))) != 0) {
                        } else {
                            __rdtsc();
                            v73 = NativeSupport.newString(&0x4E003400710015);
                            v418 = v73.intern();
                            v75 = NewGlobalRef(v418);
                            v418 = sub_46EF4360ED20(env, 33824, v75);
                        }
                        iW.g[6] = v418;
                        if (((int)(NativeSupport.raw(33825, v417))) != 0) {
                        } else {
                            __rdtsc();
                            v76 = NativeSupport.newString(&0xF0028003A0015);
                            v417 = v76.intern();
                            v78 = NewGlobalRef(v417);
                            v417 = sub_46EF4360ED20(env, 33825, v78);
                        }
                        iW.g[7] = v417;
                        iW.g[8] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(33826, v416))) != 0) {
                            if (iW.j != 0) {
                                // label LABEL_45:
                                iW.j[8] = v416;
                                if (((int)(NativeSupport.raw(33827, v415))) != 0) {
                                } else {
                                    __rdtsc();
                                    v82 = NativeSupport.newString(&0x580029002B006B);
                                    v415 = v82.intern();
                                    v84 = NewGlobalRef(v415);
                                    v415 = sub_46EF4360ED20(env, 33827, v84);
                                }
                                iW.g[9] = v415;
                                if (((int)(NativeSupport.raw(33828, v414))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v85 = NativeSupport.newString(stack);
                                    v414 = v85.intern();
                                    v87 = NewGlobalRef(v414);
                                    v414 = sub_46EF4360ED20(env, 33828, v87);
                                }
                                iW.g[10] = v414;
                                if (((int)(NativeSupport.raw(33829, v413))) != 0) {
                                } else {
                                    __rdtsc();
                                    v88 = NativeSupport.newString(&0x6E007C003C005D);
                                    v413 = v88.intern();
                                    v90 = NewGlobalRef(v413);
                                    v413 = sub_46EF4360ED20(env, 33829, v90);
                                }
                                iW.g[11] = v413;
                                iW.g[12] = Float.TYPE;
                                if (((int)(NativeSupport.raw(33830, v412))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v39 = NativeSupport.newString(stack);
                                    v412 = v39.intern();
                                    v41 = NewGlobalRef(v412);
                                    v412 = sub_46EF4360ED20(env, 33830, v41);
                                }
                                if (iW.j != 0) {
                                    iW.j[12] = v412;
                                    iW.g[13] = Void.TYPE;
                                    if (((int)(NativeSupport.raw(33831, v411))) == 0) {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v50 = NativeSupport.newString(stack);
                                        v411 = v50.intern();
                                        v52 = NewGlobalRef(v411);
                                        v411 = sub_46EF4360ED20(env, 33831, v52);
                                    }
                                    if (iW.j != 0) {
                                        iW.j[13] = v411;
                                        if (((int)(NativeSupport.raw(33832, v410))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v91 = NativeSupport.newString(&0x2F00200007003A);
                                            v410 = v91.intern();
                                            v93 = NewGlobalRef(v410);
                                            v410 = sub_46EF4360ED20(env, 33832, v93);
                                        }
                                        iW.g[14] = v410;
                                        if (((int)(NativeSupport.raw(33833, v409))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v95 = NativeSupport.newString(stack);
                                            v409 = v95.intern();
                                            v97 = NewGlobalRef(v409);
                                            v409 = sub_46EF4360ED20(env, 33833, v97);
                                        }
                                        iW.g[15] = v409;
                                        if (((int)(NativeSupport.raw(33834, v408))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v99 = NativeSupport.newString(&0x5D00660060005D);
                                            v408 = v99.intern();
                                            v101 = NewGlobalRef(v408);
                                            v408 = sub_46EF4360ED20(env, 33834, v101);
                                        }
                                        iW.g[16] = v408;
                                        if (((int)(NativeSupport.raw(33835, v407))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v103 = NativeSupport.newString(stack);
                                            v407 = v103.intern();
                                            v105 = NewGlobalRef(v407);
                                            v407 = sub_46EF4360ED20(env, 33835, v105);
                                        }
                                        iW.g[17] = v407;
                                        if (((int)(NativeSupport.raw(33837, v406))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v107 = NativeSupport.newString(&0x1C003B00250057);
                                            v406 = v107.intern();
                                            v109 = NewGlobalRef(v406);
                                            v406 = sub_46EF4360ED20(env, 33837, v109);
                                        }
                                        iW.g[18] = v406;
                                        if (((int)(NativeSupport.raw(33838, v405))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v111 = NativeSupport.newString(&5832719);
                                            v405 = v111.intern();
                                            v113 = NewGlobalRef(v405);
                                            v405 = sub_46EF4360ED20(env, 33838, v113);
                                        }
                                        iW.g[19] = v405;
                                        if (((int)(NativeSupport.raw(33839, v404))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v115 = NativeSupport.newString(&0x6007F0028001A);
                                            v404 = v115.intern();
                                            v117 = NewGlobalRef(v404);
                                            v404 = sub_46EF4360ED20(env, 33839, v117);
                                        }
                                        iW.g[20] = v404;
                                        if (((int)(NativeSupport.raw(33840, v403))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v119 = NativeSupport.newString(&0x15004C00290020);
                                            v403 = v119.intern();
                                            v121 = NewGlobalRef(v403);
                                            v403 = sub_46EF4360ED20(env, 33840, v121);
                                        }
                                        iW.g[21] = v403;
                                        if (((int)(NativeSupport.raw(33841, v402))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v123 = NativeSupport.newString(&0x1B006E00050034);
                                            v402 = v123.intern();
                                            v125 = NewGlobalRef(v402);
                                            v402 = sub_46EF4360ED20(env, 33841, v125);
                                        }
                                        iW.g[22] = v402;
                                        if (((int)(NativeSupport.raw(33842, v401))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v127 = NativeSupport.newString(&0x310048003E0028);
                                            v401 = v127.intern();
                                            v129 = NewGlobalRef(v401);
                                            v401 = sub_46EF4360ED20(env, 33842, v129);
                                        }
                                        iW.g[23] = v401;
                                        if (((int)(NativeSupport.raw(33843, v400))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v131 = NativeSupport.newString(&0x2B001E00190021);
                                            v400 = v131.intern();
                                            v133 = NewGlobalRef(v400);
                                            v400 = sub_46EF4360ED20(env, 33843, v133);
                                        }
                                        iW.g[24] = v400;
                                        if (((int)(NativeSupport.raw(33844, v399))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v135 = NativeSupport.newString(stack);
                                            v399 = v135.intern();
                                            v137 = NewGlobalRef(v399);
                                            v399 = sub_46EF4360ED20(env, 33844, v137);
                                        }
                                        iW.g[25] = v399;
                                        if (((int)(NativeSupport.raw(33846, v398))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v139 = NativeSupport.newString(stack);
                                            v398 = v139.intern();
                                            v141 = NewGlobalRef(v398);
                                            v398 = sub_46EF4360ED20(env, 33846, v141);
                                        }
                                        iW.g[26] = v398;
                                        if (((int)(NativeSupport.raw(33847, v397))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v143 = NativeSupport.newString(&0x6C002000520021);
                                            v397 = v143.intern();
                                            v145 = NewGlobalRef(v397);
                                            v397 = sub_46EF4360ED20(env, 33847, v145);
                                        }
                                        iW.g[27] = v397;
                                        if (((int)(NativeSupport.raw(33849, v396))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v147 = NativeSupport.newString(stack);
                                            v396 = v147.intern();
                                            v149 = NewGlobalRef(v396);
                                            v396 = sub_46EF4360ED20(env, 33849, v149);
                                        }
                                        iW.g[28] = v396;
                                        if (((int)(NativeSupport.raw(33850, v395))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v151 = NativeSupport.newString(&1966110);
                                            v395 = v151.intern();
                                            v153 = NewGlobalRef(v395);
                                            v395 = sub_46EF4360ED20(env, 33850, v153);
                                        }
                                        iW.g[29] = v395;
                                        if (((int)(NativeSupport.raw(33851, v394))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v155 = NativeSupport.newString(&0x3C001B006A004C);
                                            v394 = v155.intern();
                                            v157 = NewGlobalRef(v394);
                                            v394 = sub_46EF4360ED20(env, 33851, v157);
                                        }
                                        iW.g[30] = v394;
                                        if (((int)(NativeSupport.raw(33853, v393))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v159 = NativeSupport.newString(&0x6A0034007F0030);
                                            v393 = v159.intern();
                                            v161 = NewGlobalRef(v393);
                                            v393 = sub_46EF4360ED20(env, 33853, v161);
                                        }
                                        iW.g[31] = v393;
                                        if (((int)(NativeSupport.raw(33854, v392))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v163 = NativeSupport.newString(&0x5D002F0016006E);
                                            v392 = v163.intern();
                                            v165 = NewGlobalRef(v392);
                                            v392 = sub_46EF4360ED20(env, 33854, v165);
                                        }
                                        iW.g[32] = v392;
                                        if (((int)(NativeSupport.raw(33855, v391))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v167 = NativeSupport.newString(&5767229);
                                            v391 = v167.intern();
                                            v169 = NewGlobalRef(v391);
                                            v391 = sub_46EF4360ED20(env, 33855, v169);
                                        }
                                        iW.g[33] = v391;
                                        if (((int)(NativeSupport.raw(33856, v390))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v171 = NativeSupport.newString(&0x60001B001D001E);
                                            v390 = v171.intern();
                                            v173 = NewGlobalRef(v390);
                                            v390 = sub_46EF4360ED20(env, 33856, v173);
                                        }
                                        iW.g[34] = v390;
                                        if (((int)(NativeSupport.raw(33857, v389))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v175 = NativeSupport.newString(&0x25006C005D0058);
                                            v389 = v175.intern();
                                            v177 = NewGlobalRef(v389);
                                            v389 = sub_46EF4360ED20(env, 33857, v177);
                                        }
                                        iW.g[35] = v389;
                                        if (((int)(NativeSupport.raw(33858, v388))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v179 = NativeSupport.newString(&0x43002C005A002D);
                                            v388 = v179.intern();
                                            v181 = NewGlobalRef(v388);
                                            v388 = sub_46EF4360ED20(env, 33858, v181);
                                        }
                                        iW.g[36] = v388;
                                        if (((int)(NativeSupport.raw(33860, v387))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v183 = NativeSupport.newString(stack);
                                            v387 = v183.intern();
                                            v185 = NewGlobalRef(v387);
                                            v387 = sub_46EF4360ED20(env, 33860, v185);
                                        }
                                        iW.g[37] = v387;
                                        if (((int)(NativeSupport.raw(33862, v386))) != 0) {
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
                                            v187 = NativeSupport.newString(stack);
                                            v386 = v187.intern();
                                            v189 = NewGlobalRef(v386);
                                            v386 = sub_46EF4360ED20(env, 33862, v189);
                                        }
                                        iW.g[38] = v386;
                                        if (((int)(NativeSupport.raw(33863, v385))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v191 = NativeSupport.newString(stack);
                                            v385 = v191.intern();
                                            v193 = NewGlobalRef(v385);
                                            v385 = sub_46EF4360ED20(env, 33863, v193);
                                        }
                                        iW.g[39] = v385;
                                        if (((int)(NativeSupport.raw(33864, v384))) != 0) {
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
                                            v195 = NativeSupport.newString(&0x39006C004B001C);
                                            v384 = v195.intern();
                                            v197 = NewGlobalRef(v384);
                                            v384 = sub_46EF4360ED20(env, 33864, v197);
                                        }
                                        iW.g[40] = v384;
                                        if (((int)(NativeSupport.raw(33866, v383))) != 0) {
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
                                            v199 = NativeSupport.newString(stack);
                                            v383 = v199.intern();
                                            v201 = NewGlobalRef(v383);
                                            v383 = sub_46EF4360ED20(env, 33866, v201);
                                        }
                                        iW.g[41] = v383;
                                        if (((int)(NativeSupport.raw(33869, v382))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v203 = NativeSupport.newString(stack);
                                            v382 = v203.intern();
                                            v205 = NewGlobalRef(v382);
                                            v382 = sub_46EF4360ED20(env, 33869, v205);
                                        }
                                        iW.g[42] = v382;
                                        if (((int)(NativeSupport.raw(33876, v381))) != 0) {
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
                                            v207 = NativeSupport.newString(stack);
                                            v381 = v207.intern();
                                            v209 = NewGlobalRef(v381);
                                            v381 = sub_46EF4360ED20(env, 33876, v209);
                                        }
                                        iW.g[43] = v381;
                                        if (((int)(NativeSupport.raw(33877, v380))) != 0) {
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
                                            v211 = NativeSupport.newString(stack);
                                            v380 = v211.intern();
                                            v213 = NewGlobalRef(v380);
                                            v380 = sub_46EF4360ED20(env, 33877, v213);
                                        }
                                        iW.g[44] = v380;
                                        if (((int)(NativeSupport.raw(33878, v379))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v215 = NativeSupport.newString(stack);
                                            v379 = v215.intern();
                                            v217 = NewGlobalRef(v379);
                                            v379 = sub_46EF4360ED20(env, 33878, v217);
                                        }
                                        iW.g[45] = v379;
                                        if (((int)(NativeSupport.raw(33879, v378))) != 0) {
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
                                            v219 = NativeSupport.newString(stack);
                                            v378 = v219.intern();
                                            v221 = NewGlobalRef(v378);
                                            v378 = sub_46EF4360ED20(env, 33879, v221);
                                        }
                                        iW.g[46] = v378;
                                        if (((int)(NativeSupport.raw(33880, v377))) != 0) {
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
                                            v223 = NativeSupport.newString(stack);
                                            v377 = v223.intern();
                                            v225 = NewGlobalRef(v377);
                                            v377 = sub_46EF4360ED20(env, 33880, v225);
                                        }
                                        iW.g[47] = v377;
                                        if (((int)(NativeSupport.raw(33881, v376))) != 0) {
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
                                            v227 = NativeSupport.newString(stack);
                                            v376 = v227.intern();
                                            v229 = NewGlobalRef(v376);
                                            v376 = sub_46EF4360ED20(env, 33881, v229);
                                        }
                                        iW.g[48] = v376;
                                        if (((int)(NativeSupport.raw(33882, v375))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v231 = NativeSupport.newString(stack);
                                            v375 = v231.intern();
                                            v233 = NewGlobalRef(v375);
                                            v375 = sub_46EF4360ED20(env, 33882, v233);
                                        }
                                        iW.g[49] = v375;
                                        if (((int)(NativeSupport.raw(33883, v374))) != 0) {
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
                                            v235 = NativeSupport.newString(stack);
                                            v374 = v235.intern();
                                            v237 = NewGlobalRef(v374);
                                            v374 = sub_46EF4360ED20(env, 33883, v237);
                                        }
                                        iW.g[50] = v374;
                                        if (((int)(NativeSupport.raw(33884, v373))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v239 = NativeSupport.newString(stack);
                                            v373 = v239.intern();
                                            v241 = NewGlobalRef(v373);
                                            v373 = sub_46EF4360ED20(env, 33884, v241);
                                        }
                                        iW.g[51] = v373;
                                        if (((int)(NativeSupport.raw(33885, v372))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v243 = NativeSupport.newString(stack);
                                            v372 = v243.intern();
                                            v245 = NewGlobalRef(v372);
                                            v372 = sub_46EF4360ED20(env, 33885, v245);
                                        }
                                        iW.g[52] = v372;
                                        if (((int)(NativeSupport.raw(33886, v371))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v247 = NativeSupport.newString(stack);
                                            v371 = v247.intern();
                                            v249 = NewGlobalRef(v371);
                                            v371 = sub_46EF4360ED20(env, 33886, v249);
                                        }
                                        iW.g[53] = v371;
                                        if (((int)(NativeSupport.raw(33888, v370))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v251 = NativeSupport.newString(stack);
                                            v370 = v251.intern();
                                            v253 = NewGlobalRef(v370);
                                            v370 = sub_46EF4360ED20(env, 33888, v253);
                                        }
                                        iW.g[54] = v370;
                                        if (((int)(NativeSupport.raw(33889, v369))) != 0) {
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
                                            v255 = NativeSupport.newString(stack);
                                            v369 = v255.intern();
                                            v257 = NewGlobalRef(v369);
                                            v369 = sub_46EF4360ED20(env, 33889, v257);
                                        }
                                        iW.g[55] = v369;
                                        if (((int)(NativeSupport.raw(33890, v368))) != 0) {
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
                                            v259 = NativeSupport.newString(stack);
                                            v368 = v259.intern();
                                            v261 = NewGlobalRef(v368);
                                            v368 = sub_46EF4360ED20(env, 33890, v261);
                                        }
                                        iW.g[56] = v368;
                                        if (((int)(NativeSupport.raw(33892, v367))) != 0) {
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
                                            v263 = NativeSupport.newString(stack);
                                            v367 = v263.intern();
                                            v265 = NewGlobalRef(v367);
                                            v367 = sub_46EF4360ED20(env, 33892, v265);
                                        }
                                        iW.g[57] = v367;
                                        if (((int)(NativeSupport.raw(33893, v366))) != 0) {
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
                                            v267 = NativeSupport.newString(stack);
                                            v366 = v267.intern();
                                            v269 = NewGlobalRef(v366);
                                            v366 = sub_46EF4360ED20(env, 33893, v269);
                                        }
                                        iW.g[58] = v366;
                                        if (((int)(NativeSupport.raw(33894, v365))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v271 = NativeSupport.newString(stack);
                                            v365 = v271.intern();
                                            v273 = NewGlobalRef(v365);
                                            v365 = sub_46EF4360ED20(env, 33894, v273);
                                        }
                                        iW.g[59] = v365;
                                        if (((int)(NativeSupport.raw(33895, v364))) != 0) {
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
                                            v275 = NativeSupport.newString(&0xD00530048007C);
                                            v364 = v275.intern();
                                            v277 = NewGlobalRef(v364);
                                            v364 = sub_46EF4360ED20(env, 33895, v277);
                                        }
                                        iW.g[60] = v364;
                                        if (((int)(NativeSupport.raw(33896, v363))) != 0) {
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
                                            v279 = NativeSupport.newString(stack);
                                            v363 = v279.intern();
                                            v281 = NewGlobalRef(v363);
                                            v363 = sub_46EF4360ED20(env, 33896, v281);
                                        }
                                        iW.g[61] = v363;
                                        if (((int)(NativeSupport.raw(33897, v362))) != 0) {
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
                                            v283 = NativeSupport.newString(stack);
                                            v362 = v283.intern();
                                            v285 = NewGlobalRef(v362);
                                            v362 = sub_46EF4360ED20(env, 33897, v285);
                                        }
                                        iW.g[62] = v362;
                                        if (((int)(NativeSupport.raw(33898, v361))) != 0) {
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
                                            v287 = NativeSupport.newString(stack);
                                            v361 = v287.intern();
                                            v289 = NewGlobalRef(v361);
                                            v361 = sub_46EF4360ED20(env, 33898, v289);
                                        }
                                        iW.g[63] = v361;
                                        if (((int)(NativeSupport.raw(33899, v360))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v291 = NativeSupport.newString(stack);
                                            v360 = v291.intern();
                                            v293 = NewGlobalRef(v360);
                                            v360 = sub_46EF4360ED20(env, 33899, v293);
                                        }
                                        iW.g[64] = v360;
                                        if (((int)(NativeSupport.raw(33900, v359))) != 0) {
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
                                            v295 = NativeSupport.newString(stack);
                                            v359 = v295.intern();
                                            v297 = NewGlobalRef(v359);
                                            v359 = sub_46EF4360ED20(env, 33900, v297);
                                        }
                                        iW.g[65] = v359;
                                        if (((int)(NativeSupport.raw(33901, v358))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v299 = NativeSupport.newString(stack);
                                            v358 = v299.intern();
                                            v301 = NewGlobalRef(v358);
                                            v358 = sub_46EF4360ED20(env, 33901, v301);
                                        }
                                        iW.g[66] = v358;
                                        if (((int)(NativeSupport.raw(33902, v357))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v303 = NativeSupport.newString(stack);
                                            v357 = v303.intern();
                                            v305 = NewGlobalRef(v357);
                                            v357 = sub_46EF4360ED20(env, 33902, v305);
                                        }
                                        iW.g[67] = v357;
                                        if (((int)(NativeSupport.raw(33904, v356))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v307 = NativeSupport.newString(stack);
                                            v356 = v307.intern();
                                            v309 = NewGlobalRef(v356);
                                            v356 = sub_46EF4360ED20(env, 33904, v309);
                                        }
                                        iW.g[68] = v356;
                                        if (((int)(NativeSupport.raw(33908, v355))) != 0) {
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
                                            v311 = NativeSupport.newString(stack);
                                            v355 = v311.intern();
                                            v313 = NewGlobalRef(v355);
                                            v355 = sub_46EF4360ED20(env, 33908, v313);
                                        }
                                        iW.g[69] = v355;
                                        if (((int)(NativeSupport.raw(33909, v354))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v315 = NativeSupport.newString(stack);
                                            v354 = v315.intern();
                                            v317 = NewGlobalRef(v354);
                                            v354 = sub_46EF4360ED20(env, 33909, v317);
                                        }
                                        iW.g[70] = v354;
                                        if (((int)(NativeSupport.raw(33910, v353))) != 0) {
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
                                            v319 = NativeSupport.newString(stack);
                                            v353 = v319.intern();
                                            v321 = NewGlobalRef(v353);
                                            v353 = sub_46EF4360ED20(env, 33910, v321);
                                        }
                                        iW.g[71] = v353;
                                        if (((int)(NativeSupport.raw(33911, v352))) != 0) {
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
                                            v323 = NativeSupport.newString(&0x58004F00080068);
                                            v352 = v323.intern();
                                            v325 = NewGlobalRef(v352);
                                            v352 = sub_46EF4360ED20(env, 33911, v325);
                                        }
                                        iW.g[72] = v352;
                                        if (((int)(NativeSupport.raw(33912, v351))) != 0) {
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
                                            v327 = NativeSupport.newString(stack);
                                            v351 = v327.intern();
                                            v329 = NewGlobalRef(v351);
                                            v351 = sub_46EF4360ED20(env, 33912, v329);
                                        }
                                        iW.g[73] = v351;
                                        if (((int)(NativeSupport.raw(33913, v350))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v331 = NativeSupport.newString(stack);
                                            v350 = v331.intern();
                                            v333 = NewGlobalRef(v350);
                                            v350 = sub_46EF4360ED20(env, 33913, v333);
                                        }
                                        iW.g[74] = v350;
                                        if (((int)(NativeSupport.raw(33914, v349))) != 0) {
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
                                            v335 = NativeSupport.newString(stack);
                                            v349 = v335.intern();
                                            v337 = NewGlobalRef(v349);
                                            v349 = sub_46EF4360ED20(env, 33914, v337);
                                        }
                                        iW.g[75] = v349;
                                        if (((int)(NativeSupport.raw(33915, v348))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v339 = NativeSupport.newString(stack);
                                            v348 = v339.intern();
                                            v341 = NewGlobalRef(v348);
                                            v348 = sub_46EF4360ED20(env, 33915, v341);
                                        }
                                        iW.g[76] = v348;
                                        if (((int)(NativeSupport.raw(33916, v347))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v343 = NativeSupport.newString(stack);
                                            v347 = v343.intern();
                                            v345 = NewGlobalRef(v347);
                                            v347 = sub_46EF4360ED20(env, 33916, v345);
                                        }
                                        iW.g[77] = v347;
                                        return;
                                    }
        }
                                // label LABEL_142:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v79 = NativeSupport.newString(stack);
                            v416 = v79.intern();
                            v81 = NewGlobalRef(v416);
                            v416 = sub_46EF4360ED20(env, 33826, v81);
                            if (iW.j != 0) {
                                // goto LABEL_45;
                            }
                        }
                        // goto LABEL_142;
                    }
                }
                // goto LABEL_142;
            }
        }
        // goto LABEL_142;
    }

    // native EA: 0x46ef3b51b950  ((JJ)Ljava/lang/Class;)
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

        v53 = iW.a(arg0);
        v54 = v53;
        if (iW.g == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= iW.g.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((iW.g[0] == 0) || (v15 = iW.g[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((iW.g[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (iW.class == 0) {
            // goto LABEL_41;
        }
        if (iW.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (iW.j == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, iW.class, iW.j);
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
        if (iW.class == 0) {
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
        if (iW.class == 0) {
            // goto LABEL_41;
        }
        if (iW.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, iW.class, iW.g);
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

    // native EA: 0x46ef3b51c130  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3b51c5b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (iW.class == 0) {
            // goto LABEL_4;
        }
        if (iW.a == 0) {
            // goto LABEL_4;
        }
        v30 = iW.a(arg0);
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
                if (iW.class == 0) {
                    // goto LABEL_4;
                }
                if (iW.b == 0) {
                    // goto LABEL_4;
                }
                v30 = iW.b(v30);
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

    // native EA: 0x46ef3b51c990  ((JJ)Ljava/lang/reflect/Field;)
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

        if (iW.class == 0) {
            // goto LABEL_4;
        }
        if (iW.a == 0) {
            // goto LABEL_4;
        }
        v150 = iW.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (iW.g == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (iW.g == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= iW.g.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (iW.g[0] != 0) {
            v16 = iW.g[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (iW.j == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (iW.j == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < iW.j.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (iW.j[0] != 0) {
                        v150 = iW.j[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (iW.j[0] != 0) {
                            v150 = iW.j[0].substring(v151);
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
                            if (iW.class == 0) {
                                // goto LABEL_4;
                            }
                            if (iW.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = iW.b(v150);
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
                            if (iW.j[0] != 0) {
                                v150 = iW.j[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (iW.j[0] != 0) {
                                    v150 = iW.j[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (iW.j[0] != 0) {
                                        v150 = iW.j[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = iW.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (iW.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = iW.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (iW.g == 0) {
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
                                                if (iW.g == 0) {
                                                    // goto LABEL_182;
                                                }
                                                iW.g[(int)v151] = v124;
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
                                                        if (iW.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (iW.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = iW.b(v150);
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
                                            if (iW.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = iW.j[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(33887, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 33887, v94);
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
                                                if (((int)(NativeSupport.raw(33891, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 33891, v148);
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
                                            if (iW.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = iW.j[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = iW.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (iW.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (iW.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = iW.b(&0x971F1FE0B03C6);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = iW.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (iW.class == 0) {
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
        v108 = iW.g[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (iW.g[0] == 0) {
            // goto LABEL_182;
        }
        v150 = iW.g[0].getKey();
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

    // native EA: 0x46ef3b51e970  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3b51f0f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (iW.class == 0) {
            // goto LABEL_4;
        }
        if (iW.a == 0) {
            // goto LABEL_4;
        }
        v37 = iW.a(arg0);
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
                if (iW.class == 0) {
                    // goto LABEL_4;
                }
                if (iW.b == 0) {
                    // goto LABEL_4;
                }
                v37 = iW.b(v37);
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

    // native EA: 0x46ef3b51f550  ((JJ)Ljava/lang/reflect/Method;)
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

        if (iW.class == 0) {
            // goto LABEL_4;
        }
        if (iW.a == 0) {
            // goto LABEL_4;
        }
        v315 = iW.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (iW.g == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (iW.g == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= iW.g.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((iW.g[0] == 0) || (v16 = iW.g[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = iW.g[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (iW.g[0] != 0) {
                v315 = iW.g[0].getKey();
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
        if (iW.class == 0) {
            // goto LABEL_4;
        }
        if (iW.b == 0) {
            // goto LABEL_4;
        }
        v315 = iW.b(v315);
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
                if (iW.class == 0) {
                    // goto LABEL_4;
                }
                if (iW.b == 0) {
                    // goto LABEL_4;
                }
                v315 = iW.b(v315);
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
        if (iW.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (iW.a == 0) {
                // goto LABEL_4;
            }
            v315 = iW.a(&AbstractMap.SimpleImmutableEntry.j[0]);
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
            if (((int)(NativeSupport.raw(33903, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 33903, v105);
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
                v315 = iW.b(&0x971F1FE0B03C6);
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
                            if (iW.class == 0) {
                                // goto LABEL_4;
                            }
                            if (iW.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = iW.b(v315);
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
                        if (iW.g == 0) {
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
                        if (iW.g == 0) {
                            // goto LABEL_289;
                        }
                        iW.g[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(33905, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 33905, v172);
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
                        if (((int)(NativeSupport.raw(33906, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 33906, v197);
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
                        if (iW.g[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = iW.g[0].getName();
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
                        if (iW.g[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = iW.g[0].getName();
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
                                if (((int)(NativeSupport.raw(33907, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 33907, v223);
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
                        if (iW.class == 0) {
                            // goto LABEL_4;
                        }
                        if (iW.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = iW.b(&0x971F1FE0B03C6);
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
            if (iW.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.g == 0) {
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
        if (Class.g == 0) {
            // goto LABEL_289;
        }
        Class.g[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3b522a70  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 204)) > 0x29) || (, !(_bittest64(&0x20400800001, (int)(v139 + 52))))) {
            if (iW.class == 0) {
                // goto LABEL_18;
            }
            if (iW.class == 0) {
                // goto LABEL_18;
            }
            v16 = env;
            if (iW.d == 0) {
                // goto LABEL_44;
            }
            v139 = NativeSupport.raw(a1, iW.class, iW.d, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_18:
                v25 = NativeSupport.exceptionOccurred();
                // goto LABEL_19;
            }
            v46 = env;
            if (iW.g == 0) {
                // label LABEL_218:
                v47 = NativeSupport.raw(a1);
                // label LABEL_219:
                v28 = env;
                if ((NativeSupport.raw(a1, v47, Exception.class)) != 0) {
                    // goto LABEL_23;
                }
                // goto LABEL_223;
                // goto LABEL_222;
            }
            v139 = NativeSupport.raw(a1, iW.class, iW.g);
            if (NativeSupport.hasException()) {
                // label LABEL_47:
                v47 = NativeSupport.exceptionOccurred();
                // goto LABEL_219;
            }
            v67 = env;
            if (iW.a == 0) {
                // goto LABEL_105;
            }
            v140 = NativeSupport.raw(a1, iW.class, iW.a, arg4);
            if (NativeSupport.hasException()) {
                // goto LABEL_47;
            }
            if (v139 == 0) {
                // goto LABEL_215;
            }
            if ((((int)v140) >= v139.length) || (((int)v140) < 0)) {
                // goto LABEL_216;
            }
            v139 = v139[v140];
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_47;
            }
            v71 = v139 instanceof AbstractMap.SimpleImmutableEntry;
            if (v71 != 0) {
                if (AbstractMap.SimpleImmutableEntry.class == 0) {
                    // goto LABEL_47;
                }
                if (self.getValue == 0) {
                    // goto LABEL_47;
                }
                if (v139 == 0) {
                    // goto LABEL_215;
                }
                v139 = v139.getValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_47;
                }
                if (Class.class == 0) {
                    // goto LABEL_47;
                }
                if ((v139 instanceof Class) != 0) {
                    if (Method.class == 0) {
                        // goto LABEL_47;
                    }
                    if (self.getName == 0) {
                        // goto LABEL_47;
                    }
                    if (v139 != 0) {
                        v139 = v139.getName();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_47;
                        }
                        if (self.getReturnType == 0) {
                            // goto LABEL_47;
                        }
                        if (v139 != 0) {
                            v139 = v139.getReturnType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_47;
                            }
                            if (self.getParameterTypes == 0) {
                                // goto LABEL_47;
                            }
                            if (v139 != 0) {
                                v140 = v139.getParameterTypes();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_47;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_47;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_47;
                                }
                                v67 = env;
                                v139 = NativeSupport.raw(a1, MethodType.class, MethodType.methodType, v139);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_47;
                                }
                                if (v139 == 85) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_47;
                                    }
                                } else {
                                    if (v139 == 217) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_47;
                                        }
                                    } else {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_47;
                                        }
                                    }
                                }
                                if (self.findSpecial == 0) {
                                    // goto LABEL_47;
                                }
                                v139 = arg0.findSpecial(v139);
                                // goto LABEL_175;
                                // goto LABEL_47;
                                // goto LABEL_215;
                                // label LABEL_105:
                                v47 = NativeSupport.raw(a1);
                                // goto LABEL_219;
                            }
                        }
                    }
                    // label LABEL_215:
                    // label LABEL_216:
                    v46 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_47;
                    // goto LABEL_218;
                }
        }
            // goto LABEL_216;
        }
        if (iW.class == 0) {
            // goto LABEL_18;
        }
        if (iW.class == 0) {
            // goto LABEL_18;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, iW.class, iW.c, arg4);
        v20 = env;
        if (iW.g == 0) {
            // label LABEL_196:
            v21 = NativeSupport.raw(a1);
            // label LABEL_197:
            v28 = env;
            if ((NativeSupport.raw(a1, v21, Exception.class)) != 0) {
                // goto LABEL_22;
            }
            // label LABEL_223:
            v106 = env;
            // label LABEL_224:
            NativeSupport.raw(a1, v21);
            return null;
            // goto LABEL_222;
        }
        v139 = NativeSupport.raw(a1, iW.class, iW.g);
        if (NativeSupport.hasException()) {
            // label LABEL_13:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        v50 = env;
        if (iW.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_197;
        }
        v140 = NativeSupport.raw(a1, iW.class, iW.a, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_13;
        }
        if (v139 == 0) {
            // goto LABEL_193;
        }
        if ((((int)v140) >= v139.length) || (((int)v140) < 0)) {
            // goto LABEL_194;
        }
        v139 = v139[v140];
        if (AbstractMap.SimpleImmutableEntry.class == 0) {
            // goto LABEL_13;
        }
        v54 = v139 instanceof AbstractMap.SimpleImmutableEntry;
        if (v54 != 0) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_13;
            }
            if (self.getValue == 0) {
                // goto LABEL_13;
            }
            if (v139 == 0) {
                // label LABEL_193:
                // label LABEL_194:
                v20 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_13;
                // goto LABEL_196;
            }
            v139 = v139.getValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_13;
            }
            if (Class.class == 0) {
                // goto LABEL_13;
            }
            if ((v139 instanceof Class) != 0) {
                if (Field.class == 0) {
                    // goto LABEL_13;
                }
                if (self.getName == 0) {
                    // goto LABEL_13;
                }
                if (v139 != 0) {
                    v139 = v139.getName();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_13;
                    }
                    if (self.getType == 0) {
                        // goto LABEL_13;
                    }
                    if (v139 != 0) {
                        v139 = v139.getType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_13;
                        }
                        switch (v139) {
                            case 204:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 245:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 227:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            default:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                        }
                        if (self.findStaticSetter == 0) {
                            // goto LABEL_13;
                        }
                        v139 = arg0.findStaticSetter(v139);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_13;
                        }
                        // label LABEL_175:
                        if (MethodType.class == 0) {
                            // goto LABEL_202;
                        }
                        if (self.parameterCount == 0) {
                            // goto LABEL_202;
                        }
                        if (arg3 != 0) {
                            v140 = arg3.parameterCount();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_202;
                            }
                            v140 = v140 - 2;
                            v141 = 2;
                            if (Class.class == 0) {
                                // goto LABEL_202;
                            }
                            v120 = new Class[(int)v141];
                            if (v120 == 0) {
                                // goto LABEL_202;
                            }
                            v143 = 0;
                            if (Long.class == 0) {
                                // goto LABEL_202;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_202;
                            }
                            v124 = env;
                            v144 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v120[(int)v143] = v144;
                            v143 = 1;
                            v120[(int)v143] = Long.TYPE;
                            v130 = env;
                            v139 = NativeSupport.raw(a1, Object.class, dropArguments, v139);
                            return null;
                            // goto LABEL_202;
                            v134 = NativeSupport.raw(a1);
                            // label LABEL_203:
                            v28 = env;
                            if ((NativeSupport.raw(a1, v134, Exception.class)) != 0) {
                                // goto LABEL_23;
                            }
                            // goto LABEL_223;
                            // label LABEL_222:
                            NativeSupport.raw(a1);
                            // goto LABEL_223;
                            // label LABEL_202:
                            v134 = NativeSupport.exceptionOccurred();
                            // goto LABEL_203;
                        } else {
                            v124 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_202;
                        }
                        v134 = NativeSupport.raw(a1);
                        // goto LABEL_203;
                    }
                }
                // goto LABEL_193;
            }
        }
        // goto LABEL_194;
        // goto LABEL_18;
        // label LABEL_44:
        v25 = NativeSupport.raw(a1);
        // label LABEL_19:
        v28 = env;
        if (Exception.class == 0) {
            // goto LABEL_222;
        }
        if ((NativeSupport.raw(a1, v25, Exception.class)) == 0) {
            // goto LABEL_223;
        }
        // label LABEL_22:
        // label LABEL_23:
        v35 = new StringBuilder();
        if (v35 == 0) {
            return null;
        }
        if (v35 == 0) {
            // goto LABEL_155;
        }
        super.<init>();
        v140 = sub_46EF4360F4C0(a1, v25);
        if (v140 == 0) {
            // goto LABEL_155;
        }
        v140 = v140.getName();
        if (v35 == 0) {
            // goto LABEL_155;
        }
        v139 = v35.append(v140);
        if (((int)(NativeSupport.raw(33917, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 33917, v93);
        }
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(33918, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 33918, v111);
                }
                // goto LABEL_128;
            }
        }
        if (v94 == 0) {
            // goto LABEL_155;
        }
        v140 = v94.toString();
        // label LABEL_128:
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v140);
        if (((int)(NativeSupport.raw(33919, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 33919, v114);
        }
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v96);
        if (v25 == 0) {
            // goto LABEL_155;
        }
        v140 = v25.toString();
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v140);
        v102 = new RuntimeException();
        if (v102 == 0) {
            return null;
        }
        if (v35 == 0) {
            // goto LABEL_155;
        }
        v141 = v35.toString();
        if (v102 != 0) {
            super.<init>(v141);
            v106 = env;
            // goto LABEL_224;
        }
        // goto LABEL_155;
    }

    // native EA: 0x46ef3b524890  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = iW.a(arg0);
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

    // native EA: 0x46ef3b524f10  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (iW.class == 0) {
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
        if (iW.class == 0) {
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
        if (((int)(NativeSupport.raw(33920, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 33920, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(33921, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 33921, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(33922, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 33922, v79);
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
            super.<init>(v86, iW.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3b5260c0  (()V)
    // lift confidence: low
    private static void _3a7ddb3c931a0a1e87413925a9949086() {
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
            Object[] v281 = new Object[51];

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
        if (odd.JK == 0) {
            // goto LABEL_4;
        }
        v218 = odd.JK(v218);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (iW.class == 0) {
            // goto LABEL_4;
        }
        if (iW.a == 0) {
            // goto LABEL_4;
        }
        iW.a = v218;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v218 = 78;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v218 = new Object[(int)v218];
        if (v218 == 0) {
            // goto LABEL_4;
        }
        if (iW.g == 0) {
            // goto LABEL_4;
        }
        iW.g = v218;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v218 = 78;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v218 = new String[(int)v218];
        if (v218 == 0) {
            // goto LABEL_4;
        }
        if (iW.j == 0) {
            // goto LABEL_4;
        }
        iW.j = v218;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (iW.a == 0) {
            // goto LABEL_4;
        }
        iW.a();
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
        if (iW.class == 0) {
            // goto LABEL_4;
        }
        if (iW.f == 0) {
            // goto LABEL_4;
        }
        iW.f = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (iW.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = iW.a ^ 0xADD08CA99BD;
        if (((int)(NativeSupport.raw(33923, v244))) != 0) {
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
            v31 = sub_46EF4360ED20(env, 33923, v51);
        }
        v218 = Cipher.getInstance(v31);
        v219 = (int)(((int)(v218 >>> 32)) >>> 32);
        v219 = 2;
        if (((int)(NativeSupport.raw(33924, v243))) != 0) {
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
            v36 = sub_46EF4360ED20(env, 33924, v54);
        }
        v220.m256i_i64[0] = v36;
        v220.m256i_i64[0] = SecretKeyFactory.getInstance(v220);
        v220.m256i_i32[2] = 8;
        v40 = new byte[8];
        v220.m256i_i64[1] = v40;
        if (v40 != 0) {
            v220.m256i_i64[2] = v40;
            v220.m256i_i32[6] = 0;
            v42 = HIBYTE(iW.a);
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
            v218 = 23;
            v71 = new long[23];
            if (v71 == 0) {
                // goto LABEL_4;
            }
            v218 = 0;
            if (((int)(NativeSupport.raw(33925, v242))) != 0) {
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
                v73 = sub_46EF4360ED20(env, 33925, v76);
            }
            v218 = sub_46EF4360F510(env, v73);
            v219 = 0;
            v220.m256i_i32[0] = 8;
            // label LABEL_96:
            if (v73 == 0) {
                // goto LABEL_235;
            }
            v218 = v73.substring(v219);
            if (((int)(NativeSupport.raw(33926, v241))) != 0) {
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
                v85 = sub_46EF4360ED20(env, 33926, v88);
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
                                                                if (((int)(NativeSupport.raw(33927, v240))) != 0) {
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
                                                                    v167 = sub_46EF4360ED20(env, 33927, v174);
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
                                                                    iW.c = v71;
                                                                    v211 = new ConcurrentHashMap();
                                                                    if (v211 != 0) {
                                                                        if (v211 == 0) {
                                                                            // goto LABEL_235;
                                                                        }
                                                                        super.<init>();
                                                                        iW.e = v211;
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
                                                            if (((int)(NativeSupport.raw(33928, v239))) != 0) {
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
                                                                v177 = sub_46EF4360ED20(env, 33928, v180);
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
