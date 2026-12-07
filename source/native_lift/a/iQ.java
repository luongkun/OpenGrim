package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/iQ
public class iQ {

    private static int E; // I
    private Set y; // Ljava/util/Set;
    private boolean f; // Z
    private int J; // I
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] e; // [Ljava/lang/Object;
    private static String[] g; // [Ljava/lang/String;

    public iQ(long arg0, Set arg1, boolean arg2) {
        // non-native constructor; body in original jar
    }

    static iQ n(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static jB F(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static jB P(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3b3db500  (([Ljava/lang/Object;)Z)
    // lift confidence: low
     boolean a(Object[] arg0) {
            byte v15;
            long v18;
            long v22;
            long v29;
            long v36;
            long v40;
            long v43;
            long v44;
            long v48;
            long v53;
            long v55;
            long v62;
            long v70;
            long v80;
            long v82;
            long v88;
            long v91;
            long v93;
            Object[] v94 = new Object[10];

        if (arg0 == 0) {
            // label LABEL_48:
            // goto LABEL_51;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_51;
        }
        if ((arg0[1] instanceof tt) == 0) {
            // goto LABEL_49;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof bf) == 0) {
            // label LABEL_49:
            // label LABEL_50:
            // label LABEL_51:
            return false;
        }
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        v15 = arg0[2] instanceof Long;
        if (v15 == 0) {
            // goto LABEL_50;
        }
        if (arg0[2] == 0) {
            // goto LABEL_48;
        }
        v18 = arg0[2].longValue();
        v22 = iQ.a ^ v18;
        if (self == 0) {
        }
        return false;
        v93 = 3;
        v29 = Boolean.valueOf(self.f);
        if (self.f == 0) {
            // goto LABEL_48;
        }
        self.f[0] = /*value unresolved*/ null;
        if (arg0[1] == 0) {
            // goto LABEL_48;
        }
        arg0[1][0] = /*value unresolved*/ null;
        v36 = Long.valueOf(v22 ^ 0x39260BDE2983);
        // [invalid target] v22 ^ 0x39260BDE2983[0] = /*value unresolved*/ null;
        if (arg0[0] == 0) {
            // goto LABEL_48;
        }
        arg0[0][0] = /*value unresolved*/ null;
        if (((int)(NativeSupport.raw(33929, stack))) == 0) {
            v53 = Object.lookup();
            return false;
            v55 = new Class[3];
            v55[0] = MethodHandles.Lookup.class;
            v55[1] = String.class;
            v55[2] = MethodType.class;
            v62 = MethodType.methodType();
            return false;
            v53.findStatic();
            v70 = new Class[4];
            v70[0] = Object.class;
            v70[1] = Object.class;
            v70[2] = Long.TYPE;
            v70[3] = Long.TYPE;
            v80 = MethodType.methodType();
            v82 = new Object[3];
            v82[0] = v53;
            v82[1] = "\u00d8";
            v82[2] = v80;
            v88 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v40 = new Object[4];
        v40[0] = self;
        v40[1] = arg0[0];
        v43 = Long.valueOf();
        v40[2] = v43;
        v44 = Long.valueOf();
        v40[3] = v44;
        v48 = InternalUtil.invokeSpread();
        v91 = (int)(v48.booleanValue());
    }

    // native EA: 0x46ef3b3dc7c0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
     boolean j(Object[] arg0) {
            byte v15;
            long v18;
            long v22;
            long v24;
            long v29;
            long v30;
            long v34;
            long v40;
            long v47;
            long v49;
            long v52;
            long v58;
            long v61;
            long v67;
            long v70;
            long v72;
            long v78;
            boolean v80;
            long v86;
            long v95;
            long v99;
            long v101;
            long v103;
            long v107;
            long v110;
            long v111;
            long v112;
            long v114;
            long v117;
            long v123;
            long v124;
            long v128;
            long v130;
            long v131;
            long v133;
            long v140;
            long v142;
            long v148;
            long v149;
            long v154;
            long v156;
            long v159;
            long v160;
            long v162;
            long v164;
            long v170;
            long v174;
            long v176;
            long v179;
            long v183;
            long v193;
            long v200;
            long v203;
            long v205;
            long v211;
            long v213;
            long v215;
            long v220;
            long v221;
            long v225;
            long v228;
            long v230;
            long v237;
            long v242;
            long v251;
            long v253;
            long v259;
            long v262;
            long v267;
            long v268;
            Object[] v269 = new Object[6];
            long v270;
            long v271;

        if (arg0 == 0) {
            // goto LABEL_216;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_217;
        }
        if ((arg0[0] instanceof bf) == 0) {
            // goto LABEL_44;
        }
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        if ((arg0[1] instanceof tt) == 0) {
            // label LABEL_44:
            // label LABEL_45:
            // goto LABEL_217;
        }
        if (arg0.length <= 2) {
            // goto LABEL_6;
        }
        v15 = arg0[2] instanceof Long;
        if (v15 == 0) {
            // goto LABEL_45;
        }
        if (arg0[2] == 0) {
            // label LABEL_216:
            // label LABEL_217:
            return false;
        }
        v18 = arg0[2].longValue();
        v22 = iQ.a ^ v18;
        if (((int)(NativeSupport.raw(33930, v267))) == 0) {
            v47 = Object.lookup();
            return false;
            v49 = new Class[3];
            v52 = env;
            NativeSupport.raw(a1, v49, 0, MethodHandles.Lookup.class);
            v49[1] = String.class;
            v49[2] = MethodType.class;
            v58 = MethodType.methodType();
            v271 = v47.findStatic();
            return false;
            v61 = new Class[2];
            v67 = GetStaticObjectField(Long.class);
            v61[0] = v67;
            v61[1] = Long.TYPE;
            v70 = MethodType.methodType();
            v72 = new Object[3];
            v72[0] = v47;
            v72[1] = "\u00ea";
            v72[2] = v70;
            v267 = InternalUtil.invokeMethodHandle();
            v267 = InternalUtil.spreadOf();
            v78 = NewGlobalRef(v267);
            v267 = sub_46EF4360ED20(a1, 33930, v78);
        }
        v24 = new Object[2];
        v29 = Long.valueOf();
        v24[0] = v29;
        v30 = Long.valueOf();
        v24[1] = v30;
        v34 = InternalUtil.invokeSpread();
        if (v34 != 0) {
            // goto LABEL_30;
        }
        // goto LABEL_74;
        v110 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        if (NativeSupport.hasException()) {
            // label LABEL_111:
            v111 = NativeSupport.exceptionOccurred();
            // goto LABEL_112;
        }
        // label LABEL_74:
        v268 = self.f;
        v80 = ((int)v268) == 0;
        if (v80) {
            // label LABEL_30:
            v40 = Long.valueOf(v22 ^ 0x3E291A45E625);
        // [invalid target] v22 ^ 0x3E291A45E625[0] = /*value unresolved*/ null;
            if (arg0[1] == 0) {
                // goto LABEL_216;
            }
            arg0[1][0] = /*value unresolved*/ null;
            if (arg0[0] == 0) {
                // goto LABEL_216;
            }
            arg0[0][0] = /*value unresolved*/ null;
            v268 = self.a(arg0[0]);
            return false;
            // goto LABEL_216;
            return false;
        }
        if (Object.class == 0) {
            // goto LABEL_135;
        }
        // goto LABEL_135;
        if (Boolean.class == 0) {
            // goto LABEL_135;
        }
        if (Boolean.class == 0) {
            // goto LABEL_135;
        }
        v86 = env;
        if (Boolean.valueOf == 0) {
            // goto LABEL_200;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_135;
        }
        v270 = 3;
        v270 = *((&0) + 1);
        if (0 != 0) {
            0[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_135;
            }
            if (arg0[1] != 0) {
                arg0[1][0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_135;
                }
                if (Long.class == 0) {
                    // goto LABEL_135;
                }
                if (Long.class == 0) {
                    // goto LABEL_135;
                }
                v86 = env;
                if (Long.valueOf == 0) {
                    // goto LABEL_200;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_135;
                }
                v95 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] v22 ^ 0x3A4FC36B3218[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_135;
                }
                if (arg0[0] != 0) {
                    arg0[0][0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_135;
                    }
                    if (((int)(NativeSupport.raw(33932, v267))) != 0) {
                        // goto LABEL_96;
                    }
                    // label LABEL_135:
                    v131 = NativeSupport.exceptionOccurred();
                    // goto LABEL_201;
                    v86 = env;
                    if (Class.class == 0) {
                        // goto LABEL_200;
                    }
                    v176 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v86 = env;
                    // label LABEL_200:
                    v131 = NativeSupport.raw(a1);
                    // goto LABEL_201;
                    NativeSupport.raw(a1, v176, 2, v179);
                    if (methodType == 0) {
                        // goto LABEL_135;
                    }
                    v183 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_135;
                    }
                    // goto LABEL_135;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_135;
                    }
                    v142 = env;
                    NativeSupport.raw(a1, aBxes);
                    v271 = v174.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_135;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_135;
                    }
                    v162 = env;
                    NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                    v86 = env;
                    if (Class.class == 0) {
                        // goto LABEL_200;
                    }
                    v193 = NativeSupport.raw(a1, 4, Class.class, 0);
                    v86 = env;
                    if (Object.class == 0) {
                        // goto LABEL_200;
                    }
                    NativeSupport.raw(a1, v193, 0, Object.class);
                    v193[1] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_135;
                    }
                    v162 = env;
                    v200 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v193[2] = v200;
                    v193[3] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_135;
                    }
                    v203 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_135;
                    }
                    v86 = env;
                    v205 = NativeSupport.raw(a1, 3, Object.class, 0, v193, v183);
                    v205[0] = v174;
                    v205[1] = "\u00d8";
                    v205[2] = v203;
                    v267 = InternalUtil.invokeMethodHandle();
                    v267 = InternalUtil.spreadOf();
                    v211 = NewGlobalRef(v267);
                    v267 = sub_46EF4360ED20(a1, 33932, v211);
                    // label LABEL_96:
                    v86 = env;
                    v99 = NativeSupport.raw(a1, 4, Object.class, 0);
                    v99[0] = v268;
                    v99[1] = arg0[0];
                    v101 = Long.valueOf();
                    v99[2] = v101;
                    v103 = Long.valueOf();
                    v99[3] = v103;
                    v107 = InternalUtil.invokeSpread();
                    v268 = (int)(v107.booleanValue());
                    return false;
                    // goto LABEL_135;
                    // goto LABEL_200;
                    // goto LABEL_135;
                    // goto LABEL_200;
                    // goto LABEL_250;
                    // label LABEL_251:
                    v131 = NativeSupport.raw(a1);
                    // label LABEL_201:
                    v213 = env;
                    if (Pl.class != 0) {
                        if ((NativeSupport.raw(a1, v131, Pl.class)) != 0) {
                            // goto LABEL_203;
                        }
                    } else {
                        NativeSupport.raw(a1);
                    }
                    // label LABEL_221:
                    Throw(v131);
                    return false;
                }
            }
        }
        // label LABEL_156:
        v162 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_135;
        // label LABEL_250:
        v131 = NativeSupport.raw(a1);
        // goto LABEL_201;
        // goto LABEL_111;
        v111 = NativeSupport.raw(a1);
        // label LABEL_112:
        v114 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_129;
        }
        if ((NativeSupport.raw(a1, v111, Pl.class)) != 0) {
            if (((int)(NativeSupport.raw(33931, v267))) != 0) {
                // label LABEL_115:
                v86 = env;
                if (Object.class == 0) {
                    // goto LABEL_200;
                }
                v117 = NativeSupport.raw(a1, 3, Object.class, 0, v24);
                v117[0] = v111;
                if (Long.class == 0) {
                    // goto LABEL_135;
                }
                if (Long.class == 0) {
                    // goto LABEL_135;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_135;
                }
                v123 = Long.valueOf();
                v117[1] = v123;
                if (NativeSupport.hasException()) {
                    // goto LABEL_135;
                }
                v124 = Long.valueOf();
                v117[2] = v124;
                if (NativeSupport.hasException()) {
                    // goto LABEL_135;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_135;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_135;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_135;
                }
                v128 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_135;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_135;
                }
                if (v128 != 0) {
                    Throw();
                    // goto LABEL_135;
                }
                // goto LABEL_156;
            }
            if (Object.class == 0) {
                // goto LABEL_135;
            }
            if (lookup == 0) {
                // goto LABEL_135;
            }
            v130 = Object.lookup();
            // goto LABEL_135;
            v86 = env;
            if (Class.class == 0) {
                // goto LABEL_200;
            }
            v133 = NativeSupport.raw(a1, 3, Class.class, 0);
            v86 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_200;
            }
            NativeSupport.raw(a1, v133, 0, MethodHandles.Lookup.class);
            v86 = env;
            if (String.class == 0) {
                // goto LABEL_200;
            }
            NativeSupport.raw(a1, v133, 1, String.class);
            v86 = env;
            if (MethodType.class == 0) {
                // goto LABEL_200;
            }
            NativeSupport.raw(a1, v133, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_135;
            }
            v140 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_135;
            }
            // goto LABEL_135;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_135;
            }
            v142 = env;
            if (self.findStatic == 0) {
                // goto LABEL_251;
            }
            v262 = NativeSupport.raw(a1, aBxes);
            v130.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_135;
            }
            v148 = env;
            v149 = NativeSupport.raw(a1, 3, Class.class, 0, v262, v140, MethodHandles.Lookup.class, v267);
            v148 = env;
            NativeSupport.raw(a1, v149, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_155;
            }
            v154 = env;
            if (Long.TYPE == 0) {
                v160 = NativeSupport.raw(a1);
                // goto LABEL_168;
            }
            v156 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v149[1] = v156;
            v149[2] = Long.TYPE;
            // label LABEL_155:
            // label LABEL_168:
            if ((v160 instanceof Pl) == 0) {
                Throw(v160);
                return false;
            }
            // goto LABEL_204;
            v148 = env;
            v164 = NativeSupport.raw(a1, 3, Object.class, 0, v149);
            v164[0] = v130;
            v164[1] = "\u00ea";
            v164[2] = v159;
            v267 = InternalUtil.invokeMethodHandle();
            v267 = InternalUtil.spreadOf();
            v170 = NewGlobalRef(v267);
            v267 = sub_46EF4360ED20(a1, 33931, v170);
            // goto LABEL_115;
            // goto LABEL_155;
            v160 = NativeSupport.raw(a1);
            // goto LABEL_168;
            v112 = NativeSupport.exceptionOccurred();
            // label LABEL_129:
            // goto LABEL_221;
        }
        if ((v112 instanceof Pl) == 0) {
            // goto LABEL_221;
        }
        // label LABEL_203:
        // label LABEL_204:
        if (((int)(NativeSupport.raw(33933, v267))) == 0) {
            v228 = Object.lookup();
            return false;
            v230 = new Class[3];
            v230[0] = MethodHandles.Lookup.class;
            v230[1] = String.class;
            v230[2] = MethodType.class;
            v237 = MethodType.methodType();
            return false;
            v228.findStatic();
            return false;
            v242 = new Class[3];
            v242[0] = Object.class;
            v242[1] = Long.TYPE;
            v242[2] = Long.TYPE;
            v251 = MethodType.methodType();
            v253 = new Object[3];
            v253[0] = v228;
            v253[1] = "\u00ea";
            v253[2] = v251;
            v267 = InternalUtil.invokeMethodHandle();
            v267 = InternalUtil.spreadOf();
            v259 = NewGlobalRef(v267);
            v267 = sub_46EF4360ED20(a1, 33933, v259);
        }
        v215 = new Object[3];
        v215[0] = v112;
        v220 = Long.valueOf();
        v215[1] = v220;
        v221 = Long.valueOf();
        v215[2] = v221;
        v225 = InternalUtil.invokeSpread();
        if (v225 != 0) {
            Throw();
            return false;
        }
        // goto LABEL_216;
    }

    // native EA: 0x46ef3b3df7c0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
     boolean w(Object[] arg0) {
            byte v11;
            long v15;
            long v33;
            long v35;
            long v40;
            long v41;
            long v45;
            long v51;
            long v52;
            long v53;
            long v56;
            long v58;
            long v59;
            long v65;
            long v66;
            long v70;
            long v73;
            long v76;
            long v81;
            long v85;
            long v91;
            long v94;
            long v96;
            long v102;
            long v106;
            long v108;
            long v111;
            long v112;
            long v118;
            long v119;
            long v122;
            long v123;
            long v127;
            long v128;
            long v134;
            long v135;
            long v139;
            long v141;
            long v142;
            byte v143;
            long v145;
            long v148;
            long v152;
            long v154;
            long v160;
            long v161;
            long v166;
            long v168;
            long v171;
            long v172;
            long v173;
            long v176;
            long v177;
            long v183;
            long v184;
            long v188;
            long v190;
            long v191;
            long v193;
            long v196;
            long v200;
            long v202;
            long v208;
            long v209;
            long v214;
            long v216;
            long v219;
            long v220;
            long v223;
            long v228;
            long v229;
            long v233;
            long v234;
            long v238;
            long v240;
            long v247;
            long v252;
            long v261;
            long v263;
            long v269;
            long v278;
            long v281;
            long v285;
            long v287;
            long v293;
            long v294;
            long v299;
            long v301;
            long v304;
            long v306;
            long v312;
            long v315;
            long v316;
            long v322;
            long v323;
            long v327;
            long v329;
            long v330;
            long v332;
            long v334;
            long v341;
            long v343;
            long v349;
            long v350;
            long v355;
            long v357;
            long v360;
            long v362;
            long v368;
            long v370;
            long v372;
            long v374;
            long v375;
            long v378;
            long v384;
            long v393;
            long v395;
            long v402;
            long v405;
            long v407;
            long v413;
            long v415;
            long v421;
            long v422;
            long v426;
            long v429;
            long v431;
            long v435;
            long v437;
            long v444;
            long v449;
            long v458;
            long v460;
            long v469;
            long v473;
            long v477;
            long v483;
            long v489;
            long v495;
            long v498;
            long v499;
            long v504;
            long v506;
            long v507;
            long v514;
            long v516;
            long v522;
            long v523;
            long v528;
            long v530;
            long v533;
            long v535;
            long v541;
            long v553;
            long v557;
            long v559;
            long v566;
            long v573;
            long v575;
            long v582;
            long v585;
            long v587;
            long v593;
            long v595;
            long v597;
            long v599;
            long v603;
            long v605;
            long v609;
            long v611;
            long v618;
            long v623;
            long v632;
            long v634;
            long v640;
            long v642;
            long v647;
            long v648;
            long v652;
            long v653;
            long v655;
            long v661;
            long v662;
            long v666;
            long v671;
            long v673;
            long v676;
            long v678;
            long v681;
            long v687;
            long v688;
            Object[] v689 = new Object[6];
            long v690;
            long v692;
            long v694;
            long v696;
            long v697;

        if (arg0 == 0) {
            // goto LABEL_225;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_226;
        }
        v11 = arg0[2] instanceof Long;
        if (v11 == 0) {
            // label LABEL_69:
            // goto LABEL_226;
        }
        if (arg0[2] == 0) {
            // goto LABEL_225;
        }
        v15 = arg0[2].longValue();
        if (arg0 == 0) {
            // goto LABEL_225;
        }
        if ((((int)4) >= arg0.length) || (((int)4) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[4] instanceof wX) == 0) {
            // label LABEL_70:
            // goto LABEL_69;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof bf) == 0) {
            // goto LABEL_70;
        }
        if (arg0 == 0) {
            // goto LABEL_225;
        }
        if ((((int)3) >= arg0.length) || (((int)3) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[3] instanceof wX) == 0) {
            // goto LABEL_70;
        }
        if (arg0 == 0) {
            // goto LABEL_225;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[1] instanceof tt) == 0) {
            // goto LABEL_70;
        }
        v33 = iQ.a ^ v15;
        if (((int)(NativeSupport.raw(33934, v687))) == 0) {
            v694 = Object.lookup();
            return false;
            v73 = new Class[3];
            v76 = env;
            NativeSupport.raw(a1, v73, 0, MethodHandles.Lookup.class);
            v73[1] = String.class;
            v73[2] = MethodType.class;
            v81 = MethodType.methodType();
            v694 = v694.findStatic();
            return false;
            v85 = new Class[2];
            v91 = GetStaticObjectField(Long.class);
            v85[0] = v91;
            v85[1] = Long.TYPE;
            v94 = MethodType.methodType();
            v96 = new Object[3];
            v96[0] = v694;
            v96[1] = "\u00ea";
            v96[2] = v94;
            v687 = InternalUtil.invokeMethodHandle();
            v687 = InternalUtil.spreadOf();
            v102 = NewGlobalRef(v687);
            v687 = sub_46EF4360ED20(a1, 33934, v102);
        }
        v35 = new Object[2];
        v40 = Long.valueOf();
        v35[0] = v40;
        v41 = Long.valueOf();
        v35[1] = v41;
        v45 = InternalUtil.invokeSpread();
        if (v45 == 0) {
            if (Object.class == 0) {
                // goto LABEL_125;
            }
            // goto LABEL_125;
            if (arg0[4] != 0) {
                arg0[4][0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_101;
                }
                if (arg0[3] != 0) {
                    arg0[3][0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_101;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_125;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_125;
                    }
                    v118 = env;
                    if (Long.valueOf == 0) {
                        v123 = NativeSupport.raw(a1);
                        // goto LABEL_126;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_101;
                    }
                    v119 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] v33 ^ 0x46A2DD6C6F43[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_101;
                    }
                    if (iQ.class == 0) {
                        // goto LABEL_125;
                    }
                    if (self.z == 0) {
                        // goto LABEL_125;
                    }
                    v688 = self.z(v33 ^ 0x46A2DD6C6F43);
                    if (((int)v688) != 0) {
                        return false;
                    }
                    // goto LABEL_44;
                    // label LABEL_101:
                    v106 = NativeSupport.exceptionOccurred();
                    v108 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_528;
                    }
                    if ((NativeSupport.raw(a1, v106, Pl.class)) == 0) {
                        if ((v106 instanceof Pl) == 0) {
                            // goto LABEL_663;
                        }
                        // label LABEL_212:
                        // goto LABEL_213;
                    }
                    // goto LABEL_128;
                }
            }
            v122 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_125:
            v123 = NativeSupport.exceptionOccurred();
            // goto LABEL_126;
            v123 = NativeSupport.raw(a1);
            // label LABEL_126:
            v108 = env;
            if (Pl.class == 0) {
                // goto LABEL_528;
            }
            if ((NativeSupport.raw(a1, v123, Pl.class)) == 0) {
                v143 = v123 instanceof Pl;
                // label LABEL_211:
                if (v143 == 0) {
                    // goto LABEL_663;
                }
                // goto LABEL_212;
            }
            // label LABEL_128:
            if (((int)(NativeSupport.raw(33935, v687))) != 0) {
                // goto LABEL_129;
            }
            // label LABEL_145:
            v142 = NativeSupport.exceptionOccurred();
            // label LABEL_209:
            v56 = env;
            if (Pl.class == 0) {
                // goto LABEL_662;
            }
            v143 = NativeSupport.raw(a1, v142, Pl.class);
            // goto LABEL_211;
            v127 = env;
            if (Class.class == 0) {
                // goto LABEL_208;
            }
            v193 = NativeSupport.raw(a1, 3, Class.class, 0);
            v127 = env;
            // label LABEL_208:
            v142 = NativeSupport.raw(a1);
            // goto LABEL_209;
            NativeSupport.raw(a1, v193, 2, v196);
            if (methodType == 0) {
                // goto LABEL_145;
            }
            v200 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_145;
            }
            // goto LABEL_145;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_145;
            }
            v202 = env;
            if (self.findStatic == 0) {
                v142 = NativeSupport.raw(a1);
                // goto LABEL_209;
            }
            v673 = NativeSupport.raw(a1, aBxes);
            v141.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_145;
            }
            if (Pl.class == 0) {
                // goto LABEL_530;
            }
            v208 = env;
            v209 = NativeSupport.raw(a1, 3, Class.class, 0, v673, v200, MethodHandles.Lookup.class, v687);
            v208 = env;
            NativeSupport.raw(a1, v209, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_207;
            }
            v214 = env;
            if (Long.TYPE == 0) {
                v220 = NativeSupport.raw(a1);
                // goto LABEL_491;
            }
            v216 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v209[1] = v216;
            v209[2] = Long.TYPE;
            // label LABEL_207:
            // label LABEL_491:
            if ((v220 instanceof Pl) == 0) {
                // goto LABEL_640;
            }
            // label LABEL_213:
            if (((int)(NativeSupport.raw(33936, v687))) == 0) {
                v238 = Object.lookup();
                return false;
                v240 = new Class[3];
                v240[0] = MethodHandles.Lookup.class;
                v240[1] = String.class;
                v240[2] = MethodType.class;
                v247 = MethodType.methodType();
                return false;
                v238.findStatic();
                return false;
                v252 = new Class[3];
                v252[0] = Object.class;
                v252[1] = Long.TYPE;
                v252[2] = Long.TYPE;
                v261 = MethodType.methodType();
                v263 = new Object[3];
                v263[0] = v238;
                v263[1] = "\u00ea";
                v263[2] = v261;
                v687 = InternalUtil.invokeMethodHandle();
                v687 = InternalUtil.spreadOf();
                v269 = NewGlobalRef(v687);
                // goto LABEL_446;
            }
            // label LABEL_214:
            v223 = new Object[3];
            v223[0] = v220;
            v228 = Long.valueOf();
            v223[1] = v228;
            v229 = Long.valueOf();
            v223[2] = v229;
            v233 = InternalUtil.invokeSpread();
            if (v233 != 0) {
                // label LABEL_224:
                v234 = env;
                // label LABEL_664:
                NativeSupport.raw(a1);
                return false;
            }
            // goto LABEL_225;
            return false;
            v208 = env;
            v489 = NativeSupport.raw(a1, 3, Object.class, 0, v209);
            v489[0] = v141;
            v489[1] = "\u00ea";
            v489[2] = v219;
            v687 = InternalUtil.invokeMethodHandle();
            v687 = InternalUtil.spreadOf();
            v495 = NewGlobalRef(v687);
            v687 = sub_46EF4360ED20(a1, 33935, v495);
            // label LABEL_129:
            v127 = env;
            v128 = NativeSupport.raw(a1, 3, Object.class, 0);
            v128[0] = v233;
            v134 = Long.valueOf();
            v128[1] = v134;
            v135 = Long.valueOf();
            v128[2] = v135;
            v139 = InternalUtil.invokeSpread();
            if (v139 != 0) {
                Throw();
            } else {
                v372 = env;
                if (NullPointerException.class == 0) {
                    v142 = NativeSupport.raw(a1);
                    // goto LABEL_209;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_145;
            // goto LABEL_208;
            // goto LABEL_207;
            v220 = NativeSupport.raw(a1);
            // goto LABEL_491;
        }
        // label LABEL_44:
        if (Object.class == 0) {
            // goto LABEL_51;
        }
        // goto LABEL_51;
        if (Long.class == 0) {
            // goto LABEL_51;
        }
        if (Long.class == 0) {
            // goto LABEL_51;
        }
        v51 = env;
        if (Long.valueOf == 0) {
            v53 = NativeSupport.raw(a1);
            // goto LABEL_52;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_51;
        }
        v52 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+4);
        // [invalid target] v33 ^ 0x44F0109A059A[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_51;
        }
        if (arg0[1] == 0) {
            // goto LABEL_315;
        }
        arg0[1][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // label LABEL_51:
            v53 = NativeSupport.exceptionOccurred();
            // goto LABEL_52;
        }
        if (arg0[0] == 0) {
            // goto LABEL_315;
        }
        arg0[0][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_51;
        }
        if (iQ.class == 0) {
            // goto LABEL_51;
        }
        if (self.a == 0) {
            // goto LABEL_51;
        }
        if (v139 == 0) {
            // label LABEL_315:
            v332 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_51;
            v53 = NativeSupport.raw(a1);
            // label LABEL_52:
            v56 = env;
            if (Pl.class == 0) {
                // goto LABEL_662;
            }
            if ((NativeSupport.raw(a1, v53, Pl.class)) == 0) {
                // goto LABEL_663;
            }
            if (((int)(NativeSupport.raw(33937, v687))) != 0) {
                // label LABEL_55:
                v58 = env;
                v59 = NativeSupport.raw(a1, 3, Object.class, 0);
                v59[0] = v53;
                v65 = Long.valueOf();
                v59[1] = v65;
                v66 = Long.valueOf();
                v59[2] = v66;
                v70 = InternalUtil.invokeSpread();
                if (v70 != 0) {
                    Throw();
                } else {
                    v370 = env;
                    if (NullPointerException.class == 0) {
                        v112 = NativeSupport.raw(a1);
                        // goto LABEL_168;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_108;
                // goto LABEL_167;
            }
            // label LABEL_108:
            v112 = NativeSupport.exceptionOccurred();
            // label LABEL_168:
            v56 = env;
            if (Pl.class == 0) {
                // goto LABEL_662;
            }
            if ((NativeSupport.raw(a1, v112, Pl.class)) == 0) {
                // goto LABEL_663;
            }
            // goto LABEL_170;
            v58 = env;
            if (Class.class == 0) {
                // goto LABEL_167;
            }
            v145 = NativeSupport.raw(a1, 3, Class.class, 0);
            v58 = env;
            // label LABEL_167:
            v112 = NativeSupport.raw(a1);
            // goto LABEL_168;
            NativeSupport.raw(a1, v145, 2, v148);
            if (methodType == 0) {
                // goto LABEL_108;
            }
            v152 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_108;
            }
            // goto LABEL_108;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_108;
            }
            v154 = env;
            if (self.findStatic == 0) {
                v112 = NativeSupport.raw(a1);
                // goto LABEL_168;
            }
            v671 = NativeSupport.raw(a1, aBxes);
            v111.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_108;
            }
            if (Pl.class == 0) {
                // goto LABEL_530;
            }
            v160 = env;
            v161 = NativeSupport.raw(a1, 3, Class.class, 0, v671, v152, MethodHandles.Lookup.class, v687);
            v160 = env;
            NativeSupport.raw(a1, v161, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_166;
            }
            v166 = env;
            if (Long.TYPE == 0) {
                v172 = NativeSupport.raw(a1);
                // goto LABEL_475;
            }
            v168 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v161[1] = v168;
            v161[2] = Long.TYPE;
            // label LABEL_166:
            // label LABEL_475:
            if ((v172 instanceof Pl) == 0) {
                // goto LABEL_640;
            }
            // label LABEL_171:
            if (((int)(NativeSupport.raw(33938, v687))) != 0) {
                // goto LABEL_172;
            }
            // label LABEL_188:
            v191 = NativeSupport.exceptionOccurred();
            // label LABEL_294:
            v56 = env;
            if (Pl.class == 0) {
                // goto LABEL_662;
            }
            if ((NativeSupport.raw(a1, v191, Pl.class)) == 0) {
                // goto LABEL_663;
            }
            // goto LABEL_296;
            v176 = env;
            if (Class.class == 0) {
                // goto LABEL_293;
            }
            v278 = NativeSupport.raw(a1, 3, Class.class, 0);
            v176 = env;
            // label LABEL_293:
            v191 = NativeSupport.raw(a1);
            // goto LABEL_294;
            NativeSupport.raw(a1, v278, 2, v281);
            if (methodType == 0) {
                // goto LABEL_188;
            }
            v285 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_188;
            }
            // goto LABEL_188;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_188;
            }
            v287 = env;
            if (self.findStatic == 0) {
                v191 = NativeSupport.raw(a1);
                // goto LABEL_294;
            }
            v676 = NativeSupport.raw(a1, aBxes);
            v190.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_188;
            }
            v293 = env;
            v294 = NativeSupport.raw(a1, 3, Class.class, 0, v676, v285, MethodHandles.Lookup.class);
            v293 = env;
            NativeSupport.raw(a1, v294, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_292;
            }
            v299 = env;
            if (Long.TYPE == 0) {
                v312 = NativeSupport.raw(a1);
                // goto LABEL_449;
            }
            v301 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v294[1] = v301;
            v294[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_292;
            }
            v304 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_292;
            }
            v293 = env;
            v306 = NativeSupport.raw(a1, 3, Object.class, 0, v294);
            v306[0] = v190;
            v306[1] = "\u00ea";
            v306[2] = v304;
            v687 = InternalUtil.invokeMethodHandle();
            v687 = InternalUtil.spreadOf();
            v498 = NewGlobalRef(v687);
            v687 = sub_46EF4360ED20(a1, 33938, v498);
            // label LABEL_172:
            v176 = env;
            v177 = NativeSupport.raw(a1, 3, Object.class, 0);
            v177[0] = v172;
            v183 = Long.valueOf();
            v177[1] = v183;
            v184 = Long.valueOf();
            v177[2] = v184;
            v188 = InternalUtil.invokeSpread();
            if (v188 != 0) {
                Throw();
            } else {
                v374 = env;
                if (NullPointerException.class == 0) {
                    v191 = NativeSupport.raw(a1);
                    // goto LABEL_294;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_188;
            // goto LABEL_293;
            // label LABEL_292:
            v312 = NativeSupport.exceptionOccurred();
            // label LABEL_449:
            if ((v312 instanceof Pl) == 0) {
                // goto LABEL_640;
            }
            // label LABEL_297:
            if (((int)(NativeSupport.raw(33939, v687))) != 0) {
                // goto LABEL_298;
            }
            if (Object.class == 0) {
                // goto LABEL_314;
            }
            if (lookup == 0) {
                // goto LABEL_314;
            }
            v329 = Object.lookup();
            // goto LABEL_314;
            v315 = env;
            if (Class.class == 0) {
                // goto LABEL_413;
            }
            v334 = NativeSupport.raw(a1, 3, Class.class, 0);
            v315 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_413;
            }
            NativeSupport.raw(a1, v334, 0, MethodHandles.Lookup.class);
            v315 = env;
            if (String.class == 0) {
                // goto LABEL_413;
            }
            NativeSupport.raw(a1, v334, 1, String.class);
            v315 = env;
            if (MethodType.class == 0) {
                // goto LABEL_413;
            }
            NativeSupport.raw(a1, v334, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_314;
            }
            v341 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_314;
            }
            // goto LABEL_314;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_314;
            }
            v343 = env;
            v678 = NativeSupport.raw(a1, aBxes);
            v329.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_314;
            }
            v349 = env;
            v350 = NativeSupport.raw(a1, 3, Class.class, 0, v678, v341, MethodHandles.Lookup.class);
            v349 = env;
            NativeSupport.raw(a1, v350, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_341;
            }
            v355 = env;
            if (Long.TYPE == 0) {
                v368 = NativeSupport.raw(a1);
                // label LABEL_456:
                if ((v368 instanceof Pl) != 0) {
                    // label LABEL_417:
                    if (((int)(NativeSupport.raw(33941, v687))) == 0) {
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
                        v460[1] = "\u00ea";
                        v460[2] = v458;
                        v687 = InternalUtil.invokeMethodHandle();
                        v687 = InternalUtil.spreadOf();
                        v269 = NewGlobalRef(v687);
                        // label LABEL_446:
                        v687 = sub_46EF4360ED20(a1, 33941, v269);
                        // goto LABEL_214;
                    }
                    // goto LABEL_214;
                }
                // label LABEL_640:
                v234 = env;
                // goto LABEL_664;
            }
            v357 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v350[1] = v357;
            v350[2] = Long.TYPE;
            // label LABEL_341:
            // goto LABEL_456;
            v349 = env;
            v362 = NativeSupport.raw(a1, 3, Object.class, 0, v350);
            v362[0] = v329;
            v362[1] = "\u00ea";
            v362[2] = v360;
            v687 = InternalUtil.invokeMethodHandle();
            v687 = InternalUtil.spreadOf();
            v499 = NewGlobalRef(v687);
            v687 = sub_46EF4360ED20(a1, 33939, v499);
            // label LABEL_298:
            v315 = env;
            v316 = NativeSupport.raw(a1, 3, Object.class, 0);
            v316[0] = v368;
            if (Long.class == 0) {
                // goto LABEL_314;
            }
            if (Long.class == 0) {
                // goto LABEL_314;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_314;
            }
            v322 = Long.valueOf();
            v316[1] = v322;
            if (NativeSupport.hasException()) {
                // goto LABEL_314;
            }
            v323 = Long.valueOf();
            v316[2] = v323;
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
            v327 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_314;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_314;
            }
            if (v327 != 0) {
                Throw();
                // label LABEL_314:
                v330 = NativeSupport.exceptionOccurred();
                // goto LABEL_414;
            }
            v393 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_314;
            // goto LABEL_464;
            // label LABEL_413:
            v330 = NativeSupport.raw(a1);
            // goto LABEL_414;
            // goto LABEL_341;
            v368 = NativeSupport.raw(a1);
            // goto LABEL_456;
            // goto LABEL_530;
            // label LABEL_447:
            v330 = NativeSupport.raw(a1);
            // goto LABEL_414;
            v312 = NativeSupport.raw(a1);
            // goto LABEL_449;
            // label LABEL_530:
            NativeSupport.exceptionOccurred();
            // goto LABEL_529;
            v160 = env;
            v477 = NativeSupport.raw(a1, 3, Object.class, 0, v161);
            v477[0] = v111;
            v477[1] = "\u00ea";
            v477[2] = v171;
            v687 = InternalUtil.invokeMethodHandle();
            v687 = InternalUtil.spreadOf();
            v483 = NewGlobalRef(v687);
            v687 = sub_46EF4360ED20(a1, 33937, v483);
            // goto LABEL_55;
            // goto LABEL_166;
            v172 = NativeSupport.raw(a1);
            // goto LABEL_475;
        }
        v688 = v327.a(0x93F04AE8509273CC);
        if (NativeSupport.hasException()) {
            // goto LABEL_51;
        }
        if ((v45 != 0) || (((int)v688) != 0)) {
            return false;
        }
        if (self == 0) {
            v473 = env;
            if (NullPointerException.class == 0) {
                v469 = NativeSupport.raw(a1);
                // label LABEL_479:
                v108 = env;
                if ((NativeSupport.raw(a1, v469, Pl.class)) == 0) {
                    if ((v469 instanceof Pl) == 0) {
                        // goto LABEL_663;
                    }
                    // label LABEL_296:
                    // goto LABEL_297;
                }
                // label LABEL_170:
                // goto LABEL_171;
                // label LABEL_528:
                NativeSupport.raw(a1);
                // label LABEL_529:
                // goto LABEL_663;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_460:
                v173 = NativeSupport.exceptionOccurred();
                v108 = env;
                if ((NativeSupport.raw(a1, v173, Pl.class)) == 0) {
                    if ((v173 instanceof Pl) == 0) {
                        // goto LABEL_663;
                    }
                    // goto LABEL_296;
                }
                // goto LABEL_170;
                // goto LABEL_528;
            }
        }
        v469 = NativeSupport.exceptionOccurred();
        // goto LABEL_479;
        v688 = NativeSupport.getField(v469, v375);
        if (NativeSupport.hasException()) {
            // goto LABEL_460;
        }
        LOBYTE(v694) = v33 != 1;
        if ((v33 < 1) || (((int)v688) == 0)) {
            return false;
        }
        if (((int)(NativeSupport.raw(33940, v687))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_314;
            }
            if (lookup == 0) {
                // goto LABEL_314;
            }
            v692 = Object.lookup();
            // goto LABEL_314;
            v315 = env;
            if (Class.class == 0) {
                // goto LABEL_413;
            }
            v378 = NativeSupport.raw(a1, 3, Class.class, 0);
            v315 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_413;
            }
            NativeSupport.raw(a1, v378, 0, MethodHandles.Lookup.class);
            v315 = env;
            if (String.class == 0) {
                // goto LABEL_413;
            }
            NativeSupport.raw(a1, v378, 1, String.class);
            v315 = env;
            if (MethodType.class == 0) {
                // goto LABEL_413;
            }
            NativeSupport.raw(a1, v378, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_314;
            }
            v384 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_314;
            }
            if (iQ.class == 0) {
                // goto LABEL_314;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_314;
            }
            v343 = env;
            if (self.findStatic == 0) {
                // goto LABEL_447;
            }
            NativeSupport.raw(a1, aBxes);
            v697 = v692.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_314;
            }
            if (Integer.class == 0) {
                // goto LABEL_314;
            }
            v393 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_464;
            }
            v696 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v315 = env;
            if (Class.class == 0) {
                // goto LABEL_413;
            }
            v395 = NativeSupport.raw(a1, 3, Class.class, 0);
            v315 = env;
            if (Object.class == 0) {
                // goto LABEL_413;
            }
            NativeSupport.raw(a1, v395, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_314;
            }
            v393 = env;
            if (Long.TYPE == 0) {
                // label LABEL_464:
                v330 = NativeSupport.raw(a1);
                // label LABEL_414:
                v56 = env;
                if ((NativeSupport.raw(a1, v330, Pl.class)) != 0) {
                    // goto LABEL_417;
                }
                // label LABEL_663:
                v234 = env;
                // goto LABEL_664;
                // label LABEL_662:
                NativeSupport.raw(a1);
                // goto LABEL_663;
            }
            v402 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v395[1] = v402;
            v395[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_314;
            }
            v405 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_314;
            }
            v315 = env;
            if (Object.class == 0) {
                // goto LABEL_413;
            }
            v407 = NativeSupport.raw(a1, 3, Object.class, 0, v395, v384);
            v407[0] = v692;
            v407[1] = "\u00d8";
            v407[2] = v405;
            if (InternalUtil.class == 0) {
                // goto LABEL_314;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_314;
            }
            v687 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_314;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_314;
            }
            v687 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_314;
            }
            v413 = NewGlobalRef(v687);
            v687 = sub_46EF4360ED20(a1, 33940, v413);
        }
        v315 = env;
        if (Object.class == 0) {
            // goto LABEL_413;
        }
        v415 = NativeSupport.raw(a1, 3, Object.class, 0);
        v415[0] = v330;
        if (Long.class == 0) {
            // goto LABEL_314;
        }
        if (Long.class == 0) {
            // goto LABEL_314;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_314;
        }
        v421 = Long.valueOf();
        v415[1] = v421;
        if (NativeSupport.hasException()) {
            // goto LABEL_314;
        }
        v422 = Long.valueOf();
        v415[2] = v422;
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
        v426 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_314;
        }
        if (Integer.class == 0) {
            // goto LABEL_314;
        }
        if (self.intValue == 0) {
            // goto LABEL_314;
        }
        v688 = v426.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_314;
        }
        if (v33 == 1) {
            return false;
        }
        // goto LABEL_409;
        v429 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        if (NativeSupport.hasException()) {
            // label LABEL_412:
            v431 = NativeSupport.exceptionOccurred();
            // goto LABEL_497;
        }
        // label LABEL_409:
        if (((int)v688) <= ((int)self.J)) {
            return false;
        }
        if (Object.class == 0) {
            // goto LABEL_658;
        }
        // goto LABEL_658;
        if (Boolean.class == 0) {
            // goto LABEL_658;
        }
        if (Boolean.class == 0) {
            // goto LABEL_658;
        }
        v506 = env;
        if (Boolean.valueOf == 0) {
            // goto LABEL_655;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_658;
        }
        v690 = 3;
        v690 = *((&0) + 1);
        if (0 == 0) {
            // goto LABEL_656;
        }
        0[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_658;
        }
        if (arg0[1] == 0) {
            // goto LABEL_656;
        }
        arg0[1][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_658;
        }
        if (Long.class == 0) {
            // goto LABEL_658;
        }
        if (Long.class == 0) {
            // goto LABEL_658;
        }
        v506 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_655;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_658;
        }
        v553 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] v33 ^ 0x4096C9B4D1A7[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_658;
        }
        if (arg0[0] == 0) {
            // label LABEL_656:
            v573 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_658;
            // label LABEL_665:
            v605 = NativeSupport.raw(a1);
            // goto LABEL_659;
        }
        arg0[0][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_658;
        }
        if (((int)(NativeSupport.raw(33943, v687))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_658;
            }
            if (lookup == 0) {
                // goto LABEL_658;
            }
            v557 = Object.lookup();
            // goto LABEL_658;
            v506 = env;
            if (Class.class == 0) {
                // goto LABEL_655;
            }
            v559 = NativeSupport.raw(a1, 3, Class.class, 0);
            v506 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_655;
            }
            NativeSupport.raw(a1, v559, 0, MethodHandles.Lookup.class);
            v506 = env;
            if (String.class == 0) {
                // goto LABEL_655;
            }
            NativeSupport.raw(a1, v559, 1, String.class);
            v506 = env;
            if (MethodType.class == 0) {
                // goto LABEL_655;
            }
            NativeSupport.raw(a1, v559, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_658;
            }
            v566 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_658;
            }
            // goto LABEL_658;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_658;
            }
            v516 = env;
            if (self.findStatic == 0) {
                // label LABEL_595:
                v605 = NativeSupport.raw(a1);
                // label LABEL_659:
                v56 = env;
                if (Pl.class == 0) {
                    // goto LABEL_662;
                }
                if ((NativeSupport.raw(a1, v605, Pl.class)) == 0) {
                    // goto LABEL_663;
                }
                // goto LABEL_661;
            }
            NativeSupport.raw(a1, aBxes);
            v557.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_658;
            }
            if (Boolean.class == 0) {
                // goto LABEL_658;
            }
            v573 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_665;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v506 = env;
            if (Class.class == 0) {
                // goto LABEL_655;
            }
            v575 = NativeSupport.raw(a1, 4, Class.class, 0);
            v506 = env;
            if (Object.class == 0) {
                // goto LABEL_655;
            }
            NativeSupport.raw(a1, v575, 0, Object.class);
            v575[1] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_658;
            }
            v573 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_665;
            }
            v582 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v575[2] = v582;
            v575[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_658;
            }
            v585 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_658;
            }
            v506 = env;
            if (Object.class == 0) {
                // label LABEL_655:
                v605 = NativeSupport.raw(a1);
                // goto LABEL_659;
            }
            v587 = NativeSupport.raw(a1, 3, Object.class, 0, v575, v566);
            v587[0] = v557;
            v587[1] = "\u00d8";
            v587[2] = v585;
            if (InternalUtil.class == 0) {
                // goto LABEL_658;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_658;
            }
            v687 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_658;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_658;
            }
            v687 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_658;
            }
            v593 = NewGlobalRef(v687);
            v687 = sub_46EF4360ED20(a1, 33943, v593);
        }
        v506 = env;
        v595 = NativeSupport.raw(a1, 4, Object.class, 0);
        v595[0] = self;
        v595[1] = arg0[0];
        v597 = Long.valueOf();
        v595[2] = v597;
        v599 = Long.valueOf();
        v595[3] = v599;
        v603 = InternalUtil.invokeSpread();
        v688 = (int)(v603.booleanValue());
        return false;
        // goto LABEL_658;
        // goto LABEL_655;
        // goto LABEL_412;
        v431 = NativeSupport.raw(a1);
        // label LABEL_497:
        v108 = env;
        if (Pl.class == 0) {
            // goto LABEL_528;
        }
        if ((NativeSupport.raw(a1, v431, Pl.class)) == 0) {
            if ((v431 instanceof Pl) == 0) {
                // goto LABEL_663;
            }
            // label LABEL_661:
            // goto LABEL_599;
        }
        if (((int)(NativeSupport.raw(33942, v687))) != 0) {
            // label LABEL_642:
            v506 = env;
            v655 = NativeSupport.raw(a1, 3, Object.class, 0);
            v655[0] = v431;
            if (Long.class == 0) {
                // goto LABEL_658;
            }
            if (Long.class == 0) {
                // goto LABEL_658;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_658;
            }
            v661 = Long.valueOf();
            v655[1] = v661;
            if (NativeSupport.hasException()) {
                // goto LABEL_658;
            }
            v662 = Long.valueOf();
            v655[2] = v662;
            if (NativeSupport.hasException()) {
                // goto LABEL_658;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_658;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_658;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_658;
            }
            v666 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_658;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_658;
            }
            if (v666 != 0) {
                Throw();
                // goto LABEL_658;
            }
            // goto LABEL_656;
            // goto LABEL_655;
        }
        if (Object.class == 0) {
            // goto LABEL_658;
        }
        if (lookup == 0) {
            // goto LABEL_658;
        }
        v504 = Object.lookup();
        // goto LABEL_658;
        v506 = env;
        if (Class.class == 0) {
            // goto LABEL_655;
        }
        v507 = NativeSupport.raw(a1, 3, Class.class, 0);
        v506 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_655;
        }
        NativeSupport.raw(a1, v507, 0, MethodHandles.Lookup.class);
        v506 = env;
        if (String.class == 0) {
            // goto LABEL_655;
        }
        NativeSupport.raw(a1, v507, 1, String.class);
        v506 = env;
        if (MethodType.class == 0) {
            // goto LABEL_655;
        }
        NativeSupport.raw(a1, v507, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_658;
        }
        v514 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_658;
        }
        // goto LABEL_658;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_658;
        }
        v516 = env;
        if (self.findStatic == 0) {
            // goto LABEL_595;
        }
        v681 = NativeSupport.raw(a1, aBxes);
        v504.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_658:
            v605 = NativeSupport.exceptionOccurred();
            // goto LABEL_659;
        }
        if (Pl.class == 0) {
            // goto LABEL_530;
        }
        v522 = env;
        if (Class.class == 0) {
            // goto LABEL_533;
        }
        v523 = NativeSupport.raw(a1, 3, Class.class, 0, v681, v514, MethodHandles.Lookup.class, v687);
        v522 = env;
        if (Object.class == 0) {
            // goto LABEL_533;
        }
        NativeSupport.raw(a1, v523, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_527;
        }
        v528 = env;
        if (Long.TYPE == 0) {
            v541 = NativeSupport.raw(a1);
            // goto LABEL_597;
        }
        v530 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v523[1] = v530;
        v523[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_527;
        }
        v533 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_527;
        }
        v522 = env;
        if (Object.class == 0) {
            // label LABEL_533:
            v541 = NativeSupport.raw(a1);
            // goto LABEL_597;
        }
        v535 = NativeSupport.raw(a1, 3, Object.class, 0, v523);
        v535[0] = v504;
        v535[1] = "\u00ea";
        v535[2] = v533;
        v687 = InternalUtil.invokeMethodHandle();
        v687 = InternalUtil.spreadOf();
        v653 = NewGlobalRef(v687);
        v687 = sub_46EF4360ED20(a1, 33942, v653);
        // goto LABEL_642;
        // label LABEL_527:
        v541 = NativeSupport.exceptionOccurred();
        // label LABEL_597:
        if ((v541 instanceof Pl) == 0) {
            // goto LABEL_640;
        }
        // label LABEL_599:
        if (((int)(NativeSupport.raw(33944, v687))) == 0) {
            v609 = Object.lookup();
            return false;
            v611 = new Class[3];
            v611[0] = MethodHandles.Lookup.class;
            v611[1] = String.class;
            v611[2] = MethodType.class;
            v618 = MethodType.methodType();
            return false;
            v609.findStatic();
            return false;
            v623 = new Class[3];
            v623[0] = Object.class;
            v623[1] = Long.TYPE;
            v623[2] = Long.TYPE;
            v632 = MethodType.methodType();
            v634 = new Object[3];
            v634[0] = v609;
            v634[1] = "\u00ea";
            v634[2] = v632;
            v687 = InternalUtil.invokeMethodHandle();
            v687 = InternalUtil.spreadOf();
            v640 = NewGlobalRef(v687);
            v687 = sub_46EF4360ED20(a1, 33944, v640);
        }
        v642 = new Object[3];
        v642[0] = v541;
        v647 = Long.valueOf();
        v642[1] = v647;
        v648 = Long.valueOf();
        v642[2] = v648;
        v652 = InternalUtil.invokeSpread();
        if (v652 != 0) {
            // goto LABEL_224;
        }
        // label LABEL_227:
    }

    // native EA: 0x46ef3b3e7190  (([Ljava/lang/Object;)Ljava/util/List;)
    // lift confidence: low
     List i(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallBooleanMethodA x3, CallStaticObjectMethodA x1, ExceptionCheck x231, ExceptionClear x23, ExceptionOccurred x47, GetArrayLength x3, GetBooleanField x1, GetObjectArrayElement x3, GetObjectField x2, GetStaticLongField x1, GetStaticObjectField x52, IsInstanceOf x20, NewGlobalRef x22, NewObjectArray x87, NewStringUTF x44, PopLocalFrame x2, SetObjectArrayElement x255, Throw x9, ThrowN
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    private boolean U(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    private boolean W(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef3b3f5360  (([Ljava/lang/Object;)Ljava/util/List;)
    // lift confidence: low
     List X(Object[] arg0) {
            byte v15;
            long v18;
            long v22;
            long v24;
            long v29;
            long v30;
            long v34;
            long v37;
            int v43;
            long v47;
            int v59;
            long v73;
            long v74;
            int v79;
            long v89;
            long v92;
            long v97;
            long v101;
            long v107;
            long v110;
            long v112;
            long v118;
            long v121;
            long v122;
            long v123;
            long v125;
            long v127;
            long v128;
            long v134;
            long v135;
            long v139;
            long v141;
            long v143;
            long v146;
            long v150;
            long v152;
            long v158;
            long v159;
            long v164;
            long v166;
            long v169;
            long v171;
            long v177;
            long v178;
            long v186;
            long v190;
            long v193;
            long v194;
            long v198;
            long v200;
            long v203;
            long v208;
            long v209;
            long v213;
            long v216;
            long v218;
            long v225;
            long v230;
            long v239;
            long v241;
            long v247;
            long v249;
            long v251;
            long v258;
            long v263;
            long v272;
            long v274;
            long v280;
            long v283;
            long v285;
            Object[] v290 = new Object[5];
            long v291;
            long v292;
            long v293;
            long v296;
            long v297;
            long v308;

        if (arg0 == 0) {
            // label LABEL_211:
            // label LABEL_212:
            // goto LABEL_214;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_212;
        }
        if (bf.class == 0) {
            // goto LABEL_214;
        }
        if ((arg0[1] instanceof bf) == 0) {
            // goto LABEL_90;
        }
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        if (mz.class == 0) {
            // goto LABEL_214;
        }
        if ((arg0[2] instanceof mz) == 0) {
            // label LABEL_90:
            // label LABEL_91:
            // goto LABEL_212;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if (Long.class == 0) {
            // goto LABEL_214;
        }
        v15 = arg0[0] instanceof Long;
        if (v15 == 0) {
            // goto LABEL_91;
        }
        if (Long.class == 0) {
            // goto LABEL_214;
        }
        if (self.longValue == 0) {
            // goto LABEL_214;
        }
        if (arg0[0] == 0) {
            // goto LABEL_211;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_214;
        }
        v18 = arg0[0].longValue();
        if (iQ.class == 0) {
            // goto LABEL_214;
        }
        if (iQ.a == 0) {
            // goto LABEL_214;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_214;
        }
        v22 = iQ.a ^ v18;
        if (((int)(NativeSupport.raw(33972, v292))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_214;
            }
            if (lookup == 0) {
                // goto LABEL_214;
            }
            v293 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_214;
            }
            // goto LABEL_214;
            if (Class.class == 0) {
                // goto LABEL_214;
            }
            v89 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_214;
            }
            v92 = env;
            NativeSupport.raw(a1, v89, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_214;
            }
            v89[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_214;
            }
            v89[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_214;
            }
            v97 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_214;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_214;
            }
            if (self.findStatic == 0) {
                // goto LABEL_214;
            }
            v293 = v293.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_214;
            }
            // goto LABEL_214;
            if (Class.class == 0) {
                // goto LABEL_214;
            }
            v101 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_214;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_214;
            }
            v107 = GetStaticObjectField(Long.class);
            v101[0] = v107;
            v101[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_214;
            }
            v110 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_214;
            }
            if (Object.class == 0) {
                // goto LABEL_214;
            }
            v112 = new Object[3];
            v112[0] = v293;
            v112[1] = "\u00ea";
            v112[2] = v110;
            if (InternalUtil.class == 0) {
                // goto LABEL_214;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_214;
            }
            v292 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_214;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_214;
            }
            v292 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_214;
            }
            v118 = NewGlobalRef(v292);
            v292 = sub_46EF4360ED20(a1, 33972, v118);
        }
        if (Object.class == 0) {
            // goto LABEL_214;
        }
        v24 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_214;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_214;
        }
        v29 = Long.valueOf();
        v24[0] = v29;
        if (NativeSupport.hasException()) {
            // goto LABEL_214;
        }
        v30 = Long.valueOf();
        v24[1] = v30;
        if (NativeSupport.hasException()) {
            // goto LABEL_214;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_214;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_214;
        }
        v34 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_214;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_214;
        }
        if (ArrayList.class == 0) {
            // goto LABEL_214;
        }
        v37 = new ArrayList();
        if (v37 == 0) {
            // goto LABEL_214;
        }
        if (self. >= init>) {
            // goto LABEL_214;
        }
        if (v37 == 0) {
            // goto LABEL_211;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_214;
        }
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_214;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_214;
            }
        }
        if (iQ.class == 0) {
            // goto LABEL_214;
        }
        if (self.y == 0) {
            // goto LABEL_214;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_214;
        }
        if (Set.class == 0) {
            // goto LABEL_214;
        }
        if (self.iterator == 0) {
            // goto LABEL_214;
        }
        if (self.y == 0) {
            // goto LABEL_211;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_214;
        }
        if (Iterator.class == 0) {
            // goto LABEL_214;
        }
        v297 = v22 ^ 0x3F6A26BE484E;
        v308 = v22 ^ 0x56B38D70CB6E;
        if (v22 <= 0) {
            v43 = -(v22 != 0);
        }
        v47 = v34 >> 64;
        // label LABEL_46:
        if (self.hasNext == 0) {
            // goto LABEL_214;
        }
        if ((self.y.iterator()) == 0) {
            // goto LABEL_211;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_214;
        }
        if (((int)((int)(self.y.iterator().hasNext()))) != 0) {
            if (self.next == 0) {
                // goto LABEL_214;
            }
            if (v47 != 0) {
                // goto LABEL_59;
                // goto LABEL_214;
            }
            // goto LABEL_211;
        }
        while (1) {
            if (v22 >= 0) {
                if (Object.class == 0) {
                    // goto LABEL_214;
                }
                // goto LABEL_214;
                v291 = 2;
                if (arg0[2] == 0) {
                    // goto LABEL_211;
                }
                arg0[2][0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_214;
                }
                if (Long.class == 0) {
                    // goto LABEL_214;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_214;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_214;
                }
                v186 = Long.valueOf(v308);
                v308[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_214;
                }
                if (v37 == 0) {
                    // goto LABEL_211;
                }
                v37[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_214;
                }
                if (((int)(NativeSupport.raw(33975, v292))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_214;
                    }
                    if (lookup == 0) {
                        // goto LABEL_214;
                    }
                    v249 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_214;
                    }
                    // goto LABEL_214;
                    if (Class.class == 0) {
                        // goto LABEL_214;
                    }
                    v251 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_214;
                    }
                    v251[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_214;
                    }
                    v251[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_214;
                    }
                    v251[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_214;
                    }
                    v258 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_214;
                    }
                    // goto LABEL_214;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_214;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_214;
                    }
                    v296 = v249.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_214;
                    }
                    // goto LABEL_214;
                    if (Class.class == 0) {
                        // goto LABEL_214;
                    }
                    v263 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_214;
                    }
                    v263[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_214;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_214;
                    }
                    v263[1] = Long.TYPE;
                    v263[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_214;
                    }
                    v272 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_214;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_214;
                    }
                    v274 = new Object[3];
                    v274[0] = v249;
                    v274[1] = "\u00ea";
                    v274[2] = v272;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_214;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_214;
                    }
                    v292 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_214;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_214;
                    }
                    v292 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_214;
                    }
                    v280 = NewGlobalRef(v292);
                    v292 = sub_46EF4360ED20(a1, 33975, v280);
                }
                if (Object.class == 0) {
                    // goto LABEL_214;
                }
                v190 = new Object[3];
                v190[0] = v37;
                if (Long.class == 0) {
                    // goto LABEL_214;
                }
                v193 = Long.valueOf();
                v190[1] = v193;
                if (NativeSupport.hasException()) {
                    // goto LABEL_214;
                }
                v194 = Long.valueOf();
                v190[2] = v194;
                if (NativeSupport.hasException()) {
                    // goto LABEL_214;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_214;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_214;
                }
                v198 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_214;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_214;
                }
                if (0 != 0) {
                    PopLocalFrame(v198);
                }
                return null;
            }
            if ((0 + 1) >= 0x100) {
            } else {
                v59 = 0 + 1;
            }
            // label LABEL_59:
            if (wX.class == 0) {
                // goto LABEL_214;
            }
            if ((v37 instanceof wX) == 0) {
                // goto LABEL_90;
            }
            if (Object.class == 0) {
                // goto LABEL_124;
            }
            // goto LABEL_124;
            v291 = 2;
            if (v37 == 0) {
                break;
            }
            v37[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_124;
            }
            if (arg0[1] == 0) {
                break;
            }
            arg0[1][0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_124;
            }
            if (Long.class == 0) {
                // goto LABEL_124;
            }
            if (Long.class == 0) {
                // goto LABEL_124;
            }
            v73 = env;
            if (Long.valueOf == 0) {
                // goto LABEL_169;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_124;
            }
            v74 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
            v297[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_124;
            }
            if (iQ.class == 0) {
                // goto LABEL_124;
            }
            if (iQ.class == 0) {
                // goto LABEL_124;
            }
            v73 = env;
            if (iQ.O == 0) {
                // label LABEL_169:
                v122 = NativeSupport.raw(a1);
                // goto LABEL_125;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_124;
            }
            if ((v34 == 0) && (((int)(NativeSupport.raw(a1, iQ.class, iQ.O, stack))) != 0)) {
                if (List.class == 0) {
                    // goto LABEL_195;
                }
                if (self.add == 0) {
                    // goto LABEL_195;
                }
                if (v37 == 0) {
                    // goto LABEL_193;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_195;
                }
                // label LABEL_85:
                v79 = v59 + 1;
                if (v79 >= 0x100) {
        }
                if (Iterator.class == 0) {
                    // goto LABEL_214;
                }
                // goto LABEL_46;
            }
            if (v34 == 0) {
                // goto LABEL_85;
            }
        }
        v121 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_124:
            v122 = NativeSupport.exceptionOccurred();
        } else {
            v122 = NativeSupport.raw(a1);
        }
        // label LABEL_125:
        v125 = env;
        if (Pl.class == 0) {
            // goto LABEL_217;
        }
        if ((NativeSupport.raw(a1, v122, Pl.class)) == 0) {
            // label LABEL_218:
            Throw(v122);
            // goto LABEL_214;
        }
        if (((int)(NativeSupport.raw(33973, v292))) != 0) {
            // goto LABEL_128;
        }
        // label LABEL_195:
        v178 = NativeSupport.exceptionOccurred();
        // goto LABEL_196;
        v127 = env;
        if (Class.class == 0) {
            // goto LABEL_170;
        }
        v143 = NativeSupport.raw(a1, 3, Class.class, 0);
        v127 = env;
        // label LABEL_170:
        v178 = NativeSupport.raw(a1);
        // goto LABEL_196;
        NativeSupport.raw(a1, v143, 2, v146);
        if (methodType == 0) {
            // goto LABEL_195;
        }
        v150 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_195;
        }
        // goto LABEL_195;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_195;
        }
        v152 = env;
        if (self.findStatic == 0) {
            v178 = NativeSupport.raw(a1);
            // goto LABEL_196;
        }
        v285 = NativeSupport.raw(a1, aBxes);
        v141.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_195;
        }
        if (Pl.class == 0) {
            v123 = NativeSupport.exceptionOccurred();
            // goto LABEL_218;
        }
        v158 = env;
        if (Class.class == 0) {
            // goto LABEL_277;
        }
        v159 = NativeSupport.raw(a1, 3, Class.class, 0, v285, v150);
        v158 = env;
        if (Object.class == 0) {
            // goto LABEL_277;
        }
        NativeSupport.raw(a1, v159, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_168;
        }
        v164 = env;
        if (Long.TYPE == 0) {
            v177 = NativeSupport.raw(a1);
            // goto LABEL_278;
        }
        v166 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v159[1] = v166;
        v159[2] = Long.TYPE;
        // label LABEL_168:
        // label LABEL_278:
        if ((v177 instanceof Pl) == 0) {
            Throw(v177);
            // goto LABEL_214;
        }
        // goto LABEL_199;
        v158 = env;
        if (Object.class == 0) {
            // label LABEL_277:
            v177 = NativeSupport.raw(a1);
            // goto LABEL_278;
        }
        v171 = NativeSupport.raw(a1, 3, Object.class, 0, v159);
        v171[0] = v141;
        v171[1] = "\u00ea";
        v171[2] = v169;
        if (InternalUtil.class == 0) {
            // goto LABEL_168;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_168;
        }
        v292 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_168;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_168;
        }
        v292 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_168;
        }
        v283 = NewGlobalRef(v292);
        v292 = sub_46EF4360ED20(a1, 33973, v283);
        // label LABEL_128:
        v127 = env;
        if (Object.class == 0) {
            // goto LABEL_170;
        }
        v128 = NativeSupport.raw(a1, 3, Object.class, 0);
        v128[0] = v177;
        if (Long.class == 0) {
            // goto LABEL_195;
        }
        if (Long.class == 0) {
            // goto LABEL_195;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_195;
        }
        v134 = Long.valueOf();
        v128[1] = v134;
        if (NativeSupport.hasException()) {
            // goto LABEL_195;
        }
        v135 = Long.valueOf();
        v128[2] = v135;
        if (NativeSupport.hasException()) {
            // goto LABEL_195;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_195;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_195;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_195;
        }
        v139 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_195;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_195;
        }
        if (v139 != 0) {
            Throw();
            // goto LABEL_195;
        }
        // label LABEL_193:
        v200 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_195;
        v178 = NativeSupport.raw(a1);
        // label LABEL_196:
        v125 = env;
        if (Pl.class == 0) {
            // label LABEL_217:
            NativeSupport.raw(a1);
            // goto LABEL_218;
        }
        if ((NativeSupport.raw(a1, v178, Pl.class)) == 0) {
            // goto LABEL_218;
        }
        // label LABEL_199:
        if (((int)(NativeSupport.raw(33974, v292))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_214;
            }
            if (lookup == 0) {
                // goto LABEL_214;
            }
            v216 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_214;
            }
            // goto LABEL_214;
            if (Class.class == 0) {
                // goto LABEL_214;
            }
            v218 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_214;
            }
            v218[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_214;
            }
            v218[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_214;
            }
            v218[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_214;
            }
            v225 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_214;
            }
            // goto LABEL_214;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_214;
            }
            if (self.findStatic == 0) {
                // goto LABEL_214;
            }
            v216.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_214;
            }
            // goto LABEL_214;
            if (Class.class == 0) {
                // goto LABEL_214;
            }
            v230 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_214;
            }
            v230[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_214;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_214;
            }
            v230[1] = Long.TYPE;
            v230[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_214;
            }
            v239 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_214;
            }
            if (Object.class == 0) {
                // goto LABEL_214;
            }
            v241 = new Object[3];
            v241[0] = v216;
            v241[1] = "\u00ea";
            v241[2] = v239;
            if (InternalUtil.class == 0) {
                // goto LABEL_214;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_214;
            }
            v292 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_214;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_214;
            }
            v292 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_214;
            }
            v247 = NewGlobalRef(v292);
            v292 = sub_46EF4360ED20(a1, 33974, v247);
        }
        v203 = new Object[3];
        v203[0] = v178;
        v208 = Long.valueOf();
        v203[1] = v208;
        v209 = Long.valueOf();
        v203[2] = v209;
        v213 = InternalUtil.invokeSpread();
        if (v213 == 0) {
            // goto LABEL_211;
        }
        Throw();
        // label LABEL_214:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    static List h(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3b3f8870  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean M(Object[] arg0) {
            byte v10;
            long v13;
            byte v18;
            long v24;
            long v29;
            long v30;
            long v31;
            long v35;
            long v37;
            long v42;
            long v43;
            long v47;
            long v49;
            long v51;
            long v57;
            long v58;
            long v62;
            long v66;
            long v69;
            long v74;
            long v78;
            long v84;
            long v87;
            long v89;
            long v95;
            long v97;
            long v98;
            long v104;
            long v105;
            long v109;
            byte v111;
            long v113;
            long v115;
            long v118;
            long v123;
            long v129;
            long v132;
            long v141;
            long v143;
            long v149;
            long v151;
            long v152;
            long v154;
            long v160;
            long v164;
            long v170;
            long v172;
            long v175;
            long v180;
            long v184;
            long v186;
            long v192;
            long v251;
            long v300;
            long v304;
            long v305;
            long v307;
            long v313;
            long v315;
            long v321;
            long v323;
            long v329;
            long v333;
            long v335;
            long v341;
            long v344;
            long v346;
            long v353;
            long v358;
            long v361;
            long v369;
            long v371;
            long v404;
            long v405;
            long v406;
            long v407;

        if (arg0 == 0) {
            // goto LABEL_218;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_219;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // goto LABEL_58;
        }
        if (arg0[1] == 0) {
            // label LABEL_218:
            // label LABEL_219:
            return false;
        }
        v13 = arg0[1].longValue();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof tt) == 0) {
            // goto LABEL_59;
        }
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        v18 = arg0[2] instanceof wX;
        if (v18 == 0) {
            // label LABEL_58:
            // label LABEL_59:
            // goto LABEL_219;
        }
        if (((int)(NativeSupport.raw(33976, v404))) == 0) {
            v405 = Object.lookup();
            return false;
            v66 = new Class[3];
            v69 = env;
            NativeSupport.raw(a1, v66, 0, MethodHandles.Lookup.class);
            v66[1] = String.class;
            v66[2] = MethodType.class;
            v74 = MethodType.methodType();
            v405 = v405.findStatic();
            return false;
            v78 = new Class[2];
            v84 = GetStaticObjectField(Long.class);
            v78[0] = v84;
            v78[1] = Long.TYPE;
            v87 = MethodType.methodType();
            v89 = new Object[3];
            v89[0] = v405;
            v89[1] = "\u00ea";
            v89[2] = v87;
            v404 = InternalUtil.invokeMethodHandle();
            v404 = InternalUtil.spreadOf();
            v95 = NewGlobalRef(v404);
            v404 = sub_46EF4360ED20(a1, 33976, v95);
        }
        v24 = new Object[2];
        v29 = Long.valueOf();
        v24[0] = v29;
        v30 = v13 ^ iQ.a;
        v31 = Long.valueOf();
        v24[1] = v31;
        v35 = InternalUtil.invokeSpread();
        if (v35 != 0) {
            // goto LABEL_30;
        }
        if (((int)(NativeSupport.raw(33977, v404))) != 0) {
            // goto LABEL_88;
        }
        if (Object.class == 0) {
            // goto LABEL_134;
        }
        if (lookup == 0) {
            // goto LABEL_134;
        }
        v151 = Object.lookup();
        // goto LABEL_134;
        v97 = env;
        if (Class.class == 0) {
            // goto LABEL_161;
        }
        v154 = NativeSupport.raw(a1, 3, Class.class, 0);
        v97 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_161;
        }
        NativeSupport.raw(a1, v154, 0, MethodHandles.Lookup.class);
        v97 = env;
        if (String.class == 0) {
            // goto LABEL_161;
        }
        NativeSupport.raw(a1, v154, 1, String.class);
        v97 = env;
        if (MethodType.class == 0) {
            // goto LABEL_161;
        }
        NativeSupport.raw(a1, v154, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_134;
        }
        v160 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_134;
        }
        if (iQ.class == 0) {
            // goto LABEL_134;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_134;
        }
        v164 = env;
        if (self.findStatic == 0) {
            v152 = NativeSupport.raw(a1);
            // goto LABEL_162;
        }
        NativeSupport.raw(a1, aBxes);
        v406 = v151.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_134;
        }
        if (Boolean.class == 0) {
            // goto LABEL_134;
        }
        v170 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_322;
        }
        v407 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v97 = env;
        if (Class.class == 0) {
            // goto LABEL_161;
        }
        v172 = NativeSupport.raw(a1, 4, Class.class, 0);
        v97 = env;
        if (Object.class == 0) {
            // goto LABEL_161;
        }
        NativeSupport.raw(a1, v172, 0, Object.class);
        v175 = env;
        NativeSupport.raw(a1, v172, 1, Object.class);
        if (Long.class == 0) {
            // label LABEL_134:
            v152 = NativeSupport.exceptionOccurred();
            // goto LABEL_162;
        }
        v170 = env;
        v180 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v172[2] = v180;
        v172[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_134;
        }
        v184 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_134;
        }
        v97 = env;
        if (Object.class == 0) {
            // goto LABEL_161;
        }
        v186 = NativeSupport.raw(a1, 3, Object.class, 0, v172, v160);
        v186[0] = v151;
        v186[1] = "\u00d8";
        v186[2] = v184;
        if (InternalUtil.class == 0) {
            // goto LABEL_134;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_134;
        }
        v404 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_134;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_134;
        }
        v404 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_134;
        }
        v192 = NewGlobalRef(v404);
        v404 = sub_46EF4360ED20(a1, 33977, v192);
        // label LABEL_88:
        v97 = env;
        if (Object.class == 0) {
            // label LABEL_161:
            v152 = NativeSupport.raw(a1);
            // goto LABEL_162;
        }
        v98 = NativeSupport.raw(a1, 4, Object.class, 0, v24);
        v98[0] = arg0[0];
        v98[1] = arg0[2];
        if (Long.class == 0) {
            // goto LABEL_134;
        }
        if (Long.class == 0) {
            // goto LABEL_134;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_134;
        }
        v104 = Long.valueOf();
        v98[2] = v104;
        if (NativeSupport.hasException()) {
            // goto LABEL_134;
        }
        v105 = Long.valueOf();
        v98[3] = v105;
        if (NativeSupport.hasException()) {
            // goto LABEL_134;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_134;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_134;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_134;
        }
        v109 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_134;
        }
        if (Boolean.class == 0) {
            // goto LABEL_134;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_134;
        }
        v111 = v109.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_134;
        }
        if (v111 == 0) {
            return false;
        }
        // label LABEL_30:
        if (((int)(NativeSupport.raw(33980, v404))) == 0) {
            v113 = Object.lookup();
            return false;
            v115 = new Class[3];
            v118 = env;
            NativeSupport.raw(a1, v115, 0, MethodHandles.Lookup.class);
            v115[1] = String.class;
            v115[2] = MethodType.class;
            v123 = MethodType.methodType();
            v406 = v113.findStatic();
            return false;
            v129 = new Class[4];
            v129[0] = Object.class;
            v132 = env;
            NativeSupport.raw(a1, v129, 1, Object.class);
            v129[2] = Long.TYPE;
            v129[3] = Long.TYPE;
            v141 = MethodType.methodType();
            v143 = new Object[3];
            v143[0] = v113;
            v143[1] = "\u00d8";
            v143[2] = v141;
            v404 = InternalUtil.invokeMethodHandle();
            v404 = InternalUtil.spreadOf();
            v149 = NewGlobalRef(v404);
            v404 = sub_46EF4360ED20(a1, 33980, v149);
        }
        v37 = new Object[4];
        v37[0] = arg0[0];
        v37[1] = arg0[2];
        v42 = Long.valueOf();
        v37[2] = v42;
        v43 = Long.valueOf();
        v37[3] = v43;
        v47 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(33982, v404))) != 0) {
            // goto LABEL_44;
        }
        // label LABEL_254:
        v305 = NativeSupport.exceptionOccurred();
        // goto LABEL_287;
        v49 = env;
        v307 = NativeSupport.raw(a1, 3, Class.class, 0);
        v49 = env;
        NativeSupport.raw(a1, v307, 0, MethodHandles.Lookup.class);
        v49 = env;
        NativeSupport.raw(a1, v307, 1, String.class);
        v49 = env;
        NativeSupport.raw(a1, v307, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_254;
        }
        v313 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_254;
        }
        // goto LABEL_254;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_254;
        }
        v315 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, aBxes);
            v304.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_254;
            }
            if (Boolean.class == 0) {
                // goto LABEL_254;
            }
            v321 = env;
            v406 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v49 = env;
            if (Class.class == 0) {
                // goto LABEL_286;
            }
            v323 = NativeSupport.raw(a1, 3, Class.class, 0);
            v49 = env;
            if (Object.class == 0) {
                // goto LABEL_286;
            }
            NativeSupport.raw(a1, v323, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_254;
            }
            v321 = env;
            v329 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v323[1] = v329;
            v323[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_254;
            }
            v333 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_254;
            }
            v49 = env;
            v335 = NativeSupport.raw(a1, 3, Object.class, 0, v323, v313);
            v335[0] = v304;
            v335[1] = "\u00ea";
            v335[2] = v333;
            v404 = InternalUtil.invokeMethodHandle();
            v404 = InternalUtil.spreadOf();
            v341 = NewGlobalRef(v404);
            v404 = sub_46EF4360ED20(a1, 33982, v341);
            // label LABEL_44:
            v49 = env;
            v51 = NativeSupport.raw(a1, 3, Object.class, 0, v37);
            v51[0] = v47;
            v57 = Long.valueOf();
            v51[1] = v57;
            v58 = Long.valueOf();
            v51[2] = v58;
            v62 = InternalUtil.invokeSpread();
            v62.booleanValue();
            return false;
            // goto LABEL_254;
            // goto LABEL_286;
            // goto LABEL_254;
            // goto LABEL_286;
            v305 = NativeSupport.raw(a1);
        } else {
            v305 = NativeSupport.raw(a1);
        }
        // label LABEL_287:
        v251 = env;
        if ((NativeSupport.raw(a1, v305, Pl.class)) != 0) {
            if (((int)(NativeSupport.raw(33983, v404))) != 0) {
                // goto LABEL_207;
            }
            v344 = Object.lookup();
            return false;
            v346 = new Class[3];
            v346[0] = MethodHandles.Lookup.class;
            v346[1] = String.class;
            v346[2] = MethodType.class;
            v353 = MethodType.methodType();
            return false;
            v344.findStatic();
            return false;
            v358 = new Class[3];
            v361 = env;
            NativeSupport.raw(a1, v358, 0, Object.class);
            v358[1] = Long.TYPE;
            v358[2] = Long.TYPE;
            v369 = MethodType.methodType();
            v371 = new Object[3];
            v371[0] = v344;
            v371[1] = "\u00ea";
            v371[2] = v369;
            v404 = InternalUtil.invokeMethodHandle();
            v404 = InternalUtil.spreadOf();
            v300 = NewGlobalRef(v404);
            // goto LABEL_250;
        }
        // label LABEL_319:
        Throw(v305);
        return false;
        // label LABEL_318:
        NativeSupport.raw(a1);
        // goto LABEL_319;
        // label LABEL_286:
        v305 = NativeSupport.raw(a1);
        // goto LABEL_287;
    }

    // native EA: 0x46ef3b3fc9d0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean O(Object[] arg0) {
            byte v12;
            long v22;
            long v24;
            long v29;
            long v30;
            long v34;
            long v40;
            long v43;
            long v44;
            long v45;
            long v47;
            long v50;
            long v52;
            long v59;
            long v64;
            long v70;
            long v73;
            long v75;
            long v81;
            long v83;
            long v84;
            long v90;
            long v91;
            long v95;
            long v97;
            long v103;
            long v104;
            long v108;
            byte v111;
            long v113;
            long v114;
            long v116;
            long v123;
            long v125;
            long v129;
            long v132;
            long v136;
            long v139;
            long v143;
            long v145;
            long v151;
            long v157;
            long v159;
            long v161;
            long v165;
            long v168;
            long v169;
            long v175;
            long v176;
            long v180;
            long v182;
            long v183;
            long v189;
            long v190;
            long v194;
            long v196;
            long v202;
            long v203;
            long v207;
            long v209;
            long v215;
            long v216;
            long v220;
            long v223;
            long v224;
            long v226;
            long v233;
            long v235;
            long v239;
            long v245;
            long v247;
            long v250;
            long v252;
            long v258;
            long v260;
            long v261;
            long v265;
            long v271;
            long v272;
            long v276;
            byte v277;
            long v279;
            long v280;
            long v282;
            long v289;
            long v291;
            long v297;
            long v298;
            long v303;
            long v305;
            long v308;
            long v309;
            long v311;
            long v313;
            long v315;
            long v320;
            long v322;
            long v328;
            long v330;
            long v331;
            long v337;
            long v340;
            long v342;
            long v348;
            long v350;
            long v352;
            long v359;
            long v367;
            long v373;
            long v377;
            long v379;
            long v385;
            long v389;
            long v390;
            long v396;
            long v397;
            long v401;
            long v403;
            long v404;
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
            long v435;
            long v437;
            long v439;
            long v446;
            long v451;
            long v460;
            long v462;
            long v468;
            long v472;
            long v474;
            long v481;
            long v486;
            long v492;
            long v495;
            long v497;
            long v503;
            long v505;
            long v507;
            long v509;
            long v515;
            long v519;
            long v525;
            long v527;
            long v532;
            long v534;
            long v537;
            long v541;
            long v549;
            long v555;
            long v558;
            long v560;
            long v566;
            long v569;
            long v574;
            long v575;
            long v577;
            long v579;
            long v586;
            long v591;
            long v600;
            long v602;
            long v608;
            long v612;
            long v615;
            long v617;
            long v624;
            long v629;
            long v635;
            long v638;
            long v640;
            long v646;
            long v649;
            long v654;
            long v655;
            long v659;
            long v661;
            long v663;
            long v670;
            long v675;
            long v684;
            long v686;
            long v695;
            long v699;
            long v700;
            long v703;
            long v706;
            long v708;
            Object[] v714 = new Object[6];
            long v715;
            long v717;
            long v718;
            long v719;

        if (arg0 == 0) {
            // goto LABEL_597;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_598;
        }
        if ((arg0[2] instanceof wX) == 0) {
            // goto LABEL_46;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v12 = arg0[0] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_47;
        }
        if (arg0[0] == 0) {
            // goto LABEL_597;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[1] instanceof bf) == 0) {
            // label LABEL_46:
            // label LABEL_47:
            // goto LABEL_598;
        }
        v22 = iQ.a ^ (*(arg0 + 1));
        if (((int)(NativeSupport.raw(33984, v715))) == 0) {
            v50 = Object.lookup();
            return false;
            v52 = new Class[3];
            v52[0] = MethodHandles.Lookup.class;
            v52[1] = String.class;
            v52[2] = MethodType.class;
            v59 = MethodType.methodType();
            v719 = v50.findStatic();
            return false;
            v64 = new Class[2];
            v70 = GetStaticObjectField(Long.class);
            v64[0] = v70;
            v64[1] = Long.TYPE;
            v73 = MethodType.methodType();
            v75 = new Object[3];
            v75[0] = v50;
            v75[1] = "\u00ea";
            v75[2] = v73;
            v715 = InternalUtil.invokeMethodHandle();
            v715 = InternalUtil.spreadOf();
            v81 = NewGlobalRef(v715);
            v715 = sub_46EF4360ED20(a1, 33984, v81);
        }
        v24 = new Object[2];
        v29 = Long.valueOf();
        v24[0] = v29;
        v30 = Long.valueOf();
        v24[1] = v30;
        v34 = InternalUtil.invokeSpread();
        if (v34 != 0) {
            // goto LABEL_32;
        }
        if (((int)(NativeSupport.raw(33985, v715))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_104;
            }
            if (lookup == 0) {
                // goto LABEL_104;
            }
            v113 = Object.lookup();
            // goto LABEL_104;
            v83 = env;
            if (Class.class == 0) {
                // goto LABEL_331;
            }
            v116 = NativeSupport.raw(a1, 3, Class.class, 0);
            v83 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_331;
            }
            NativeSupport.raw(a1, v116, 0, MethodHandles.Lookup.class);
            v83 = env;
            if (String.class == 0) {
                // goto LABEL_331;
            }
            NativeSupport.raw(a1, v116, 1, String.class);
            v83 = env;
            if (MethodType.class == 0) {
                // goto LABEL_331;
            }
            NativeSupport.raw(a1, v116, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_104;
            }
            v123 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_104;
            }
            // goto LABEL_104;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_104;
            }
            v125 = env;
            if (self.findStatic == 0) {
                // goto LABEL_409;
            }
            v695 = NativeSupport.raw(a1, aBxes);
            v718 = v113.findStatic();
            // goto LABEL_104;
            v83 = env;
            if (Class.class == 0) {
                // goto LABEL_331;
            }
            v129 = NativeSupport.raw(a1, 4, Class.class, 0, v695, v123);
            v83 = env;
            if (Object.class == 0) {
                // goto LABEL_331;
            }
            NativeSupport.raw(a1, v129, 0, Object.class);
            v132 = env;
            NativeSupport.raw(a1, v129, 1, Object.class);
            if (Long.class == 0) {
                // goto LABEL_104;
            }
            v136 = env;
            if (Long.TYPE == 0) {
                // label LABEL_446:
                v114 = NativeSupport.raw(a1);
                // label LABEL_332:
                v47 = env;
                if (Pl.class == 0) {
                    // goto LABEL_348;
                }
                if ((NativeSupport.raw(a1, v114, Pl.class)) == 0) {
                    if ((v114 instanceof Pl) == 0) {
                        // goto LABEL_602;
                    }
                    // label LABEL_379:
                    // goto LABEL_380;
                }
                // goto LABEL_334;
            }
            v139 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v129[2] = v139;
            v129[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_104;
            }
            v143 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_104;
            }
            v83 = env;
            if (Object.class == 0) {
                // goto LABEL_331;
            }
            v145 = NativeSupport.raw(a1, 3, Object.class, 0, v129);
            v145[0] = v113;
            v145[1] = "\u00d8";
            v145[2] = v143;
            if (InternalUtil.class == 0) {
                // goto LABEL_104;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_104;
            }
            v715 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_104;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_104;
            }
            v715 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_104;
            }
            v151 = NewGlobalRef(v715);
            v715 = sub_46EF4360ED20(a1, 33985, v151);
        }
        v83 = env;
        if (Object.class == 0) {
            // label LABEL_331:
            v114 = NativeSupport.raw(a1);
            // goto LABEL_332;
        }
        v84 = NativeSupport.raw(a1, 4, Object.class, 0, v24);
        v84[0] = v114;
        v84[1] = arg0[2];
        if (Long.class == 0) {
            // goto LABEL_104;
        }
        if (Long.class == 0) {
            // goto LABEL_104;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_104;
        }
        v90 = Long.valueOf();
        v84[2] = v90;
        if (NativeSupport.hasException()) {
            // goto LABEL_104;
        }
        v91 = Long.valueOf();
        v84[3] = v91;
        if (NativeSupport.hasException()) {
            // goto LABEL_104;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_104;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_104;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_104;
        }
        v95 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_104;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_104;
        }
        if (((int)(NativeSupport.raw(33986, v715))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_104;
            }
            if (lookup == 0) {
                // goto LABEL_104;
            }
            v350 = Object.lookup();
            // goto LABEL_104;
            v83 = env;
            if (Class.class == 0) {
                // goto LABEL_331;
            }
            v352 = NativeSupport.raw(a1, 3, Class.class, 0);
            v83 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_331;
            }
            NativeSupport.raw(a1, v352, 0, MethodHandles.Lookup.class);
            v83 = env;
            if (String.class == 0) {
                // goto LABEL_331;
            }
            NativeSupport.raw(a1, v352, 1, String.class);
            v83 = env;
            if (MethodType.class == 0) {
                // goto LABEL_331;
            }
            NativeSupport.raw(a1, v352, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_104;
            }
            v359 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_104;
            }
            // goto LABEL_104;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_104;
            }
            v125 = env;
            NativeSupport.raw(a1, aBxes);
            v350.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_104;
            }
            if (Boolean.class == 0) {
                // goto LABEL_104;
            }
            v136 = env;
            v718 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v83 = env;
            if (Class.class == 0) {
                // goto LABEL_331;
            }
            v367 = NativeSupport.raw(a1, 3, Class.class, 0);
            v83 = env;
            if (Object.class == 0) {
                // goto LABEL_331;
            }
            NativeSupport.raw(a1, v367, 0, Object.class);
            v136 = env;
            v373 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v367[1] = v373;
            v367[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_104;
            }
            v377 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_104;
            }
            v83 = env;
            if (Object.class == 0) {
                // goto LABEL_331;
            }
            v379 = NativeSupport.raw(a1, 3, Object.class, 0, v367, v359);
            v379[0] = v350;
            v379[1] = "\u00ea";
            v379[2] = v377;
            if (InternalUtil.class == 0) {
                // goto LABEL_104;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_104;
            }
            v715 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_104;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_104;
            }
            v715 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_104;
            }
            v385 = NewGlobalRef(v715);
            v715 = sub_46EF4360ED20(a1, 33986, v385);
            // goto LABEL_88;
            // goto LABEL_446;
            // label LABEL_104:
            v114 = NativeSupport.exceptionOccurred();
            // goto LABEL_332;
            // goto LABEL_446;
            // label LABEL_409:
            v114 = NativeSupport.raw(a1);
            // goto LABEL_332;
        }
        // label LABEL_88:
        v83 = env;
        if (Object.class == 0) {
            // goto LABEL_331;
        }
        v97 = NativeSupport.raw(a1, 3, Object.class, 0, v84);
        v97[0] = v95;
        if (Long.class == 0) {
            // goto LABEL_104;
        }
        if (Long.class == 0) {
            // goto LABEL_104;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_104;
        }
        v103 = Long.valueOf();
        v97[1] = v103;
        if (NativeSupport.hasException()) {
            // goto LABEL_104;
        }
        v104 = Long.valueOf();
        v97[2] = v104;
        if (NativeSupport.hasException()) {
            // goto LABEL_104;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_104;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_104;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_104;
        }
        v108 = InternalUtil.invokeSpread();
        v45 = NativeSupport.exceptionOccurred();
        v47 = env;
        if (Pl.class == 0) {
            // goto LABEL_348;
        }
        if ((NativeSupport.raw(a1, v45, Pl.class)) == 0) {
            v111 = v45 instanceof Pl;
            // label LABEL_378:
            if (v111 == 0) {
                // goto LABEL_602;
            }
            // goto LABEL_379;
        }
        // label LABEL_334:
        if (((int)(NativeSupport.raw(33987, v715))) != 0) {
            // goto LABEL_335;
        }
        // label LABEL_355:
        v404 = NativeSupport.exceptionOccurred();
        // label LABEL_376:
        v435 = env;
        if (Pl.class == 0) {
            // goto LABEL_601;
        }
        v111 = NativeSupport.raw(a1, v404, Pl.class);
        // goto LABEL_378;
        v389 = env;
        if (Class.class == 0) {
            // goto LABEL_375;
        }
        v406 = NativeSupport.raw(a1, 3, Class.class, 0);
        v389 = env;
        // label LABEL_375:
        v404 = NativeSupport.raw(a1);
        // goto LABEL_376;
        NativeSupport.raw(a1, v406, 2, v409);
        if (methodType == 0) {
            // goto LABEL_355;
        }
        v413 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_355;
        }
        // goto LABEL_355;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_355;
        }
        v415 = env;
        if (self.findStatic == 0) {
            v404 = NativeSupport.raw(a1);
            // goto LABEL_376;
        }
        v703 = NativeSupport.raw(a1, aBxes);
        v403.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_355;
        }
        if (Pl.class == 0) {
            // label LABEL_443:
            v45 = NativeSupport.exceptionOccurred();
            // goto LABEL_349;
        }
        v421 = env;
        v422 = NativeSupport.raw(a1, 3, Class.class, 0, v703, v413);
        v421 = env;
        NativeSupport.raw(a1, v422, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_374;
        }
        v427 = env;
        if (Long.TYPE == 0) {
            v433 = NativeSupport.raw(a1);
            // goto LABEL_457;
        }
        v429 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v422[1] = v429;
        v422[2] = Long.TYPE;
        // label LABEL_374:
        // label LABEL_457:
        if ((v433 instanceof Pl) == 0) {
            // goto LABEL_469;
        }
        // label LABEL_380:
        if (((int)(NativeSupport.raw(33988, v715))) != 0) {
            // label LABEL_586:
            v649 = new Object[3];
            v649[0] = v433;
            v654 = Long.valueOf();
            v649[1] = v654;
            v655 = Long.valueOf();
            v649[2] = v655;
            v659 = InternalUtil.invokeSpread();
            if (v659 != 0) {
                // label LABEL_596:
                v527 = env;
                // goto LABEL_603;
            }
            // goto LABEL_597;
            return false;
        }
        v437 = Object.lookup();
        return false;
        v439 = new Class[3];
        v439[0] = MethodHandles.Lookup.class;
        v439[1] = String.class;
        v439[2] = MethodType.class;
        v446 = MethodType.methodType();
        v437.findStatic();
        v451 = new Class[3];
        v451[0] = Object.class;
        v451[1] = Long.TYPE;
        v451[2] = Long.TYPE;
        v460 = MethodType.methodType();
        v462 = new Object[3];
        v462[0] = v437;
        v462[1] = "\u00ea";
        v462[2] = v460;
        v715 = InternalUtil.invokeMethodHandle();
        v715 = InternalUtil.spreadOf();
        v468 = NewGlobalRef(v715);
        // label LABEL_632:
        v715 = sub_46EF4360ED20(a1, 33988, v468);
        // goto LABEL_586;
        v421 = env;
        v509 = NativeSupport.raw(a1, 3, Object.class, 0, v422);
        v509[0] = v403;
        v509[1] = "\u00ea";
        v509[2] = v432;
        v715 = InternalUtil.invokeMethodHandle();
        v715 = InternalUtil.spreadOf();
        v515 = NewGlobalRef(v715);
        v715 = sub_46EF4360ED20(a1, 33987, v515);
        // label LABEL_335:
        v389 = env;
        v390 = NativeSupport.raw(a1, 3, Object.class, 0);
        v390[0] = v659;
        v396 = Long.valueOf();
        v390[1] = v396;
        v397 = Long.valueOf();
        v390[2] = v397;
        v401 = InternalUtil.invokeSpread();
        if (v401 != 0) {
            Throw();
        } else {
            v505 = env;
            if (NullPointerException.class == 0) {
                v404 = NativeSupport.raw(a1);
                // goto LABEL_376;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_355;
        // goto LABEL_375;
        // goto LABEL_374;
        v433 = NativeSupport.raw(a1);
        // goto LABEL_457;
        if (((int)v401) == 0) {
            return false;
        }
        // label LABEL_32:
        if ((v22 < 0xCCDF86AC156D1C39) || (v34 != 0)) {
            // goto LABEL_160;
        }
        if (Object.class == 0) {
            // goto LABEL_230;
        }
        // goto LABEL_230;
        if (Long.class == 0) {
            // goto LABEL_230;
        }
        if (Long.class == 0) {
            // goto LABEL_230;
        }
        v40 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_301;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_41;
        }
        v43 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+4);
        // [invalid target] v22 ^ 0x3C955C66C955[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_41;
        }
        if (arg0[2] == 0) {
            // goto LABEL_228;
        }
        arg0[2][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_41;
        }
        if (arg0[1] == 0) {
            // label LABEL_228:
            v260 = env;
            if (NullPointerException.class == 0) {
                v261 = NativeSupport.raw(a1);
                // goto LABEL_231;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_230;
        }
        arg0[1][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_41;
        }
        if (((int)(NativeSupport.raw(34015, v715))) != 0) {
            // goto LABEL_135;
        }
        if (Object.class == 0) {
            // goto LABEL_230;
        }
        if (lookup == 0) {
            // goto LABEL_230;
        }
        v311 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_41;
        }
        // label LABEL_230:
        v261 = NativeSupport.exceptionOccurred();
        // goto LABEL_231;
        v40 = env;
        if (Class.class == 0) {
            // goto LABEL_301;
        }
        v313 = NativeSupport.raw(a1, 3, Class.class, 0);
        v315 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_445;
        }
        NativeSupport.raw(a1, v313, 0, MethodHandles.Lookup.class);
        v315 = env;
        if (String.class == 0) {
            // goto LABEL_445;
        }
        NativeSupport.raw(a1, v313, 1, String.class);
        v315 = env;
        if (MethodType.class == 0) {
            // goto LABEL_445;
        }
        NativeSupport.raw(a1, v313, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_41;
        }
        v320 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_41;
        }
        // goto LABEL_41;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_41;
        }
        v322 = env;
        if (self.findStatic == 0) {
            v44 = NativeSupport.raw(a1);
            // goto LABEL_42;
        }
        NativeSupport.raw(a1, aBxes);
        v311.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_41;
        }
        if (Boolean.class == 0) {
            // goto LABEL_41;
        }
        v328 = env;
        if (Boolean.TYPE == 0) {
            // label LABEL_635:
            v44 = NativeSupport.raw(a1);
            // label LABEL_42:
            v47 = env;
            if ((NativeSupport.raw(a1, v44, Pl.class)) == 0) {
                if ((v44 instanceof Pl) == 0) {
                    // goto LABEL_602;
                }
                // goto LABEL_584;
            }
            // goto LABEL_233;
            // goto LABEL_348;
        }
        v717 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v315 = env;
        // label LABEL_445:
        v44 = NativeSupport.raw(a1);
        // goto LABEL_42;
        NativeSupport.raw(a1, v330, 0, v331);
        if (Long.class == 0) {
            // label LABEL_41:
            v44 = NativeSupport.exceptionOccurred();
            // goto LABEL_42;
        }
        v328 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_635;
        }
        v337 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v330[1] = v337;
        v330[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_41;
        }
        v340 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_41;
        }
        v315 = env;
        if (Object.class == 0) {
            // goto LABEL_445;
        }
        v342 = NativeSupport.raw(a1, 3, Object.class, 0, v330, v320);
        v342[0] = v311;
        v342[1] = "\u00ea";
        v342[2] = v340;
        if (InternalUtil.class == 0) {
            // goto LABEL_41;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_41;
        }
        v715 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_41;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_41;
        }
        v715 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_41;
        }
        v348 = NewGlobalRef(v715);
        v715 = sub_46EF4360ED20(a1, 34015, v348);
        // label LABEL_135:
        v40 = env;
        if (Object.class == 0) {
            // label LABEL_301:
            v261 = NativeSupport.raw(a1);
            // label LABEL_231:
            v47 = env;
            if ((NativeSupport.raw(a1, v261, Pl.class)) == 0) {
                v277 = v261 instanceof Pl;
                // goto LABEL_583;
            }
            // label LABEL_233:
            if (((int)(NativeSupport.raw(34020, v715))) != 0) {
                // goto LABEL_234;
            }
            if (Object.class == 0) {
                // goto LABEL_251;
            }
            if (lookup == 0) {
                // goto LABEL_251;
            }
            v279 = Object.lookup();
            // goto LABEL_251;
            v168 = env;
            if (Class.class == 0) {
                // goto LABEL_580;
            }
            v282 = NativeSupport.raw(a1, 3, Class.class, 0);
            v168 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_580;
            }
            NativeSupport.raw(a1, v282, 0, MethodHandles.Lookup.class);
            v168 = env;
            if (String.class == 0) {
                // goto LABEL_580;
            }
            NativeSupport.raw(a1, v282, 1, String.class);
            v168 = env;
            if (MethodType.class == 0) {
                // goto LABEL_580;
            }
            NativeSupport.raw(a1, v282, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_251;
            }
            v289 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_251;
            }
            // goto LABEL_251;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_251;
            }
            v291 = env;
            v700 = NativeSupport.raw(a1, aBxes);
            v279.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_251;
            }
            v297 = env;
            v298 = NativeSupport.raw(a1, 3, Class.class, 0, v700, v289);
            v297 = env;
            NativeSupport.raw(a1, v298, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_270:
                v309 = NativeSupport.exceptionOccurred();
                // goto LABEL_467;
            }
            v303 = env;
            if (Long.TYPE == 0) {
                v309 = NativeSupport.raw(a1);
                // goto LABEL_467;
            }
            v305 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v298[1] = v305;
            v298[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_270;
            }
            v308 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_270;
            }
            v297 = env;
            v519 = NativeSupport.raw(a1, 3, Object.class, 0, v298);
            v519[0] = v279;
            v519[1] = "\u00ea";
            v519[2] = v308;
            v715 = InternalUtil.invokeMethodHandle();
            v715 = InternalUtil.spreadOf();
            v525 = NewGlobalRef(v715);
            v715 = sub_46EF4360ED20(a1, 34020, v525);
            // label LABEL_234:
            v168 = env;
            v265 = NativeSupport.raw(a1, 3, Object.class, 0);
            v265[0] = v261;
            if (Long.class == 0) {
                // goto LABEL_251;
            }
            if (Long.class == 0) {
                // goto LABEL_251;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_251;
            }
            v271 = Long.valueOf();
            v265[1] = v271;
            if (NativeSupport.hasException()) {
                // goto LABEL_251;
            }
            v272 = Long.valueOf();
            v265[2] = v272;
            if (NativeSupport.hasException()) {
                // goto LABEL_251;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_251;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_251;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_251;
            }
            v276 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_251;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_251;
            }
            if (v276 != 0) {
                Throw();
                // label LABEL_251:
                v280 = NativeSupport.exceptionOccurred();
                // goto LABEL_581;
            }
            v507 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_251;
            // goto LABEL_634;
            // goto LABEL_580;
            // goto LABEL_270;
            v309 = NativeSupport.raw(a1);
            // label LABEL_467:
            if ((v309 instanceof Pl) != 0) {
                // label LABEL_585:
                if (((int)(NativeSupport.raw(34024, v715))) != 0) {
                    // goto LABEL_586;
                }
                v661 = Object.lookup();
                return false;
                v663 = new Class[3];
                v663[0] = MethodHandles.Lookup.class;
                v663[1] = String.class;
                v663[2] = MethodType.class;
                v670 = MethodType.methodType();
                return false;
                v661.findStatic();
                return false;
                v675 = new Class[3];
                v675[0] = Object.class;
                v675[1] = Long.TYPE;
                v675[2] = Long.TYPE;
                v684 = MethodType.methodType();
                v686 = new Object[3];
                v686[0] = v661;
                v686[1] = "\u00ea";
                v686[2] = v684;
                v715 = InternalUtil.invokeMethodHandle();
                v715 = InternalUtil.spreadOf();
                v468 = NewGlobalRef(v715);
                // goto LABEL_632;
            }
            // label LABEL_469:
            v527 = env;
            // label LABEL_603:
            NativeSupport.raw(a1, v309);
            return false;
            // goto LABEL_443;
            // label LABEL_633:
            v280 = NativeSupport.raw(a1);
            // goto LABEL_581;
            // label LABEL_348:
            NativeSupport.raw(a1);
            // label LABEL_349:
            // goto LABEL_602;
        }
        v157 = NativeSupport.raw(a1, 3, Object.class, 0);
        v157[0] = v309;
        if (Long.class == 0) {
            // goto LABEL_230;
        }
        v159 = Long.valueOf();
        v157[1] = v159;
        if (NativeSupport.hasException()) {
            // goto LABEL_230;
        }
        if (Long.class == 0) {
            // goto LABEL_230;
        }
        v161 = Long.valueOf();
        v157[2] = v161;
        if (NativeSupport.hasException()) {
            // goto LABEL_230;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_230;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_230;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_230;
        }
        v165 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_230;
        }
        if (Boolean.class == 0) {
            // goto LABEL_230;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_230;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_230;
        }
        if (((int)((int)(v165.booleanValue()))) == 0) {
            return false;
        }
        if (((int)(NativeSupport.raw(34022, v715))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_251;
            }
            if (lookup == 0) {
                // goto LABEL_251;
            }
            v615 = Object.lookup();
            // goto LABEL_251;
            v168 = env;
            if (Class.class == 0) {
                // goto LABEL_580;
            }
            v617 = NativeSupport.raw(a1, 3, Class.class, 0);
            v168 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_580;
            }
            NativeSupport.raw(a1, v617, 0, MethodHandles.Lookup.class);
            v168 = env;
            if (String.class == 0) {
                // goto LABEL_580;
            }
            NativeSupport.raw(a1, v617, 1, String.class);
            v168 = env;
            if (MethodType.class == 0) {
                // goto LABEL_580;
            }
            NativeSupport.raw(a1, v617, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_251;
            }
            v624 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_251;
            }
            // goto LABEL_251;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_251;
            }
            v291 = env;
            if (self.findStatic == 0) {
                // goto LABEL_633;
            }
            v708 = NativeSupport.raw(a1, aBxes);
            v615.findStatic();
            // goto LABEL_251;
            v168 = env;
            if (Class.class == 0) {
                // goto LABEL_580;
            }
            v629 = NativeSupport.raw(a1, 3, Class.class, 0, v708, v624);
            v168 = env;
            if (Object.class == 0) {
                // goto LABEL_580;
            }
            NativeSupport.raw(a1, v629, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_251;
            }
            v507 = env;
            if (Long.TYPE == 0) {
                // label LABEL_634:
                v280 = NativeSupport.raw(a1);
                // label LABEL_581:
                v435 = env;
                v277 = NativeSupport.raw(a1, v280, Pl.class);
                // label LABEL_583:
                if (v277 != 0) {
                    // label LABEL_584:
                    // goto LABEL_585;
                }
                // label LABEL_602:
                v527 = env;
                // goto LABEL_603;
                // label LABEL_601:
                NativeSupport.raw(a1);
                // goto LABEL_602;
            }
            v635 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v629[1] = v635;
            v629[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_251;
            }
            v638 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_251;
            }
            v168 = env;
            if (Object.class == 0) {
                // label LABEL_580:
                v280 = NativeSupport.raw(a1);
                // goto LABEL_581;
            }
            v640 = NativeSupport.raw(a1, 3, Object.class, 0, v629);
            v640[0] = v615;
            v640[1] = "\u00d8";
            v640[2] = v638;
            if (InternalUtil.class == 0) {
                // goto LABEL_251;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_251;
            }
            v715 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_251;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_251;
            }
            v715 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_251;
            }
            v646 = NewGlobalRef(v715);
            v715 = sub_46EF4360ED20(a1, 34022, v646);
        }
        v168 = env;
        if (Object.class == 0) {
            // goto LABEL_580;
        }
        v169 = NativeSupport.raw(a1, 3, Object.class, 0);
        v169[0] = arg0[2];
        if (Long.class == 0) {
            // goto LABEL_251;
        }
        if (Long.class == 0) {
            // goto LABEL_251;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_251;
        }
        v175 = Long.valueOf();
        v169[1] = v175;
        if (NativeSupport.hasException()) {
            // goto LABEL_251;
        }
        v176 = Long.valueOf();
        v169[2] = v176;
        if (NativeSupport.hasException()) {
            // goto LABEL_251;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_251;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_251;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_251;
        }
        v180 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_251;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_251;
        }
        // label LABEL_160:
        if (((int)(NativeSupport.raw(34025, v715))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_202;
            }
            if (lookup == 0) {
                // goto LABEL_202;
            }
            v223 = Object.lookup();
            // goto LABEL_202;
            v182 = env;
            if (Class.class == 0) {
                // goto LABEL_505;
            }
            v226 = NativeSupport.raw(a1, 3, Class.class, 0);
            v182 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_505;
            }
            NativeSupport.raw(a1, v226, 0, MethodHandles.Lookup.class);
            v182 = env;
            if (String.class == 0) {
                // goto LABEL_505;
            }
            NativeSupport.raw(a1, v226, 1, String.class);
            v182 = env;
            if (MethodType.class == 0) {
                // goto LABEL_505;
            }
            NativeSupport.raw(a1, v226, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_202;
            }
            v233 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_202;
            }
            // goto LABEL_202;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_202;
            }
            v235 = env;
            if (self.findStatic == 0) {
                // goto LABEL_550;
            }
            v699 = NativeSupport.raw(a1, aBxes);
            v223.findStatic();
            // goto LABEL_202;
            v182 = env;
            if (Class.class == 0) {
                // goto LABEL_505;
            }
            v239 = NativeSupport.raw(a1, 4, Class.class, 0, v699, v233);
            v182 = env;
            if (Object.class == 0) {
                // goto LABEL_505;
            }
            NativeSupport.raw(a1, v239, 0, Object.class);
            v239[1] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_202;
            }
            v245 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_551;
            }
            v247 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v239[2] = v247;
            v239[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_202;
            }
            v250 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_202;
            }
            v182 = env;
            if (Object.class == 0) {
                // goto LABEL_505;
            }
            v252 = NativeSupport.raw(a1, 3, Object.class, 0, v239);
            v252[0] = v223;
            v252[1] = "\u00d8";
            v252[2] = v250;
            if (InternalUtil.class == 0) {
                // goto LABEL_202;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_202;
            }
            v715 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_202;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_202;
            }
            v715 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_202;
            }
            v258 = NewGlobalRef(v715);
            v715 = sub_46EF4360ED20(a1, 34025, v258);
        }
        v182 = env;
        if (Object.class == 0) {
            // goto LABEL_505;
        }
        v183 = NativeSupport.raw(a1, 4, Object.class, 0);
        v183[0] = v280;
        v183[1] = v180;
        if (Long.class == 0) {
            // goto LABEL_202;
        }
        if (Long.class == 0) {
            // goto LABEL_202;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_202;
        }
        v189 = Long.valueOf();
        v183[2] = v189;
        if (NativeSupport.hasException()) {
            // goto LABEL_202;
        }
        v190 = Long.valueOf();
        v183[3] = v190;
        if (NativeSupport.hasException()) {
            // goto LABEL_202;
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
        v194 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_202;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_202;
        }
        if (((int)(NativeSupport.raw(34027, v715))) != 0) {
            // goto LABEL_173;
        }
        if (Object.class == 0) {
            // goto LABEL_202;
        }
        if (lookup == 0) {
            // goto LABEL_202;
        }
        v472 = Object.lookup();
        // goto LABEL_202;
        v182 = env;
        if (Class.class == 0) {
            // goto LABEL_505;
        }
        v474 = NativeSupport.raw(a1, 3, Class.class, 0);
        v182 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_505;
        }
        NativeSupport.raw(a1, v474, 0, MethodHandles.Lookup.class);
        v182 = env;
        if (String.class == 0) {
            // goto LABEL_505;
        }
        NativeSupport.raw(a1, v474, 1, String.class);
        v182 = env;
        if (MethodType.class == 0) {
            // goto LABEL_505;
        }
        NativeSupport.raw(a1, v474, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_202;
        }
        v481 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_202;
        }
        // goto LABEL_202;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_202;
        }
        v235 = env;
        if (self.findStatic == 0) {
            // goto LABEL_550;
        }
        v706 = NativeSupport.raw(a1, aBxes);
        v472.findStatic();
        // goto LABEL_202;
        v182 = env;
        if (Class.class == 0) {
            // goto LABEL_505;
        }
        v486 = NativeSupport.raw(a1, 3, Class.class, 0, v706, v481);
        v182 = env;
        if (Object.class == 0) {
            // goto LABEL_505;
        }
        NativeSupport.raw(a1, v486, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_202;
        }
        v245 = env;
        v492 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v486[1] = v492;
        v486[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_202;
        }
        v495 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_202;
        }
        v182 = env;
        if (Object.class == 0) {
            // goto LABEL_505;
        }
        v497 = NativeSupport.raw(a1, 3, Object.class, 0, v486);
        v497[0] = v472;
        v497[1] = "\u00d8";
        v497[2] = v495;
        if (InternalUtil.class == 0) {
            // goto LABEL_202;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_202;
        }
        v715 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_202;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_202;
        }
        v715 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_202;
        }
        v503 = NewGlobalRef(v715);
        v715 = sub_46EF4360ED20(a1, 34027, v503);
        // label LABEL_173:
        v182 = env;
        if (Object.class == 0) {
            // goto LABEL_505;
        }
        v196 = NativeSupport.raw(a1, 3, Object.class, 0, v183);
        v196[0] = v194;
        if (Long.class == 0) {
            // goto LABEL_202;
        }
        if (Long.class == 0) {
            // goto LABEL_202;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_202;
        }
        v202 = Long.valueOf();
        v196[1] = v202;
        if (NativeSupport.hasException()) {
            // goto LABEL_202;
        }
        v203 = Long.valueOf();
        v196[2] = v203;
        if (NativeSupport.hasException()) {
            // goto LABEL_202;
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
        v207 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_202;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_202;
        }
        if (((int)(NativeSupport.raw(34053, v715))) != 0) {
            // goto LABEL_185;
        }
        // label LABEL_202:
        v224 = NativeSupport.exceptionOccurred();
        // goto LABEL_506;
        v182 = env;
        if (Class.class == 0) {
            // goto LABEL_505;
        }
        v534 = NativeSupport.raw(a1, 3, Class.class, 0);
        v182 = env;
        // label LABEL_505:
        v224 = NativeSupport.raw(a1);
        // goto LABEL_506;
        NativeSupport.raw(a1, v534, 2, v537);
        if (methodType == 0) {
            // goto LABEL_202;
        }
        v541 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_202;
        }
        // goto LABEL_202;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_202;
        }
        v235 = env;
        NativeSupport.raw(a1, aBxes);
        v532.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_202;
        }
        if (Boolean.class == 0) {
            // goto LABEL_202;
        }
        v245 = env;
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v182 = env;
        if (Class.class == 0) {
            // goto LABEL_505;
        }
        v549 = NativeSupport.raw(a1, 3, Class.class, 0);
        v182 = env;
        if (Object.class == 0) {
            // goto LABEL_505;
        }
        NativeSupport.raw(a1, v549, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_202;
        }
        v245 = env;
        v555 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v549[1] = v555;
        v549[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_202;
        }
        v558 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_202;
        }
        v182 = env;
        v560 = NativeSupport.raw(a1, 3, Object.class, 0, v549, v541);
        v560[0] = v532;
        v560[1] = "\u00d8";
        v560[2] = v558;
        v715 = InternalUtil.invokeMethodHandle();
        v715 = InternalUtil.spreadOf();
        v566 = NewGlobalRef(v715);
        v715 = sub_46EF4360ED20(a1, 34053, v566);
        // label LABEL_185:
        v182 = env;
        v209 = NativeSupport.raw(a1, 3, Object.class, 0, v196);
        v209[0] = v207;
        v215 = Long.valueOf();
        v209[1] = v215;
        v216 = Long.valueOf();
        v209[2] = v216;
        v220 = InternalUtil.invokeSpread();
        // goto LABEL_202;
        // goto LABEL_505;
        // goto LABEL_202;
        // goto LABEL_505;
        // goto LABEL_551;
        // label LABEL_550:
        v224 = NativeSupport.raw(a1);
        // goto LABEL_506;
        // label LABEL_551:
        v224 = NativeSupport.raw(a1);
        // label LABEL_506:
        v435 = env;
        if (Pl.class == 0) {
            // goto LABEL_601;
        }
        if ((NativeSupport.raw(a1, v224, Pl.class)) == 0) {
            // goto LABEL_602;
        }
        if (((int)(NativeSupport.raw(34054, v715))) == 0) {
            v577 = Object.lookup();
            return false;
            v579 = new Class[3];
            v579[0] = MethodHandles.Lookup.class;
            v579[1] = String.class;
            v579[2] = MethodType.class;
            v586 = MethodType.methodType();
            return false;
            v577.findStatic();
            return false;
            v591 = new Class[3];
            v591[0] = Object.class;
            v591[1] = Long.TYPE;
            v591[2] = Long.TYPE;
            v600 = MethodType.methodType();
            v602 = new Object[3];
            v602[0] = v577;
            v602[1] = "\u00ea";
            v602[2] = v600;
            v715 = InternalUtil.invokeMethodHandle();
            v715 = InternalUtil.spreadOf();
            v608 = NewGlobalRef(v715);
            v715 = sub_46EF4360ED20(a1, 34054, v608);
        }
        v569 = new Object[3];
        v569[0] = v224;
        v574 = Long.valueOf();
        v569[1] = v574;
        v575 = Long.valueOf();
        v569[2] = v575;
        v612 = InternalUtil.invokeSpread();
        if (v612 == 0) {
            // label LABEL_599:
            return false;
        }
        // goto LABEL_596;
    }

    private static List A(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static boolean v(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef3b404840  (([Ljava/lang/Object;)Z)
    // lift confidence: low
     boolean m(Object[] arg0) {
            byte v12;
            long v15;
            long v19;
            long v21;
            long v26;
            long v27;
            long v31;
            long v33;
            long v38;
            long v39;
            long v43;
            long v45;
            long v50;
            long v51;
            long v55;
            int v56;
            int v57;
            long v66;
            long v68;
            long v75;
            long v80;
            long v90;
            long v92;
            long v98;
            long v100;
            long v105;
            long v106;
            long v110;
            long v113;
            long v117;
            long v119;
            long v120;
            long v127;
            long v129;
            long v133;
            long v139;
            long v141;
            long v144;
            long v146;
            long v152;
            long v154;
            long v155;
            long v161;
            long v162;
            long v166;
            long v168;
            long v170;
            long v177;
            long v185;
            long v186;
            long v191;
            long v194;
            long v196;
            long v202;
            long v204;
            long v210;
            long v211;
            long v215;
            long v225;
            long v226;
            long v238;
            long v239;
            int v243;
            long v244;
            long v252;
            long v254;
            long v261;
            long v266;
            long v272;
            long v275;
            long v277;
            long v283;
            long v285;
            long v287;
            long v294;
            long v300;
            long v306;
            long v309;
            long v311;
            long v315;
            long v317;
            long v319;
            long v325;
            long v330;
            long v333;
            long v341;
            long v343;
            long v347;
            long v348;
            long v349;
            long v351;
            long v354;
            long v356;
            long v358;
            long v359;
            long v365;
            long v366;
            long v370;
            long v372;
            long v373;
            long v376;
            long v377;
            long v380;
            long v382;
            long v389;
            long v394;
            long v403;
            long v405;
            long v411;
            long v415;
            long v416;
            long v419;
            long v420;
            long v426;
            long v427;
            long v431;
            long v433;
            long v435;
            long v436;
            long v443;
            long v445;
            long v451;
            long v452;
            long v457;
            long v459;
            long v462;
            long v464;
            long v470;
            long v472;
            long v475;
            long v479;
            long v481;
            long v487;
            long v488;
            long v493;
            long v495;
            long v498;
            long v500;
            long v506;
            long v509;
            long v510;
            long v516;
            long v517;
            long v521;
            long v523;
            long v524;
            long v528;
            long v531;
            long v535;
            long v537;
            long v543;
            long v544;
            long v549;
            long v551;
            long v554;
            long v556;
            long v562;
            long v565;
            long v571;
            long v572;
            long v576;
            long v578;
            long v580;
            long v583;
            long v587;
            long v589;
            long v595;
            long v596;
            long v601;
            long v603;
            long v606;
            long v608;
            long v614;
            long v615;
            long v617;
            long v619;
            long v620;
            long v625;
            long v630;
            long v631;
            long v635;
            long v637;
            long v639;
            long v646;
            long v651;
            long v660;
            long v662;
            long v668;
            long v669;
            long v671;
            long v673;
            long v675;
            long v677;
            long v680;
            long v685;
            long v686;
            long v690;
            long v693;
            long v695;
            long v702;
            long v707;
            long v716;
            long v718;
            long v725;
            long v730;
            long v737;
            long v739;
            long v741;
            long v743;
            long v749;
            Object[] v750 = new Object[5];
            long v751;
            int v753;
            long v759;
            long v761;
            long v762;
            long v763;
            long v767;

        if (arg0 == 0) {
            // label LABEL_673:
            // label LABEL_674:
            // goto LABEL_676;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_674;
        }
        if (bf.class == 0) {
            // goto LABEL_676;
        }
        if ((arg0[1] instanceof bf) == 0) {
            // label LABEL_247:
            // label LABEL_248:
            // goto LABEL_674;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if (Long.class == 0) {
            // goto LABEL_676;
        }
        v12 = arg0[0] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_248;
        }
        if (Long.class == 0) {
            // goto LABEL_676;
        }
        if (self.longValue == 0) {
            // goto LABEL_676;
        }
        if (arg0[0] == 0) {
            // goto LABEL_673;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_676;
        }
        v15 = arg0[0].longValue();
        if (iQ.class == 0) {
            // goto LABEL_676;
        }
        if (iQ.a == 0) {
            // goto LABEL_676;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_676;
        }
        v19 = iQ.a ^ v15;
        if (((int)(NativeSupport.raw(33989, v749))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_676;
            }
            if (lookup == 0) {
                // goto LABEL_676;
            }
            v252 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_676;
            }
            // goto LABEL_676;
            if (Class.class == 0) {
                // goto LABEL_676;
            }
            v254 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_676;
            }
            v254[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_676;
            }
            v254[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_676;
            }
            v254[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_676;
            }
            v261 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_676;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_676;
            }
            if (self.findStatic == 0) {
                // goto LABEL_676;
            }
            *((v753) + 1) = v252.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_676;
            }
            // goto LABEL_676;
            if (Class.class == 0) {
                // goto LABEL_676;
            }
            v266 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_676;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_676;
            }
            v272 = GetStaticObjectField(Long.class);
            v266[0] = v272;
            v266[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_676;
            }
            v275 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_676;
            }
            if (Object.class == 0) {
                // goto LABEL_676;
            }
            v277 = new Object[3];
            v277[0] = v252;
            v277[1] = "\u00ea";
            v277[2] = v275;
            if (InternalUtil.class == 0) {
                // goto LABEL_676;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_676;
            }
            v749 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_676;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_676;
            }
            v749 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_676;
            }
            v283 = NewGlobalRef(v749);
            v749 = sub_46EF4360ED20(a1, 33989, v283);
        }
        if (Object.class == 0) {
            // goto LABEL_676;
        }
        v21 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_676;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_676;
        }
        v26 = Long.valueOf();
        v21[0] = v26;
        if (NativeSupport.hasException()) {
            // goto LABEL_676;
        }
        v27 = Long.valueOf();
        v21[1] = v27;
        if (NativeSupport.hasException()) {
            // goto LABEL_676;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_676;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_676;
        }
        v31 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_676;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_676;
        }
        if (((int)(NativeSupport.raw(33990, v749))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_676;
            }
            if (lookup == 0) {
                // goto LABEL_676;
            }
            v285 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_676;
            }
            // goto LABEL_676;
            if (Class.class == 0) {
                // goto LABEL_676;
            }
            v287 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_676;
            }
            v287[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_676;
            }
            v287[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_676;
            }
            v287[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_676;
            }
            v294 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_676;
            }
            if (iQ.class == 0) {
                // goto LABEL_676;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_676;
            }
            if (self.findStatic == 0) {
                // goto LABEL_676;
            }
            *((v753) + 1) = iQ.class;
            v753 = v285;
            *((v753) + 1) = v285.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_676;
            }
            // goto LABEL_676;
            if (Class.class == 0) {
                // goto LABEL_676;
            }
            v300 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_676;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_676;
            }
            v306 = GetStaticObjectField(Long.class);
            v300[0] = v306;
            v300[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_676;
            }
            v309 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_676;
            }
            if (Object.class == 0) {
                // goto LABEL_676;
            }
            v311 = new Object[3];
            v311[0] = v753;
            v311[1] = "T";
            v311[2] = v309;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_676;
            }
            v749 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_676;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_676;
            }
            v749 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_676;
            }
            v315 = NewGlobalRef(v749);
            v749 = sub_46EF4360ED20(a1, 33990, v315);
        }
        if (Object.class == 0) {
            // goto LABEL_676;
        }
        v33 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_676;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_676;
        }
        v38 = Long.valueOf();
        v33[0] = v38;
        if (NativeSupport.hasException()) {
            // goto LABEL_676;
        }
        v39 = Long.valueOf();
        v33[1] = v39;
        if (NativeSupport.hasException()) {
            // goto LABEL_676;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_676;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_676;
        }
        v43 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_676;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_676;
        }
        if (((int)(NativeSupport.raw(33991, v749))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_676;
            }
            if (lookup == 0) {
                // goto LABEL_676;
            }
            v317 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_676;
            }
            // goto LABEL_676;
            if (Class.class == 0) {
                // goto LABEL_676;
            }
            v319 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_676;
            }
            v319[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_676;
            }
            v319[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_676;
            }
            v319[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_676;
            }
            *((v753) + 1) = MethodType.methodType;
            v325 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_676;
            }
            // goto LABEL_676;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_676;
            }
            if (self.findStatic == 0) {
                // goto LABEL_676;
            }
            v317.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_676;
            }
            // goto LABEL_676;
            if (Class.class == 0) {
                // goto LABEL_676;
            }
            v330 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_676;
            }
            v333 = env;
            v753 = v330;
            NativeSupport.raw(a1, v330, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_676;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_676;
            }
            v753[1] = Long.TYPE;
            v753[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_676;
            }
            v341 = MethodType.class.method();
            if (NativeSupport.hasException()) {
                // goto LABEL_676;
            }
            if (Object.class == 0) {
                // goto LABEL_676;
            }
            v343 = new Object[3];
            v343[0] = v317;
            v343[1] = "\u00d8";
            v343[2] = v341;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_676;
            }
            v749 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_676;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_676;
            }
            v749 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_676;
            }
            v347 = NewGlobalRef(v749);
            v749 = sub_46EF4360ED20(a1, 33991, v347);
        }
        if (Object.class == 0) {
            // goto LABEL_676;
        }
        v45 = new Object[3];
        v45[0] = v43;
        if (Long.class == 0) {
            // goto LABEL_676;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_676;
        }
        v50 = Long.valueOf();
        v45[1] = v50;
        if (NativeSupport.hasException()) {
            // goto LABEL_676;
        }
        v51 = Long.valueOf();
        v45[2] = v51;
        if (NativeSupport.hasException()) {
            // goto LABEL_676;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_676;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_676;
        }
        v55 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_676;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_676;
        }
        if (Iterator.class == 0) {
            // goto LABEL_676;
        }
        v762 = v19 ^ 0x5DA0BBC380AB;
        v763 = v19 ^ 0x3B09AD2BB334;
        v57 = -(v19 != 0);
        if (v19 > 0) {
        }
        while (1) {
            if (self.hasNext == 0) {
                // goto LABEL_676;
            }
            if (v55 == 0) {
                // goto LABEL_673;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_676;
            }
            if (((int)((int)(v55.hasNext()))) == 0) {
                // goto LABEL_329;
            }
            if (self.next == 0) {
                // goto LABEL_676;
            }
            if ((*((v31) + 1)) == 0) {
                // goto LABEL_673;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_676;
            }
            if (iq.class == 0) {
                // goto LABEL_676;
            }
            if ((*((v31) + 1).next() instanceof iq) == 0) {
                // goto LABEL_247;
            }
            v761 = *((v31) + 1).next();
            if (arg0 == 0) {
                // goto LABEL_673;
            }
            if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
                // goto LABEL_3;
            }
            if (wX.class == 0) {
                // goto LABEL_676;
            }
            if ((arg0[2] instanceof wX) == 0) {
                // goto LABEL_247;
            }
            if (((int)(NativeSupport.raw(33992, v749))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_676;
                }
                if (lookup == 0) {
                    // goto LABEL_676;
                }
                v66 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_676;
                }
                // goto LABEL_676;
                if (Class.class == 0) {
                    // goto LABEL_676;
                }
                v68 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_676;
                }
                v68[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_676;
                }
                v68[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_676;
                }
                v68[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_676;
                }
                v75 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_676;
                }
                // goto LABEL_676;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_676;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_676;
                }
                v66.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_676;
                }
                // goto LABEL_676;
                if (Class.class == 0) {
                    // goto LABEL_676;
                }
                v80 = new Class[4];
                if (Object.class == 0) {
                    // goto LABEL_676;
                }
                v80[0] = Object.class;
                v80[1] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_676;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_676;
                }
                v80[2] = Long.TYPE;
                v80[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_676;
                }
                v90 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_676;
                }
                if (Object.class == 0) {
                    // goto LABEL_676;
                }
                v92 = new Object[3];
                v92[0] = v66;
                v92[1] = "\u00d8";
                v92[2] = v90;
                if (InternalUtil.class == 0) {
                    // goto LABEL_676;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_676;
                }
                v749 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_676;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_676;
                }
                v749 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_676;
                }
                v98 = NewGlobalRef(v749);
                v749 = sub_46EF4360ED20(a1, 33992, v98);
            }
            if (Object.class == 0) {
                // goto LABEL_676;
            }
            v100 = new Object[4];
            v100[0] = arg0[2];
            v100[1] = v761;
            if (Long.class == 0) {
                // goto LABEL_676;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_676;
            }
            v105 = Long.valueOf();
            v100[2] = v105;
            if (NativeSupport.hasException()) {
                // goto LABEL_676;
            }
            v106 = Long.valueOf();
            v100[3] = v106;
            if (NativeSupport.hasException()) {
                // goto LABEL_676;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_676;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_676;
            }
            v110 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_676;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_676;
            }
            if (self == 0) {
                v113 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_367;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // label LABEL_334:
                    v349 = NativeSupport.exceptionOccurred();
                    v351 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_594;
                    }
                    if ((NativeSupport.raw(a1, v349, Pl.class)) == 0) {
                        // goto LABEL_595;
                    }
                    // goto LABEL_345;
                }
            }
            if (iQ.class == 0) {
                // goto LABEL_342;
            }
            if (self.y == 0) {
                // goto LABEL_342;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_334;
            }
            if (Set.class == 0) {
                // goto LABEL_342;
            }
            if (self.contains == 0) {
                // goto LABEL_342;
            }
            if (self.y == 0) {
                v113 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_342:
                    v354 = NativeSupport.exceptionOccurred();
                } else {
                    // label LABEL_367:
                    v354 = NativeSupport.raw(a1);
                }
                v356 = env;
                if (Pl.class == 0) {
                    // goto LABEL_679;
                }
                if ((NativeSupport.raw(a1, v354, Pl.class)) == 0) {
                    // goto LABEL_595;
                }
                // label LABEL_345:
                if (((int)(NativeSupport.raw(33993, v749))) != 0) {
                    // goto LABEL_346;
                }
                // label LABEL_362:
                v373 = NativeSupport.exceptionOccurred();
                // label LABEL_476:
                v356 = env;
                if (Pl.class == 0) {
                    // goto LABEL_679;
                }
                if ((NativeSupport.raw(a1, v373, Pl.class)) == 0) {
                    // goto LABEL_595;
                }
                // goto LABEL_479;
                v358 = env;
                if (Class.class == 0) {
                    // goto LABEL_475;
                }
                v472 = NativeSupport.raw(a1, 3, Class.class, 0);
                v358 = env;
                // label LABEL_475:
                v373 = NativeSupport.raw(a1);
                // goto LABEL_476;
                NativeSupport.raw(a1, v472, 2, v475);
                if (methodType == 0) {
                    // goto LABEL_362;
                }
                v479 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_362;
                }
                // goto LABEL_362;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_362;
                }
                v481 = env;
                if (self.findStatic == 0) {
                    v373 = NativeSupport.raw(a1);
                    // goto LABEL_476;
                }
                v739 = NativeSupport.raw(a1, aBxes);
                v372.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_362;
                }
                if (Pl.class == 0) {
                    // goto LABEL_598;
                }
                v487 = env;
                v488 = NativeSupport.raw(a1, 3, Class.class, 0, v739, v479, MethodHandles.Lookup.class);
                v487 = env;
                NativeSupport.raw(a1, v488, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_474;
                }
                v493 = env;
                if (Long.TYPE == 0) {
                    v506 = NativeSupport.raw(a1);
                    // goto LABEL_644;
                }
                v495 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v488[1] = v495;
                v488[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_474;
                }
                v498 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_474;
                }
                v487 = env;
                v500 = NativeSupport.raw(a1, 3, Object.class, 0, v488);
                v500[0] = v372;
                v500[1] = "\u00ea";
                v500[2] = v498;
                v749 = InternalUtil.invokeMethodHandle();
                v749 = InternalUtil.spreadOf();
                v671 = NewGlobalRef(v749);
                v749 = sub_46EF4360ED20(a1, 33993, v671);
                // label LABEL_346:
                v358 = env;
                v359 = NativeSupport.raw(a1, 3, Object.class, 0, v100);
                v359[0] = v373;
                v365 = Long.valueOf();
                v359[1] = v365;
                v366 = Long.valueOf();
                v359[2] = v366;
                v370 = InternalUtil.invokeSpread();
                if (v370 != 0) {
                    Throw();
                } else {
                    v617 = env;
                    if (NullPointerException.class == 0) {
                        v373 = NativeSupport.raw(a1);
                        // goto LABEL_476;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_362;
                // goto LABEL_475;
                // label LABEL_474:
                v506 = NativeSupport.exceptionOccurred();
                // label LABEL_644:
                if ((v506 instanceof Pl) == 0) {
                    // goto LABEL_718;
                }
                // label LABEL_479:
                if (((int)(NativeSupport.raw(33994, v749))) != 0) {
                    // goto LABEL_480;
                }
                // label LABEL_496:
                v524 = NativeSupport.exceptionOccurred();
                // label LABEL_534:
                v356 = env;
                if (Pl.class == 0) {
                    // goto LABEL_679;
                }
                if ((NativeSupport.raw(a1, v524, Pl.class)) == 0) {
                    // goto LABEL_595;
                }
                // goto LABEL_537;
                v509 = env;
                if (Class.class == 0) {
                    // goto LABEL_533;
                }
                v528 = NativeSupport.raw(a1, 3, Class.class, 0);
                v509 = env;
                // label LABEL_533:
                v524 = NativeSupport.raw(a1);
                // goto LABEL_534;
                NativeSupport.raw(a1, v528, 2, v531);
                if (methodType == 0) {
                    // goto LABEL_496;
                }
                v535 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_496;
                }
                // goto LABEL_496;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_496;
                }
                v537 = env;
                if (self.findStatic == 0) {
                    v524 = NativeSupport.raw(a1);
                    // goto LABEL_534;
                }
                v741 = NativeSupport.raw(a1, aBxes);
                v523.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_496;
                }
                if (Pl.class == 0) {
                    // goto LABEL_598;
                }
                v543 = env;
                v544 = NativeSupport.raw(a1, 3, Class.class, 0, v741, v535, MethodHandles.Lookup.class);
                v543 = env;
                NativeSupport.raw(a1, v544, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_532;
                }
                v549 = env;
                if (Long.TYPE == 0) {
                    v562 = NativeSupport.raw(a1);
                    // goto LABEL_652;
                }
                v551 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v544[1] = v551;
                v544[2] = Long.TYPE;
                // label LABEL_532:
                // label LABEL_652:
                if ((v562 instanceof Pl) == 0) {
                    // goto LABEL_718;
                }
                // label LABEL_537:
                if (((int)(NativeSupport.raw(33995, v749))) != 0) {
                    // goto LABEL_538;
                }
                // label LABEL_657:
                v615 = NativeSupport.exceptionOccurred();
                // goto LABEL_658;
                v154 = env;
                if (Class.class == 0) {
                    // goto LABEL_579;
                }
                v580 = NativeSupport.raw(a1, 3, Class.class, 0);
                v154 = env;
                // label LABEL_579:
                v615 = NativeSupport.raw(a1);
                // label LABEL_658:
                v356 = env;
                if (Pl.class == 0) {
                    // goto LABEL_679;
                }
                if ((NativeSupport.raw(a1, v615, Pl.class)) == 0) {
                    // goto LABEL_595;
                }
                // label LABEL_660:
                // label LABEL_661:
                if (((int)(NativeSupport.raw(33998, v749))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_676;
                    }
                    if (lookup == 0) {
                        // goto LABEL_676;
                    }
                    v693 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_676;
                    }
                    // goto LABEL_676;
                    if (Class.class == 0) {
                        // goto LABEL_676;
                    }
                    v695 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_676;
                    }
                    v695[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_676;
                    }
                    v695[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_676;
                    }
                    v695[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_676;
                    }
                    v702 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_676;
                    }
                    // goto LABEL_676;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_676;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_676;
                    }
                    v693.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_676;
                    }
                    // goto LABEL_676;
                    if (Class.class == 0) {
                        // goto LABEL_676;
                    }
                    v707 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_676;
                    }
                    v707[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_676;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_676;
                    }
                    v707[1] = Long.TYPE;
                    v707[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_676;
                    }
                    v716 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_676;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_676;
                    }
                    v718 = new Object[3];
                    v718[0] = v693;
                    v718[1] = "\u00ea";
                    v718[2] = v716;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_676;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_676;
                    }
                    v749 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_676;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_676;
                    }
                    v749 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_676;
                    }
                    v411 = NewGlobalRef(v749);
                    // label LABEL_709:
                    v749 = sub_46EF4360ED20(a1, 33998, v411);
                }
                // goto LABEL_662;
                NativeSupport.raw(a1, v580, 2, v583);
                if (methodType == 0) {
                    // goto LABEL_657;
                }
                v587 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_657;
                }
                // goto LABEL_657;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_657;
                }
                v589 = env;
                if (self.findStatic == 0) {
                    v615 = NativeSupport.raw(a1);
                    // goto LABEL_658;
                }
                v743 = NativeSupport.raw(a1, aBxes);
                v578.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_657;
                }
                if (Pl.class == 0) {
                    // goto LABEL_598;
                }
                v595 = env;
                v596 = NativeSupport.raw(a1, 3, Class.class, 0, v743, v587, MethodHandles.Lookup.class);
                v595 = env;
                NativeSupport.raw(a1, v596, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_578;
                }
                v601 = env;
                if (Long.TYPE == 0) {
                    v614 = NativeSupport.raw(a1);
                    // goto LABEL_712;
                }
                v603 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v596[1] = v603;
                v596[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_578;
                }
                v606 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_578;
                }
                v595 = env;
                v608 = NativeSupport.raw(a1, 3, Object.class, 0, v596);
                v608[0] = v578;
                v608[1] = "\u00ea";
                v608[2] = v606;
                v749 = InternalUtil.invokeMethodHandle();
                v749 = InternalUtil.spreadOf();
                v725 = NewGlobalRef(v749);
                v749 = sub_46EF4360ED20(a1, 33995, v725);
                // label LABEL_538:
                v154 = env;
                v565 = NativeSupport.raw(a1, 3, Object.class, 0);
                v565[0] = v615;
                v571 = Long.valueOf();
                v565[1] = v571;
                v572 = Long.valueOf();
                v565[2] = v572;
                v576 = InternalUtil.invokeSpread();
                if (v576 != 0) {
                    Throw();
                } else {
                    v677 = env;
                    if (NullPointerException.class == 0) {
                        v615 = NativeSupport.raw(a1);
                        // goto LABEL_658;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_657;
                // goto LABEL_579;
                // label LABEL_578:
                v614 = NativeSupport.exceptionOccurred();
                // label LABEL_712:
                if ((v614 instanceof Pl) == 0) {
                    // goto LABEL_718;
                }
                // goto LABEL_661;
                v614 = NativeSupport.raw(a1);
                // goto LABEL_712;
                v543 = env;
                v556 = NativeSupport.raw(a1, 3, Object.class, 0, v544);
                v556[0] = v523;
                v556[1] = "\u00ea";
                v556[2] = v554;
                v749 = InternalUtil.invokeMethodHandle();
                v749 = InternalUtil.spreadOf();
                v675 = NewGlobalRef(v749);
                v749 = sub_46EF4360ED20(a1, 33994, v675);
                // label LABEL_480:
                v509 = env;
                v510 = NativeSupport.raw(a1, 3, Object.class, 0);
                v510[0] = v614;
                v516 = Long.valueOf();
                v510[1] = v516;
                v517 = Long.valueOf();
                v510[2] = v517;
                v521 = InternalUtil.invokeSpread();
                if (v521 != 0) {
                    Throw();
                } else {
                    v673 = env;
                    if (NullPointerException.class == 0) {
                        v524 = NativeSupport.raw(a1);
                        // goto LABEL_534;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_496;
                // goto LABEL_533;
                // goto LABEL_532;
                v562 = NativeSupport.raw(a1);
                // goto LABEL_652;
                v506 = NativeSupport.raw(a1);
                // goto LABEL_644;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_334;
            }
            if (v19 >= 0) {
                if (((long)v31) != 0) {
                    // goto LABEL_330;
                }
                // label LABEL_115:
                if (((int)(v521.contains(0x5B1433067433BB28))) == 0) {
                    // goto LABEL_241;
                }
                if (v19 <= 0) {
                    // goto LABEL_206;
                }
                if (((int)(NativeSupport.raw(33996, v749))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_333;
                    }
                    if (lookup == 0) {
                        // goto LABEL_333;
                    }
                    v117 = Object.lookup();
                    // goto LABEL_333;
                    v119 = env;
                    if (Class.class == 0) {
                        // goto LABEL_363;
                    }
                    v120 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v119 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_363;
                    }
                    NativeSupport.raw(a1, v120, 0, MethodHandles.Lookup.class);
                    v119 = env;
                    if (String.class == 0) {
                        // goto LABEL_363;
                    }
                    NativeSupport.raw(a1, v120, 1, String.class);
                    v119 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_363;
                    }
                    NativeSupport.raw(a1, v120, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_333;
                    }
                    v127 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_333;
                    }
                    // goto LABEL_333;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_333;
                    }
                    v129 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_506;
                    }
                    v730 = NativeSupport.raw(a1, aBxes);
                    v759 = v117.findStatic();
                    // goto LABEL_333;
                    v119 = env;
                    if (Class.class == 0) {
                        // goto LABEL_363;
                    }
                    v133 = NativeSupport.raw(a1, 4, Class.class, 0, v730, v127, MethodHandles.Lookup.class);
                    v119 = env;
                    if (Object.class == 0) {
                        // goto LABEL_363;
                    }
                    NativeSupport.raw(a1, v133, 0, Object.class);
                    v133[1] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_333;
                    }
                    v139 = env;
                    if (Long.TYPE == 0) {
                        // label LABEL_505:
                        v348 = NativeSupport.raw(a1);
                        // goto LABEL_364;
                    }
                    v141 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v133[2] = v141;
                    v133[3] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_333;
                    }
                    v144 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_333;
                    }
                    v119 = env;
                    if (Object.class == 0) {
                        // goto LABEL_363;
                    }
                    v146 = NativeSupport.raw(a1, 3, Object.class, 0, v133);
                    v146[0] = v117;
                    v146[1] = "\u00d8";
                    v146[2] = v144;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_333;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_333;
                    }
                    v749 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_333;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_333;
                    }
                    v749 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_333;
                    }
                    v152 = NewGlobalRef(v749);
                    v749 = sub_46EF4360ED20(a1, 33996, v152);
                }
                v154 = env;
                if (Object.class == 0) {
                    // goto LABEL_579;
                }
                v155 = NativeSupport.raw(a1, 4, Object.class, 0);
                v155[0] = arg0[1];
                v155[1] = v110;
                if (Long.class == 0) {
                    // goto LABEL_657;
                }
                if (Long.class == 0) {
                    // goto LABEL_657;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_657;
                }
                v161 = Long.valueOf();
                v155[2] = v161;
                if (NativeSupport.hasException()) {
                    // goto LABEL_333;
                }
                v162 = Long.valueOf();
                v155[3] = v162;
                if (NativeSupport.hasException()) {
                    // goto LABEL_333;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_657;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_657;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_657;
                }
                v166 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_333;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_333;
                }
                if (((int)(NativeSupport.raw(33997, v749))) != 0) {
                    // label LABEL_187:
                    v154 = env;
                    if (Object.class == 0) {
                        // goto LABEL_579;
                    }
                    v204 = NativeSupport.raw(a1, 3, Object.class, 0, v155);
                    v204[0] = v166;
                    if (Long.class == 0) {
                        // goto LABEL_657;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_657;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_657;
                    }
                    v210 = Long.valueOf();
                    v204[1] = v210;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_333;
                    }
                    v211 = Long.valueOf();
                    v204[2] = v211;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_333;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_657;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_657;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_657;
                    }
                    v215 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_333;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_657;
                    }
                    if (self.booleanValue == 0) {
                        // goto LABEL_657;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_333;
                    }
                    // goto LABEL_202;
                }
                if (Object.class == 0) {
                    // goto LABEL_333;
                }
                if (lookup == 0) {
                    // goto LABEL_333;
                }
                v168 = Object.lookup();
                // goto LABEL_333;
                v119 = env;
                if (Class.class == 0) {
                    // goto LABEL_363;
                }
                v170 = NativeSupport.raw(a1, 3, Class.class, 0);
                v119 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_363;
                }
                NativeSupport.raw(a1, v170, 0, MethodHandles.Lookup.class);
                v119 = env;
                if (String.class == 0) {
                    // goto LABEL_363;
                }
                NativeSupport.raw(a1, v170, 1, String.class);
                v119 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_363;
                }
                NativeSupport.raw(a1, v170, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_333;
                }
                v177 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_333;
                }
                // goto LABEL_333;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_333;
                }
                v129 = env;
                NativeSupport.raw(a1, aBxes);
                v759 = v168.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_333;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_333;
                }
                v139 = env;
                if (Boolean.TYPE == 0) {
                    // goto LABEL_505;
                }
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v119 = env;
                // label LABEL_363:
                v348 = NativeSupport.raw(a1);
                // goto LABEL_364;
                NativeSupport.raw(a1, v185, 0, v186);
                if (Long.class == 0) {
                    // goto LABEL_333;
                }
                v139 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_505;
                }
                v191 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v185[1] = v191;
                v185[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_333;
                }
                v194 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_333;
                }
                v119 = env;
                if (Object.class == 0) {
                    // goto LABEL_363;
                }
                v196 = NativeSupport.raw(a1, 3, Object.class, 0, v185, v177);
                v196[0] = v168;
                v196[1] = "\u00ea";
                v196[2] = v194;
                // label LABEL_333:
                v348 = NativeSupport.exceptionOccurred();
                // goto LABEL_364;
                v202 = NewGlobalRef(v749);
                v749 = sub_46EF4360ED20(a1, 33997, v202);
                // goto LABEL_187;
                // label LABEL_506:
                v348 = NativeSupport.raw(a1);
                // label LABEL_364:
                v351 = env;
                if (Pl.class == 0) {
                    // goto LABEL_594;
                }
                if ((NativeSupport.raw(a1, v348, Pl.class)) == 0) {
                    // goto LABEL_595;
                }
                // goto LABEL_660;
            }
            if (((long)v31) == 0) {
                // goto LABEL_115;
            }
            // label LABEL_202:
            if (((int)((int)(v215.booleanValue()))) != 0) {
                // goto LABEL_241;
            }
            if ((v19 <= 0) || (((long)v31) != 0)) {
                // goto LABEL_223;
            }
            // label LABEL_206:
            if (Object.class == 0) {
                // goto LABEL_370;
            }
            // goto LABEL_370;
            v751 = 2;
            if (arg0[1] == 0) {
                break;
            }
            arg0[1][0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_337;
            }
            if (arg0[1] == 0) {
                break;
            }
            arg0[1][0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_337;
            }
            if (Long.class == 0) {
                // goto LABEL_370;
            }
            if (Long.class == 0) {
                // goto LABEL_370;
            }
            v225 = env;
            if (Long.valueOf == 0) {
                // goto LABEL_402;
            }
            if ((NativeSupport.hasException()) || (, v226 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2), , , v763[0] = /*value unresolved*/ null, NativeSupport.hasException())) {
                // label LABEL_337:
                v351 = env;
                if ((NativeSupport.raw(a1, v349, Pl.class)) != 0) {
                    // goto LABEL_373;
                }
                // goto LABEL_595;
                // goto LABEL_594;
            }
            if (iQ.class == 0) {
                // goto LABEL_370;
            }
            if (iQ.class == 0) {
                // goto LABEL_370;
            }
            v225 = env;
            if (iQ.g == 0) {
                // label LABEL_402:
                v377 = NativeSupport.raw(a1);
                // goto LABEL_371;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_337;
            }
            if (((int)(NativeSupport.raw(a1, iQ.class, iQ.g, stack))) == 0) {
                // label LABEL_241:
                if (((long)v31) == 0) {
                    // goto LABEL_242;
                }
                // label LABEL_329:
                // label LABEL_330:
                if (0 == 0) {
                    return false;
                }
                // label LABEL_331:
                PopLocalFrame(0);
                return false;
            }
            // label LABEL_223:
            if (Object.class == 0) {
                v349 = NativeSupport.exceptionOccurred();
                v356 = env;
                if (Pl.class == 0) {
                    // goto LABEL_679;
                }
                if ((NativeSupport.raw(a1, v349, Pl.class)) == 0) {
                    // goto LABEL_595;
                }
                // label LABEL_408:
                if (((int)(NativeSupport.raw(34002, v749))) != 0) {
                    // label LABEL_409:
                    v419 = env;
                    v420 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v420[0] = v349;
                    if (Long.class == 0) {
                        // goto LABEL_590;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_590;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_590;
                    }
                    v426 = Long.valueOf();
                    v420[1] = v426;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_590;
                    }
                    v427 = Long.valueOf();
                    v420[2] = v427;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_590;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_590;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_590;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_590;
                    }
                    v431 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_590;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_590;
                    }
                    if (v431 != 0) {
                        Throw();
                        // label LABEL_590:
                        v620 = NativeSupport.exceptionOccurred();
                        // goto LABEL_591;
                    }
                    v619 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_590;
                    v620 = NativeSupport.raw(a1);
                    // label LABEL_591:
                    v351 = env;
                    if ((NativeSupport.raw(a1, v620, Pl.class)) != 0) {
                        // goto LABEL_593;
                    }
                    // goto LABEL_595;
                    // label LABEL_594:
                    NativeSupport.raw(a1);
                    // goto LABEL_595;
                    v349 = NativeSupport.raw(a1);
                    v356 = env;
                    if ((NativeSupport.raw(a1, v349, Pl.class)) != 0) {
                        // label LABEL_593:
                        // label LABEL_602:
                        if (((int)(NativeSupport.raw(34003, v749))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_676;
                            }
                            if (lookup == 0) {
                                // goto LABEL_676;
                            }
                            v637 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_676;
                            }
                            // goto LABEL_676;
                            if (Class.class == 0) {
                                // goto LABEL_676;
                            }
                            v639 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_676;
                            }
                            v639[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_676;
                            }
                            v639[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_676;
                            }
                            v639[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_676;
                            }
                            v646 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_676;
                            }
                            // goto LABEL_676;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_676;
                            }
                            if (self.findStatic == 0) {
                                // goto LABEL_676;
                            }
                            v637.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_676;
                            }
                            // goto LABEL_676;
                            if (Class.class == 0) {
                                // goto LABEL_676;
                            }
                            v651 = new Class[3];
                            if (Object.class == 0) {
                                // goto LABEL_676;
                            }
                            v651[0] = Object.class;
                            if (Long.class == 0) {
                                // goto LABEL_676;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_676;
                            }
                            v651[1] = Long.TYPE;
                            v651[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_676;
                            }
                            v660 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_676;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_676;
                            }
                            v662 = new Object[3];
                            v662[0] = v637;
                            v662[1] = "\u00ea";
                            v662[2] = v660;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_676;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_676;
                            }
                            v749 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_676;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_676;
                            }
                            v749 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_676;
                            }
                            v668 = NewGlobalRef(v749);
                            v749 = sub_46EF4360ED20(a1, 34003, v668);
                        }
                        if (Object.class == 0) {
                            // goto LABEL_676;
                        }
                        v625 = new Object[3];
                        v625[0] = v349;
                        if (Long.class == 0) {
                            // goto LABEL_676;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_676;
                        }
                        v630 = Long.valueOf();
                        v625[1] = v630;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_676;
                        }
                        v631 = Long.valueOf();
                        v625[2] = v631;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_676;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_676;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_676;
                        }
                        v635 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_676;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_676;
                        }
                        // goto LABEL_671;
                    }
                    // label LABEL_595:
                    Throw(v349);
                    // goto LABEL_676;
                    // label LABEL_679:
                    NativeSupport.raw(a1);
                    // goto LABEL_595;
                }
                if (Object.class == 0) {
                    // goto LABEL_590;
                }
                if (lookup == 0) {
                    // goto LABEL_590;
                }
                v433 = Object.lookup();
                // goto LABEL_590;
                v435 = env;
                v436 = NativeSupport.raw(a1, 3, Class.class, 0);
                v435 = env;
                NativeSupport.raw(a1, v436, 0, MethodHandles.Lookup.class);
                v435 = env;
                NativeSupport.raw(a1, v436, 1, String.class);
                v435 = env;
                NativeSupport.raw(a1, v436, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_590;
                }
                v443 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_590;
                }
                // goto LABEL_590;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_590;
                }
                v445 = env;
                if (self.findStatic == 0) {
                    v620 = NativeSupport.raw(a1);
                    // goto LABEL_591;
                }
                v737 = NativeSupport.raw(a1, aBxes);
                v433.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_590;
                }
                v451 = env;
                v452 = NativeSupport.raw(a1, 3, Class.class, 0, v737, v443, MethodHandles.Lookup.class);
                v451 = env;
                NativeSupport.raw(a1, v452, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_449;
                }
                v457 = env;
                if (Long.TYPE == 0) {
                    v470 = NativeSupport.raw(a1);
                    // label LABEL_600:
                    if ((v470 instanceof Pl) != 0) {
                        // goto LABEL_602;
                    }
                    // label LABEL_718:
                    Throw(v470);
                    // goto LABEL_676;
                }
                v459 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v452[1] = v459;
                v452[2] = Long.TYPE;
                // label LABEL_449:
                // goto LABEL_600;
                v451 = env;
                v464 = NativeSupport.raw(a1, 3, Object.class, 0, v452);
                v464[0] = v433;
                v464[1] = "\u00ea";
                v464[2] = v462;
                v749 = InternalUtil.invokeMethodHandle();
                v749 = InternalUtil.spreadOf();
                v669 = NewGlobalRef(v749);
                v749 = sub_46EF4360ED20(a1, 34002, v669);
                // goto LABEL_409;
                // goto LABEL_449;
                v470 = NativeSupport.raw(a1);
                // goto LABEL_600;
                // label LABEL_598:
                v349 = NativeSupport.exceptionOccurred();
                // goto LABEL_595;
                v620 = NativeSupport.raw(a1);
                // goto LABEL_591;
            }
            // goto LABEL_405;
            v751 = 2;
            if (v19 == 0) {
                // goto LABEL_403;
            }
            v19[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_405;
            }
            if (0x5B1433067433BB28 == 0) {
                // label LABEL_403:
                v415 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_405:
                    v416 = NativeSupport.exceptionOccurred();
                } else {
                    v416 = NativeSupport.raw(a1);
                }
                // goto LABEL_406;
            }
            0x5B1433067433BB28[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_405;
            }
            if (Long.class == 0) {
                // goto LABEL_405;
            }
            if (Long.class == 0) {
                // goto LABEL_405;
            }
            v238 = env;
            if (Long.valueOf == 0) {
                // goto LABEL_497;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_405;
            }
            v239 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
            v470[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_405;
            }
            if (iQ.class == 0) {
                // goto LABEL_405;
            }
            if (iQ.class == 0) {
                // goto LABEL_405;
            }
            v238 = env;
            if (iQ.M == 0) {
                // label LABEL_497:
                v416 = NativeSupport.raw(a1);
                // label LABEL_406:
                v351 = env;
                if (Pl.class == 0) {
                    // goto LABEL_594;
                }
                if ((NativeSupport.raw(a1, v416, Pl.class)) == 0) {
                    // goto LABEL_595;
                }
                // goto LABEL_408;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_405;
            }
            if (((long)v31) != 0) {
                // goto LABEL_330;
            }
            if (((int)(NativeSupport.raw(a1, iQ.class, iQ.M, stack))) > 0) {
                if (0 == 0) {
                    return false;
                }
                // goto LABEL_331;
            }
            // label LABEL_242:
            if (0 >= 0xFF) {
                v767 = *((v31) + 1);
            } else {
                v243 = 0 + 1;
                v244 = *((v31) + 1);
            }
            v56 = __PAIR128__(v244, 0);
            if (Iterator.class == 0) {
                // goto LABEL_676;
            }
        }
        v376 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_370:
            v377 = NativeSupport.exceptionOccurred();
        } else {
            v377 = NativeSupport.raw(a1);
        }
        // label LABEL_371:
        v356 = env;
        if (Pl.class == 0) {
            // goto LABEL_679;
        }
        if ((NativeSupport.raw(a1, v377, Pl.class)) == 0) {
            // goto LABEL_595;
        }
        // label LABEL_373:
        if (((int)(NativeSupport.raw(34001, v749))) != 0) {
            // label LABEL_662:
            if (Object.class == 0) {
                // goto LABEL_676;
            }
            v680 = new Object[3];
            v680[0] = v377;
            if (Long.class == 0) {
                // goto LABEL_676;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_676;
            }
            v685 = Long.valueOf();
            v680[1] = v685;
            if (NativeSupport.hasException()) {
                // goto LABEL_676;
            }
            v686 = Long.valueOf();
            v680[2] = v686;
            if (NativeSupport.hasException()) {
                // goto LABEL_676;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_676;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_676;
            }
            v690 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_676;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_676;
            }
            // label LABEL_671:
            if (v690 != 0) {
                Throw();
                // goto LABEL_676;
            }
            // goto LABEL_673;
        }
        v380 = Object.lookup();
        v382 = new Class[3];
        v382[0] = MethodHandles.Lookup.class;
        v382[1] = String.class;
        v382[2] = MethodType.class;
        v389 = MethodType.methodType();
        v380.findStatic();
        v394 = new Class[3];
        v394[0] = Object.class;
        v394[1] = Long.TYPE;
        v394[2] = Long.TYPE;
        v403 = MethodType.methodType();
        v405 = new Object[3];
        v405[0] = v380;
        v405[1] = "\u00ea";
        v405[2] = v403;
        v749 = InternalUtil.invokeMethodHandle();
        v749 = InternalUtil.spreadOf();
        v411 = NewGlobalRef(v749);
        // goto LABEL_709;
        // label LABEL_676:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    static boolean S(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef3b40d090  (([Ljava/lang/Object;)Z)
    // lift confidence: low
     boolean L(Object[] arg0) {
            byte v13;
            long v16;
            long v20;
            long v22;
            long v27;
            long v28;
            long v32;
            int v36;
            long v39;
            int v41;
            long v46;
            long v55;
            long v56;
            long v65;
            long v67;
            long v70;
            long v76;
            long v79;
            long v85;
            long v88;
            long v90;
            long v96;
            long v99;
            long v100;
            long v101;
            long v103;
            long v105;
            long v106;
            long v112;
            long v113;
            long v117;
            long v119;
            long v120;
            long v122;
            long v129;
            long v131;
            long v136;
            long v137;
            long v143;
            long v145;
            long v148;
            long v149;
            long v152;
            long v157;
            long v158;
            long v162;
            long v165;
            long v167;
            long v174;
            long v179;
            long v188;
            long v190;
            long v196;
            long v198;
            long v200;
            long v206;
            long v210;
            long v213;
            Object[] v214 = new Object[5];
            long v215;
            long v216;
            long v218;

        if (arg0 == 0) {
            // label LABEL_171:
            // label LABEL_172:
            // goto LABEL_174;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_172;
        }
        if (bf.class == 0) {
            // goto LABEL_174;
        }
        if ((arg0[0] instanceof bf) == 0) {
            // label LABEL_74:
            // label LABEL_75:
            // goto LABEL_172;
        }
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        if (Long.class == 0) {
            // goto LABEL_174;
        }
        v13 = arg0[1] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_75;
        }
        if (Long.class == 0) {
            // goto LABEL_174;
        }
        if (self.longValue == 0) {
            // goto LABEL_174;
        }
        if (arg0[1] == 0) {
            // goto LABEL_171;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_174;
        }
        v16 = arg0[1].longValue();
        if (iQ.class == 0) {
            // goto LABEL_174;
        }
        if (iQ.a == 0) {
            // goto LABEL_174;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_174;
        }
        v20 = iQ.a ^ v16;
        if (((int)(NativeSupport.raw(34004, v216))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_174;
            }
            if (lookup == 0) {
                // goto LABEL_174;
            }
            v65 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_174;
            }
            // goto LABEL_174;
            if (Class.class == 0) {
                // goto LABEL_174;
            }
            v67 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_174;
            }
            v70 = env;
            NativeSupport.raw(a1, v67, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_174;
            }
            v67[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_174;
            }
            v67[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_174;
            }
            v76 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_174;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_174;
            }
            if (self.findStatic == 0) {
                // goto LABEL_174;
            }
            v213 = v65.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_174;
            }
            // goto LABEL_174;
            if (Class.class == 0) {
                // goto LABEL_174;
            }
            v79 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_174;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_174;
            }
            v85 = GetStaticObjectField(Long.class);
            v79[0] = v85;
            v79[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_174;
            }
            v88 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_174;
            }
            if (Object.class == 0) {
                // goto LABEL_174;
            }
            v90 = new Object[3];
            v90[0] = v65;
            v90[1] = "\u00ea";
            v90[2] = v88;
            if (InternalUtil.class == 0) {
                // goto LABEL_174;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_174;
            }
            v216 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_174;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_174;
            }
            v216 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_174;
            }
            v96 = NewGlobalRef(v216);
            v216 = sub_46EF4360ED20(a1, 34004, v96);
        }
        if (Object.class == 0) {
            // goto LABEL_174;
        }
        v22 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_174;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_174;
        }
        v27 = Long.valueOf();
        v22[0] = v27;
        if (NativeSupport.hasException()) {
            // goto LABEL_174;
        }
        v28 = Long.valueOf();
        v22[1] = v28;
        if (NativeSupport.hasException()) {
            // goto LABEL_174;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_174;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_174;
        }
        v32 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_174;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_174;
        }
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_174;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_174;
            }
        }
        if (iQ.class == 0) {
            // goto LABEL_174;
        }
        if (self.y == 0) {
            // goto LABEL_174;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_174;
        }
        if (Set.class == 0) {
            // goto LABEL_174;
        }
        if (self.iterator == 0) {
            // goto LABEL_174;
        }
        if (self.y == 0) {
            // goto LABEL_171;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_174;
        }
        if (Iterator.class == 0) {
            // goto LABEL_174;
        }
        v218 = v20 ^ 0x6463C6C6D1A2;
        if (v20 >= 0) {
            v36 = -(v20 != 0);
        }
        v39 = *((v32) + 1);
        while (1) {
            if (self.hasNext == 0) {
                // goto LABEL_174;
            }
            if ((self.y.iterator()) == 0) {
                // goto LABEL_171;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_174;
            }
            if (((int)((int)(self.y.iterator().hasNext()))) == 0) {
                // goto LABEL_133;
            }
            if (self.next == 0) {
                // goto LABEL_174;
            }
            if (v39 == 0) {
                // goto LABEL_171;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_174;
            }
            if (wX.class == 0) {
                // goto LABEL_174;
            }
            if ((v39.next() instanceof wX) == 0) {
                // goto LABEL_74;
            }
            v46 = v39.next();
            if (Object.class == 0) {
                // goto LABEL_108;
            }
            // goto LABEL_108;
            v215 = 2;
            if (v46 == 0) {
                break;
            }
            v46[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_108;
            }
            if (arg0[0] == 0) {
                break;
            }
            arg0[0][0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_108;
            }
            if (Long.class == 0) {
                // goto LABEL_108;
            }
            if (Long.class == 0) {
                // goto LABEL_108;
            }
            v55 = env;
            if (Long.valueOf == 0) {
                // goto LABEL_129;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_108;
            }
            v56 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
            v218[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_108;
            }
            if (iQ.class == 0) {
                // goto LABEL_108;
            }
            if (iQ.class == 0) {
                // goto LABEL_108;
            }
            v55 = env;
            if (iQ.g == 0) {
                // label LABEL_129:
                v100 = NativeSupport.raw(a1);
                // goto LABEL_109;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_108;
            }
            if (v20 < 0) {
                if (((long)v32) == 0) {
                    if (((int)(NativeSupport.raw(a1, iQ.class, iQ.g, stack))) == 0) {
                        // goto LABEL_69;
                    }
                    // label LABEL_132:
                }
                // label LABEL_133:
                if (0 != 0) {
                    PopLocalFrame(0);
                }
                return false;
            }
            if (((long)v32) != 0) {
                // goto LABEL_133;
            }
            if (((int)1) != 0) {
                // goto LABEL_132;
            }
            // label LABEL_69:
            if (0 >= 0xFF) {
            } else {
                ++v41;
            }
            v32 = 0;
            if (Iterator.class == 0) {
                // goto LABEL_174;
            }
        }
        v99 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_108:
            v100 = NativeSupport.exceptionOccurred();
        } else {
            v100 = NativeSupport.raw(a1);
        }
        // label LABEL_109:
        v103 = env;
        if (Pl.class == 0) {
            // goto LABEL_177;
        }
        if ((NativeSupport.raw(a1, v100, Pl.class)) == 0) {
            // goto LABEL_178;
        }
        if (((int)(NativeSupport.raw(34005, v216))) != 0) {
            // goto LABEL_112;
        }
        if (Object.class == 0) {
            // goto LABEL_128;
        }
        if (lookup == 0) {
            // goto LABEL_128;
        }
        v119 = Object.lookup();
        // goto LABEL_128;
        v105 = env;
        if (Class.class == 0) {
            // goto LABEL_155;
        }
        v122 = NativeSupport.raw(a1, 3, Class.class, 0);
        v105 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_155;
        }
        NativeSupport.raw(a1, v122, 0, MethodHandles.Lookup.class);
        v105 = env;
        if (String.class == 0) {
            // goto LABEL_155;
        }
        NativeSupport.raw(a1, v122, 1, String.class);
        v105 = env;
        if (MethodType.class == 0) {
            // goto LABEL_155;
        }
        NativeSupport.raw(a1, v122, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_128;
        }
        v129 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_128;
        }
        // goto LABEL_128;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_128;
        }
        v131 = env;
        if (self.findStatic == 0) {
            v120 = NativeSupport.raw(a1);
            // goto LABEL_156;
        }
        v210 = NativeSupport.raw(a1, aBxes);
        v119.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_128;
        }
        if (Pl.class == 0) {
            v101 = NativeSupport.exceptionOccurred();
            // goto LABEL_178;
        }
        v136 = env;
        if (Class.class == 0) {
            // goto LABEL_220;
        }
        v137 = NativeSupport.raw(a1, 3, Class.class, 0, v210, v129, MethodHandles.Lookup.class);
        v136 = env;
        if (Object.class == 0) {
            // goto LABEL_220;
        }
        NativeSupport.raw(a1, v137, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_154;
        }
        v143 = env;
        if (Long.TYPE != 0) {
            v145 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v137[1] = v145;
            v137[2] = Long.TYPE;
            // label LABEL_154:
            v149 = NativeSupport.exceptionOccurred();
            // goto LABEL_221;
            v136 = env;
            v200 = NativeSupport.raw(a1, 3, Object.class, 0, v137);
            v200[0] = v119;
            v200[1] = "\u00ea";
            v200[2] = v148;
            if (InternalUtil.class == 0) {
                // goto LABEL_154;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_154;
            }
            v216 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_154;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_154;
            }
            v216 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_154;
            }
            v206 = NewGlobalRef(v216);
            v216 = sub_46EF4360ED20(a1, 34005, v206);
            // label LABEL_112:
            v105 = env;
            v106 = NativeSupport.raw(a1, 3, Object.class, 0);
            v106[0] = v100;
            v112 = Long.valueOf();
            v106[1] = v112;
            v113 = Long.valueOf();
            v106[2] = v113;
            v117 = InternalUtil.invokeSpread();
            if (v117 != 0) {
                Throw();
                // goto LABEL_128;
            }
            v198 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_128;
            v120 = NativeSupport.raw(a1);
            // label LABEL_156:
            v103 = env;
            if ((NativeSupport.raw(a1, v120, Pl.class)) != 0) {
                // goto LABEL_159;
            }
            // label LABEL_178:
            Throw(v120);
            // goto LABEL_174;
            // label LABEL_177:
            NativeSupport.raw(a1);
            // goto LABEL_178;
            // label LABEL_128:
            v120 = NativeSupport.exceptionOccurred();
            // goto LABEL_156;
            // label LABEL_155:
            v120 = NativeSupport.raw(a1);
            // goto LABEL_156;
            // label LABEL_220:
            v149 = NativeSupport.raw(a1);
        } else {
            v149 = NativeSupport.raw(a1);
        }
        // label LABEL_221:
        if ((v149 instanceof Pl) == 0) {
            Throw(v149);
            // goto LABEL_174;
        }
        // label LABEL_159:
        if (((int)(NativeSupport.raw(34006, v216))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_174;
            }
            if (lookup == 0) {
                // goto LABEL_174;
            }
            v165 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_174;
            }
            // goto LABEL_174;
            if (Class.class == 0) {
                // goto LABEL_174;
            }
            v167 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_174;
            }
            v167[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_174;
            }
            v167[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_174;
            }
            v167[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_174;
            }
            v174 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_174;
            }
            // goto LABEL_174;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_174;
            }
            if (self.findStatic == 0) {
                // goto LABEL_174;
            }
            v165.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_174;
            }
            // goto LABEL_174;
            if (Class.class == 0) {
                // goto LABEL_174;
            }
            v179 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_174;
            }
            v179[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_174;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_174;
            }
            v179[1] = Long.TYPE;
            v179[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_174;
            }
            v188 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_174;
            }
            if (Object.class == 0) {
                // goto LABEL_174;
            }
            v190 = new Object[3];
            v190[0] = v165;
            v190[1] = "\u00ea";
            v190[2] = v188;
            if (InternalUtil.class == 0) {
                // goto LABEL_174;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_174;
            }
            v216 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_174;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_174;
            }
            v216 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_174;
            }
            v196 = NewGlobalRef(v216);
            v216 = sub_46EF4360ED20(a1, 34006, v196);
        }
        v152 = new Object[3];
        v152[0] = v149;
        v157 = Long.valueOf();
        v152[1] = v157;
        v158 = Long.valueOf();
        v152[2] = v158;
        v162 = InternalUtil.invokeSpread();
        if (v162 == 0) {
            // goto LABEL_171;
        }
        Throw();
        // label LABEL_174:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3b40f720  (([Ljava/lang/Object;)Z)
    // lift confidence: low
     boolean R(Object[] arg0) {
            byte v11;
            long v14;
            long v20;
            long v25;
            long v26;
            long v27;
            long v31;
            long v35;
            byte v38;
            long v40;
            long v43;
            long v45;
            long v47;
            long v48;
            long v55;
            long v57;
            long v63;
            long v65;
            long v66;
            long v72;
            long v75;
            long v77;
            long v83;
            long v86;
            long v92;
            long v93;
            long v97;
            byte v99;
            long v102;
            long v104;
            long v106;
            long v107;
            long v113;
            long v115;
            long v119;
            long v125;
            long v127;
            long v130;
            long v132;
            long v138;
            long v140;
            long v141;
            long v147;
            long v148;
            long v153;
            long v155;
            long v157;
            long v164;
            long v172;
            long v178;
            long v181;
            long v183;
            long v189;
            long v192;
            long v198;
            long v199;
            long v203;
            byte v205;
            int v207;
            long v211;
            long v214;
            long v219;
            long v223;
            long v229;
            long v232;
            long v234;
            long v240;
            long v242;
            long v247;
            long v249;
            long v251;
            long v252;
            long v258;
            long v259;
            long v263;
            long v265;
            long v266;
            long v268;
            long v271;
            long v277;
            long v278;
            long v282;
            long v284;
            long v285;
            long v287;
            long v289;
            long v292;
            long v296;
            long v298;
            long v303;
            long v304;
            long v309;
            long v311;
            long v315;
            long v316;
            long v318;
            long v321;
            long v322;
            long v325;
            long v329;
            long v331;
            long v336;
            long v337;
            long v342;
            long v344;
            long v348;
            long v349;
            long v356;
            long v362;
            long v363;
            long v367;
            long v370;
            long v372;
            long v379;
            long v384;
            long v387;
            long v395;
            long v397;
            long v403;
            long v405;
            long v407;
            long v413;
            long v416;
            long v422;
            long v424;
            long v428;
            long v430;
            long v437;
            long v438;
            long v442;
            long v443;

        if (arg0 == 0) {
            // goto LABEL_329;
        }
        if (arg0.length <= 2) {
            // goto LABEL_330;
        }
        if (Long.class == 0) {
            // goto LABEL_332;
        }
        v11 = arg0[2] instanceof Long;
        if (v11 == 0) {
            // label LABEL_186:
            // goto LABEL_330;
        }
        if (Long.class == 0) {
            // goto LABEL_332;
        }
        if (self.longValue == 0) {
            // goto LABEL_332;
        }
        if (arg0[2] == 0) {
            // goto LABEL_329;
        }
        v14 = arg0[2].longValue();
        if (((int)(NativeSupport.raw(34007, v437))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_332;
            }
            if (lookup == 0) {
                // goto LABEL_332;
            }
            v438 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_332;
            }
            // goto LABEL_332;
            if (Class.class == 0) {
                // goto LABEL_332;
            }
            v211 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_332;
            }
            v214 = env;
            NativeSupport.raw(a1, v211, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_332;
            }
            v211[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_332;
            }
            v211[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_332;
            }
            v219 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_332;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_332;
            }
            if (self.findStatic == 0) {
                // goto LABEL_332;
            }
            v438 = v438.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_332;
            }
            // goto LABEL_332;
            if (Class.class == 0) {
                // goto LABEL_332;
            }
            v223 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_332;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_332;
            }
            v229 = GetStaticObjectField(Long.class);
            v223[0] = v229;
            v223[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_332;
            }
            v232 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_332;
            }
            if (Object.class == 0) {
                // goto LABEL_332;
            }
            v234 = new Object[3];
            v234[0] = v438;
            v234[1] = "\u00ea";
            v234[2] = v232;
            if (InternalUtil.class == 0) {
                // goto LABEL_332;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_332;
            }
            v437 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_332;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_332;
            }
            v437 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_332;
            }
            v240 = NewGlobalRef(v437);
            v437 = sub_46EF4360ED20(a1, 34007, v240);
        }
        v20 = new Object[2];
        v25 = Long.valueOf();
        v20[0] = v25;
        v26 = v14 ^ iQ.a;
        v27 = Long.valueOf();
        v20[1] = v27;
        v31 = InternalUtil.invokeSpread();
        if (self.y != 0) {
            v35 = self.y.iterator();
            if (NativeSupport.hasException()) {
                // goto LABEL_332;
            }
            if (Iterator.class == 0) {
                // goto LABEL_332;
            }
            while (1) {
                if (self.hasNext == 0) {
                    // goto LABEL_332;
                }
                if (v35 == 0) {
                    break;
                }
                v38 = v35.hasNext();
                if (NativeSupport.hasException()) {
                    // goto LABEL_332;
                }
                if (v38 == 0) {
                    // goto LABEL_308;
                }
                if (self.next == 0) {
                    // goto LABEL_332;
                }
                v40 = v35.next();
                if (NativeSupport.hasException()) {
                    // goto LABEL_332;
                }
                if (wX.class == 0) {
                    // goto LABEL_332;
                }
                v43 = env;
                if ((NativeSupport.raw(a1, v40, wX.class)) == 0) {
                    // goto LABEL_186;
                }
                if (arg0 == 0) {
                    // goto LABEL_221;
                }
                if (arg0.length <= 1) {
                    // label LABEL_221:
                    v63 = env;
                    if (ArrayIndexOutOfBoundsException.class != 0) {
                        NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
                        // label LABEL_223:
                        v242 = NativeSupport.exceptionOccurred();
                    } else {
                        // label LABEL_281:
                        v242 = NativeSupport.raw(a1);
                    }
                    // label LABEL_224:
                    v249 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_335;
                    }
                    if ((NativeSupport.raw(a1, v242, Pl.class)) == 0) {
                        // label LABEL_336:
                        Throw(v242);
                        // goto LABEL_332;
                    }
                    if (((int)(NativeSupport.raw(34009, v437))) != 0) {
                        // label LABEL_227:
                        v251 = env;
                        if (Object.class == 0) {
                            v247 = NativeSupport.raw(a1);
                            v249 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_335;
                            }
                            if ((NativeSupport.raw(a1, v247, Pl.class)) == 0) {
                                // goto LABEL_336;
                            }
                            // goto LABEL_244;
                        }
                        v252 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v252[0] = v247;
                        v258 = Long.valueOf();
                        v252[1] = v258;
                        v259 = Long.valueOf();
                        v252[2] = v259;
                        v263 = InternalUtil.invokeSpread();
                        v265 = env;
                        if (NativeSupport.hasException()) {
                            v266 = NativeSupport.raw(a1);
                            // label LABEL_242:
                            v249 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_335;
                            }
                            if ((NativeSupport.raw(a1, v266, Pl.class)) == 0) {
                                // goto LABEL_336;
                            }
                            // label LABEL_244:
                            if (((int)(NativeSupport.raw(34010, v437))) != 0) {
                                // label LABEL_245:
                                v106 = env;
                                if (Object.class == 0) {
                                    // label LABEL_283:
                                    v318 = NativeSupport.raw(a1);
                                    // goto LABEL_284;
                                }
                                v271 = NativeSupport.raw(a1, 3, Object.class, 0);
                                v271[0] = v266;
                                v277 = Long.valueOf();
                                v271[1] = v277;
                                v278 = Long.valueOf();
                                v271[2] = v278;
                                v282 = InternalUtil.invokeSpread();
                                v284 = env;
                                if (NativeSupport.hasException()) {
                                    v285 = NativeSupport.raw(a1);
                                    // label LABEL_316:
                                    v249 = env;
                                    if (Pl.class == 0) {
                                        // goto LABEL_335;
                                    }
                                    if ((NativeSupport.raw(a1, v285, Pl.class)) != 0) {
                                        // goto LABEL_318;
                                    }
                                    // goto LABEL_336;
                                }
                                if ((NativeSupport.raw(a1)) == 0) {
                                    if (v282 != 0) {
                                        Throw(v282);
                                    } else {
                                        // label LABEL_313:
                                        v102 = env;
                                        if (NullPointerException.class == 0) {
                                            // label LABEL_365:
                                            v285 = NativeSupport.raw(a1);
                                            // goto LABEL_316;
                                        }
                                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    }
                                }
                                // goto LABEL_315;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_315;
                            }
                            if (lookup == 0) {
                                // goto LABEL_315;
                            }
                            v287 = Object.lookup();
                            // goto LABEL_315;
                            v140 = env;
                            if (Class.class == 0) {
                                // goto LABEL_310;
                            }
                            v289 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v140 = env;
                            // label LABEL_310:
                            v285 = NativeSupport.raw(a1);
                            // goto LABEL_316;
                            NativeSupport.raw(a1, v289, 2, v292);
                            if (methodType == 0) {
                                // goto LABEL_315;
                            }
                            v296 = Object.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_315;
                            }
                            // goto LABEL_315;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_315;
                            }
                            v298 = env;
                            if (self.findStatic == 0) {
                                v285 = NativeSupport.raw(a1);
                                // goto LABEL_316;
                            }
                            v428 = NativeSupport.raw(a1, aBxes);
                            v287.findStatic();
                            if (NativeSupport.hasException()) {
                                // label LABEL_315:
                                v285 = NativeSupport.exceptionOccurred();
                                // goto LABEL_316;
                            }
                            v303 = env;
                            if (Class.class == 0) {
                                // goto LABEL_402;
                            }
                            v304 = NativeSupport.raw(a1, 3, Class.class, 0, v428, v296);
                            v303 = env;
                            if (Object.class == 0) {
                                // goto LABEL_402;
                            }
                            NativeSupport.raw(a1, v304, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_277;
                            }
                            v309 = env;
                            if (Long.TYPE == 0) {
                                v316 = NativeSupport.raw(a1);
                                // goto LABEL_403;
                            }
                            v311 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v304[1] = v311;
                            v304[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_277;
                            }
                            v315 = Object.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_277;
                            }
                            v303 = env;
                            if (Object.class != 0) {
                                v416 = NativeSupport.raw(a1, 3, Object.class, 0, v304);
                                v416[0] = v287;
                                v416[1] = "\u00ea";
                                v416[2] = v315;
                                v437 = InternalUtil.invokeMethodHandle();
                                v437 = InternalUtil.spreadOf();
                                v422 = NewGlobalRef(v437);
                                v437 = sub_46EF4360ED20(a1, 34010, v422);
                                // goto LABEL_245;
                                // label LABEL_277:
                                v316 = NativeSupport.exceptionOccurred();
                            } else {
                                // label LABEL_402:
                                v316 = NativeSupport.raw(a1);
                            }
                            // label LABEL_403:
                            if ((v316 instanceof Pl) == 0) {
                                // goto LABEL_336;
                            }
                            // goto LABEL_318;
                            // label LABEL_379:
                            v367 = NativeSupport.exceptionOccurred();
                            // goto LABEL_380;
                        }
                        if ((NativeSupport.raw(a1)) == 0) {
                            if (v263 != 0) {
                                Throw(v263);
                            } else {
                                v405 = env;
                                if (NullPointerException.class == 0) {
                                    v266 = NativeSupport.raw(a1);
                                    // goto LABEL_242;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            }
                        }
                        // label LABEL_241:
                        v266 = NativeSupport.exceptionOccurred();
                        // goto LABEL_242;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_241;
                    }
                    if (lookup == 0) {
                        // goto LABEL_241;
                    }
                    v268 = Object.lookup();
                    // goto LABEL_241;
                    v321 = env;
                    if (Class.class == 0) {
                        // goto LABEL_307;
                    }
                    v322 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v321 = env;
                    // label LABEL_307:
                    v266 = NativeSupport.raw(a1);
                    // goto LABEL_242;
                    NativeSupport.raw(a1, v322, 2, v325);
                    if (methodType == 0) {
                        // goto LABEL_241;
                    }
                    v329 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_241;
                    }
                    // goto LABEL_241;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_241;
                    }
                    v331 = env;
                    if (self.findStatic == 0) {
                        v266 = NativeSupport.raw(a1);
                        // goto LABEL_242;
                    }
                    v430 = NativeSupport.raw(a1, aBxes);
                    v268.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_241;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_379;
                    }
                    v336 = env;
                    if (Class.class == 0) {
                        // goto LABEL_392;
                    }
                    v337 = NativeSupport.raw(a1, 3, Class.class, 0, v430, v329);
                    v336 = env;
                    if (Object.class == 0) {
                        // goto LABEL_392;
                    }
                    NativeSupport.raw(a1, v337, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_305;
                    }
                    v342 = env;
                    if (Long.TYPE == 0) {
                        v349 = NativeSupport.raw(a1);
                        // goto LABEL_393;
                    }
                    v344 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v337[1] = v344;
                    v337[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_305;
                    }
                    v348 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_305;
                    }
                    v336 = env;
                    if (Object.class != 0) {
                        v407 = NativeSupport.raw(a1, 3, Object.class, 0, v337);
                        v407[0] = v268;
                        v407[1] = "\u00ea";
                        v407[2] = v348;
                        v437 = InternalUtil.invokeMethodHandle();
                        v437 = InternalUtil.spreadOf();
                        v413 = NewGlobalRef(v437);
                        v437 = sub_46EF4360ED20(a1, 34009, v413);
                        // goto LABEL_227;
                        // label LABEL_305:
                        v349 = NativeSupport.exceptionOccurred();
                    } else {
                        // label LABEL_392:
                        v349 = NativeSupport.raw(a1);
                    }
                    // label LABEL_393:
                    if ((v349 instanceof Pl) == 0) {
                        // goto LABEL_336;
                    }
                    // goto LABEL_244;
                }
                if (((int)(NativeSupport.raw(34008, v437))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_223;
                    }
                    if (lookup == 0) {
                        // goto LABEL_223;
                    }
                    v45 = Object.lookup();
                    // goto LABEL_223;
                    v47 = env;
                    if (Class.class == 0) {
                        // goto LABEL_216;
                    }
                    v48 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v47 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_216;
                    }
                    NativeSupport.raw(a1, v48, 0, MethodHandles.Lookup.class);
                    v47 = env;
                    if (String.class == 0) {
                        // goto LABEL_216;
                    }
                    NativeSupport.raw(a1, v48, 1, String.class);
                    v47 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_216;
                    }
                    NativeSupport.raw(a1, v48, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_223;
                    }
                    v55 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_223;
                    }
                    // goto LABEL_223;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_223;
                    }
                    v57 = env;
                    if (self.findStatic == 0) {
                        v242 = NativeSupport.raw(a1);
                        // goto LABEL_224;
                    }
                    NativeSupport.raw(a1, aBxes);
                    v442 = v45.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_223;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_223;
                    }
                    v63 = env;
                    if (Boolean.TYPE == 0) {
                        // goto LABEL_281;
                    }
                    NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                    v47 = env;
                    // label LABEL_216:
                    v242 = NativeSupport.raw(a1);
                    // goto LABEL_224;
                    NativeSupport.raw(a1, v65, 0, v66);
                    v65[1] = v66;
                    if (Long.class == 0) {
                        // goto LABEL_223;
                    }
                    v63 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_281;
                    }
                    v72 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v65[2] = v72;
                    v65[3] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_223;
                    }
                    v75 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_223;
                    }
                    v47 = env;
                    if (Object.class == 0) {
                        // goto LABEL_216;
                    }
                    v77 = NativeSupport.raw(a1, 3, Object.class, 0, v65, v55);
                    v77[0] = v45;
                    v77[1] = "\u00d8";
                    v77[2] = v75;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_223;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_223;
                    }
                    v437 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_223;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_223;
                    }
                    v437 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_223;
                    }
                    v83 = NewGlobalRef(v437);
                    v437 = sub_46EF4360ED20(a1, 34008, v83);
                }
                v47 = env;
                if (Object.class == 0) {
                    // goto LABEL_216;
                }
                v86 = NativeSupport.raw(a1, 4, Object.class, 0);
                v86[0] = v40;
                v86[1] = v337[1];
                if (Long.class == 0) {
                    // goto LABEL_223;
                }
                if (Long.class == 0) {
                    // goto LABEL_223;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_223;
                }
                v92 = Long.valueOf();
                v86[2] = v92;
                if (NativeSupport.hasException()) {
                    // goto LABEL_223;
                }
                v93 = Long.valueOf();
                v86[3] = v93;
                if (NativeSupport.hasException()) {
                    // goto LABEL_223;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_223;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_223;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_223;
                }
                v97 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_223;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_223;
                }
                if (self.booleanValue == 0) {
                    // goto LABEL_223;
                }
                v99 = v97.booleanValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_223;
                }
                if ((v26 > 0) && (v31 != 0)) {
                    // label LABEL_308:
                    if (0 != 0) {
                        // goto LABEL_333;
                    }
                    return false;
                }
                if ((v26 < 2) || (v31 != 0)) {
                    if (v31 != 0) {
                        // goto LABEL_308;
                    }
                } else {
                    if (v99 != 0) {
                        // goto LABEL_180;
                    }
                    if (v337.length <= 0) {
                        // goto LABEL_313;
                    }
                    v102 = env;
                    if (bf.class == 0) {
                        // goto LABEL_365;
                    }
                    if ((NativeSupport.raw(a1, v337[0], bf.class)) == 0) {
                        // goto LABEL_313;
                    }
                    if (((int)(NativeSupport.raw(34011, v437))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_282;
                        }
                        if (lookup == 0) {
                            // goto LABEL_282;
                        }
                        v104 = Object.lookup();
                        // goto LABEL_282;
                        v106 = env;
                        if (Class.class == 0) {
                            // goto LABEL_283;
                        }
                        v107 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v106 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_283;
                        }
                        NativeSupport.raw(a1, v107, 0, MethodHandles.Lookup.class);
                        v106 = env;
                        if (String.class == 0) {
                            // goto LABEL_283;
                        }
                        NativeSupport.raw(a1, v107, 1, String.class);
                        v106 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_283;
                        }
                        NativeSupport.raw(a1, v107, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_282;
                        }
                        v113 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_282;
                        }
                        // goto LABEL_282;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_282;
                        }
                        v115 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_368;
                        }
                        v424 = NativeSupport.raw(a1, aBxes);
                        v442 = v104.findStatic();
                        // goto LABEL_282;
                        v106 = env;
                        if (Class.class == 0) {
                            // goto LABEL_283;
                        }
                        v119 = NativeSupport.raw(a1, 4, Class.class, 0, v424, v113);
                        v106 = env;
                        if (Object.class == 0) {
                            // goto LABEL_283;
                        }
                        NativeSupport.raw(a1, v119, 0, Object.class);
                        v119[1] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_282;
                        }
                        v125 = env;
                        if (Long.TYPE == 0) {
                            // label LABEL_366:
                            v318 = NativeSupport.raw(a1);
                            // goto LABEL_284;
                        }
                        v127 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v119[2] = v127;
                        v119[3] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_282;
                        }
                        v130 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_282;
                        }
                        v106 = env;
                        if (Object.class == 0) {
                            // goto LABEL_283;
                        }
                        v132 = NativeSupport.raw(a1, 3, Object.class, 0, v119);
                        v132[0] = v104;
                        v132[1] = "\u00d8";
                        v132[2] = v130;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_282;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_282;
                        }
                        v437 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_282;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_282;
                        }
                        v437 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_282;
                        }
                        v138 = NewGlobalRef(v437);
                        v437 = sub_46EF4360ED20(a1, 34011, v138);
                    }
                    v140 = env;
                    if (Object.class == 0) {
                        // goto LABEL_310;
                    }
                    v141 = NativeSupport.raw(a1, 4, Object.class, 0);
                    v141[0] = v337[0];
                    v141[1] = v40;
                    if (Long.class == 0) {
                        // goto LABEL_315;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_315;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_315;
                    }
                    v147 = Long.valueOf();
                    v141[2] = v147;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_282;
                    }
                    v148 = Long.valueOf();
                    v141[3] = v148;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_282;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_315;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_315;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_315;
                    }
                    v443 = InternalUtil.invokeSpread();
                    v153 = env;
                    if (NativeSupport.hasException()) {
                        v318 = NativeSupport.raw(a1);
                        // goto LABEL_284;
                    }
                    if ((NativeSupport.raw(a1)) != 0) {
                        // goto LABEL_282;
                    }
                    if (((int)(NativeSupport.raw(34012, v437))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_282;
                        }
                        if (lookup == 0) {
                            // goto LABEL_282;
                        }
                        v155 = Object.lookup();
                        // goto LABEL_282;
                        v106 = env;
                        if (Class.class == 0) {
                            // goto LABEL_283;
                        }
                        v157 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v106 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_283;
                        }
                        NativeSupport.raw(a1, v157, 0, MethodHandles.Lookup.class);
                        v106 = env;
                        if (String.class == 0) {
                            // goto LABEL_283;
                        }
                        NativeSupport.raw(a1, v157, 1, String.class);
                        v106 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_283;
                        }
                        NativeSupport.raw(a1, v157, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_282;
                        }
                        v164 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_282;
                        }
                        // goto LABEL_282;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_282;
                        }
                        v115 = env;
                        if (self.findStatic == 0) {
                            // label LABEL_368:
                            v318 = NativeSupport.raw(a1);
                            // label LABEL_284:
                            v249 = env;
                            if ((NativeSupport.raw(a1, v318, Pl.class)) == 0) {
                                // goto LABEL_336;
                            }
                            // label LABEL_318:
                            if (((int)(NativeSupport.raw(34013, v437))) != 0) {
                                // label LABEL_319:
                                v356 = new Object[3];
                                v356[0] = v318;
                                v362 = Long.valueOf();
                                v356[1] = v362;
                                v363 = Long.valueOf();
                                v356[2] = v363;
                                v367 = InternalUtil.invokeSpread();
                                if (v367 == 0) {
                                    break;
                                }
                                // label LABEL_380:
                                Throw(v367);
                            } else {
                                v370 = Object.lookup();
                                v372 = new Class[3];
                                v372[0] = MethodHandles.Lookup.class;
                                v372[1] = String.class;
                                v372[2] = MethodType.class;
                                v379 = MethodType.methodType();
                                v370.findStatic();
                                v384 = new Class[3];
                                v387 = env;
                                NativeSupport.raw(a1, v384, 0, Object.class);
                                v384[1] = Long.TYPE;
                                v384[2] = Long.TYPE;
                                v395 = MethodType.methodType();
                                v397 = new Object[3];
                                v397[0] = v370;
                                v397[1] = "\u00ea";
                                v397[2] = v395;
                                v437 = InternalUtil.invokeMethodHandle();
                                v437 = InternalUtil.spreadOf();
                                v403 = NewGlobalRef(v437);
                                v437 = sub_46EF4360ED20(a1, 34013, v403);
                                // goto LABEL_319;
                            }
                            // goto LABEL_332;
                            // label LABEL_335:
                            NativeSupport.raw(a1);
                            // goto LABEL_336;
                        }
                        NativeSupport.raw(a1, aBxes);
                        v442 = v155.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_282;
                        }
                        if (Boolean.class == 0) {
                            // goto LABEL_282;
                        }
                        v125 = env;
                        if (Boolean.TYPE == 0) {
                            // goto LABEL_366;
                        }
                        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                        v106 = env;
                        if (Class.class == 0) {
                            // goto LABEL_283;
                        }
                        v172 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v106 = env;
                        if (Object.class == 0) {
                            // goto LABEL_283;
                        }
                        NativeSupport.raw(a1, v172, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_282;
                        }
                        v125 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_366;
                        }
                        v178 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v172[1] = v178;
                        v172[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_282;
                        }
                        v181 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_282;
                        }
                        v106 = env;
                        if (Object.class == 0) {
                            // goto LABEL_283;
                        }
                        v183 = NativeSupport.raw(a1, 3, Object.class, 0, v172, v164);
                        v183[0] = v155;
                        v183[1] = "\u00ea";
                        v183[2] = v181;
                        // label LABEL_282:
                        v318 = NativeSupport.exceptionOccurred();
                        // goto LABEL_284;
                        v189 = NewGlobalRef(v437);
                        v437 = sub_46EF4360ED20(a1, 34012, v189);
                    }
                    v140 = env;
                    if (Object.class == 0) {
                        // goto LABEL_310;
                    }
                    v192 = NativeSupport.raw(a1, 3, Object.class, 0, v141);
                    v192[0] = v443;
                    if (Long.class == 0) {
                        // goto LABEL_315;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_315;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_315;
                    }
                    v198 = Long.valueOf();
                    v192[1] = v198;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_282;
                    }
                    v199 = Long.valueOf();
                    v192[2] = v199;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_282;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_315;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_315;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_315;
                    }
                    v203 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_282;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_315;
                    }
                    if (self.booleanValue == 0) {
                        // goto LABEL_315;
                    }
                    v205 = v203.booleanValue();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_282;
                    }
                }
                if (v205 == 0) {
                    // goto LABEL_308;
                }
                // label LABEL_180:
                if (0 >= 0xFF) {
                } else {
                    v207 = 0 + 1;
                }
                if (Iterator.class == 0) {
                    // goto LABEL_332;
                }
            }
        }
        // label LABEL_329:
        // label LABEL_330:
        // label LABEL_332:
        if (0 != 0) {
            // label LABEL_333:
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3b414160  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean g(Object[] arg0) {
            byte v7;
            long v14;
            long v19;
            long v20;
            long v24;
            long v29;
            long v31;
            long v34;
            long v40;
            long v43;
            long v49;
            long v52;
            long v54;
            long v60;
            long v66;
            long v72;
            long v73;
            long v77;
            long v80;
            long v86;
            long v87;
            long v91;
            long v93;
            long v94;
            long v100;
            long v101;
            long v105;
            byte v107;
            long v109;
            long v110;
            long v112;
            long v115;
            long v117;
            long v120;
            long v125;
            long v131;
            long v134;
            long v142;
            long v144;
            long v150;
            long v153;
            long v156;
            long v161;
            long v164;
            long v167;
            long v176;
            long v178;
            long v182;
            long v184;
            long v185;
            long v187;
            long v193;
            long v195;
            long v201;
            long v203;
            long v209;
            long v212;
            long v214;
            long v220;
            long v222;
            long v224;
            long v225;
            long v231;
            long v232;
            long v236;
            long v238;
            long v239;
            long v241;
            long v243;
            long v250;
            long v252;
            long v259;
            long v260;
            long v265;
            long v267;
            long v270;
            long v272;
            long v278;
            long v281;
            long v282;
            long v288;
            long v289;
            long v293;
            long v295;
            long v296;
            long v298;
            long v299;
            byte v301;
            long v303;
            long v304;
            long v307;
            long v310;
            long v312;
            long v318;
            long v319;
            long v324;
            long v326;
            long v329;
            long v331;
            long v337;
            long v339;
            long v340;
            long v346;
            long v348;
            long v354;
            long v356;
            long v362;
            long v365;
            long v367;
            long v373;
            long v375;
            long v381;
            long v382;
            long v386;
            long v388;
            long v390;
            long v391;
            long v393;
            long v396;
            long v399;
            long v401;
            long v404;
            long v410;
            long v411;
            long v415;
            long v420;
            long v422;
            long v428;
            long v433;
            long v442;
            long v444;
            long v450;
            long v459;
            long v461;
            long v467;
            long v468;
            long v469;
            long v470;

        if (arg0 == 0) {
            // goto LABEL_369;
        }
        if (arg0.length <= 0) {
            // label LABEL_23:
            // goto LABEL_370;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_25:
            // goto LABEL_370;
        }
        if (arg0[0] == 0) {
            // label LABEL_369:
            // label LABEL_370:
            return false;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(34016, v467))) == 0) {
            v29 = Object.lookup();
            return false;
            v31 = new Class[3];
            v34 = env;
            NativeSupport.raw(a1, v31, 0, MethodHandles.Lookup.class);
            v31[1] = String.class;
            v31[2] = MethodType.class;
            v40 = MethodType.methodType();
            v469 = v29.findStatic();
            return false;
            v43 = new Class[2];
            v49 = GetStaticObjectField(Long.class);
            v43[0] = v49;
            v43[1] = Long.TYPE;
            v52 = MethodType.methodType();
            v54 = new Object[3];
            v54[0] = v29;
            v54[1] = "\u00ea";
            v54[2] = v52;
            v467 = InternalUtil.invokeMethodHandle();
            v467 = InternalUtil.spreadOf();
            v60 = NewGlobalRef(v467);
            v467 = sub_46EF4360ED20(a1, 34016, v60);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        if (arg0.length <= 1) {
            // goto LABEL_23;
        }
        if ((arg0[1] instanceof bf) == 0) {
            // goto LABEL_101;
        }
        if (arg0.length <= 2) {
            // goto LABEL_23;
        }
        if ((arg0[2] instanceof wX) == 0) {
            // label LABEL_101:
            // goto LABEL_25;
        }
        if (((int)(NativeSupport.raw(34017, v467))) == 0) {
            v115 = Object.lookup();
            return false;
            v117 = new Class[3];
            v120 = env;
            NativeSupport.raw(a1, v117, 0, MethodHandles.Lookup.class);
            v117[1] = String.class;
            v117[2] = MethodType.class;
            v125 = MethodType.methodType();
            v115.findStatic();
            return false;
            v131 = new Class[3];
            v134 = env;
            NativeSupport.raw(a1, v131, 0, Object.class);
            v131[1] = Long.TYPE;
            v131[2] = Long.TYPE;
            v142 = MethodType.methodType();
            v144 = new Object[3];
            v144[0] = v115;
            v144[1] = "\u00d8";
            v144[2] = v142;
            v467 = InternalUtil.invokeMethodHandle();
            v467 = InternalUtil.spreadOf();
            v150 = NewGlobalRef(v467);
            v467 = sub_46EF4360ED20(a1, 34017, v150);
        }
        v66 = new Object[3];
        v66[0] = arg0[2];
        v72 = Long.valueOf();
        v66[1] = v72;
        v73 = Long.valueOf();
        v66[2] = v73;
        v77 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(34018, v467))) == 0) {
            v469 = Object.lookup();
            return false;
            v153 = new Class[3];
            v156 = env;
            NativeSupport.raw(a1, v153, 0, MethodHandles.Lookup.class);
            v153[1] = String.class;
            v153[2] = MethodType.class;
            v161 = MethodType.methodType();
            return false;
            v470 = v469.findStatic();
            v164 = new Class[4];
            v164[0] = Object.class;
            v167 = env;
            NativeSupport.raw(a1, v164, 1, Object.class);
            v164[2] = Long.TYPE;
            v164[3] = Long.TYPE;
            v176 = MethodType.methodType();
            v178 = new Object[3];
            v178[0] = v469;
            v178[1] = "\u00d8";
            v178[2] = v176;
            v467 = InternalUtil.invokeMethodHandle();
            v467 = InternalUtil.spreadOf();
            v182 = NewGlobalRef(v467);
            v467 = sub_46EF4360ED20(a1, 34018, v182);
        }
        v80 = new Object[4];
        v80[0] = arg0[1];
        v80[1] = v77;
        v86 = Long.valueOf();
        v80[2] = v86;
        v87 = Long.valueOf();
        v80[3] = v87;
        v91 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(34019, v467))) != 0) {
            // goto LABEL_78;
        }
        if (Object.class == 0) {
            // goto LABEL_160;
        }
        if (lookup == 0) {
            // goto LABEL_160;
        }
        v184 = Object.lookup();
        // goto LABEL_160;
        v93 = env;
        if (Class.class == 0) {
            // goto LABEL_187;
        }
        v187 = NativeSupport.raw(a1, 3, Class.class, 0);
        v93 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_187;
        }
        NativeSupport.raw(a1, v187, 0, MethodHandles.Lookup.class);
        v93 = env;
        if (String.class == 0) {
            // goto LABEL_187;
        }
        NativeSupport.raw(a1, v187, 1, String.class);
        v93 = env;
        if (MethodType.class == 0) {
            // goto LABEL_187;
        }
        NativeSupport.raw(a1, v187, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_160;
        }
        v193 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_160;
        }
        // goto LABEL_160;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_160;
        }
        v195 = env;
        if (self.findStatic == 0) {
            v185 = NativeSupport.raw(a1);
            // goto LABEL_188;
        }
        NativeSupport.raw(a1, aBxes);
        v468 = v184.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_160;
        }
        if (Boolean.class == 0) {
            // goto LABEL_160;
        }
        v201 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_322;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v93 = env;
        if (Class.class == 0) {
            // goto LABEL_187;
        }
        v203 = NativeSupport.raw(a1, 3, Class.class, 0);
        v93 = env;
        if (Object.class == 0) {
            // goto LABEL_187;
        }
        NativeSupport.raw(a1, v203, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_160:
            v185 = NativeSupport.exceptionOccurred();
            // goto LABEL_188;
        }
        v201 = env;
        if (Long.TYPE == 0) {
            // label LABEL_322:
            v185 = NativeSupport.raw(a1);
            // label LABEL_188:
            v222 = env;
            if (Pl.class == 0) {
                // goto LABEL_373;
            }
            if ((NativeSupport.raw(a1, v185, Pl.class)) == 0) {
                // goto LABEL_374;
            }
            if (((int)(NativeSupport.raw(34021, v467))) != 0) {
                // label LABEL_191:
                v224 = env;
                v225 = NativeSupport.raw(a1, 3, Object.class, 0);
                v225[0] = v185;
                if (Long.class == 0) {
                    // goto LABEL_205;
                }
                if (Long.class == 0) {
                    // goto LABEL_205;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_205;
                }
                v231 = Long.valueOf();
                v225[1] = v231;
                if (NativeSupport.hasException()) {
                    // goto LABEL_205;
                }
                v232 = Long.valueOf();
                v225[2] = v232;
                if (NativeSupport.hasException()) {
                    // goto LABEL_205;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_205;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_205;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_205;
                }
                v236 = InternalUtil.invokeSpread();
                v238 = env;
                if (NativeSupport.hasException()) {
                    v239 = NativeSupport.raw(a1);
                    // goto LABEL_232;
                }
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_205;
                }
                if (v236 != 0) {
                    Throw(v236);
                    // goto LABEL_205;
                }
                v399 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_205;
                v239 = NativeSupport.raw(a1);
                // label LABEL_232:
                v222 = env;
                if (Pl.class == 0) {
                    // goto LABEL_373;
                }
                if ((NativeSupport.raw(a1, v239, Pl.class)) != 0) {
                    // goto LABEL_234;
                }
                // label LABEL_374:
                v415 = env;
                // goto LABEL_375;
                // label LABEL_231:
                v239 = NativeSupport.raw(a1);
                // goto LABEL_232;
            }
            if (Object.class == 0) {
                // goto LABEL_205;
            }
            if (lookup == 0) {
                // goto LABEL_205;
            }
            v241 = Object.lookup();
            // goto LABEL_205;
            v224 = env;
            if (Class.class == 0) {
                // goto LABEL_231;
            }
            v243 = NativeSupport.raw(a1, 3, Class.class, 0);
            v224 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_231;
            }
            NativeSupport.raw(a1, v243, 0, MethodHandles.Lookup.class);
            v224 = env;
            if (String.class == 0) {
                // goto LABEL_231;
            }
            NativeSupport.raw(a1, v243, 1, String.class);
            v224 = env;
            if (MethodType.class == 0) {
                // goto LABEL_231;
            }
            NativeSupport.raw(a1, v243, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_205;
            }
            v250 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_205;
            }
            // goto LABEL_205;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_205;
            }
            v252 = env;
            if (self.findStatic == 0) {
                v239 = NativeSupport.raw(a1);
                // goto LABEL_232;
            }
            v459 = NativeSupport.raw(a1, aBxes);
            v469 = v241.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_205:
                v239 = NativeSupport.exceptionOccurred();
                // goto LABEL_232;
            }
            if (Pl.class == 0) {
                // label LABEL_336:
                v391 = NativeSupport.exceptionOccurred();
                // label LABEL_368:
                v415 = env;
                // label LABEL_375:
                NativeSupport.raw(a1, v391);
                return false;
            }
            v259 = env;
            v260 = NativeSupport.raw(a1, 3, Class.class, 0, v459, v250, MethodHandles.Lookup.class);
            v259 = env;
            NativeSupport.raw(a1, v260, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_230;
            }
            v265 = env;
            if (Long.TYPE == 0) {
                v278 = NativeSupport.raw(a1);
                // goto LABEL_329;
            }
            v267 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v260[1] = v267;
            v260[2] = Long.TYPE;
            // label LABEL_230:
            // goto LABEL_329;
            v259 = env;
            v272 = NativeSupport.raw(a1, 3, Object.class, 0, v260);
            v272[0] = v241;
            v272[1] = "\u00ea";
            v272[2] = v270;
            v467 = InternalUtil.invokeMethodHandle();
            v467 = InternalUtil.spreadOf();
            v390 = NewGlobalRef(v467);
            v467 = sub_46EF4360ED20(a1, 34021, v390);
            // goto LABEL_191;
            // goto LABEL_230;
            v278 = NativeSupport.raw(a1);
            // label LABEL_329:
            if ((v278 instanceof Pl) == 0) {
                // goto LABEL_374;
            }
            // goto LABEL_234;
        }
        v209 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v203[1] = v209;
        v203[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_160;
        }
        v212 = MethodType.class.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_160;
        }
        v93 = env;
        if (Object.class == 0) {
            // goto LABEL_187;
        }
        v214 = NativeSupport.raw(a1, 3, Object.class, 0, v203, v193);
        v214[0] = v184;
        v214[1] = "\u00d8";
        v214[2] = v212;
        if (InternalUtil.class == 0) {
            // goto LABEL_160;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_160;
        }
        v467 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_160;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_160;
        }
        v467 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_160;
        }
        v220 = NewGlobalRef(v467);
        v467 = sub_46EF4360ED20(a1, 34019, v220);
        // label LABEL_78:
        v93 = env;
        if (Object.class == 0) {
            // label LABEL_187:
            v185 = NativeSupport.raw(a1);
            // goto LABEL_188;
        }
        v94 = NativeSupport.raw(a1, 3, Object.class, 0, v80);
        v94[0] = v91;
        if (Long.class == 0) {
            // goto LABEL_160;
        }
        if (Long.class == 0) {
            // goto LABEL_160;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_160;
        }
        v100 = Long.valueOf();
        v94[1] = v100;
        if (NativeSupport.hasException()) {
            // goto LABEL_160;
        }
        v101 = Long.valueOf();
        v94[2] = v101;
        if (NativeSupport.hasException()) {
            // goto LABEL_160;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_160;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_160;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_160;
        }
        v105 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_160;
        }
        if (Boolean.class == 0) {
            // goto LABEL_160;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_160;
        }
        v107 = v105.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_160;
        }
        if ((v24 != 0) || (v107 != 0)) {
            return false;
        }
        if (((int)(NativeSupport.raw(34023, v467))) != 0) {
            // label LABEL_307:
            v339 = env;
            v375 = NativeSupport.raw(a1, 3, Object.class, 0);
            v375[0] = v91;
            v381 = Long.valueOf();
            v375[1] = v381;
            v382 = Long.valueOf();
            v375[2] = v382;
            v386 = InternalUtil.invokeSpread();
            v386.booleanValue();
            return false;
            // goto LABEL_320;
            // label LABEL_343:
            v388 = NativeSupport.raw(a1);
            // goto LABEL_344;
        }
        v110 = NativeSupport.exceptionOccurred();
        v112 = env;
        if ((NativeSupport.raw(a1, v110, Pl.class)) == 0) {
            if ((v110 instanceof Pl) == 0) {
                // goto LABEL_374;
            }
            // goto LABEL_357;
        }
        // goto LABEL_234;
        // goto LABEL_348;
        // goto LABEL_320;
        v339 = env;
        if (Class.class == 0) {
            // goto LABEL_343;
        }
        v340 = NativeSupport.raw(a1, 3, Class.class, 0);
        v339 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_343;
        }
        NativeSupport.raw(a1, v340, 0, MethodHandles.Lookup.class);
        v339 = env;
        if (String.class == 0) {
            // goto LABEL_343;
        }
        NativeSupport.raw(a1, v340, 1, String.class);
        v339 = env;
        if (MethodType.class == 0) {
            // goto LABEL_343;
        }
        NativeSupport.raw(a1, v340, 2, MethodType.class);
        v346 = MethodType.methodType();
        v348 = env;
        if (self.findStatic == 0) {
            v388 = NativeSupport.raw(a1);
            // goto LABEL_344;
        }
        NativeSupport.raw(a1, aBxes);
        v469 = v109.findStatic();
        v354 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_342;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v339 = env;
        if (Class.class == 0) {
            // goto LABEL_343;
        }
        v356 = NativeSupport.raw(a1, 3, Class.class, 0);
        v339 = env;
        if (Object.class == 0) {
            // goto LABEL_343;
        }
        NativeSupport.raw(a1, v356, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_320;
        }
        v354 = env;
        if (Long.TYPE == 0) {
            // label LABEL_342:
            v388 = NativeSupport.raw(a1);
            // goto LABEL_344;
        }
        v362 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v356[1] = v362;
        v356[2] = Long.TYPE;
        v365 = MethodType.methodType();
        v339 = env;
        if (Object.class == 0) {
            // goto LABEL_343;
        }
        v367 = NativeSupport.raw(a1, 3, Object.class, 0, v356, v346);
        v367[0] = v109;
        v367[1] = "\u00ea";
        v367[2] = v365;
        v467 = InternalUtil.invokeMethodHandle();
        v467 = InternalUtil.spreadOf();
        v373 = NewGlobalRef(v467);
        v467 = sub_46EF4360ED20(a1, 34023, v373);
        // goto LABEL_307;
        // label LABEL_320:
        v388 = NativeSupport.exceptionOccurred();
        // label LABEL_344:
        v112 = env;
        if (Pl.class == 0) {
            // label LABEL_348:
            NativeSupport.raw(a1);
            // goto LABEL_374;
        }
        if ((NativeSupport.raw(a1, v388, Pl.class)) == 0) {
            v393 = env;
            // goto LABEL_347;
        }
        // label LABEL_234:
        if (((int)(NativeSupport.raw(34026, v467))) != 0) {
            // goto LABEL_235;
        }
        if (Object.class == 0) {
            // label LABEL_354:
            v296 = NativeSupport.exceptionOccurred();
            // goto LABEL_355;
        }
        if (lookup == 0) {
            // goto LABEL_249;
        }
        v298 = Object.lookup();
        // goto LABEL_249;
        v303 = env;
        if (Class.class == 0) {
            // goto LABEL_280;
        }
        v304 = NativeSupport.raw(a1, 3, Class.class, 0);
        v303 = env;
        // label LABEL_280:
        v299 = NativeSupport.raw(a1);
        // goto LABEL_250;
        NativeSupport.raw(a1, v304, 2, v307);
        if (methodType == 0) {
            // goto LABEL_249;
        }
        v310 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_249;
        }
        // goto LABEL_249;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_249;
        }
        v312 = env;
        if (self.findStatic == 0) {
            v299 = NativeSupport.raw(a1);
            // label LABEL_250:
            v222 = env;
            v301 = NativeSupport.raw(a1, v299, Pl.class);
            // goto LABEL_252;
            // label LABEL_373:
            NativeSupport.raw(a1);
            // goto LABEL_374;
        }
        v461 = NativeSupport.raw(a1, aBxes);
        v469 = v298.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_249:
            v299 = NativeSupport.exceptionOccurred();
            // goto LABEL_250;
        }
        if (Pl.class == 0) {
            // goto LABEL_336;
        }
        v318 = env;
        if (Class.class == 0) {
            // goto LABEL_338;
        }
        v319 = NativeSupport.raw(a1, 3, Class.class, 0, v461, v310, MethodHandles.Lookup.class);
        v318 = env;
        if (Object.class == 0) {
            // goto LABEL_338;
        }
        NativeSupport.raw(a1, v319, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_279;
        }
        v324 = env;
        if (Long.TYPE == 0) {
            v337 = NativeSupport.raw(a1);
            // goto LABEL_339;
        }
        v326 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v319[1] = v326;
        v319[2] = Long.TYPE;
        // label LABEL_279:
        // label LABEL_339:
        v393 = env;
        // label LABEL_347:
        v301 = NativeSupport.raw(a1, v337, Pl.class);
        // label LABEL_252:
        if (v301 == 0) {
            // goto LABEL_374;
        }
        // goto LABEL_357;
        v318 = env;
        if (Object.class == 0) {
            // label LABEL_338:
            v337 = NativeSupport.raw(a1);
            // goto LABEL_339;
        }
        v331 = NativeSupport.raw(a1, 3, Object.class, 0, v319);
        v331[0] = v298;
        v331[1] = "\u00ea";
        v331[2] = v329;
        if (InternalUtil.class == 0) {
            // goto LABEL_279;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_279;
        }
        v467 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_279;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_279;
        }
        v467 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_279;
        }
        v396 = NewGlobalRef(v467);
        v467 = sub_46EF4360ED20(a1, 34026, v396);
        // label LABEL_235:
        v281 = env;
        if (Object.class == 0) {
            v296 = NativeSupport.raw(a1);
            // goto LABEL_355;
        }
        v282 = NativeSupport.raw(a1, 3, Object.class, 0);
        v282[0] = v337;
        if (Long.class == 0) {
            // goto LABEL_354;
        }
        if (Long.class == 0) {
            // goto LABEL_354;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_354;
        }
        v288 = Long.valueOf();
        v282[1] = v288;
        if (NativeSupport.hasException()) {
            // goto LABEL_354;
        }
        v289 = Long.valueOf();
        v282[2] = v289;
        if (NativeSupport.hasException()) {
            // goto LABEL_354;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_354;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_354;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_354;
        }
        v293 = InternalUtil.invokeSpread();
        v295 = env;
        if (NativeSupport.hasException()) {
            v296 = NativeSupport.raw(a1);
            // goto LABEL_355;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_354;
        }
        if (v293 != 0) {
            Throw(v293);
            // goto LABEL_354;
        }
        v401 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_354;
        v296 = NativeSupport.raw(a1);
        // label LABEL_355:
        v222 = env;
        if (Pl.class == 0) {
            // goto LABEL_373;
        }
        if ((NativeSupport.raw(a1, v296, Pl.class)) == 0) {
            // goto LABEL_374;
        }
        // label LABEL_357:
        if (((int)(NativeSupport.raw(34028, v467))) == 0) {
            v420 = Object.lookup();
            return false;
            v422 = new Class[3];
            v422[0] = MethodHandles.Lookup.class;
            v422[1] = String.class;
            v422[2] = MethodType.class;
            v428 = MethodType.methodType();
            return false;
            v469 = v420.findStatic();
            return false;
            v433 = new Class[3];
            v433[0] = Object.class;
            v433[1] = Long.TYPE;
            v433[2] = Long.TYPE;
            v442 = MethodType.methodType();
            v444 = new Object[3];
            v444[0] = v420;
            v444[1] = "\u00ea";
            v444[2] = v442;
            v467 = InternalUtil.invokeMethodHandle();
            v467 = InternalUtil.spreadOf();
            v450 = NewGlobalRef(v467);
            v467 = sub_46EF4360ED20(a1, 34028, v450);
        }
        v404 = new Object[3];
        v404[0] = v296;
        v410 = Long.valueOf();
        v404[1] = v410;
        v411 = Long.valueOf();
        v404[2] = v411;
        v391 = InternalUtil.invokeSpread();
        if (v391 != 0) {
            // goto LABEL_368;
        }
        // goto LABEL_369;
    }

    // native EA: 0x46ef3b418ea0  (([Ljava/lang/Object;)I)
    // lift confidence: low
    private static int M(Object[] arg0) {
            byte v7;
            long v14;
            long v19;
            long v20;
            long v24;
            long v26;
            long v31;
            long v32;
            long v36;
            long v39;
            long v44;
            long v45;
            long v49;
            int v52;
            byte v54;
            long v56;
            long v59;
            long v62;
            long v66;
            long v68;
            long v69;
            long v76;
            long v78;
            long v83;
            long v90;
            long v93;
            long v95;
            long v101;
            long v103;
            long v109;
            long v110;
            long v115;
            long v118;
            long v120;
            long v127;
            long v132;
            long v139;
            long v142;
            long v144;
            long v150;
            long v153;
            long v159;
            long v160;
            long v166;
            long v168;
            long v175;
            long v183;
            long v184;
            long v189;
            long v192;
            long v194;
            long v200;
            long v203;
            long v209;
            long v210;
            long v214;
            byte v216;
            int v217;
            long v225;
            long v227;
            long v230;
            long v236;
            long v239;
            long v245;
            long v248;
            long v250;
            long v256;
            long v258;
            long v260;
            long v263;
            long v268;
            long v274;
            long v280;
            long v283;
            long v285;
            long v289;
            long v292;
            long v295;
            long v300;
            long v303;
            long v306;
            long v314;
            long v316;
            long v320;
            long v321;
            long v328;
            long v330;
            long v336;
            long v337;
            long v341;
            long v344;
            long v346;
            long v353;
            long v358;
            long v367;
            long v369;
            long v375;
            long v378;
            long v381;
            long v391;
            long v392;
            long v393;
            long v394;
            long v396;
            long v397;
            long v398;
            long v399;
            long v400;

        if (arg0 == 0) {
            // goto LABEL_294;
        }
        if (arg0.length <= 0) {
            // goto LABEL_295;
        }
        if (Long.class == 0) {
            // goto LABEL_297;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_190:
            // goto LABEL_295;
        }
        if (Long.class == 0) {
            // goto LABEL_297;
        }
        if (self.longValue == 0) {
            // goto LABEL_297;
        }
        if (arg0[0] == 0) {
            // label LABEL_294:
            // label LABEL_295:
            // goto LABEL_297;
        }
        arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_297;
        }
        if (iQ.class == 0) {
            // goto LABEL_297;
        }
        if (iQ.a == 0) {
            // goto LABEL_297;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_297;
        }
        if (((int)(NativeSupport.raw(34029, v391))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_297;
            }
            if (lookup == 0) {
                // goto LABEL_297;
            }
            v225 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_297;
            }
            // goto LABEL_297;
            if (Class.class == 0) {
                // goto LABEL_297;
            }
            v227 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_297;
            }
            v230 = env;
            NativeSupport.raw(a1, v227, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_297;
            }
            v227[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_297;
            }
            v227[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_297;
            }
            v236 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_297;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_297;
            }
            if (self.findStatic == 0) {
                // goto LABEL_297;
            }
            v392 = v225.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_297;
            }
            // goto LABEL_297;
            if (Class.class == 0) {
                // goto LABEL_297;
            }
            v239 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_297;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_297;
            }
            v245 = GetStaticObjectField(Long.class);
            v239[0] = v245;
            v239[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_297;
            }
            v248 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_297;
            }
            if (Object.class == 0) {
                // goto LABEL_297;
            }
            v250 = new Object[3];
            v250[0] = v225;
            v250[1] = "\u00ea";
            v250[2] = v248;
            if (InternalUtil.class == 0) {
                // goto LABEL_297;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_297;
            }
            v391 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_297;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_297;
            }
            v391 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_297;
            }
            v256 = NewGlobalRef(v391);
            v391 = sub_46EF4360ED20(a1, 34029, v256);
        }
        if (Object.class == 0) {
            // goto LABEL_297;
        }
        v14 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_297;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_297;
        }
        v19 = Long.valueOf();
        v14[0] = v19;
        if (NativeSupport.hasException()) {
            // goto LABEL_297;
        }
        v20 = Long.valueOf();
        v14[1] = v20;
        if (NativeSupport.hasException()) {
            // goto LABEL_297;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_297;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_297;
        }
        v24 = InternalUtil.invokeSpread();
        if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
            // goto LABEL_297;
        }
        if (((int)(NativeSupport.raw(34030, v391))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_297;
            }
            if (lookup == 0) {
                // goto LABEL_297;
            }
            v258 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_297;
            }
            // goto LABEL_297;
            if (Class.class == 0) {
                // goto LABEL_297;
            }
            v260 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_297;
            }
            v263 = env;
            NativeSupport.raw(a1, v260, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_297;
            }
            v260[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_297;
            }
            v260[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_297;
            }
            v268 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_297;
            }
            if (iQ.class == 0) {
                // goto LABEL_297;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_297;
            }
            if (self.findStatic == 0) {
                // goto LABEL_297;
            }
            v393 = v258.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_297;
            }
            // goto LABEL_297;
            if (Class.class == 0) {
                // goto LABEL_297;
            }
            v274 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_297;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_297;
            }
            v280 = GetStaticObjectField(Long.class);
            v274[0] = v280;
            v274[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_297;
            }
            v283 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_297;
            }
            if (Object.class == 0) {
                // goto LABEL_297;
            }
            v285 = new Object[3];
            v285[0] = v258;
            v285[1] = "T";
            v285[2] = v283;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_297;
            }
            v391 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_297;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_297;
            }
            v391 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_297;
            }
            v289 = NewGlobalRef(v391);
            v391 = sub_46EF4360ED20(a1, 34030, v289);
        }
        if (Object.class == 0) {
            // goto LABEL_297;
        }
        v26 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_297;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_297;
        }
        v31 = Long.valueOf();
        v26[0] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_297;
        }
        v32 = Long.valueOf();
        v26[1] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_297;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_297;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_297;
        }
        v36 = InternalUtil.invokeSpread();
        if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
            // goto LABEL_297;
        }
        if (((int)(NativeSupport.raw(34031, v391))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_297;
            }
            if (lookup == 0) {
                // goto LABEL_297;
            }
            v392 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_297;
            }
            // goto LABEL_297;
            if (Class.class == 0) {
                // goto LABEL_297;
            }
            v292 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_297;
            }
            v295 = env;
            NativeSupport.raw(a1, v292, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_297;
            }
            v292[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_297;
            }
            v292[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_297;
            }
            v300 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_297;
            }
            // goto LABEL_297;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_297;
            }
            if (self.findStatic == 0) {
                // goto LABEL_297;
            }
            v394 = v392.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_297;
            }
            // goto LABEL_297;
            if (Class.class == 0) {
                // goto LABEL_297;
            }
            v303 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_297;
            }
            v306 = env;
            NativeSupport.raw(a1, v303, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_297;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_297;
            }
            v303[1] = Long.TYPE;
            v303[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_297;
            }
            v314 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_297;
            }
            if (Object.class == 0) {
                // goto LABEL_297;
            }
            v316 = new Object[3];
            v316[0] = v392;
            v316[1] = "\u00d8";
            v316[2] = v314;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_297;
            }
            v391 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_297;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_297;
            }
            v391 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_297;
            }
            v320 = NewGlobalRef(v391);
            v391 = sub_46EF4360ED20(a1, 34031, v320);
        }
        if (Object.class == 0) {
            // goto LABEL_297;
        }
        v39 = new Object[3];
        v39[0] = v36;
        if (Long.class == 0) {
            // goto LABEL_297;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_297;
        }
        v44 = Long.valueOf();
        v39[1] = v44;
        if (NativeSupport.hasException()) {
            // goto LABEL_297;
        }
        v45 = Long.valueOf();
        v39[2] = v45;
        if (NativeSupport.hasException()) {
            // goto LABEL_297;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_297;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_297;
        }
        v49 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_297;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_297;
        }
        if (Iterator.class == 0) {
            // goto LABEL_297;
        }
        while (1) {
            v398 = 0;
            v397 = 0;
            if (self.hasNext == 0) {
                // goto LABEL_297;
            }
            if (v49 == 0) {
                // goto LABEL_294;
            }
            v54 = v49.hasNext();
            if (NativeSupport.hasException()) {
                // goto LABEL_297;
            }
            if (v54 == 0) {
                // goto LABEL_273;
            }
            if (self.next == 0) {
                // goto LABEL_297;
            }
            v56 = v49.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_297;
            }
            if (iq.class == 0) {
                // goto LABEL_297;
            }
            v59 = env;
            if ((NativeSupport.raw(a1, v56, iq.class)) == 0) {
                // goto LABEL_190;
            }
            if (arg0 == 0) {
                break;
            }
            if (arg0.length <= 1) {
                // goto LABEL_271;
            }
            v62 = env;
            if (bf.class == 0) {
                // goto LABEL_330;
            }
            if ((NativeSupport.raw(a1, arg0[1], bf.class)) == 0) {
                // goto LABEL_272;
            }
            if (arg0.length <= 2) {
                // label LABEL_271:
                // goto LABEL_277;
            }
            v62 = env;
            if (wX.class == 0) {
                // goto LABEL_330;
            }
            if ((NativeSupport.raw(a1, arg0[2], wX.class)) == 0) {
                // label LABEL_272:
                // goto LABEL_277;
            }
            if (((int)(NativeSupport.raw(34032, v391))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_279;
                }
                if (lookup == 0) {
                    // goto LABEL_279;
                }
                v66 = Object.lookup();
                // goto LABEL_279;
                v68 = env;
                if (Class.class == 0) {
                    // goto LABEL_270;
                }
                v69 = NativeSupport.raw(a1, 3, Class.class, 0);
                v68 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_270;
                }
                NativeSupport.raw(a1, v69, 0, MethodHandles.Lookup.class);
                v68 = env;
                if (String.class == 0) {
                    // goto LABEL_270;
                }
                NativeSupport.raw(a1, v69, 1, String.class);
                v68 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_270;
                }
                NativeSupport.raw(a1, v69, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_279;
                }
                v76 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_279;
                }
                // goto LABEL_279;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_279;
                }
                v78 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_332;
                }
                v378 = NativeSupport.raw(a1, aBxes);
                v399 = v66.findStatic();
                // goto LABEL_279;
                v68 = env;
                if (Class.class == 0) {
                    // goto LABEL_270;
                }
                v83 = NativeSupport.raw(a1, 4, Class.class, 0, v378, v76, MethodHandles.Lookup.class);
                v68 = env;
                if (Object.class == 0) {
                    // goto LABEL_270;
                }
                NativeSupport.raw(a1, v83, 0, Object.class);
                v83[1] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_279;
                }
                v62 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_330;
                }
                v90 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v83[2] = v90;
                v83[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_279;
                }
                v93 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_279;
                }
                v68 = env;
                if (Object.class == 0) {
                    // goto LABEL_270;
                }
                v95 = NativeSupport.raw(a1, 3, Object.class, 0, v83);
                v95[0] = v66;
                v95[1] = "\u00d8";
                v95[2] = v93;
                if (InternalUtil.class == 0) {
                    // goto LABEL_279;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_279;
                }
                v391 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_279;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_279;
                }
                v391 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_279;
                }
                v101 = NewGlobalRef(v391);
                v391 = sub_46EF4360ED20(a1, 34032, v101);
            }
            v68 = env;
            if (Object.class == 0) {
                // goto LABEL_270;
            }
            v103 = NativeSupport.raw(a1, 4, Object.class, 0);
            v103[0] = arg0[2];
            v103[1] = v56;
            if (Long.class == 0) {
                // goto LABEL_279;
            }
            if (Long.class == 0) {
                // goto LABEL_279;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_279;
            }
            v109 = Long.valueOf();
            v103[2] = v109;
            if (NativeSupport.hasException()) {
                // goto LABEL_279;
            }
            v110 = Long.valueOf();
            v103[3] = v110;
            if (NativeSupport.hasException()) {
                // goto LABEL_279;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_279;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_279;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_279;
            }
            v396 = InternalUtil.invokeSpread();
            v115 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_331;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_279;
            }
            if (((int)(NativeSupport.raw(34033, v391))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_279;
                }
                if (lookup == 0) {
                    // goto LABEL_279;
                }
                v118 = Object.lookup();
                // goto LABEL_279;
                v68 = env;
                if (Class.class == 0) {
                    // goto LABEL_270;
                }
                v120 = NativeSupport.raw(a1, 3, Class.class, 0);
                v68 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_270;
                }
                NativeSupport.raw(a1, v120, 0, MethodHandles.Lookup.class);
                v68 = env;
                if (String.class == 0) {
                    // goto LABEL_270;
                }
                NativeSupport.raw(a1, v120, 1, String.class);
                v68 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_270;
                }
                NativeSupport.raw(a1, v120, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_279;
                }
                v127 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_279;
                }
                // goto LABEL_279;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_279;
                }
                v78 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_332;
                }
                v381 = NativeSupport.raw(a1, aBxes);
                v399 = v118.findStatic();
                // goto LABEL_279;
                v68 = env;
                if (Class.class == 0) {
                    // goto LABEL_270;
                }
                v132 = NativeSupport.raw(a1, 4, Class.class, 0, v381, v127, MethodHandles.Lookup.class);
                v68 = env;
                if (Object.class == 0) {
                    // goto LABEL_270;
                }
                NativeSupport.raw(a1, v132, 0, Object.class);
                v132[1] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_279;
                }
                v62 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_330;
                }
                v139 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v132[2] = v139;
                v132[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_279;
                }
                v142 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_279;
                }
                v68 = env;
                if (Object.class == 0) {
                    // goto LABEL_270;
                }
                v144 = NativeSupport.raw(a1, 3, Object.class, 0, v132);
                v144[0] = v118;
                v144[1] = "\u00d8";
                v144[2] = v142;
                if (InternalUtil.class == 0) {
                    // goto LABEL_279;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_279;
                }
                v391 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_279;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_279;
                }
                v391 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_279;
                }
                v150 = NewGlobalRef(v391);
                v391 = sub_46EF4360ED20(a1, 34033, v150);
            }
            v68 = env;
            if (Object.class == 0) {
                // goto LABEL_270;
            }
            v153 = NativeSupport.raw(a1, 4, Object.class, 0, v103);
            v153[0] = arg0[1];
            v153[1] = v396;
            if (Long.class == 0) {
                // goto LABEL_279;
            }
            if (Long.class == 0) {
                // goto LABEL_279;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_279;
            }
            v159 = Long.valueOf();
            v153[2] = v159;
            if (NativeSupport.hasException()) {
                // goto LABEL_279;
            }
            v160 = Long.valueOf();
            v153[3] = v160;
            if (NativeSupport.hasException()) {
                // goto LABEL_279;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_279;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_279;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_279;
            }
            v400 = InternalUtil.invokeSpread();
            v115 = env;
            if (NativeSupport.hasException()) {
                // label LABEL_331:
                v321 = NativeSupport.raw(a1);
                // goto LABEL_280;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_279;
            }
            if (((int)(NativeSupport.raw(34034, v391))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_279;
                }
                if (lookup == 0) {
                    // goto LABEL_279;
                }
                v166 = Object.lookup();
                // goto LABEL_279;
                v68 = env;
                if (Class.class == 0) {
                    // goto LABEL_270;
                }
                v168 = NativeSupport.raw(a1, 3, Class.class, 0);
                v68 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_270;
                }
                NativeSupport.raw(a1, v168, 0, MethodHandles.Lookup.class);
                v68 = env;
                if (String.class == 0) {
                    // goto LABEL_270;
                }
                NativeSupport.raw(a1, v168, 1, String.class);
                v68 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_270;
                }
                NativeSupport.raw(a1, v168, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_279;
                }
                v175 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_279;
                }
                // goto LABEL_279;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_279;
                }
                v78 = env;
                if (self.findStatic == 0) {
                    // label LABEL_332:
                    v321 = NativeSupport.raw(a1);
                    // goto LABEL_280;
                }
                NativeSupport.raw(a1, aBxes);
                v396 = v166.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_279;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_279;
                }
                v62 = env;
                if (Boolean.TYPE == 0) {
                    // goto LABEL_330;
                }
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v68 = env;
                // label LABEL_270:
                v321 = NativeSupport.raw(a1);
                // goto LABEL_280;
                NativeSupport.raw(a1, v183, 0, v184);
                if (Long.class == 0) {
                    // goto LABEL_279;
                }
                v62 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_330;
                }
                v189 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v183[1] = v189;
                v183[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_279;
                }
                v192 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_279;
                }
                v68 = env;
                if (Object.class == 0) {
                    // goto LABEL_270;
                }
                v194 = NativeSupport.raw(a1, 3, Object.class, 0, v183, v175);
                v194[0] = v166;
                v194[1] = "\u00ea";
                v194[2] = v192;
                if (InternalUtil.class == 0) {
                    // goto LABEL_279;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_279;
                }
                v391 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_279;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_279;
                }
                v391 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_279;
                }
                v200 = NewGlobalRef(v391);
                v391 = sub_46EF4360ED20(a1, 34034, v200);
            }
            v68 = env;
            if (Object.class == 0) {
                // goto LABEL_270;
            }
            v203 = NativeSupport.raw(a1, 3, Object.class, 0, v153);
            v203[0] = v400;
            if (Long.class == 0) {
                // goto LABEL_279;
            }
            if (Long.class == 0) {
                // goto LABEL_279;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_279;
            }
            v209 = Long.valueOf();
            v203[1] = v209;
            if (NativeSupport.hasException()) {
                // goto LABEL_279;
            }
            v210 = Long.valueOf();
            v203[2] = v210;
            if (NativeSupport.hasException()) {
                // goto LABEL_279;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_279;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_279;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_279;
            }
            v214 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_279;
            }
            if (Boolean.class == 0) {
                // goto LABEL_279;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_279;
            }
            v216 = v214.booleanValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_279;
            }
            if (v24 != 0) {
                // label LABEL_273:
                if (0 != 0) {
                    // goto LABEL_298;
                }
                return 0;
            }
            v52 = v398 - ((v216 == 0) - 1);
            if (((int)v397) > 0xFE) {
            } else {
                v217 = v397 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_297;
            }
        }
        // label LABEL_277:
        v62 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_279:
            v321 = NativeSupport.exceptionOccurred();
        } else {
            // label LABEL_330:
            v321 = NativeSupport.raw(a1);
        }
        // label LABEL_280:
        v328 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_301;
        }
        if ((NativeSupport.raw(a1, v321, Pl.class)) == 0) {
            // label LABEL_301:
            Throw(v321);
            // goto LABEL_297;
        }
        if (((int)(NativeSupport.raw(34035, v391))) != 0) {
            // label LABEL_283:
            v330 = new Object[3];
            v330[0] = v321;
            v336 = Long.valueOf();
            v330[1] = v336;
            v337 = Long.valueOf();
            v330[2] = v337;
            v341 = InternalUtil.invokeSpread();
            if (v341 == 0) {
                // goto LABEL_294;
            }
            Throw(v341);
            // goto LABEL_297;
        }
        v344 = Object.lookup();
        v346 = new Class[3];
        v346[0] = MethodHandles.Lookup.class;
        v346[1] = String.class;
        v346[2] = MethodType.class;
        v353 = MethodType.methodType();
        v392 = v344.findStatic();
        v358 = new Class[3];
        v358[0] = Object.class;
        v358[1] = Long.TYPE;
        v358[2] = Long.TYPE;
        v367 = MethodType.methodType();
        v369 = new Object[3];
        v369[0] = v344;
        v369[1] = "\u00ea";
        v369[2] = v367;
        v391 = InternalUtil.invokeMethodHandle();
        v391 = InternalUtil.spreadOf();
        v375 = NewGlobalRef(v391);
        v391 = sub_46EF4360ED20(a1, 34035, v375);
        // goto LABEL_283;
        // label LABEL_297:
        if (0 != 0) {
            // label LABEL_298:
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3b41d210  (([Ljava/lang/Object;)Z)
    // lift confidence: low
     boolean B(Object[] arg0) {
            byte v13;
            long v16;
            long v20;
            long v22;
            long v27;
            long v28;
            long v32;
            long v36;
            long v45;
            long v47;
            long v48;
            long v55;
            long v57;
            long v61;
            long v67;
            long v69;
            long v72;
            long v74;
            long v80;
            long v82;
            long v83;
            long v89;
            long v90;
            long v94;
            long v96;
            long v98;
            long v105;
            long v113;
            long v114;
            long v119;
            long v122;
            long v124;
            long v130;
            long v132;
            long v138;
            long v139;
            long v143;
            long v149;
            long v151;
            long v157;
            long v159;
            long v166;
            long v168;
            long v174;
            long v176;
            long v177;
            long v182;
            long v185;
            long v187;
            long v193;
            long v195;
            long v197;
            long v199;
            long v203;
            int v205;
            long v216;
            long v218;
            long v221;
            long v227;
            long v230;
            long v236;
            long v239;
            long v241;
            long v247;
            long v249;
            long v250;
            long v251;
            long v253;
            byte v255;
            long v259;
            long v260;
            long v266;
            long v267;
            long v271;
            long v273;
            long v274;
            long v275;
            int v276;
            long v279;
            long v281;
            long v282;
            long v288;
            long v289;
            long v293;
            long v295;
            long v296;
            long v298;
            long v305;
            long v307;
            long v313;
            long v314;
            long v319;
            long v321;
            long v324;
            long v325;
            long v328;
            long v330;
            long v337;
            long v342;
            long v351;
            long v353;
            long v359;
            long v363;
            long v370;
            long v372;
            long v377;
            long v378;
            long v383;
            long v385;
            long v388;
            long v389;
            long v392;
            long v397;
            long v398;
            long v402;
            long v405;
            long v407;
            long v414;
            long v419;
            long v428;
            long v430;
            long v437;
            long v439;
            long v441;
            long v447;
            long v451;
            long v457;
            long v459;
            long v463;
            long v466;
            Object[] v472 = new Object[6];
            long v473;
            long v474;
            long v480;
            long v481;
            long v484;

        if (arg0 == 0) {
            // label LABEL_372:
            // label LABEL_373:
            // goto LABEL_375;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_373;
        }
        if (bf.class == 0) {
            // goto LABEL_375;
        }
        if ((arg0[1] instanceof bf) == 0) {
            // label LABEL_192:
            // label LABEL_193:
            // goto LABEL_373;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if (Long.class == 0) {
            // goto LABEL_375;
        }
        v13 = arg0[0] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_193;
        }
        if (Long.class == 0) {
            // goto LABEL_375;
        }
        if (self.longValue == 0) {
            // goto LABEL_375;
        }
        if (arg0[0] == 0) {
            // goto LABEL_372;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_375;
        }
        v16 = arg0[0].longValue();
        if (iQ.class == 0) {
            // goto LABEL_375;
        }
        if (iQ.a == 0) {
            // goto LABEL_375;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_375;
        }
        v20 = iQ.a ^ v16;
        if (((int)(NativeSupport.raw(34036, v473))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_375;
            }
            if (lookup == 0) {
                // goto LABEL_375;
            }
            v216 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_375;
            }
            // goto LABEL_375;
            if (Class.class == 0) {
                // goto LABEL_375;
            }
            v218 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_375;
            }
            v221 = env;
            NativeSupport.raw(a1, v218, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_375;
            }
            v218[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_375;
            }
            v218[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_375;
            }
            v227 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_375;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_375;
            }
            if (self.findStatic == 0) {
                // goto LABEL_375;
            }
            v474 = v216.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_375;
            }
            // goto LABEL_375;
            if (Class.class == 0) {
                // goto LABEL_375;
            }
            v230 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_375;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_375;
            }
            v236 = GetStaticObjectField(Long.class);
            v230[0] = v236;
            v230[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_375;
            }
            v239 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_375;
            }
            if (Object.class == 0) {
                // goto LABEL_375;
            }
            v241 = new Object[3];
            v241[0] = v216;
            v241[1] = "\u00ea";
            v241[2] = v239;
            if (InternalUtil.class == 0) {
                // goto LABEL_375;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_375;
            }
            v473 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_375;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_375;
            }
            v473 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_375;
            }
            v247 = NewGlobalRef(v473);
            v473 = sub_46EF4360ED20(a1, 34036, v247);
        }
        if (Object.class == 0) {
            // goto LABEL_375;
        }
        v22 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_375;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_375;
        }
        v27 = Long.valueOf();
        v22[0] = v27;
        if (NativeSupport.hasException()) {
            // goto LABEL_375;
        }
        v28 = Long.valueOf();
        v22[1] = v28;
        if (NativeSupport.hasException()) {
            // goto LABEL_375;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_375;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_375;
        }
        v32 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_375;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_375;
        }
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_375;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_375;
            }
        }
        if (iQ.class == 0) {
            // goto LABEL_375;
        }
        if (self.y == 0) {
            // goto LABEL_375;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_375;
        }
        if (Set.class == 0) {
            // goto LABEL_375;
        }
        if (self.iterator == 0) {
            // goto LABEL_375;
        }
        if (self.y == 0) {
            // goto LABEL_372;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_375;
        }
        v36 = self.y.iterator();
        if (Iterator.class == 0) {
            // goto LABEL_375;
        }
        v484 = v20 ^ 0x2CBD94F8B203;
        while (1) {
            v480 = 0;
            if (self.hasNext == 0) {
                // goto LABEL_375;
            }
            if ((self.y.iterator()) == 0) {
                // goto LABEL_372;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_375;
            }
            if (((int)((int)(self.y.iterator().hasNext()))) == 0) {
                break;
            }
            if (self.next == 0) {
                // goto LABEL_375;
            }
            if (v36 == 0) {
                // goto LABEL_372;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_375;
            }
            if (wX.class == 0) {
                // goto LABEL_375;
            }
            if ((v36.next() instanceof wX) == 0) {
                // goto LABEL_192;
            }
            v481 = v36.next();
            if ((v20 <= 0) || (v32 != 0)) {
                // goto LABEL_132;
            }
            if (((int)(NativeSupport.raw(34037, v473))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_224;
                }
                if (lookup == 0) {
                    // goto LABEL_224;
                }
                v45 = Object.lookup();
                // goto LABEL_224;
                v47 = env;
                if (Class.class == 0) {
                    // goto LABEL_229;
                }
                v48 = NativeSupport.raw(a1, 3, Class.class, 0);
                v47 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_229;
                }
                NativeSupport.raw(a1, v48, 0, MethodHandles.Lookup.class);
                v47 = env;
                if (String.class == 0) {
                    // goto LABEL_229;
                }
                NativeSupport.raw(a1, v48, 1, String.class);
                v47 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_229;
                }
                NativeSupport.raw(a1, v48, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_224;
                }
                v55 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_224;
                }
                // goto LABEL_224;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_224;
                }
                v57 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_410;
                }
                v459 = NativeSupport.raw(a1, aBxes);
                v45.findStatic();
                // goto LABEL_224;
                v47 = env;
                if (Class.class == 0) {
                    // goto LABEL_229;
                }
                v61 = NativeSupport.raw(a1, 4, Class.class, 0, v459, v55);
                v47 = env;
                if (Object.class == 0) {
                    // goto LABEL_229;
                }
                NativeSupport.raw(a1, v61, 0, Object.class);
                v61[1] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_224;
                }
                v67 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_409:
                    v249 = NativeSupport.raw(a1);
                    // goto LABEL_230;
                }
                v69 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v61[2] = v69;
                v61[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_224;
                }
                v72 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_224;
                }
                v47 = env;
                if (Object.class == 0) {
                    // goto LABEL_229;
                }
                v74 = NativeSupport.raw(a1, 3, Object.class, 0, v61);
                v74[0] = v45;
                v74[1] = "\u00d8";
                v74[2] = v72;
                if (InternalUtil.class == 0) {
                    // goto LABEL_224;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_224;
                }
                v473 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_224;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_224;
                }
                v473 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_224;
                }
                v80 = NewGlobalRef(v473);
                v473 = sub_46EF4360ED20(a1, 34037, v80);
            }
            v82 = env;
            if (Object.class == 0) {
                // goto LABEL_283;
            }
            v83 = NativeSupport.raw(a1, 4, Object.class, 0);
            v83[0] = arg0[1];
            v83[1] = v481;
            if (Long.class == 0) {
                // goto LABEL_225;
            }
            if (Long.class == 0) {
                // goto LABEL_225;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_225;
            }
            v89 = Long.valueOf();
            v83[2] = v89;
            if (NativeSupport.hasException()) {
                // goto LABEL_224;
            }
            v90 = Long.valueOf();
            v83[3] = v90;
            if (NativeSupport.hasException()) {
                // goto LABEL_224;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_225;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_225;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_225;
            }
            v94 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_224;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_224;
            }
            if (((int)(NativeSupport.raw(34038, v473))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_224;
                }
                if (lookup == 0) {
                    // goto LABEL_224;
                }
                v96 = Object.lookup();
                // goto LABEL_224;
                v47 = env;
                if (Class.class == 0) {
                    // goto LABEL_229;
                }
                v98 = NativeSupport.raw(a1, 3, Class.class, 0);
                v47 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_229;
                }
                NativeSupport.raw(a1, v98, 0, MethodHandles.Lookup.class);
                v47 = env;
                if (String.class == 0) {
                    // goto LABEL_229;
                }
                NativeSupport.raw(a1, v98, 1, String.class);
                v47 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_229;
                }
                NativeSupport.raw(a1, v98, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_224;
                }
                v105 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_224;
                }
                // goto LABEL_224;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_224;
                }
                v57 = env;
                if (self.findStatic == 0) {
                    // label LABEL_410:
                    v249 = NativeSupport.raw(a1);
                    // label LABEL_230:
                    v253 = env;
                    if ((NativeSupport.raw(a1, v249, Pl.class)) == 0) {
                        if ((v249 instanceof Pl) == 0) {
                            // goto LABEL_379;
                        }
                        // goto LABEL_307;
                    }
                    // label LABEL_232:
                    if (((int)(NativeSupport.raw(34039, v473))) != 0) {
                        // goto LABEL_233;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_251;
                    }
                    if (lookup == 0) {
                        // goto LABEL_251;
                    }
                    v273 = Object.lookup();
                    // goto LABEL_251;
                    v259 = env;
                    if (Class.class == 0) {
                        // goto LABEL_303;
                    }
                    v298 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v259 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_303;
                    }
                    NativeSupport.raw(a1, v298, 0, MethodHandles.Lookup.class);
                    v259 = env;
                    if (String.class == 0) {
                        // goto LABEL_303;
                    }
                    NativeSupport.raw(a1, v298, 1, String.class);
                    v259 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_303;
                    }
                    NativeSupport.raw(a1, v298, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_251;
                    }
                    v305 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_251;
                    }
                    // goto LABEL_251;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_251;
                    }
                    v307 = env;
                    if (self.findStatic == 0) {
                        v274 = NativeSupport.raw(a1);
                        // goto LABEL_304;
                    }
                    v463 = NativeSupport.raw(a1, aBxes);
                    v273.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_251;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_421;
                    }
                    v313 = env;
                    if (Class.class == 0) {
                        // goto LABEL_433;
                    }
                    v314 = NativeSupport.raw(a1, 3, Class.class, 0, v463, v305);
                    v313 = env;
                    if (Object.class == 0) {
                        // goto LABEL_433;
                    }
                    NativeSupport.raw(a1, v314, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_302;
                    }
                    v319 = env;
                    if (Long.TYPE != 0) {
                        v321 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v314[1] = v321;
                        v314[2] = Long.TYPE;
                        // label LABEL_302:
                        // goto LABEL_434;
                        v313 = env;
                        v441 = NativeSupport.raw(a1, 3, Object.class, 0, v314);
                        v441[0] = v273;
                        v441[1] = "\u00ea";
                        v441[2] = v324;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_302;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_302;
                        }
                        v473 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_302;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_302;
                        }
                        v473 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_302;
                        }
                        v447 = NewGlobalRef(v473);
                        v473 = sub_46EF4360ED20(a1, 34039, v447);
                        // label LABEL_233:
                        v259 = env;
                        v260 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v260[0] = v249;
                        v266 = Long.valueOf();
                        v260[1] = v266;
                        v267 = Long.valueOf();
                        v260[2] = v267;
                        v271 = InternalUtil.invokeSpread();
                        if (v271 != 0) {
                            Throw();
                            // goto LABEL_251;
                        }
                        v437 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_251;
                        v274 = NativeSupport.raw(a1);
                        // label LABEL_304:
                        v279 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_378;
                        }
                        v255 = NativeSupport.raw(a1, v274, Pl.class);
                        // label LABEL_306:
                        if (v255 == 0) {
                            // goto LABEL_379;
                        }
                        // label LABEL_307:
                        // label LABEL_308:
                        if (((int)(NativeSupport.raw(34040, v473))) != 0) {
                            // goto LABEL_361;
                        }
                        v328 = Object.lookup();
                        v330 = new Class[3];
                        v330[0] = MethodHandles.Lookup.class;
                        v330[1] = String.class;
                        v330[2] = MethodType.class;
                        v337 = MethodType.methodType();
                        v328.findStatic();
                        v342 = new Class[3];
                        v342[0] = Object.class;
                        v342[1] = Long.TYPE;
                        v342[2] = Long.TYPE;
                        v351 = MethodType.methodType();
                        v353 = new Object[3];
                        v353[0] = v328;
                        v353[1] = "\u00ea";
                        v353[2] = v351;
                        v473 = InternalUtil.invokeMethodHandle();
                        v473 = InternalUtil.spreadOf();
                        v359 = NewGlobalRef(v473);
                        // label LABEL_408:
                        v473 = sub_46EF4360ED20(a1, 34040, v359);
                        // goto LABEL_361;
                        // label LABEL_375:
                        if (0 != 0) {
                            PopLocalFrame(0);
                        }
                        return false;
                        // label LABEL_251:
                        v274 = NativeSupport.exceptionOccurred();
                        // goto LABEL_304;
                        // label LABEL_303:
                        v274 = NativeSupport.raw(a1);
                        // goto LABEL_304;
                        // label LABEL_433:
                        v325 = NativeSupport.raw(a1);
                    } else {
                        v325 = NativeSupport.raw(a1);
                    }
                    // label LABEL_434:
                    if ((v325 instanceof Pl) == 0) {
                        // goto LABEL_446;
                    }
                    // goto LABEL_308;
                    // label LABEL_246:
                    NativeSupport.raw(a1);
                    // goto LABEL_247;
                }
                NativeSupport.raw(a1, aBxes);
                v96.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_224;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_224;
                }
                v67 = env;
                if (Boolean.TYPE == 0) {
                    // goto LABEL_409;
                }
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v47 = env;
                // label LABEL_229:
                v249 = NativeSupport.raw(a1);
                // goto LABEL_230;
                NativeSupport.raw(a1, v113, 0, v114);
                if (Long.class == 0) {
                    // goto LABEL_224;
                }
                v67 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_409;
                }
                v119 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v113[1] = v119;
                v113[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_224;
                }
                v122 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_224;
                }
                v47 = env;
                if (Object.class == 0) {
                    // goto LABEL_229;
                }
                v124 = NativeSupport.raw(a1, 3, Object.class, 0, v113, v105);
                v124[0] = v96;
                v124[1] = "\u00ea";
                v124[2] = v122;
                // label LABEL_224:
                v249 = NativeSupport.exceptionOccurred();
                // goto LABEL_230;
                v130 = NewGlobalRef(v473);
                v473 = sub_46EF4360ED20(a1, 34038, v130);
            }
            v82 = env;
            if (Object.class == 0) {
                // label LABEL_283:
                v250 = NativeSupport.raw(a1);
                // label LABEL_226:
                v253 = env;
                if ((NativeSupport.raw(a1, v250, Pl.class)) != 0) {
                    // goto LABEL_232;
                }
                v255 = v250 instanceof Pl;
                // goto LABEL_306;
                // goto LABEL_246;
            }
            v132 = NativeSupport.raw(a1, 3, Object.class, 0, v83);
            v132[0] = v325;
            if (Long.class == 0) {
                // goto LABEL_225;
            }
            if (Long.class == 0) {
                // goto LABEL_225;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_225;
            }
            v138 = Long.valueOf();
            v132[1] = v138;
            if (NativeSupport.hasException()) {
                // goto LABEL_224;
            }
            v139 = Long.valueOf();
            v132[2] = v139;
            if (NativeSupport.hasException()) {
                // goto LABEL_224;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_225;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_225;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_225;
            }
            v143 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_224;
            }
            // label LABEL_225:
            v250 = NativeSupport.exceptionOccurred();
            // goto LABEL_226;
            if (NativeSupport.hasException()) {
                // goto LABEL_224;
            }
            if (((int)((int)(v143.method()))) != 0) {
                // label LABEL_132:
                if (Object.class == 0) {
                    // goto LABEL_261;
                }
                // goto LABEL_261;
                if (Long.class == 0) {
                    // goto LABEL_261;
                }
                if (Long.class == 0) {
                    // goto LABEL_261;
                }
                v149 = env;
                if (Long.valueOf == 0) {
                    // goto LABEL_254;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_261;
                }
                v151 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+4);
                v484[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_261;
                }
                if (v481 == 0) {
                    // goto LABEL_259;
                }
                v481[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_261;
                }
                if (arg0[1] == 0) {
                    // label LABEL_259:
                    v174 = env;
                    if (NullPointerException.class != 0) {
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_261:
                        v275 = NativeSupport.exceptionOccurred();
                    } else {
                        // label LABEL_282:
                        v275 = NativeSupport.raw(a1);
                    }
                    // label LABEL_262:
                    v279 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_378;
                    }
                    if ((NativeSupport.raw(a1, v275, Pl.class)) == 0) {
                        // goto LABEL_379;
                    }
                    if (((int)(NativeSupport.raw(34045, v473))) != 0) {
                        // goto LABEL_265;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_281;
                    }
                    if (lookup == 0) {
                        // goto LABEL_281;
                    }
                    v295 = Object.lookup();
                    // goto LABEL_281;
                    v281 = env;
                    if (Class.class == 0) {
                        // goto LABEL_356;
                    }
                    v363 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v281 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_356;
                    }
                    NativeSupport.raw(a1, v363, 0, MethodHandles.Lookup.class);
                    v281 = env;
                    if (String.class == 0) {
                        // goto LABEL_356;
                    }
                    NativeSupport.raw(a1, v363, 1, String.class);
                    v281 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_356;
                    }
                    NativeSupport.raw(a1, v363, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_281;
                    }
                    v370 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_281;
                    }
                    // goto LABEL_281;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_281;
                    }
                    v372 = env;
                    if (self.findStatic == 0) {
                        v296 = NativeSupport.raw(a1);
                        // goto LABEL_357;
                    }
                    v466 = NativeSupport.raw(a1, aBxes);
                    v295.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_281;
                    }
                    v377 = env;
                    if (Class.class == 0) {
                        // goto LABEL_443;
                    }
                    v378 = NativeSupport.raw(a1, 3, Class.class, 0, v466, v370);
                    v377 = env;
                    if (Object.class == 0) {
                        // goto LABEL_443;
                    }
                    NativeSupport.raw(a1, v378, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_355;
                    }
                    v383 = env;
                    if (Long.TYPE != 0) {
                        v385 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v378[1] = v385;
                        v378[2] = Long.TYPE;
                        // label LABEL_355:
                        // goto LABEL_444;
                        v377 = env;
                        v451 = NativeSupport.raw(a1, 3, Object.class, 0, v378);
                        v451[0] = v295;
                        v451[1] = "\u00ea";
                        v451[2] = v388;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_355;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_355;
                        }
                        v473 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_355;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_355;
                        }
                        v473 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_355;
                        }
                        v457 = NewGlobalRef(v473);
                        v473 = sub_46EF4360ED20(a1, 34045, v457);
                        // label LABEL_265:
                        v281 = env;
                        v282 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v282[0] = v275;
                        v288 = Long.valueOf();
                        v282[1] = v288;
                        v289 = Long.valueOf();
                        v282[2] = v289;
                        v293 = InternalUtil.invokeSpread();
                        if (v293 != 0) {
                            Throw();
                            // goto LABEL_281;
                        }
                        v439 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_281;
                        v296 = NativeSupport.raw(a1);
                        // label LABEL_357:
                        v279 = env;
                        if ((NativeSupport.raw(a1, v296, Pl.class)) != 0) {
                            // goto LABEL_360;
                        }
                        // label LABEL_379:
                        Throw(v296);
                        // goto LABEL_375;
                        // label LABEL_378:
                        NativeSupport.raw(a1);
                        // goto LABEL_379;
                        // label LABEL_281:
                        v296 = NativeSupport.exceptionOccurred();
                        // goto LABEL_357;
                        // label LABEL_356:
                        v296 = NativeSupport.raw(a1);
                        // goto LABEL_357;
                        // label LABEL_443:
                        v389 = NativeSupport.raw(a1);
                    } else {
                        v389 = NativeSupport.raw(a1);
                    }
                    // label LABEL_444:
                    if ((v389 instanceof Pl) != 0) {
                        // label LABEL_360:
                        if (((int)(NativeSupport.raw(34047, v473))) != 0) {
                            // label LABEL_361:
                            v392 = new Object[3];
                            v392[0] = v389;
                            v397 = Long.valueOf();
                            v392[1] = v397;
                            v398 = Long.valueOf();
                            v392[2] = v398;
                            v402 = InternalUtil.invokeSpread();
                            if (v402 == 0) {
                                // goto LABEL_372;
                            }
                            Throw();
                            // goto LABEL_375;
                        }
                        v405 = Object.lookup();
                        v407 = new Class[3];
                        v407[0] = MethodHandles.Lookup.class;
                        v407[1] = String.class;
                        v407[2] = MethodType.class;
                        v414 = MethodType.methodType();
                        v405.findStatic();
                        v419 = new Class[3];
                        v419[0] = Object.class;
                        v419[1] = Long.TYPE;
                        v419[2] = Long.TYPE;
                        v428 = MethodType.methodType();
                        v430 = new Object[3];
                        v430[0] = v405;
                        v430[1] = "\u00ea";
                        v430[2] = v428;
                        v473 = InternalUtil.invokeMethodHandle();
                        v473 = InternalUtil.spreadOf();
                        v359 = NewGlobalRef(v473);
                        // goto LABEL_408;
                        // goto LABEL_375;
                    }
                    // label LABEL_446:
                    Throw(v389);
                    // goto LABEL_375;
                    // label LABEL_421:
                    v251 = NativeSupport.exceptionOccurred();
                    // label LABEL_247:
                    // goto LABEL_379;
                }
                arg0[1][0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_261;
                }
                if (((int)(NativeSupport.raw(34043, v473))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_261;
                    }
                    if (lookup == 0) {
                        // goto LABEL_261;
                    }
                    v157 = Object.lookup();
                    // goto LABEL_261;
                    v149 = env;
                    if (Class.class == 0) {
                        // goto LABEL_254;
                    }
                    v159 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v149 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_254;
                    }
                    NativeSupport.raw(a1, v159, 0, MethodHandles.Lookup.class);
                    v149 = env;
                    if (String.class == 0) {
                        // goto LABEL_254;
                    }
                    NativeSupport.raw(a1, v159, 1, String.class);
                    v149 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_254;
                    }
                    NativeSupport.raw(a1, v159, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_261;
                    }
                    v166 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_261;
                    }
                    // goto LABEL_261;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_261;
                    }
                    v168 = env;
                    if (self.findStatic == 0) {
                        v275 = NativeSupport.raw(a1);
                        // goto LABEL_262;
                    }
                    NativeSupport.raw(a1, aBxes);
                    v480 = v157.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_261;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_261;
                    }
                    v174 = env;
                    if (Boolean.TYPE == 0) {
                        // goto LABEL_282;
                    }
                    NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                    v149 = env;
                    // label LABEL_254:
                    v275 = NativeSupport.raw(a1);
                    // goto LABEL_262;
                    NativeSupport.raw(a1, v176, 0, v177);
                    if (Long.class == 0) {
                        // goto LABEL_261;
                    }
                    v174 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_282;
                    }
                    v182 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v176[1] = v182;
                    v176[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_261;
                    }
                    v185 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_261;
                    }
                    v149 = env;
                    if (Object.class == 0) {
                        // goto LABEL_254;
                    }
                    v187 = NativeSupport.raw(a1, 3, Object.class, 0, v176, v166);
                    v187[0] = v157;
                    v187[1] = "\u00ea";
                    v187[2] = v185;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_261;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_261;
                    }
                    v473 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_261;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_261;
                    }
                    v473 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_261;
                    }
                    v193 = NewGlobalRef(v473);
                    v473 = sub_46EF4360ED20(a1, 34043, v193);
                }
                v149 = env;
                if (Object.class == 0) {
                    // goto LABEL_254;
                }
                v195 = NativeSupport.raw(a1, 3, Object.class, 0);
                v195[0] = v402;
                if (Long.class == 0) {
                    // goto LABEL_261;
                }
                v197 = Long.valueOf();
                v195[1] = v197;
                if (NativeSupport.hasException()) {
                    // goto LABEL_261;
                }
                if (Long.class == 0) {
                    // goto LABEL_261;
                }
                v199 = Long.valueOf();
                v195[2] = v199;
                if (NativeSupport.hasException()) {
                    // goto LABEL_261;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_261;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_261;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_261;
                }
                v203 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_261;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_261;
                }
                if (self.booleanValue == 0) {
                    // goto LABEL_261;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_261;
                }
                if (v32 != 0) {
                    v276 = (int)(v203.booleanValue());
                    // goto LABEL_256;
                }
                if (((int)v32) != 0) {
                    if (0 != 0) {
                        PopLocalFrame(0);
                    }
                    return false;
                }
            }
            if (0 >= 0xFF) {
            } else {
                v205 = 0 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_375;
            }
        }
        // label LABEL_256:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

     boolean A(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef3b422770  (([Ljava/lang/Object;)Z)
    // lift confidence: low
     boolean E(Object[] arg0) {
            byte v11;
            long v26;
            long v28;
            long v33;
            long v34;
            long v38;
            long v40;
            long v45;
            long v46;
            long v50;
            byte v57;
            long v62;
            long v65;
            long v67;
            long v70;
            long v76;
            long v79;
            long v85;
            long v88;
            long v90;
            long v96;
            long v98;
            long v100;
            long v103;
            long v108;
            long v114;
            long v121;
            long v123;
            long v127;
            long v130;
            long v131;
            long v132;
            long v134;
            long v136;
            long v137;
            long v143;
            long v144;
            long v148;
            long v149;
            long v151;
            long v153;
            long v156;
            long v157;
            long v161;
            long v162;
            long v168;
            long v169;
            long v173;
            long v175;
            long v176;
            byte v177;
            long v179;
            long v182;
            long v186;
            long v188;
            long v193;
            long v194;
            long v199;
            long v201;
            long v204;
            long v206;
            long v212;
            long v215;
            long v216;
            long v222;
            long v223;
            long v227;
            long v229;
            long v230;
            long v233;
            long v236;
            long v240;
            long v242;
            long v248;
            long v249;
            long v254;
            long v256;
            long v259;
            long v261;
            long v267;
            long v270;
            long v275;
            long v276;
            long v280;
            long v284;
            long v286;
            long v293;
            long v298;
            long v307;
            long v309;
            long v315;
            long v317;
            long v324;
            long v326;
            long v332;
            long v333;
            long v338;
            long v340;
            long v343;
            long v345;
            long v351;
            long v353;
            long v359;
            long v360;
            long v364;
            long v366;
            long v368;
            long v374;
            long v381;
            long v383;
            long v390;
            long v393;
            long v395;
            long v401;
            long v403;
            long v409;
            long v410;
            long v414;
            long v420;
            long v421;
            long v424;
            long v426;
            long v433;
            long v438;
            long v447;
            long v449;
            long v455;
            long v459;
            long v461;
            long v467;
            long v472;
            long v478;
            long v481;
            long v483;
            long v489;
            long v492;
            long v497;
            long v498;
            long v499;
            long v502;
            long v504;
            long v511;
            long v516;
            long v525;
            long v527;
            long v536;
            long v538;
            long v540;
            long v544;
            long v546;
            long v548;
            long v554;
            long v556;
            long v559;
            long v563;
            long v567;
            long v568;
            long v569;
            long v570;
            long v571;
            long v572;

        v570 = 3;
        if (arg0 == 0) {
            // goto LABEL_275;
        }
        if (arg0.length <= 3) {
            // label LABEL_3:
            // goto LABEL_276;
        }
        v11 = arg0[3] instanceof Long;
        if (v11 == 0) {
            // label LABEL_69:
            // goto LABEL_276;
        }
        if (arg0[3] == 0) {
            // goto LABEL_275;
        }
        v569 = arg0[3].longValue();
        v570 = 1;
        if (arg0 == 0) {
            // goto LABEL_275;
        }
        if ((((int)v570) >= arg0.length) || (((int)v570) < 0)) {
            // goto LABEL_3;
        }
        v569 = arg0[v570];
        if ((v569 instanceof wX) == 0) {
            // label LABEL_70:
            // goto LABEL_69;
        }
        v570 = 0;
        if ((((int)v570) >= arg0.length) || (((int)v570) < 0)) {
            // goto LABEL_3;
        }
        v569 = arg0[v570];
        if ((v569 instanceof bf) == 0) {
            // goto LABEL_70;
        }
        v26 = iQ.a ^ v569;
        if (((int)(NativeSupport.raw(34041, v567))) == 0) {
            v65 = Object.lookup();
            return false;
            v67 = new Class[3];
            v70 = env;
            NativeSupport.raw(a1, v67, 0, MethodHandles.Lookup.class);
            v67[1] = String.class;
            v67[2] = MethodType.class;
            v76 = MethodType.methodType();
            v572 = v65.findStatic();
            return false;
            v79 = new Class[2];
            v85 = GetStaticObjectField(Long.class);
            v79[0] = v85;
            v79[1] = Long.TYPE;
            v88 = MethodType.methodType();
            v90 = new Object[3];
            v90[0] = v65;
            v90[1] = "\u00ea";
            v90[2] = v88;
            v567 = InternalUtil.invokeMethodHandle();
            v567 = InternalUtil.spreadOf();
            v96 = NewGlobalRef(v567);
            v567 = sub_46EF4360ED20(a1, 34041, v96);
        }
        v28 = new Object[2];
        v33 = Long.valueOf();
        v28[0] = v33;
        v34 = Long.valueOf();
        v28[1] = v34;
        v38 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(34042, v567))) == 0) {
            v98 = Object.lookup();
            return false;
            v100 = new Class[3];
            v103 = env;
            NativeSupport.raw(a1, v100, 0, MethodHandles.Lookup.class);
            v100[1] = String.class;
            v100[2] = MethodType.class;
            v108 = MethodType.methodType();
            v98.findStatic();
            return false;
            v114 = new Class[3];
            v114[0] = Object.class;
            v114[1] = Long.TYPE;
            v114[2] = Long.TYPE;
            v121 = MethodType.methodType();
            v123 = new Object[3];
            v123[0] = v98;
            v123[1] = "\u00d8";
            v123[2] = v121;
            v567 = InternalUtil.invokeMethodHandle();
            v567 = InternalUtil.spreadOf();
            v127 = NewGlobalRef(v567);
            v567 = sub_46EF4360ED20(a1, 34042, v127);
        }
        v40 = new Object[3];
        v40[0] = v569;
        v45 = Long.valueOf();
        v40[1] = v45;
        v46 = Long.valueOf();
        v40[2] = v46;
        v50 = InternalUtil.invokeSpread();
        if (v38 == 0) {
            if (self == 0) {
                v151 = env;
                if (NullPointerException.class == 0) {
                    v149 = NativeSupport.raw(a1);
                    // goto LABEL_161;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_152;
                }
            }
            v568 = self.f;
            if (((int)v568) == 0) {
                return false;
            }
            // goto LABEL_45;
            // goto LABEL_130;
            // label LABEL_152:
            v132 = NativeSupport.exceptionOccurred();
            v153 = env;
            if ((NativeSupport.raw(a1, v132, Pl.class)) == 0) {
                if ((v132 instanceof Pl) == 0) {
                    // goto LABEL_466;
                }
                // label LABEL_263:
                // label LABEL_264:
                if (((int)(NativeSupport.raw(34046, v567))) == 0) {
                    v284 = Object.lookup();
                    return false;
                    v286 = new Class[3];
                    v286[0] = MethodHandles.Lookup.class;
                    v286[1] = String.class;
                    v286[2] = MethodType.class;
                    v293 = MethodType.methodType();
                    return false;
                    v284.findStatic();
                    return false;
                    v298 = new Class[3];
                    v298[0] = Object.class;
                    v298[1] = Long.TYPE;
                    v298[2] = Long.TYPE;
                    v307 = MethodType.methodType();
                    v309 = new Object[3];
                    v309[0] = v284;
                    v309[1] = "\u00ea";
                    v309[2] = v307;
                    v567 = InternalUtil.invokeMethodHandle();
                    v567 = InternalUtil.spreadOf();
                    v315 = NewGlobalRef(v567);
                    v567 = sub_46EF4360ED20(a1, 34046, v315);
                }
                v270 = new Object[3];
                v270[0] = v132;
                v275 = Long.valueOf();
                v270[1] = v275;
                v276 = Long.valueOf();
                v270[2] = v276;
                v280 = InternalUtil.invokeSpread();
                if (v280 != 0) {
                    // label LABEL_502:
                    v499 = env;
                    // goto LABEL_467;
                }
                // goto LABEL_275;
            }
            // goto LABEL_163;
            // goto LABEL_177;
            v149 = NativeSupport.exceptionOccurred();
            // label LABEL_161:
            v153 = env;
            if ((NativeSupport.raw(a1, v149, Pl.class)) == 0) {
                v177 = v149 instanceof Pl;
                // label LABEL_262:
                if (v177 == 0) {
                    // goto LABEL_466;
                }
                // goto LABEL_263;
            }
            // label LABEL_163:
            if (((int)(NativeSupport.raw(34044, v567))) != 0) {
                // goto LABEL_164;
            }
            // label LABEL_182:
            v176 = NativeSupport.exceptionOccurred();
            // label LABEL_260:
            v134 = env;
            if (Pl.class == 0) {
                // goto LABEL_465;
            }
            v177 = NativeSupport.raw(a1, v176, Pl.class);
            // goto LABEL_262;
            v161 = env;
            if (Class.class == 0) {
                // goto LABEL_259;
            }
            v233 = NativeSupport.raw(a1, 3, Class.class, 0);
            v161 = env;
            // label LABEL_259:
            v176 = NativeSupport.raw(a1);
            // goto LABEL_260;
            NativeSupport.raw(a1, v233, 2, v236);
            if (methodType == 0) {
                // goto LABEL_182;
            }
            v240 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_182;
            }
            // goto LABEL_182;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_182;
            }
            v242 = env;
            if (self.findStatic == 0) {
                v176 = NativeSupport.raw(a1);
                // goto LABEL_260;
            }
            v556 = NativeSupport.raw(a1, aBxes);
            v175.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_182;
            }
            if (Pl.class == 0) {
                // goto LABEL_510;
            }
            v248 = env;
            v249 = NativeSupport.raw(a1, 3, Class.class, 0, v556, v240, MethodHandles.Lookup.class);
            v248 = env;
            NativeSupport.raw(a1, v249, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_258;
            }
            v254 = env;
            if (Long.TYPE == 0) {
                v267 = NativeSupport.raw(a1);
                // goto LABEL_530;
            }
            v256 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v249[1] = v256;
            v249[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_258;
            }
            v259 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_258;
            }
            v248 = env;
            v261 = NativeSupport.raw(a1, 3, Object.class, 0, v249);
            v261[0] = v175;
            v261[1] = "\u00ea";
            v261[2] = v259;
            v567 = InternalUtil.invokeMethodHandle();
            v567 = InternalUtil.spreadOf();
            v546 = NewGlobalRef(v567);
            v567 = sub_46EF4360ED20(a1, 34044, v546);
            // label LABEL_164:
            v161 = env;
            v162 = NativeSupport.raw(a1, 3, Object.class, 0, v40);
            v162[0] = v149;
            v168 = Long.valueOf();
            v162[1] = v168;
            v169 = Long.valueOf();
            v162[2] = v169;
            v173 = InternalUtil.invokeSpread();
            if (v173 != 0) {
                Throw();
            } else {
                v540 = env;
                if (NullPointerException.class == 0) {
                    v176 = NativeSupport.raw(a1);
                    // goto LABEL_260;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_182;
            // goto LABEL_259;
            // label LABEL_258:
            v267 = NativeSupport.exceptionOccurred();
            // label LABEL_530:
            if ((v267 instanceof Pl) == 0) {
                // goto LABEL_536;
            }
            // goto LABEL_264;
            v267 = NativeSupport.raw(a1);
            // goto LABEL_530;
            // label LABEL_177:
            NativeSupport.raw(a1);
            // label LABEL_178:
            // goto LABEL_466;
        }
        if (self == 0) {
            // label LABEL_130:
            v130 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_233;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_132;
            }
        }
        // label LABEL_45:
        if (iQ.class == 0) {
            // goto LABEL_132;
        }
        if (self.y == 0) {
            // goto LABEL_132;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_132;
        }
        if (Set.class == 0) {
            // goto LABEL_132;
        }
        if (self.contains == 0) {
            // goto LABEL_132;
        }
        if (v267.y == 0) {
            v130 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_132;
            // label LABEL_233:
            v131 = NativeSupport.raw(a1);
            // label LABEL_133:
            v134 = env;
            if (Pl.class == 0) {
                // goto LABEL_465;
            }
            if ((NativeSupport.raw(a1, v131, Pl.class)) == 0) {
                // goto LABEL_466;
            }
            if (((int)(NativeSupport.raw(34048, v567))) != 0) {
                // label LABEL_136:
                v136 = env;
                v137 = NativeSupport.raw(a1, 3, Object.class, 0, v40);
                v137[0] = v131;
                v143 = Long.valueOf();
                v137[1] = v143;
                v144 = Long.valueOf();
                v137[2] = v144;
                v148 = InternalUtil.invokeSpread();
                if (v148 != 0) {
                    Throw();
                } else {
                    v538 = env;
                    if (NullPointerException.class == 0) {
                        v157 = NativeSupport.raw(a1);
                        // goto LABEL_210;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_159;
                // goto LABEL_209;
            }
            // label LABEL_159:
            v157 = NativeSupport.exceptionOccurred();
            // label LABEL_210:
            v134 = env;
            if (Pl.class == 0) {
                // goto LABEL_465;
            }
            if ((NativeSupport.raw(a1, v157, Pl.class)) == 0) {
                // goto LABEL_466;
            }
            // goto LABEL_213;
            v136 = env;
            if (Class.class == 0) {
                // goto LABEL_209;
            }
            v179 = NativeSupport.raw(a1, 3, Class.class, 0);
            v136 = env;
            // label LABEL_209:
            v157 = NativeSupport.raw(a1);
            // goto LABEL_210;
            NativeSupport.raw(a1, v179, 2, v182);
            if (methodType == 0) {
                // goto LABEL_159;
            }
            v186 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_159;
            }
            // goto LABEL_159;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_159;
            }
            v188 = env;
            if (self.findStatic == 0) {
                v157 = NativeSupport.raw(a1);
                // goto LABEL_210;
            }
            v554 = NativeSupport.raw(a1, aBxes);
            v156.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_159;
            }
            v193 = env;
            v194 = NativeSupport.raw(a1, 3, Class.class, 0, v554, v186, MethodHandles.Lookup.class);
            v193 = env;
            NativeSupport.raw(a1, v194, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_208;
            }
            v199 = env;
            if (Long.TYPE == 0) {
                v212 = NativeSupport.raw(a1);
                // goto LABEL_514;
            }
            v201 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v194[1] = v201;
            v194[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_208;
            }
            v204 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_208;
            }
            v193 = env;
            v206 = NativeSupport.raw(a1, 3, Object.class, 0, v194);
            v206[0] = v156;
            v206[1] = "\u00ea";
            v206[2] = v204;
            v567 = InternalUtil.invokeMethodHandle();
            v567 = InternalUtil.spreadOf();
            v544 = NewGlobalRef(v567);
            v567 = sub_46EF4360ED20(a1, 34048, v544);
            // goto LABEL_136;
            // label LABEL_208:
            v212 = NativeSupport.exceptionOccurred();
            // label LABEL_514:
            if ((v212 instanceof Pl) == 0) {
                // goto LABEL_536;
            }
            // label LABEL_213:
            if (((int)(NativeSupport.raw(34049, v567))) != 0) {
                // label LABEL_214:
                v215 = env;
                if (Object.class == 0) {
                    // goto LABEL_454;
                }
                v216 = NativeSupport.raw(a1, 3, Object.class, 0);
                v216[0] = v212;
                if (Long.class == 0) {
                    // goto LABEL_230;
                }
                if (Long.class == 0) {
                    // goto LABEL_230;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_230;
                }
                v222 = Long.valueOf();
                v216[1] = v222;
                if (NativeSupport.hasException()) {
                    // goto LABEL_230;
                }
                v223 = Long.valueOf();
                v216[2] = v223;
                if (NativeSupport.hasException()) {
                    // goto LABEL_230;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_230;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_230;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_230;
                }
                v227 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_230;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_230;
                }
                if (v227 != 0) {
                    Throw();
                    // goto LABEL_230;
                }
                v381 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_230;
                // goto LABEL_524;
            }
            if (Object.class == 0) {
                // goto LABEL_230;
            }
            if (lookup == 0) {
                // goto LABEL_230;
            }
            v229 = Object.lookup();
            // goto LABEL_230;
            v215 = env;
            if (Class.class == 0) {
                // goto LABEL_454;
            }
            v317 = NativeSupport.raw(a1, 3, Class.class, 0);
            v215 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_454;
            }
            NativeSupport.raw(a1, v317, 0, MethodHandles.Lookup.class);
            v215 = env;
            if (String.class == 0) {
                // goto LABEL_454;
            }
            NativeSupport.raw(a1, v317, 1, String.class);
            v215 = env;
            if (MethodType.class == 0) {
                // goto LABEL_454;
            }
            NativeSupport.raw(a1, v317, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_230;
            }
            v324 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_230;
            }
            // goto LABEL_230;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_230;
            }
            v326 = env;
            if (self.findStatic == 0) {
                // goto LABEL_509;
            }
            v559 = NativeSupport.raw(a1, aBxes);
            v229.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_230;
            }
            v332 = env;
            v333 = NativeSupport.raw(a1, 3, Class.class, 0, v559, v324, MethodHandles.Lookup.class);
            v332 = env;
            NativeSupport.raw(a1, v333, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_331;
            }
            v338 = env;
            if (Long.TYPE == 0) {
                v351 = NativeSupport.raw(a1);
                // label LABEL_534:
                if ((v351 instanceof Pl) != 0) {
                    // goto LABEL_458;
                }
                // label LABEL_536:
                v499 = env;
                // goto LABEL_467;
            }
            v340 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v333[1] = v340;
            v333[2] = Long.TYPE;
            // label LABEL_331:
            // goto LABEL_534;
            v332 = env;
            v345 = NativeSupport.raw(a1, 3, Object.class, 0, v333);
            v345[0] = v229;
            v345[1] = "\u00ea";
            v345[2] = v343;
            v567 = InternalUtil.invokeMethodHandle();
            v567 = InternalUtil.spreadOf();
            v548 = NewGlobalRef(v567);
            v567 = sub_46EF4360ED20(a1, 34049, v548);
            // goto LABEL_214;
            // goto LABEL_331;
            v351 = NativeSupport.raw(a1);
            // goto LABEL_534;
            // goto LABEL_510;
            v212 = NativeSupport.raw(a1);
            // goto LABEL_514;
            // label LABEL_510:
            v132 = NativeSupport.exceptionOccurred();
            // goto LABEL_178;
        }
        v568 = v351.contains(&0xA5966AFECC6A45AA);
        if (NativeSupport.hasException()) {
            // label LABEL_132:
            v131 = NativeSupport.exceptionOccurred();
            // goto LABEL_133;
        }
        if (v38 != 0) {
            // label LABEL_53:
            if (((int)v568) == 0) {
                return false;
            }
            // goto LABEL_55;
        }
        if (v26 < 0) {
            // label LABEL_55:
            v571 = 2;
            if ((((int)v571) >= arg0.length) || (((int)v571) < 0)) {
            } else {
                v570 = arg0[v571];
                if (i9.class == 0) {
                    // label LABEL_393:
                    v421 = NativeSupport.exceptionOccurred();
                    // goto LABEL_395;
                }
                v57 = v570 instanceof i9;
                if (v57 != 0) {
                    if (fZ.class == 0) {
                        // goto LABEL_393;
                    }
                    if (fZ.class == 0) {
                        // goto LABEL_393;
                    }
                    v62 = env;
                    if (fZ.r == 0) {
                        v421 = NativeSupport.raw(a1);
                        // goto LABEL_395;
                    }
                    v568 = NativeSupport.raw(a1, fZ.class, fZ.r, Pl.class);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_393;
                    }
                    if (List.class == 0) {
                        // goto LABEL_393;
                    }
                    if (self.isEmpty == 0) {
                        // goto LABEL_393;
                    }
                    if (v568 != 0) {
                        v568 = (int)(v568.isEmpty());
                        return false;
                        // goto LABEL_393;
                    }
        }
            }
            v420 = env;
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // goto LABEL_393;
            v421 = NativeSupport.raw(a1);
            // label LABEL_395:
            v134 = env;
            if ((NativeSupport.raw(a1, v421, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(34060, v567))) == 0) {
                    v424 = Object.lookup();
                    return false;
                    v426 = new Class[3];
                    v426[0] = MethodHandles.Lookup.class;
                    v426[1] = String.class;
                    v426[2] = MethodType.class;
                    v433 = MethodType.methodType();
                    return false;
                    v424.findStatic();
                    return false;
                    v438 = new Class[3];
                    v438[0] = Object.class;
                    v438[1] = Long.TYPE;
                    v438[2] = Long.TYPE;
                    v447 = MethodType.methodType();
                    v449 = new Object[3];
                    v449[0] = v424;
                    v449[1] = "\u00ea";
                    v449[2] = v447;
                    v567 = InternalUtil.invokeMethodHandle();
                    v567 = InternalUtil.spreadOf();
                    v455 = NewGlobalRef(v567);
                    // label LABEL_496:
                    v567 = sub_46EF4360ED20(a1, 34060, v455);
                    // goto LABEL_459;
                }
                // goto LABEL_459;
            }
            // label LABEL_466:
            v499 = env;
            // label LABEL_467:
            NativeSupport.raw(a1, v421);
            return false;
            // label LABEL_465:
            NativeSupport.raw(a1);
            // goto LABEL_466;
        }
        if (((int)(NativeSupport.raw(34050, v567))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_230;
            }
            if (lookup == 0) {
                // goto LABEL_230;
            }
            v459 = Object.lookup();
            // goto LABEL_230;
            v215 = env;
            if (Class.class == 0) {
                // goto LABEL_454;
            }
            v461 = NativeSupport.raw(a1, 3, Class.class, 0);
            v215 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_454;
            }
            NativeSupport.raw(a1, v461, 0, MethodHandles.Lookup.class);
            v215 = env;
            if (String.class == 0) {
                // goto LABEL_454;
            }
            NativeSupport.raw(a1, v461, 1, String.class);
            v215 = env;
            if (MethodType.class == 0) {
                // goto LABEL_454;
            }
            NativeSupport.raw(a1, v461, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_230;
            }
            v467 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_230;
            }
            // goto LABEL_230;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_230;
            }
            v326 = env;
            if (self.findStatic == 0) {
                // goto LABEL_509;
            }
            v563 = NativeSupport.raw(a1, aBxes);
            v572 = v459.findStatic();
            // goto LABEL_230;
            v215 = env;
            if (Class.class == 0) {
                // goto LABEL_454;
            }
            v472 = NativeSupport.raw(a1, 3, Class.class, 0, v563, v467, MethodHandles.Lookup.class);
            v215 = env;
            if (Object.class == 0) {
                // goto LABEL_454;
            }
            NativeSupport.raw(a1, v472, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_230;
            }
            v381 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_524;
            }
            v478 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v472[1] = v478;
            v472[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_230;
            }
            v481 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_230;
            }
            v215 = env;
            if (Object.class == 0) {
                // goto LABEL_454;
            }
            v483 = NativeSupport.raw(a1, 3, Object.class, 0, v472);
            v483[0] = v459;
            v483[1] = "\u00d8";
            v483[2] = v481;
            if (InternalUtil.class == 0) {
                // goto LABEL_230;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_230;
            }
            v567 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_230;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_230;
            }
            v567 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_230;
            }
            v489 = NewGlobalRef(v567);
            v567 = sub_46EF4360ED20(a1, 34050, v489);
        }
        v215 = env;
        if (Object.class == 0) {
            // goto LABEL_454;
        }
        v353 = NativeSupport.raw(a1, 3, Object.class, 0);
        v353[0] = v50;
        v359 = Long.valueOf();
        v353[1] = v359;
        v360 = Long.valueOf();
        v353[2] = v360;
        v364 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(34051, v567))) != 0) {
            // goto LABEL_376;
        }
        v366 = Object.lookup();
        v215 = env;
        if (Class.class == 0) {
            // goto LABEL_454;
        }
        v368 = NativeSupport.raw(a1, 3, Class.class, 0);
        v215 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_454;
        }
        NativeSupport.raw(a1, v368, 0, MethodHandles.Lookup.class);
        v215 = env;
        if (String.class == 0) {
            // goto LABEL_454;
        }
        NativeSupport.raw(a1, v368, 1, String.class);
        v215 = env;
        if (MethodType.class == 0) {
            // goto LABEL_454;
        }
        NativeSupport.raw(a1, v368, 2, MethodType.class);
        v374 = MethodType.methodType();
        v326 = env;
        NativeSupport.raw(a1, aBxes);
        v572 = v366.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_230;
        }
        if (Boolean.class == 0) {
            // goto LABEL_230;
        }
        v381 = env;
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v215 = env;
        if (Class.class == 0) {
            // goto LABEL_454;
        }
        v383 = NativeSupport.raw(a1, 4, Class.class, 0);
        v215 = env;
        if (Object.class == 0) {
            // goto LABEL_454;
        }
        NativeSupport.raw(a1, v383, 0, Object.class);
        v383[1] = Object.class;
        if (Long.class == 0) {
            // goto LABEL_230;
        }
        v381 = env;
        v390 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v383[2] = v390;
        v383[3] = Long.TYPE;
        v393 = MethodType.methodType();
        v215 = env;
        if (Object.class == 0) {
            // goto LABEL_454;
        }
        v395 = NativeSupport.raw(a1, 3, Object.class, 0, v383, v374);
        v395[0] = v366;
        v395[1] = "\u00ea";
        v395[2] = v393;
        v567 = InternalUtil.invokeMethodHandle();
        v567 = InternalUtil.spreadOf();
        v401 = NewGlobalRef(v567);
        v567 = sub_46EF4360ED20(a1, 34051, v401);
        // label LABEL_376:
        v215 = env;
        v403 = NativeSupport.raw(a1, 4, Object.class, 0, v353);
        v403[0] = v421;
        v403[1] = v364;
        v409 = Long.valueOf();
        v403[2] = v409;
        v410 = Long.valueOf();
        v403[3] = v410;
        v414 = InternalUtil.invokeSpread();
        v568 = (int)(v414.booleanValue());
        // goto LABEL_53;
        // goto LABEL_230;
        // label LABEL_454:
        v230 = NativeSupport.raw(a1);
        // goto LABEL_455;
        // goto LABEL_230;
        // label LABEL_524:
        v230 = NativeSupport.raw(a1);
        // goto LABEL_455;
        // label LABEL_509:
        v230 = NativeSupport.raw(a1);
        // goto LABEL_455;
        // label LABEL_230:
        v230 = NativeSupport.exceptionOccurred();
        // label LABEL_455:
        v134 = env;
        if (Pl.class == 0) {
            // goto LABEL_465;
        }
        if ((NativeSupport.raw(a1, v230, Pl.class)) == 0) {
            // goto LABEL_466;
        }
        // label LABEL_458:
        if (((int)(NativeSupport.raw(34052, v567))) == 0) {
            v502 = Object.lookup();
            return false;
            v504 = new Class[3];
            v504[0] = MethodHandles.Lookup.class;
            v504[1] = String.class;
            v504[2] = MethodType.class;
            v511 = MethodType.methodType();
            return false;
            v502.findStatic();
            return false;
            v516 = new Class[3];
            v516[0] = Object.class;
            v516[1] = Long.TYPE;
            v516[2] = Long.TYPE;
            v525 = MethodType.methodType();
            v527 = new Object[3];
            v527[0] = v502;
            v527[1] = "\u00ea";
            v527[2] = v525;
            v567 = InternalUtil.invokeMethodHandle();
            v567 = InternalUtil.spreadOf();
            v455 = NewGlobalRef(v567);
            // goto LABEL_496;
        }
        // label LABEL_459:
        v492 = new Object[3];
        v492[0] = v230;
        v497 = Long.valueOf();
        v492[1] = v497;
        v498 = Long.valueOf();
        v492[2] = v498;
        v536 = InternalUtil.invokeSpread();
        if (v536 != 0) {
            // goto LABEL_502;
        }
        // label LABEL_277:
    }

    // native EA: 0x46ef3b428bb0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
     boolean I(Object[] arg0) {
            byte v11;
            long v18;
            long v20;
            long v26;
            long v27;
            long v31;
            long v35;
            long v40;
            long v41;
            long v45;
            long v50;
            long v55;
            long v56;
            long v60;
            long v65;
            long v70;
            long v71;
            long v74;
            long v76;
            long v83;
            long v88;
            long v94;
            long v97;
            long v99;
            long v105;
            long v107;
            long v109;
            long v115;
            long v120;
            long v123;
            long v131;
            long v133;
            long v139;
            long v141;
            long v143;
            long v146;
            long v151;
            long v157;
            long v165;
            long v168;
            long v170;
            long v176;
            long v178;
            long v180;
            long v183;
            long v189;
            long v195;
            long v205;
            long v207;
            long v213;
            long v217;
            long v219;
            long v220;
            long v221;
            long v223;
            long v225;
            long v229;
            long v231;
            long v232;
            long v235;
            long v239;
            long v241;
            long v247;
            long v248;
            long v253;
            long v255;
            long v258;
            long v260;
            long v266;
            byte v267;
            long v269;
            long v272;
            long v276;
            long v278;
            long v285;
            long v290;
            long v299;
            long v301;
            long v307;
            long v310;
            long v312;
            long v318;
            long v319;
            long v323;
            long v325;
            long v327;
            long v329;
            long v330;
            long v337;
            long v339;
            long v345;
            long v347;
            long v353;
            long v356;
            long v358;
            long v364;
            long v366;
            long v367;
            long v373;
            long v374;
            long v376;
            long v378;
            long v380;
            long v382;
            long v384;
            long v386;
            long v388;
            long v389;
            long v392;
            long v396;
            long v398;
            long v404;
            long v405;
            long v410;
            long v412;
            long v415;
            long v417;
            long v423;
            long v427;
            long v429;
            long v430;
            long v433;
            long v437;
            long v439;
            long v445;
            long v446;
            long v451;
            long v453;
            long v456;
            long v458;
            long v464;
            long v465;
            byte v468;
            long v470;
            long v472;
            long v473;
            long v480;
            long v482;
            long v488;
            long v490;
            long v496;
            long v499;
            long v501;
            long v507;
            long v509;
            long v515;
            long v516;
            long v520;
            long v522;
            long v524;
            long v526;
            long v528;
            long v534;
            long v535;
            long v539;
            long v540;
            long v543;
            long v545;
            long v552;
            long v557;
            long v566;
            long v568;
            long v574;
            long v576;
            long v582;
            long v583;
            long v587;
            long v590;
            long v592;
            long v599;
            long v604;
            long v613;
            long v615;
            long v621;
            long v625;
            long v627;
            long v628;
            long v635;
            long v637;
            long v641;
            long v646;
            long v648;
            long v651;
            long v653;
            long v659;
            long v661;
            long v667;
            long v668;
            long v672;
            long v674;
            long v676;
            long v679;
            long v683;
            long v691;
            long v697;
            long v700;
            long v702;
            long v708;
            long v710;
            long v716;
            long v717;
            long v721;
            long v723;
            long v725;
            long v726;
            long v730;
            long v733;
            long v735;
            long v742;
            long v747;
            long v756;
            long v758;
            long v765;
            long v770;
            long v771;
            long v775;
            long v778;
            long v780;
            long v787;
            long v792;
            long v801;
            long v803;
            long v810;
            long v815;
            long v816;
            long v820;
            long v831;
            long v834;
            long v836;
            long v840;
            long v848;
            long v849;
            long v850;
            long v851;
            long v854;
            long v855;
            long v856;

        v851 = 1;
        if (arg0 == 0) {
            // goto LABEL_62;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_63;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // label LABEL_67:
            // label LABEL_63:
            // goto LABEL_64;
        }
        if (arg0[1] == 0) {
            // label LABEL_62:
            // goto LABEL_63;
        }
        v850 = arg0[1].longValue();
        v18 = iQ.a ^ v850;
        if (((int)(NativeSupport.raw(34055, v848))) == 0) {
            v74 = Object.lookup();
            return false;
            v76 = new Class[3];
            v76[0] = MethodHandles.Lookup.class;
            v76[1] = String.class;
            v76[2] = MethodType.class;
            v83 = MethodType.methodType();
            v854 = v74.findStatic();
            return false;
            v88 = new Class[2];
            v94 = GetStaticObjectField(Long.class);
            v88[0] = v94;
            v88[1] = Long.TYPE;
            v97 = MethodType.methodType();
            v99 = new Object[3];
            v99[0] = v74;
            v99[1] = "\u00ea";
            v99[2] = v97;
            v848 = InternalUtil.invokeMethodHandle();
            v848 = InternalUtil.spreadOf();
            v105 = NewGlobalRef(v848);
            v848 = sub_46EF4360ED20(a1, 34055, v105);
        }
        v20 = new Object[2];
        v26 = Long.valueOf();
        v20[0] = v26;
        v27 = Long.valueOf();
        v20[1] = v27;
        v31 = InternalUtil.invokeSpread();
        v851 = 3;
        if ((((int)v851) >= arg0.length) || ((v851 & 0x80000000) != 0)) {
            // goto LABEL_3;
        }
        v850 = arg0[v851];
        if ((v850 instanceof wX) == 0) {
            // goto LABEL_94;
        }
        if (((int)(NativeSupport.raw(34056, v848))) == 0) {
            v107 = Object.lookup();
            return false;
            v109 = new Class[3];
            v109[0] = MethodHandles.Lookup.class;
            v109[1] = String.class;
            v109[2] = MethodType.class;
            v115 = MethodType.methodType();
            return false;
            v107.findStatic();
            return false;
            v120 = new Class[3];
            v123 = env;
            NativeSupport.raw(a1, v120, 0, Object.class);
            v120[1] = Long.TYPE;
            v120[2] = Long.TYPE;
            v131 = MethodType.methodType();
            v133 = new Object[3];
            v133[0] = v107;
            v133[1] = "\u00d8";
            v133[2] = v131;
            v848 = InternalUtil.invokeMethodHandle();
            v848 = InternalUtil.spreadOf();
            v139 = NewGlobalRef(v848);
            v848 = sub_46EF4360ED20(a1, 34056, v139);
        }
        v35 = new Object[3];
        v35[0] = v850;
        v40 = Long.valueOf();
        v35[1] = v40;
        v41 = Long.valueOf();
        v35[2] = v41;
        v45 = InternalUtil.invokeSpread();
        v851 = 2;
        if ((((int)v851) >= arg0.length) || ((v851 & 0x80000000) != 0)) {
            // goto LABEL_3;
        }
        v850 = arg0[v851];
        if ((v850 instanceof tt) == 0) {
            // goto LABEL_94;
        }
        if (((int)(NativeSupport.raw(34057, v848))) == 0) {
            v141 = Object.lookup();
            return false;
            v143 = new Class[3];
            v146 = env;
            NativeSupport.raw(a1, v143, 0, MethodHandles.Lookup.class);
            v143[1] = String.class;
            v143[2] = MethodType.class;
            v151 = MethodType.methodType();
            v854 = v141.findStatic();
            return false;
            v157 = new Class[4];
            v157[0] = Object.class;
            v157[1] = Object.class;
            v165 = GetStaticObjectField(Long.class);
            v157[2] = v165;
            v157[3] = Long.TYPE;
            v168 = MethodType.methodType();
            v170 = new Object[3];
            v170[0] = v141;
            v170[1] = "\u00d8";
            v170[2] = v168;
            v848 = InternalUtil.invokeMethodHandle();
            v848 = InternalUtil.spreadOf();
            v176 = NewGlobalRef(v848);
            v848 = sub_46EF4360ED20(a1, 34057, v176);
        }
        v50 = new Object[4];
        v50[0] = v850;
        v50[1] = v45;
        v55 = Long.valueOf();
        v50[2] = v55;
        v56 = Long.valueOf();
        v50[3] = v56;
        v60 = InternalUtil.invokeSpread();
        v850 = 0;
        if ((((int)v850) >= arg0.length) || (((int)v850) < 0)) {
            // goto LABEL_3;
        }
        v849 = arg0[v850];
        if ((v849 instanceof bf) == 0) {
            // label LABEL_94:
            // goto LABEL_67;
        }
        if (((int)(NativeSupport.raw(34058, v848))) == 0) {
            v178 = Object.lookup();
            return false;
            v180 = new Class[3];
            v183 = env;
            NativeSupport.raw(a1, v180, 0, MethodHandles.Lookup.class);
            v180[1] = String.class;
            v180[2] = MethodType.class;
            v189 = MethodType.methodType();
            v854 = v178.findStatic();
            v195 = new Class[4];
            v195[0] = Object.class;
            v195[1] = Object.class;
            v195[2] = Long.TYPE;
            v195[3] = Long.TYPE;
            v205 = MethodType.methodType();
            v207 = new Object[3];
            v207[0] = v178;
            v207[1] = "\u00d8";
            v207[2] = v205;
            v848 = InternalUtil.invokeMethodHandle();
            v848 = InternalUtil.spreadOf();
            v213 = NewGlobalRef(v848);
            v848 = sub_46EF4360ED20(a1, 34058, v213);
        }
        v65 = new Object[4];
        v65[0] = v849;
        v65[1] = v45;
        v70 = Long.valueOf();
        v65[2] = v70;
        v71 = Long.valueOf();
        v65[3] = v71;
        v217 = InternalUtil.invokeSpread();
        if (v31 != 0) {
            // goto LABEL_231;
        }
        if (self == 0) {
            v219 = env;
            if (NullPointerException.class == 0) {
                v225 = NativeSupport.raw(a1);
                // goto LABEL_196;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_190;
            }
        }
        v225 = NativeSupport.exceptionOccurred();
        // label LABEL_196:
        v223 = env;
        if ((NativeSupport.raw(a1, v225, Pl.class)) == 0) {
            v267 = v225 instanceof Pl;
            // goto LABEL_471;
        }
        // label LABEL_198:
        if (((int)(NativeSupport.raw(34059, v848))) != 0) {
            // goto LABEL_280;
        }
        if (Object.class == 0) {
            // goto LABEL_346;
        }
        if (lookup == 0) {
            // goto LABEL_346;
        }
        v229 = Object.lookup();
        // goto LABEL_346;
        v231 = env;
        if (Class.class == 0) {
            // goto LABEL_293;
        }
        v232 = NativeSupport.raw(a1, 3, Class.class, 0);
        v231 = env;
        // label LABEL_293:
        v272 = NativeSupport.raw(a1);
        // goto LABEL_469;
        NativeSupport.raw(a1, v232, 2, v235);
        if (methodType == 0) {
            // goto LABEL_346;
        }
        v239 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_346;
        }
        // goto LABEL_346;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_346;
        }
        v241 = env;
        if (self.findStatic == 0) {
            v272 = NativeSupport.raw(a1);
            // goto LABEL_469;
        }
        v831 = NativeSupport.raw(a1, aBxes);
        v855 = v229.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_346;
        }
        v247 = env;
        v248 = NativeSupport.raw(a1, 3, Class.class, 0, v831, v239, MethodHandles.Lookup.class);
        v247 = env;
        NativeSupport.raw(a1, v248, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_226:
            v266 = NativeSupport.exceptionOccurred();
            // goto LABEL_248;
        }
        v253 = env;
        if (Long.TYPE == 0) {
            v266 = NativeSupport.raw(a1);
            // label LABEL_248:
            if ((v266 instanceof Pl) != 0) {
                // label LABEL_250:
                if (((int)(NativeSupport.raw(34061, v848))) != 0) {
                    // goto LABEL_750;
                }
                v276 = Object.lookup();
                return false;
                v278 = new Class[3];
                v278[0] = MethodHandles.Lookup.class;
                v278[1] = String.class;
                v278[2] = MethodType.class;
                v285 = MethodType.methodType();
                return false;
                v276.findStatic();
                return false;
                v290 = new Class[3];
                v290[0] = Object.class;
                v290[1] = Long.TYPE;
                v290[2] = Long.TYPE;
                v299 = MethodType.methodType();
                v301 = new Object[3];
                v301[0] = v276;
                v301[1] = "\u00ea";
                v301[2] = v299;
                v848 = InternalUtil.invokeMethodHandle();
                v848 = InternalUtil.spreadOf();
                v307 = NewGlobalRef(v848);
                // goto LABEL_749;
            }
            // label LABEL_665:
            v726 = env;
            // label LABEL_770:
            NativeSupport.raw(a1, v266);
            return false;
        }
        v255 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v248[1] = v255;
        v248[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_226;
        }
        v258 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_226;
        }
        v247 = env;
        v260 = NativeSupport.raw(a1, 3, Object.class, 0, v248);
        v260[0] = v229;
        v260[1] = "\u00ea";
        v260[2] = v258;
        if (InternalUtil.class == 0) {
            // goto LABEL_226;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_226;
        }
        v848 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_226;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_226;
        }
        v848 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_226;
        }
        v310 = NewGlobalRef(v848);
        v848 = sub_46EF4360ED20(a1, 34059, v310);
        // label LABEL_280:
        v231 = env;
        v312 = NativeSupport.raw(a1, 3, Object.class, 0, v65);
        v312[0] = v266;
        v318 = Long.valueOf();
        v312[1] = v318;
        v319 = Long.valueOf();
        v312[2] = v319;
        v323 = InternalUtil.invokeSpread();
        if (v323 != 0) {
            Throw();
        } else {
            v382 = env;
            if (NullPointerException.class == 0) {
                v272 = NativeSupport.raw(a1);
                // label LABEL_469:
                v384 = env;
                v267 = NativeSupport.raw(a1, v272, Pl.class);
                // label LABEL_471:
                if (v267 != 0) {
                    // label LABEL_472:
                    // goto LABEL_250;
                }
                // label LABEL_769:
                v726 = env;
                // goto LABEL_770;
                // label LABEL_768:
                NativeSupport.raw(a1);
                // goto LABEL_769;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // label LABEL_346:
        v272 = NativeSupport.exceptionOccurred();
        // goto LABEL_469;
        // goto LABEL_293;
        v266 = NativeSupport.raw(a1);
        // goto LABEL_248;
        // goto LABEL_493;
        // label LABEL_419:
        NativeSupport.raw(a1);
        // label LABEL_494:
        // goto LABEL_769;
        v849 = NativeSupport.getField(v272, v220);
        if (NativeSupport.hasException()) {
            // label LABEL_190:
            v221 = NativeSupport.exceptionOccurred();
            v223 = env;
            if ((NativeSupport.raw(a1, v221, Pl.class)) == 0) {
                if ((v221 instanceof Pl) == 0) {
                    // goto LABEL_769;
                }
                // goto LABEL_472;
            }
            // goto LABEL_198;
            // goto LABEL_419;
        }
        if (((int)v849) == 0) {
            return false;
        }
        // label LABEL_231:
        if (self == 0) {
            v269 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_347;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_296:
                v325 = NativeSupport.exceptionOccurred();
                // goto LABEL_348;
            }
        }
        if (iQ.class == 0) {
            // goto LABEL_296;
        }
        if (self.y == 0) {
            // goto LABEL_296;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_296;
        }
        if (Set.class == 0) {
            // goto LABEL_296;
        }
        if (self.contains == 0) {
            // goto LABEL_296;
        }
        if (self.y == 0) {
            v269 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_296;
            // label LABEL_347:
            v325 = NativeSupport.raw(a1);
            // label LABEL_348:
            v384 = env;
            if (Pl.class == 0) {
                // goto LABEL_768;
            }
            if ((NativeSupport.raw(a1, v325, Pl.class)) == 0) {
                // goto LABEL_769;
            }
            if (((int)(NativeSupport.raw(34062, v848))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_664;
                }
                if (lookup == 0) {
                    // goto LABEL_664;
                }
                v386 = Object.lookup();
                // goto LABEL_664;
                v388 = env;
                if (Class.class == 0) {
                    // goto LABEL_661;
                }
                v389 = NativeSupport.raw(a1, 3, Class.class, 0);
                v388 = env;
                // label LABEL_661:
                v524 = NativeSupport.raw(a1);
                // goto LABEL_717;
                NativeSupport.raw(a1, v389, 2, v392);
                if (methodType == 0) {
                    // goto LABEL_664;
                }
                v396 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_664;
                }
                // goto LABEL_664;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_664;
                }
                v398 = env;
                if (self.findStatic == 0) {
                    v524 = NativeSupport.raw(a1);
                    // label LABEL_717:
                    v384 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_768;
                    }
                    if ((NativeSupport.raw(a1, v524, Pl.class)) == 0) {
                        // goto LABEL_769;
                    }
                    // label LABEL_720:
                    if (((int)(NativeSupport.raw(34064, v848))) == 0) {
                        v778 = Object.lookup();
                        return false;
                        v780 = new Class[3];
                        v780[0] = MethodHandles.Lookup.class;
                        v780[1] = String.class;
                        v780[2] = MethodType.class;
                        v787 = MethodType.methodType();
                        return false;
                        v778.findStatic();
                        return false;
                        v792 = new Class[3];
                        v792[0] = Object.class;
                        v792[1] = Long.TYPE;
                        v792[2] = Long.TYPE;
                        v801 = MethodType.methodType();
                        v803 = new Object[3];
                        v803[0] = v778;
                        v803[1] = "\u00ea";
                        v803[2] = v801;
                        v848 = InternalUtil.invokeMethodHandle();
                        v848 = InternalUtil.spreadOf();
                        v307 = NewGlobalRef(v848);
                        // label LABEL_749:
                        v848 = sub_46EF4360ED20(a1, 34064, v307);
                    }
                    // label LABEL_750:
                    v810 = new Object[3];
                    v810[0] = v524;
                    v815 = Long.valueOf();
                    v810[1] = v815;
                    v816 = Long.valueOf();
                    v810[2] = v816;
                    v820 = InternalUtil.invokeSpread();
                    if (v820 != 0) {
                        // goto LABEL_760;
                    }
                    // label LABEL_64:
                    return false;
                }
                v834 = NativeSupport.raw(a1, aBxes);
                v855 = v386.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_664:
                    v524 = NativeSupport.exceptionOccurred();
                    // goto LABEL_717;
                }
                if (Pl.class == 0) {
                    // goto LABEL_493;
                }
                v404 = env;
                if (Class.class == 0) {
                    // goto LABEL_475;
                }
                v405 = NativeSupport.raw(a1, 3, Class.class, 0, v834, v396, InternalUtil.class);
                v404 = env;
                if (Object.class == 0) {
                    // goto LABEL_475;
                }
                NativeSupport.raw(a1, v405, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_378;
                }
                v410 = env;
                if (Long.TYPE == 0) {
                    v423 = NativeSupport.raw(a1);
                    // goto LABEL_476;
                }
                v412 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v405[1] = v412;
                v405[2] = Long.TYPE;
                // label LABEL_378:
                // label LABEL_476:
                if ((v423 instanceof Pl) == 0) {
                    // goto LABEL_665;
                }
                // goto LABEL_720;
                v404 = env;
                if (Object.class == 0) {
                    // label LABEL_475:
                    v423 = NativeSupport.raw(a1);
                    // goto LABEL_476;
                }
                v417 = NativeSupport.raw(a1, 3, Object.class, 0, v405);
                v417[0] = v386;
                v417[1] = "\u00ea";
                v417[2] = v415;
                if (InternalUtil.class == 0) {
                    // goto LABEL_378;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_378;
                }
                v848 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_378;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_378;
                }
                v848 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_378;
                }
                v526 = NewGlobalRef(v848);
                v848 = sub_46EF4360ED20(a1, 34062, v526);
            }
            v388 = env;
            v528 = NativeSupport.raw(a1, 3, Object.class, 0, v65);
            v528[0] = v423;
            v534 = Long.valueOf();
            v528[1] = v534;
            v535 = Long.valueOf();
            v528[2] = v535;
            v539 = InternalUtil.invokeSpread();
            if (v539 != 0) {
                Throw();
            } else {
                v725 = env;
                if (NullPointerException.class == 0) {
                    v524 = NativeSupport.raw(a1);
                    // goto LABEL_717;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_664;
            // goto LABEL_661;
        }
        v849 = v539.contains(&0x912B3618F25B7117);
        if (NativeSupport.hasException()) {
            // goto LABEL_296;
        }
        if (((int)v849) == 0) {
            return false;
        }
        if (v18 <= 0) {
            if (v855 != 0) {
                // goto LABEL_422;
            }
        } else {
            if (v855 != 0) {
                // goto LABEL_422;
            }
            if (v60 == 0) {
                return false;
            }
        }
        if (((int)(NativeSupport.raw(34065, v848))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_341;
            }
            if (lookup == 0) {
                // goto LABEL_341;
            }
            v327 = Object.lookup();
            // goto LABEL_341;
            v329 = env;
            v330 = NativeSupport.raw(a1, 3, Class.class, 0);
            v329 = env;
            NativeSupport.raw(a1, v330, 0, MethodHandles.Lookup.class);
            v329 = env;
            NativeSupport.raw(a1, v330, 1, String.class);
            v329 = env;
            NativeSupport.raw(a1, v330, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_341;
            }
            v337 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_341;
            }
            // goto LABEL_341;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_341;
            }
            v339 = env;
            if (self.findStatic == 0) {
                v380 = NativeSupport.raw(a1);
                // label LABEL_380:
                v223 = env;
                if (Pl.class == 0) {
                    // goto LABEL_419;
                }
                if ((NativeSupport.raw(a1, v380, Pl.class)) == 0) {
                    if ((v380 instanceof Pl) == 0) {
                        // goto LABEL_769;
                    }
                    // goto LABEL_412;
                }
                // label LABEL_382:
                if (((int)(NativeSupport.raw(34067, v848))) != 0) {
                    // goto LABEL_528;
                }
                if (Object.class == 0) {
                    // goto LABEL_668;
                }
                if (lookup == 0) {
                    // goto LABEL_668;
                }
                v427 = Object.lookup();
                // goto LABEL_668;
                v429 = env;
                if (Class.class == 0) {
                    // goto LABEL_541;
                }
                v430 = NativeSupport.raw(a1, 3, Class.class, 0);
                v429 = env;
                // label LABEL_541:
                v540 = NativeSupport.raw(a1);
                // goto LABEL_764;
                NativeSupport.raw(a1, v430, 2, v433);
                if (methodType == 0) {
                    // goto LABEL_668;
                }
                v437 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_668;
                }
                // goto LABEL_668;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_668;
                }
                v439 = env;
                if (self.findStatic == 0) {
                    v540 = NativeSupport.raw(a1);
                    // label LABEL_764:
                    v384 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_768;
                    }
                    v468 = NativeSupport.raw(a1, v540, Pl.class);
                    // goto LABEL_766;
                }
                v836 = NativeSupport.raw(a1, aBxes);
                v855 = v427.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_668:
                    v540 = NativeSupport.exceptionOccurred();
                    // goto LABEL_764;
                }
                v445 = env;
                v446 = NativeSupport.raw(a1, 3, Class.class, 0, v836, v437, MethodHandles.Lookup.class);
                v445 = env;
                NativeSupport.raw(a1, v446, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_410;
                }
                v451 = env;
                if (Long.TYPE == 0) {
                    v464 = NativeSupport.raw(a1);
                    // goto LABEL_496;
                }
                v453 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v446[1] = v453;
                v446[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_410;
                }
                v456 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_410;
                }
                v445 = env;
                v458 = NativeSupport.raw(a1, 3, Object.class, 0, v446);
                v458[0] = v427;
                v458[1] = "\u00ea";
                v458[2] = v456;
                // label LABEL_410:
                v464 = NativeSupport.exceptionOccurred();
                // label LABEL_496:
                if ((v464 instanceof Pl) == 0) {
                    // goto LABEL_665;
                }
                // label LABEL_498:
                if (((int)(NativeSupport.raw(34069, v848))) != 0) {
                    // goto LABEL_750;
                }
                v543 = Object.lookup();
                return false;
                v545 = new Class[3];
                v545[0] = MethodHandles.Lookup.class;
                v545[1] = String.class;
                v545[2] = MethodType.class;
                v552 = MethodType.methodType();
                return false;
                v543.findStatic();
                return false;
                v557 = new Class[3];
                v557[0] = Object.class;
                v557[1] = Long.TYPE;
                v557[2] = Long.TYPE;
                v566 = MethodType.methodType();
                v568 = new Object[3];
                v568[0] = v543;
                v568[1] = "\u00ea";
                v568[2] = v566;
                v848 = InternalUtil.invokeMethodHandle();
                v848 = InternalUtil.spreadOf();
                v307 = NewGlobalRef(v848);
                // goto LABEL_749;
                v574 = NewGlobalRef(v848);
                v848 = sub_46EF4360ED20(a1, 34067, v574);
                // label LABEL_528:
                v429 = env;
                v576 = NativeSupport.raw(a1, 3, Object.class, 0);
                v576[0] = v464;
                v582 = Long.valueOf();
                v576[1] = v582;
                v583 = Long.valueOf();
                v576[2] = v583;
                v587 = InternalUtil.invokeSpread();
                if (v587 != 0) {
                    Throw();
                } else {
                    v730 = env;
                    if (NullPointerException.class == 0) {
                        v540 = NativeSupport.raw(a1);
                        // goto LABEL_764;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_668;
                // goto LABEL_541;
                v464 = NativeSupport.raw(a1);
                // goto LABEL_496;
                // label LABEL_493:
                v221 = NativeSupport.exceptionOccurred();
                // goto LABEL_494;
            }
            NativeSupport.raw(a1, aBxes);
            v856 = v327.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_341;
            }
            if (Boolean.class == 0) {
                // goto LABEL_341;
            }
            v345 = env;
            if (Boolean.TYPE == 0) {
                // label LABEL_343:
                v380 = NativeSupport.raw(a1);
                // goto LABEL_380;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v329 = env;
            v347 = NativeSupport.raw(a1, 3, Class.class, 0);
            v329 = env;
            NativeSupport.raw(a1, v347, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_341;
            }
            v345 = env;
            v353 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v347[1] = v353;
            v347[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_341;
            }
            v356 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_341;
            }
            v329 = env;
            v358 = NativeSupport.raw(a1, 3, Object.class, 0, v347, v337);
            v358[0] = v327;
            v358[1] = "\u00ea";
            v358[2] = v356;
            if (InternalUtil.class == 0) {
                // goto LABEL_341;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_341;
            }
            v848 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_341;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_341;
            }
            v848 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_341;
            }
            v364 = NewGlobalRef(v848);
            v848 = sub_46EF4360ED20(a1, 34065, v364);
            // goto LABEL_328;
            // goto LABEL_342;
            // goto LABEL_343;
            // label LABEL_342:
            v380 = NativeSupport.raw(a1);
            // goto LABEL_380;
        }
        // label LABEL_328:
        v366 = env;
        if (Object.class == 0) {
            v465 = NativeSupport.raw(a1);
            // goto LABEL_416;
        }
        v367 = NativeSupport.raw(a1, 3, Object.class, 0);
        v367[0] = v587;
        if (Long.class == 0) {
            // goto LABEL_415;
        }
        if (Long.class == 0) {
            // goto LABEL_415;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_415;
        }
        v373 = Long.valueOf();
        v367[1] = v373;
        if (NativeSupport.hasException()) {
            // goto LABEL_341;
        }
        v374 = Long.valueOf();
        v367[2] = v374;
        if (NativeSupport.hasException()) {
            // goto LABEL_341;
        }
        // label LABEL_415:
        v465 = NativeSupport.exceptionOccurred();
        // label LABEL_416:
        v223 = env;
        if (Pl.class == 0) {
            // goto LABEL_419;
        }
        if ((NativeSupport.raw(a1, v465, Pl.class)) == 0) {
            v468 = v465 instanceof Pl;
            // label LABEL_766:
            if (v468 == 0) {
                // goto LABEL_769;
            }
            // label LABEL_412:
            // goto LABEL_498;
        }
        // goto LABEL_382;
        v378 = v376.method();
        if (NativeSupport.hasException()) {
            // label LABEL_341:
            v380 = NativeSupport.exceptionOccurred();
            // goto LABEL_380;
        }
        if (Boolean.class == 0) {
            // goto LABEL_415;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_415;
        }
        v849 = (int)(v378.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_341;
        }
        if (((int)v849) == 0) {
            return false;
        }
        if (v18 <= 0) {
            // goto LABEL_576;
        }
        // label LABEL_422:
        if (((int)(NativeSupport.raw(34070, v848))) != 0) {
            // goto LABEL_452;
        }
        if (Object.class == 0) {
            // goto LABEL_465;
        }
        if (lookup == 0) {
            // goto LABEL_465;
        }
        v470 = Object.lookup();
        // goto LABEL_465;
        v472 = env;
        if (Class.class == 0) {
            // goto LABEL_466;
        }
        v473 = NativeSupport.raw(a1, 3, Class.class, 0);
        v472 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_466;
        }
        NativeSupport.raw(a1, v473, 0, MethodHandles.Lookup.class);
        v472 = env;
        if (String.class == 0) {
            // goto LABEL_466;
        }
        NativeSupport.raw(a1, v473, 1, String.class);
        v472 = env;
        if (MethodType.class == 0) {
            // goto LABEL_466;
        }
        NativeSupport.raw(a1, v473, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_465;
        }
        v480 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_465;
        }
        // goto LABEL_465;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_465;
        }
        v482 = env;
        if (self.findStatic == 0) {
            v522 = NativeSupport.raw(a1);
            // label LABEL_543:
            v384 = env;
            if (Pl.class == 0) {
                // goto LABEL_768;
            }
            if ((NativeSupport.raw(a1, v522, Pl.class)) == 0) {
                // goto LABEL_769;
            }
            if (((int)(NativeSupport.raw(34072, v848))) == 0) {
                v590 = Object.lookup();
                return false;
                v592 = new Class[3];
                v592[0] = MethodHandles.Lookup.class;
                v592[1] = String.class;
                v592[2] = MethodType.class;
                v599 = MethodType.methodType();
                return false;
                v590.findStatic();
                return false;
                v604 = new Class[3];
                v604[0] = Object.class;
                v604[1] = Long.TYPE;
                v604[2] = Long.TYPE;
                v613 = MethodType.methodType();
                v615 = new Object[3];
                v615[0] = v590;
                v615[1] = "\u00ea";
                v615[2] = v613;
                v848 = InternalUtil.invokeMethodHandle();
                v848 = InternalUtil.spreadOf();
                v621 = NewGlobalRef(v848);
                // label LABEL_702:
                v848 = sub_46EF4360ED20(a1, 34072, v621);
                // goto LABEL_703;
            }
            // goto LABEL_703;
        }
        NativeSupport.raw(a1, aBxes);
        v856 = v470.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_465;
        }
        if (Boolean.class == 0) {
            // goto LABEL_465;
        }
        v488 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_467;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v472 = env;
        if (Class.class == 0) {
            // goto LABEL_466;
        }
        v490 = NativeSupport.raw(a1, 3, Class.class, 0);
        v472 = env;
        if (Object.class == 0) {
            // goto LABEL_466;
        }
        NativeSupport.raw(a1, v490, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_465:
            v522 = NativeSupport.exceptionOccurred();
            // goto LABEL_543;
        }
        v488 = env;
        if (Long.TYPE == 0) {
            // label LABEL_467:
            v522 = NativeSupport.raw(a1);
            // goto LABEL_543;
        }
        v496 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v490[1] = v496;
        v490[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_465;
        }
        v499 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_465;
        }
        v472 = env;
        if (Object.class == 0) {
            // goto LABEL_466;
        }
        v501 = NativeSupport.raw(a1, 3, Object.class, 0, v490, v480);
        v501[0] = v470;
        v501[1] = "\u00d8";
        v501[2] = v499;
        if (InternalUtil.class == 0) {
            // goto LABEL_465;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_465;
        }
        v848 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_465;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_465;
        }
        v848 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_465;
        }
        v507 = NewGlobalRef(v848);
        v848 = sub_46EF4360ED20(a1, 34070, v507);
        // label LABEL_452:
        v472 = env;
        if (Object.class == 0) {
            // label LABEL_466:
            v522 = NativeSupport.raw(a1);
            // goto LABEL_543;
        }
        v509 = NativeSupport.raw(a1, 3, Object.class, 0);
        v509[0] = v522;
        if (Long.class == 0) {
            // goto LABEL_465;
        }
        if (Long.class == 0) {
            // goto LABEL_465;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_465;
        }
        v515 = Long.valueOf();
        v509[1] = v515;
        if (NativeSupport.hasException()) {
            // goto LABEL_465;
        }
        v516 = Long.valueOf();
        v509[2] = v516;
        if (NativeSupport.hasException()) {
            // goto LABEL_465;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_465;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_465;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_465;
        }
        v520 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_465;
        }
        if (Boolean.class == 0) {
            // goto LABEL_465;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_465;
        }
        v849 = (int)(v520.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_465;
        }
        if (((int)v849) == 0) {
            return false;
        }
        // label LABEL_576:
        if (((int)(NativeSupport.raw(34074, v848))) != 0) {
            // goto LABEL_605;
        }
        if (Object.class == 0) {
            // goto LABEL_659;
        }
        if (lookup == 0) {
            // goto LABEL_659;
        }
        v625 = Object.lookup();
        // goto LABEL_659;
        v627 = env;
        if (Class.class == 0) {
            // goto LABEL_660;
        }
        v628 = NativeSupport.raw(a1, 3, Class.class, 0);
        v627 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_660;
        }
        NativeSupport.raw(a1, v628, 0, MethodHandles.Lookup.class);
        v627 = env;
        if (String.class == 0) {
            // goto LABEL_660;
        }
        NativeSupport.raw(a1, v628, 1, String.class);
        v627 = env;
        if (MethodType.class == 0) {
            // goto LABEL_660;
        }
        NativeSupport.raw(a1, v628, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_659;
        }
        v635 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_659;
        }
        // goto LABEL_659;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_659;
        }
        v637 = env;
        if (self.findStatic == 0) {
            // goto LABEL_669;
        }
        v840 = NativeSupport.raw(a1, aBxes);
        v854 = v625.findStatic();
        // goto LABEL_659;
        v627 = env;
        if (Class.class == 0) {
            // goto LABEL_660;
        }
        v641 = NativeSupport.raw(a1, 3, Class.class, 0, v840, v635, MethodHandles.Lookup.class);
        v627 = env;
        if (Object.class == 0) {
            // goto LABEL_660;
        }
        NativeSupport.raw(a1, v641, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_659;
        }
        v646 = env;
        v648 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v641[1] = v648;
        v641[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_659;
        }
        v651 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_659;
        }
        v627 = env;
        if (Object.class == 0) {
            // goto LABEL_660;
        }
        v653 = NativeSupport.raw(a1, 3, Object.class, 0, v641);
        v653[0] = v625;
        v653[1] = "\u00d8";
        v653[2] = v651;
        if (InternalUtil.class == 0) {
            // goto LABEL_659;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_659;
        }
        v848 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_659;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_659;
        }
        v848 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_659;
        }
        v659 = NewGlobalRef(v848);
        v848 = sub_46EF4360ED20(a1, 34074, v659);
        // label LABEL_605:
        v627 = env;
        if (Object.class == 0) {
            // goto LABEL_660;
        }
        v661 = NativeSupport.raw(a1, 3, Object.class, 0);
        v661[0] = v217;
        if (Long.class == 0) {
            // goto LABEL_659;
        }
        if (Long.class == 0) {
            // goto LABEL_659;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_659;
        }
        v667 = Long.valueOf();
        v661[1] = v667;
        if (NativeSupport.hasException()) {
            // goto LABEL_659;
        }
        v668 = Long.valueOf();
        v661[2] = v668;
        if (NativeSupport.hasException()) {
            // goto LABEL_659;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_659;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_659;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_659;
        }
        v672 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_659;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_659;
        }
        if (((int)(NativeSupport.raw(34075, v848))) != 0) {
            // goto LABEL_646;
        }
        // label LABEL_659:
        v723 = NativeSupport.exceptionOccurred();
        // goto LABEL_671;
        v627 = env;
        if (Class.class == 0) {
            // goto LABEL_660;
        }
        v676 = NativeSupport.raw(a1, 3, Class.class, 0);
        v627 = env;
        // label LABEL_660:
        v723 = NativeSupport.raw(a1);
        // goto LABEL_671;
        NativeSupport.raw(a1, v676, 2, v679);
        if (methodType == 0) {
            // goto LABEL_659;
        }
        v683 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_659;
        }
        // goto LABEL_659;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_659;
        }
        v637 = env;
        NativeSupport.raw(a1, aBxes);
        v854 = v674.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_659;
        }
        if (Boolean.class == 0) {
            // goto LABEL_659;
        }
        v646 = env;
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v627 = env;
        if (Class.class == 0) {
            // goto LABEL_660;
        }
        v691 = NativeSupport.raw(a1, 3, Class.class, 0);
        v627 = env;
        if (Object.class == 0) {
            // goto LABEL_660;
        }
        NativeSupport.raw(a1, v691, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_659;
        }
        v646 = env;
        v697 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v691[1] = v697;
        v691[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_659;
        }
        v700 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_659;
        }
        v627 = env;
        v702 = NativeSupport.raw(a1, 3, Object.class, 0, v691, v683);
        v702[0] = v674;
        v702[1] = "\u00d8";
        v702[2] = v700;
        v848 = InternalUtil.invokeMethodHandle();
        v848 = InternalUtil.spreadOf();
        v708 = NewGlobalRef(v848);
        v848 = sub_46EF4360ED20(a1, 34075, v708);
        // label LABEL_646:
        v627 = env;
        v710 = NativeSupport.raw(a1, 3, Object.class, 0, v661);
        v710[0] = v672;
        v716 = Long.valueOf();
        v710[1] = v716;
        v717 = Long.valueOf();
        v710[2] = v717;
        v721 = InternalUtil.invokeSpread();
        v849 = (int)(v721.booleanValue());
        return false;
        // goto LABEL_659;
        // goto LABEL_660;
        // goto LABEL_659;
        // goto LABEL_660;
        // goto LABEL_670;
        // label LABEL_669:
        v723 = NativeSupport.raw(a1);
        // goto LABEL_671;
        // label LABEL_670:
        v723 = NativeSupport.raw(a1);
        // label LABEL_671:
        v384 = env;
        if (Pl.class == 0) {
            // goto LABEL_768;
        }
        if ((NativeSupport.raw(a1, v723, Pl.class)) == 0) {
            // goto LABEL_769;
        }
        if (((int)(NativeSupport.raw(34077, v848))) == 0) {
            v733 = Object.lookup();
            return false;
            v735 = new Class[3];
            v735[0] = MethodHandles.Lookup.class;
            v735[1] = String.class;
            v735[2] = MethodType.class;
            v742 = MethodType.methodType();
            return false;
            v733.findStatic();
            return false;
            v747 = new Class[3];
            v747[0] = Object.class;
            v747[1] = Long.TYPE;
            v747[2] = Long.TYPE;
            v756 = MethodType.methodType();
            v758 = new Object[3];
            v758[0] = v733;
            v758[1] = "\u00ea";
            v758[2] = v756;
            v848 = InternalUtil.invokeMethodHandle();
            v848 = InternalUtil.spreadOf();
            v621 = NewGlobalRef(v848);
            // goto LABEL_702;
        }
        // label LABEL_703:
        v765 = new Object[3];
        v765[0] = v723;
        v770 = Long.valueOf();
        v765[1] = v770;
        v771 = Long.valueOf();
        v765[2] = v771;
        v775 = InternalUtil.invokeSpread();
        if (v775 != 0) {
            // label LABEL_760:
            v726 = env;
            // goto LABEL_770;
        }
        // goto LABEL_64;
    }

     boolean G(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef3b432120  (([Ljava/lang/Object;)Z)
    // lift confidence: low
     boolean z(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v36;
            long v38;
            long v45;
            long v50;
            long v56;
            long v59;
            long v61;
            long v67;
            long v69;
            long v74;
            long v77;
            long v79;
            long v80;
            long v86;
            long v87;
            long v91;
            long v93;
            long v94;
            long v96;
            long v99;
            long v103;
            long v105;
            long v110;
            long v111;
            long v116;
            long v118;
            long v122;
            long v123;
            long v127;
            long v128;
            long v134;
            long v135;
            long v139;
            long v141;
            long v142;
            long v144;
            long v147;
            long v151;
            long v153;
            long v158;
            long v159;
            long v164;
            long v166;
            long v169;
            long v170;
            long v174;
            long v175;
            long v181;
            long v182;
            long v186;
            long v188;
            long v189;
            long v191;
            long v194;
            long v198;
            long v200;
            long v205;
            long v206;
            long v211;
            long v213;
            long v216;
            long v217;
            long v220;
            long v225;
            long v226;
            long v230;
            long v231;
            long v235;
            long v237;
            long v244;
            long v249;
            long v258;
            long v260;
            long v266;
            int v269;
            long v275;
            long v276;
            long v278;
            long v281;
            long v283;
            long v285;
            long v290;
            long v294;
            long v296;
            long v303;
            long v308;
            long v317;
            long v319;
            long v326;
            long v328;
            long v334;
            long v338;
            long v344;
            long v348;
            long v354;
            long v359;
            long v361;
            long v363;
            long v368;
            long v369;
            long v370;
            long v372;
            long v373;

        v370 = 0;
        if (arg0 == 0) {
            // goto LABEL_208;
        }
        if (arg0.length <= 0) {
            // goto LABEL_209;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_209;
        }
        if (arg0[0] == 0) {
            // label LABEL_208:
            // label LABEL_209:
            return false;
        }
        v369 = arg0[0].longValue();
        v15 = iQ.a ^ v369;
        if (((int)(NativeSupport.raw(34063, v372))) == 0) {
            v36 = Object.lookup();
            return false;
            v38 = new Class[3];
            v38[0] = MethodHandles.Lookup.class;
            v38[1] = String.class;
            v38[2] = MethodType.class;
            v45 = MethodType.methodType();
            v373 = v36.findStatic();
            return false;
            v50 = new Class[2];
            v56 = GetStaticObjectField(Long.class);
            v50[0] = v56;
            v50[1] = Long.TYPE;
            v59 = MethodType.methodType();
            v61 = new Object[3];
            v61[0] = v36;
            v61[1] = "\u00ea";
            v61[2] = v59;
            v372 = InternalUtil.invokeMethodHandle();
            v372 = InternalUtil.spreadOf();
            v67 = NewGlobalRef(v372);
            v372 = sub_46EF4360ED20(a1, 34063, v67);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        if (self == 0) {
            v69 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_89;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_68:
                v74 = NativeSupport.exceptionOccurred();
                // goto LABEL_69;
            }
        }
        if (iQ.class == 0) {
            // goto LABEL_68;
        }
        if (self.y == 0) {
            // goto LABEL_68;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_68;
        }
        v370 = 2;
        if ((((int)v370) >= arg0.length) || (((int)v370) < 0)) {
        } else {
            v369 = arg0[v370];
            if (Set.class == 0) {
                // goto LABEL_68;
            }
            if (self.contains == 0) {
                // goto LABEL_68;
            }
            if (self.y != 0) {
                v368 = self.y.contains(v369);
                if ((v27 != 0) || (((int)v368) != 0)) {
                    return false;
                }
                if (v15 > 0) {
                    v269 = -(v15 != 1);
                }
                v369 = v269;
                if (v15 <= 0) {
                    // label LABEL_251:
                    if (self == 0) {
                        v281 = env;
                        if (NullPointerException.class == 0) {
                            // goto LABEL_321;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        if (NativeSupport.hasException()) {
                            // label LABEL_286:
                            v290 = NativeSupport.exceptionOccurred();
                            // goto LABEL_287;
                        }
                    }
                    if (iQ.class == 0) {
                        // goto LABEL_286;
                    }
                    if (self.y == 0) {
                        // goto LABEL_286;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_286;
                    }
                    v370 = 1;
                    if ((((int)v370) >= arg0.length) || (((int)v370) < 0)) {
                    } else {
                        v369 = arg0[v370];
                        if (Set.class == 0) {
                            // goto LABEL_286;
                        }
                        if (self.contains == 0) {
                            // goto LABEL_286;
                        }
                        if (self.y != 0) {
                            v368 = self.y.contains(v369);
                            return false;
                            // goto LABEL_286;
                        }
                    }
                    v281 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_286;
                    // label LABEL_321:
                    v290 = NativeSupport.raw(a1);
                    // label LABEL_287:
                    v77 = env;
                    if ((NativeSupport.raw(a1, v290, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(34076, v372))) != 0) {
                            // goto LABEL_197;
                        }
                        v294 = Object.lookup();
                        return false;
                        v296 = new Class[3];
                        v296[0] = MethodHandles.Lookup.class;
                        v296[1] = String.class;
                        v296[2] = MethodType.class;
                        v303 = MethodType.methodType();
                        return false;
                        v294.findStatic();
                        return false;
                        v308 = new Class[3];
                        v308[0] = Object.class;
                        v308[1] = Long.TYPE;
                        v308[2] = Long.TYPE;
                        v317 = MethodType.methodType();
                        v319 = new Object[3];
                        v319[0] = v294;
                        v319[1] = "\u00ea";
                        v319[2] = v317;
                        v372 = InternalUtil.invokeMethodHandle();
                        v372 = InternalUtil.spreadOf();
                        v266 = NewGlobalRef(v372);
                        // goto LABEL_240;
                    }
                    // label LABEL_319:
                    v231 = env;
                    // goto LABEL_320;
                    // label LABEL_318:
                    NativeSupport.raw(a1);
                    // goto LABEL_319;
                }
                // goto LABEL_246;
                v275 = env;
                if (NullPointerException.class == 0) {
                    v276 = NativeSupport.raw(a1);
                    // goto LABEL_265;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_246:
                v368 = v290.f;
                if (((int)v368) == 0) {
                    return false;
                }
                // goto LABEL_251;
                v276 = NativeSupport.exceptionOccurred();
                // label LABEL_265:
                v278 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // label LABEL_270:
                    // goto LABEL_319;
                }
                if ((NativeSupport.raw(a1, v276, Pl.class)) == 0) {
                    if ((v276 instanceof Pl) == 0) {
                        // goto LABEL_319;
                    }
                    // label LABEL_195:
                    // goto LABEL_196;
                }
                // goto LABEL_153;
                // goto LABEL_68;
            }
        }
        v69 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_68;
        // label LABEL_89:
        v74 = NativeSupport.raw(a1);
        // label LABEL_69:
        v77 = env;
        if (Pl.class == 0) {
            // goto LABEL_318;
        }
        if ((NativeSupport.raw(a1, v74, Pl.class)) == 0) {
            // goto LABEL_319;
        }
        if (((int)(NativeSupport.raw(34066, v372))) != 0) {
            // label LABEL_72:
            v79 = env;
            v80 = NativeSupport.raw(a1, 3, Object.class, 0, v17);
            v80[0] = v74;
            v86 = Long.valueOf();
            v80[1] = v86;
            v87 = Long.valueOf();
            v80[2] = v87;
            v91 = InternalUtil.invokeSpread();
            if (v91 != 0) {
                Throw();
            } else {
                v283 = env;
                if (NullPointerException.class == 0) {
                    v94 = NativeSupport.raw(a1);
                    // goto LABEL_110;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_88;
            // goto LABEL_109;
        }
        // label LABEL_88:
        v94 = NativeSupport.exceptionOccurred();
        // label LABEL_110:
        v77 = env;
        if (Pl.class == 0) {
            // goto LABEL_318;
        }
        if ((NativeSupport.raw(a1, v94, Pl.class)) == 0) {
            // goto LABEL_319;
        }
        // goto LABEL_113;
        v79 = env;
        if (Class.class == 0) {
            // goto LABEL_109;
        }
        v96 = NativeSupport.raw(a1, 3, Class.class, 0);
        v79 = env;
        // label LABEL_109:
        v94 = NativeSupport.raw(a1);
        // goto LABEL_110;
        NativeSupport.raw(a1, v96, 2, v99);
        if (methodType == 0) {
            // goto LABEL_88;
        }
        v103 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        // goto LABEL_88;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_88;
        }
        v105 = env;
        if (self.findStatic == 0) {
            v94 = NativeSupport.raw(a1);
            // goto LABEL_110;
        }
        v359 = NativeSupport.raw(a1, aBxes);
        v93.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        if (Pl.class == 0) {
            // goto LABEL_279;
        }
        v110 = env;
        if (Class.class == 0) {
            // goto LABEL_336;
        }
        v111 = NativeSupport.raw(a1, 3, Class.class, 0, v359, v103);
        v110 = env;
        if (Object.class == 0) {
            // goto LABEL_336;
        }
        NativeSupport.raw(a1, v111, 0, Object.class);
        v116 = env;
        if (Long.TYPE == 0) {
            v123 = NativeSupport.raw(a1);
            // goto LABEL_337;
        }
        v118 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v111[1] = v118;
        v111[2] = Long.TYPE;
        v122 = Object.methodType();
        v110 = env;
        v328 = NativeSupport.raw(a1, 3, Object.class, 0, v111);
        v328[0] = v93;
        v328[1] = "\u00ea";
        v328[2] = v122;
        v372 = InternalUtil.invokeMethodHandle();
        v372 = InternalUtil.spreadOf();
        v334 = NewGlobalRef(v372);
        v372 = sub_46EF4360ED20(a1, 34066, v334);
        // goto LABEL_72;
        // goto LABEL_108;
        // label LABEL_336:
        v123 = NativeSupport.raw(a1);
        // goto LABEL_337;
        // label LABEL_108:
        v123 = NativeSupport.exceptionOccurred();
        // label LABEL_337:
        if ((v123 instanceof Pl) == 0) {
            // label LABEL_361:
            v231 = env;
            // goto LABEL_320;
        }
        // label LABEL_113:
        if (((int)(NativeSupport.raw(34068, v372))) != 0) {
            // goto LABEL_114;
        }
        // label LABEL_130:
        v142 = NativeSupport.exceptionOccurred();
        // label LABEL_151:
        v77 = env;
        if (Pl.class == 0) {
            // goto LABEL_318;
        }
        if ((NativeSupport.raw(a1, v142, Pl.class)) == 0) {
            // goto LABEL_319;
        }
        // label LABEL_153:
        // goto LABEL_154;
        v127 = env;
        if (Class.class == 0) {
            // goto LABEL_150;
        }
        v144 = NativeSupport.raw(a1, 3, Class.class, 0);
        v127 = env;
        // label LABEL_150:
        v142 = NativeSupport.raw(a1);
        // goto LABEL_151;
        NativeSupport.raw(a1, v144, 2, v147);
        if (methodType == 0) {
            // goto LABEL_130;
        }
        v151 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_130;
        }
        // goto LABEL_130;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_130;
        }
        v153 = env;
        if (self.findStatic == 0) {
            v142 = NativeSupport.raw(a1);
            // goto LABEL_151;
        }
        v361 = NativeSupport.raw(a1, aBxes);
        v141.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_130;
        }
        if (Pl.class == 0) {
            // label LABEL_279:
            NativeSupport.exceptionOccurred();
            // goto LABEL_270;
        }
        v158 = env;
        v159 = NativeSupport.raw(a1, 3, Class.class, 0, v361, v151);
        v158 = env;
        NativeSupport.raw(a1, v159, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_149:
            v170 = NativeSupport.exceptionOccurred();
            // goto LABEL_349;
        }
        v164 = env;
        if (Long.TYPE == 0) {
            v170 = NativeSupport.raw(a1);
            // goto LABEL_349;
        }
        v166 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v159[1] = v166;
        v159[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_149;
        }
        v169 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_149;
        }
        v158 = env;
        v338 = NativeSupport.raw(a1, 3, Object.class, 0, v159);
        v338[0] = v141;
        v338[1] = "\u00ea";
        v338[2] = v169;
        v372 = InternalUtil.invokeMethodHandle();
        v372 = InternalUtil.spreadOf();
        v344 = NewGlobalRef(v372);
        v372 = sub_46EF4360ED20(a1, 34068, v344);
        // label LABEL_114:
        v127 = env;
        v128 = NativeSupport.raw(a1, 3, Object.class, 0);
        v128[0] = v142;
        v134 = Long.valueOf();
        v128[1] = v134;
        v135 = Long.valueOf();
        v128[2] = v135;
        v139 = InternalUtil.invokeSpread();
        if (v139 != 0) {
            Throw();
        } else {
            v285 = env;
            if (NullPointerException.class == 0) {
                v142 = NativeSupport.raw(a1);
                // goto LABEL_151;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_130;
        // goto LABEL_150;
        // goto LABEL_149;
        v170 = NativeSupport.raw(a1);
        // label LABEL_349:
        if ((v170 instanceof Pl) == 0) {
            // goto LABEL_361;
        }
        // label LABEL_154:
        if (((int)(NativeSupport.raw(34071, v372))) != 0) {
            // goto LABEL_155;
        }
        // label LABEL_171:
        v189 = NativeSupport.exceptionOccurred();
        // label LABEL_193:
        v77 = env;
        if (Pl.class == 0) {
            // goto LABEL_318;
        }
        if ((NativeSupport.raw(a1, v189, Pl.class)) == 0) {
            // goto LABEL_319;
        }
        // goto LABEL_195;
        v174 = env;
        if (Class.class == 0) {
            // goto LABEL_192;
        }
        v191 = NativeSupport.raw(a1, 3, Class.class, 0);
        v174 = env;
        // label LABEL_192:
        v189 = NativeSupport.raw(a1);
        // goto LABEL_193;
        NativeSupport.raw(a1, v191, 2, v194);
        if (methodType == 0) {
            // goto LABEL_171;
        }
        v198 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_171;
        }
        // goto LABEL_171;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_171;
        }
        v200 = env;
        if (self.findStatic == 0) {
            v189 = NativeSupport.raw(a1);
            // goto LABEL_193;
        }
        v363 = NativeSupport.raw(a1, aBxes);
        v188.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_171;
        }
        if (Pl.class == 0) {
            // goto LABEL_279;
        }
        v205 = env;
        v206 = NativeSupport.raw(a1, 3, Class.class, 0, v363, v198);
        v205 = env;
        NativeSupport.raw(a1, v206, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_191:
            v217 = NativeSupport.exceptionOccurred();
            // goto LABEL_359;
        }
        v211 = env;
        if (Long.TYPE == 0) {
            v217 = NativeSupport.raw(a1);
            // goto LABEL_359;
        }
        v213 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v206[1] = v213;
        v206[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_191;
        }
        v216 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_191;
        }
        v205 = env;
        v348 = NativeSupport.raw(a1, 3, Object.class, 0, v206);
        v348[0] = v188;
        v348[1] = "\u00ea";
        v348[2] = v216;
        v372 = InternalUtil.invokeMethodHandle();
        v372 = InternalUtil.spreadOf();
        v354 = NewGlobalRef(v372);
        v372 = sub_46EF4360ED20(a1, 34071, v354);
        // label LABEL_155:
        v174 = env;
        v175 = NativeSupport.raw(a1, 3, Object.class, 0);
        v175[0] = v170;
        v181 = Long.valueOf();
        v175[1] = v181;
        v182 = Long.valueOf();
        v175[2] = v182;
        v186 = InternalUtil.invokeSpread();
        if (v186 != 0) {
            Throw();
        } else {
            v326 = env;
            if (NullPointerException.class == 0) {
                v189 = NativeSupport.raw(a1);
                // goto LABEL_193;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_171;
        // goto LABEL_192;
        // goto LABEL_191;
        v217 = NativeSupport.raw(a1);
        // label LABEL_359:
        if ((v217 instanceof Pl) == 0) {
            // goto LABEL_361;
        }
        // label LABEL_196:
        if (((int)(NativeSupport.raw(34073, v372))) == 0) {
            v235 = Object.lookup();
            return false;
            v237 = new Class[3];
            v237[0] = MethodHandles.Lookup.class;
            v237[1] = String.class;
            v237[2] = MethodType.class;
            v244 = MethodType.methodType();
            return false;
            v235.findStatic();
            return false;
            v249 = new Class[3];
            v249[0] = Object.class;
            v249[1] = Long.TYPE;
            v249[2] = Long.TYPE;
            v258 = MethodType.methodType();
            v260 = new Object[3];
            v260[0] = v235;
            v260[1] = "\u00ea";
            v260[2] = v258;
            v372 = InternalUtil.invokeMethodHandle();
            v372 = InternalUtil.spreadOf();
            v266 = NewGlobalRef(v372);
            // label LABEL_240:
            v372 = sub_46EF4360ED20(a1, 34073, v266);
        }
        // label LABEL_197:
        v220 = new Object[3];
        v220[0] = v217;
        v225 = Long.valueOf();
        v220[1] = v225;
        v226 = Long.valueOf();
        v220[2] = v226;
        v230 = InternalUtil.invokeSpread();
        if (v230 != 0) {
            v231 = env;
            // label LABEL_320:
            NativeSupport.raw(a1);
            return false;
        }
        // goto LABEL_208;
    }

    // native EA: 0x46ef3b435f80  (([Ljava/lang/Object;)La/SO;)
    // lift confidence: low
     SO Z(Object[] arg0) {
            byte v13;
            long v24;
            long v26;
            long v31;
            long v32;
            long v36;
            long v38;
            long v58;
            long v60;
            long v61;
            long v64;
            long v67;
            long v69;
            long v73;
            long v78;
            long v80;
            long v83;
            long v85;
            long v91;
            long v93;
            long v99;
            long v100;
            long v104;
            int v109;
            long v116;
            long v119;
            long v124;
            long v128;
            long v134;
            long v137;
            long v139;
            long v145;
            long v149;
            long v150;
            long v156;
            long v157;
            long v164;
            long v166;
            long v173;
            long v182;
            long v189;
            long v191;
            long v197;
            long v199;
            long v203;
            long v207;
            long v211;
            long v216;
            long v217;
            long v219;
            long v222;
            long v223;
            long v225;
            long v227;
            long v232;
            long v233;
            long v237;
            long v239;
            long v241;
            long v248;
            long v253;
            long v262;
            long v264;
            long v270;
            long v273;
            long v276;
            long v277;
            long v283;
            long v284;
            long v288;
            byte v289;
            long v291;
            long v292;
            long v294;
            long v301;
            long v303;
            long v309;
            long v310;
            long v315;
            long v317;
            long v320;
            long v322;
            long v328;
            long v331;
            long v336;
            long v337;
            long v341;
            long v343;
            long v345;
            long v352;
            long v357;
            long v366;
            long v368;
            long v374;
            long v382;
            long v385;
            long v386;
            long v390;
            long v395;
            long v396;
            long v397;
            long v398;
            long v399;
            long v400;
            Object[] v401 = new Object[6];
            long v402;
            long v403;
            long v410;
            long v413;

        v398 = 0;
        if (arg0 == 0) {
            // goto LABEL_251;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_252;
        }
        if (bf.class == 0) {
            // goto LABEL_254;
        }
        if ((arg0[0] instanceof bf) == 0) {
            // goto LABEL_126;
        }
        v398 = 2;
        if (arg0.length <= 2) {
            // goto LABEL_6;
        }
        if (Long.class == 0) {
            // goto LABEL_254;
        }
        v13 = arg0[2] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_127;
        }
        if (Long.class == 0) {
            // goto LABEL_254;
        }
        if (self.longValue == 0) {
            // goto LABEL_254;
        }
        if (arg0[2] == 0) {
            // goto LABEL_251;
        }
        v397 = arg0[2].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_254;
        }
        v398 = 1;
        if (arg0 == 0) {
            // label LABEL_251:
            // label LABEL_252:
            // goto LABEL_253;
            // goto LABEL_254;
        }
        if ((((int)v398) >= arg0.length) || ((v398 & 0x80000000) != 0)) {
            // goto LABEL_6;
        }
        v397 = arg0[v398];
        if (tt.class == 0) {
            // goto LABEL_254;
        }
        if ((v397 instanceof tt) == 0) {
            // label LABEL_126:
            // label LABEL_127:
            // goto LABEL_252;
        }
        if (iQ.class == 0) {
            // goto LABEL_254;
        }
        if (iQ.a == 0) {
            // goto LABEL_254;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_254;
        }
        v24 = iQ.a ^ v397;
        if (((int)(NativeSupport.raw(34078, v395))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_254;
            }
            if (lookup == 0) {
                // goto LABEL_254;
            }
            v402 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_254;
            }
            // goto LABEL_254;
            if (Class.class == 0) {
                // goto LABEL_254;
            }
            v116 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_254;
            }
            v119 = env;
            NativeSupport.raw(a1, v116, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_254;
            }
            v116[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_254;
            }
            v116[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_254;
            }
            v124 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_254;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_254;
            }
            if (self.findStatic == 0) {
                // goto LABEL_254;
            }
            v402 = v402.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_254;
            }
            // goto LABEL_254;
            if (Class.class == 0) {
                // goto LABEL_254;
            }
            v128 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_254;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_254;
            }
            v134 = GetStaticObjectField(Long.class);
            v128[0] = v134;
            v128[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_254;
            }
            v137 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_254;
            }
            if (Object.class == 0) {
                // goto LABEL_254;
            }
            v139 = new Object[3];
            v139[0] = v402;
            v139[1] = "\u00ea";
            v139[2] = v137;
            if (InternalUtil.class == 0) {
                // goto LABEL_254;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_254;
            }
            v395 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_254;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_254;
            }
            v395 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_254;
            }
            v145 = NewGlobalRef(v395);
            v395 = sub_46EF4360ED20(a1, 34078, v145);
        }
        if (Object.class == 0) {
            // goto LABEL_254;
        }
        v26 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_254;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_254;
        }
        v31 = Long.valueOf();
        v26[0] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_254;
        }
        v32 = Long.valueOf();
        v26[1] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_254;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_254;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_254;
        }
        v36 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_254;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_254;
        }
        if (HashSet.class == 0) {
            // goto LABEL_254;
        }
        v38 = new HashSet();
        if (v38 == 0) {
            // goto LABEL_254;
        }
        v399 = 2;
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_254;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_254;
            }
        }
        if (iQ.class == 0) {
            // goto LABEL_254;
        }
        if (self.y == 0) {
            // goto LABEL_254;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_254;
        }
        if (Set.class == 0) {
            // goto LABEL_254;
        }
        if (self.size == 0) {
            // goto LABEL_254;
        }
        if (self.y == 0) {
            // goto LABEL_251;
        }
        v400 = self.y.size();
        if (NativeSupport.hasException()) {
            // goto LABEL_254;
        }
        v399 = v399 * v400;
        if (HashSet.class == 0) {
            // goto LABEL_254;
        }
        if (self. >= init>) {
            // goto LABEL_254;
        }
        if (v38 == 0) {
            // goto LABEL_251;
        }
        super.<init>(v399);
        if (NativeSupport.hasException()) {
            // goto LABEL_254;
        }
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_254;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_254;
            }
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_254;
        }
        if (Set.class == 0) {
            // goto LABEL_254;
        }
        if (self.iterator == 0) {
            // goto LABEL_254;
        }
        if (self.y == 0) {
            // goto LABEL_251;
        }
        v397 = self.y.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_254;
        }
        if (Iterator.class == 0) {
            // goto LABEL_254;
        }
        v413 = v24 ^ 0x3D7AEE6D7AD3;
        while (1) {
            v403 = 0;
            if (self.hasNext == 0) {
                // goto LABEL_254;
            }
            if (v397 == 0) {
                // goto LABEL_251;
            }
            v396 = (int)(v397.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_254;
            }
            if (((int)v396) == 0) {
                break;
            }
            if (self.next == 0) {
                // goto LABEL_254;
            }
            if (v397 == 0) {
                // goto LABEL_405;
            }
            v396 = v397.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_254;
            }
            if (wX.class == 0) {
                // goto LABEL_254;
            }
            if ((v396 instanceof wX) == 0) {
                // goto LABEL_406;
            }
            if (v24 > 0) {
                if (v36 != 0) {
                    // goto LABEL_116;
                }
                if (((int)(NativeSupport.raw(34079, v395))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_289;
                    }
                    if (lookup == 0) {
                        // goto LABEL_289;
                    }
                    v58 = Object.lookup();
                    // goto LABEL_289;
                    v60 = env;
                    if (Class.class == 0) {
                        // goto LABEL_228;
                    }
                    v61 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v60 = env;
                    // label LABEL_228:
                    v216 = NativeSupport.raw(a1);
                    // goto LABEL_290;
                    NativeSupport.raw(a1, v61, 2, v64);
                    if (methodType == 0) {
                        // goto LABEL_289;
                    }
                    v67 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_289;
                    }
                    // goto LABEL_289;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_289;
                    }
                    v69 = env;
                    if (self.findStatic == 0) {
                        v216 = NativeSupport.raw(a1);
                        // goto LABEL_290;
                    }
                    v386 = NativeSupport.raw(a1, aBxes);
                    v410 = v58.findStatic();
                    // goto LABEL_289;
                    v60 = env;
                    if (Class.class == 0) {
                        // goto LABEL_228;
                    }
                    v73 = NativeSupport.raw(a1, 3, Class.class, 0, v386, v67, MethodHandles.Lookup.class, v395);
                    v60 = env;
                    if (Object.class == 0) {
                        // goto LABEL_228;
                    }
                    NativeSupport.raw(a1, v73, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_289;
                    }
                    v78 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_313;
                    }
                    v80 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v73[1] = v80;
                    v73[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_289;
                    }
                    v83 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_289;
                    }
                    v60 = env;
                    if (Object.class == 0) {
                        // goto LABEL_228;
                    }
                    v85 = NativeSupport.raw(a1, 3, Object.class, 0, v73);
                    v85[0] = v58;
                    v85[1] = "\u00d8";
                    v85[2] = v83;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_289;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_289;
                    }
                    v395 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_289;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_289;
                    }
                    v395 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_289;
                    }
                    v91 = NewGlobalRef(v395);
                    v395 = sub_46EF4360ED20(a1, 34079, v91);
                }
                v60 = env;
                if (Object.class == 0) {
                    // goto LABEL_228;
                }
                v93 = NativeSupport.raw(a1, 3, Object.class, 0);
                v93[0] = v396;
                if (Long.class == 0) {
                    // goto LABEL_289;
                }
                if (Long.class == 0) {
                    // goto LABEL_289;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_289;
                }
                v99 = Long.valueOf();
                v93[1] = v99;
                if (NativeSupport.hasException()) {
                    // goto LABEL_289;
                }
                v100 = Long.valueOf();
                v93[2] = v100;
                if (NativeSupport.hasException()) {
                    // goto LABEL_289;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_289;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_289;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_289;
                }
                v104 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_289;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_289;
                }
                if (Set.class == 0) {
                    // goto LABEL_289;
                }
                if (self.add == 0) {
                    // goto LABEL_289;
                }
                if (v38 == 0) {
                    v78 = env;
                    if (NullPointerException.class != 0) {
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_289:
                        v216 = NativeSupport.exceptionOccurred();
                    } else {
                        // label LABEL_313:
                        v216 = NativeSupport.raw(a1);
                    }
                    // label LABEL_290:
                    v273 = env;
                    if (Pl.class != 0) {
                        if ((NativeSupport.raw(a1, v216, Pl.class)) == 0) {
                            v289 = v216 instanceof Pl;
                            // goto LABEL_342;
                        }
                        if (((int)(NativeSupport.raw(34080, v395))) != 0) {
                            // goto LABEL_293;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_312;
                        }
                        if (lookup == 0) {
                            // goto LABEL_312;
                        }
                        v291 = Object.lookup();
                        // goto LABEL_312;
                        v276 = env;
                        if (Class.class == 0) {
                            // goto LABEL_339;
                        }
                        v294 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v276 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_339;
                        }
                        NativeSupport.raw(a1, v294, 0, MethodHandles.Lookup.class);
                        v276 = env;
                        if (String.class == 0) {
                            // goto LABEL_339;
                        }
                        NativeSupport.raw(a1, v294, 1, String.class);
                        v276 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_339;
                        }
                        NativeSupport.raw(a1, v294, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_312;
                        }
                        v301 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_312;
                        }
                        // goto LABEL_312;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_312;
                        }
                        v303 = env;
                        if (self.findStatic == 0) {
                            v292 = NativeSupport.raw(a1);
                            // goto LABEL_340;
                        }
                        v390 = NativeSupport.raw(a1, aBxes);
                        v291.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_312;
                        }
                        v309 = env;
                        if (Class.class == 0) {
                            // goto LABEL_387;
                        }
                        v310 = NativeSupport.raw(a1, 3, Class.class, 0, v390, v301, MethodHandles.Lookup.class);
                        v309 = env;
                        if (Object.class == 0) {
                            // goto LABEL_387;
                        }
                        NativeSupport.raw(a1, v310, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_338;
                        }
                        v315 = env;
                        if (Long.TYPE != 0) {
                            v317 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v310[1] = v317;
                            v310[2] = Long.TYPE;
                            if ((MethodType.class == 0) || (, v320 = MethodType.methodType(), NativeSupport.hasException())) {
                                // label LABEL_338:
                            } else {
                                v309 = env;
                                v322 = NativeSupport.raw(a1, 3, Object.class, 0, v310);
                                v322[0] = v291;
                                v322[1] = "\u00ea";
                                v322[2] = v320;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_338;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_338;
                                }
                                v395 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_338;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_338;
                                }
                                v395 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_338;
                                }
                                v385 = NewGlobalRef(v395);
                                v395 = sub_46EF4360ED20(a1, 34080, v385);
                                // label LABEL_293:
                                v276 = env;
                                v277 = NativeSupport.raw(a1, 3, Object.class, 0);
                                v277[0] = v216;
                                v283 = Long.valueOf();
                                v277[1] = v283;
                                v284 = Long.valueOf();
                                v277[2] = v284;
                                v288 = InternalUtil.invokeSpread();
                                if (v288 != 0) {
                                    Throw();
                                    // goto LABEL_312;
                                }
                                v382 = env;
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // goto LABEL_312;
                                v292 = NativeSupport.raw(a1);
                                // label LABEL_340:
                                v225 = env;
                                v289 = NativeSupport.raw(a1, v292, Pl.class);
                                // label LABEL_342:
                                if (v289 != 0) {
                                    // goto LABEL_344;
                                }
                                // goto LABEL_286;
                                // label LABEL_356:
                                NativeSupport.raw(a1);
                                // goto LABEL_286;
                                // label LABEL_312:
                                v292 = NativeSupport.exceptionOccurred();
                                // goto LABEL_340;
                                // label LABEL_339:
                                v292 = NativeSupport.raw(a1);
                                // goto LABEL_340;
                                // label LABEL_387:
                                v328 = NativeSupport.raw(a1);
                            }
                        } else {
                            v328 = NativeSupport.raw(a1);
                        }
                        if ((v328 instanceof Pl) != 0) {
                            // label LABEL_344:
                            if (((int)(NativeSupport.raw(34081, v395))) != 0) {
                                // label LABEL_345:
                                v331 = new Object[3];
                                v331[0] = v328;
                                v336 = Long.valueOf();
                                v331[1] = v336;
                                v337 = Long.valueOf();
                                v331[2] = v337;
                                v341 = InternalUtil.invokeSpread();
                                if (v341 != 0) {
                                    // label LABEL_250:
                                    Throw();
                                    // goto LABEL_254;
                                }
                                // label LABEL_405:
                                // label LABEL_406:
                                // label LABEL_253:
                            } else {
                                v343 = Object.lookup();
                                v345 = new Class[3];
                                v345[0] = MethodHandles.Lookup.class;
                                v345[1] = String.class;
                                v345[2] = MethodType.class;
                                v352 = MethodType.methodType();
                                v343.findStatic();
                                v357 = new Class[3];
                                v357[0] = Object.class;
                                v357[1] = Long.TYPE;
                                v357[2] = Long.TYPE;
                                v366 = MethodType.methodType();
                                v368 = new Object[3];
                                v368[0] = v343;
                                v368[1] = "\u00ea";
                                v368[2] = v366;
                                v395 = InternalUtil.invokeMethodHandle();
                                v395 = InternalUtil.spreadOf();
                                v374 = NewGlobalRef(v395);
                                v395 = sub_46EF4360ED20(a1, 34081, v374);
                                // goto LABEL_345;
                            }
                        } else {
                            Throw(v328);
                        }
                        // goto LABEL_254;
                        v217 = NativeSupport.exceptionOccurred();
                    } else {
                        NativeSupport.raw(a1);
                    }
                    // goto LABEL_286;
                }
                v396 = v341.add(&0xECB93362AE650C85);
                if (NativeSupport.hasException()) {
                    // goto LABEL_289;
                }
            }
            if (self == 0) {
                v78 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_313;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_289;
                }
            }
            if (iQ.class == 0) {
                // goto LABEL_289;
            }
            if (self.f == 0) {
                // goto LABEL_289;
            }
            v396 = self.f;
            if (NativeSupport.hasException()) {
                // goto LABEL_289;
            }
            if (((int)v396) == 0) {
                // goto LABEL_120;
            }
            // label LABEL_116:
            if (Set.class == 0) {
                // goto LABEL_254;
            }
            if (self.add == 0) {
                // goto LABEL_254;
            }
            if (v38 == 0) {
                // goto LABEL_253;
                // goto LABEL_254;
            }
            v396 = v38.add(v396);
            if (NativeSupport.hasException()) {
                // goto LABEL_254;
            }
            // label LABEL_120:
            if (v36 != 0) {
                break;
            }
            if (((int)v403) >= 0xFF) {
            } else {
                v109 = v403 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_254;
            }
        }
        v149 = env;
        if (SO.class == 0) {
            v217 = NativeSupport.raw(a1);
            v219 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_286;
            }
            if ((NativeSupport.raw(a1, v217, Pl.class)) == 0) {
                // label LABEL_286:
                Throw(v217);
                // goto LABEL_254;
            }
            // goto LABEL_239;
        }
        v150 = NativeSupport.raw(a1, SO.class);
        if (v150 == 0) {
            // goto LABEL_236;
        }
        v399 = 0;
        if (arg0[0] == 0) {
            v222 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_164;
            // goto LABEL_236;
            // goto LABEL_391;
        }
        // label LABEL_164:
        if (iQ.class == 0) {
            // goto LABEL_236;
        }
        if (self.f == 0) {
            // goto LABEL_236;
        }
        v400 = arg0[0].f;
        if (NativeSupport.hasException()) {
            // goto LABEL_236;
        }
        if (((int)v400) == 0) {
            // goto LABEL_184;
        }
        if (Object.class == 0) {
            // goto LABEL_236;
        }
        // goto LABEL_236;
        if (Long.class == 0) {
            // goto LABEL_236;
        }
        if (Long.class == 0) {
            // goto LABEL_236;
        }
        v156 = env;
        if (Long.valueOf == 0) {
            v223 = NativeSupport.raw(a1);
            // goto LABEL_237;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_236;
        }
        v157 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+4);
        v413[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_236;
        }
        if (v397 == 0) {
            // goto LABEL_389;
        }
        v397[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // label LABEL_236:
            v223 = NativeSupport.exceptionOccurred();
            // label LABEL_237:
            v225 = env;
            if (Pl.class == 0) {
                // goto LABEL_356;
            }
            if ((NativeSupport.raw(a1, v223, Pl.class)) == 0) {
                // goto LABEL_286;
            }
            // label LABEL_239:
            if (((int)(NativeSupport.raw(34083, v395))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_254;
                }
                if (lookup == 0) {
                    // goto LABEL_254;
                }
                v239 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_254;
                }
                // goto LABEL_254;
                if (Class.class == 0) {
                    // goto LABEL_254;
                }
                v241 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_254;
                }
                v241[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_254;
                }
                v241[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_254;
                }
                v241[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_254;
                }
                v248 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_254;
                }
                // goto LABEL_254;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_254;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_254;
                }
                v239.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_254;
                }
                // goto LABEL_254;
                if (Class.class == 0) {
                    // goto LABEL_254;
                }
                v253 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_254;
                }
                v253[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_254;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_254;
                }
                v253[1] = Long.TYPE;
                v253[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_254;
                }
                v262 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_254;
                }
                if (Object.class == 0) {
                    // goto LABEL_254;
                }
                v264 = new Object[3];
                v264[0] = v239;
                v264[1] = "\u00ea";
                v264[2] = v262;
                if (InternalUtil.class == 0) {
                    // goto LABEL_254;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_254;
                }
                v395 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_254;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_254;
                }
                v395 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_254;
                }
                v270 = NewGlobalRef(v395);
                v395 = sub_46EF4360ED20(a1, 34083, v270);
            }
            v227 = new Object[3];
            v227[0] = v223;
            v232 = Long.valueOf();
            v227[1] = v232;
            v233 = Long.valueOf();
            v227[2] = v233;
            v237 = InternalUtil.invokeSpread();
            if (v237 == 0) {
                // goto LABEL_251;
            }
            // goto LABEL_250;
            // label LABEL_254:
            if (0 != 0) {
                PopLocalFrame(0);
            }
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_389;
        }
        arg0[0][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_236;
        }
        if (iQ.class == 0) {
            // goto LABEL_236;
        }
        if (self.a == 0) {
            // goto LABEL_236;
        }
        if (arg0[0] == 0) {
            // label LABEL_389:
            v222 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_236;
            // label LABEL_391:
            v223 = NativeSupport.raw(a1);
            // goto LABEL_237;
        }
        v400 = arg0[0].a(arg0[0]);
        if (NativeSupport.hasException()) {
            // goto LABEL_236;
        }
        if (((int)v400) != 0) {
            // label LABEL_184:
            v400 = 22692;
            if (((int)(NativeSupport.raw(34088, v395))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_254;
                }
                if (lookup == 0) {
                    // goto LABEL_254;
                }
                v164 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_254;
                }
                // goto LABEL_254;
                if (Class.class == 0) {
                    // goto LABEL_254;
                }
                v166 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_254;
                }
                v166[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_254;
                }
                v166[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_254;
                }
                v166[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_254;
                }
                v173 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_254;
                }
                // goto LABEL_254;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_254;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_254;
                }
                v164.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_254;
                }
                if (Integer.class == 0) {
                    // goto LABEL_254;
                }
                if (Integer.TYPE == 0) {
                    // goto LABEL_254;
                }
                if (Class.class == 0) {
                    // goto LABEL_254;
                }
                v182 = new Class[2];
                v182[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_254;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_254;
                }
                v182[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_254;
                }
                v189 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_254;
                }
                if (Object.class == 0) {
                    // goto LABEL_254;
                }
                v191 = new Object[3];
                v191[0] = v164;
                v191[1] = "d";
                v191[2] = v189;
                if (InternalUtil.class == 0) {
                    // goto LABEL_254;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_254;
                }
                v395 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_254;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_254;
                }
                v395 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_254;
                }
                v197 = NewGlobalRef(v395);
                v395 = sub_46EF4360ED20(a1, 34088, v197);
            }
            if (Object.class == 0) {
                // goto LABEL_254;
            }
            v199 = new Object[2];
            if (Integer.class == 0) {
                // goto LABEL_254;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_254;
            }
            v203 = Integer.valueOf();
            v199[0] = v203;
            if (NativeSupport.hasException()) {
                // goto LABEL_254;
            }
            if (Long.class == 0) {
                // goto LABEL_254;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_254;
            }
            v207 = Long.valueOf();
            v199[1] = v207;
            if (NativeSupport.hasException()) {
                // goto LABEL_254;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_254;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_254;
            }
            v211 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_254;
            }
            if (Integer.class == 0) {
                // goto LABEL_254;
            }
            if (self.intValue == 0) {
                // goto LABEL_254;
            }
            v400 = v211.intValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_254;
            }
        } else {
            if (arg0[0] == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_254;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_254;
                }
            }
            if (iQ.class == 0) {
                // goto LABEL_254;
            }
            if (self.J == 0) {
                // goto LABEL_254;
            }
            v400 = arg0[0].J;
            if (NativeSupport.hasException()) {
                // goto LABEL_254;
            }
            v400 = v400 + 1;
        }
        if (SO.class == 0) {
            // goto LABEL_254;
        }
        if (self. >= init>) {
            // goto LABEL_254;
        }
        if (0xECB93362AE650C85 == 0) {
            // goto LABEL_405;
        }
        super.<init>(v24);
        if (NativeSupport.hasException()) {
            // goto LABEL_254;
        }
        if (0 != 0) {
            PopLocalFrame(v237);
        }
    }

    private static void lambda$givesBack$0(long arg0, boolean[] arg1, tt arg2, wX arg3, i9 arg4) {
        // non-native method; body present in original jar bytecode
    }

    private static double lambda$nearestFirst$0(mz arg0, long arg1, wX arg2) {
        // non-native method; body present in original jar bytecode
        return 0.0;
    }

    private static void lambda$lavaFlowing$0(long arg0, jB[] arg1, wX arg2, i9 arg3) {
        // non-native method; body present in original jar bytecode
    }

    private static void lambda$lavaPoured$0(Set arg0, long arg1, wX arg2, i9 arg3) {
        // non-native method; body present in original jar bytecode
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3b43ab70  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3b43ab80  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x72E7;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (iQ.c == 0) {
            // goto LABEL_206;
        }
        v158 = iQ.c.get(v9);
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
        if (iQ.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= iQ.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(iQ.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(iQ.b, v40, 2);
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
        if (iQ.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = iQ.d.get(v158);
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
            if (((int)(NativeSupport.raw(34082, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 34082, v119);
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
            if (((int)(NativeSupport.raw(34084, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 34084, v125);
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
                        if (((int)(NativeSupport.raw(34089, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x510069002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 34089, v155);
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
            if (iQ.class == 0) {
                // goto LABEL_185;
            }
            if (iQ.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (iQ.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, iQ.class, iQ.d);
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
        if (iQ.c == 0) {
            // goto LABEL_206;
        }
        v158 = iQ.c.putIfAbsent(v9);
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

    // native EA: 0x46ef3b43ce60  ((IJIIJ)I)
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

    // native EA: 0x46ef3b43cf30  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = iQ.a(v73);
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

    // native EA: 0x46ef3b43db30  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (iQ.class == 0) {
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
        if (((int)(NativeSupport.raw(34085, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 34085, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(34086, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 34086, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(34087, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 34087, v86);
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

    // native EA: 0x46ef3b43eda0  ((JJ)I)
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
        if (iQ.class == 0) {
            // goto LABEL_138;
        }
        if (iQ.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (iQ.g == 0) {
            // goto LABEL_135;
        }
        if (v6 >= iQ.g.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (iQ.g[0] != 0) {
            // goto LABEL_7;
        }
        if (iQ.class == 0) {
            // goto LABEL_138;
        }
        if (iQ.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (iQ.e == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= iQ.e.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((iQ.e[0] != 0) && ((iQ.e[0] instanceof String) != 0)) {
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
                    v62 = ((-16) + ((v5 >> 35) & 0x7F)) + ((((-16) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = iQ.e[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (iQ.e[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = iQ.e[0].toCharArray();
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
                        if (iQ.class == 0) {
                            break;
                        }
                        if (iQ.g == 0) {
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
                        if (iQ.g == 0) {
                            // goto LABEL_135;
                        }
                        iQ.g[(int)v6] = v50;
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

    // native EA: 0x46ef3b43fc60  (()V)
    // lift confidence: low
    private static void a() {
            long v35;
            long v37;
            long v39;
            long v41;
            long v43;
            long v45;
            long v46;
            long v48;
            long v49;
            long v51;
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
            long v82;
            long v84;
            long v85;
            long v87;
            long v96;
            long v98;
            long v100;
            long v102;
            long v104;
            long v106;
            long v108;
            long v110;
            long v112;
            long v114;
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
            long v340;
            long v341;
            long v342;
            long v343;
            long v344;
            long v345;
            long v346;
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
            Object[] v514 = new Object[4];
            Object[] v517 = new Object[4];
            Object[] v520 = new Object[4];
            Object[] v523 = new Object[4];
            Object[] v526 = new Object[4];
            Object[] v529 = new Object[3];
            Object[] v531 = new Object[3];
            Object[] v533 = new Object[4];
            Object[] v535 = new Object[4];
            Object[] v537 = new Object[5];
            Object[] v540 = new Object[5];
            Object[] v543 = new Object[5];
            Object[] v546 = new Object[5];
            Object[] v549 = new Object[5];
            Object[] v552 = new Object[5];
            Object[] v555 = new Object[5];
            Object[] v558 = new Object[5];
            Object[] v561 = new Object[5];
            Object[] v564 = new Object[5];
            Object[] v567 = new Object[5];
            Object[] v570 = new Object[5];
            Object[] v573 = new Object[5];
            Object[] v576 = new Object[4];
            Object[] v578 = new Object[7];
            Object[] v581 = new Object[8];
            Object[] v604 = new Object[8];
            Object[] v607 = new Object[8];
            Object[] v620 = new Object[8];
            Object[] v623 = new Object[8];
            Object[] v626 = new Object[8];
            Object[] v629 = new Object[8];
            Object[] v632 = new Object[8];
            Object[] v645 = new Object[4];
            Object[] v646 = new Object[4];
            Object[] v647 = new Object[7];
            Object[] v649 = new Object[8];
            Object[] v651 = new Object[8];
            Object[] v653 = new Object[8];
            Object[] v655 = new Object[8];
            Object[] v657 = new Object[8];
            Object[] v659 = new Object[6];
            Object[] v660 = new Object[6];
            Object[] v661 = new Object[6];
            Object[] v662 = new Object[6];
            Object[] v663 = new Object[6];
            Object[] v664 = new Object[6];
            Object[] v665 = new Object[6];
            Object[] v666 = new Object[6];
            Object[] v667 = new Object[6];
            Object[] v668 = new Object[6];
            Object[] v669 = new Object[11];
            Object[] v671 = new Object[10];
            Object[] v672 = new Object[15];

        if (((int)(NativeSupport.raw(34090, v414))) != 0) {
            if (iQ.e != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v39 = NativeSupport.newString(&0x30007E006C0012);
            v414 = v39.intern();
            v41 = NewGlobalRef(v414);
            v414 = sub_46EF4360ED20(env, 34090, v41);
            if (iQ.e != 0) {
                // label LABEL_7:
                iQ.e[0] = v414;
                if (((int)(NativeSupport.raw(34091, v413))) != 0) {
                } else {
                    __rdtsc();
                    v43 = NativeSupport.newString(&0x56007900780062);
                    v413 = v43.intern();
                    v45 = NewGlobalRef(v413);
                    v413 = sub_46EF4360ED20(env, 34091, v45);
                }
                iQ.e[1] = v413;
                iQ.e[2] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(34092, v412))) != 0) {
                    if (iQ.g != 0) {
                        // label LABEL_20:
                        iQ.g[2] = v412;
                        if (((int)(NativeSupport.raw(34093, v411))) != 0) {
                        } else {
                            __rdtsc();
                            v49 = NativeSupport.newString(&0x750071003F003C);
                            v411 = v49.intern();
                            v51 = NewGlobalRef(v411);
                            v411 = sub_46EF4360ED20(env, 34093, v51);
                        }
                        iQ.e[3] = v411;
                        if (((int)(NativeSupport.raw(34094, v410))) != 0) {
                        } else {
                            __rdtsc();
                            v52 = NativeSupport.newString(&0x64000D005B0018);
                            v410 = v52.intern();
                            v54 = NewGlobalRef(v410);
                            v410 = sub_46EF4360ED20(env, 34094, v54);
                        }
                        iQ.e[4] = v410;
                        if (((int)(NativeSupport.raw(34095, v409))) != 0) {
                        } else {
                            __rdtsc();
                            v55 = NativeSupport.newString(&0x3D000C003B0013);
                            v409 = v55.intern();
                            v57 = NewGlobalRef(v409);
                            v409 = sub_46EF4360ED20(env, 34095, v57);
                        }
                        iQ.e[5] = v409;
                        if (((int)(NativeSupport.raw(34096, v408))) != 0) {
                        } else {
                            __rdtsc();
                            v58 = NativeSupport.newString(&0x2E007F00540062);
                            v408 = v58.intern();
                            v60 = NewGlobalRef(v408);
                            v408 = sub_46EF4360ED20(env, 34096, v60);
                        }
                        iQ.e[6] = v408;
                        if (((int)(NativeSupport.raw(34097, v407))) != 0) {
                        } else {
                            __rdtsc();
                            v61 = NativeSupport.newString(&0x47001B002D0043);
                            v407 = v61.intern();
                            v63 = NewGlobalRef(v407);
                            v407 = sub_46EF4360ED20(env, 34097, v63);
                        }
                        iQ.e[7] = v407;
                        if (((int)(NativeSupport.raw(34098, v406))) != 0) {
                        } else {
                            __rdtsc();
                            v64 = NativeSupport.newString(&0x30046001F0014);
                            v406 = v64.intern();
                            v66 = NewGlobalRef(v406);
                            v406 = sub_46EF4360ED20(env, 34098, v66);
                        }
                        iQ.e[8] = v406;
                        if (((int)(NativeSupport.raw(34099, v405))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v67 = NativeSupport.newString(stack);
                            v405 = v67.intern();
                            v69 = NewGlobalRef(v405);
                            v405 = sub_46EF4360ED20(env, 34099, v69);
                        }
                        iQ.e[9] = v405;
                        if (((int)(NativeSupport.raw(34100, v404))) != 0) {
                        } else {
                            __rdtsc();
                            v70 = NativeSupport.newString(&0x680042000D0070);
                            v404 = v70.intern();
                            v72 = NewGlobalRef(v404);
                            v404 = sub_46EF4360ED20(env, 34100, v72);
                        }
                        iQ.e[10] = v404;
                        if (((int)(NativeSupport.raw(34101, v403))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v73 = NativeSupport.newString(stack);
                            v403 = v73.intern();
                            v75 = NewGlobalRef(v403);
                            v403 = sub_46EF4360ED20(env, 34101, v75);
                        }
                        iQ.e[11] = v403;
                        if (((int)(NativeSupport.raw(34102, v402))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v76 = NativeSupport.newString(&0x27006F0039003D);
                            v402 = v76.intern();
                            v78 = NewGlobalRef(v402);
                            v402 = sub_46EF4360ED20(env, 34102, v78);
                        }
                        iQ.e[12] = v402;
                        if (((int)(NativeSupport.raw(34103, v401))) != 0) {
                        } else {
                            __rdtsc();
                            v79 = NativeSupport.newString(&0x59005A00270050);
                            v401 = v79.intern();
                            v81 = NewGlobalRef(v401);
                            v401 = sub_46EF4360ED20(env, 34103, v81);
                        }
                        iQ.e[13] = v401;
                        if (((int)(NativeSupport.raw(34104, v400))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v82 = NativeSupport.newString(stack);
                            v400 = v82.intern();
                            v84 = NewGlobalRef(v400);
                            v400 = sub_46EF4360ED20(env, 34104, v84);
                        }
                        iQ.e[14] = v400;
                        iQ.e[15] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(34105, v399))) == 0) {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v35 = NativeSupport.newString(stack);
                            v399 = v35.intern();
                            v37 = NewGlobalRef(v399);
                            v399 = sub_46EF4360ED20(env, 34105, v37);
                        }
                        if (iQ.g != 0) {
                            iQ.g[15] = v399;
                            if (((int)(NativeSupport.raw(34107, v398))) != 0) {
                            } else {
                                __rdtsc();
                                v85 = NativeSupport.newString(&0x25000A00550064);
                                v398 = v85.intern();
                                v87 = NewGlobalRef(v398);
                                v398 = sub_46EF4360ED20(env, 34107, v87);
                            }
                            iQ.e[16] = v398;
                            iQ.e[17] = Long.TYPE;
                            if (((int)(NativeSupport.raw(34108, v397))) == 0) {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v96 = NativeSupport.newString(stack);
                                v397 = v96.intern();
                                v98 = NewGlobalRef(v397);
                                v397 = sub_46EF4360ED20(env, 34108, v98);
                            }
                            if (iQ.g != 0) {
                                iQ.g[17] = v397;
                                if (((int)(NativeSupport.raw(34110, v396))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v100 = NativeSupport.newString(&0x38004D00360007);
                                    v396 = v100.intern();
                                    v102 = NewGlobalRef(v396);
                                    v396 = sub_46EF4360ED20(env, 34110, v102);
                                }
                                iQ.e[18] = v396;
                                if (((int)(NativeSupport.raw(34111, v395))) != 0) {
                                } else {
                                    __rdtsc();
                                    v104 = NativeSupport.newString(&0x2700610026006E);
                                    v395 = v104.intern();
                                    v106 = NewGlobalRef(v395);
                                    v395 = sub_46EF4360ED20(env, 34111, v106);
                                }
                                iQ.e[19] = v395;
                                if (((int)(NativeSupport.raw(34112, v394))) != 0) {
                                } else {
                                    __rdtsc();
                                    v108 = NativeSupport.newString(&0x43003400010053);
                                    v394 = v108.intern();
                                    v110 = NewGlobalRef(v394);
                                    v394 = sub_46EF4360ED20(env, 34112, v110);
                                }
                                iQ.e[20] = v394;
                                if (((int)(NativeSupport.raw(34113, v393))) != 0) {
                                } else {
                                    __rdtsc();
                                    v112 = NativeSupport.newString(&0x54005700000008);
                                    v393 = v112.intern();
                                    v114 = NewGlobalRef(v393);
                                    v393 = sub_46EF4360ED20(env, 34113, v114);
                                }
                                iQ.e[21] = v393;
                                iQ.e[22] = Double.TYPE;
                                if (((int)(NativeSupport.raw(34114, v392))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v123 = NativeSupport.newString(stack);
                                    v392 = v123.intern();
                                    v125 = NewGlobalRef(v392);
                                    v392 = sub_46EF4360ED20(env, 34114, v125);
                                }
                                if (iQ.g != 0) {
                                    iQ.g[22] = v392;
                                    if (((int)(NativeSupport.raw(34115, v391))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v127 = NativeSupport.newString(&0x24007000420045);
                                        v391 = v127.intern();
                                        v129 = NewGlobalRef(v391);
                                        v391 = sub_46EF4360ED20(env, 34115, v129);
                                    }
                                    iQ.e[23] = v391;
                                    if (((int)(NativeSupport.raw(34116, v390))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v131 = NativeSupport.newString(stack);
                                        v390 = v131.intern();
                                        v133 = NewGlobalRef(v390);
                                        v390 = sub_46EF4360ED20(env, 34116, v133);
                                    }
                                    iQ.e[24] = v390;
                                    if (((int)(NativeSupport.raw(34117, v389))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v135 = NativeSupport.newString(stack);
                                        v389 = v135.intern();
                                        v137 = NewGlobalRef(v389);
                                        v389 = sub_46EF4360ED20(env, 34117, v137);
                                    }
                                    iQ.e[25] = v389;
                                    if (((int)(NativeSupport.raw(34118, v388))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v139 = NativeSupport.newString(stack);
                                        v388 = v139.intern();
                                        v141 = NewGlobalRef(v388);
                                        v388 = sub_46EF4360ED20(env, 34118, v141);
                                    }
                                    iQ.e[26] = v388;
                                    if (((int)(NativeSupport.raw(34120, v387))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v143 = NativeSupport.newString(stack);
                                        v387 = v143.intern();
                                        v145 = NewGlobalRef(v387);
                                        v387 = sub_46EF4360ED20(env, 34120, v145);
                                    }
                                    iQ.e[27] = v387;
                                    if (((int)(NativeSupport.raw(34121, v386))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        v147 = NativeSupport.newString(&0x5500010053006A);
                                        v386 = v147.intern();
                                        v149 = NewGlobalRef(v386);
                                        v386 = sub_46EF4360ED20(env, 34121, v149);
                                    }
                                    iQ.e[28] = v386;
                                    if (((int)(NativeSupport.raw(34122, v385))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v151 = NativeSupport.newString(stack);
                                        v385 = v151.intern();
                                        v153 = NewGlobalRef(v385);
                                        v385 = sub_46EF4360ED20(env, 34122, v153);
                                    }
                                    iQ.e[29] = v385;
                                    if (((int)(NativeSupport.raw(34124, v384))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v155 = NativeSupport.newString(&0x40017000F005E);
                                        v384 = v155.intern();
                                        v157 = NewGlobalRef(v384);
                                        v384 = sub_46EF4360ED20(env, 34124, v157);
                                    }
                                    iQ.e[30] = v384;
                                    if (((int)(NativeSupport.raw(34125, v383))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v159 = NativeSupport.newString(stack);
                                        v383 = v159.intern();
                                        v161 = NewGlobalRef(v383);
                                        v383 = sub_46EF4360ED20(env, 34125, v161);
                                    }
                                    iQ.e[31] = v383;
                                    if (((int)(NativeSupport.raw(34127, v382))) != 0) {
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
                                        v163 = NativeSupport.newString(stack);
                                        v382 = v163.intern();
                                        v165 = NewGlobalRef(v382);
                                        v382 = sub_46EF4360ED20(env, 34127, v165);
                                    }
                                    iQ.e[32] = v382;
                                    if (((int)(NativeSupport.raw(34128, v381))) != 0) {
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
                                        v167 = NativeSupport.newString(stack);
                                        v381 = v167.intern();
                                        v169 = NewGlobalRef(v381);
                                        v381 = sub_46EF4360ED20(env, 34128, v169);
                                    }
                                    iQ.e[33] = v381;
                                    if (((int)(NativeSupport.raw(34130, v380))) != 0) {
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
                                        v171 = NativeSupport.newString(&0x9007B00010060);
                                        v380 = v171.intern();
                                        v173 = NewGlobalRef(v380);
                                        v380 = sub_46EF4360ED20(env, 34130, v173);
                                    }
                                    iQ.e[34] = v380;
                                    if (((int)(NativeSupport.raw(34131, v379))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v175 = NativeSupport.newString(stack);
                                        v379 = v175.intern();
                                        v177 = NewGlobalRef(v379);
                                        v379 = sub_46EF4360ED20(env, 34131, v177);
                                    }
                                    iQ.e[35] = v379;
                                    if (((int)(NativeSupport.raw(34132, v378))) != 0) {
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
                                        v179 = NativeSupport.newString(stack);
                                        v378 = v179.intern();
                                        v181 = NewGlobalRef(v378);
                                        v378 = sub_46EF4360ED20(env, 34132, v181);
                                    }
                                    iQ.e[36] = v378;
                                    if (((int)(NativeSupport.raw(34133, v377))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v183 = NativeSupport.newString(stack);
                                        v377 = v183.intern();
                                        v185 = NewGlobalRef(v377);
                                        v377 = sub_46EF4360ED20(env, 34133, v185);
                                    }
                                    iQ.e[37] = v377;
                                    if (((int)(NativeSupport.raw(34135, v376))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v187 = NativeSupport.newString(stack);
                                        v376 = v187.intern();
                                        v189 = NewGlobalRef(v376);
                                        v376 = sub_46EF4360ED20(env, 34135, v189);
                                    }
                                    iQ.e[38] = v376;
                                    if (((int)(NativeSupport.raw(34138, v375))) != 0) {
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
                                        v191 = NativeSupport.newString(stack);
                                        v375 = v191.intern();
                                        v193 = NewGlobalRef(v375);
                                        v375 = sub_46EF4360ED20(env, 34138, v193);
                                    }
                                    iQ.e[39] = v375;
                                    if (((int)(NativeSupport.raw(34142, v374))) != 0) {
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
                                        v195 = NativeSupport.newString(stack);
                                        v374 = v195.intern();
                                        v197 = NewGlobalRef(v374);
                                        v374 = sub_46EF4360ED20(env, 34142, v197);
                                    }
                                    iQ.e[40] = v374;
                                    if (((int)(NativeSupport.raw(34143, v373))) != 0) {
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
                                        v199 = NativeSupport.newString(stack);
                                        v373 = v199.intern();
                                        v201 = NewGlobalRef(v373);
                                        v373 = sub_46EF4360ED20(env, 34143, v201);
                                    }
                                    iQ.e[41] = v373;
                                    if (((int)(NativeSupport.raw(34144, v372))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v203 = NativeSupport.newString(stack);
                                        v372 = v203.intern();
                                        v205 = NewGlobalRef(v372);
                                        v372 = sub_46EF4360ED20(env, 34144, v205);
                                    }
                                    iQ.e[42] = v372;
                                    if (((int)(NativeSupport.raw(34145, v371))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v207 = NativeSupport.newString(stack);
                                        v371 = v207.intern();
                                        v209 = NewGlobalRef(v371);
                                        v371 = sub_46EF4360ED20(env, 34145, v209);
                                    }
                                    iQ.e[43] = v371;
                                    if (((int)(NativeSupport.raw(34146, v370))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v211 = NativeSupport.newString(stack);
                                        v370 = v211.intern();
                                        v213 = NewGlobalRef(v370);
                                        v370 = sub_46EF4360ED20(env, 34146, v213);
                                    }
                                    iQ.e[44] = v370;
                                    if (((int)(NativeSupport.raw(34147, v369))) != 0) {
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
                                        v369 = v215.intern();
                                        v217 = NewGlobalRef(v369);
                                        v369 = sub_46EF4360ED20(env, 34147, v217);
                                    }
                                    iQ.e[45] = v369;
                                    if (((int)(NativeSupport.raw(34148, v368))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v219 = NativeSupport.newString(stack);
                                        v368 = v219.intern();
                                        v221 = NewGlobalRef(v368);
                                        v368 = sub_46EF4360ED20(env, 34148, v221);
                                    }
                                    iQ.e[46] = v368;
                                    if (((int)(NativeSupport.raw(34149, v367))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v223 = NativeSupport.newString(stack);
                                        v367 = v223.intern();
                                        v225 = NewGlobalRef(v367);
                                        v367 = sub_46EF4360ED20(env, 34149, v225);
                                    }
                                    iQ.e[47] = v367;
                                    if (((int)(NativeSupport.raw(34150, v366))) != 0) {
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
                                        v366 = v227.intern();
                                        v229 = NewGlobalRef(v366);
                                        v366 = sub_46EF4360ED20(env, 34150, v229);
                                    }
                                    iQ.e[48] = v366;
                                    if (((int)(NativeSupport.raw(34151, v365))) != 0) {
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
                                        v231 = NativeSupport.newString(stack);
                                        v365 = v231.intern();
                                        v233 = NewGlobalRef(v365);
                                        v365 = sub_46EF4360ED20(env, 34151, v233);
                                    }
                                    iQ.e[49] = v365;
                                    if (((int)(NativeSupport.raw(34153, v364))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v235 = NativeSupport.newString(stack);
                                        v364 = v235.intern();
                                        v237 = NewGlobalRef(v364);
                                        v364 = sub_46EF4360ED20(env, 34153, v237);
                                    }
                                    iQ.e[50] = v364;
                                    if (((int)(NativeSupport.raw(34154, v363))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v239 = NativeSupport.newString(stack);
                                        v363 = v239.intern();
                                        v241 = NewGlobalRef(v363);
                                        v363 = sub_46EF4360ED20(env, 34154, v241);
                                    }
                                    iQ.e[51] = v363;
                                    if (((int)(NativeSupport.raw(34155, v362))) != 0) {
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
                                        v243 = NativeSupport.newString(stack);
                                        v362 = v243.intern();
                                        v245 = NewGlobalRef(v362);
                                        v362 = sub_46EF4360ED20(env, 34155, v245);
                                    }
                                    iQ.e[52] = v362;
                                    if (((int)(NativeSupport.raw(34156, v361))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v247 = NativeSupport.newString(stack);
                                        v361 = v247.intern();
                                        v249 = NewGlobalRef(v361);
                                        v361 = sub_46EF4360ED20(env, 34156, v249);
                                    }
                                    iQ.e[53] = v361;
                                    if (((int)(NativeSupport.raw(34157, v360))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v251 = NativeSupport.newString(stack);
                                        v360 = v251.intern();
                                        v253 = NewGlobalRef(v360);
                                        v360 = sub_46EF4360ED20(env, 34157, v253);
                                    }
                                    iQ.e[54] = v360;
                                    if (((int)(NativeSupport.raw(34159, v359))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v255 = NativeSupport.newString(stack);
                                        v359 = v255.intern();
                                        v257 = NewGlobalRef(v359);
                                        v359 = sub_46EF4360ED20(env, 34159, v257);
                                    }
                                    iQ.e[55] = v359;
                                    if (((int)(NativeSupport.raw(34161, v358))) != 0) {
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
                                        v259 = NativeSupport.newString(stack);
                                        v358 = v259.intern();
                                        v261 = NewGlobalRef(v358);
                                        v358 = sub_46EF4360ED20(env, 34161, v261);
                                    }
                                    iQ.e[56] = v358;
                                    if (((int)(NativeSupport.raw(34164, v357))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v263 = NativeSupport.newString(stack);
                                        v357 = v263.intern();
                                        v265 = NewGlobalRef(v357);
                                        v357 = sub_46EF4360ED20(env, 34164, v265);
                                    }
                                    iQ.e[57] = v357;
                                    if (((int)(NativeSupport.raw(34170, v356))) != 0) {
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
                                        v267 = NativeSupport.newString(&0x7300120008004F);
                                        v356 = v267.intern();
                                        v269 = NewGlobalRef(v356);
                                        v356 = sub_46EF4360ED20(env, 34170, v269);
                                    }
                                    iQ.e[58] = v356;
                                    if (((int)(NativeSupport.raw(34171, v355))) != 0) {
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
                                        v271 = NativeSupport.newString(stack);
                                        v355 = v271.intern();
                                        v273 = NewGlobalRef(v355);
                                        v355 = sub_46EF4360ED20(env, 34171, v273);
                                    }
                                    iQ.e[59] = v355;
                                    if (((int)(NativeSupport.raw(34174, v354))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v275 = NativeSupport.newString(stack);
                                        v354 = v275.intern();
                                        v277 = NewGlobalRef(v354);
                                        v354 = sub_46EF4360ED20(env, 34174, v277);
                                    }
                                    iQ.e[60] = v354;
                                    if (((int)(NativeSupport.raw(34175, v353))) != 0) {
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
                                        v353 = v279.intern();
                                        v281 = NewGlobalRef(v353);
                                        v353 = sub_46EF4360ED20(env, 34175, v281);
                                    }
                                    iQ.e[61] = v353;
                                    if (((int)(NativeSupport.raw(34177, v352))) != 0) {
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
                                        v352 = v283.intern();
                                        v285 = NewGlobalRef(v352);
                                        v352 = sub_46EF4360ED20(env, 34177, v285);
                                    }
                                    iQ.e[62] = v352;
                                    if (((int)(NativeSupport.raw(34178, v351))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v287 = NativeSupport.newString(stack);
                                        v351 = v287.intern();
                                        v289 = NewGlobalRef(v351);
                                        v351 = sub_46EF4360ED20(env, 34178, v289);
                                    }
                                    iQ.e[63] = v351;
                                    if (((int)(NativeSupport.raw(34180, v350))) != 0) {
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
                                        v291 = NativeSupport.newString(stack);
                                        v350 = v291.intern();
                                        v293 = NewGlobalRef(v350);
                                        v350 = sub_46EF4360ED20(env, 34180, v293);
                                    }
                                    iQ.e[64] = v350;
                                    if (((int)(NativeSupport.raw(34181, v349))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v295 = NativeSupport.newString(stack);
                                        v349 = v295.intern();
                                        v297 = NewGlobalRef(v349);
                                        v349 = sub_46EF4360ED20(env, 34181, v297);
                                    }
                                    iQ.e[65] = v349;
                                    if (((int)(NativeSupport.raw(34183, v348))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v299 = NativeSupport.newString(stack);
                                        v348 = v299.intern();
                                        v301 = NewGlobalRef(v348);
                                        v348 = sub_46EF4360ED20(env, 34183, v301);
                                    }
                                    iQ.e[66] = v348;
                                    if (((int)(NativeSupport.raw(34184, v347))) != 0) {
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
                                        v303 = NativeSupport.newString(&0x4D00560018001A);
                                        v347 = v303.intern();
                                        v305 = NewGlobalRef(v347);
                                        v347 = sub_46EF4360ED20(env, 34184, v305);
                                    }
                                    iQ.e[67] = v347;
                                    if (((int)(NativeSupport.raw(34186, v346))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v307 = NativeSupport.newString(stack);
                                        v346 = v307.intern();
                                        v309 = NewGlobalRef(v346);
                                        v346 = sub_46EF4360ED20(env, 34186, v309);
                                    }
                                    iQ.e[68] = v346;
                                    if (((int)(NativeSupport.raw(34188, v345))) != 0) {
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
                                        v311 = NativeSupport.newString(&0x170001006B001A);
                                        v345 = v311.intern();
                                        v313 = NewGlobalRef(v345);
                                        v345 = sub_46EF4360ED20(env, 34188, v313);
                                    }
                                    iQ.e[69] = v345;
                                    if (((int)(NativeSupport.raw(34189, v344))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v315 = NativeSupport.newString(stack);
                                        v344 = v315.intern();
                                        v317 = NewGlobalRef(v344);
                                        v344 = sub_46EF4360ED20(env, 34189, v317);
                                    }
                                    iQ.e[70] = v344;
                                    if (((int)(NativeSupport.raw(34191, v343))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v319 = NativeSupport.newString(stack);
                                        v343 = v319.intern();
                                        v321 = NewGlobalRef(v343);
                                        v343 = sub_46EF4360ED20(env, 34191, v321);
                                    }
                                    iQ.e[71] = v343;
                                    if (((int)(NativeSupport.raw(34192, v342))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v323 = NativeSupport.newString(stack);
                                        v342 = v323.intern();
                                        v325 = NewGlobalRef(v342);
                                        v342 = sub_46EF4360ED20(env, 34192, v325);
                                    }
                                    iQ.e[72] = v342;
                                    if (((int)(NativeSupport.raw(34193, v341))) != 0) {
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
                                        v327 = NativeSupport.newString(stack);
                                        v341 = v327.intern();
                                        v329 = NewGlobalRef(v341);
                                        v341 = sub_46EF4360ED20(env, 34193, v329);
                                    }
                                    iQ.e[73] = v341;
                                    if (((int)(NativeSupport.raw(34194, v340))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v331 = NativeSupport.newString(stack);
                                        v340 = v331.intern();
                                        v333 = NewGlobalRef(v340);
                                        v340 = sub_46EF4360ED20(env, 34194, v333);
                                    }
                                    iQ.e[74] = v340;
                                    if (((int)(NativeSupport.raw(34195, v339))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v335 = NativeSupport.newString(stack);
                                        v339 = v335.intern();
                                        v337 = NewGlobalRef(v339);
                                        v339 = sub_46EF4360ED20(env, 34195, v337);
                                    }
                                    iQ.e[75] = v339;
                                    return;
                                }
        }
        }
                        // label LABEL_205:
                        return;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v46 = NativeSupport.newString(stack);
                    v412 = v46.intern();
                    v48 = NewGlobalRef(v412);
                    v412 = sub_46EF4360ED20(env, 34092, v48);
                    if (iQ.g != 0) {
                        // goto LABEL_20;
                    }
                }
                // goto LABEL_205;
            }
        }
        // goto LABEL_205;
    }

    // native EA: 0x46ef3b447d20  ((JJ)Ljava/lang/Class;)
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

        v53 = iQ.a(arg0);
        v54 = v53;
        if (iQ.e == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= iQ.e.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((iQ.e[0] == 0) || (v15 = iQ.e[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((iQ.e[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (iQ.class == 0) {
            // goto LABEL_41;
        }
        if (iQ.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (iQ.g == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, iQ.class, iQ.g);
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
        if (iQ.class == 0) {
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
        if (iQ.class == 0) {
            // goto LABEL_41;
        }
        if (iQ.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, iQ.class, iQ.e);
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

    // native EA: 0x46ef3b448500  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3b448980  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (iQ.class == 0) {
            // goto LABEL_4;
        }
        if (iQ.a == 0) {
            // goto LABEL_4;
        }
        v30 = iQ.a(arg0);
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
                if (iQ.class == 0) {
                    // goto LABEL_4;
                }
                if (iQ.b == 0) {
                    // goto LABEL_4;
                }
                v30 = iQ.b(v30);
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

    // native EA: 0x46ef3b448d60  ((JJ)Ljava/lang/reflect/Field;)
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

        if (iQ.class == 0) {
            // goto LABEL_4;
        }
        if (iQ.a == 0) {
            // goto LABEL_4;
        }
        v150 = iQ.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (iQ.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (iQ.e == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= iQ.e.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (iQ.e[0] != 0) {
            v16 = iQ.e[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (iQ.g == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (iQ.g == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < iQ.g.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (iQ.g[0] != 0) {
                        v150 = iQ.g[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (iQ.g[0] != 0) {
                            v150 = iQ.g[0].substring(v151);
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
                            if (iQ.class == 0) {
                                // goto LABEL_4;
                            }
                            if (iQ.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = iQ.b(v150);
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
                            if (iQ.g[0] != 0) {
                                v150 = iQ.g[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (iQ.g[0] != 0) {
                                    v150 = iQ.g[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (iQ.g[0] != 0) {
                                        v150 = iQ.g[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = iQ.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (iQ.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = iQ.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (iQ.e == 0) {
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
                                                if (iQ.e == 0) {
                                                    // goto LABEL_182;
                                                }
                                                iQ.e[(int)v151] = v124;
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
                                                        if (iQ.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (iQ.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = iQ.b(v150);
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
                                            if (iQ.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = iQ.g[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(34106, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 34106, v94);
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
                                                if (((int)(NativeSupport.raw(34109, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 34109, v148);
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
                                            if (iQ.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = iQ.g[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = iQ.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (iQ.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (iQ.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = iQ.b(&0x39A5AAA5C4F15);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = iQ.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (iQ.class == 0) {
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
        v108 = iQ.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (iQ.e[0] == 0) {
            // goto LABEL_182;
        }
        v150 = iQ.e[0].getKey();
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

    // native EA: 0x46ef3b44ad40  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3b44b4c0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (iQ.class == 0) {
            // goto LABEL_4;
        }
        if (iQ.a == 0) {
            // goto LABEL_4;
        }
        v37 = iQ.a(arg0);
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
                if (iQ.class == 0) {
                    // goto LABEL_4;
                }
                if (iQ.b == 0) {
                    // goto LABEL_4;
                }
                v37 = iQ.b(v37);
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

    // native EA: 0x46ef3b44b920  ((JJ)Ljava/lang/reflect/Method;)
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

        if (iQ.class == 0) {
            // goto LABEL_4;
        }
        if (iQ.a == 0) {
            // goto LABEL_4;
        }
        v315 = iQ.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (iQ.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (iQ.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= iQ.e.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((iQ.e[0] == 0) || (v16 = iQ.e[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = iQ.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (iQ.e[0] != 0) {
                v315 = iQ.e[0].getKey();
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
        if (iQ.class == 0) {
            // goto LABEL_4;
        }
        if (iQ.b == 0) {
            // goto LABEL_4;
        }
        v315 = iQ.b(v315);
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
                if (iQ.class == 0) {
                    // goto LABEL_4;
                }
                if (iQ.b == 0) {
                    // goto LABEL_4;
                }
                v315 = iQ.b(v315);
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
        if (iQ.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (iQ.a == 0) {
                // goto LABEL_4;
            }
            v315 = iQ.a(&AbstractMap.SimpleImmutableEntry.g[0]);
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
            if (((int)(NativeSupport.raw(34119, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 34119, v105);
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
                v315 = iQ.b(&0x39A5AAA5C4F15);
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
                            if (iQ.class == 0) {
                                // goto LABEL_4;
                            }
                            if (iQ.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = iQ.b(v315);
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
                        if (iQ.e == 0) {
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
                        if (iQ.e == 0) {
                            // goto LABEL_289;
                        }
                        iQ.e[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(34123, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 34123, v172);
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
                        if (((int)(NativeSupport.raw(34126, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 34126, v197);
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
                        if (iQ.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = iQ.e[0].getName();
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
                        if (iQ.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = iQ.e[0].getName();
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
                                if (((int)(NativeSupport.raw(34129, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 34129, v223);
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
                        if (iQ.class == 0) {
                            // goto LABEL_4;
                        }
                        if (iQ.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = iQ.b(&0x39A5AAA5C4F15);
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
            if (iQ.class == 0) {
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

    // native EA: 0x46ef3b44ee40  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 68)) > 0x26) || (, !(_bittest64(&0x4000010005, (int)(v139 - 68))))) {
            if (iQ.class == 0) {
                // goto LABEL_18;
            }
            if (iQ.class == 0) {
                // goto LABEL_18;
            }
            v16 = env;
            if (iQ.d == 0) {
                // goto LABEL_44;
            }
            v139 = NativeSupport.raw(a1, iQ.class, iQ.d, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_18:
                v25 = NativeSupport.exceptionOccurred();
                // goto LABEL_19;
            }
            v46 = env;
            if (iQ.e == 0) {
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
            v139 = NativeSupport.raw(a1, iQ.class, iQ.e);
            if (NativeSupport.hasException()) {
                // label LABEL_47:
                v47 = NativeSupport.exceptionOccurred();
                // goto LABEL_219;
            }
            v67 = env;
            if (iQ.a == 0) {
                // goto LABEL_105;
            }
            v140 = NativeSupport.raw(a1, iQ.class, iQ.a, arg4);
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
                                if (v139 == 234) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_47;
                                    }
                                } else {
                                    if (v139 == 216) {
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
        if (iQ.class == 0) {
            // goto LABEL_18;
        }
        if (iQ.class == 0) {
            // goto LABEL_18;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, iQ.class, iQ.c, arg4);
        v20 = env;
        if (iQ.e == 0) {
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
        v139 = NativeSupport.raw(a1, iQ.class, iQ.e);
        if (NativeSupport.hasException()) {
            // label LABEL_13:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        v50 = env;
        if (iQ.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_197;
        }
        v140 = NativeSupport.raw(a1, iQ.class, iQ.a, arg4);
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
                            case 'j':
                                // [stmt char_literal] 'j'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 'T':
                                // [stmt char_literal] 'T'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 'D':
                                // [stmt char_literal] 'D'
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
        if (((int)(NativeSupport.raw(34134, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 34134, v93);
        }
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(34136, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 34136, v111);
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
        if (((int)(NativeSupport.raw(34139, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 34139, v114);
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

    // native EA: 0x46ef3b450c50  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = iQ.a(arg0);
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

    // native EA: 0x46ef3b4512d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (iQ.class == 0) {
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
        if (iQ.class == 0) {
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
        if (((int)(NativeSupport.raw(34137, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 34137, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(34140, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 34140, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(34141, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 34141, v79);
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
            super.<init>(v86, iQ.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3b452480  (()V)
    // lift confidence: low
    private static void _9b53808f7c4e02a4b7123e9f14ea4eb7() {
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
            int v115;
            int v121;
            int v123;
            int v125;
            long v127;
            int v128;
            long v130;
            int v131;
            long v133;
            int v134;
            long v136;
            int v137;
            int v139;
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
            long v158;
            int v159;
            long v168;
            int v173;
            long v174;
            long v176;
            long v179;
            long v180;
            long v182;
            long v185;
            long v187;
            long v189;
            long v191;
            long v193;
            long v195;
            long v197;
            long v199;
            int v202;
            int v205;
            long v214;
            long v220;
            long v222;
            long v229;
            long v238;
            long v245;
            long v247;
            long v253;
            long v255;
            long v259;
            long v263;
            long v267;
            long v275;
            long v276;
            long v277;
            long v278;
            long v293;
            long v294;
            long v296;
            long v297;
            long v298;
            long v299;
            long v300;
            long v301;
            long v302;
            int v333;
            Object[] v334 = new Object[2];
            Object[] v336 = new Object[2];
            Object[] v338 = new Object[4];
            Object[] v340 = new Object[4];
            Object[] v341 = new Object[33];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v275 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v275 == 0) {
            // goto LABEL_278;
        }
        v275 = v275.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.ol == 0) {
            // goto LABEL_4;
        }
        v275 = odd.ol(v275);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (iQ.class == 0) {
            // goto LABEL_4;
        }
        if (iQ.a == 0) {
            // goto LABEL_4;
        }
        iQ.a = v275;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v275 = 76;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v275 = new Object[(int)v275];
        if (v275 == 0) {
            // goto LABEL_4;
        }
        if (iQ.e == 0) {
            // goto LABEL_4;
        }
        iQ.e = v275;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v275 = 76;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v275 = new String[(int)v275];
        if (v275 == 0) {
            // goto LABEL_4;
        }
        if (iQ.g == 0) {
            // goto LABEL_4;
        }
        iQ.g = v275;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (iQ.a == 0) {
            // goto LABEL_4;
        }
        iQ.a();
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
        v277.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_278;
        }
        super.<init>(v277);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (iQ.class == 0) {
            // goto LABEL_4;
        }
        if (iQ.d == 0) {
            // goto LABEL_4;
        }
        iQ.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (iQ.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v29 = iQ.a ^ 0x767233C7A4E2;
        if (((int)(NativeSupport.raw(34162, v302))) != 0) {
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
            v30 = sub_46EF4360ED20(env, 34162, v49);
        }
        v275 = Cipher.getInstance(v30);
        v276 = (int)(((int)(v275 >>> 32)) >>> 32);
        v276 = 2;
        if (((int)(NativeSupport.raw(34165, v301))) != 0) {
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
            v35 = sub_46EF4360ED20(env, 34165, v52);
        }
        v277.m256i_i64[0] = v35;
        v277.m256i_i64[0] = SecretKeyFactory.getInstance(v277);
        v277.m256i_i32[2] = 8;
        v39 = new byte[8];
        v277.m256i_i64[1] = v39;
        if (v39 != 0) {
            v277.m256i_i64[2] = v39;
            v277.m256i_i32[6] = 0;
            v278 = (int)(SHIBYTE(iQ.a));
            if ((v277.m256i_i32[6] >= v39.length) || (v277.m256i_i32[6] < 0)) {
                // label LABEL_222:
                // goto LABEL_279;
            }
            NativeSupport.setByteArrayRegion(v39, v277.m256i_u32[6], 1, v278);
            while (1) {
                v277.m256i_i64[2] = v277.m256i_i64[1];
                v277.m256i_i32[6] = 1;
                v278 = (int)((byte)(((long)(v29 << 8)) >> 56));
                if (v277.m256i_i64[1] == 0) {
                    break;
                }
                v57 = v277.m256i_i64[1].length;
                if ((v277.m256i_i32[6] >= v57) || (v277.m256i_i32[6] < 0)) {
                    // goto LABEL_222;
                }
                NativeSupport.setByteArrayRegion(v277.m256i_i64[1], v277.m256i_u32[6], 1, v278);
                if (0 >= 0xFF) {
                    v333 = *v277.m256i_i8;
                    *v277.m256i_i8 = v333;
                } else {
                    v54 = 0 + 1;
                }
                v277.m256i_i32[4] = ++v44;
                v277.m256i_i32[6] = 8;
                if (8 == 64) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v277.m256i_i64[2] = new DESKeySpec();
                    if (v277.m256i_i64[2] == 0) {
                        // goto LABEL_4;
                    }
                    *(v277.m256i_u64[2]) = *(v277.m256i_u64[1]);
                    v277.m256i_i64[1] = v277.m256i_i64[3];
                    v277.m256i_i64[2] = v277.m256i_i64[3];
                    v277.m256i_i64[3] = v277.m256i_i64[2];
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v277.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v277.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if (v277.m256i_i64[0] == 0) {
                        break;
                    }
                    v277.m256i_i64[0] = v277.m256i_i64[0].generateSecret(v277.m256i_u64[1]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v64 = new IvParameterSpec();
                    v277.m256i_i64[1] = v64;
                    if (v64 == 0) {
                        // goto LABEL_4;
                    }
                    v277.m256i_i64[2] = v64;
                    v277.m256i_i32[6] = 8;
                    v277.m256i_i64[3] = new byte[8];
                    if (v277.m256i_i64[3] == 0) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v277.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v277.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.init == 0) {
                        // goto LABEL_4;
                    }
                    if (v275 == 0) {
                        break;
                    }
                    v275.init(v276);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v275 = 14;
                    v69 = new long[14];
                    if (v69 == 0) {
                        // goto LABEL_4;
                    }
                    v275 = 0;
                    if (((int)(NativeSupport.raw(34169, v300))) != 0) {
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
                        v71 = sub_46EF4360ED20(env, 34169, v74);
                    }
                    v275 = sub_46EF4360F510(env, v71);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v276 = 0;
                    v277.m256i_i32[0] = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    // label LABEL_96:
                    if (self.substring == 0) {
                        // goto LABEL_4;
                    }
                    if (v71 == 0) {
                        break;
                    }
                    v275 = v71.substring(v276);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)(NativeSupport.raw(34173, v299))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v84 = NativeSupport.newString(stack);
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v299 = v84.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v86 = NewGlobalRef(v299);
                        v83 = sub_46EF4360ED20(env, 34173, v86);
                    }
                    if (self.getBytes == 0) {
                        // goto LABEL_4;
                    }
                    if (v275 != 0) {
                        v275 = v275.getBytes(v83);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v276 = 0;
                        v277.m256i_i64[0] = v275;
                        v277.m256i_i32[2] = 0;
                        if (v275 != 0) {
                            if ((v277.m256i_i32[2] < v275.length) && (v277.m256i_i32[2] >= 0)) {
                                v90 = GetPrimitiveArrayCritical(v275, 0);
                                v277.m256i_i32[0] = *(v90 + v277.m256i_i32[2]);
                                ReleasePrimitiveArrayCritical(v275, v90, 2);
                                v277.m256i_i64[0] = ((long)v277.m256i_u32[0]) << 56;
                                v277.m256i_i64[1] = v275;
                                v277.m256i_i32[4] = 1;
                                if ((v277.m256i_i32[4] < v275.length) && (v277.m256i_i32[4] >= 0)) {
                                    v92 = GetPrimitiveArrayCritical(v275, 0);
                                    v277.m256i_i32[2] = *(v92 + v277.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v275, v92, 2);
                                    v277.m256i_i64[2] = 2;
                                    v277.m256i_i64[0] = ((long)v277.m256i_u8[8]) << 48;
                                    v277.m256i_i64[1] = v275;
                                    if ((v277.m256i_i32[4] < v275.length) && (v277.m256i_i32[4] >= 0)) {
                                        v94 = GetPrimitiveArrayCritical(v275, 0);
                                        v277.m256i_i32[2] = *(v94 + v277.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v275, v94, 2);
                                        v277.m256i_i64[2] = 3;
                                        v277.m256i_i64[0] = ((long)v277.m256i_u8[8]) << 40;
                                        v277.m256i_i64[1] = v275;
                                        if ((v277.m256i_i32[4] < v275.length) && (v277.m256i_i32[4] >= 0)) {
                                            v96 = GetPrimitiveArrayCritical(v275, 0);
                                            v277.m256i_i32[2] = *(v96 + v277.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v275, v96, 2);
                                            v277.m256i_i64[2] = 4;
                                            v277.m256i_i64[0] = ((long)v277.m256i_u8[8]) << 32;
                                            v277.m256i_i64[1] = v275;
                                            if ((v277.m256i_i32[4] < v275.length) && (v277.m256i_i32[4] >= 0)) {
                                                v98 = GetPrimitiveArrayCritical(v275, 0);
                                                v277.m256i_i32[2] = *(v98 + v277.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v275, v98, 2);
                                                v277.m256i_i64[2] = 5;
                                                v277.m256i_i64[0] = (int)(v277.m256i_i32[2] << 24);
                                                v277.m256i_i64[1] = v275;
                                                if ((v277.m256i_i32[4] < v275.length) && (v277.m256i_i32[4] >= 0)) {
                                                    v100 = GetPrimitiveArrayCritical(v275, 0);
                                                    v277.m256i_i32[2] = *(v100 + v277.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v275, v100, 2);
                                                    v277.m256i_i64[2] = 6;
                                                    v277.m256i_i64[0] = v277.m256i_u8[8] << 16;
                                                    v277.m256i_i64[1] = v275;
                                                    if ((v277.m256i_i32[4] < v275.length) && (v277.m256i_i32[4] >= 0)) {
                                                        v102 = GetPrimitiveArrayCritical(v275, 0);
                                                        v277.m256i_i32[2] = *(v102 + v277.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v275, v102, 2);
                                                        v277.m256i_i64[2] = 7;
                                                        v277.m256i_i64[0] = (int)(v277.m256i_i16[4] << 8);
                                                        v277.m256i_i64[1] = v275;
                                                        if ((v277.m256i_i32[4] < v275.length) && (v277.m256i_i32[4] >= 0)) {
                                                            v104 = GetPrimitiveArrayCritical(v275, 0);
                                                            v277.m256i_i32[2] = *(v104 + v277.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v275, v104, 2);
                                                            v277.m256i_i64[0] = v277.m256i_u8[8];
                                                            v277.m256i_i64[1] = 0xFFFFFFFF;
                                                            *(v277.m256i_u64[1]) = *v277.m256i_i8;
                                                            v277.m256i_i64[0] = v277.m256i_i64[2];
                                                            v277.m256i_i32[2] = 8;
                                                            v106 = new byte[8];
                                                            v277.m256i_i64[1] = v106;
                                                            if (v106 == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v107 = 0 + 1;
                                                            while (1) {
                                                                v294 = v275;
                                                                v277.m256i_i64[2] = v106;
                                                                v277.m256i_i32[6] = 0;
                                                                v278 = (int)(SHIBYTE(v277.m256i_i64[1]));
                                                                v121 = jni_558(env);
                                                                if (v277.m256i_i32[6] >= v121) {
                                                                    break;
                                                                }
                                                                if (v277.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v106, v277.m256i_u32[6], 1, v278);
                                                                v277.m256i_i64[2] = v277.m256i_i64[1];
                                                                v277.m256i_i32[6] = 1;
                                                                v278 = (int)(SBYTE6(v277.m256i_i64[1]));
                                                                v123 = v277.m256i_i64[1].length;
                                                                if (v277.m256i_i32[6] >= v123) {
                                                                    break;
                                                                }
                                                                if (v277.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v277.m256i_i64[1], v277.m256i_u32[6], 1, v278);
                                                                v277.m256i_i64[2] = v277.m256i_i64[1];
                                                                v277.m256i_i32[6] = 2;
                                                                v278 = (int)(SBYTE5(v277.m256i_i64[1]));
                                                                v125 = v277.m256i_i64[1].length;
                                                                if (v277.m256i_i32[6] >= v125) {
                                                                    break;
                                                                }
                                                                if (v277.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v277.m256i_i64[1], v277.m256i_u32[6], 1, v278);
                                                                v277.m256i_i64[2] = v277.m256i_i64[1];
                                                                v277.m256i_i32[6] = 3;
                                                                v127 = (int)(v277.m256i_i64[1] >>> 32);
                                                                v127 = SBYTE4(v277.m256i_i64[1]);
                                                                v128 = v277.m256i_i64[1].length;
                                                                if (v277.m256i_i32[6] >= v128) {
                                                                    break;
                                                                }
                                                                if (v277.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v277.m256i_i64[1], v277.m256i_u32[6], 1, v127);
                                                                v277.m256i_i64[2] = v277.m256i_i64[1];
                                                                v277.m256i_i32[6] = 4;
                                                                v130 = v277.m256i_i64[1] >> 24;
                                                                v130 = SBYTE3(v277.m256i_i64[1]);
                                                                v131 = v277.m256i_i64[1].length;
                                                                if (v277.m256i_i32[6] >= v131) {
                                                                    break;
                                                                }
                                                                if (v277.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v277.m256i_i64[1], v277.m256i_u32[6], 1, v130);
                                                                v277.m256i_i64[2] = v277.m256i_i64[1];
                                                                v277.m256i_i32[6] = 5;
                                                                v133 = v277.m256i_i64[1] >> 16;
                                                                v133 = SBYTE2(v277.m256i_i64[1]);
                                                                v134 = v277.m256i_i64[1].length;
                                                                if (v277.m256i_i32[6] >= v134) {
                                                                    break;
                                                                }
                                                                if (v277.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v277.m256i_i64[1], v277.m256i_u32[6], 1, v133);
                                                                v277.m256i_i64[2] = v277.m256i_i64[1];
                                                                v277.m256i_i32[6] = 6;
                                                                v136 = v277.m256i_i64[1] >> 8;
                                                                v136 = SBYTE1(v277.m256i_i64[1]);
                                                                v137 = v277.m256i_i64[1].length;
                                                                if (v277.m256i_i32[6] >= v137) {
                                                                    break;
                                                                }
                                                                if (v277.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v277.m256i_i64[1], v277.m256i_u32[6], 1, v136);
                                                                v277.m256i_i64[2] = v277.m256i_i64[1];
                                                                v277.m256i_i32[6] = 7;
                                                                v278 = (int)(((int)(v277.m256i_i64[1] >>> 32)) >>> 32);
                                                                v278 = (byte)v277.m256i_i64[1];
                                                                v139 = v277.m256i_i64[1].length;
                                                                if ((v277.m256i_i32[6] >= v139) || (v277.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v277.m256i_i64[1], v277.m256i_u32[6], 1, v278);
                                                                v277.m256i_i64[1] = v275;
                                                                v277.m256i_i64[2] = v277.m256i_i64[1];
                                                                if (Cipher.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.doFinal == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v277.m256i_i64[1] == 0) {
                                                                    // goto LABEL_278;
                                                                }
                                                                v277.m256i_i64[1] = v277.m256i_i64[1].doFinal(v277.m256i_u64[2]);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v277.m256i_i32[4] = 0;
                                                                if (v277.m256i_i64[1] == 0) {
                                                                    // goto LABEL_278;
                                                                }
                                                                v143 = v277.m256i_i64[1].length;
                                                                if (v277.m256i_i32[4] >= v143) {
                                                                    break;
                                                                }
                                                                if (v277.m256i_i32[4] < 0) {
                                                                    break;
                                                                }
                                                                v144 = GetPrimitiveArrayCritical(v277.m256i_i64[1], 0);
                                                                v277.m256i_i32[2] = *(v144 + v277.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v277.m256i_i64[1], v144, 2);
                                                                v277.m256i_i64[1] = ((long)v277.m256i_u32[2]) << 56;
                                                                v277.m256i_i64[2] = v277.m256i_i64[1];
                                                                v277.m256i_i32[6] = 1;
                                                                v145 = v277.m256i_i64[1].length;
                                                                if (v277.m256i_i32[6] >= v145) {
                                                                    break;
                                                                }
                                                                if (v277.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v146 = GetPrimitiveArrayCritical(v277.m256i_i64[1], 0);
                                                                v277.m256i_i32[4] = *(v146 + v277.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v277.m256i_i64[1], v146, 2);
                                                                v277.m256i_i64[3] = 2;
                                                                v277.m256i_i64[1] = ((long)v277.m256i_u8[16]) << 48;
                                                                v277.m256i_i64[2] = v277.m256i_i64[1];
                                                                v147 = v277.m256i_i64[1].length;
                                                                if (v277.m256i_i32[6] >= v147) {
                                                                    break;
                                                                }
                                                                if (v277.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v148 = GetPrimitiveArrayCritical(v277.m256i_i64[1], 0);
                                                                v277.m256i_i32[4] = *(v148 + v277.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v277.m256i_i64[1], v148, 2);
                                                                v277.m256i_i64[3] = 3;
                                                                v277.m256i_i64[1] = ((long)v277.m256i_u8[16]) << 40;
                                                                v277.m256i_i64[2] = v277.m256i_i64[1];
                                                                v149 = v277.m256i_i64[1].length;
                                                                if (v277.m256i_i32[6] >= v149) {
                                                                    break;
                                                                }
                                                                if (v277.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v150 = GetPrimitiveArrayCritical(v277.m256i_i64[1], 0);
                                                                v277.m256i_i32[4] = *(v150 + v277.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v277.m256i_i64[1], v150, 2);
                                                                v277.m256i_i64[3] = 4;
                                                                v277.m256i_i64[1] = ((long)v277.m256i_u8[16]) << 32;
                                                                v277.m256i_i64[2] = v277.m256i_i64[1];
                                                                v151 = v277.m256i_i64[1].length;
                                                                if (v277.m256i_i32[6] >= v151) {
                                                                    break;
                                                                }
                                                                if (v277.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v152 = GetPrimitiveArrayCritical(v277.m256i_i64[1], 0);
                                                                v277.m256i_i32[4] = *(v152 + v277.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v277.m256i_i64[1], v152, 2);
                                                                v277.m256i_i64[3] = 5;
                                                                v277.m256i_i64[1] = (int)(v277.m256i_i32[4] << 24);
                                                                v277.m256i_i64[2] = v277.m256i_i64[1];
                                                                v153 = v277.m256i_i64[1].length;
                                                                if (v277.m256i_i32[6] >= v153) {
                                                                    break;
                                                                }
                                                                if (v277.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v154 = GetPrimitiveArrayCritical(v277.m256i_i64[1], 0);
                                                                v277.m256i_i32[4] = *(v154 + v277.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v277.m256i_i64[1], v154, 2);
                                                                v277.m256i_i64[3] = 6;
                                                                v277.m256i_i64[1] = v277.m256i_u8[16] << 16;
                                                                v277.m256i_i64[2] = v277.m256i_i64[1];
                                                                v155 = v277.m256i_i64[1].length;
                                                                if (v277.m256i_i32[6] >= v155) {
                                                                    break;
                                                                }
                                                                if (v277.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v156 = GetPrimitiveArrayCritical(v277.m256i_i64[1], 0);
                                                                v277.m256i_i32[4] = *(v156 + v277.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v277.m256i_i64[1], v156, 2);
                                                                v277.m256i_i64[3] = 7;
                                                                v277.m256i_i64[1] = (int)(v277.m256i_i16[8] << 8);
                                                                v277.m256i_i64[2] = v277.m256i_i64[1];
                                                                v157 = v277.m256i_i64[1].length;
                                                                if ((v277.m256i_i32[6] >= v157) || (v277.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                v158 = GetPrimitiveArrayCritical(v277.m256i_i64[1], 0);
                                                                v277.m256i_i32[4] = *(v158 + v277.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v277.m256i_i64[1], v158, 2);
                                                                v277.m256i_i64[3] = 255;
                                                                v277.m256i_i64[1] = v277.m256i_u8[16];
                                                                *(v277.m256i_u64[1]) = *v277.m256i_i8;
                                                                v277.m256i_i64[0] = v277.m256i_i64[2];
                                                                if (v54 >= 0xFF) {
                                                                } else {
                                                                    v159 = v54 + 1;
                                                                }
                                                                v293 = v159;
                                                                if (v277.m256i_i32[2] != 0) {
                                                                    if (v69 == 0) {
                                                                        // goto LABEL_278;
                                                                    }
                                                                    if ((((int)v276) >= v69.length) || (((int)v276) < 0)) {
                                                                        // goto LABEL_222;
                                                                    }
                                                                    SetLongArrayRegion(v69, (int)v276, 1, v277.m256i_i64[0]);
                                                                    v275 = 8;
                                                                    v276 = v294;
                                                                    if (8 < ((int)v294)) {
                                                                        if (((int)v293) == 255) {
                                                                        } else {
                                                                            v202 = v293 + 1;
                                                                        }
                                                                        v276 = 8;
                                                                        v205 = 8 + 8;
                                                                        v277.m256i_i32[0] = 8 + 8;
                                                                        // goto LABEL_96;
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)(NativeSupport.raw(34185, v298))) != 0) {
                                                                    } else {
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        v174 = NativeSupport.newString(stack);
                                                                        if (String.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (self.intern == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v298 = v174.intern();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v176 = NewGlobalRef(v298);
                                                                        v168 = sub_46EF4360ED20(env, 34185, v176);
                                                                    }
                                                                    v275 = sub_46EF4360F510(env, v168);
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                } else {
                                                                    if (v275 == 0) {
                                                                        // goto LABEL_278;
                                                                    }
                                                                    if ((((int)v168) >= v275.length) || (((int)v168) < 0)) {
                                                                        // goto LABEL_222;
                                                                    }
                                                                    SetLongArrayRegion(v69, (int)v168, 1, v277.m256i_i64[0]);
                                                                    v275 = 8;
                                                                    v276 = v294;
                                                                    if (8 >= ((int)v294)) {
                                                                        iQ.b = v69;
                                                                        v214 = new ConcurrentHashMap();
                                                                        if (v214 != 0) {
                                                                            if (v214 == 0) {
                                                                                // goto LABEL_278;
                                                                            }
                                                                            super.<init>();
                                                                            iQ.c = v214;
                                                                            v275 = 30527;
                                                                            v277.m256i_i64[0] = 0x747A2B3844F75C86;
                                                                            v276 = iQ.a ^ 0x747A5D4A7730F864;
                                                                            if (((int)(NativeSupport.raw(34190, v296))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v220 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v222 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v222[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v222[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v222[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v229 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.findStatic == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v220.findStatic();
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
                                                                                v238 = new Class[2];
                                                                                v238[0] = Integer.TYPE;
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v238[1] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v245 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v247 = new Object[3];
                                                                                v247[0] = v220;
                                                                                v247[1] = "d";
                                                                                v247[2] = v245;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v296 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v296 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v253 = NewGlobalRef(v296);
                                                                                v296 = sub_46EF4360ED20(env, 34190, v253);
                                                                            }
                                                                            v255 = new Object[2];
                                                                            v259 = Integer.valueOf();
                                                                            v255[0] = v259;
                                                                            v263 = Long.valueOf();
                                                                            v255[1] = v263;
                                                                            v267 = InternalUtil.invokeSpread();
                                                                            v275 = v267.intValue();
                                                                            iQ.E = (int)v275;
                                                                        }
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)v293) == 255) {
                                                                    } else {
                                                                        v173 = v293 + 1;
                                                                    }
                                                                }
                                                                v276 = 8;
                                                                v115 = 8 + 8;
                                                                v277.m256i_i32[0] = v115;
                                                                if (String.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.substring == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v71 == 0) {
                                                                    // goto LABEL_278;
                                                                }
                                                                v275 = v71.substring(v276);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(34187, v297))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v180 = NativeSupport.newString(stack);
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v297 = v180.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v182 = NewGlobalRef(v297);
                                                                    v179 = sub_46EF4360ED20(env, 34187, v182);
                                                                }
                                                                if (self.getBytes == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v275 == 0) {
                                                                    // goto LABEL_278;
                                                                }
                                                                v275 = v275.getBytes(v179);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v276 = v107;
                                                                v277.m256i_i64[0] = v275;
                                                                v277.m256i_i32[2] = 0;
                                                                if (v275 == 0) {
                                                                    // goto LABEL_278;
                                                                }
                                                                if (v277.m256i_i32[2] >= v275.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v277.m256i_i32[2] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v185 = GetPrimitiveArrayCritical(v275, 0);
                                                                v277.m256i_i32[0] = *(v185 + v277.m256i_i32[2]);
                                                                ReleasePrimitiveArrayCritical(v275, v185, 2);
                                                                v277.m256i_i64[0] = ((long)v277.m256i_u32[0]) << 56;
                                                                v277.m256i_i64[1] = v275;
                                                                v277.m256i_i32[4] = 1;
                                                                if (v277.m256i_i32[4] >= v275.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v277.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v187 = GetPrimitiveArrayCritical(v275, 0);
                                                                v277.m256i_i32[2] = *(v187 + v277.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v275, v187, 2);
                                                                v277.m256i_i64[2] = 2;
                                                                v277.m256i_i64[0] = ((long)v277.m256i_u8[8]) << 48;
                                                                v277.m256i_i64[1] = v275;
                                                                if (v277.m256i_i32[4] >= v275.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v277.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v189 = GetPrimitiveArrayCritical(v275, 0);
                                                                v277.m256i_i32[2] = *(v189 + v277.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v275, v189, 2);
                                                                v277.m256i_i64[2] = 3;
                                                                v277.m256i_i64[0] = ((long)v277.m256i_u8[8]) << 40;
                                                                v277.m256i_i64[1] = v275;
                                                                if (v277.m256i_i32[4] >= v275.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v277.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v191 = GetPrimitiveArrayCritical(v275, 0);
                                                                v277.m256i_i32[2] = *(v191 + v277.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v275, v191, 2);
                                                                v277.m256i_i64[2] = 4;
                                                                v277.m256i_i64[0] = ((long)v277.m256i_u8[8]) << 32;
                                                                v277.m256i_i64[1] = v275;
                                                                if (v277.m256i_i32[4] >= v275.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v277.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v193 = GetPrimitiveArrayCritical(v275, 0);
                                                                v277.m256i_i32[2] = *(v193 + v277.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v275, v193, 2);
                                                                v277.m256i_i64[2] = 5;
                                                                v277.m256i_i64[0] = (int)(v277.m256i_i32[2] << 24);
                                                                v277.m256i_i64[1] = v275;
                                                                if (v277.m256i_i32[4] >= v275.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v277.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v195 = GetPrimitiveArrayCritical(v275, 0);
                                                                v277.m256i_i32[2] = *(v195 + v277.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v275, v195, 2);
                                                                v277.m256i_i64[2] = 6;
                                                                v277.m256i_i64[0] = v277.m256i_u8[8] << 16;
                                                                v277.m256i_i64[1] = v275;
                                                                if (v277.m256i_i32[4] >= v275.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v277.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v197 = GetPrimitiveArrayCritical(v275, 0);
                                                                v277.m256i_i32[2] = *(v197 + v277.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v275, v197, 2);
                                                                v277.m256i_i64[2] = 7;
                                                                v277.m256i_i64[0] = (int)(v277.m256i_i16[4] << 8);
                                                                v277.m256i_i64[1] = v275;
                                                                if ((v277.m256i_i32[4] >= v275.length) || (v277.m256i_i32[4] < 0)) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v199 = GetPrimitiveArrayCritical(v275, 0);
                                                                v277.m256i_i32[2] = *(v199 + v277.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v275, v199, 2);
                                                                *v277.m256i_i8 = v277.m256i_u8[8] | ((int)v277.m256i_u64[0]);
                                                                *(v277.m256i_u64[1]) = *v277.m256i_i8;
                                                                v277.m256i_i64[0] = v277.m256i_i64[2];
                                                                v277.m256i_i32[2] = 8;
                                                                v277.m256i_i64[1] = new byte[8];
                                                                v107 = v107 + 1;
                                                                if (v277.m256i_i64[1] == 0) {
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
                            // goto LABEL_222;
                        }
                    }
                    break;
                }
            }
            // label LABEL_278:
            // label LABEL_279:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
