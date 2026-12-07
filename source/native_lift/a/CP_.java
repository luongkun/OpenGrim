package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CP_
public class CP_ {

    private _v t; // La/_v;
    private int[] A; // [I
    private int[] T; // [I
    private int[] L; // [I
    private long E; // J
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long[] e; // [J
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map g; // Ljava/util/Map;
    private static Object[] h; // [Ljava/lang/Object;
    private static String[] i; // [Ljava/lang/String;

    // native EA: 0x46ef37c372d0  (()Z)
    // lift confidence: low
    public boolean Z() {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v27;
            long v29;
            long v31;
            long v38;
            long v46;
            long v52;
            long v55;
            long v57;
            long v63;
            long v65;
            long v66;
            long v69;
            long v72;
            long v73;
            long v79;
            long v80;
            long v84;
            long v86;
            long v87;
            long v90;
            long v92;
            long v94;
            long v101;
            long v106;
            long v115;
            long v117;
            long v123;
            byte v126;
            long v128;
            long v129;
            long v131;
            long v134;
            long v138;
            long v140;
            long v145;
            long v146;
            long v151;
            long v153;
            long v156;
            long v157;
            long v160;
            long v165;
            long v166;
            long v170;
            long v171;
            long v174;
            long v176;
            long v183;
            long v188;
            long v197;
            long v199;
            long v207;
            long v209;
            long v215;
            long v220;
            long v225;
            long v226;
            long v227;

        v7 = CP_.a ^ 0x531BA977987D;
        if (((int)(NativeSupport.raw(86625, v225))) == 0) {
            v29 = Object.lookup();
            return false;
            v31 = new Class[3];
            v31[0] = MethodHandles.Lookup.class;
            v31[1] = String.class;
            v31[2] = MethodType.class;
            v38 = MethodType.methodType();
            v29.findStatic();
            v46 = new Class[2];
            v52 = GetStaticObjectField(Long.class);
            v46[0] = v52;
            v46[1] = Long.TYPE;
            v55 = MethodType.methodType();
            v57 = new Object[3];
            v57[0] = v29;
            v57[1] = "P";
            v57[2] = v55;
            v225 = InternalUtil.invokeMethodHandle();
            v225 = InternalUtil.spreadOf();
            v63 = NewGlobalRef(v225);
            v225 = sub_46EF4360ED20(a1, 86625, v63);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        v226 = (int)(v19.booleanValue());
        v227 = v226;
        if (v226 == 0) {
            // goto LABEL_24;
        }
        // goto LABEL_19;
        v65 = env;
        if (NullPointerException.class == 0) {
            v66 = NativeSupport.raw(a1);
            // label LABEL_63:
            v69 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v66, Pl.class)) == 0) {
                    v126 = v66 instanceof Pl;
                    // label LABEL_144:
                    if (v126 == 0) {
                        // goto LABEL_159;
                    }
                    // label LABEL_146:
                    if (((int)(NativeSupport.raw(86629, v225))) == 0) {
                        v174 = Object.lookup();
                        return false;
                        v176 = new Class[3];
                        v176[0] = MethodHandles.Lookup.class;
                        v176[1] = String.class;
                        v176[2] = MethodType.class;
                        v183 = MethodType.methodType();
                        return false;
                        v174.findStatic();
                        return false;
                        v188 = new Class[3];
                        v188[0] = Object.class;
                        v188[1] = Long.TYPE;
                        v188[2] = Long.TYPE;
                        v197 = MethodType.methodType();
                        v199 = new Object[3];
                        v199[0] = v174;
                        v199[1] = "P";
                        v199[2] = v197;
                        v225 = InternalUtil.invokeMethodHandle();
                        v225 = InternalUtil.spreadOf();
                        v123 = NewGlobalRef(v225);
                        // label LABEL_189:
                        v225 = sub_46EF4360ED20(a1, 86629, v123);
                    }
                    // label LABEL_147:
                    v160 = new Object[3];
                    v160[0] = v66;
                    v165 = Long.valueOf();
                    v160[1] = v165;
                    v166 = Long.valueOf();
                    v160[2] = v166;
                    v170 = InternalUtil.invokeSpread();
                    if (v170 == 0) {
                        return false;
                    }
                    v171 = env;
                    // label LABEL_160:
                    NativeSupport.raw(a1);
                    return false;
                }
                if (((int)(NativeSupport.raw(86626, v225))) != 0) {
                    // label LABEL_66:
                    v72 = env;
                    v73 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v73[0] = v66;
                    v79 = Long.valueOf();
                    v73[1] = v79;
                    v80 = Long.valueOf();
                    v73[2] = v80;
                    v84 = InternalUtil.invokeSpread();
                    if (v84 != 0) {
                        Throw();
                    } else {
                        v207 = env;
                        if (NullPointerException.class == 0) {
                            v129 = NativeSupport.raw(a1);
                            // goto LABEL_142;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_119;
                    // goto LABEL_141;
                }
                // label LABEL_119:
                v129 = NativeSupport.exceptionOccurred();
                // label LABEL_142:
                v90 = env;
                if (Pl.class == 0) {
                    // goto LABEL_158;
                }
                v126 = NativeSupport.raw(a1, v129, Pl.class);
                // goto LABEL_144;
                v72 = env;
                if (Class.class == 0) {
                    // goto LABEL_141;
                }
                v131 = NativeSupport.raw(a1, 3, Class.class, 0);
                v72 = env;
                // label LABEL_141:
                v129 = NativeSupport.raw(a1);
                // goto LABEL_142;
                NativeSupport.raw(a1, v131, 2, v134);
                if (methodType == 0) {
                    // goto LABEL_119;
                }
                v138 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                // goto LABEL_119;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_119;
                }
                v140 = env;
                if (self.findStatic == 0) {
                    v129 = NativeSupport.raw(a1);
                    // goto LABEL_142;
                }
                v220 = NativeSupport.raw(a1, "c");
                v128.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                v145 = env;
                v146 = NativeSupport.raw(a1, 3, Class.class, 0, v220, v138, MethodHandles.Lookup.class, v225);
                v145 = env;
                NativeSupport.raw(a1, v146, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_140;
                }
                v151 = env;
                if (Long.TYPE == 0) {
                    v157 = NativeSupport.raw(a1);
                    // goto LABEL_207;
                }
                v153 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v146[1] = v153;
                v146[2] = Long.TYPE;
                // label LABEL_140:
                // label LABEL_207:
                if ((v157 instanceof Pl) == 0) {
                    v171 = env;
                    // goto LABEL_160;
                }
                // goto LABEL_146;
                v145 = env;
                v209 = NativeSupport.raw(a1, 3, Object.class, 0, v146);
                v209[0] = v128;
                v209[1] = "P";
                v209[2] = v156;
                v225 = InternalUtil.invokeMethodHandle();
                v225 = InternalUtil.spreadOf();
                v215 = NewGlobalRef(v225);
                v225 = sub_46EF4360ED20(a1, 86626, v215);
                // goto LABEL_66;
                // goto LABEL_140;
                v157 = NativeSupport.raw(a1);
                // goto LABEL_207;
                NativeSupport.exceptionOccurred();
            } else {
                NativeSupport.raw(a1);
            }
            // goto LABEL_159;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_19:
        if (v157.t == 0) {
            return false;
        }
        // label LABEL_24:
        // goto LABEL_25;
        v86 = env;
        if (NullPointerException.class == 0) {
            v87 = NativeSupport.raw(a1);
            // goto LABEL_84;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_25:
        v27 = env;
        v226 = NativeSupport.raw(a1, Pb.class, Pb.S, self.A);
        return false;
        // goto LABEL_83;
        v87 = NativeSupport.raw(a1);
        // label LABEL_84:
        v90 = env;
        if ((NativeSupport.raw(a1, v87, Pl.class)) != 0) {
            if (((int)(NativeSupport.raw(86630, v225))) != 0) {
                // goto LABEL_147;
            }
            v92 = Object.lookup();
            return false;
            v94 = new Class[3];
            v94[0] = MethodHandles.Lookup.class;
            v94[1] = String.class;
            v94[2] = MethodType.class;
            v101 = MethodType.methodType();
            return false;
            v92.findStatic();
            return false;
            v106 = new Class[3];
            v106[0] = Object.class;
            v106[1] = Long.TYPE;
            v106[2] = Long.TYPE;
            v115 = MethodType.methodType();
            v117 = new Object[3];
            v117[0] = v92;
            v117[1] = "P";
            v117[2] = v115;
            v225 = InternalUtil.invokeMethodHandle();
            v225 = InternalUtil.spreadOf();
            v123 = NewGlobalRef(v225);
            // goto LABEL_189;
        }
        // label LABEL_159:
        v171 = env;
        // goto LABEL_160;
        // label LABEL_158:
        NativeSupport.raw(a1);
        // goto LABEL_159;
        // label LABEL_83:
        v87 = NativeSupport.exceptionOccurred();
        // goto LABEL_84;
        v66 = NativeSupport.exceptionOccurred();
        // goto LABEL_63;
    }

    // native EA: 0x46ef37c371d0  (()La/_v;)
    // lift confidence: high
    public _v B() {
            return self.t;
    }

    // native EA: 0x46ef37c39a00  (()[I)
    // lift confidence: high
    public int[] U() {
            return self.A;
    }

    // native EA: 0x46ef37c39b00  (()[I)
    // lift confidence: high
    public int[] c() {
            return self.T;
    }

    // native EA: 0x46ef37c39c00  (()[I)
    // lift confidence: high
    public int[] H() {
            return self.L;
    }

    // native EA: 0x46ef37c39d00  (()J)
    // lift confidence: high
    public long B() {
            return self.E;
    }

    // native EA: 0x46ef37c39e00  ((La/_v;)La/CP_;)
    // lift confidence: high
    public CP_ F(_v arg0) {
            return self.t = arg0;
    }

    // native EA: 0x46ef37c39f00  (([I)La/CP_;)
    // lift confidence: high
    public CP_ c(int[] arg0) {
            return self.A = arg0;
    }

    // native EA: 0x46ef37c3a000  (([I)La/CP_;)
    // lift confidence: high
    public CP_ i(int[] arg0) {
            return self.T = arg0;
    }

    // native EA: 0x46ef37c3a100  (([I)La/CP_;)
    // lift confidence: high
    public CP_ X(int[] arg0) {
            return self.L = arg0;
    }

    // native EA: 0x46ef37c3a200  ((J)La/CP_;)
    // lift confidence: high
    public CP_ D(long arg0) {
            return self.E = arg0;
    }

