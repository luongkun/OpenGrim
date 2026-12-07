package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CNI
public class CNI {

    private UG N; // La/UG;
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] e; // [Ljava/lang/Object;
    private static String[] f; // [Ljava/lang/String;

    public CNI() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef37893920  ((La/bZ;)La/RM;)
    // lift confidence: low
    public static RM t(bZ arg0) {
            long v9;
            long v10;
            long v16;
            long v17;
            long v21;
            int v23;
            long v27;
            long v29;
            long v30;
            long v32;
            long v39;
            long v41;
            long v48;
            long v54;
            long v58;
            long v60;
            long v66;
            long v69;
            long v71;
            long v77;
            long v78;
            long v82;
            long v83;
            long v87;
            long v89;
            long v96;
            long v101;
            long v104;
            long v112;
            long v114;
            long v120;
            long v128;
            long v130;

        if (((int)(NativeSupport.raw(88289, v128))) != 0) {
            // goto LABEL_5;
        }
        if (Object.class == 0) {
            // goto LABEL_28;
        }
        if (lookup == 0) {
            // goto LABEL_28;
        }
        v29 = Object.lookup();
        // goto LABEL_28;
        v9 = env;
        if (Class.class == 0) {
            // goto LABEL_55;
        }
        v32 = NativeSupport.raw(a1, 3, Class.class, 0);
        v9 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_55;
        }
        NativeSupport.raw(a1, v32, 0, MethodHandles.Lookup.class);
        v9 = env;
        if (String.class == 0) {
            // goto LABEL_55;
        }
        NativeSupport.raw(a1, v32, 1, String.class);
        v9 = env;
        if (MethodType.class == 0) {
            // goto LABEL_55;
        }
        NativeSupport.raw(a1, v32, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_28;
        }
        v39 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        // goto LABEL_28;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_28;
        }
        v41 = env;
        if (self.findStatic == 0) {
            v30 = NativeSupport.raw(a1);
            // goto LABEL_56;
        }
        NativeSupport.raw(a1, aBxes);
        v29.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        if (Integer.class == 0) {
            // goto LABEL_28;
        }
        v27 = env;
        v130 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v9 = env;
        if (Class.class == 0) {
            // goto LABEL_55;
        }
        v48 = NativeSupport.raw(a1, 3, Class.class, 0);
        v9 = env;
        if (Object.class == 0) {
            // goto LABEL_55;
        }
        NativeSupport.raw(a1, v48, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_28;
        }
        v27 = env;
        v54 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v48[1] = v54;
        v48[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_28;
        }
        v58 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        v9 = env;
        if (Object.class == 0) {
            // goto LABEL_55;
        }
        v60 = NativeSupport.raw(a1, 3, Object.class, 0, v48, v39);
        v60[0] = v29;
        v60[1] = "F";
        v60[2] = v58;
        if (InternalUtil.class == 0) {
            // goto LABEL_28;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_28;
        }
        v128 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_28;
        }
        v128 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        v66 = NewGlobalRef(v128);
        v128 = sub_46EF4360ED20(a1, 88289, v66);
        // label LABEL_5:
        v9 = env;
        v10 = NativeSupport.raw(a1, 3, Object.class, 0);
        v10[0] = arg0;
        if (Long.class == 0) {
            // goto LABEL_28;
        }
        if (Long.class == 0) {
            // goto LABEL_28;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_28;
        }
        v16 = Long.valueOf();
        v10[1] = v16;
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        v17 = Long.valueOf();
        v10[2] = v17;
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_28;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_28;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_28;
        }
        v21 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        if (Integer.class == 0) {
            // goto LABEL_28;
        }
        if (self.intValue == 0) {
            // goto LABEL_28;
        }
        v23 = v21.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_28;
        }
        if (v23 == 2) {
        } else {
            if (v23 == 1) {
                v27 = env;
                NativeSupport.raw(a1, RM.class, RM.B);
                return null;
                // goto LABEL_28;
                // goto LABEL_111;
                // label LABEL_28:
                v30 = NativeSupport.exceptionOccurred();
                // goto LABEL_56;
            }
        }
        return null;
        // label LABEL_55:
        v30 = NativeSupport.raw(a1);
        // goto LABEL_56;
        // label LABEL_111:
        v30 = NativeSupport.raw(a1);
        // label LABEL_56:
        v69 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_71;
        }
        if ((NativeSupport.raw(a1, v30, Pl.class)) == 0) {
            // label LABEL_71:
            v83 = env;
            // goto LABEL_72;
        }
        if (((int)(NativeSupport.raw(88290, v128))) == 0) {
            v87 = Object.lookup();
            return null;
            v89 = new Class[3];
            v89[0] = MethodHandles.Lookup.class;
            v89[1] = String.class;
            v89[2] = MethodType.class;
            v96 = MethodType.methodType();
            return null;
            v87.findStatic();
            return null;
            v101 = new Class[3];
            v104 = env;
            NativeSupport.raw(a1, v101, 0, Object.class);
            v101[1] = Long.TYPE;
            v101[2] = Long.TYPE;
            v112 = MethodType.methodType();
            v114 = new Object[3];
            v114[0] = v87;
            v114[1] = "\u00e9";
            v114[2] = v112;
            v128 = InternalUtil.invokeMethodHandle();
            v128 = InternalUtil.spreadOf();
            v120 = NewGlobalRef(v128);
            v128 = sub_46EF4360ED20(a1, 88290, v120);
        }
        v71 = new Object[3];
        v71[0] = v30;
        v77 = Long.valueOf();
        v71[1] = v77;
        v78 = Long.valueOf();
        v71[2] = v78;
        v82 = InternalUtil.invokeSpread();
        if (v82 != 0) {
            v83 = env;
            // label LABEL_72:
            NativeSupport.raw(a1, v82);
            return null;
        }
    }

    // native EA: 0x46ef37894ea0  ((La/CJA;I)Z)
    // lift confidence: low
    public boolean E(CJA arg0, int arg1) {
            long v12;
            long v14;
            long v19;
            long v20;
            long v24;
            long v27;
            long v33;
            long v36;
            long v42;
            long v44;
            long v47;
            long v53;
            long v56;
            long v58;
            long v64;
            long v66;
            long v67;
            long v70;
            long v72;
            long v73;
            long v79;
            long v80;
            long v84;
            long v86;
            long v87;
            long v89;
            long v92;
            long v96;
            long v98;
            long v103;
            long v104;
            long v109;
            long v111;
            long v114;
            long v115;
            long v119;
            long v124;
            long v125;
            long v129;
            long v130;
            long v134;
            long v136;
            long v143;
            long v148;
            long v157;
            long v159;
            long v165;
            long v168;
            long v177;
            long v178;
            long v181;
            long v184;
            long v185;
            long v196;
            long v197;
            long v201;
            long v202;
            long v208;
            long v209;
            long v213;
            long v215;
            long v216;
            long v218;
            long v219;
            long v223;
            long v224;
            long v230;
            long v231;
            long v235;
            long v237;
            long v238;
            long v240;
            long v241;
            long v245;
            long v253;
            long v254;
            long v261;
            long v264;
            long v268;
            long v270;
            long v276;
            long v277;
            long v282;
            long v284;
            long v287;
            long v288;
            long v292;
            long v293;
            long v299;
            long v300;
            long v304;
            long v306;
            long v307;
            long v309;
            long v312;
            long v316;
            long v318;
            long v324;
            long v325;
            long v330;
            long v332;
            long v335;
            long v336;
            long v337;
            long v340;
            long v341;
            long v347;
            long v348;
            long v352;
            long v354;
            long v355;
            long v357;
            long v359;
            long v362;
            long v366;
            long v368;
            long v374;
            long v375;
            long v380;
            long v382;
            long v385;
            long v386;
            long v389;
            long v391;
            long v398;
            long v403;
            long v412;
            long v414;
            long v421;
            long v428;
            long v430;
            long v436;
            long v437;
            long v442;
            long v444;
            long v447;
            long v448;
            long v451;
            long v456;
            long v457;
            long v461;
            long v463;
            long v465;
            long v472;
            long v477;
            long v486;
            long v488;
            long v494;
            long v496;
            long v502;
            long v506;
            long v508;
            long v510;
            long v512;
            long v514;
            long v516;
            long v518;
            long v524;
            long v528;
            long v534;
            long v538;
            long v544;
            long v548;
            long v554;
            long v557;
            long v559;
            long v561;
            long v567;
            long v570;
            long v572;
            long v574;
            long v577;
            long v581;
            Object[] v582 = new Object[6];
            long v583;
            long v586;

        v12 = CNI.a ^ 0x63CE334315A4;
        if (((int)(NativeSupport.raw(88294, v583))) == 0) {
            v33 = Object.lookup();
            v36 = new Class[3];
            v36[0] = MethodHandles.Lookup.class;
            v36[1] = String.class;
            v42 = env;
            NativeSupport.raw(a1, v36, 2, MethodType.class);
            v44 = MethodType.methodType();
            v586 = v33.findStatic();
            return false;
            v47 = new Class[2];
            v53 = GetStaticObjectField(Long.class);
            v47[0] = v53;
            v47[1] = Long.TYPE;
            v56 = MethodType.methodType();
            v58 = new Object[3];
            v58[0] = v33;
            v58[1] = "\u00e9";
            v58[2] = v56;
            v583 = InternalUtil.invokeMethodHandle();
            v583 = InternalUtil.spreadOf();
            v64 = NewGlobalRef(v583);
            v583 = sub_46EF4360ED20(a1, 88294, v64);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        if (arg0 == 0) {
            // goto LABEL_117;
        }
        v27 = arg0._d();
        if (arg0 == 0) {
            // goto LABEL_117;
        }
        v581 = arg0.HN();
        if (CJA.class == 0) {
            // goto LABEL_60;
        }
        if (self.P7 == 0) {
            // goto LABEL_60;
        }
        v581 = arg0.P7();
        if (NativeSupport.hasException()) {
            // goto LABEL_60;
        }
        if (RM.class == 0) {
            // goto LABEL_60;
        }
        if (self.ordinal == 0) {
            // goto LABEL_60;
        }
        if (v581 != 0) {
            v581 = v581.ordinal();
            if ((v24 != 0) || (((int)v581) == 0)) {
                return false;
            }
            v168 = CNI.a ^ 0x493DAF40F939;
            if (((int)v581) != 1) {
                if (((int)v581) != 2) {
                    return false;
                }
                if (Object.class == 0) {
                    // goto LABEL_213;
                }
                // goto LABEL_213;
                if (v581 != 0) {
                    v581[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // label LABEL_213:
                        v219 = NativeSupport.exceptionOccurred();
                        // goto LABEL_214;
                    }
                    if (v27 != 0) {
                        v27[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_213;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_213;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_213;
                        }
                        v177 = env;
                        if (Long.valueOf == 0) {
                            v219 = NativeSupport.raw(a1);
                            // goto LABEL_214;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_213;
                        }
                        v178 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] CNI.a ^ 0x15A8A24276E4[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_213;
                        }
                        if (CNI.class == 0) {
                            // goto LABEL_213;
                        }
                        if (self.W == 0) {
                            // goto LABEL_213;
                        }
                        v581 = self.W(CNI.a ^ 0x15A8A24276E4);
                        if (((int)v581) != 0) {
                            return false;
                        }
                        v337 = NativeSupport.exceptionOccurred();
                        v514 = env;
                        if ((NativeSupport.raw(a1, v337, Pl.class)) == 0) {
                            if ((v337 instanceof Pl) != 0) {
                                // goto LABEL_428;
                            }
                            // goto LABEL_443;
                        }
                        // goto LABEL_332;
                        // label LABEL_571:
                        NativeSupport.raw(a1);
                        // goto LABEL_475;
                        if (Long.class == 0) {
                            // goto LABEL_566;
                        }
                        v184 = env;
                        if (Long.valueOf == 0) {
                            v516 = NativeSupport.raw(a1);
                            // goto LABEL_567;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_566;
                        }
                        v185 = NativeSupport.raw(a1, v181, Long.valueOf, stack+4);
                        3[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_566;
                        }
                        if (v581 != 0) {
                            v581[0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_566;
                            }
                            if (v27 != 0) {
                                v27[0] = /*value unresolved*/ null;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_566;
                                }
                                if (CNI.class == 0) {
                                    // goto LABEL_566;
                                }
                                if (self.k == 0) {
                                    // goto LABEL_566;
                                }
                                v581 = self.k(v27);
                                return false;
                                // goto LABEL_566;
                            }
                        }
                        v559 = env;
                        if (NullPointerException.class == 0) {
                            v516 = NativeSupport.raw(a1);
                            // goto LABEL_567;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_566:
                        v516 = NativeSupport.exceptionOccurred();
                        // label LABEL_567:
                        v514 = env;
                        if ((NativeSupport.raw(a1, v516, Pl.class)) == 0) {
                            if ((v516 instanceof Pl) == 0) {
                                // goto LABEL_443;
                            }
                            // goto LABEL_428;
                        }
                        // label LABEL_332:
                        // goto LABEL_333;
                        // goto LABEL_571;
                        // goto LABEL_213;
                    }
                }
                v218 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_213;
                v219 = NativeSupport.raw(a1);
                // label LABEL_214:
                v70 = env;
                if (Pl.class == 0) {
                    // goto LABEL_442;
                }
                if ((NativeSupport.raw(a1, v219, Pl.class)) == 0) {
                    // goto LABEL_443;
                }
                if (((int)(NativeSupport.raw(88309, v583))) != 0) {
                    // label LABEL_217:
                    v223 = env;
                    v224 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v224[0] = v219;
                    v230 = Long.valueOf();
                    v224[1] = v230;
                    v231 = Long.valueOf();
                    v224[2] = v231;
                    v235 = InternalUtil.invokeSpread();
                    if (v235 != 0) {
                        Throw();
                    } else {
                        v508 = env;
                        if (NullPointerException.class == 0) {
                            v238 = NativeSupport.raw(a1);
                            // goto LABEL_330;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_233;
                    // goto LABEL_329;
                }
                // label LABEL_233:
                v238 = NativeSupport.exceptionOccurred();
                // label LABEL_330:
                v70 = env;
                if (Pl.class == 0) {
                    // goto LABEL_442;
                }
                if ((NativeSupport.raw(a1, v238, Pl.class)) == 0) {
                    // goto LABEL_443;
                }
                // goto LABEL_332;
                v223 = env;
                if (Class.class == 0) {
                    // goto LABEL_329;
                }
                v309 = NativeSupport.raw(a1, 3, Class.class, 0);
                v223 = env;
                // label LABEL_329:
                v238 = NativeSupport.raw(a1);
                // goto LABEL_330;
                NativeSupport.raw(a1, v309, 2, v312);
                if (methodType == 0) {
                    // goto LABEL_233;
                }
                v316 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_233;
                }
                // goto LABEL_233;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_233;
                }
                v318 = env;
                if (self.findStatic == 0) {
                    v238 = NativeSupport.raw(a1);
                    // goto LABEL_330;
                }
                v572 = NativeSupport.raw(a1, aBxes);
                v237.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_233;
                }
                v324 = env;
                v325 = NativeSupport.raw(a1, 3, Class.class, 0, v572, v316);
                v324 = env;
                NativeSupport.raw(a1, v325, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_328;
                }
                v330 = env;
                if (Long.TYPE == 0) {
                    v336 = NativeSupport.raw(a1);
                    // goto LABEL_530;
                }
                v332 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v325[1] = v332;
                v325[2] = Long.TYPE;
                // label LABEL_328:
                // label LABEL_530:
                if ((v336 instanceof Pl) == 0) {
                    // goto LABEL_554;
                }
                // label LABEL_333:
                if (((int)(NativeSupport.raw(88313, v583))) != 0) {
                    // goto LABEL_334;
                }
                if (Object.class == 0) {
                    // goto LABEL_350;
                }
                if (lookup == 0) {
                    // goto LABEL_350;
                }
                v354 = Object.lookup();
                // goto LABEL_350;
                v340 = env;
                if (Class.class == 0) {
                    // goto LABEL_425;
                }
                v421 = NativeSupport.raw(a1, 3, Class.class, 0);
                v340 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_425;
                }
                NativeSupport.raw(a1, v421, 0, MethodHandles.Lookup.class);
                v340 = env;
                if (String.class == 0) {
                    // goto LABEL_425;
                }
                NativeSupport.raw(a1, v421, 1, String.class);
                v340 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_425;
                }
                NativeSupport.raw(a1, v421, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_350;
                }
                v428 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_350;
                }
                // goto LABEL_350;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_350;
                }
                v430 = env;
                if (self.findStatic == 0) {
                    v355 = NativeSupport.raw(a1);
                    // goto LABEL_426;
                }
                v577 = NativeSupport.raw(a1, aBxes);
                v354.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_350;
                }
                v436 = env;
                v437 = NativeSupport.raw(a1, 3, Class.class, 0, v577, v428);
                v436 = env;
                NativeSupport.raw(a1, v437, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_424:
                    v448 = NativeSupport.exceptionOccurred();
                    // goto LABEL_552;
                }
                v442 = env;
                if (Long.TYPE == 0) {
                    v448 = NativeSupport.raw(a1);
                    // goto LABEL_552;
                }
                v444 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v437[1] = v444;
                v437[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_424;
                }
                v447 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_424;
                }
                v436 = env;
                v548 = NativeSupport.raw(a1, 3, Object.class, 0, v437);
                v548[0] = v354;
                v548[1] = "\u00e9";
                v548[2] = v447;
                v583 = InternalUtil.invokeMethodHandle();
                v583 = InternalUtil.spreadOf();
                v554 = NewGlobalRef(v583);
                v583 = sub_46EF4360ED20(a1, 88313, v554);
                // label LABEL_334:
                v340 = env;
                v341 = NativeSupport.raw(a1, 3, Object.class, 0);
                v341[0] = v336;
                if (Long.class == 0) {
                    // goto LABEL_350;
                }
                if (Long.class == 0) {
                    // goto LABEL_350;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_350;
                }
                v347 = Long.valueOf();
                v341[1] = v347;
                if (NativeSupport.hasException()) {
                    // goto LABEL_350;
                }
                v348 = Long.valueOf();
                v341[2] = v348;
                if (NativeSupport.hasException()) {
                    // goto LABEL_350;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_350;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_350;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_350;
                }
                v352 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_350;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_350;
                }
                if (v352 != 0) {
                    Throw();
                    // label LABEL_350:
                    v355 = NativeSupport.exceptionOccurred();
                    // goto LABEL_426;
                }
                v512 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_350;
                v355 = NativeSupport.raw(a1);
                // label LABEL_426:
                v70 = env;
                if ((NativeSupport.raw(a1, v355, Pl.class)) != 0) {
                    // label LABEL_428:
                    // goto LABEL_429;
                }
                // label LABEL_443:
                v130 = env;
                // goto LABEL_444;
                // label LABEL_442:
                NativeSupport.raw(a1);
                // goto LABEL_443;
                // label LABEL_425:
                v355 = NativeSupport.raw(a1);
                // goto LABEL_426;
                // goto LABEL_424;
                v448 = NativeSupport.raw(a1);
                // label LABEL_552:
                if ((v448 instanceof Pl) != 0) {
                    // label LABEL_429:
                    if (((int)(NativeSupport.raw(88314, v583))) == 0) {
                        v463 = Object.lookup();
                        return false;
                        v465 = new Class[3];
                        v465[0] = MethodHandles.Lookup.class;
                        v465[1] = String.class;
                        v465[2] = MethodType.class;
                        v472 = MethodType.methodType();
                        return false;
                        v463.findStatic();
                        return false;
                        v477 = new Class[3];
                        v477[0] = Object.class;
                        v477[1] = Long.TYPE;
                        v477[2] = Long.TYPE;
                        v486 = MethodType.methodType();
                        v488 = new Object[3];
                        v488[0] = v463;
                        v488[1] = "\u00e9";
                        v488[2] = v486;
                        v583 = InternalUtil.invokeMethodHandle();
                        v583 = InternalUtil.spreadOf();
                        v494 = NewGlobalRef(v583);
                        v583 = sub_46EF4360ED20(a1, 88314, v494);
                    }
                    v451 = new Object[3];
                    v451[0] = v448;
                    v456 = Long.valueOf();
                    v451[1] = v456;
                    v457 = Long.valueOf();
                    v451[2] = v457;
                    v461 = InternalUtil.invokeSpread();
                    if (v461 == 0) {
                        // label LABEL_118:
                        return false;
                    }
                    // label LABEL_116:
                    v130 = env;
                    // label LABEL_444:
                    NativeSupport.raw(a1);
                    return false;
                }
                // label LABEL_554:
                v130 = env;
                // goto LABEL_444;
                // goto LABEL_474;
                v324 = env;
                v528 = NativeSupport.raw(a1, 3, Object.class, 0, v325);
                v528[0] = v237;
                v528[1] = "\u00e9";
                v528[2] = v335;
                v583 = InternalUtil.invokeMethodHandle();
                v583 = InternalUtil.spreadOf();
                v534 = NewGlobalRef(v583);
                v583 = sub_46EF4360ED20(a1, 88309, v534);
                // goto LABEL_217;
                // goto LABEL_328;
                v336 = NativeSupport.raw(a1);
                // goto LABEL_530;
                // label LABEL_474:
                NativeSupport.exceptionOccurred();
                // label LABEL_475:
                // goto LABEL_443;
            }
            if (Object.class == 0) {
                // goto LABEL_190;
            }
            // goto LABEL_190;
            if (Integer.class == 0) {
                // goto LABEL_190;
            }
            if (Integer.class == 0) {
                // goto LABEL_190;
            }
            v196 = env;
            if (NativeSupport.hasException()) {
                // label LABEL_190:
                v197 = NativeSupport.exceptionOccurred();
                // goto LABEL_191;
            }
            v241 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack+4);
            if (arg1 == 0) {
                // label LABEL_352:
                v357 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_190;
                v197 = NativeSupport.raw(a1);
                // label LABEL_191:
                v70 = env;
                if (Pl.class == 0) {
                    // goto LABEL_442;
                }
                if ((NativeSupport.raw(a1, v197, Pl.class)) == 0) {
                    // goto LABEL_443;
                }
                if (((int)(NativeSupport.raw(88303, v583))) != 0) {
                    // label LABEL_194:
                    v201 = env;
                    v202 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v202[0] = v197;
                    v208 = Long.valueOf();
                    v202[1] = v208;
                    v209 = Long.valueOf();
                    v202[2] = v209;
                    v213 = InternalUtil.invokeSpread();
                    if (v213 != 0) {
                        Throw();
                    } else {
                        v506 = env;
                        if (NullPointerException.class == 0) {
                            v216 = NativeSupport.raw(a1);
                            // goto LABEL_289;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_210;
                    // goto LABEL_288;
                }
                // label LABEL_210:
                v216 = NativeSupport.exceptionOccurred();
                // label LABEL_289:
                v70 = env;
                if (Pl.class == 0) {
                    // goto LABEL_442;
                }
                if ((NativeSupport.raw(a1, v216, Pl.class)) == 0) {
                    // goto LABEL_443;
                }
                // label LABEL_291:
                // goto LABEL_292;
                v201 = env;
                if (Class.class == 0) {
                    // goto LABEL_288;
                }
                v261 = NativeSupport.raw(a1, 3, Class.class, 0);
                v201 = env;
                // label LABEL_288:
                v216 = NativeSupport.raw(a1);
                // goto LABEL_289;
                NativeSupport.raw(a1, v261, 2, v264);
                if (methodType == 0) {
                    // goto LABEL_210;
                }
                v268 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_210;
                }
                // goto LABEL_210;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_210;
                }
                v270 = env;
                if (self.findStatic == 0) {
                    v216 = NativeSupport.raw(a1);
                    // goto LABEL_289;
                }
                v570 = NativeSupport.raw(a1, aBxes);
                v215.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_210;
                }
                if (Pl.class == 0) {
                    // goto LABEL_474;
                }
                v276 = env;
                v277 = NativeSupport.raw(a1, 3, Class.class, 0, v570, v268);
                v276 = env;
                NativeSupport.raw(a1, v277, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_287;
                }
                v282 = env;
                if (Long.TYPE == 0) {
                    v288 = NativeSupport.raw(a1);
                    // goto LABEL_520;
                }
                v284 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v277[1] = v284;
                v277[2] = Long.TYPE;
                // label LABEL_287:
                // label LABEL_520:
                if ((v288 instanceof Pl) == 0) {
                    // goto LABEL_554;
                }
                // label LABEL_292:
                if (((int)(NativeSupport.raw(88306, v583))) != 0) {
                    // goto LABEL_293;
                }
                // label LABEL_309:
                v307 = NativeSupport.exceptionOccurred();
                // label LABEL_374:
                v70 = env;
                if (Pl.class == 0) {
                    // goto LABEL_442;
                }
                if ((NativeSupport.raw(a1, v307, Pl.class)) == 0) {
                    // goto LABEL_443;
                }
                // goto LABEL_376;
                v292 = env;
                if (Class.class == 0) {
                    // goto LABEL_373;
                }
                v359 = NativeSupport.raw(a1, 3, Class.class, 0);
                v292 = env;
                // label LABEL_373:
                v307 = NativeSupport.raw(a1);
                // goto LABEL_374;
                NativeSupport.raw(a1, v359, 2, v362);
                if (methodType == 0) {
                    // goto LABEL_309;
                }
                v366 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_309;
                }
                // goto LABEL_309;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_309;
                }
                v368 = env;
                if (self.findStatic == 0) {
                    v307 = NativeSupport.raw(a1);
                    // goto LABEL_374;
                }
                v574 = NativeSupport.raw(a1, aBxes);
                v306.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_309;
                }
                if (Pl.class == 0) {
                    // goto LABEL_474;
                }
                v374 = env;
                v375 = NativeSupport.raw(a1, 3, Class.class, 0, v574, v366);
                v374 = env;
                NativeSupport.raw(a1, v375, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_372;
                }
                v380 = env;
                if (Long.TYPE == 0) {
                    v386 = NativeSupport.raw(a1);
                    // goto LABEL_542;
                }
                v382 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v375[1] = v382;
                v375[2] = Long.TYPE;
                // label LABEL_372:
                // label LABEL_542:
                if ((v386 instanceof Pl) == 0) {
                    // goto LABEL_554;
                }
                // goto LABEL_377;
                v374 = env;
                v538 = NativeSupport.raw(a1, 3, Object.class, 0, v375);
                v538[0] = v306;
                v538[1] = "\u00e9";
                v538[2] = v385;
                v583 = InternalUtil.invokeMethodHandle();
                v583 = InternalUtil.spreadOf();
                v544 = NewGlobalRef(v583);
                v583 = sub_46EF4360ED20(a1, 88306, v544);
                // label LABEL_293:
                v292 = env;
                v293 = NativeSupport.raw(a1, 3, Object.class, 0);
                v293[0] = v386;
                v299 = Long.valueOf();
                v293[1] = v299;
                v300 = Long.valueOf();
                v293[2] = v300;
                v304 = InternalUtil.invokeSpread();
                if (v304 != 0) {
                    Throw();
                } else {
                    v510 = env;
                    if (NullPointerException.class == 0) {
                        v307 = NativeSupport.raw(a1);
                        // goto LABEL_374;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_309;
                // goto LABEL_373;
                // goto LABEL_372;
                v386 = NativeSupport.raw(a1);
                // goto LABEL_542;
                v276 = env;
                v518 = NativeSupport.raw(a1, 3, Object.class, 0, v277);
                v518[0] = v215;
                v518[1] = "\u00e9";
                v518[2] = v287;
                v583 = InternalUtil.invokeMethodHandle();
                v583 = InternalUtil.spreadOf();
                v524 = NewGlobalRef(v583);
                v583 = sub_46EF4360ED20(a1, 88303, v524);
                // goto LABEL_194;
                // goto LABEL_287;
                v288 = NativeSupport.raw(a1);
                // goto LABEL_520;
            }
            arg1[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_190;
            }
            if (Long.class == 0) {
                // goto LABEL_190;
            }
            if (Long.class == 0) {
                // goto LABEL_190;
            }
            v196 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_190;
            }
            v245 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
            v12[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_190;
            }
            if (0x78171EBFB8544E77 != 0) {
                0x78171EBFB8544E77[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_190;
                }
                if (CNI.class == 0) {
                    // goto LABEL_190;
                }
                if (self.Y == 0) {
                    // goto LABEL_190;
                }
                if (v304 != 0) {
                    v581 = v304.Y(0x78171EBFB8544E77);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_190;
                    }
                    if (((int)v581) == 0) {
                        return false;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_560;
                    }
                    // goto LABEL_560;
                    if (Long.class == 0) {
                        // goto LABEL_560;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_560;
                    }
                    v253 = env;
                    if (Long.valueOf == 0) {
                        v557 = NativeSupport.raw(a1);
                        // goto LABEL_561;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_560;
                    }
                    v254 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+4);
        // [invalid target] CNI.a ^ 0x493DAF40F939[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_560;
                    }
                    if (v581 != 0) {
                        v581[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_560;
                        }
                        if (v27 != 0) {
                            v27[0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_560;
                            }
                            if (CNI.class == 0) {
                                // goto LABEL_560;
                            }
                            if (self.k == 0) {
                                // goto LABEL_560;
                            }
                            v581 = self.k(v27);
                            return false;
                            // goto LABEL_560;
                        }
                    }
                    v561 = env;
                    if (NullPointerException.class == 0) {
                        v557 = NativeSupport.raw(a1);
                        // label LABEL_561:
                        v514 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_571;
                        }
                        if ((NativeSupport.raw(a1, v557, Pl.class)) == 0) {
                            if ((v557 instanceof Pl) == 0) {
                                // goto LABEL_443;
                            }
                            // label LABEL_376:
                            // label LABEL_377:
                            if (((int)(NativeSupport.raw(88307, v583))) != 0) {
                                // goto LABEL_106;
                            }
                            v389 = Object.lookup();
                            return false;
                            v391 = new Class[3];
                            v391[0] = MethodHandles.Lookup.class;
                            v391[1] = String.class;
                            v391[2] = MethodType.class;
                            v398 = MethodType.methodType();
                            return false;
                            v389.findStatic();
                            return false;
                            v403 = new Class[3];
                            v403[0] = Object.class;
                            v403[1] = Long.TYPE;
                            v403[2] = Long.TYPE;
                            v412 = MethodType.methodType();
                            v414 = new Object[3];
                            v414[0] = v389;
                            v414[1] = "\u00e9";
                            v414[2] = v412;
                            v583 = InternalUtil.invokeMethodHandle();
                            v583 = InternalUtil.spreadOf();
                            v165 = NewGlobalRef(v583);
                            // goto LABEL_147;
                        }
                        // goto LABEL_291;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_560:
                    v557 = NativeSupport.exceptionOccurred();
                    // goto LABEL_561;
                }
            }
            // goto LABEL_352;
            v197 = NativeSupport.raw(a1);
            // goto LABEL_191;
            // goto LABEL_60;
        }
        v66 = env;
        if (NullPointerException.class == 0) {
            v67 = NativeSupport.raw(a1);
            // label LABEL_61:
            v70 = env;
            if (Pl.class == 0) {
                // goto LABEL_442;
            }
            if ((NativeSupport.raw(a1, v67, Pl.class)) == 0) {
                // goto LABEL_443;
            }
            if (((int)(NativeSupport.raw(88296, v583))) != 0) {
                // label LABEL_64:
                v72 = env;
                v73 = NativeSupport.raw(a1, 3, Object.class, 0);
                v73[0] = v67;
                v79 = Long.valueOf();
                v73[1] = v79;
                v80 = Long.valueOf();
                v73[2] = v80;
                v84 = InternalUtil.invokeSpread();
                if (v84 != 0) {
                    Throw();
                } else {
                    v240 = env;
                    if (NullPointerException.class == 0) {
                        v87 = NativeSupport.raw(a1);
                        // goto LABEL_102;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_80;
                // goto LABEL_101;
            }
            // label LABEL_80:
            v87 = NativeSupport.exceptionOccurred();
            // label LABEL_102:
            v70 = env;
            if (Pl.class == 0) {
                // goto LABEL_442;
            }
            if ((NativeSupport.raw(a1, v87, Pl.class)) == 0) {
                // goto LABEL_443;
            }
            // label LABEL_105:
            if (((int)(NativeSupport.raw(88299, v583))) != 0) {
                // label LABEL_106:
                v119 = new Object[3];
                v119[0] = v87;
                v124 = Long.valueOf();
                v119[1] = v124;
                v125 = Long.valueOf();
                v119[2] = v125;
                v129 = InternalUtil.invokeSpread();
                if (v129 != 0) {
                    // goto LABEL_116;
                }
                // label LABEL_117:
                // goto LABEL_118;
            }
            v134 = Object.lookup();
            return false;
            v136 = new Class[3];
            v136[0] = MethodHandles.Lookup.class;
            v136[1] = String.class;
            v136[2] = MethodType.class;
            v143 = MethodType.methodType();
            return false;
            v134.findStatic();
            return false;
            v148 = new Class[3];
            v148[0] = Object.class;
            v148[1] = Long.TYPE;
            v148[2] = Long.TYPE;
            v157 = MethodType.methodType();
            v159 = new Object[3];
            v159[0] = v134;
            v159[1] = "\u00e9";
            v159[2] = v157;
            v583 = InternalUtil.invokeMethodHandle();
            v583 = InternalUtil.spreadOf();
            v165 = NewGlobalRef(v583);
            // label LABEL_147:
            v583 = sub_46EF4360ED20(a1, 88299, v165);
            // goto LABEL_106;
            v72 = env;
            if (Class.class == 0) {
                // goto LABEL_101;
            }
            v89 = NativeSupport.raw(a1, 3, Class.class, 0);
            v72 = env;
            // label LABEL_101:
            v87 = NativeSupport.raw(a1);
            // goto LABEL_102;
            NativeSupport.raw(a1, v89, 2, v92);
            if (methodType == 0) {
                // goto LABEL_80;
            }
            v96 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_80;
            }
            // goto LABEL_80;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_80;
            }
            v98 = env;
            if (self.findStatic == 0) {
                v87 = NativeSupport.raw(a1);
                // goto LABEL_102;
            }
            v567 = NativeSupport.raw(a1, aBxes);
            v86.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_80;
            }
            if (Pl.class == 0) {
                // goto LABEL_474;
            }
            v103 = env;
            v104 = NativeSupport.raw(a1, 3, Class.class, 0, v567, v96);
            v103 = env;
            NativeSupport.raw(a1, v104, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_100;
            }
            v109 = env;
            if (Long.TYPE == 0) {
                v115 = NativeSupport.raw(a1);
                // goto LABEL_487;
            }
            v111 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v104[1] = v111;
            v104[2] = Long.TYPE;
            // label LABEL_100:
            // label LABEL_487:
            if ((v115 instanceof Pl) == 0) {
                // goto LABEL_554;
            }
            // goto LABEL_105;
            v103 = env;
            v496 = NativeSupport.raw(a1, 3, Object.class, 0, v104);
            v496[0] = v86;
            v496[1] = "\u00e9";
            v496[2] = v114;
            v583 = InternalUtil.invokeMethodHandle();
            v583 = InternalUtil.spreadOf();
            v502 = NewGlobalRef(v583);
            v583 = sub_46EF4360ED20(a1, 88296, v502);
            // goto LABEL_64;
            // goto LABEL_100;
            v115 = NativeSupport.raw(a1);
            // goto LABEL_487;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_60:
        v67 = NativeSupport.exceptionOccurred();
        // goto LABEL_61;
    }

    // native EA: 0x46ef3789b740  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean W(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v29;
            long v34;
            long v35;
            long v39;
            long v41;
            long v46;
            long v47;
            long v51;
            long v54;
            long v59;
            long v60;
            long v64;
            long v71;
            long v79;
            byte v82;
            long v92;
            long v94;
            long v101;
            long v106;
            long v112;
            long v115;
            long v117;
            long v123;
            long v125;
            long v127;
            long v133;
            long v138;
            long v144;
            long v147;
            long v149;
            long v153;
            long v155;
            long v157;
            long v163;
            long v168;
            long v171;
            long v179;
            long v181;
            long v185;
            long v187;
            long v189;
            long v192;
            long v197;
            long v203;
            long v210;
            long v212;
            long v216;
            long v218;
            long v219;
            long v222;
            long v224;
            long v230;
            long v231;
            long v235;
            long v237;
            long v239;
            long v246;
            long v248;
            long v254;
            long v255;
            long v260;
            long v262;
            long v265;
            long v267;
            long v273;
            long v274;
            long v279;
            long v280;
            long v282;
            long v288;
            long v290;
            long v297;
            long v302;
            long v311;
            long v313;
            long v319;
            long v322;
            long v326;
            long v328;
            long v335;
            long v340;
            long v349;
            long v351;
            long v358;
            long v363;
            long v364;
            long v368;
            long v369;
            long v381;
            long v386;
            long v387;
            long v388;
            long v390;
            long v392;
            long v393;

        v388.m256i_i64[0] = arg0;
        v388.m256i_i32[2] = 0;
        if (arg0 == 0) {
            // goto LABEL_345;
        }
        if (arg0.length <= 0) {
            // goto LABEL_346;
        }
        v388.m256i_i64[0] = arg0[0];
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_346;
        }
        if (v388.m256i_i64[0] == 0) {
            // label LABEL_345:
            // label LABEL_346:
            return false;
        }
        v388.m256i_i64[0] = v388.m256i_i64[0].longValue();
        v15 = CNI.a ^ v388.m256i_i64[0];
        v388.m256i_i64[1] = 0x441F88A4EF8C;
        v388.m256i_i64[0] = v15;
        if (((int)(NativeSupport.raw(88308, v386))) == 0) {
            v92 = Object.lookup();
            return false;
            v94 = new Class[3];
            v94[0] = MethodHandles.Lookup.class;
            v94[1] = String.class;
            v94[2] = MethodType.class;
            v101 = MethodType.methodType();
            v392 = v92.findStatic();
            return false;
            v106 = new Class[2];
            v112 = GetStaticObjectField(Long.class);
            v106[0] = v112;
            v106[1] = Long.TYPE;
            v115 = MethodType.methodType();
            v117 = new Object[3];
            v117[0] = v92;
            v117[1] = "\u00e9";
            v117[2] = v115;
            v386 = InternalUtil.invokeMethodHandle();
            v386 = InternalUtil.spreadOf();
            v123 = NewGlobalRef(v386);
            v386 = sub_46EF4360ED20(a1, 88308, v123);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v388.m256i_i64[0] = 0x76E2DB42C8D16B1C;
        v388.m256i_i64[1] = v15;
        if (((int)(NativeSupport.raw(88310, v386))) == 0) {
            v125 = Object.lookup();
            return false;
            v127 = new Class[3];
            v127[0] = MethodHandles.Lookup.class;
            v127[1] = String.class;
            v127[2] = MethodType.class;
            v133 = MethodType.methodType();
            return false;
            v390 = v125.findStatic();
            return false;
            v138 = new Class[2];
            v144 = GetStaticObjectField(Long.class);
            v138[0] = v144;
            v138[1] = Long.TYPE;
            v147 = MethodType.methodType();
            v149 = new Object[3];
            v149[0] = v125;
            v149[1] = "l";
            v149[2] = v147;
            v386 = InternalUtil.invokeMethodHandle();
            v386 = InternalUtil.spreadOf();
            v153 = NewGlobalRef(v386);
            v386 = sub_46EF4360ED20(a1, 88310, v153);
        }
        v29 = new Object[2];
        v34 = Long.valueOf();
        v29[0] = v34;
        v35 = Long.valueOf();
        v29[1] = v35;
        v39 = InternalUtil.invokeSpread();
        v388.m256i_i64[0] = v39;
        v388.m256i_i64[1] = 0x76E3E6C00F654AFD;
        v388.m256i_i64[2] = v15;
        if (((int)(NativeSupport.raw(88311, v386))) == 0) {
            v155 = Object.lookup();
            return false;
            v157 = new Class[3];
            v157[0] = MethodHandles.Lookup.class;
            v157[1] = String.class;
            v157[2] = MethodType.class;
            v163 = MethodType.methodType();
            return false;
            v155.findStatic();
            return false;
            v168 = new Class[3];
            v171 = env;
            NativeSupport.raw(a1, v168, 0, Object.class);
            v168[1] = Long.TYPE;
            v168[2] = Long.TYPE;
            v179 = MethodType.methodType();
            v181 = new Object[3];
            v181[0] = v155;
            v181[1] = "F";
            v181[2] = v179;
            v386 = InternalUtil.invokeMethodHandle();
            v386 = InternalUtil.spreadOf();
            v185 = NewGlobalRef(v386);
            v386 = sub_46EF4360ED20(a1, 88311, v185);
        }
        v41 = new Object[3];
        v41[0] = v388.m256i_i64[0];
        v46 = Long.valueOf();
        v41[1] = v46;
        v47 = Long.valueOf();
        v41[2] = v47;
        v51 = InternalUtil.invokeSpread();
        v388.m256i_i64[0] = v51;
        v388.m256i_i64[0] = v15;
        if (((int)(NativeSupport.raw(88312, v386))) == 0) {
            v187 = Object.lookup();
            return false;
            v189 = new Class[3];
            v192 = env;
            NativeSupport.raw(a1, v189, 0, MethodHandles.Lookup.class);
            v189[1] = String.class;
            v189[2] = MethodType.class;
            v197 = MethodType.methodType();
            v393 = v187.findStatic();
            return false;
            v203 = new Class[2];
            v203[0] = Long.TYPE;
            v203[1] = Long.TYPE;
            v210 = MethodType.methodType();
            v212 = new Object[3];
            v212[0] = v187;
            v212[1] = "\u00e9";
            v212[2] = v210;
            v386 = InternalUtil.invokeMethodHandle();
            v386 = InternalUtil.spreadOf();
            v216 = NewGlobalRef(v386);
            v386 = sub_46EF4360ED20(a1, 88312, v216);
        }
        v54 = new Object[2];
        v59 = Long.valueOf();
        v54[0] = v59;
        v60 = Long.valueOf();
        v54[1] = v60;
        v64 = InternalUtil.invokeSpread();
        if (wJ.class == 0) {
            // goto LABEL_202;
        }
        if (self.w == 0) {
            // goto LABEL_202;
        }
        if (v64 != 0) {
            v387 = (int)(v64.w());
            if (v27 != 0) {
                // label LABEL_69:
                *(v388.m256i_u64[1]) = (long)v15;
                if (((v15 < 0) || (v27 != 0)) || (((int)v387) != 0)) {
                    return false;
                }
                v388.m256i_i64[0] = arg0;
                v388.m256i_i32[2] = 1;
                if ((v388.m256i_i32[2] < arg0.length) && (v388.m256i_i32[2] >= 0)) {
                    v388.m256i_i64[0] = arg0[length];
                    if (zr.class == 0) {
                        // goto LABEL_256;
                    }
                    if ((v388.m256i_i64[0] instanceof zr) == 0) {
                        // goto LABEL_252;
                    }
                    v388.m256i_i64[1] = v388.m256i_i64[0];
                    if (l4.class == 0) {
                        // goto LABEL_256;
                    }
                    if (l4.class == 0) {
                        // goto LABEL_256;
                    }
                    v79 = env;
                    if (l4.d == 0) {
                        // label LABEL_257:
                        v280 = NativeSupport.raw(a1);
                        // goto LABEL_302;
                    }
                    v388.m256i_i32[2] = NativeSupport.raw(a1, l4.class, l4.d, v388.m256i_u64[1]);
                    if (NativeSupport.hasException()) {
                        // label LABEL_256:
                        v280 = NativeSupport.exceptionOccurred();
                        // goto LABEL_302;
                    }
                    v388.m256i_i64[2] = v64;
                    v388.m256i_i64[3] = arg0;
                    if ((2 < arg0.length) && (2 >= 0)) {
                        v388.m256i_i64[3] = arg0[2];
                        if (RL.class == 0) {
                            // goto LABEL_256;
                        }
                        v82 = v388.m256i_i64[3] instanceof RL;
                        if (v82 != 0) {
                            if (wJ.class == 0) {
                                // goto LABEL_256;
                            }
                            if (self.c == 0) {
                                // goto LABEL_256;
                            }
                            if (v388.m256i_i64[2] != 0) {
                                v388.m256i_i32[4] = v388.m256i_i64[2].c(v388.m256i_u64[3]);
                                v79 = env;
                                v387 = NativeSupport.raw(a1, l4.class, l4.K, v388.m256i_i64[0]);
                                return false;
                                // goto LABEL_256;
                                // goto LABEL_257;
                                // goto LABEL_256;
                            }
                            // label LABEL_254:
                            v279 = env;
                            if (NullPointerException.class == 0) {
                                v280 = NativeSupport.raw(a1);
                                // label LABEL_302:
                                v222 = env;
                                if ((NativeSupport.raw(a1, v280, Pl.class)) != 0) {
                                    v388.m256i_i64[0] = 0x76EF71C67D77408F;
                                    v388.m256i_i64[1] = v15;
                                    if (((int)(NativeSupport.raw(88336, v386))) == 0) {
                                        v326 = Object.lookup();
                                        return false;
                                        v328 = new Class[3];
                                        v328[0] = MethodHandles.Lookup.class;
                                        v328[1] = String.class;
                                        v328[2] = MethodType.class;
                                        v335 = MethodType.methodType();
                                        return false;
                                        v326.findStatic();
                                        return false;
                                        v340 = new Class[3];
                                        v340[0] = Object.class;
                                        v340[1] = Long.TYPE;
                                        v340[2] = Long.TYPE;
                                        v349 = MethodType.methodType();
                                        v351 = new Object[3];
                                        v351[0] = v326;
                                        v351[1] = "\u00e9";
                                        v351[2] = v349;
                                        v386 = InternalUtil.invokeMethodHandle();
                                        v386 = InternalUtil.spreadOf();
                                        v319 = NewGlobalRef(v386);
                                        // label LABEL_333:
                                        v386 = sub_46EF4360ED20(a1, 88336, v319);
                                        // goto LABEL_334;
                                    }
                                    // goto LABEL_334;
                                }
                                // label LABEL_350:
                                v369 = env;
                                // goto LABEL_351;
                                // label LABEL_349:
                                NativeSupport.raw(a1);
                                // goto LABEL_350;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_256;
                        }
                        // label LABEL_252:
                        // goto LABEL_254;
                    }
                }
                // goto LABEL_254;
            }
            if (((int)v280) == 0) {
                return false;
            }
            v388.m256i_i64[0] = v15 ^ 0x441F88A4EF8C;
            v388.m256i_i32[2] = 1;
            if (Object.class == 0) {
                // goto LABEL_262;
            }
            v388.m256i_i64[1] = new Object[v388.m256i_u32[2]];
            if (v388.m256i_i64[1] == 0) {
                // goto LABEL_262;
            }
            *(v388.m256i_u64[1]) = *v388.m256i_i8;
            v388.m256i_i64[0] = v388.m256i_i64[2];
            *(v388.m256i_u64[2]) = *(v388.m256i_u64[1]);
            v388.m256i_i64[1] = v388.m256i_i64[3];
            if (Long.class == 0) {
                // goto LABEL_262;
            }
            if (Long.class == 0) {
                // goto LABEL_262;
            }
            v71 = env;
            v388.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v388.m256i_u64[2]);
            v388.m256i_i32[6] = 0;
            v388.m256i_i64[2] = v388.m256i_i64[3];
            v388.m256i_i64[3] = v388.m256i_i64[2];
            v388.m256i_i64[1][0] = /*value unresolved*/ null;
            v387 = self.u(v388);
            // goto LABEL_69;
            // goto LABEL_262;
            // label LABEL_260:
            v282 = env;
            if (NullPointerException.class == 0) {
                v274 = NativeSupport.raw(a1);
                // goto LABEL_263;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_262;
            // goto LABEL_262;
            // goto LABEL_248;
            // goto LABEL_202;
        }
        v218 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_202:
        v219 = NativeSupport.exceptionOccurred();
        // goto LABEL_203;
        v219 = NativeSupport.raw(a1);
        // label LABEL_203:
        v222 = env;
        if (Pl.class == 0) {
            // goto LABEL_349;
        }
        if ((NativeSupport.raw(a1, v219, Pl.class)) == 0) {
            // goto LABEL_350;
        }
        v388.m256i_i64[0] = 0x76EF71C67D77408F;
        v388.m256i_i64[1] = v15;
        if (((int)(NativeSupport.raw(88315, v386))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_262;
            }
            if (lookup == 0) {
                // goto LABEL_262;
            }
            v237 = Object.lookup();
            // goto LABEL_262;
            v71 = env;
            if (Class.class == 0) {
                // goto LABEL_248;
            }
            v239 = NativeSupport.raw(a1, 3, Class.class, 0);
            v71 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_248;
            }
            NativeSupport.raw(a1, v239, 0, MethodHandles.Lookup.class);
            v71 = env;
            if (String.class == 0) {
                // goto LABEL_248;
            }
            NativeSupport.raw(a1, v239, 1, String.class);
            v71 = env;
            if (MethodType.class == 0) {
                // goto LABEL_248;
            }
            NativeSupport.raw(a1, v239, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_262;
            }
            v246 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_262;
            }
            // goto LABEL_262;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_262;
            }
            v248 = env;
            if (self.findStatic == 0) {
                v274 = NativeSupport.raw(a1);
                // goto LABEL_263;
            }
            v381 = NativeSupport.raw(a1, aBxes);
            v237.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_262;
            }
            if (Pl.class == 0) {
                NativeSupport.exceptionOccurred();
                // goto LABEL_350;
            }
            v254 = env;
            v255 = NativeSupport.raw(a1, 3, Class.class, 0, v381, v246, MethodHandles.Lookup.class);
            v254 = env;
            NativeSupport.raw(a1, v255, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_246;
            }
            v260 = env;
            if (Long.TYPE == 0) {
                v273 = NativeSupport.raw(a1);
                // goto LABEL_269;
            }
            v262 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v255[1] = v262;
            v255[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_246;
            }
            v265 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_246;
            }
            v254 = env;
            v267 = NativeSupport.raw(a1, 3, Object.class, 0, v255);
            v267[0] = v237;
            v267[1] = "\u00e9";
            v267[2] = v265;
            v386 = InternalUtil.invokeMethodHandle();
            v386 = InternalUtil.spreadOf();
            v322 = NewGlobalRef(v386);
            v386 = sub_46EF4360ED20(a1, 88315, v322);
            // goto LABEL_206;
            // label LABEL_246:
            v273 = NativeSupport.exceptionOccurred();
            // label LABEL_269:
            if ((v273 instanceof Pl) == 0) {
                v369 = env;
                // goto LABEL_351;
            }
            // goto LABEL_271;
            v273 = NativeSupport.raw(a1);
            // goto LABEL_269;
        }
        // label LABEL_206:
        v71 = env;
        v224 = NativeSupport.raw(a1, 3, Object.class, 0, v54);
        v224[0] = v273;
        v230 = Long.valueOf();
        v224[1] = v230;
        v231 = Long.valueOf();
        v224[2] = v231;
        v235 = InternalUtil.invokeSpread();
        if (v235 == 0) {
            // goto LABEL_260;
        }
        Throw();
        // label LABEL_262:
        v274 = NativeSupport.exceptionOccurred();
        // goto LABEL_263;
        // label LABEL_248:
        v274 = NativeSupport.raw(a1);
        // label LABEL_263:
        v222 = env;
        if (Pl.class == 0) {
            // goto LABEL_349;
        }
        if ((NativeSupport.raw(a1, v274, Pl.class)) == 0) {
            // goto LABEL_350;
        }
        // label LABEL_271:
        v388.m256i_i64[0] = 0x76EF71C67D77408F;
        v388.m256i_i64[1] = v15;
        if (((int)(NativeSupport.raw(88318, v386))) == 0) {
            v288 = Object.lookup();
            return false;
            v290 = new Class[3];
            v290[0] = MethodHandles.Lookup.class;
            v290[1] = String.class;
            v290[2] = MethodType.class;
            v297 = MethodType.methodType();
            return false;
            v288.findStatic();
            return false;
            v302 = new Class[3];
            v302[0] = Object.class;
            v302[1] = Long.TYPE;
            v302[2] = Long.TYPE;
            v311 = MethodType.methodType();
            v313 = new Object[3];
            v313[0] = v288;
            v313[1] = "\u00e9";
            v313[2] = v311;
            v386 = InternalUtil.invokeMethodHandle();
            v386 = InternalUtil.spreadOf();
            v319 = NewGlobalRef(v386);
            // goto LABEL_333;
        }
        // label LABEL_334:
        v358 = new Object[3];
        v358[0] = v274;
        v363 = Long.valueOf();
        v358[1] = v363;
        v364 = Long.valueOf();
        v358[2] = v364;
        v368 = InternalUtil.invokeSpread();
        if (v368 != 0) {
            v369 = env;
            // label LABEL_351:
            NativeSupport.raw(a1);
            return false;
        }
        // goto LABEL_345;
    }

    // native EA: 0x46ef3789fc10  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean Y(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, CallIntMethodA x1, CallObjectMethodA x1, CallStaticBooleanMethodA x2, CallStaticIntMethodA x2, CallStaticObjectMethodA x1, ExceptionCheck x272, ExceptionClear x39, ExceptionOccurred x93, GetArrayLength x3, GetObjectArrayElement x3, GetObjectField x3, GetStaticLongField x1, GetStaticObjectField x58, IsInstanceOf x45, NewGlobalRef x25, NewObjectArray x100, NewStringUTF x50, Se
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef378afbe0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean u(Object[] arg0) {
        // assembly fallback; JNI calls observed: ExceptionCheck x172, ExceptionClear x25, ExceptionOccurred x73, GetArrayLength x1, GetObjectArrayElement x1, GetStaticLongField x1, GetStaticObjectField x38, IsInstanceOf x23, NewGlobalRef x17, NewObjectArray x68, NewStringUTF x34, SetObjectArrayElement x200, Throw x7, ThrowNew x7
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef378b9d10  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean k(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, CallStaticBooleanMethodA x2, ExceptionCheck x238, ExceptionClear x24, ExceptionOccurred x46, GetArrayLength x3, GetObjectArrayElement x3, GetStaticLongField x1, GetStaticObjectField x54, IsInstanceOf x26, NewGlobalRef x23, NewObjectArray x92, NewStringUTF x46, PopLocalFrame x2, SetObjectArrayElement x254, Throw x10, ThrowNew x8
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef378c83b0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef378c83c0  ((IJ)I)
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
            Object[] v191 = new Object[4];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x71F5;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (CNI.c == 0) {
            // goto LABEL_206;
        }
        v158 = CNI.c.get(v9);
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
        if (CNI.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= CNI.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(CNI.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(CNI.b, v40, 2);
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
        if (CNI.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = CNI.d.get(v158);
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
            if (((int)(NativeSupport.raw(88366, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 88366, v119);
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
            if (((int)(NativeSupport.raw(88368, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 88368, v125);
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
                        if (((int)(NativeSupport.raw(88461, v181))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x4E0043002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 88461, v155);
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
            if (CNI.class == 0) {
                // goto LABEL_185;
            }
            if (CNI.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (CNI.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, CNI.class, CNI.d);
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
        if (CNI.c == 0) {
            // goto LABEL_206;
        }
        v158 = CNI.c.putIfAbsent(v9);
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

    // native EA: 0x46ef378ca6b0  ((IJIIJ)I)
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

    // native EA: 0x46ef378ca7b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = CNI.a(v73);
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

    // native EA: 0x46ef378cb3b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (CNI.class == 0) {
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
        if (((int)(NativeSupport.raw(88391, v100))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(&0x4E0043002F0061);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 88391, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(88392, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 88392, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(88393, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 88393, v86);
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

    // native EA: 0x46ef378cc620  ((JJ)I)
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
        if (CNI.class == 0) {
            // goto LABEL_138;
        }
        if (CNI.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CNI.f == 0) {
            // goto LABEL_135;
        }
        if (v6 >= CNI.f.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (CNI.f[0] != 0) {
            // goto LABEL_7;
        }
        if (CNI.class == 0) {
            // goto LABEL_138;
        }
        if (CNI.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CNI.e == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= CNI.e.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((CNI.e[0] != 0) && ((CNI.e[0] instanceof String) != 0)) {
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
                    v62 = ((-17) + ((v5 >> 35) & 0x7F)) + ((((-17) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = CNI.e[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (CNI.e[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = CNI.e[0].toCharArray();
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
                        if (CNI.class == 0) {
                            break;
                        }
                        if (CNI.f == 0) {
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
                        if (CNI.f == 0) {
                            // goto LABEL_135;
                        }
                        CNI.f[(int)v6] = v50;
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

    // native EA: 0x46ef378cd4e0  (()V)
    // lift confidence: low
    private static void a() {
            long v35;
            long v37;
            long v46;
            long v48;
            long v57;
            long v59;
            long v61;
            long v63;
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
            long v89;
            long v91;
            long v92;
            long v94;
            long v95;
            long v97;
            long v98;
            long v100;
            long v101;
            long v103;
            long v104;
            long v106;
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
            long v232;
            long v233;
            long v234;
            long v235;
            long v236;
            long v237;
            long v238;
            long v239;
            long v240;
            long v241;
            long v242;
            long v243;
            long v244;
            long v245;
            long v246;
            long v247;
            long v248;
            long v249;
            long v250;
            long v251;
            long v252;
            long v253;
            long v254;
            long v255;
            long v256;
            long v257;
            long v258;
            long v259;
            long v260;
            long v261;
            long v262;
            long v263;
            long v264;
            long v265;
            long v266;
            long v267;
            long v268;
            long v269;
            long v270;
            long v271;
            long v272;
            long v273;
            long v274;
            long v275;
            long v276;
            long v277;
            long v278;
            long v279;
            Object[] v353 = new Object[3];
            Object[] v356 = new Object[4];
            Object[] v358 = new Object[4];
            Object[] v360 = new Object[5];
            Object[] v363 = new Object[5];
            Object[] v366 = new Object[5];
            Object[] v369 = new Object[5];
            Object[] v371 = new Object[8];
            Object[] v374 = new Object[8];
            Object[] v377 = new Object[8];
            Object[] v380 = new Object[8];
            Object[] v383 = new Object[8];
            Object[] v386 = new Object[4];
            Object[] v387 = new Object[4];
            Object[] v388 = new Object[4];
            Object[] v389 = new Object[6];
            Object[] v391 = new Object[6];
            Object[] v392 = new Object[6];
            Object[] v393 = new Object[6];
            Object[] v394 = new Object[6];
            Object[] v395 = new Object[6];
            Object[] v396 = new Object[6];
            Object[] v397 = new Object[6];
            Object[] v398 = new Object[6];
            Object[] v399 = new Object[6];
            Object[] v400 = new Object[6];
            Object[] v401 = new Object[11];
            Object[] v403 = new Object[11];

        if (((int)(NativeSupport.raw(88394, v279))) != 0) {
            if (CNI.e != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v61 = NativeSupport.newString(&0x67003E007B0053);
            v279 = v61.intern();
            v63 = NewGlobalRef(v279);
            v279 = sub_46EF4360ED20(env, 88394, v63);
            if (CNI.e != 0) {
                // label LABEL_7:
                CNI.e[0] = v279;
                if (((int)(NativeSupport.raw(88395, v278))) != 0) {
                } else {
                    __rdtsc();
                    v65 = NativeSupport.newString(&0x6003000770026);
                    v278 = v65.intern();
                    v67 = NewGlobalRef(v278);
                    v278 = sub_46EF4360ED20(env, 88395, v67);
                }
                CNI.e[1] = v278;
                if (((int)(NativeSupport.raw(88396, v277))) != 0) {
                } else {
                    __rdtsc();
                    v68 = NativeSupport.newString(&0x4B0065000F0012);
                    v277 = v68.intern();
                    v70 = NewGlobalRef(v277);
                    v277 = sub_46EF4360ED20(env, 88396, v70);
                }
                CNI.e[2] = v277;
                if (((int)(NativeSupport.raw(88397, v276))) != 0) {
                } else {
                    __rdtsc();
                    v71 = NativeSupport.newString(&0x49002A002C0012);
                    v276 = v71.intern();
                    v73 = NewGlobalRef(v276);
                    v276 = sub_46EF4360ED20(env, 88397, v73);
                }
                CNI.e[3] = v276;
                if (((int)(NativeSupport.raw(88398, v275))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v74 = NativeSupport.newString(stack);
                    v275 = v74.intern();
                    v76 = NewGlobalRef(v275);
                    v275 = sub_46EF4360ED20(env, 88398, v76);
                }
                CNI.e[4] = v275;
                if (((int)(NativeSupport.raw(88399, v274))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v77 = NativeSupport.newString(&0x40005007D0009);
                    v274 = v77.intern();
                    v79 = NewGlobalRef(v274);
                    v274 = sub_46EF4360ED20(env, 88399, v79);
                }
                CNI.e[5] = v274;
                if (((int)(NativeSupport.raw(88400, v273))) != 0) {
                } else {
                    __rdtsc();
                    v80 = NativeSupport.newString(&0x50002B002B002D);
                    v273 = v80.intern();
                    v82 = NewGlobalRef(v273);
                    v273 = sub_46EF4360ED20(env, 88400, v82);
                }
                CNI.e[6] = v273;
                if (((int)(NativeSupport.raw(88401, v272))) != 0) {
                } else {
                    __rdtsc();
                    v83 = NativeSupport.newString(&0x2600180009002F);
                    v272 = v83.intern();
                    v85 = NewGlobalRef(v272);
                    v272 = sub_46EF4360ED20(env, 88401, v85);
                }
                CNI.e[7] = v272;
                if (((int)(NativeSupport.raw(88402, v271))) != 0) {
                } else {
                    __rdtsc();
                    v86 = NativeSupport.newString(&0xE001700230068);
                    v271 = v86.intern();
                    v88 = NewGlobalRef(v271);
                    v271 = sub_46EF4360ED20(env, 88402, v88);
                }
                CNI.e[8] = v271;
                if (((int)(NativeSupport.raw(88403, v270))) != 0) {
                } else {
                    __rdtsc();
                    v89 = NativeSupport.newString(&7405623);
                    v270 = v89.intern();
                    v91 = NewGlobalRef(v270);
                    v270 = sub_46EF4360ED20(env, 88403, v91);
                }
                CNI.e[9] = v270;
                if (((int)(NativeSupport.raw(88404, v269))) != 0) {
                } else {
                    __rdtsc();
                    v92 = NativeSupport.newString(&0x2F002D000E0074);
                    v269 = v92.intern();
                    v94 = NewGlobalRef(v269);
                    v269 = sub_46EF4360ED20(env, 88404, v94);
                }
                CNI.e[10] = v269;
                if (((int)(NativeSupport.raw(88405, v268))) != 0) {
                } else {
                    __rdtsc();
                    v95 = NativeSupport.newString(&0x2E005100510077);
                    v268 = v95.intern();
                    v97 = NewGlobalRef(v268);
                    v268 = sub_46EF4360ED20(env, 88405, v97);
                }
                CNI.e[11] = v268;
                if (((int)(NativeSupport.raw(88406, v267))) != 0) {
                } else {
                    __rdtsc();
                    v98 = NativeSupport.newString(&0x5C007B005B0005);
                    v267 = v98.intern();
                    v100 = NewGlobalRef(v267);
                    v267 = sub_46EF4360ED20(env, 88406, v100);
                }
                CNI.e[12] = v267;
                if (((int)(NativeSupport.raw(88407, v266))) != 0) {
                } else {
                    __rdtsc();
                    v101 = NativeSupport.newString(&0x5B000A0032001E);
                    v266 = v101.intern();
                    v103 = NewGlobalRef(v266);
                    v266 = sub_46EF4360ED20(env, 88407, v103);
                }
                CNI.e[13] = v266;
                CNI.e[14] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(88408, v265))) != 0) {
                    if (CNI.f != 0) {
                        // label LABEL_56:
                        CNI.f[14] = v265;
                        CNI.e[15] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(88409, v264))) == 0) {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v35 = NativeSupport.newString(stack);
                            v264 = v35.intern();
                            v37 = NewGlobalRef(v264);
                            v264 = sub_46EF4360ED20(env, 88409, v37);
                        }
                        if (CNI.f != 0) {
                            CNI.f[15] = v264;
                            CNI.e[16] = Double.TYPE;
                            if (((int)(NativeSupport.raw(88410, v263))) == 0) {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v46 = NativeSupport.newString(stack);
                                v263 = v46.intern();
                                v48 = NewGlobalRef(v263);
                                v263 = sub_46EF4360ED20(env, 88410, v48);
                            }
                            if (CNI.f != 0) {
                                CNI.f[16] = v263;
                                CNI.e[17] = Float.TYPE;
                                if (((int)(NativeSupport.raw(88411, v262))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v57 = NativeSupport.newString(stack);
                                    v262 = v57.intern();
                                    v59 = NewGlobalRef(v262);
                                    v262 = sub_46EF4360ED20(env, 88411, v59);
                                }
                                if (CNI.f != 0) {
                                    CNI.f[17] = v262;
                                    if (((int)(NativeSupport.raw(88412, v261))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v107 = NativeSupport.newString(&0x500040001B0042);
                                        v261 = v107.intern();
                                        v109 = NewGlobalRef(v261);
                                        v261 = sub_46EF4360ED20(env, 88412, v109);
                                    }
                                    CNI.e[18] = v261;
                                    if (((int)(NativeSupport.raw(88413, v260))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v111 = NativeSupport.newString(&0x35005C00730038);
                                        v260 = v111.intern();
                                        v113 = NewGlobalRef(v260);
                                        v260 = sub_46EF4360ED20(env, 88413, v113);
                                    }
                                    CNI.e[19] = v260;
                                    if (((int)(NativeSupport.raw(88414, v259))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v115 = NativeSupport.newString(&0x1007400390046);
                                        v259 = v115.intern();
                                        v117 = NewGlobalRef(v259);
                                        v259 = sub_46EF4360ED20(env, 88414, v117);
                                    }
                                    CNI.e[20] = v259;
                                    if (((int)(NativeSupport.raw(88415, v258))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        v119 = NativeSupport.newString(&0x5C0006007E003E);
                                        v258 = v119.intern();
                                        v121 = NewGlobalRef(v258);
                                        v258 = sub_46EF4360ED20(env, 88415, v121);
                                    }
                                    CNI.e[21] = v258;
                                    if (((int)(NativeSupport.raw(88416, v257))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v123 = NativeSupport.newString(&0x70000E0021000E);
                                        v257 = v123.intern();
                                        v125 = NewGlobalRef(v257);
                                        v257 = sub_46EF4360ED20(env, 88416, v125);
                                    }
                                    CNI.e[22] = v257;
                                    if (((int)(NativeSupport.raw(88418, v256))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v127 = NativeSupport.newString(&0x14004F00090000);
                                        v256 = v127.intern();
                                        v129 = NewGlobalRef(v256);
                                        v256 = sub_46EF4360ED20(env, 88418, v129);
                                    }
                                    CNI.e[23] = v256;
                                    if (((int)(NativeSupport.raw(88419, v255))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v131 = NativeSupport.newString(&0x400770064001D);
                                        v255 = v131.intern();
                                        v133 = NewGlobalRef(v255);
                                        v255 = sub_46EF4360ED20(env, 88419, v133);
                                    }
                                    CNI.e[24] = v255;
                                    if (((int)(NativeSupport.raw(88420, v254))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v135 = NativeSupport.newString(&0x190076002B0035);
                                        v254 = v135.intern();
                                        v137 = NewGlobalRef(v254);
                                        v254 = sub_46EF4360ED20(env, 88420, v137);
                                    }
                                    CNI.e[25] = v254;
                                    if (((int)(NativeSupport.raw(88421, v253))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v139 = NativeSupport.newString(stack);
                                        v253 = v139.intern();
                                        v141 = NewGlobalRef(v253);
                                        v253 = sub_46EF4360ED20(env, 88421, v141);
                                    }
                                    CNI.e[26] = v253;
                                    if (((int)(NativeSupport.raw(88423, v252))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v143 = NativeSupport.newString(stack);
                                        v252 = v143.intern();
                                        v145 = NewGlobalRef(v252);
                                        v252 = sub_46EF4360ED20(env, 88423, v145);
                                    }
                                    CNI.e[27] = v252;
                                    if (((int)(NativeSupport.raw(88424, v251))) != 0) {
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
                                        v147 = NativeSupport.newString(stack);
                                        v251 = v147.intern();
                                        v149 = NewGlobalRef(v251);
                                        v251 = sub_46EF4360ED20(env, 88424, v149);
                                    }
                                    CNI.e[28] = v251;
                                    if (((int)(NativeSupport.raw(88425, v250))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v151 = NativeSupport.newString(stack);
                                        v250 = v151.intern();
                                        v153 = NewGlobalRef(v250);
                                        v250 = sub_46EF4360ED20(env, 88425, v153);
                                    }
                                    CNI.e[29] = v250;
                                    if (((int)(NativeSupport.raw(88426, v249))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v155 = NativeSupport.newString(stack);
                                        v249 = v155.intern();
                                        v157 = NewGlobalRef(v249);
                                        v249 = sub_46EF4360ED20(env, 88426, v157);
                                    }
                                    CNI.e[30] = v249;
                                    if (((int)(NativeSupport.raw(88427, v248))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v159 = NativeSupport.newString(stack);
                                        v248 = v159.intern();
                                        v161 = NewGlobalRef(v248);
                                        v248 = sub_46EF4360ED20(env, 88427, v161);
                                    }
                                    CNI.e[31] = v248;
                                    if (((int)(NativeSupport.raw(88428, v247))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v163 = NativeSupport.newString(stack);
                                        v247 = v163.intern();
                                        v165 = NewGlobalRef(v247);
                                        v247 = sub_46EF4360ED20(env, 88428, v165);
                                    }
                                    CNI.e[32] = v247;
                                    if (((int)(NativeSupport.raw(88429, v246))) != 0) {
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
                                        v167 = NativeSupport.newString(stack);
                                        v246 = v167.intern();
                                        v169 = NewGlobalRef(v246);
                                        v246 = sub_46EF4360ED20(env, 88429, v169);
                                    }
                                    CNI.e[33] = v246;
                                    if (((int)(NativeSupport.raw(88430, v245))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v171 = NativeSupport.newString(stack);
                                        v245 = v171.intern();
                                        v173 = NewGlobalRef(v245);
                                        v245 = sub_46EF4360ED20(env, 88430, v173);
                                    }
                                    CNI.e[34] = v245;
                                    if (((int)(NativeSupport.raw(88431, v244))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v175 = NativeSupport.newString(stack);
                                        v244 = v175.intern();
                                        v177 = NewGlobalRef(v244);
                                        v244 = sub_46EF4360ED20(env, 88431, v177);
                                    }
                                    CNI.e[35] = v244;
                                    if (((int)(NativeSupport.raw(88432, v243))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v179 = NativeSupport.newString(stack);
                                        v243 = v179.intern();
                                        v181 = NewGlobalRef(v243);
                                        v243 = sub_46EF4360ED20(env, 88432, v181);
                                    }
                                    CNI.e[36] = v243;
                                    if (((int)(NativeSupport.raw(88433, v242))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v183 = NativeSupport.newString(stack);
                                        v242 = v183.intern();
                                        v185 = NewGlobalRef(v242);
                                        v242 = sub_46EF4360ED20(env, 88433, v185);
                                    }
                                    CNI.e[37] = v242;
                                    if (((int)(NativeSupport.raw(88435, v241))) != 0) {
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
                                        v241 = v187.intern();
                                        v189 = NewGlobalRef(v241);
                                        v241 = sub_46EF4360ED20(env, 88435, v189);
                                    }
                                    CNI.e[38] = v241;
                                    if (((int)(NativeSupport.raw(88437, v240))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v191 = NativeSupport.newString(stack);
                                        v240 = v191.intern();
                                        v193 = NewGlobalRef(v240);
                                        v240 = sub_46EF4360ED20(env, 88437, v193);
                                    }
                                    CNI.e[39] = v240;
                                    if (((int)(NativeSupport.raw(88438, v239))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v195 = NativeSupport.newString(stack);
                                        v239 = v195.intern();
                                        v197 = NewGlobalRef(v239);
                                        v239 = sub_46EF4360ED20(env, 88438, v197);
                                    }
                                    CNI.e[40] = v239;
                                    if (((int)(NativeSupport.raw(88440, v238))) != 0) {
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
                                        v238 = v199.intern();
                                        v201 = NewGlobalRef(v238);
                                        v238 = sub_46EF4360ED20(env, 88440, v201);
                                    }
                                    CNI.e[41] = v238;
                                    if (((int)(NativeSupport.raw(88442, v237))) != 0) {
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
                                        v203 = NativeSupport.newString(stack);
                                        v237 = v203.intern();
                                        v205 = NewGlobalRef(v237);
                                        v237 = sub_46EF4360ED20(env, 88442, v205);
                                    }
                                    CNI.e[42] = v237;
                                    if (((int)(NativeSupport.raw(88443, v236))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v207 = NativeSupport.newString(stack);
                                        v236 = v207.intern();
                                        v209 = NewGlobalRef(v236);
                                        v236 = sub_46EF4360ED20(env, 88443, v209);
                                    }
                                    CNI.e[43] = v236;
                                    if (((int)(NativeSupport.raw(88444, v235))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v211 = NativeSupport.newString(stack);
                                        v235 = v211.intern();
                                        v213 = NewGlobalRef(v235);
                                        v235 = sub_46EF4360ED20(env, 88444, v213);
                                    }
                                    CNI.e[44] = v235;
                                    if (((int)(NativeSupport.raw(88445, v234))) != 0) {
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
                                        v215 = NativeSupport.newString(stack);
                                        v234 = v215.intern();
                                        v217 = NewGlobalRef(v234);
                                        v234 = sub_46EF4360ED20(env, 88445, v217);
                                    }
                                    CNI.e[45] = v234;
                                    if (((int)(NativeSupport.raw(88446, v233))) != 0) {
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
                                        v233 = v219.intern();
                                        v221 = NewGlobalRef(v233);
                                        v233 = sub_46EF4360ED20(env, 88446, v221);
                                    }
                                    CNI.e[46] = v233;
                                    if (((int)(NativeSupport.raw(88447, v232))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v223 = NativeSupport.newString(stack);
                                        v232 = v223.intern();
                                        v225 = NewGlobalRef(v232);
                                        v232 = sub_46EF4360ED20(env, 88447, v225);
                                    }
                                    CNI.e[47] = v232;
                                    if (((int)(NativeSupport.raw(88448, v231))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v227 = NativeSupport.newString(stack);
                                        v231 = v227.intern();
                                        v229 = NewGlobalRef(v231);
                                        v231 = sub_46EF4360ED20(env, 88448, v229);
                                    }
                                    CNI.e[48] = v231;
                                    return;
                                }
        }
        }
                        // label LABEL_170:
                        return;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v104 = NativeSupport.newString(stack);
                    v265 = v104.intern();
                    v106 = NewGlobalRef(v265);
                    v265 = sub_46EF4360ED20(env, 88408, v106);
                    if (CNI.f != 0) {
                        // goto LABEL_56;
                    }
                }
                // goto LABEL_170;
            }
        }
        // goto LABEL_170;
    }

    // native EA: 0x46ef378d25b0  ((JJ)Ljava/lang/Class;)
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

        v53 = CNI.a(arg0);
        v54 = v53;
        if (CNI.e == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= CNI.e.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((CNI.e[0] == 0) || (v15 = CNI.e[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((CNI.e[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (CNI.class == 0) {
            // goto LABEL_41;
        }
        if (CNI.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (CNI.f == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, CNI.class, CNI.f);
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
        if (CNI.class == 0) {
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
        if (CNI.class == 0) {
            // goto LABEL_41;
        }
        if (CNI.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, CNI.class, CNI.e);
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

    // native EA: 0x46ef378d2d90  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef378d3210  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (CNI.class == 0) {
            // goto LABEL_4;
        }
        if (CNI.a == 0) {
            // goto LABEL_4;
        }
        v30 = CNI.a(arg0);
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
                if (CNI.class == 0) {
                    // goto LABEL_4;
                }
                if (CNI.b == 0) {
                    // goto LABEL_4;
                }
                v30 = CNI.b(v30);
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

    // native EA: 0x46ef378d35f0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (CNI.class == 0) {
            // goto LABEL_4;
        }
        if (CNI.a == 0) {
            // goto LABEL_4;
        }
        v150 = CNI.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CNI.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (CNI.e == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= CNI.e.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (CNI.e[0] != 0) {
            v16 = CNI.e[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (CNI.f == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (CNI.f == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < CNI.f.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (CNI.f[0] != 0) {
                        v150 = CNI.f[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (CNI.f[0] != 0) {
                            v150 = CNI.f[0].substring(v151);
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
                            if (CNI.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CNI.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = CNI.b(v150);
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
                            if (CNI.f[0] != 0) {
                                v150 = CNI.f[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (CNI.f[0] != 0) {
                                    v150 = CNI.f[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (CNI.f[0] != 0) {
                                        v150 = CNI.f[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = CNI.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (CNI.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = CNI.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (CNI.e == 0) {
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
                                                if (CNI.e == 0) {
                                                    // goto LABEL_182;
                                                }
                                                CNI.e[(int)v151] = v124;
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
                                                        if (CNI.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (CNI.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = CNI.b(v150);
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
                                            if (CNI.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CNI.f[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(88417, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 88417, v94);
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
                                                if (((int)(NativeSupport.raw(88422, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 88422, v148);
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
                                            if (CNI.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CNI.f[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = CNI.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (CNI.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (CNI.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = CNI.b(&0x6A1CC8D3A16FE);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = CNI.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (CNI.class == 0) {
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
        v108 = CNI.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (CNI.e[0] == 0) {
            // goto LABEL_182;
        }
        v150 = CNI.e[0].getKey();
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

    // native EA: 0x46ef378d55d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef378d5d50  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (CNI.class == 0) {
            // goto LABEL_4;
        }
        if (CNI.a == 0) {
            // goto LABEL_4;
        }
        v37 = CNI.a(arg0);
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
                if (CNI.class == 0) {
                    // goto LABEL_4;
                }
                if (CNI.b == 0) {
                    // goto LABEL_4;
                }
                v37 = CNI.b(v37);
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

    // native EA: 0x46ef378d61b0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (CNI.class == 0) {
            // goto LABEL_4;
        }
        if (CNI.a == 0) {
            // goto LABEL_4;
        }
        v315 = CNI.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CNI.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (CNI.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= CNI.e.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((CNI.e[0] == 0) || (v16 = CNI.e[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = CNI.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (CNI.e[0] != 0) {
                v315 = CNI.e[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.f.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].substring(v316);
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
        if (CNI.class == 0) {
            // goto LABEL_4;
        }
        if (CNI.b == 0) {
            // goto LABEL_4;
        }
        v315 = CNI.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.f[0].substring(v316);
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
                if (CNI.class == 0) {
                    // goto LABEL_4;
                }
                if (CNI.b == 0) {
                    // goto LABEL_4;
                }
                v315 = CNI.b(v315);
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
        if (CNI.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (CNI.a == 0) {
                // goto LABEL_4;
            }
            v315 = CNI.a(&AbstractMap.SimpleImmutableEntry.f[0]);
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
            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.f[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(88434, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 88434, v105);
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
            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.f[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = CNI.b(&0x6A1CC8D3A16FE);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.f[0].getInterfaces();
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
                            if (CNI.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CNI.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = CNI.b(v315);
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
                        if (CNI.e == 0) {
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
                        if (CNI.e == 0) {
                            // goto LABEL_289;
                        }
                        CNI.e[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(88436, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 88436, v172);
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
                        if (((int)(NativeSupport.raw(88439, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 88439, v197);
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
                        if (CNI.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CNI.e[0].getName();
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
                        if (CNI.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CNI.e[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.f[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.f[0][0];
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
                                if (((int)(NativeSupport.raw(88441, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 88441, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.f[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.f[0].toString();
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
                        if (CNI.class == 0) {
                            // goto LABEL_4;
                        }
                        if (CNI.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = CNI.b(&0x6A1CC8D3A16FE);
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
            if (CNI.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.e == 0) {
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
        if (Class.e == 0) {
            // goto LABEL_289;
        }
        Class.e[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef378d96d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 224) {
            if ((((int)v138) != 75) && (((int)v138) != 108)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 237) || (((int)v138) == 225)) {
            // label LABEL_11:
            if (CNI.class == 0) {
                // goto LABEL_22;
            }
            if (CNI.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (CNI.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, CNI.class, CNI.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (CNI.e == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, CNI.class, CNI.e);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (CNI.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, CNI.class, CNI.a, arg4);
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
                        case 225:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 108:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 75:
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
        if (CNI.class == 0) {
            // goto LABEL_22;
        }
        if (CNI.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, CNI.class, CNI.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (CNI.e == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, CNI.class, CNI.e);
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
        if (CNI.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, CNI.class, CNI.a, arg4);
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
                                if (v138 == 233) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 70) {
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
        if (((int)(NativeSupport.raw(88451, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 88451, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(88453, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 88453, v110);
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
        if (((int)(NativeSupport.raw(88454, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 88454, v113);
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

    // native EA: 0x46ef378db4f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = CNI.a(arg0);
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

    // native EA: 0x46ef378dbb70  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_61:
            return null;
        }
        super.<init>(arg2);
        if (CNI.class == 0) {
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
        if (CNI.class == 0) {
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
        if (((int)(NativeSupport.raw(88449, v93))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v58 = NativeSupport.newString(&0x4E0043002F0061);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 88449, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(88450, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 88450, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(88452, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 88452, v79);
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
            super.<init>(v86, CNI.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef378dcd30  (()V)
    // lift confidence: low
    private static void _fa343fe0b6b1233e3b22a8a9260288a5() {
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
            long v83;
            long v84;
            long v86;
            long v90;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v102;
            long v104;
            long v106;
            int v107;
            int v114;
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
            long v169;
            long v171;
            long v175;
            long v176;
            long v178;
            long v181;
            long v183;
            long v185;
            long v187;
            long v189;
            long v191;
            long v193;
            long v195;
            int v198;
            long v207;
            long v214;
            long v215;
            long v216;
            long v217;
            long v231;
            long v232;
            long v233;
            long v235;
            long v236;
            long v237;
            long v238;
            long v239;
            long v240;
            int v269;
            Object[] v270 = new Object[2];
            Object[] v272 = new Object[2];
            Object[] v274 = new Object[4];
            Object[] v276 = new Object[4];
            Object[] v277 = new Object[19];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v214 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v214 == 0) {
            // goto LABEL_235;
        }
        v214 = v214.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Lf == 0) {
            // goto LABEL_4;
        }
        v214 = odd.Lf(v214);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CNI.class == 0) {
            // goto LABEL_4;
        }
        if (CNI.a == 0) {
            // goto LABEL_4;
        }
        CNI.a = v214;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v214 = 49;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v214 = new Object[(int)v214];
        if (v214 == 0) {
            // goto LABEL_4;
        }
        if (CNI.e == 0) {
            // goto LABEL_4;
        }
        CNI.e = v214;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v214 = 49;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v214 = new String[(int)v214];
        if (v214 == 0) {
            // goto LABEL_4;
        }
        if (CNI.f == 0) {
            // goto LABEL_4;
        }
        CNI.f = v214;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CNI.a == 0) {
            // goto LABEL_4;
        }
        CNI.a();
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
        v216.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_235;
        }
        super.<init>(v216);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CNI.class == 0) {
            // goto LABEL_4;
        }
        if (CNI.d == 0) {
            // goto LABEL_4;
        }
        CNI.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CNI.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = CNI.a ^ 0x2BB98E654D3A;
        if (((int)(NativeSupport.raw(88455, v240))) != 0) {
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
            v240 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v240);
            v31 = sub_46EF4360ED20(env, 88455, v51);
        }
        v214 = Cipher.getInstance(v31);
        v215 = (int)(((int)(v214 >>> 32)) >>> 32);
        v215 = 2;
        if (((int)(NativeSupport.raw(88456, v239))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v239 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v239);
            v36 = sub_46EF4360ED20(env, 88456, v54);
        }
        v216.m256i_i64[0] = v36;
        v216.m256i_i64[0] = SecretKeyFactory.getInstance(v216);
        v216.m256i_i32[2] = 8;
        v40 = new byte[8];
        v216.m256i_i64[1] = v40;
        if (v40 != 0) {
            v216.m256i_i64[2] = v40;
            v216.m256i_i32[6] = 0;
            v42 = HIBYTE(CNI.a);
            v217 = (int)(((int)(v42 >>> 32)) >>> 32);
            v217 = (byte)v42;
            if ((v216.m256i_i32[6] >= v40.length) || (v216.m256i_i32[6] < 0)) {
                // label LABEL_223:
                // goto LABEL_236;
            }
            NativeSupport.setByteArrayRegion(v40, v216.m256i_u32[6], 1, v217);
            do {
                v216.m256i_i64[2] = v216.m256i_i64[1];
                v216.m256i_i32[6] = 1;
                v217 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v216.m256i_i64[1] == 0) {
                    // goto LABEL_235;
                }
                v59 = v216.m256i_i64[1].length;
                if ((v216.m256i_i32[6] >= v59) || (v216.m256i_i32[6] < 0)) {
                    // goto LABEL_223;
                }
                NativeSupport.setByteArrayRegion(v216.m256i_i64[1], v216.m256i_u32[6], 1, v217);
                if (0 >= 0xFF) {
                    v269 = *v216.m256i_i8;
                    *v216.m256i_i8 = v269;
                } else {
                    v56 = 0 + 1;
                }
                v216.m256i_i32[4] = ++v46;
                v216.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v216.m256i_i64[2] = new DESKeySpec();
            if (v216.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v216.m256i_u64[2]) = *(v216.m256i_u64[1]);
            v216.m256i_i64[1] = v216.m256i_i64[3];
            v216.m256i_i64[2] = v216.m256i_i64[3];
            v216.m256i_i64[3] = v216.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v216.m256i_i64[2] == 0) {
                // goto LABEL_235;
            }
            super.<init>(v216.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v216.m256i_i64[0] == 0) {
                // goto LABEL_235;
            }
            v216.m256i_i64[0] = v216.m256i_i64[0].generateSecret(v216.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v66 = new IvParameterSpec();
            v216.m256i_i64[1] = v66;
            if (v66 == 0) {
                // goto LABEL_4;
            }
            v216.m256i_i64[2] = v66;
            v216.m256i_i32[6] = 8;
            v216.m256i_i64[3] = new byte[8];
            if (v216.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v216.m256i_i64[2] == 0) {
                // goto LABEL_235;
            }
            super.<init>(v216.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v214 == 0) {
                // label LABEL_235:
                // label LABEL_236:
                // goto LABEL_4;
            }
            v214.init(v215);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v214 = 7;
            v71 = new long[7];
            if (v71 == 0) {
                // goto LABEL_4;
            }
            v214 = 0;
            if (((int)(NativeSupport.raw(88457, v238))) != 0) {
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
                v74 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v238 = v74.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v76 = NewGlobalRef(v238);
                v73 = sub_46EF4360ED20(env, 88457, v76);
            }
            v214 = sub_46EF4360F510(env, v73);
            v215 = 0;
            v216.m256i_i32[0] = 8;
            // label LABEL_96:
            v231 = v56;
            v233 = 8;
            if (v73 == 0) {
                // goto LABEL_235;
            }
            v214 = v73.substring(v215);
            if (((int)(NativeSupport.raw(88458, v237))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v84 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v237 = v84.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v86 = NewGlobalRef(v237);
                v83 = sub_46EF4360ED20(env, 88458, v86);
            }
            if (v214 != 0) {
                v214 = v214.getBytes(v83);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v215 = 0;
                v216.m256i_i64[0] = v214;
                v216.m256i_i32[2] = 0;
                if (v214 != 0) {
                    if ((v216.m256i_i32[2] < v214.length) && (v216.m256i_i32[2] >= 0)) {
                        v90 = GetPrimitiveArrayCritical(v214, 0);
                        v216.m256i_i32[0] = *(v90 + v216.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v214, v90, 2);
                        v216.m256i_i64[0] = ((long)v216.m256i_u32[0]) << 56;
                        v216.m256i_i64[1] = v214;
                        v216.m256i_i32[4] = 1;
                        if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                            v92 = GetPrimitiveArrayCritical(v214, 0);
                            v216.m256i_i32[2] = *(v92 + v216.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v214, v92, 2);
                            v216.m256i_i64[2] = 2;
                            v216.m256i_i64[0] = ((long)v216.m256i_u8[8]) << 48;
                            v216.m256i_i64[1] = v214;
                            if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                                v94 = GetPrimitiveArrayCritical(v214, 0);
                                v216.m256i_i32[2] = *(v94 + v216.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v214, v94, 2);
                                v216.m256i_i64[2] = 3;
                                v216.m256i_i64[0] = ((long)v216.m256i_u8[8]) << 40;
                                v216.m256i_i64[1] = v214;
                                if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                                    v96 = GetPrimitiveArrayCritical(v214, 0);
                                    v216.m256i_i32[2] = *(v96 + v216.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v214, v96, 2);
                                    v216.m256i_i64[2] = 4;
                                    v216.m256i_i64[0] = ((long)v216.m256i_u8[8]) << 32;
                                    v216.m256i_i64[1] = v214;
                                    if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                                        v98 = GetPrimitiveArrayCritical(v214, 0);
                                        v216.m256i_i32[2] = *(v98 + v216.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v214, v98, 2);
                                        v216.m256i_i64[2] = 5;
                                        v216.m256i_i64[0] = (int)(v216.m256i_i32[2] << 24);
                                        v216.m256i_i64[1] = v214;
                                        if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                                            v100 = GetPrimitiveArrayCritical(v214, 0);
                                            v216.m256i_i32[2] = *(v100 + v216.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v214, v100, 2);
                                            v216.m256i_i64[2] = 6;
                                            v216.m256i_i64[0] = v216.m256i_u8[8] << 16;
                                            v216.m256i_i64[1] = v214;
                                            if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                                                v102 = GetPrimitiveArrayCritical(v214, 0);
                                                v216.m256i_i32[2] = *(v102 + v216.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v214, v102, 2);
                                                v216.m256i_i64[2] = 7;
                                                v216.m256i_i64[0] = (int)(v216.m256i_i16[4] << 8);
                                                v216.m256i_i64[1] = v214;
                                                if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                                                    v104 = GetPrimitiveArrayCritical(v214, 0);
                                                    v216.m256i_i32[2] = *(v104 + v216.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v214, v104, 2);
                                                    v216.m256i_i64[0] = v216.m256i_u8[8];
                                                    v216.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v216.m256i_u64[1]) = *v216.m256i_i8;
                                                    v216.m256i_i64[0] = v216.m256i_i64[2];
                                                    v216.m256i_i32[2] = 8;
                                                    v106 = new byte[8];
                                                    v216.m256i_i64[1] = v106;
                                                    if (v106 != 0) {
                                                        v107 = 0 + 1;
                                                        while (1) {
                                                            v232 = v233;
                                                            v233 = v214;
                                                            v216.m256i_i64[2] = v106;
                                                            v216.m256i_i32[6] = 0;
                                                            v217 = (int)(SHIBYTE(v216.m256i_u64[1]));
                                                            v119 = jni_558(env);
                                                            if (v216.m256i_i32[6] >= v119) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v106, v216.m256i_u32[6], 1, v217, String.class);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v216.m256i_i32[6] = 1;
                                                            v217 = (int)(SBYTE6(v216.m256i_u64[1]));
                                                            v121 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v121) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v216.m256i_i64[1], v216.m256i_u32[6], 1, v217);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v216.m256i_i32[6] = 2;
                                                            v217 = (int)(SBYTE5(v216.m256i_u64[1]));
                                                            v123 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v123) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v216.m256i_i64[1], v216.m256i_u32[6], 1, v217);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v216.m256i_i32[6] = 3;
                                                            v125 = (int)(v216.m256i_u64[1] >>> 32);
                                                            v125 = SBYTE4(v216.m256i_u64[1]);
                                                            v126 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v126) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v216.m256i_i64[1], v216.m256i_u32[6], 1, v125);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v216.m256i_i32[6] = 4;
                                                            v128 = v216.m256i_u64[1] >> 24;
                                                            v128 = SBYTE3(v216.m256i_u64[1]);
                                                            v129 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v129) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v216.m256i_i64[1], v216.m256i_u32[6], 1, v128);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v216.m256i_i32[6] = 5;
                                                            v131 = v216.m256i_u64[1] >> 16;
                                                            v131 = SBYTE2(v216.m256i_u64[1]);
                                                            v132 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v132) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v216.m256i_i64[1], v216.m256i_u32[6], 1, v131);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v216.m256i_i32[6] = 6;
                                                            v134 = v216.m256i_u64[1] >> 8;
                                                            v134 = SBYTE1(v216.m256i_u64[1]);
                                                            v135 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v135) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v216.m256i_i64[1], v216.m256i_u32[6], 1, v134);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v216.m256i_i32[6] = 7;
                                                            v217 = (int)(((int)(v216.m256i_u64[1] >>> 32)) >>> 32);
                                                            v217 = (byte)v216.m256i_u64[1];
                                                            v137 = v216.m256i_i64[1].length;
                                                            if ((v216.m256i_i32[6] >= v137) || (v216.m256i_i32[6] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v216.m256i_i64[1], v216.m256i_u32[6], 1, v217);
                                                            v216.m256i_i64[1] = v214;
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v216.m256i_i64[1] == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v216.m256i_i64[1] = v216.m256i_i64[1].doFinal(v216.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v216.m256i_i32[4] = 0;
                                                            if (v216.m256i_i64[1] == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v141 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[4] >= v141) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v142 = GetPrimitiveArrayCritical(v216.m256i_i64[1], 0);
                                                            v216.m256i_i32[2] = *(v142 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v216.m256i_i64[1], v142, 2);
                                                            v216.m256i_i64[1] = ((long)v216.m256i_u32[2]) << 56;
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v216.m256i_i32[6] = 1;
                                                            v143 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v143) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v144 = GetPrimitiveArrayCritical(v216.m256i_i64[1], 0);
                                                            v216.m256i_i32[4] = *(v144 + v216.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v216.m256i_i64[1], v144, 2);
                                                            v216.m256i_i64[3] = 2;
                                                            v216.m256i_i64[1] = ((long)v216.m256i_u8[16]) << 48;
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v145 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v145) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v146 = GetPrimitiveArrayCritical(v216.m256i_i64[1], 0);
                                                            v216.m256i_i32[4] = *(v146 + v216.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v216.m256i_i64[1], v146, 2);
                                                            v216.m256i_i64[3] = 3;
                                                            v216.m256i_i64[1] = ((long)v216.m256i_u8[16]) << 40;
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v147 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v147) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v148 = GetPrimitiveArrayCritical(v216.m256i_i64[1], 0);
                                                            v216.m256i_i32[4] = *(v148 + v216.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v216.m256i_i64[1], v148, 2);
                                                            v216.m256i_i64[3] = 4;
                                                            v216.m256i_i64[1] = ((long)v216.m256i_u8[16]) << 32;
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v149 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v149) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v150 = GetPrimitiveArrayCritical(v216.m256i_i64[1], 0);
                                                            v216.m256i_i32[4] = *(v150 + v216.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v216.m256i_i64[1], v150, 2);
                                                            v216.m256i_i64[3] = 5;
                                                            v216.m256i_i64[1] = (int)(v216.m256i_i32[4] << 24);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v151 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v151) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v152 = GetPrimitiveArrayCritical(v216.m256i_i64[1], 0);
                                                            v216.m256i_i32[4] = *(v152 + v216.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v216.m256i_i64[1], v152, 2);
                                                            v216.m256i_i64[3] = 6;
                                                            v216.m256i_i64[1] = v216.m256i_u8[16] << 16;
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v153 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v153) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v154 = GetPrimitiveArrayCritical(v216.m256i_i64[1], 0);
                                                            v216.m256i_i32[4] = *(v154 + v216.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v216.m256i_i64[1], v154, 2);
                                                            v216.m256i_i64[3] = 7;
                                                            v216.m256i_i64[1] = (int)(v216.m256i_i16[8] << 8);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v155 = v216.m256i_i64[1].length;
                                                            if ((v216.m256i_i32[6] >= v155) || (v216.m256i_i32[6] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            v156 = GetPrimitiveArrayCritical(v216.m256i_i64[1], 0);
                                                            v216.m256i_i32[4] = *(v156 + v216.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v216.m256i_i64[1], v156, 2);
                                                            v216.m256i_i64[3] = 255;
                                                            v216.m256i_i64[1] = v216.m256i_u8[16];
                                                            *(v216.m256i_u64[1]) = *v216.m256i_i8;
                                                            v216.m256i_i64[0] = v216.m256i_i64[2];
                                                            if (v231 >= 0xFF) {
                                                            } else {
                                                                v157 = v231 + 1;
                                                            }
                                                            if (v216.m256i_i32[2] != 0) {
                                                                if (v71 == 0) {
                                                                    // goto LABEL_235;
                                                                }
                                                                if ((((int)v215) >= v71.length) || (((int)v215) < 0)) {
                                                                    // goto LABEL_223;
                                                                }
                                                                SetLongArrayRegion(v71, (int)v215, 1, v216.m256i_i64[0], Cipher.class);
                                                                v214 = v232;
                                                                v215 = v233;
                                                                if (((int)v232) < ((int)v233)) {
                                                                    if (v157 == 255) {
                                                                    } else {
                                                                        v56 = v157 + 1;
                                                                    }
                                                                    v215 = v232;
                                                                    v198 = v232 + 8;
                                                                    v216.m256i_i32[0] = v232 + 8;
                                                                    // goto LABEL_96;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(88459, v236))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v169 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v236 = v169.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v171 = NewGlobalRef(v236);
                                                                    v164 = sub_46EF4360ED20(env, 88459, v171);
                                                                }
                                                                v214 = sub_46EF4360F510(env, v164);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v214 == 0) {
                                                                    // goto LABEL_235;
                                                                }
                                                                if ((((int)v164) >= v214.length) || (((int)v164) < 0)) {
                                                                    // goto LABEL_223;
                                                                }
                                                                SetLongArrayRegion(v71, (int)v164, 1, v216.m256i_i64[0], String.class);
                                                                v214 = v232;
                                                                v215 = v233;
                                                                if (((int)v232) >= ((int)v233)) {
                                                                    CNI.b = v71;
                                                                    v207 = new ConcurrentHashMap();
                                                                    if (v207 != 0) {
                                                                        if (v207 == 0) {
                                                                            // goto LABEL_235;
                                                                        }
                                                                        super.<init>();
                                                                        CNI.c = v207;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v157 == 255) {
                                                                    // goto LABEL_187;
                                                                }
                                                                ++v157;
                                                            }
                                                            // label LABEL_187:
                                                            v232 = 0;
                                                            v215 = v232;
                                                            v114 = v232 + 8;
                                                            v216.m256i_i32[0] = v114;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v164 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v214 = v164.substring(v215);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(88460, v235))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v176 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v235 = v176.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v178 = NewGlobalRef(v235);
                                                                v175 = sub_46EF4360ED20(env, 88460, v178);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v214 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v214 = v214.getBytes(v175);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v215 = v107;
                                                            v216.m256i_i64[0] = v214;
                                                            v216.m256i_i32[2] = 0;
                                                            if (v214 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            if (v216.m256i_i32[2] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[2] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v181 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[0] = *(v181 + v216.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v214, v181, 2);
                                                            v216.m256i_i64[0] = ((long)v216.m256i_u32[0]) << 56;
                                                            v216.m256i_i64[1] = v214;
                                                            v216.m256i_i32[4] = 1;
                                                            if (v216.m256i_i32[4] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v183 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v183 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v183, 2);
                                                            v216.m256i_i64[2] = 2;
                                                            v216.m256i_i64[0] = ((long)v216.m256i_u8[8]) << 48;
                                                            v216.m256i_i64[1] = v214;
                                                            if (v216.m256i_i32[4] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v185 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v185 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v185, 2);
                                                            v216.m256i_i64[2] = 3;
                                                            v216.m256i_i64[0] = ((long)v216.m256i_u8[8]) << 40;
                                                            v216.m256i_i64[1] = v214;
                                                            if (v216.m256i_i32[4] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v187 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v187 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v187, 2);
                                                            v216.m256i_i64[2] = 4;
                                                            v216.m256i_i64[0] = ((long)v216.m256i_u8[8]) << 32;
                                                            v216.m256i_i64[1] = v214;
                                                            if (v216.m256i_i32[4] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v189 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v189 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v189, 2);
                                                            v216.m256i_i64[2] = 5;
                                                            v216.m256i_i64[0] = (int)(v216.m256i_i32[2] << 24);
                                                            v216.m256i_i64[1] = v214;
                                                            if (v216.m256i_i32[4] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v191 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v191 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v191, 2);
                                                            v216.m256i_i64[2] = 6;
                                                            v216.m256i_i64[0] = v216.m256i_u8[8] << 16;
                                                            v216.m256i_i64[1] = v214;
                                                            if (v216.m256i_i32[4] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v193 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v193 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v193, 2);
                                                            v216.m256i_i64[2] = 7;
                                                            v216.m256i_i64[0] = (int)(v216.m256i_i16[4] << 8);
                                                            v216.m256i_i64[1] = v214;
                                                            if ((v216.m256i_i32[4] >= v214.length) || (v216.m256i_i32[4] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            v195 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v195 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v195, 2);
                                                            *v216.m256i_i8 = v216.m256i_u8[8] | ((int)v216.m256i_u64[0]);
                                                            *(v216.m256i_u64[1]) = *v216.m256i_i8;
                                                            v216.m256i_i64[0] = v216.m256i_i64[2];
                                                            v216.m256i_i32[2] = 8;
                                                            v216.m256i_i64[1] = new byte[8];
                                                            v107 = v107 + 1;
                                                            if (v216.m256i_i64[1] == 0) {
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