    // native EA: 0x46ef37c3a300  ((Ljava/lang/Object;)Z)
    // lift confidence: low
    public boolean equals(Object arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v35;
            long v37;
            long v39;
            long v46;
            long v54;
            long v60;
            long v63;
            long v65;
            long v71;
            long v78;
            long v80;
            long v82;
            long v86;
            long v87;
            long v89;
            long v93;
            long v94;
            long v98;
            long v100;
            long v101;
            long v105;
            long v106;
            long v112;
            long v113;
            long v117;
            long v119;
            long v120;
            byte v121;
            byte v122;
            long v124;
            long v125;
            long v127;
            long v130;
            long v133;
            long v136;
            long v138;
            long v145;
            long v150;
            long v159;
            long v161;
            long v167;
            long v171;
            long v174;
            long v178;
            long v180;
            long v185;
            long v186;
            long v191;
            long v193;
            long v196;
            long v197;
            long v200;
            long v205;
            long v206;
            long v210;
            long v211;
            long v214;
            long v216;
            long v223;
            long v228;
            long v237;
            long v239;
            long v251;
            long v253;
            long v254;
            long v257;
            long v261;
            long v263;
            long v268;
            long v269;
            long v274;
            long v276;
            long v280;
            long v281;
            long v283;
            long v284;
            long v288;
            long v289;
            long v295;
            long v296;
            long v300;
            long v302;
            long v303;
            byte v304;
            long v306;
            long v307;
            long v311;
            long v312;
            long v318;
            long v319;
            long v323;
            long v325;
            long v326;
            long v328;
            long v331;
            long v335;
            long v337;
            long v342;
            long v343;
            long v348;
            long v350;
            long v353;
            long v354;
            long v357;
            long v362;
            long v363;
            long v367;
            long v369;
            long v371;
            long v378;
            long v383;
            long v392;
            long v394;
            long v400;
            long v402;
            long v403;
            long v407;
            long v412;
            long v413;
            long v417;
            long v419;
            long v421;
            long v428;
            long v433;
            long v442;
            long v444;
            long v450;
            long v452;
            long v455;
            long v459;
            long v461;
            long v466;
            long v467;
            long v472;
            long v474;
            long v478;
            long v479;
            long v483;
            long v488;
            long v489;
            long v493;
            long v495;
            long v497;
            long v504;
            long v509;
            long v518;
            long v520;
            long v526;
            long v528;
            long v530;
            long v535;
            long v537;
            byte v540;
            long v542;
            long v543;
            long v547;
            long v548;
            long v554;
            long v555;
            long v559;
            long v561;
            long v562;
            long v564;
            long v565;
            long v569;
            long v570;
            long v572;
            long v576;
            long v577;
            long v581;
            long v583;
            long v584;
            long v587;
            long v588;
            long v591;
            long v596;
            long v597;
            long v601;
            long v603;
            long v605;
            long v612;
            long v617;
            long v626;
            long v628;
            long v634;
            long v636;
            long v642;
            long v646;
            long v653;
            long v655;
            long v660;
            long v661;
            long v666;
            long v668;
            long v672;
            long v673;
            long v677;
            long v682;
            long v683;
            long v685;
            long v687;
            long v694;
            long v699;
            long v708;
            long v710;
            long v716;
            long v718;
            long v720;
            long v726;
            long v730;
            long v731;
            long v734;
            long v738;
            long v740;
            long v745;
            long v746;
            long v751;
            long v753;
            long v756;
            long v758;
            long v764;
            long v768;
            long v770;
            long v776;
            long v780;
            long v786;
            long v790;
            long v792;
            long v796;
            long v802;
            long v805;
            long v807;
            long v810;
            long v812;
            long v816;
            long v820;
            long v823;
            long v827;
            long v828;
            long v829;
            long v830;

        v9 = CP_.a ^ 0x49E5CF8E69CF;
        if (((int)(NativeSupport.raw(86627, v827))) == 0) {
            v37 = Object.lookup();
            return false;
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
            v65[1] = "P";
            v65[2] = v63;
            v827 = InternalUtil.invokeMethodHandle();
            v827 = InternalUtil.spreadOf();
            v71 = NewGlobalRef(v827);
            v827 = sub_46EF4360ED20(a1, 86627, v71);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v828 = (int)(v21.booleanValue());
        if (v828 != 0) {
            v829 = v828;
            // goto LABEL_19;
        }
        if (arg0 == self) {
            return false;
        }
        v829 = 0;
        // label LABEL_19:
        if ((arg0 instanceof CP_) == 0) {
            // goto LABEL_75;
        }
        if (v828 != 0) {
            v829 = v828;
            // goto LABEL_23;
        }
        v828 = arg0.c(self);
        if (NativeSupport.hasException()) {
            v78 = NativeSupport.exceptionOccurred();
            v80 = env;
            if (Pl.class == 0) {
                // goto LABEL_580;
            }
            if ((NativeSupport.raw(a1, v78, Pl.class)) == 0) {
                if ((v78 instanceof Pl) == 0) {
                    // goto LABEL_685;
                }
                // label LABEL_201:
                // label LABEL_202:
                if (((int)(NativeSupport.raw(86641, v827))) == 0) {
                    v214 = Object.lookup();
                    return false;
                    v216 = new Class[3];
                    v216[0] = MethodHandles.Lookup.class;
                    v216[1] = String.class;
                    v216[2] = MethodType.class;
                    v223 = MethodType.methodType();
                    return false;
                    v214.findStatic();
                    return false;
                    v228 = new Class[3];
                    v228[0] = Object.class;
                    v228[1] = Long.TYPE;
                    v228[2] = Long.TYPE;
                    v237 = MethodType.methodType();
                    v239 = new Object[3];
                    v239[0] = v214;
                    v239[1] = "P";
                    v239[2] = v237;
                    v827 = InternalUtil.invokeMethodHandle();
                    v827 = InternalUtil.spreadOf();
                    v167 = NewGlobalRef(v827);
                    // label LABEL_242:
                    v827 = sub_46EF4360ED20(a1, 86641, v167);
                }
                // label LABEL_203:
                v200 = new Object[3];
                v200[0] = v78;
                v205 = Long.valueOf();
                v200[1] = v205;
                v206 = Long.valueOf();
                v200[2] = v206;
                v210 = InternalUtil.invokeSpread();
                if (v210 != 0) {
                    // goto LABEL_213;
                }
                // label LABEL_75:
                // goto LABEL_76;
            }
            // goto LABEL_106;
        }
        if (((int)v210) == 0) {
            return false;
        }
        v829 = 0;
        v828 = self.B();
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        v829 = arg0.B();
        if (v828 != v829) {
            return false;
        }
        // label LABEL_23:
        if (self == 0) {
            // goto LABEL_370;
        }
        v828 = self.B();
        if (arg0 == 0) {
            // goto LABEL_370;
        }
        v828 = arg0.B();
        v829 = v828;
        if ((v828 == 0) && (v828 == 0)) {
            if (v828 != 0) {
                return false;
            }
            // goto LABEL_32;
        }
        if (v828 != 0) {
            v828 = v828.equals(v828);
            v829 = v828;
            if (v828 != 0) {
                // label LABEL_248:
                if (((int)v828) == 0) {
                    return false;
                }
                if (self == 0) {
                    // goto LABEL_370;
                }
                v828 = self.c();
                v830 = v828;
                if (v828 != 0) {
                    // goto LABEL_254;
                }
                if (CP_.class == 0) {
                    v537 = NativeSupport.exceptionOccurred();
                    v80 = env;
                    if ((NativeSupport.raw(a1, v537, Pl.class)) == 0) {
                        v540 = v537 instanceof Pl;
                        // label LABEL_600:
                        if (v540 == 0) {
                            // goto LABEL_685;
                        }
                        // goto LABEL_601;
                    }
                    // label LABEL_566:
                    if (((int)(NativeSupport.raw(86662, v827))) != 0) {
                        // label LABEL_567:
                        v569 = env;
                        if (Object.class == 0) {
                            v588 = NativeSupport.raw(a1);
                            // goto LABEL_598;
                        }
                        v570 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v570[0] = v537;
                        // label LABEL_594:
                        v588 = NativeSupport.exceptionOccurred();
                        // label LABEL_598:
                        v127 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_684;
                        }
                        v540 = NativeSupport.raw(a1, v588, Pl.class);
                        // goto LABEL_600;
                        v576 = v572.method();
                        v570[1] = v576;
                        v577 = CP_.class.method();
                        v570[2] = v577;
                        v581 = InternalUtil.invokeSpread();
                        if (v581 != 0) {
                            Throw();
                        } else {
                            v792 = env;
                            if (NullPointerException.class == 0) {
                                v584 = NativeSupport.raw(a1);
                                // goto LABEL_586;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_585;
                        // goto LABEL_594;
                        // label LABEL_585:
                        v584 = NativeSupport.exceptionOccurred();
                        // label LABEL_586:
                        v127 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_684;
                        }
                        if ((NativeSupport.raw(a1, v584, Pl.class)) == 0) {
                            // goto LABEL_685;
                        }
                        // goto LABEL_601;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_585;
                    }
                    if (lookup == 0) {
                        // goto LABEL_585;
                    }
                    v583 = Object.lookup();
                    // goto LABEL_585;
                    v730 = env;
                    if (Class.class == 0) {
                        // goto LABEL_754;
                    }
                    v731 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v730 = env;
                    // label LABEL_754:
                    v584 = NativeSupport.raw(a1);
                    // goto LABEL_586;
                    NativeSupport.raw(a1, v731, 2, v734);
                    if (methodType == 0) {
                        // goto LABEL_585;
                    }
                    v738 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_585;
                    }
                    // goto LABEL_585;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_585;
                    }
                    v740 = env;
                    if (self.findStatic == 0) {
                        v584 = NativeSupport.raw(a1);
                        // goto LABEL_586;
                    }
                    v823 = NativeSupport.raw(a1, "c");
                    v583.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_585;
                    }
                    v745 = env;
                    v746 = NativeSupport.raw(a1, 3, Class.class, 0, v823, v738, MethodHandles.Lookup.class, v827);
                    v745 = env;
                    NativeSupport.raw(a1, v746, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_751;
                    }
                    v751 = env;
                    if (Long.TYPE == 0) {
                        v764 = NativeSupport.raw(a1);
                        // goto LABEL_794;
                    }
                    v753 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v746[1] = v753;
                    v746[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_751;
                    }
                    v756 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_751;
                    }
                    v745 = env;
                    v758 = NativeSupport.raw(a1, 3, Object.class, 0, v746);
                    v758[0] = v583;
                    v758[1] = "P";
                    v758[2] = v756;
                    v827 = InternalUtil.invokeMethodHandle();
                    v827 = InternalUtil.spreadOf();
                    v805 = NewGlobalRef(v827);
                    v827 = sub_46EF4360ED20(a1, 86662, v805);
                    // goto LABEL_567;
                    // label LABEL_751:
                    v764 = NativeSupport.exceptionOccurred();
                    // label LABEL_794:
                    if ((v764 instanceof Pl) == 0) {
                        // goto LABEL_809;
                    }
                    // goto LABEL_602;
                    v764 = NativeSupport.raw(a1);
                    // goto LABEL_794;
                    // label LABEL_752:
                    NativeSupport.exceptionOccurred();
                    // goto LABEL_581;
                    // label LABEL_580:
                    NativeSupport.raw(a1);
                    // label LABEL_581:
                    // goto LABEL_685;
                }
                if (self.c == 0) {
                    // goto LABEL_563;
                }
                if (0xAA84BC579A577864 != 0) {
                    v829 = 0xAA84BC579A577864.c();
                    v535 = env;
                    v828 = NativeSupport.raw(a1, Arrays.class, Arrays.equals, v764);
                    if (((int)v828) == 0) {
                        return false;
                    }
                    v828 = self.H();
                    // label LABEL_254:
                    if (arg0 != 0) {
                        v829 = arg0.H();
                        v251 = env;
                        v828 = NativeSupport.raw(a1, Arrays.class, Arrays.equals, v828);
                        return false;
                        // goto LABEL_539;
                        v543 = NativeSupport.raw(a1);
                        // label LABEL_540:
                        v127 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_684;
                        }
                        if ((NativeSupport.raw(a1, v543, Pl.class)) == 0) {
                            // goto LABEL_685;
                        }
                        if (((int)(NativeSupport.raw(86666, v827))) != 0) {
                            // label LABEL_543:
                            v547 = env;
                            v548 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v548[0] = v543;
                            if (Long.class == 0) {
                                // goto LABEL_559;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_559;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_559;
                            }
                            v554 = Long.valueOf();
                            v548[1] = v554;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_559;
                            }
                            v555 = Long.valueOf();
                            v548[2] = v555;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_559;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_559;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_559;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_559;
                            }
                            v559 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_559;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_559;
                            }
                            if (v559 != 0) {
                                Throw();
                                // label LABEL_559:
                                v562 = NativeSupport.exceptionOccurred();
                                // goto LABEL_674;
                            }
                            v790 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_559;
                            v562 = NativeSupport.raw(a1);
                            // label LABEL_674:
                            v127 = env;
                            if ((NativeSupport.raw(a1, v562, Pl.class)) != 0) {
                                // goto LABEL_677;
                            }
                            // label LABEL_685:
                            v211 = env;
                            // goto LABEL_686;
                            // label LABEL_684:
                            NativeSupport.raw(a1);
                            // goto LABEL_685;
                            // label LABEL_673:
                            v562 = NativeSupport.raw(a1);
                            // goto LABEL_674;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_559;
                        }
                        if (lookup == 0) {
                            // goto LABEL_559;
                        }
                        v561 = Object.lookup();
                        // goto LABEL_559;
                        v547 = env;
                        if (Class.class == 0) {
                            // goto LABEL_673;
                        }
                        v646 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v547 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_673;
                        }
                        NativeSupport.raw(a1, v646, 0, MethodHandles.Lookup.class);
                        v547 = env;
                        if (String.class == 0) {
                            // goto LABEL_673;
                        }
                        NativeSupport.raw(a1, v646, 1, String.class);
                        v547 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_673;
                        }
                        NativeSupport.raw(a1, v646, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_559;
                        }
                        v653 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_559;
                        }
                        // goto LABEL_559;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_559;
                        }
                        v655 = env;
                        if (self.findStatic == 0) {
                            v562 = NativeSupport.raw(a1);
                            // goto LABEL_674;
                        }
                        v820 = NativeSupport.raw(a1, "c");
                        v561.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_559;
                        }
                        v660 = env;
                        v661 = NativeSupport.raw(a1, 3, Class.class, 0, v820, v653, MethodHandles.Lookup.class, v827);
                        v660 = env;
                        NativeSupport.raw(a1, v661, 0, Object.class);
                        if (Long.class == 0) {
                            // label LABEL_672:
                            v673 = NativeSupport.exceptionOccurred();
                            // goto LABEL_807;
                        }
                        v666 = env;
                        if (Long.TYPE == 0) {
                            v673 = NativeSupport.raw(a1);
                            // goto LABEL_807;
                        }
                        v668 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v661[1] = v668;
                        v661[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_672;
                        }
                        v672 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_672;
                        }
                        v660 = env;
                        v796 = NativeSupport.raw(a1, 3, Object.class, 0, v661);
                        v796[0] = v561;
                        v796[1] = "P";
                        v796[2] = v672;
                        v827 = InternalUtil.invokeMethodHandle();
                        v827 = InternalUtil.spreadOf();
                        v802 = NewGlobalRef(v827);
                        v827 = sub_46EF4360ED20(a1, 86666, v802);
                        // goto LABEL_543;
                        // goto LABEL_672;
                        v673 = NativeSupport.raw(a1);
                        // label LABEL_807:
                        if ((v673 instanceof Pl) != 0) {
                            // label LABEL_677:
                            if (((int)(NativeSupport.raw(86670, v827))) == 0) {
                                v685 = Object.lookup();
                                return false;
                                v687 = new Class[3];
                                v687[0] = MethodHandles.Lookup.class;
                                v687[1] = String.class;
                                v687[2] = MethodType.class;
                                v694 = MethodType.methodType();
                                return false;
                                v685.findStatic();
                                return false;
                                v699 = new Class[3];
                                v699[0] = Object.class;
                                v699[1] = Long.TYPE;
                                v699[2] = Long.TYPE;
                                v708 = MethodType.methodType();
                                v710 = new Object[3];
                                v710[0] = v685;
                                v710[1] = "P";
                                v710[2] = v708;
                                v827 = InternalUtil.invokeMethodHandle();
                                v827 = InternalUtil.spreadOf();
                                v716 = NewGlobalRef(v827);
                                v827 = sub_46EF4360ED20(a1, 86670, v716);
                            }
                            v677 = new Object[3];
                            v677[0] = v673;
                            v682 = Long.valueOf();
                            v677[1] = v682;
                            v683 = Long.valueOf();
                            v677[2] = v683;
                            v768 = InternalUtil.invokeSpread();
                            if (v768 == 0) {
                                // label LABEL_76:
                                return false;
                            }
                            // goto LABEL_213;
                        }
                        // label LABEL_809:
                        v211 = env;
                        // goto LABEL_686;
                        // goto LABEL_752;
                    } else {
                        v542 = env;
                        if (NullPointerException.class == 0) {
                            v543 = NativeSupport.raw(a1);
                            // goto LABEL_540;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // label LABEL_539:
                    v543 = NativeSupport.exceptionOccurred();
                    // goto LABEL_540;
                    // label LABEL_370:
                    // goto LABEL_76;
                    // goto LABEL_563;
                    v565 = NativeSupport.raw(a1);
                    // label LABEL_564:
                    v80 = env;
                    if ((NativeSupport.raw(a1, v565, Pl.class)) == 0) {
                        if ((v565 instanceof Pl) == 0) {
                            // goto LABEL_685;
                        }
                        // label LABEL_601:
                        // label LABEL_602:
                        if (((int)(NativeSupport.raw(86664, v827))) == 0) {
                            v603 = Object.lookup();
                            return false;
                            v605 = new Class[3];
                            v605[0] = MethodHandles.Lookup.class;
                            v605[1] = String.class;
                            v605[2] = MethodType.class;
                            v612 = MethodType.methodType();
                            return false;
                            v603.findStatic();
                            return false;
                            v617 = new Class[3];
                            v617[0] = Object.class;
                            v617[1] = Long.TYPE;
                            v617[2] = Long.TYPE;
                            v626 = MethodType.methodType();
                            v628 = new Object[3];
                            v628[0] = v603;
                            v628[1] = "P";
                            v628[2] = v626;
                            v827 = InternalUtil.invokeMethodHandle();
                            v827 = InternalUtil.spreadOf();
                            v634 = NewGlobalRef(v827);
                            v827 = sub_46EF4360ED20(a1, 86664, v634);
                        }
                        v591 = new Object[3];
                        v591[0] = v565;
                        v596 = Long.valueOf();
                        v591[1] = v596;
                        v597 = Long.valueOf();
                        v591[2] = v597;
                        v601 = InternalUtil.invokeSpread();
                        // goto LABEL_369;
                    }
                    // goto LABEL_566;
                    // goto LABEL_580;
                } else {
                    v564 = env;
                    if (NullPointerException.class == 0) {
                        v565 = NativeSupport.raw(a1);
                        // goto LABEL_564;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // label LABEL_563:
                v565 = NativeSupport.exceptionOccurred();
                // goto LABEL_564;
            }
            if (((int)v601) == 0) {
                return false;
            }
            // label LABEL_32:
            if (self != 0) {
                v828 = self.U();
                v829 = arg0.U();
                v35 = env;
                if (Arrays.equals == 0) {
                    v403 = NativeSupport.raw(a1);
                    // goto LABEL_403;
                }
                v828 = NativeSupport.raw(a1, Arrays.class, Arrays.equals, v828);
                // goto LABEL_248;
            } else {
                v402 = env;
                if (NullPointerException.class == 0) {
                    v403 = NativeSupport.raw(a1);
                    // goto LABEL_403;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v403 = NativeSupport.exceptionOccurred();
            // label LABEL_403:
            v127 = env;
            if (Pl.class == 0) {
                // goto LABEL_684;
            }
            if ((NativeSupport.raw(a1, v403, Pl.class)) == 0) {
                // goto LABEL_685;
            }
            if (((int)(NativeSupport.raw(86658, v827))) == 0) {
                v419 = Object.lookup();
                return false;
                v421 = new Class[3];
                v421[0] = MethodHandles.Lookup.class;
                v421[1] = String.class;
                v421[2] = MethodType.class;
                v428 = MethodType.methodType();
                return false;
                v419.findStatic();
                return false;
                v433 = new Class[3];
                v433[0] = Object.class;
                v433[1] = Long.TYPE;
                v433[2] = Long.TYPE;
                v442 = MethodType.methodType();
                v444 = new Object[3];
                v444[0] = v419;
                v444[1] = "P";
                v444[2] = v442;
                v827 = InternalUtil.invokeMethodHandle();
                v827 = InternalUtil.spreadOf();
                v450 = NewGlobalRef(v827);
                v827 = sub_46EF4360ED20(a1, 86658, v450);
            }
            v407 = new Object[3];
            v407[0] = v403;
            v412 = Long.valueOf();
            v407[1] = v412;
            v413 = Long.valueOf();
            v407[2] = v413;
            v417 = InternalUtil.invokeSpread();
            // label LABEL_369:
            if (v417 == 0) {
                // goto LABEL_370;
            }
            // label LABEL_213:
            v211 = env;
            // label LABEL_686:
            NativeSupport.raw(a1);
            return false;
        } else {
            v306 = env;
            if (NullPointerException.class == 0) {
                v307 = NativeSupport.raw(a1);
                // label LABEL_315:
                v127 = env;
                if (Pl.class == 0) {
                    // goto LABEL_684;
                }
                if ((NativeSupport.raw(a1, v307, Pl.class)) == 0) {
                    // goto LABEL_685;
                }
                if (((int)(NativeSupport.raw(86653, v827))) != 0) {
                    // label LABEL_318:
                    v311 = env;
                    v312 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v312[0] = v307;
                    v318 = Long.valueOf();
                    v312[1] = v318;
                    v319 = Long.valueOf();
                    v312[2] = v319;
                    v323 = InternalUtil.invokeSpread();
                    if (v323 != 0) {
                        Throw();
                    } else {
                        v718 = env;
                        if (NullPointerException.class == 0) {
                            v326 = NativeSupport.raw(a1);
                            // goto LABEL_467;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_334;
                    // goto LABEL_466;
                }
                // label LABEL_334:
                v326 = NativeSupport.exceptionOccurred();
                // label LABEL_467:
                v127 = env;
                if (Pl.class == 0) {
                    // goto LABEL_684;
                }
                if ((NativeSupport.raw(a1, v326, Pl.class)) == 0) {
                    // goto LABEL_685;
                }
                // label LABEL_470:
                if (((int)(NativeSupport.raw(86656, v827))) == 0) {
                    v495 = Object.lookup();
                    return false;
                    v497 = new Class[3];
                    v497[0] = MethodHandles.Lookup.class;
                    v497[1] = String.class;
                    v497[2] = MethodType.class;
                    v504 = MethodType.methodType();
                    return false;
                    v495.findStatic();
                    return false;
                    v509 = new Class[3];
                    v509[0] = Object.class;
                    v509[1] = Long.TYPE;
                    v509[2] = Long.TYPE;
                    v518 = MethodType.methodType();
                    v520 = new Object[3];
                    v520[0] = v495;
                    v520[1] = "P";
                    v520[2] = v518;
                    v827 = InternalUtil.invokeMethodHandle();
                    v827 = InternalUtil.spreadOf();
                    v526 = NewGlobalRef(v827);
                    v827 = sub_46EF4360ED20(a1, 86656, v526);
                }
                v483 = new Object[3];
                v483[0] = v326;
                v488 = Long.valueOf();
                v483[1] = v488;
                v489 = Long.valueOf();
                v483[2] = v489;
                v493 = InternalUtil.invokeSpread();
                // goto LABEL_369;
                v311 = env;
                if (Class.class == 0) {
                    // goto LABEL_466;
                }
                v452 = NativeSupport.raw(a1, 3, Class.class, 0);
                v311 = env;
                // label LABEL_466:
                v326 = NativeSupport.raw(a1);
                // goto LABEL_467;
                NativeSupport.raw(a1, v452, 2, v455);
                if (methodType == 0) {
                    // goto LABEL_334;
                }
                v459 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_334;
                }
                // goto LABEL_334;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_334;
                }
                v461 = env;
                if (self.findStatic == 0) {
                    v326 = NativeSupport.raw(a1);
                    // goto LABEL_467;
                }
                v816 = NativeSupport.raw(a1, "c");
                v325.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_334;
                }
                if (Pl.class == 0) {
                    // goto LABEL_752;
                }
                v466 = env;
                v467 = NativeSupport.raw(a1, 3, Class.class, 0, v816, v459, MethodHandles.Lookup.class, v827);
                v466 = env;
                NativeSupport.raw(a1, v467, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_465;
                }
                v472 = env;
                if (Long.TYPE == 0) {
                    v479 = NativeSupport.raw(a1);
                    // goto LABEL_784;
                }
                v474 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v467[1] = v474;
                v467[2] = Long.TYPE;
                // label LABEL_465:
                // label LABEL_784:
                if ((v479 instanceof Pl) == 0) {
                    // goto LABEL_809;
                }
                // goto LABEL_470;
                v466 = env;
                v780 = NativeSupport.raw(a1, 3, Object.class, 0, v467);
                v780[0] = v325;
                v780[1] = "P";
                v780[2] = v478;
                v827 = InternalUtil.invokeMethodHandle();
                v827 = InternalUtil.spreadOf();
                v786 = NewGlobalRef(v827);
                v827 = sub_46EF4360ED20(a1, 86653, v786);
                // goto LABEL_318;
                // goto LABEL_465;
                v479 = NativeSupport.raw(a1);
                // goto LABEL_784;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v307 = NativeSupport.exceptionOccurred();
        // goto LABEL_315;
        // label LABEL_138:
        v130 = NativeSupport.exceptionOccurred();
        v80 = env;
        if (Pl.class == 0) {
            // goto LABEL_580;
        }
        if ((NativeSupport.raw(a1, v130, Pl.class)) == 0) {
            if ((v130 instanceof Pl) == 0) {
                // goto LABEL_685;
            }
            // label LABEL_358:
            // label LABEL_359:
            if (((int)(NativeSupport.raw(86644, v827))) == 0) {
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
                v394[1] = "P";
                v394[2] = v392;
                v827 = InternalUtil.invokeMethodHandle();
                v827 = InternalUtil.spreadOf();
                v400 = NewGlobalRef(v827);
                v827 = sub_46EF4360ED20(a1, 86644, v400);
            }
            v357 = new Object[3];
            v357[0] = v130;
            v362 = Long.valueOf();
            v357[1] = v362;
            v363 = Long.valueOf();
            v357[2] = v363;
            v367 = InternalUtil.invokeSpread();
            // goto LABEL_369;
        }
        // goto LABEL_292;
        v283 = env;
        if (NullPointerException.class == 0) {
            v284 = NativeSupport.raw(a1);
            // label LABEL_290:
            v80 = env;
            if (Pl.class == 0) {
                // goto LABEL_580;
            }
            if ((NativeSupport.raw(a1, v284, Pl.class)) == 0) {
                v304 = v284 instanceof Pl;
                // label LABEL_357:
                if (v304 == 0) {
                    // goto LABEL_685;
                }
                // goto LABEL_358;
            }
            // label LABEL_292:
            if (((int)(NativeSupport.raw(86642, v827))) != 0) {
                // goto LABEL_293;
            }
            // label LABEL_309:
            v303 = NativeSupport.exceptionOccurred();
            // label LABEL_355:
            v127 = env;
            if (Pl.class == 0) {
                // goto LABEL_684;
            }
            v304 = NativeSupport.raw(a1, v303, Pl.class);
            // goto LABEL_357;
            v288 = env;
            if (Class.class == 0) {
                // goto LABEL_354;
            }
            v328 = NativeSupport.raw(a1, 3, Class.class, 0);
            v288 = env;
            // label LABEL_354:
            v303 = NativeSupport.raw(a1);
            // goto LABEL_355;
            NativeSupport.raw(a1, v328, 2, v331);
            if (methodType == 0) {
                // goto LABEL_309;
            }
            v335 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_309;
            }
            // goto LABEL_309;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_309;
            }
            v337 = env;
            if (self.findStatic == 0) {
                v303 = NativeSupport.raw(a1);
                // goto LABEL_355;
            }
            v812 = NativeSupport.raw(a1, "c");
            v302.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_309;
            }
            if (Pl.class == 0) {
                // goto LABEL_752;
            }
            v342 = env;
            v343 = NativeSupport.raw(a1, 3, Class.class, 0, v812, v335, MethodHandles.Lookup.class, v827);
            v342 = env;
            NativeSupport.raw(a1, v343, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_353;
            }
            v348 = env;
            if (Long.TYPE == 0) {
                v354 = NativeSupport.raw(a1);
                // goto LABEL_773;
            }
            v350 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v343[1] = v350;
            v343[2] = Long.TYPE;
            // label LABEL_353:
            // label LABEL_773:
            if ((v354 instanceof Pl) == 0) {
                // goto LABEL_809;
            }
            // goto LABEL_359;
            v342 = env;
            v770 = NativeSupport.raw(a1, 3, Object.class, 0, v343);
            v770[0] = v302;
            v770[1] = "P";
            v770[2] = v353;
            v827 = InternalUtil.invokeMethodHandle();
            v827 = InternalUtil.spreadOf();
            v776 = NewGlobalRef(v827);
            v827 = sub_46EF4360ED20(a1, 86642, v776);
            // label LABEL_293:
            v288 = env;
            v289 = NativeSupport.raw(a1, 3, Object.class, 0);
            v289[0] = v354;
            v295 = Long.valueOf();
            v289[1] = v295;
            v296 = Long.valueOf();
            v289[2] = v296;
            v300 = InternalUtil.invokeSpread();
            if (v300 != 0) {
                Throw();
            } else {
                v587 = env;
                if (NullPointerException.class == 0) {
                    v303 = NativeSupport.raw(a1);
                    // goto LABEL_355;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_309;
            // goto LABEL_354;
            // goto LABEL_353;
            v354 = NativeSupport.raw(a1);
            // goto LABEL_773;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        v284 = NativeSupport.exceptionOccurred();
        // goto LABEL_290;
        v100 = env;
        if (NullPointerException.class == 0) {
            v101 = NativeSupport.raw(a1);
            // label LABEL_104:
            v80 = env;
            if (Pl.class == 0) {
                // goto LABEL_580;
            }
            if ((NativeSupport.raw(a1, v101, Pl.class)) == 0) {
                v121 = v101 instanceof Pl;
                // label LABEL_200:
                if (v121 == 0) {
                    // goto LABEL_685;
                }
                // goto LABEL_201;
            }
            // label LABEL_106:
            if (((int)(NativeSupport.raw(86638, v827))) != 0) {
                // goto LABEL_107;
            }
            // label LABEL_123:
            v120 = NativeSupport.exceptionOccurred();
            // label LABEL_198:
            v127 = env;
            if (Pl.class == 0) {
                // goto LABEL_684;
            }
            v121 = NativeSupport.raw(a1, v120, Pl.class);
            // goto LABEL_200;
            v105 = env;
            if (Class.class == 0) {
                // goto LABEL_197;
            }
            v171 = NativeSupport.raw(a1, 3, Class.class, 0);
            v105 = env;
            // label LABEL_197:
            v120 = NativeSupport.raw(a1);
            // goto LABEL_198;
            NativeSupport.raw(a1, v171, 2, v174);
            if (methodType == 0) {
                // goto LABEL_123;
            }
            v178 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_123;
            }
            // goto LABEL_123;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_123;
            }
            v180 = env;
            if (self.findStatic == 0) {
                v120 = NativeSupport.raw(a1);
                // goto LABEL_198;
            }
            v807 = NativeSupport.raw(a1, "c");
            v119.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_123;
            }
            if (Pl.class == 0) {
                // goto LABEL_752;
            }
            v185 = env;
            v186 = NativeSupport.raw(a1, 3, Class.class, 0, v807, v178, MethodHandles.Lookup.class, v827);
            v185 = env;
            NativeSupport.raw(a1, v186, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_196;
            }
            v191 = env;
            if (Long.TYPE == 0) {
                v197 = NativeSupport.raw(a1);
                // goto LABEL_651;
            }
            v193 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v186[1] = v193;
            v186[2] = Long.TYPE;
            // label LABEL_196:
            // label LABEL_651:
            if ((v197 instanceof Pl) == 0) {
                // goto LABEL_809;
            }
            // goto LABEL_202;
            v185 = env;
            v636 = NativeSupport.raw(a1, 3, Object.class, 0, v186);
            v636[0] = v119;
            v636[1] = "P";
            v636[2] = v196;
            v827 = InternalUtil.invokeMethodHandle();
            v827 = InternalUtil.spreadOf();
            v642 = NewGlobalRef(v827);
            v827 = sub_46EF4360ED20(a1, 86638, v642);
            // label LABEL_107:
            v105 = env;
            v106 = NativeSupport.raw(a1, 3, Object.class, 0);
            v106[0] = v197;
            v112 = Long.valueOf();
            v106[1] = v112;
            v113 = Long.valueOf();
            v106[2] = v113;
            v117 = InternalUtil.invokeSpread();
            if (v117 != 0) {
                Throw();
            } else {
                v528 = env;
                if (NullPointerException.class == 0) {
                    v120 = NativeSupport.raw(a1);
                    // goto LABEL_198;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_123;
            // goto LABEL_197;
            // goto LABEL_196;
            v197 = NativeSupport.raw(a1);
            // goto LABEL_651;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        v101 = NativeSupport.exceptionOccurred();
        // goto LABEL_104;
        v82 = NativeSupport.exceptionOccurred();
        v80 = env;
        if (Pl.class == 0) {
            // goto LABEL_580;
        }
        if ((NativeSupport.raw(a1, v82, Pl.class)) == 0) {
            v122 = v82 instanceof Pl;
            // label LABEL_147:
            if (v122 == 0) {
                // goto LABEL_685;
            }
            // label LABEL_148:
            // label LABEL_149:
            if (((int)(NativeSupport.raw(86636, v827))) != 0) {
                // goto LABEL_203;
            }
            v136 = Object.lookup();
            return false;
            v138 = new Class[3];
            v138[0] = MethodHandles.Lookup.class;
            v138[1] = String.class;
            v138[2] = MethodType.class;
            v145 = MethodType.methodType();
            return false;
            v136.findStatic();
            return false;
            v150 = new Class[3];
            v150[0] = Object.class;
            v150[1] = Long.TYPE;
            v150[2] = Long.TYPE;
            v159 = MethodType.methodType();
            v161 = new Object[3];
            v161[0] = v136;
            v161[1] = "P";
            v161[2] = v159;
            v827 = InternalUtil.invokeMethodHandle();
            v827 = InternalUtil.spreadOf();
            v167 = NewGlobalRef(v827);
            // goto LABEL_242;
        }
        if (((int)(NativeSupport.raw(86633, v827))) != 0) {
            // goto LABEL_88;
        }
        if (Object.class == 0) {
            // goto LABEL_129;
        }
        if (lookup == 0) {
            // goto LABEL_129;
        }
        v124 = Object.lookup();
        // goto LABEL_129;
        v253 = env;
        if (Class.class == 0) {
            // goto LABEL_282;
        }
        v254 = NativeSupport.raw(a1, 3, Class.class, 0);
        v253 = env;
        // label LABEL_282:
        v125 = NativeSupport.raw(a1);
        // goto LABEL_130;
        NativeSupport.raw(a1, v254, 2, v257);
        if (methodType == 0) {
            // goto LABEL_129;
        }
        v261 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_129;
        }
        // goto LABEL_129;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_129;
        }
        v263 = env;
        if (self.findStatic == 0) {
            v125 = NativeSupport.raw(a1);
            // goto LABEL_130;
        }
        v810 = NativeSupport.raw(a1, "c");
        v124.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_129;
        }
        if (Pl.class == 0) {
            // goto LABEL_752;
        }
        v268 = env;
        v269 = NativeSupport.raw(a1, 3, Class.class, 0, v810, v261, MethodHandles.Lookup.class, v827);
        v268 = env;
        NativeSupport.raw(a1, v269, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_281;
        }
        v274 = env;
        if (Long.TYPE == 0) {
            v281 = NativeSupport.raw(a1);
            // goto LABEL_725;
        }
        v276 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v269[1] = v276;
        v269[2] = Long.TYPE;
        // label LABEL_281:
        // label LABEL_725:
        if ((v281 instanceof Pl) == 0) {
            // goto LABEL_809;
        }
        // goto LABEL_149;
        v268 = env;
        v720 = NativeSupport.raw(a1, 3, Object.class, 0, v269);
        v720[0] = v124;
        v720[1] = "P";
        v720[2] = v280;
        v827 = InternalUtil.invokeMethodHandle();
        v827 = InternalUtil.spreadOf();
        v726 = NewGlobalRef(v827);
        v827 = sub_46EF4360ED20(a1, 86633, v726);
        // label LABEL_88:
        v86 = env;
        if (Object.class == 0) {
            v133 = NativeSupport.raw(a1);
            // goto LABEL_145;
        }
        v87 = NativeSupport.raw(a1, 3, Object.class, 0);
        v87[0] = v281;
        // label LABEL_143:
        v133 = NativeSupport.exceptionOccurred();
        // label LABEL_145:
        v127 = env;
        if (Pl.class == 0) {
            // goto LABEL_684;
        }
        v122 = NativeSupport.raw(a1, v133, Pl.class);
        // goto LABEL_147;
        v93 = v89.method();
        v87[1] = v93;
        v94 = InternalUtil.class.method();
        v87[2] = v94;
        v98 = InternalUtil.invokeSpread();
        if (v98 != 0) {
            Throw();
        } else {
            v530 = env;
            if (NullPointerException.class == 0) {
                v125 = NativeSupport.raw(a1);
                // goto LABEL_130;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_129;
        // goto LABEL_143;
        // label LABEL_129:
        v125 = NativeSupport.exceptionOccurred();
        // label LABEL_130:
        v127 = env;
        if (Pl.class == 0) {
            // goto LABEL_684;
        }
        if ((NativeSupport.raw(a1, v125, Pl.class)) == 0) {
            // goto LABEL_685;
        }
        // goto LABEL_148;
        // goto LABEL_281;
        v281 = NativeSupport.raw(a1);
        // goto LABEL_725;
    }

    // native EA: 0x46ef37c43340  ((Ljava/lang/Object;)Z)
    // lift confidence: high
    protected boolean c(Object arg0) {
        if ((arg0 != 0) && (CP_.class != 0)) {
            arg0 instanceof CP_;
        }
            return arg0 instanceof CP_;
    }

    // native EA: 0x46ef37c433a0  (()I)
    // lift confidence: low
    public int hashCode() {
        // assembly fallback; JNI calls observed: CallStaticIntMethodA x3, ExceptionCheck x157, ExceptionClear x13, ExceptionOccurred x31, GetStaticLongField x1, GetStaticObjectField x42, IsInstanceOf x9, NewGlobalRef x15, NewObjectArray x59, NewStringUTF x30, SetObjectArrayElement x157, Throw x4, ThrowNew x3
        // no recoverable value in 0-byte assembly body; defaulted
        return 0;
    }

    // native EA: 0x46ef37c4c890  (()Ljava/lang/String;)
    // lift confidence: low
    public String toString() {
            long v23;
            long v27;
            long v31;
            long v35;
            long v37;
            long v41;
            long v45;
            long v49;
            long v51;
            long v53;
            long v59;
            long v64;
            long v74;
            long v76;
            long v80;
            long v82;
            long v86;
            long v90;
            long v93;
            long v95;
            long v97;
            long v104;
            long v109;
            long v119;
            long v121;
            long v125;
            long v127;
            long v131;
            long v135;
            long v139;
            long v141;
            long v143;
            long v150;
            long v155;
            long v165;
            long v167;
            long v171;
            long v173;
            long v177;
            long v181;
            long v185;
            long v186;
            long v189;
            long v191;
            long v197;
            long v202;
            long v213;
            long v215;
            long v221;
            long v223;
            long v225;
            long v231;
            long v236;
            long v246;
            long v248;
            long v252;
            long v253;
            long v255;
            long v257;
            long v259;
            long v269;
            long v275;
            long v281;
            long v284;
            long v288;
            long v290;
            long v294;
            long v298;
            long v313;
            long v314;
            long v316;
            long v317;
            long v318;
            long v319;
            long v320;
            long v321;
            long v322;
            long v323;
            long v324;
            long v325;
            long v326;
            long v328;
            long v329;
            long v330;

        if (self == 0) {
            // goto LABEL_180;
        }
        v316 = self.B();
        v316 = String.valueOf(v316);
        if (self == 0) {
            // goto LABEL_180;
        }
        v317 = self.U();
        v317 = Arrays.toString(v317);
        if (self == 0) {
            // goto LABEL_180;
        }
        v318 = self.c();
        v318 = Arrays.toString(v318);
        if (self == 0) {
            // goto LABEL_180;
        }
        v319 = self.H();
        v319 = Arrays.toString(v319);
        if (self != 0) {
            v320 = self.B();
            v316 = 26368;
            v318 = CP_.a ^ 0xE46D638D1A4;
            v317 = CP_.a ^ 0x17672F4B1CA02A0A;
            if (((int)(NativeSupport.raw(86660, v313))) == 0) {
                v189 = Object.lookup();
                return null;
                v191 = new Class[3];
                v191[0] = MethodHandles.Lookup.class;
                v191[1] = String.class;
                v191[2] = MethodType.class;
                v197 = MethodType.methodType();
                return null;
                v329 = v189.findStatic();
                return null;
                v202 = new Class[2];
                v202[0] = Integer.TYPE;
                v202[1] = Long.TYPE;
                v213 = MethodType.methodType();
                v215 = new Object[3];
                v215[0] = v189;
                v215[1] = "c";
                v215[2] = v213;
                v313 = InternalUtil.invokeMethodHandle();
                v313 = InternalUtil.spreadOf();
                v221 = NewGlobalRef(v313);
                v313 = sub_46EF4360ED20(env, 86660, v221);
            }
            v23 = new Object[2];
            v27 = Integer.valueOf();
            v23[0] = v27;
            v31 = Long.valueOf();
            v23[1] = v31;
            v35 = InternalUtil.invokeSpread();
            v318 = 19988;
            v320 = CP_.a ^ 0xE46D638D1A4;
            v319 = CP_.a ^ 0x2460FA92AB58831D;
            if (((int)(NativeSupport.raw(86661, v313))) == 0) {
                v223 = Object.lookup();
                return null;
                v225 = new Class[3];
                v225[0] = MethodHandles.Lookup.class;
                v225[1] = String.class;
                v225[2] = MethodType.class;
                v231 = MethodType.methodType();
                return null;
                v223.findStatic();
                v236 = new Class[2];
                v236[0] = Integer.TYPE;
                v236[1] = Long.TYPE;
                v246 = MethodType.methodType();
                v248 = new Object[3];
                v248[0] = v223;
                v248[1] = "c";
                v248[2] = v246;
                v313 = InternalUtil.invokeMethodHandle();
                v313 = InternalUtil.spreadOf();
                v252 = NewGlobalRef(v313);
                v313 = sub_46EF4360ED20(env, 86661, v252);
            }
            v37 = new Object[2];
            v41 = Integer.valueOf();
            v37[0] = v41;
            v45 = Long.valueOf();
            v37[1] = v45;
            v49 = InternalUtil.invokeSpread();
            v320 = 14062;
            v322 = CP_.a ^ 0xE46D638D1A4;
            v321 = CP_.a ^ 0x6EBE721E16AA7BE2;
            if (((int)(NativeSupport.raw(86663, v313))) == 0) {
                v51 = Object.lookup();
                return null;
                v53 = new Class[3];
                v53[0] = MethodHandles.Lookup.class;
                v53[1] = String.class;
                v53[2] = MethodType.class;
                v59 = MethodType.methodType();
                return null;
                v314 = v51.findStatic();
                return null;
                v64 = new Class[2];
                v64[0] = Integer.TYPE;
                v64[1] = Long.TYPE;
                v74 = MethodType.methodType();
                v76 = new Object[3];
                v76[0] = v51;
                v76[1] = "c";
                v76[2] = v74;
                v313 = InternalUtil.invokeMethodHandle();
                v313 = InternalUtil.spreadOf();
                v80 = NewGlobalRef(v313);
                v313 = sub_46EF4360ED20(env, 86663, v80);
            }
            v82 = new Object[2];
            v86 = Integer.valueOf();
            v82[0] = v86;
            v90 = Long.valueOf();
            v82[1] = v90;
            v93 = InternalUtil.invokeSpread();
            v322 = 1208;
            v324 = CP_.a ^ 0xE46D638D1A4;
            v323 = CP_.a ^ 0x1F99E83F24E4C9B0;
            if (((int)(NativeSupport.raw(86665, v313))) == 0) {
                v95 = Object.lookup();
                return null;
                v97 = new Class[3];
                v97[0] = MethodHandles.Lookup.class;
                v97[1] = String.class;
                v97[2] = MethodType.class;
                v104 = MethodType.methodType();
                return null;
                v330 = v95.findStatic();
                return null;
                v109 = new Class[2];
                v109[0] = Integer.TYPE;
                v109[1] = Long.TYPE;
                v119 = MethodType.methodType();
                v121 = new Object[3];
                v121[0] = v95;
                v121[1] = "c";
                v121[2] = v119;
                v313 = InternalUtil.invokeMethodHandle();
                v313 = InternalUtil.spreadOf();
                v125 = NewGlobalRef(v313);
                v313 = sub_46EF4360ED20(env, 86665, v125);
            }
            v127 = new Object[2];
            v131 = Integer.valueOf();
            v127[0] = v131;
            v135 = Long.valueOf();
            v127[1] = v135;
            v139 = InternalUtil.invokeSpread();
            v324 = 12779;
            v326 = CP_.a ^ 0xE46D638D1A4;
            v325 = CP_.a ^ 0x4DEA25E004A27CE0;
            if (((int)(NativeSupport.raw(86667, v313))) == 0) {
                v141 = Object.lookup();
                return null;
                v143 = new Class[3];
                v143[0] = MethodHandles.Lookup.class;
                v143[1] = String.class;
                v143[2] = MethodType.class;
                v150 = MethodType.methodType();
                return null;
                v141.findStatic();
                return null;
                v155 = new Class[2];
                v155[0] = Integer.TYPE;
                v155[1] = Long.TYPE;
                v165 = MethodType.methodType();
                v167 = new Object[3];
                v167[0] = v141;
                v167[1] = "c";
                v167[2] = v165;
                v313 = InternalUtil.invokeMethodHandle();
                v313 = InternalUtil.spreadOf();
                v171 = NewGlobalRef(v313);
                v313 = sub_46EF4360ED20(env, 86667, v171);
            }
            v173 = new Object[2];
            v177 = Integer.valueOf();
            v173[0] = v177;
            v181 = Long.valueOf();
            v173[1] = v181;
            v185 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(86668, v328))) != 0) {
            } else {
                __rdtsc();
                v253 = NativeSupport.newString(&41);
                v328 = v253.intern();
                v255 = NewGlobalRef(v328);
                v186 = sub_46EF4360ED20(env, 86668, v255);
            }
            if (((int)(NativeSupport.raw(86669, v313))) == 0) {
                v257 = Object.lookup();
                return null;
                v259 = new Class[5];
                v259[0] = MethodHandles.Lookup.class;
                v259[1] = String.class;
                v259[2] = MethodType.class;
                v259[3] = String.class;
                v259[4] = Object[].class;
                v269 = MethodType.methodType();
                return null;
                v257.findStatic();
                v275 = new Class[11];
                v275[0] = String.class;
                v275[1] = String.class;
                v275[2] = String.class;
                v275[3] = String.class;
                v275[4] = String.class;
                v275[5] = String.class;
                v275[6] = String.class;
                v275[7] = String.class;
                v275[8] = String.class;
                v275[9] = Long.TYPE;
                v275[10] = String.class;
                v281 = MethodType.methodType();
                v284 = new Object[4];
                v284[0] = v257;
                v284[1] = "makeConcatWithConstants";
                v284[2] = v281;
                v284[3] = "\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001";
                v313 = InternalUtil.invokeMethodHandle();
                v313 = InternalUtil.spreadOf();
                v288 = NewGlobalRef(v313);
                v313 = sub_46EF4360ED20(env, 86669, v288);
            }
            v290 = new Object[11];
            v290[0] = v35;
            v290[1] = v316;
            v290[2] = v49;
            v290[3] = v317;
            v290[4] = v93;
            v290[5] = v318;
            v290[6] = v139;
            v290[7] = v319;
            v290[8] = v185;
            v294 = Long.valueOf();
            v290[9] = v294;
            v290[10] = v186;
            v298 = InternalUtil.invokeSpread();
        } else {
            // label LABEL_180:
        }
    }

    public CP_() {
        // non-native constructor; body in original jar
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef37c50690  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef37c506a0  (([B)Ljava/lang/String;)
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
            sub_46EF43749FB0(&0, stack, (stack) - (stack), stack);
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

    // native EA: 0x46ef37c50f90  ((IJ)Ljava/lang/String;)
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
            Object[] v133 = new Object[3];
            long v136;
            long v139;
            long v140;
            long v141;
            long v142;
            Object[] v157 = new Object[2];
            Object[] v159 = new Object[13];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0xE42;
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
        if (CP_.class == 0) {
            // goto LABEL_186;
        }
        if (CP_.c == 0) {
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
        if (CP_.c == 0) {
            // goto LABEL_183;
        }
        v129 = CP_.c.get(v9);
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
        if (CP_.class == 0) {
            // goto LABEL_23;
        }
        if (CP_.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (CP_.d == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, CP_.class, CP_.d);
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
        if (((int)(NativeSupport.raw(86671, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 86671, v84);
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
        if (((int)(NativeSupport.raw(86672, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 86672, v108);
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
            // goto LABEL_23;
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
                super.<init>(stack, IvParameterSpec.class);
                if (NativeSupport.hasException()) {
                    // goto LABEL_23;
                }
                if (v129 != 0) {
                    v129[(int)v130] = v77;
                    v41 = env;
                    v129 = NativeSupport.raw(a1, CP_.class, CP_.d);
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
                                    if ((((int)2) >= v129.length) || (((int)2) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (IvParameterSpec.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    v98 = v129[2] instanceof IvParameterSpec;
                                    if (v98 == 0) {
                                        // goto LABEL_190;
                                    }
                                    if (v129 == 0) {
                                        break;
                                    }
                                    v129.init(v130);
                                    v130 = v6;
                                    if (CP_.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= CP_.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(86677, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 86677, v112);
                                    }
                                    if (CP_.b[0] == 0) {
                                        break;
                                    }
                                    v129 = CP_.b[0].getBytes(v106);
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
                                    v129 = CP_.a(v129);
                                    if (CP_.c == 0) {
                                        break;
                                    }
                                    v129 = CP_.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(86674, v140))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                v56 = NativeSupport.newString(&0x500043002F0061);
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
                v30 = sub_46EF4360ED20(a1, 86674, v58);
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

    // native EA: 0x46ef37c52ca0  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef37c52da0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = CP_.a(v67);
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

    // native EA: 0x46ef37c538e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_62:
            return null;
        }
        super.<init>(arg2);
        if (CP_.class == 0) {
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
        if (CP_.class == 0) {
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
        if (((int)(NativeSupport.raw(86673, v96))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v60 = NativeSupport.newString(&0x500043002F0061);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 86673, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(86675, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 86675, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(86676, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 86676, v82);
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
            super.<init>(v89, CP_.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef37c54aa0  ((IJ)I)
    // lift confidence: low
    private static int b(int arg0, long arg1) {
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x41BF;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (CP_.f == 0) {
            // goto LABEL_206;
        }
        v158 = CP_.f.get(v9);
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
        if (CP_.e == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= CP_.e.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(CP_.e, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(CP_.e, v40, 2);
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
        if (CP_.g == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = CP_.g.get(v158);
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
            if (((int)(NativeSupport.raw(86678, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 86678, v119);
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
            if (((int)(NativeSupport.raw(86679, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 86679, v125);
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
                        if (((int)(NativeSupport.raw(86681, v181))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x500043002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 86681, v155);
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
            if (CP_.class == 0) {
                // goto LABEL_185;
            }
            if (CP_.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (CP_.g == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, CP_.class, CP_.g);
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
        if (CP_.f == 0) {
            // goto LABEL_206;
        }
        v158 = CP_.f.putIfAbsent(v9);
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

    // native EA: 0x46ef37c56d90  ((IJIIJ)I)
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

    // native EA: 0x46ef37c56e60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
    // lift confidence: low
    private static int b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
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
        v73 = CP_.b(v73);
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

    // native EA: 0x46ef37c57a60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (CP_.class == 0) {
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
        if (((int)(NativeSupport.raw(86680, v100))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(&0x500043002F0061);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 86680, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(86682, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 86682, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(86683, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 86683, v86);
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

    // native EA: 0x46ef37c58cd0  ((JJ)I)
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
        if (CP_.class == 0) {
            // goto LABEL_138;
        }
        if (CP_.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CP_.i == 0) {
            // goto LABEL_135;
        }
        if (v6 >= CP_.i.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (CP_.i[0] != 0) {
            // goto LABEL_7;
        }
        if (CP_.class == 0) {
            // goto LABEL_138;
        }
        if (CP_.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CP_.h == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= CP_.h.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((CP_.h[0] != 0) && ((CP_.h[0] instanceof String) != 0)) {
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
                    v62 = ((-47) + ((v5 >> 35) & 0x7F)) + ((((-47) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = CP_.h[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (CP_.h[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = CP_.h[0].toCharArray();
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
                        if (CP_.class == 0) {
                            break;
                        }
                        if (CP_.i == 0) {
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
                        if (CP_.i == 0) {
                            // goto LABEL_135;
                        }
                        CP_.i[(int)v6] = v50;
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

    // native EA: 0x46ef37c59b90  (()V)
    // lift confidence: low
    private static void a() {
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
            long v69;
            long v70;
            long v71;
            long v72;
            long v73;
            long v74;
            long v75;
            long v76;
            long v77;
            long v78;
            long v79;
            long v80;
            Object[] v98 = new Object[3];
            Object[] v100 = new Object[4];
            Object[] v102 = new Object[8];
            Object[] v105 = new Object[4];
            Object[] v106 = new Object[8];
            Object[] v108 = new Object[6];
            Object[] v109 = new Object[6];
            Object[] v110 = new Object[11];

        if (((int)(NativeSupport.raw(86684, v80))) != 0) {
            if (CP_.h == 0) {
                // goto LABEL_59;
            }
        } else {
            __rdtsc();
            __rdtsc();
            v31 = NativeSupport.newString(&0x4D002C0030004A);
            v80 = v31.intern();
            v33 = NewGlobalRef(v80);
            v80 = sub_46EF4360ED20(env, 86684, v33);
            if (CP_.h == 0) {
                // goto LABEL_59;
            }
        }
        CP_.h[0] = v80;
        if (((int)(NativeSupport.raw(86685, v79))) != 0) {
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x2D004300190010);
            v79 = v35.intern();
            v37 = NewGlobalRef(v79);
            v79 = sub_46EF4360ED20(env, 86685, v37);
        }
        CP_.h[1] = v79;
        if (((int)(NativeSupport.raw(86686, v78))) != 0) {
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x540067007C0075);
            v78 = v38.intern();
            v40 = NewGlobalRef(v78);
            v78 = sub_46EF4360ED20(env, 86686, v40);
        }
        CP_.h[2] = v78;
        CP_.h[3] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(86687, v77))) != 0) {
            if (CP_.i == 0) {
                // goto LABEL_59;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v41 = NativeSupport.newString(stack);
            v77 = v41.intern();
            v43 = NewGlobalRef(v77);
            v77 = sub_46EF4360ED20(env, 86687, v43);
            if (CP_.i == 0) {
                // goto LABEL_59;
            }
        }
        CP_.i[3] = v77;
        CP_.h[4] = Void.TYPE;
        if (((int)(NativeSupport.raw(86688, v76))) != 0) {
            if (CP_.i != 0) {
                // goto LABEL_33;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v44 = NativeSupport.newString(stack);
            v76 = v44.intern();
            v46 = NewGlobalRef(v76);
            v76 = sub_46EF4360ED20(env, 86688, v46);
            if (CP_.i != 0) {
                // label LABEL_33:
                CP_.i[4] = v76;
                if (((int)(NativeSupport.raw(86691, v75))) != 0) {
                } else {
                    __rdtsc();
                    v47 = NativeSupport.newString(&0x6400760001000C);
                    v75 = v47.intern();
                    v49 = NewGlobalRef(v75);
                    v75 = sub_46EF4360ED20(env, 86691, v49);
                }
                CP_.h[5] = v75;
                if (((int)(NativeSupport.raw(86692, v74))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v50 = NativeSupport.newString(stack);
                    v74 = v50.intern();
                    v52 = NewGlobalRef(v74);
                    v74 = sub_46EF4360ED20(env, 86692, v52);
                }
                CP_.h[6] = v74;
                if (((int)(NativeSupport.raw(86693, v73))) != 0) {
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
                    v53 = NativeSupport.newString(stack);
                    v73 = v53.intern();
                    v55 = NewGlobalRef(v73);
                    v73 = sub_46EF4360ED20(env, 86693, v55);
                }
                CP_.h[7] = v73;
                if (((int)(NativeSupport.raw(86694, v72))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v56 = NativeSupport.newString(stack);
                    v72 = v56.intern();
                    v58 = NewGlobalRef(v72);
                    v72 = sub_46EF4360ED20(env, 86694, v58);
                }
                CP_.h[8] = v72;
                if (((int)(NativeSupport.raw(86695, v71))) != 0) {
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
                    v59 = NativeSupport.newString(stack);
                    v71 = v59.intern();
                    v61 = NewGlobalRef(v71);
                    v71 = sub_46EF4360ED20(env, 86695, v61);
                }
                CP_.h[9] = v71;
                if (((int)(NativeSupport.raw(86697, v70))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v62 = NativeSupport.newString(stack);
                    v70 = v62.intern();
                    v64 = NewGlobalRef(v70);
                    v70 = sub_46EF4360ED20(env, 86697, v64);
                }
                CP_.h[10] = v70;
                if (((int)(NativeSupport.raw(86698, v69))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v65 = NativeSupport.newString(stack);
                    v69 = v65.intern();
                    v67 = NewGlobalRef(v69);
                    v69 = sub_46EF4360ED20(env, 86698, v67);
                }
                CP_.h[11] = v69;
                return;
            }
        }
        // label LABEL_59:
    }

    // native EA: 0x46ef37c5b100  ((JJ)Ljava/lang/Class;)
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

        v53 = CP_.a(arg0);
        v54 = v53;
        if (CP_.h == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= CP_.h.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((CP_.h[0] == 0) || (v15 = CP_.h[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((CP_.h[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (CP_.class == 0) {
            // goto LABEL_41;
        }
        if (CP_.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (CP_.i == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, CP_.class, CP_.i);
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
        if (CP_.class == 0) {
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
        if (CP_.class == 0) {
            // goto LABEL_41;
        }
        if (CP_.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, CP_.class, CP_.h);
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

    // native EA: 0x46ef37c5b8e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef37c5bd60  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (CP_.class == 0) {
            // goto LABEL_4;
        }
        if (CP_.a == 0) {
            // goto LABEL_4;
        }
        v30 = CP_.a(arg0);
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
                if (CP_.class == 0) {
                    // goto LABEL_4;
                }
                if (CP_.b == 0) {
                    // goto LABEL_4;
                }
                v30 = CP_.b(v30);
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

    // native EA: 0x46ef37c5c140  ((JJ)Ljava/lang/reflect/Field;)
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

        if (CP_.class == 0) {
            // goto LABEL_4;
        }
        if (CP_.a == 0) {
            // goto LABEL_4;
        }
        v150 = CP_.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CP_.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (CP_.h == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= CP_.h.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (CP_.h[0] != 0) {
            v16 = CP_.h[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (CP_.i == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (CP_.i == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < CP_.i.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (CP_.i[0] != 0) {
                        v150 = CP_.i[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (CP_.i[0] != 0) {
                            v150 = CP_.i[0].substring(v151);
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
                            if (CP_.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CP_.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = CP_.b(v150);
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
                            if (CP_.i[0] != 0) {
                                v150 = CP_.i[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (CP_.i[0] != 0) {
                                    v150 = CP_.i[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (CP_.i[0] != 0) {
                                        v150 = CP_.i[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = CP_.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (CP_.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = CP_.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (CP_.h == 0) {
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
                                                if (CP_.h == 0) {
                                                    // goto LABEL_182;
                                                }
                                                CP_.h[(int)v151] = v124;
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
                                                        if (CP_.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (CP_.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = CP_.b(v150);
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
                                            if (CP_.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CP_.i[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(86689, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 86689, v94);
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
                                                if (((int)(NativeSupport.raw(86690, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 86690, v148);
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
                                            if (CP_.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CP_.i[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = CP_.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (CP_.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (CP_.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = CP_.b(&0x194C31467720C);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = CP_.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (CP_.class == 0) {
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
        v108 = CP_.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (CP_.h[0] == 0) {
            // goto LABEL_182;
        }
        v150 = CP_.h[0].getKey();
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

    // native EA: 0x46ef37c5e120  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef37c5e8a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (CP_.class == 0) {
            // goto LABEL_4;
        }
        if (CP_.a == 0) {
            // goto LABEL_4;
        }
        v37 = CP_.a(arg0);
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
                if (CP_.class == 0) {
                    // goto LABEL_4;
                }
                if (CP_.b == 0) {
                    // goto LABEL_4;
                }
                v37 = CP_.b(v37);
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

    // native EA: 0x46ef37c5ed00  ((JJ)Ljava/lang/reflect/Method;)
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

        if (CP_.class == 0) {
            // goto LABEL_4;
        }
        if (CP_.a == 0) {
            // goto LABEL_4;
        }
        v315 = CP_.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CP_.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (CP_.h == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= CP_.h.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((CP_.h[0] == 0) || (v16 = CP_.h[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = CP_.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (CP_.h[0] != 0) {
                v315 = CP_.h[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.i == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.i.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].substring(v316);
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
        if (CP_.class == 0) {
            // goto LABEL_4;
        }
        if (CP_.b == 0) {
            // goto LABEL_4;
        }
        v315 = CP_.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.i[0].substring(v316);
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
                if (CP_.class == 0) {
                    // goto LABEL_4;
                }
                if (CP_.b == 0) {
                    // goto LABEL_4;
                }
                v315 = CP_.b(v315);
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
        if (CP_.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (CP_.a == 0) {
                // goto LABEL_4;
            }
            v315 = CP_.a(&AbstractMap.SimpleImmutableEntry.i[0]);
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
            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.i[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(86696, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 86696, v105);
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
            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.i[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = CP_.b(&0x194C31467720C);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.i[0].getInterfaces();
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
                            if (CP_.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CP_.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = CP_.b(v315);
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
                        if (CP_.h == 0) {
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
                        if (CP_.h == 0) {
                            // goto LABEL_289;
                        }
                        CP_.h[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(86699, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 86699, v172);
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
                        if (((int)(NativeSupport.raw(86700, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 86700, v197);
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
                        if (CP_.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CP_.h[0].getName();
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
                        if (CP_.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CP_.h[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.i[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.i[0][0];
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
                                if (((int)(NativeSupport.raw(86701, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 86701, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.i[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.i[0].toString();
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
                        if (CP_.class == 0) {
                            // goto LABEL_4;
                        }
                        if (CP_.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = CP_.b(&0x194C31467720C);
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
            if (CP_.class == 0) {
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

    // native EA: 0x46ef37c62220  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 193)) > 0x17) || (, !(_bittest(&8388673, (int)(v139 + 63))))) {
            if (((int)v139) != 79) {
                if (CP_.class == 0) {
                    // goto LABEL_19;
                }
                if (CP_.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (CP_.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, CP_.class, CP_.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (CP_.h == 0) {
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
                v139 = NativeSupport.raw(a1, CP_.class, CP_.h);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (CP_.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, CP_.class, CP_.a, arg4);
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
                                    if (v139 == 80) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 170) {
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
        if (CP_.class == 0) {
            // goto LABEL_19;
        }
        if (CP_.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, CP_.class, CP_.c, arg4);
        v20 = env;
        if (CP_.h == 0) {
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
        v139 = NativeSupport.raw(a1, CP_.class, CP_.h);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (CP_.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, CP_.class, CP_.a, arg4);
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
                            case 199:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 193:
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
        if (((int)(NativeSupport.raw(86705, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 86705, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(86706, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 86706, v111);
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
        if (((int)(NativeSupport.raw(86707, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 86707, v114);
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

    // native EA: 0x46ef37c64030  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = CP_.a(arg0);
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

    // native EA: 0x46ef37c646b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_61:
            return null;
        }
        super.<init>(arg2);
        if (CP_.class == 0) {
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
        if (CP_.class == 0) {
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
        if (((int)(NativeSupport.raw(86702, v93))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v58 = NativeSupport.newString(&0x500043002F0061);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 86702, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(86703, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 86703, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(86704, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 86704, v79);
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
            super.<init>(v86, CP_.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef37c65870  (()V)
    // lift confidence: low
    private static void _62bde431cb90d8de53d074113c38d338() {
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
            int v58;
            long v65;
            long v72;
            long v74;
            long v75;
            long v77;
            int v82;
            int v85;
            int v90;
            long v91;
            int v95;
            long v102;
            long v103;
            long v105;
            long v114;
            int v116;
            long v119;
            int v120;
            int v127;
            long v128;
            long v130;
            int v132;
            long v133;
            int v138;
            long v145;
            long v152;
            long v157;
            long v158;
            long v160;
            long v165;
            long v166;
            long v168;
            long v172;
            long v176;
            int v177;
            long v185;
            int v188;
            int v189;
            long v199;
            long v204;
            long v206;
            long v207;
            long v209;
            int v211;
            int v216;
            long v220;
            long v221;
            long v223;
            long v227;
            long v229;
            long v231;
            long v233;
            long v235;
            long v237;
            long v239;
            long v241;
            long v243;
            int v247;
            int v249;
            long v251;
            int v252;
            long v254;
            int v255;
            long v257;
            int v258;
            long v260;
            int v261;
            int v263;
            int v267;
            long v268;
            int v269;
            long v270;
            int v271;
            long v272;
            int v273;
            long v274;
            int v275;
            long v276;
            int v277;
            long v278;
            int v279;
            long v280;
            int v281;
            long v282;
            int v290;
            int v298;
            long v307;
            long v314;
            long v315;
            long v316;
            long v317;
            long v320;
            long v321;
            long v322;
            long v336;
            long v337;
            long v338;
            long v339;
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
            int v403;
            int v406;
            Object[] v407 = new Object[2];
            Object[] v409 = new Object[2];
            Object[] v411 = new Object[4];
            Object[] v413 = new Object[6];
            Object[] v414 = new Object[6];
            Object[] v415 = new Object[16];
            Object[] v417 = new Object[28];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v314 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v314 == 0) {
            // goto LABEL_325;
        }
        v314 = v314.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.cw == 0) {
            // goto LABEL_4;
        }
        v314 = odd.cw(v314);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CP_.class == 0) {
            // goto LABEL_4;
        }
        if (CP_.a == 0) {
            // goto LABEL_4;
        }
        CP_.a = v314;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v314 = 12;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v314 = new Object[(int)v314];
        if (v314 == 0) {
            // goto LABEL_4;
        }
        if (CP_.h == 0) {
            // goto LABEL_4;
        }
        CP_.h = v314;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v314 = 12;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v314 = new String[(int)v314];
        if (v314 == 0) {
            // goto LABEL_4;
        }
        if (CP_.i == 0) {
            // goto LABEL_4;
        }
        CP_.i = v314;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CP_.a == 0) {
            // goto LABEL_4;
        }
        CP_.a();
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
        v316.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_325;
        }
        super.<init>(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CP_.class == 0) {
            // goto LABEL_4;
        }
        if (CP_.d == 0) {
            // goto LABEL_4;
        }
        CP_.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CP_.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = CP_.a ^ 0x47D9ACB9B3A5;
        if (((int)(NativeSupport.raw(86708, v350))) != 0) {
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
            v350 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v350);
            v31 = sub_46EF4360ED20(env, 86708, v51);
        }
        v314 = Cipher.getInstance(v31);
        v315 = (int)(((int)(v314 >>> 32)) >>> 32);
        v315 = 2;
        if (((int)(NativeSupport.raw(86709, v349))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v349 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v349);
            v36 = sub_46EF4360ED20(env, 86709, v54);
        }
        v316.m256i_i64[0] = v36;
        v316.m256i_i64[0] = SecretKeyFactory.getInstance(v316);
        v316.m256i_i32[2] = 8;
        v40 = new byte[8];
        v316.m256i_i64[1] = v40;
        if (v40 != 0) {
            v316.m256i_i64[2] = v40;
            v316.m256i_i32[6] = 0;
            v42 = HIBYTE(CP_.a);
            v317 = (int)(((int)(v42 >>> 32)) >>> 32);
            v338 = (byte)v42;
            v317 = (byte)v42;
            if ((v316.m256i_i32[6] >= v40.length) || (v316.m256i_i32[6] < 0)) {
                // label LABEL_313:
                // goto LABEL_326;
            }
            NativeSupport.setByteArrayRegion(v40, v316.m256i_u32[6], 1, v317);
            while (1) {
                v316.m256i_i64[2] = v316.m256i_i64[1];
                v316.m256i_i32[6] = 1;
                v317 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v316.m256i_i64[1] == 0) {
                    break;
                }
                v58 = v316.m256i_i64[1].length;
                if ((v316.m256i_i32[6] >= v58) || (v316.m256i_i32[6] < 0)) {
                    // goto LABEL_313;
                }
                NativeSupport.setByteArrayRegion(v316.m256i_i64[1], v316.m256i_u32[6], 1, v317);
                if (0 >= 0xFF) {
                    v406 = *v316.m256i_i8;
                    *v316.m256i_i8 = v406;
                } else {
                    v56 = 0 + 1;
                }
                v316.m256i_i32[4] = ++v46;
                v316.m256i_i32[6] = 8;
                if (8 == 64) {
                    v316.m256i_i64[2] = new DESKeySpec();
                    if (v316.m256i_i64[2] != 0) {
                        *(v316.m256i_u64[2]) = *(v316.m256i_u64[1]);
                        v316.m256i_i64[1] = v316.m256i_i64[3];
                        v316.m256i_i64[2] = v316.m256i_i64[3];
                        v316.m256i_i64[3] = v316.m256i_i64[2];
                        if (v316.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v316.m256i_u64[3]);
                        if (v316.m256i_i64[0] == 0) {
                            break;
                        }
                        v316.m256i_i64[0] = v316.m256i_i64[0].generateSecret(v316.m256i_u64[1]);
                        v65 = new IvParameterSpec();
                        v316.m256i_i64[1] = v65;
                        if (v65 != 0) {
                            v316.m256i_i64[2] = v65;
                            v316.m256i_i32[6] = 8;
                            v316.m256i_i64[3] = new byte[8];
                            if (v316.m256i_i64[3] != 0) {
                                if (v316.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v316.m256i_u64[3]);
                                if (v314 == 0) {
                                    break;
                                }
                                v314.init(v315);
                                v314 = 5;
                                v72 = new String[(int)v314];
                                if (v72 != 0) {
                                    v314 = 0;
                                    if (((int)(NativeSupport.raw(86710, v348))) != 0) {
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
                                        v75 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v348 = v75.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v77 = NewGlobalRef(v348);
                                        v74 = sub_46EF4360ED20(env, 86710, v77);
                                    }
                                    v314 = sub_46EF4360F510(env, v74);
                                    // label LABEL_95:
                                    v320 = v56;
                                    v90 = (-1) + 1;
                                    v315 = (-1) + 1;
                                    v91 = (int)(((int)(v315 >>> 32)) >>> 32);
                                    v316.m256i_i32[2] = 40;
                                    v91 = (40 + (-1)) + 1;
                                    v316.m256i_i64[0] = v91;
                                    if (v74 == 0) {
                                        break;
                                    }
                                    v314 = v74.substring(v315);
                                    while (1) {
                                        v322 = v320;
                                        v336 = v314;
                                        v315 = -1;
                                        if (((int)(NativeSupport.raw(86712, v346))) != 0) {
                                        } else {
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
                                            v346 = v103.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v105 = NewGlobalRef(v346);
                                            v102 = sub_46EF4360ED20(env, 86712, v105);
                                        }
                                        v316.m256i_i64[0] = v102;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.getBytes == 0) {
                                            break;
                                        }
                                        if (v314 == 0) {
                                            // goto LABEL_325;
                                        }
                                        v315 = v314.getBytes(v316);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v316.m256i_i64[0] = v315;
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v314 == 0) {
                                            // goto LABEL_325;
                                        }
                                        v315 = v314.doFinal(v316);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (CP_.class == 0) {
                                            break;
                                        }
                                        if (CP_.a == 0) {
                                            break;
                                        }
                                        v315 = CP_.a(v315);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.intern == 0) {
                                            break;
                                        }
                                        if (v315 == 0) {
                                            // goto LABEL_325;
                                        }
                                        v315 = v315.intern();
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)v322) >= 0xFF) {
                                            v114 = v315;
                                        } else {
                                            v116 = v322 + 1;
                                        }
                                        v337 = v116;
                                        v316.m256i_i32[0] = 0;
                                        v316.m256i_i64[0] = v315;
                                        if (((int)v114) != 0) {
                                            if (v72 == 0) {
                                                // goto LABEL_325;
                                            }
                                            v72[0] = /*value unresolved*/ null;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v314 = v90 + 40;
                                            v315 = __PAIR64__((int)(v314 >>> 32), v336);
                                            if ((v90 + 40) < ((int)v336)) {
                                                v315 = v90 + 40;
                                                if (v74 == 0) {
                                                    // goto LABEL_325;
                                                }
                                                v314 = v74.charAt(v315);
                                                v138 = 0 + 1;
                                                v82 = v337 + 1;
                                                v85 = 0 + 1;
                                                if (((int)v337) == 255) {
                                                }
                                                // goto LABEL_95;
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(86711, v347))) != 0) {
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
                                                v128 = NativeSupport.newString(stack);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v347 = v128.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v130 = NewGlobalRef(v347);
                                                v119 = sub_46EF4360ED20(env, 86711, v130);
                                            }
                                            v314 = sub_46EF4360F510(env, v119);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                        } else {
                                            if (v72 == 0) {
                                                // goto LABEL_325;
                                            }
                                            v72[0] = /*value unresolved*/ null;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v314 = v90 + 40;
                                            v120 = v90 + 40;
                                            v315 = __PAIR64__((int)(v314 >>> 32), v336);
                                            if ((v90 + 40) >= ((int)v336)) {
                                                if (CP_.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (CP_.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                CP_.b = v72;
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (ConcurrentHashMap.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v145 = new ConcurrentHashMap();
                                                if (v145 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v145 == 0) {
                                                    // goto LABEL_325;
                                                }
                                                super.<init>();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (CP_.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (CP_.c == 0) {
                                                    // goto LABEL_4;
                                                }
                                                CP_.c = v145;
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (HashMap.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v152 = new HashMap();
                                                if (v152 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v316.m256i_i32[0] = 13;
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v152 == 0) {
                                                    // goto LABEL_325;
                                                }
                                                super.<init>(v316);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (CP_.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (CP_.g == 0) {
                                                    // goto LABEL_4;
                                                }
                                                CP_.g = v152;
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (((int)(NativeSupport.raw(86713, v345))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v158 = NativeSupport.newString(stack);
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.intern == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v345 = v158.intern();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v160 = NewGlobalRef(v345);
                                                    v157 = sub_46EF4360ED20(env, 86713, v160);
                                                }
                                                if (Cipher.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Cipher.getInstance == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v314 = Cipher.getInstance(v157);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v315 = (int)(((int)(v314 >>> 32)) >>> 32);
                                                v315 = 2;
                                                if (((int)(NativeSupport.raw(86714, v344))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v166 = NativeSupport.newString(&4522052);
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.intern == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v344 = v166.intern();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v168 = NewGlobalRef(v344);
                                                    v165 = sub_46EF4360ED20(env, 86714, v168);
                                                }
                                                v316.m256i_i64[0] = v165;
                                                if (SecretKeyFactory.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (SecretKeyFactory.getInstance == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v316.m256i_i64[0] = SecretKeyFactory.getInstance(v316);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v316.m256i_i32[2] = 8;
                                                v172 = new byte[8];
                                                v316.m256i_i64[1] = v172;
                                                if (v172 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v316.m256i_i64[2] = v172;
                                                v316.m256i_i32[6] = 0;
                                                v317 = __PAIR64__((int)(v42 >>> 32), v338);
                                                if ((v316.m256i_i32[6] >= v172.length) || (v316.m256i_i32[6] < 0)) {
                                                    // goto LABEL_313;
                                                }
                                                NativeSupport.setByteArrayRegion(v172, v316.m256i_u32[6], 1, v317);
                                                while (1) {
                                                    v316.m256i_i64[2] = v316.m256i_i64[1];
                                                    v321 = 1;
                                                    v316.m256i_i32[6] = 1;
                                                    v185 = ((long)(v30 << 8)) >> 56;
                                                    v317 = (int)(((int)(v185 >>> 32)) >>> 32);
                                                    v317 = (byte)v185;
                                                    if (v316.m256i_i64[1] == 0) {
                                                        // goto LABEL_325;
                                                    }
                                                    v188 = v316.m256i_i64[1].length;
                                                    if ((v316.m256i_i32[6] >= v188) || (v316.m256i_i32[6] < 0)) {
                                                        // goto LABEL_313;
                                                    }
                                                    NativeSupport.setByteArrayRegion(v316.m256i_i64[1], v316.m256i_u32[6], 1, v317);
                                                    if (v337 >= 0xFF) {
                                                        v403 = *v316.m256i_i8;
                                                        *v316.m256i_i8 = v403;
                                                    } else {
                                                        v189 = v337 + 1;
                                                    }
                                                    v177 = v321 + 1;
                                                    v316.m256i_i32[4] = v321 + 1;
                                                    v316.m256i_i32[6] = 8;
                                                    v176 = 8 + 8;
                                                    v321 = v189;
                                                    if (v176 == 64) {
                                                        v316.m256i_i64[2] = new DESKeySpec();
                                                        if (v316.m256i_i64[2] != 0) {
                                                            *(v316.m256i_u64[2]) = *(v316.m256i_u64[1]);
                                                            v316.m256i_i64[1] = v316.m256i_i64[3];
                                                            v316.m256i_i64[2] = v316.m256i_i64[3];
                                                            v316.m256i_i64[3] = v316.m256i_i64[2];
                                                            if (v316.m256i_i64[2] == 0) {
                                                                // goto LABEL_325;
                                                            }
                                                            super.<init>(v316.m256i_u64[3]);
                                                            if (v316.m256i_i64[0] == 0) {
                                                                // goto LABEL_325;
                                                            }
                                                            v316.m256i_i64[0] = v316.m256i_i64[0].generateSecret(v316.m256i_u64[1]);
                                                            v199 = new IvParameterSpec();
                                                            v316.m256i_i64[1] = v199;
                                                            if (v199 != 0) {
                                                                v316.m256i_i64[2] = v199;
                                                                v316.m256i_i32[6] = 8;
                                                                v316.m256i_i64[3] = new byte[8];
                                                                if (v316.m256i_i64[3] != 0) {
                                                                    if (v316.m256i_i64[2] == 0) {
                                                                        // goto LABEL_325;
                                                                    }
                                                                    super.<init>(v316.m256i_u64[3]);
                                                                    if (v314 == 0) {
                                                                        // goto LABEL_325;
                                                                    }
                                                                    v314.init(v315);
                                                                    v314 = 3;
                                                                    v204 = new long[3];
                                                                    if (v204 != 0) {
                                                                        v314 = 0;
                                                                        if (((int)(NativeSupport.raw(86715, v343))) != 0) {
                                                                        } else {
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            v207 = NativeSupport.newString(stack);
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.intern == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v343 = v207.intern();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v209 = NewGlobalRef(v343);
                                                                            v206 = sub_46EF4360ED20(env, 86715, v209);
                                                                        }
                                                                        v314 = sub_46EF4360F510(env, v206);
                                                                        v341 = v314;
                                                                        v315 = 0;
                                                                        v316.m256i_i32[0] = 8;
                                                                        while (1) {
                                                                            v339 = 0;
                                                                            v338 = 8;
                                                                            if (self.substring == 0) {
                                                                                break;
                                                                            }
                                                                            if (v206 == 0) {
                                                                                // goto LABEL_325;
                                                                            }
                                                                            v314 = v206.substring(v315);
                                                                            if (NativeSupport.hasException()) {
                                                                                break;
                                                                            }
                                                                            if (((int)(NativeSupport.raw(86716, v342))) != 0) {
                                                                            } else {
                                                                                __rdtsc();
                                                                                __rdtsc();
                                                                                __rdtsc();
                                                                                v221 = NativeSupport.newString(stack);
                                                                                if (self.intern == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v342 = v221.intern();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v223 = NewGlobalRef(v342);
                                                                                v220 = sub_46EF4360ED20(env, 86716, v223);
                                                                            }
                                                                            if (self.getBytes == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (v314 == 0) {
                                                                                // goto LABEL_325;
                                                                            }
                                                                            v314 = v314.getBytes(v220);
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v315 = v339;
                                                                            v316.m256i_i64[0] = v314;
                                                                            v316.m256i_i32[2] = 0;
                                                                            if (v314 == 0) {
                                                                                // goto LABEL_325;
                                                                            }
                                                                            if (v316.m256i_i32[2] >= v314.length) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[2] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v227 = GetPrimitiveArrayCritical(v314, 0);
                                                                            v316.m256i_i32[0] = *(v227 + v316.m256i_i32[2]);
                                                                            ReleasePrimitiveArrayCritical(v314, v227, 2);
                                                                            v316.m256i_i64[0] = ((long)v316.m256i_u32[0]) << 56;
                                                                            v316.m256i_i64[1] = v314;
                                                                            v316.m256i_i32[4] = 1;
                                                                            if (v316.m256i_i32[4] >= v314.length) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[4] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v229 = GetPrimitiveArrayCritical(v314, 0);
                                                                            v316.m256i_i32[2] = *(v229 + v316.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v314, v229, 2);
                                                                            v316.m256i_i64[2] = 2;
                                                                            v316.m256i_i64[0] = ((long)v316.m256i_u8[8]) << 48;
                                                                            v316.m256i_i64[1] = v314;
                                                                            if (v316.m256i_i32[4] >= v314.length) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[4] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v231 = GetPrimitiveArrayCritical(v314, 0);
                                                                            v316.m256i_i32[2] = *(v231 + v316.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v314, v231, 2);
                                                                            v316.m256i_i64[2] = 3;
                                                                            v316.m256i_i64[0] = ((long)v316.m256i_u8[8]) << 40;
                                                                            v316.m256i_i64[1] = v314;
                                                                            if (v316.m256i_i32[4] >= v314.length) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[4] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v233 = GetPrimitiveArrayCritical(v314, 0);
                                                                            v316.m256i_i32[2] = *(v233 + v316.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v314, v233, 2);
                                                                            v316.m256i_i64[2] = 4;
                                                                            v316.m256i_i64[0] = ((long)v316.m256i_u8[8]) << 32;
                                                                            v316.m256i_i64[1] = v314;
                                                                            if (v316.m256i_i32[4] >= v314.length) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[4] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v235 = GetPrimitiveArrayCritical(v314, 0);
                                                                            v316.m256i_i32[2] = *(v235 + v316.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v314, v235, 2);
                                                                            v316.m256i_i64[2] = 5;
                                                                            v316.m256i_i64[0] = (int)(v316.m256i_i32[2] << 24);
                                                                            v316.m256i_i64[1] = v314;
                                                                            if (v316.m256i_i32[4] >= v314.length) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[4] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v237 = GetPrimitiveArrayCritical(v314, 0);
                                                                            v316.m256i_i32[2] = *(v237 + v316.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v314, v237, 2);
                                                                            v316.m256i_i64[2] = 6;
                                                                            v316.m256i_i64[0] = v316.m256i_u8[8] << 16;
                                                                            v316.m256i_i64[1] = v314;
                                                                            if (v316.m256i_i32[4] >= v314.length) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[4] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v239 = GetPrimitiveArrayCritical(v314, 0);
                                                                            v316.m256i_i32[2] = *(v239 + v316.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v314, v239, 2);
                                                                            v316.m256i_i64[2] = 7;
                                                                            v316.m256i_i64[0] = (int)(v316.m256i_i16[4] << 8);
                                                                            v316.m256i_i64[1] = v314;
                                                                            if ((v316.m256i_i32[4] >= v314.length) || (v316.m256i_i32[4] < 0)) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v241 = GetPrimitiveArrayCritical(v314, 0);
                                                                            v316.m256i_i32[2] = *(v241 + v316.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v314, v241, 2);
                                                                            v316.m256i_i64[0] = v316.m256i_u8[8];
                                                                            v316.m256i_i64[1] = 0xFFFFFFFF;
                                                                            *(v316.m256i_u64[1]) = *v316.m256i_i8;
                                                                            v316.m256i_i64[0] = v316.m256i_i64[2];
                                                                            v316.m256i_i32[2] = 8;
                                                                            v243 = new byte[8];
                                                                            v316.m256i_i64[1] = v243;
                                                                            if (v243 == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v316.m256i_i64[2] = v243;
                                                                            v316.m256i_i32[6] = 0;
                                                                            v317 = (int)(SHIBYTE(v316.m256i_u64[1]));
                                                                            if (v316.m256i_i32[6] >= v243.length) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v243, v316.m256i_u32[6], 1, v317, String.class);
                                                                            v316.m256i_i64[2] = v316.m256i_i64[1];
                                                                            v316.m256i_i32[6] = 1;
                                                                            v317 = (int)(SBYTE6(v316.m256i_u64[1]));
                                                                            v247 = v316.m256i_i64[1].length;
                                                                            if (v316.m256i_i32[6] >= v247) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v316.m256i_i64[1], v316.m256i_u32[6], 1, v317);
                                                                            v316.m256i_i64[2] = v316.m256i_i64[1];
                                                                            v316.m256i_i32[6] = 2;
                                                                            v317 = (int)(SBYTE5(v316.m256i_u64[1]));
                                                                            v249 = v316.m256i_i64[1].length;
                                                                            if (v316.m256i_i32[6] >= v249) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v316.m256i_i64[1], v316.m256i_u32[6], 1, v317);
                                                                            v316.m256i_i64[2] = v316.m256i_i64[1];
                                                                            v316.m256i_i32[6] = 3;
                                                                            v251 = (int)(v316.m256i_u64[1] >>> 32);
                                                                            v251 = SBYTE4(v316.m256i_u64[1]);
                                                                            v252 = v316.m256i_i64[1].length;
                                                                            if (v316.m256i_i32[6] >= v252) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v316.m256i_i64[1], v316.m256i_u32[6], 1, v251);
                                                                            v316.m256i_i64[2] = v316.m256i_i64[1];
                                                                            v316.m256i_i32[6] = 4;
                                                                            v254 = v316.m256i_u64[1] >> 24;
                                                                            v254 = SBYTE3(v316.m256i_u64[1]);
                                                                            v255 = v316.m256i_i64[1].length;
                                                                            if (v316.m256i_i32[6] >= v255) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v316.m256i_i64[1], v316.m256i_u32[6], 1, v254);
                                                                            v316.m256i_i64[2] = v316.m256i_i64[1];
                                                                            v316.m256i_i32[6] = 5;
                                                                            v257 = v316.m256i_u64[1] >> 16;
                                                                            v257 = SBYTE2(v316.m256i_u64[1]);
                                                                            v258 = v316.m256i_i64[1].length;
                                                                            if (v316.m256i_i32[6] >= v258) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v316.m256i_i64[1], v316.m256i_u32[6], 1, v257);
                                                                            v316.m256i_i64[2] = v316.m256i_i64[1];
                                                                            v316.m256i_i32[6] = 6;
                                                                            v260 = v316.m256i_u64[1] >> 8;
                                                                            v260 = SBYTE1(v316.m256i_u64[1]);
                                                                            v261 = v316.m256i_i64[1].length;
                                                                            if (v316.m256i_i32[6] >= v261) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v316.m256i_i64[1], v316.m256i_u32[6], 1, v260);
                                                                            v316.m256i_i64[2] = v316.m256i_i64[1];
                                                                            v316.m256i_i32[6] = 7;
                                                                            v317 = (int)(((int)(v316.m256i_u64[1] >>> 32)) >>> 32);
                                                                            v317 = (byte)v316.m256i_u64[1];
                                                                            v263 = v316.m256i_i64[1].length;
                                                                            if ((v316.m256i_i32[6] >= v263) || (v316.m256i_i32[6] < 0)) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v316.m256i_i64[1], v316.m256i_u32[6], 1, v317);
                                                                            v316.m256i_i64[1] = v314;
                                                                            v316.m256i_i64[2] = v316.m256i_i64[1];
                                                                            if (Cipher.class == 0) {
                                                                                break;
                                                                            }
                                                                            if (self.doFinal == 0) {
                                                                                break;
                                                                            }
                                                                            if (v316.m256i_i64[1] == 0) {
                                                                                // goto LABEL_325;
                                                                            }
                                                                            v316.m256i_i64[1] = v316.m256i_i64[1].doFinal(v316.m256i_u64[2]);
                                                                            if (NativeSupport.hasException()) {
                                                                                break;
                                                                            }
                                                                            v316.m256i_i32[4] = 0;
                                                                            if (v316.m256i_i64[1] == 0) {
                                                                                // goto LABEL_325;
                                                                            }
                                                                            v267 = v316.m256i_i64[1].length;
                                                                            if (v316.m256i_i32[4] >= v267) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[4] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v268 = GetPrimitiveArrayCritical(v316.m256i_i64[1], 0);
                                                                            v316.m256i_i32[2] = *(v268 + v316.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v316.m256i_i64[1], v268, 2);
                                                                            v316.m256i_i64[1] = ((long)v316.m256i_u32[2]) << 56;
                                                                            v316.m256i_i64[2] = v316.m256i_i64[1];
                                                                            v316.m256i_i32[6] = 1;
                                                                            v269 = v316.m256i_i64[1].length;
                                                                            if (v316.m256i_i32[6] >= v269) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v270 = GetPrimitiveArrayCritical(v316.m256i_i64[1], 0);
                                                                            v316.m256i_i32[4] = *(v270 + v316.m256i_i32[6]);
                                                                            ReleasePrimitiveArrayCritical(v316.m256i_i64[1], v270, 2);
                                                                            v316.m256i_i64[3] = 2;
                                                                            v316.m256i_i64[1] = ((long)v316.m256i_u8[16]) << 48;
                                                                            v316.m256i_i64[2] = v316.m256i_i64[1];
                                                                            v271 = v316.m256i_i64[1].length;
                                                                            if (v316.m256i_i32[6] >= v271) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v272 = GetPrimitiveArrayCritical(v316.m256i_i64[1], 0);
                                                                            v316.m256i_i32[4] = *(v272 + v316.m256i_i32[6]);
                                                                            ReleasePrimitiveArrayCritical(v316.m256i_i64[1], v272, 2);
                                                                            v316.m256i_i64[3] = 3;
                                                                            v316.m256i_i64[1] = ((long)v316.m256i_u8[16]) << 40;
                                                                            v316.m256i_i64[2] = v316.m256i_i64[1];
                                                                            v273 = v316.m256i_i64[1].length;
                                                                            if (v316.m256i_i32[6] >= v273) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v274 = GetPrimitiveArrayCritical(v316.m256i_i64[1], 0);
                                                                            v316.m256i_i32[4] = *(v274 + v316.m256i_i32[6]);
                                                                            ReleasePrimitiveArrayCritical(v316.m256i_i64[1], v274, 2);
                                                                            v316.m256i_i64[3] = 4;
                                                                            v316.m256i_i64[1] = ((long)v316.m256i_u8[16]) << 32;
                                                                            v316.m256i_i64[2] = v316.m256i_i64[1];
                                                                            v275 = v316.m256i_i64[1].length;
                                                                            if (v316.m256i_i32[6] >= v275) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v276 = GetPrimitiveArrayCritical(v316.m256i_i64[1], 0);
                                                                            v316.m256i_i32[4] = *(v276 + v316.m256i_i32[6]);
                                                                            ReleasePrimitiveArrayCritical(v316.m256i_i64[1], v276, 2);
                                                                            v316.m256i_i64[3] = 5;
                                                                            v316.m256i_i64[1] = (int)(v316.m256i_i32[4] << 24);
                                                                            v316.m256i_i64[2] = v316.m256i_i64[1];
                                                                            v277 = v316.m256i_i64[1].length;
                                                                            if (v316.m256i_i32[6] >= v277) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v278 = GetPrimitiveArrayCritical(v316.m256i_i64[1], 0);
                                                                            v316.m256i_i32[4] = *(v278 + v316.m256i_i32[6]);
                                                                            ReleasePrimitiveArrayCritical(v316.m256i_i64[1], v278, 2);
                                                                            v316.m256i_i64[3] = 6;
                                                                            v316.m256i_i64[1] = v316.m256i_u8[16] << 16;
                                                                            v316.m256i_i64[2] = v316.m256i_i64[1];
                                                                            v279 = v316.m256i_i64[1].length;
                                                                            if (v316.m256i_i32[6] >= v279) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            if (v316.m256i_i32[6] < 0) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v280 = GetPrimitiveArrayCritical(v316.m256i_i64[1], 0);
                                                                            v316.m256i_i32[4] = *(v280 + v316.m256i_i32[6]);
                                                                            ReleasePrimitiveArrayCritical(v316.m256i_i64[1], v280, 2);
                                                                            v316.m256i_i64[3] = 7;
                                                                            v316.m256i_i64[1] = (int)(v316.m256i_i16[8] << 8);
                                                                            v316.m256i_i64[2] = v316.m256i_i64[1];
                                                                            v281 = v316.m256i_i64[1].length;
                                                                            if ((v316.m256i_i32[6] >= v281) || (v316.m256i_i32[6] < 0)) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            v282 = GetPrimitiveArrayCritical(v316.m256i_i64[1], 0);
                                                                            v316.m256i_i32[4] = *(v282 + v316.m256i_i32[6]);
                                                                            ReleasePrimitiveArrayCritical(v316.m256i_i64[1], v282, 2);
                                                                            v316.m256i_i64[3] = 255;
                                                                            v316.m256i_i64[1] = v316.m256i_u8[16];
                                                                            *(v316.m256i_u64[1]) = *v316.m256i_i8;
                                                                            v316.m256i_i64[0] = v316.m256i_i64[2];
                                                                            if (v321 < 0xFF) {
                                                                                v290 = v321 + 1;
        }
                                                                            if (v204 == 0) {
                                                                                // goto LABEL_325;
                                                                            }
                                                                            if ((((int)v315) >= v204.length) || (((int)v315) < 0)) {
                                                                                // goto LABEL_313;
                                                                            }
                                                                            SetLongArrayRegion(v204, (int)v315, 1, v316.m256i_i64[0], Cipher.class);
                                                                            v314 = v338;
                                                                            v315 = v341;
                                                                            if (((int)v338) >= ((int)v341)) {
                                                                                CP_.e = v204;
                                                                                v307 = new ConcurrentHashMap();
                                                                                if (v307 != 0) {
                                                                                    if (v307 == 0) {
                                                                                        // goto LABEL_325;
                                                                                    }
                                                                                    super.<init>();
                                                                                    CP_.f = v307;
                                                                                }
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (0 == 255) {
                                                                            } else {
                                                                                v211 = 0 + 1;
                                                                            }
                                                                            v315 = v338;
                                                                            v298 = v338 + 8;
                                                                            v316.m256i_i32[0] = v338 + 8;
                                                                            v216 = v339 + 1;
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
                                            v315 = v120;
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.charAt == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (v74 == 0) {
                                                // goto LABEL_325;
                                            }
                                            v314 = v74.charAt(v315);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)v314) == 255) {
                                            } else {
                                                v127 = v314 + 1;
                                            }
                                        }
                                        v320 = v127;
                                        v132 = v206 + 1;
                                        v315 = v132;
                                        v133 = (int)(((int)(v315 >>> 32)) >>> 32);
                                        v316.m256i_i32[2] = v314;
                                        v133 = v314 + v132;
                                        v316.m256i_i64[0] = v133;
                                        if (v74 == 0) {
                                            // goto LABEL_325;
                                        }
                                        v314 = v74.substring(v315);
                                        v95 = 0 + 1;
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
            // label LABEL_325:
            // label LABEL_326:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
