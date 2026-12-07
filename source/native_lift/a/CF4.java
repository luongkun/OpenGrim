package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CF4
public class CF4 {

    private CEx B; // La/CEx;
    private static int[] X; // [I
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public CF4(CEx arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef37260fc0  ((La/EF;)V)
    // lift confidence: low
    public void h(EF arg0) {
            long v10;
            long v11;
            long v18;
            long v19;
            long v29;
            long v35;
            long v36;
            long v39;
            long v41;
            long v42;
            long v48;
            long v49;
            long v53;
            long v55;
            long v56;
            long v58;
            long v65;
            long v67;
            long v72;
            long v73;
            long v78;
            long v80;
            long v83;
            long v84;
            long v87;
            long v92;
            long v93;
            long v97;
            long v98;
            long v101;
            long v103;
            long v110;
            long v115;
            long v124;
            long v126;
            long v132;
            long v135;
            long v137;
            long v138;
            long v140;
            long v144;
            long v150;
            long v153;
            long v157;
            Object[] v158 = new Object[5];
            long v159;
            Object[] v161 = new Object[9];

        v10 = CF4.a ^ 0x4EE0D1D3A801;
        v11 = CF4.a ^ 0x5AB3DE4ECCFB;
        if (Object.class == 0) {
            // goto LABEL_52;
        }
        // goto LABEL_52;
        if (arg0 == 0) {
            // goto LABEL_50;
        }
        arg0[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_52;
        }
        if (Long.class == 0) {
            // goto LABEL_52;
        }
        if (Long.class == 0) {
            // goto LABEL_52;
        }
        v18 = env;
        if (Long.valueOf == 0) {
            v36 = NativeSupport.raw(a1);
            // goto LABEL_53;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_52;
        }
        v19 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        v11[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_52;
        }
        if (CF4.class == 0) {
            // goto LABEL_52;
        }
        if (self.d == 0) {
            // goto LABEL_52;
        }
        if (self == 0) {
            // label LABEL_50:
            v35 = env;
            if (NullPointerException.class == 0) {
                v36 = NativeSupport.raw(a1);
                // goto LABEL_53;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_52:
            v36 = NativeSupport.exceptionOccurred();
            // label LABEL_53:
            v39 = env;
            if (Pl.class == 0) {
                // goto LABEL_109;
            }
            if ((NativeSupport.raw(a1, v36, Pl.class)) == 0) {
                // goto LABEL_110;
            }
            // goto LABEL_55;
        }
        v157 = self.d(v11);
        if (NativeSupport.hasException()) {
            // goto LABEL_52;
        }
        if (((int)v157) == 0) {
            return;
        }
        if (EF.class == 0) {
            // goto LABEL_149;
        }
        if (self.O == 0) {
            // goto LABEL_149;
        }
        if (arg0 == 0) {
            v137 = env;
            if (NullPointerException.class == 0) {
                v138 = NativeSupport.raw(a1);
                // goto LABEL_150;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_149:
            v138 = NativeSupport.exceptionOccurred();
            // label LABEL_150:
            v140 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_156;
            }
            if ((NativeSupport.raw(a1, v138, Pl.class)) == 0) {
                if ((v138 instanceof Pl) == 0) {
                    // goto LABEL_110;
                }
                // goto LABEL_96;
            }
            // label LABEL_55:
            if (((int)(NativeSupport.raw(90794, stack))) != 0) {
                // goto LABEL_56;
            }
            if (Object.class == 0) {
                // goto LABEL_72;
            }
            if (lookup == 0) {
                // goto LABEL_72;
            }
            v55 = Object.lookup();
            // goto LABEL_72;
            v41 = env;
            if (Class.class == 0) {
                // goto LABEL_93;
            }
            v58 = NativeSupport.raw(a1, 3, Class.class, 0);
            v41 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_93;
            }
            NativeSupport.raw(a1, v58, 0, MethodHandles.Lookup.class);
            v41 = env;
            if (String.class == 0) {
                // goto LABEL_93;
            }
            NativeSupport.raw(a1, v58, 1, String.class);
            v41 = env;
            if (MethodType.class == 0) {
                // goto LABEL_93;
            }
            NativeSupport.raw(a1, v58, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_72;
            }
            v65 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_72;
            }
            // goto LABEL_72;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_72;
            }
            v67 = env;
            if (self.findStatic == 0) {
                v56 = NativeSupport.raw(a1);
                // goto LABEL_94;
            }
            v153 = NativeSupport.raw(a1, "a");
            v55.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_72;
            }
            v72 = env;
            v73 = NativeSupport.raw(a1, 3, Class.class, 0, v153, v65);
            v72 = env;
            NativeSupport.raw(a1, v73, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_92;
            }
            v78 = env;
            if (Long.TYPE == 0) {
                v84 = NativeSupport.raw(a1);
                // goto LABEL_171;
            }
            v80 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v73[1] = v80;
            v73[2] = Long.TYPE;
            // label LABEL_92:
            // label LABEL_171:
            if ((v84 instanceof Pl) == 0) {
                v98 = env;
                // goto LABEL_111;
            }
            // goto LABEL_97;
            v72 = env;
            v144 = NativeSupport.raw(a1, 3, Object.class, 0, v73);
            v144[0] = v55;
            v144[1] = aBxes;
            v144[2] = v83;
            v150 = NewGlobalRef(InternalUtil.spreadOf());
            // label LABEL_56:
            v41 = env;
            v42 = NativeSupport.raw(a1, 3, Object.class, 0);
            v42[0] = v84;
            if (Long.class == 0) {
                // goto LABEL_72;
            }
            if (Long.class == 0) {
                // goto LABEL_72;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_72;
            }
            v48 = Long.valueOf();
            v42[1] = v48;
            if (NativeSupport.hasException()) {
                // goto LABEL_72;
            }
            v49 = Long.valueOf();
            v42[2] = v49;
            if (NativeSupport.hasException()) {
                // goto LABEL_72;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_72;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_72;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_72;
            }
            v53 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_72;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_72;
            }
            if (v53 != 0) {
                Throw();
                // label LABEL_72:
                v56 = NativeSupport.exceptionOccurred();
                // goto LABEL_94;
            }
            v135 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_72;
            v56 = NativeSupport.raw(a1);
            // label LABEL_94:
            v39 = env;
            if ((NativeSupport.raw(a1, v56, Pl.class)) != 0) {
                // label LABEL_96:
                // label LABEL_97:
                if (((int)(NativeSupport.raw(90795, stack))) == 0) {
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
                    v126[1] = aBxes;
                    v126[2] = v124;
                    v132 = NewGlobalRef(InternalUtil.spreadOf());
                }
                v87 = new Object[3];
                v87[0] = v56;
                v92 = Long.valueOf();
                v87[1] = v92;
                v93 = Long.valueOf();
                v87[2] = v93;
                v97 = InternalUtil.invokeSpread();
                if (v97 == 0) {
                    // goto LABEL_143;
                }
                v98 = env;
                // label LABEL_111:
                NativeSupport.raw(a1);
                return;
            }
            // label LABEL_110:
            v98 = env;
            // goto LABEL_111;
            // label LABEL_109:
            NativeSupport.raw(a1);
            // goto LABEL_110;
            // label LABEL_93:
            v56 = NativeSupport.raw(a1);
            // goto LABEL_94;
            // goto LABEL_92;
            v84 = NativeSupport.raw(a1);
            // goto LABEL_171;
            NativeSupport.exceptionOccurred();
            // label LABEL_156:
            // goto LABEL_110;
        }
        v157 = v97.O();
        if (NativeSupport.hasException()) {
            // goto LABEL_149;
        }
        if (v157 == 0) {
            return;
        }
        if (self == 0) {
        }
        return;
        v159 = 1;
        if (arg0 == 0) {
            // goto LABEL_143;
        }
        arg0[0] = /*value unresolved*/ null;
        v29 = Long.valueOf(CF4.a ^ 0x40FE3BBEB364);
        // [invalid target] CF4.a ^ 0x40FE3BBEB364[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_143;
        }
        if (arg0 == 0) {
            // goto LABEL_143;
        }
        if (self.B != 0) {
            self.B.d(self.K(CF4.a ^ 0x40FE3BBEB364), arg0.O(), arg0.O());
            return;
        }
        // goto LABEL_143;
    }

    // native EA: 0x46ef37262f10  ((La/EF;)V)
    // lift confidence: low
    public void O(EF arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v30;
            long v31;
            long v40;
            long v44;
            long v46;
            long v49;
            long v55;
            long v58;
            long v64;
            long v67;
            long v69;
            long v75;
            long v78;
            long v79;
            long v82;
            long v85;
            long v86;
            long v92;
            long v93;
            long v97;
            byte v98;
            long v100;
            long v101;
            long v103;
            long v106;
            long v110;
            long v112;
            long v118;
            long v119;
            long v124;
            long v126;
            long v129;
            long v130;
            long v132;
            long v134;
            long v139;
            long v140;
            long v144;
            long v145;
            long v148;
            long v150;
            long v157;
            long v162;
            long v171;
            long v173;
            long v179;
            long v182;
            long v184;
            long v190;
            long v195;
            long v199;
            long v200;
            Object[] v201 = new Object[5];
            long v202;
            long v203;

        v10 = CF4.a ^ 0x1447441E40A7;
        if (((int)(NativeSupport.raw(90802, v199))) == 0) {
            v44 = Object.lookup();
            return;
            v46 = new Class[3];
            v49 = env;
            NativeSupport.raw(a1, v46, 0, MethodHandles.Lookup.class);
            v46[1] = String.class;
            v46[2] = MethodType.class;
            v55 = MethodType.methodType();
            v203 = v44.findStatic();
            return;
            v58 = new Class[2];
            v64 = GetStaticObjectField(Long.class);
            v58[0] = v64;
            v58[1] = Long.TYPE;
            v67 = MethodType.methodType();
            v69 = new Object[3];
            v69[0] = v44;
            v69[1] = aBxes;
            v69[2] = v67;
            v199 = InternalUtil.invokeMethodHandle();
            v199 = InternalUtil.spreadOf();
            v75 = NewGlobalRef(v199);
            v199 = sub_46EF4360ED20(a1, 90802, v75);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        if (v22 != 0) {
            if (Object.class == 0) {
                // goto LABEL_82;
            }
            // goto LABEL_82;
            arg0[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_82;
            }
            if (Long.class == 0) {
                // goto LABEL_82;
            }
            if (Long.class == 0) {
                // goto LABEL_82;
            }
            v30 = env;
            if (Long.valueOf == 0) {
                v79 = NativeSupport.raw(a1);
                // goto LABEL_83;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_82;
            }
            v31 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] CF4.a ^ 0x5AB3DE4ECCFB[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_82;
            }
            if (CF4.class == 0) {
                // goto LABEL_82;
            }
            if (self.d == 0) {
                // goto LABEL_82;
            }
            v200 = self.d(CF4.a ^ 0x5AB3DE4ECCFB);
            if (((int)v200) == 0) {
                return;
            }
            // goto LABEL_31;
            // goto LABEL_82;
            v78 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_82:
            v79 = NativeSupport.exceptionOccurred();
            // goto LABEL_83;
            v79 = NativeSupport.raw(a1);
            // label LABEL_83:
            v82 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v79, Pl.class)) == 0) {
                    v98 = v79 instanceof Pl;
                    // label LABEL_129:
                    if (v98 != 0) {
                        // label LABEL_131:
                        if (((int)(NativeSupport.raw(90805, v199))) == 0) {
                            v148 = Object.lookup();
                            return;
                            v150 = new Class[3];
                            v150[0] = MethodHandles.Lookup.class;
                            v150[1] = String.class;
                            v150[2] = MethodType.class;
                            v157 = MethodType.methodType();
                            return;
                            v148.findStatic();
                            return;
                            v162 = new Class[3];
                            v162[0] = Object.class;
                            v162[1] = Long.TYPE;
                            v162[2] = Long.TYPE;
                            v171 = MethodType.methodType();
                            v173 = new Object[3];
                            v173[0] = v148;
                            v173[1] = aBxes;
                            v173[2] = v171;
                            v199 = InternalUtil.invokeMethodHandle();
                            v199 = InternalUtil.spreadOf();
                            v179 = NewGlobalRef(v199);
                            v199 = sub_46EF4360ED20(a1, 90805, v179);
                        }
                        v134 = new Object[3];
                        v134[0] = v79;
                        v139 = Long.valueOf();
                        v134[1] = v139;
                        v140 = Long.valueOf();
                        v134[2] = v140;
                        v144 = InternalUtil.invokeSpread();
                        if (v144 == 0) {
                            // label LABEL_175:
                            return;
                        }
                        v145 = env;
                        // label LABEL_173:
                        NativeSupport.raw(a1);
                        return;
                    }
                    // label LABEL_172:
                    v145 = env;
                    // goto LABEL_173;
                }
                if (((int)(NativeSupport.raw(90804, v199))) != 0) {
                    // label LABEL_86:
                    v85 = env;
                    v86 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v86[0] = v79;
                    v92 = Long.valueOf();
                    v86[1] = v92;
                    v93 = Long.valueOf();
                    v86[2] = v93;
                    v97 = InternalUtil.invokeSpread();
                    if (v97 != 0) {
                        Throw();
                    } else {
                        v182 = env;
                        if (NullPointerException.class == 0) {
                            v101 = NativeSupport.raw(a1);
                            // goto LABEL_127;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_105;
                    // goto LABEL_126;
                }
                // label LABEL_105:
                v101 = NativeSupport.exceptionOccurred();
                // label LABEL_127:
                v132 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_172;
                }
                v98 = NativeSupport.raw(a1, v101, Pl.class);
                // goto LABEL_129;
                v85 = env;
                if (Class.class == 0) {
                    // goto LABEL_126;
                }
                v103 = NativeSupport.raw(a1, 3, Class.class, 0);
                v85 = env;
                // label LABEL_126:
                v101 = NativeSupport.raw(a1);
                // goto LABEL_127;
                NativeSupport.raw(a1, v103, 2, v106);
                if (methodType == 0) {
                    // goto LABEL_105;
                }
                v110 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_105;
                }
                // goto LABEL_105;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_105;
                }
                v112 = env;
                if (self.findStatic == 0) {
                    v101 = NativeSupport.raw(a1);
                    // goto LABEL_127;
                }
                v195 = NativeSupport.raw(a1, "a");
                v100.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_105;
                }
                v118 = env;
                v119 = NativeSupport.raw(a1, 3, Class.class, 0, v195, v110, MethodHandles.Lookup.class, v199);
                v118 = env;
                NativeSupport.raw(a1, v119, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_125;
                }
                v124 = env;
                if (Long.TYPE == 0) {
                    v130 = NativeSupport.raw(a1);
                    // goto LABEL_191;
                }
                v126 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v119[1] = v126;
                v119[2] = Long.TYPE;
                // label LABEL_125:
                // label LABEL_191:
                if ((v130 instanceof Pl) == 0) {
                    v145 = env;
                    // goto LABEL_173;
                }
                // goto LABEL_131;
                v118 = env;
                v184 = NativeSupport.raw(a1, 3, Object.class, 0, v119);
                v184[0] = v100;
                v184[1] = aBxes;
                v184[2] = v129;
                v199 = InternalUtil.invokeMethodHandle();
                v199 = InternalUtil.spreadOf();
                v190 = NewGlobalRef(v199);
                v199 = sub_46EF4360ED20(a1, 90804, v190);
                // goto LABEL_86;
                // goto LABEL_125;
                v130 = NativeSupport.raw(a1);
                // goto LABEL_191;
                NativeSupport.exceptionOccurred();
            } else {
                NativeSupport.raw(a1);
            }
            // goto LABEL_172;
        }
        // label LABEL_31:
        v202 = 1;
        arg0[0] = /*value unresolved*/ null;
        v40 = Long.valueOf(CF4.a ^ 0x40FE3BBEB364);
        // [invalid target] CF4.a ^ 0x40FE3BBEB364[0] = /*value unresolved*/ null;
        if (v130.B != 0) {
            v130.B.q(self.K(CF4.a ^ 0x40FE3BBEB364));
            return;
        }
        // goto LABEL_175;
    }

    // native EA: 0x46ef37265280  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean d(Object[] arg0) {
            byte v12;
            long v15;
            long v21;
            long v26;
            long v27;
            long v28;
            long v32;
            byte v34;
            long v37;
            long v40;
            long v45;
            long v49;
            long v55;
            long v58;
            long v60;
            long v66;
            byte v68;
            long v70;
            long v72;
            long v73;
            long v79;
            long v80;
            long v84;
            long v86;
            long v87;
            long v89;
            long v90;
            long v93;
            long v96;
            long v97;
            long v103;
            long v104;
            long v108;
            long v110;
            long v111;
            long v112;
            byte v116;
            long v118;
            long v120;
            long v121;
            long v125;
            long v126;
            long v132;
            long v133;
            long v137;
            long v139;
            long v140;
            long v142;
            long v144;
            long v145;
            long v147;
            long v149;
            long v150;
            long v156;
            long v157;
            long v161;
            long v163;
            long v164;
            long v166;
            long v168;
            long v171;
            long v175;
            long v177;
            long v182;
            long v183;
            long v188;
            long v190;
            long v194;
            long v195;
            long v198;
            long v200;
            long v207;
            long v212;
            long v215;
            long v223;
            long v225;
            long v231;
            long v235;
            long v238;
            long v242;
            long v244;
            long v249;
            long v250;
            long v255;
            long v257;
            long v261;
            long v262;
            long v265;
            long v267;
            long v274;
            long v279;
            long v282;
            long v290;
            long v292;
            long v299;
            long v303;
            long v310;
            long v312;
            long v317;
            long v318;
            long v323;
            long v325;
            long v329;
            long v330;
            long v333;
            long v339;
            long v340;
            long v344;
            long v345;
            long v350;
            long v352;
            long v359;
            long v364;
            long v367;
            long v375;
            long v377;
            long v384;
            long v385;
            long v392;
            long v394;
            long v398;
            long v402;
            long v404;
            long v407;
            long v409;
            long v415;
            long v417;
            long v419;
            long v422;
            long v428;
            long v429;
            long v434;
            long v435;
            long v437;
            long v439;
            long v441;
            long v442;
            long v448;
            long v453;
            long v459;
            long v462;
            long v464;
            long v470;
            long v472;
            long v478;
            long v481;
            long v487;
            long v490;
            long v496;
            long v498;
            long v507;
            long v511;
            long v515;
            long v519;
            long v520;
            long v522;
            long v523;

        if (arg0 == 0) {
            // goto LABEL_303;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_304;
        }
        if ((arg0[1] instanceof EF) == 0) {
            // label LABEL_37:
            // goto LABEL_304;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v12 = arg0[0] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_37;
        }
        if (arg0[0] == 0) {
            // label LABEL_303:
            // label LABEL_304:
            return false;
        }
        v15 = arg0[0].longValue();
        if (((int)(NativeSupport.raw(90808, v522))) == 0) {
            v523 = Object.lookup();
            return false;
            v37 = new Class[3];
            v40 = env;
            NativeSupport.raw(a1, v37, 0, MethodHandles.Lookup.class);
            v37[1] = String.class;
            v37[2] = MethodType.class;
            v45 = MethodType.methodType();
            v523 = v523.findStatic();
            return false;
            v49 = new Class[2];
            v55 = GetStaticObjectField(Long.class);
            v49[0] = v55;
            v49[1] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v523;
            v60[1] = aBxes;
            v60[2] = v58;
            v522 = InternalUtil.invokeMethodHandle();
            v522 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v522);
            v522 = sub_46EF4360ED20(a1, 90808, v66);
        }
        v21 = new Object[2];
        v26 = Long.valueOf();
        v21[0] = v26;
        v27 = v15 ^ CF4.a;
        v28 = Long.valueOf();
        v21[1] = v28;
        v32 = InternalUtil.invokeSpread();
        return false;
        if ((v27 < 0xA837EAB158A0AA05) || (v32 == 0)) {
            if (v32 == 0) {
                // goto LABEL_71;
            }
            // label LABEL_66:
            if (arg0[1] != 0) {
                v68 = arg0[1].A();
                if (v68 == 0) {
                    return false;
                }
                // label LABEL_71:
                if (arg0[1] != 0) {
                    v70 = arg0[1].H();
                    if (v70 == 0) {
                        return false;
                    }
                    if (((int)(NativeSupport.raw(90820, v522))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_264;
                        }
                        if (lookup == 0) {
                            // goto LABEL_264;
                        }
                        v299 = Object.lookup();
                        // goto LABEL_264;
                        v384 = env;
                        if (Class.class == 0) {
                            // goto LABEL_425;
                        }
                        v385 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v384 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_425;
                        }
                        NativeSupport.raw(a1, v385, 0, MethodHandles.Lookup.class);
                        v384 = env;
                        if (String.class == 0) {
                            // goto LABEL_425;
                        }
                        NativeSupport.raw(a1, v385, 1, String.class);
                        v384 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_425;
                        }
                        NativeSupport.raw(a1, v385, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_264;
                        }
                        v392 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_264;
                        }
                        // goto LABEL_264;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_264;
                        }
                        v394 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_426;
                        }
                        v519 = NativeSupport.raw(a1, "a");
                        v523 = v299.findStatic();
                        // goto LABEL_264;
                        v384 = env;
                        if (Class.class == 0) {
                            // goto LABEL_425;
                        }
                        v398 = NativeSupport.raw(a1, 2, Class.class, 0, v519, v392, MethodHandles.Lookup.class, v522);
                        if (Long.class == 0) {
                            // goto LABEL_264;
                        }
                        v402 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_458;
                        }
                        v404 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v398[0] = v404;
                        v398[1] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_264;
                        }
                        v407 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_264;
                        }
                        v384 = env;
                        if (Object.class == 0) {
                            // label LABEL_425:
                            v87 = NativeSupport.raw(a1);
                            // goto LABEL_265;
                        }
                        v409 = NativeSupport.raw(a1, 3, Object.class, 0, v398);
                        v409[0] = v299;
                        v409[1] = "\u00d2";
                        v409[2] = v407;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_264;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_264;
                        }
                        v522 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_264;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_264;
                        }
                        v522 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_264;
                        }
                        v415 = NewGlobalRef(v522);
                        v522 = sub_46EF4360ED20(a1, 90820, v415);
                    }
                    v72 = env;
                    if (Object.class == 0) {
                        // goto LABEL_424;
                    }
                    v73 = NativeSupport.raw(a1, 2, Object.class, 0);
                    if (Long.class == 0) {
                        // goto LABEL_460;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_460;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_460;
                    }
                    v79 = Long.valueOf();
                    v73[0] = v79;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_264;
                    }
                    v80 = Long.valueOf();
                    v73[1] = v80;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_264;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_460;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_460;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_460;
                    }
                    v84 = InternalUtil.invokeSpread();
                    v86 = env;
                    if (NativeSupport.hasException()) {
                        v87 = NativeSupport.raw(a1);
                        // goto LABEL_265;
                    }
                    if ((NativeSupport.raw(a1)) != 0) {
                        // goto LABEL_264;
                    }
                    if (((int)(NativeSupport.raw(90822, v522))) != 0) {
                        // goto LABEL_380;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_460;
                    }
                    if (lookup == 0) {
                        // goto LABEL_460;
                    }
                    v439 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_264;
                    }
                    // goto LABEL_460;
                    v72 = env;
                    // label LABEL_424:
                    v435 = NativeSupport.raw(a1);
                    // goto LABEL_461;
                    NativeSupport.raw(a1, v441, 0, v442);
                    v384 = env;
                    if (String.class == 0) {
                        // goto LABEL_425;
                    }
                    NativeSupport.raw(a1, v441, 1, String.class);
                    v384 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_425;
                    }
                    NativeSupport.raw(a1, v441, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_264;
                    }
                    v448 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_264;
                    }
                    // goto LABEL_264;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_264;
                    }
                    v394 = env;
                    v520 = NativeSupport.raw(a1, "a");
                    v523 = v439.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_264;
                    }
                    if (z1.class == 0) {
                        // goto LABEL_264;
                    }
                    v384 = env;
                    v453 = NativeSupport.raw(a1, 3, Class.class, 0, v520, v448, MethodHandles.Lookup.class);
                    v384 = env;
                    NativeSupport.raw(a1, v453, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_264;
                    }
                    v402 = env;
                    v459 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v453[1] = v459;
                    v453[2] = Long.TYPE;
                    v462 = MethodType.methodType();
                    v384 = env;
                    v464 = NativeSupport.raw(a1, 3, Object.class, 0, v453);
                    v464[0] = v439;
                    v464[1] = "\u00e1";
                    v464[2] = v462;
                    v522 = InternalUtil.invokeMethodHandle();
                    v522 = InternalUtil.spreadOf();
                    v470 = NewGlobalRef(v522);
                    v522 = sub_46EF4360ED20(a1, 90822, v470);
                    // label LABEL_380:
                    v72 = env;
                    v422 = NativeSupport.raw(a1, 3, Object.class, 0, v73);
                    v422[0] = v84;
                    v428 = Long.valueOf();
                    v422[1] = v428;
                    v429 = Long.valueOf();
                    v422[2] = v429;
                    InternalUtil.invokeSpread();
                    v434 = env;
                    if (NativeSupport.hasException()) {
                        v435 = NativeSupport.raw(a1);
                        // label LABEL_461:
                        v93 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_466;
                        }
                        if ((NativeSupport.raw(a1, v435, Pl.class)) == 0) {
                            v498 = env;
                            // label LABEL_464:
                            if ((NativeSupport.raw(a1, v435, Pl.class)) == 0) {
                                // goto LABEL_467;
                            }
                            // goto LABEL_291;
                        }
                        // label LABEL_139:
                        if (((int)(NativeSupport.raw(90824, v522))) != 0) {
                            // goto LABEL_140;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_154;
                        }
                        if (lookup == 0) {
                            // goto LABEL_154;
                        }
                        v166 = Object.lookup();
                        // goto LABEL_154;
                        v149 = env;
                        if (Class.class == 0) {
                            // goto LABEL_288;
                        }
                        v303 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v149 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_288;
                        }
                        NativeSupport.raw(a1, v303, 0, MethodHandles.Lookup.class);
                        v149 = env;
                        if (String.class == 0) {
                            // goto LABEL_288;
                        }
                        NativeSupport.raw(a1, v303, 1, String.class);
                        v149 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_288;
                        }
                        NativeSupport.raw(a1, v303, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_154;
                        }
                        v310 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_154;
                        }
                        // goto LABEL_154;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_154;
                        }
                        v312 = env;
                        if (self.findStatic == 0) {
                            v164 = NativeSupport.raw(a1);
                            // goto LABEL_289;
                        }
                        v515 = NativeSupport.raw(a1, "a");
                        v166.findStatic();
                        if (NativeSupport.hasException()) {
                            // label LABEL_154:
                            v164 = NativeSupport.exceptionOccurred();
                            // goto LABEL_289;
                        }
                        v317 = env;
                        v318 = NativeSupport.raw(a1, 3, Class.class, 0, v515, v310, MethodHandles.Lookup.class);
                        v317 = env;
                        NativeSupport.raw(a1, v318, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_287;
                        }
                        v323 = env;
                        if (Long.TYPE == 0) {
                            v330 = NativeSupport.raw(a1);
                            // goto LABEL_457;
                        }
                        v325 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v318[1] = v325;
                        v318[2] = Long.TYPE;
                        // label LABEL_287:
                        // label LABEL_457:
                        v498 = env;
                        // goto LABEL_464;
                        v317 = env;
                        v490 = NativeSupport.raw(a1, 3, Object.class, 0, v318);
                        v490[0] = v166;
                        v490[1] = aBxes;
                        v490[2] = v329;
                        v522 = InternalUtil.invokeMethodHandle();
                        v522 = InternalUtil.spreadOf();
                        v496 = NewGlobalRef(v522);
                        v522 = sub_46EF4360ED20(a1, 90824, v496);
                        // label LABEL_140:
                        v149 = env;
                        v150 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v150[0] = v330;
                        if (Long.class == 0) {
                            // goto LABEL_154;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_154;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_154;
                        }
                        v156 = Long.valueOf();
                        v150[1] = v156;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_154;
                        }
                        v157 = Long.valueOf();
                        v150[2] = v157;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_154;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_154;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_154;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_154;
                        }
                        v161 = InternalUtil.invokeSpread();
                        v163 = env;
                        if (NativeSupport.hasException()) {
                            v164 = NativeSupport.raw(a1);
                            // goto LABEL_289;
                        }
                        if ((NativeSupport.raw(a1)) != 0) {
                            // goto LABEL_154;
                        }
                        if (v161 != 0) {
                            Throw(v161);
                            // goto LABEL_154;
                        }
                        v437 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_154;
                        v164 = NativeSupport.raw(a1);
                        // label LABEL_289:
                        v147 = env;
                        if ((NativeSupport.raw(a1, v164, Pl.class)) != 0) {
                            // label LABEL_291:
                            if (((int)(NativeSupport.raw(90825, v522))) != 0) {
                                // goto LABEL_292;
                            }
                            v350 = Object.lookup();
                            return false;
                            v352 = new Class[3];
                            v352[0] = MethodHandles.Lookup.class;
                            v352[1] = String.class;
                            v352[2] = MethodType.class;
                            v359 = MethodType.methodType();
                            return false;
                            v350.findStatic();
                            return false;
                            v364 = new Class[3];
                            v367 = env;
                            NativeSupport.raw(a1, v364, 0, Object.class);
                            v364[1] = Long.TYPE;
                            v364[2] = Long.TYPE;
                            v375 = MethodType.methodType();
                            v377 = new Object[3];
                            v377[0] = v350;
                            v377[1] = aBxes;
                            v377[2] = v375;
                            v522 = InternalUtil.invokeMethodHandle();
                            v522 = InternalUtil.spreadOf();
                            v231 = NewGlobalRef(v522);
                            // label LABEL_336:
                            v522 = sub_46EF4360ED20(a1, 90825, v231);
                            // goto LABEL_292;
                        }
                        // label LABEL_467:
                        v345 = env;
                        // goto LABEL_468;
                        // label LABEL_307:
                        NativeSupport.raw(a1);
                        // goto LABEL_467;
                        // label LABEL_288:
                        v164 = NativeSupport.raw(a1);
                        // goto LABEL_289;
                        // goto LABEL_287;
                        v330 = NativeSupport.raw(a1);
                        // goto LABEL_457;
                        // label LABEL_374:
                        v344 = NativeSupport.exceptionOccurred();
                        // goto LABEL_302;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        return false;
                    }
                    // label LABEL_460:
                    v435 = NativeSupport.exceptionOccurred();
                    // goto LABEL_461;
                    // goto LABEL_424;
                    // goto LABEL_264;
                    // goto LABEL_425;
                    // label LABEL_264:
                    v87 = NativeSupport.exceptionOccurred();
                    // goto LABEL_265;
                    // label LABEL_458:
                    v87 = NativeSupport.raw(a1);
                    // label LABEL_265:
                    v93 = env;
                    if ((NativeSupport.raw(a1, v87, Pl.class)) == 0) {
                        if ((v87 instanceof Pl) == 0) {
                            // goto LABEL_467;
                        }
                        // goto LABEL_291;
                    }
                    // goto LABEL_139;
                    // label LABEL_466:
                    NativeSupport.raw(a1);
                    // goto LABEL_467;
                    // goto LABEL_425;
                    // label LABEL_426:
                    v87 = NativeSupport.raw(a1);
                    // goto LABEL_265;
                } else {
                    v144 = env;
                    if (NullPointerException.class == 0) {
                        v145 = NativeSupport.raw(a1);
                        // goto LABEL_137;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                v145 = NativeSupport.exceptionOccurred();
                // label LABEL_137:
                v147 = env;
                if (Pl.class == 0) {
                    // goto LABEL_307;
                }
                if ((NativeSupport.raw(a1, v145, Pl.class)) == 0) {
                    // goto LABEL_467;
                }
                // goto LABEL_139;
            } else {
                v120 = env;
                if (NullPointerException.class == 0) {
                    v121 = NativeSupport.raw(a1);
                    // label LABEL_114:
                    v93 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_466;
                    }
                    if ((NativeSupport.raw(a1, v121, Pl.class)) == 0) {
                        if ((v121 instanceof Pl) == 0) {
                            // goto LABEL_467;
                        }
                        // goto LABEL_232;
                    }
                    if (((int)(NativeSupport.raw(90815, v522))) != 0) {
                        // goto LABEL_117;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_133;
                    }
                    if (lookup == 0) {
                        // goto LABEL_133;
                    }
                    v142 = Object.lookup();
                    // goto LABEL_133;
                    v125 = env;
                    if (Class.class == 0) {
                        // goto LABEL_229;
                    }
                    v235 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v125 = env;
                    // label LABEL_229:
                    v140 = NativeSupport.raw(a1);
                    // goto LABEL_230;
                    NativeSupport.raw(a1, v235, 2, v238);
                    if (methodType == 0) {
                        // goto LABEL_133;
                    }
                    v242 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_133;
                    }
                    // goto LABEL_133;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_133;
                    }
                    v244 = env;
                    if (self.findStatic == 0) {
                        v140 = NativeSupport.raw(a1);
                        // goto LABEL_230;
                    }
                    v511 = NativeSupport.raw(a1, "a");
                    v142.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_133;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_374;
                    }
                    v249 = env;
                    v250 = NativeSupport.raw(a1, 3, Class.class, 0, v511, v242, MethodHandles.Lookup.class, v522);
                    v249 = env;
                    NativeSupport.raw(a1, v250, 0, Object.class);
                    if (Long.class == 0) {
                        // label LABEL_228:
                        v262 = NativeSupport.exceptionOccurred();
                        // goto LABEL_447;
                    }
                    v255 = env;
                    if (Long.TYPE == 0) {
                        v262 = NativeSupport.raw(a1);
                        // goto LABEL_447;
                    }
                    v257 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v250[1] = v257;
                    v250[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_228;
                    }
                    v261 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_228;
                    }
                    v249 = env;
                    v481 = NativeSupport.raw(a1, 3, Object.class, 0, v250);
                    v481[0] = v142;
                    v481[1] = aBxes;
                    v481[2] = v261;
                    v522 = InternalUtil.invokeMethodHandle();
                    v522 = InternalUtil.spreadOf();
                    v487 = NewGlobalRef(v522);
                    v522 = sub_46EF4360ED20(a1, 90815, v487);
                    // label LABEL_117:
                    v125 = env;
                    v126 = NativeSupport.raw(a1, 3, Object.class, 0, v21);
                    v126[0] = v121;
                    v132 = Long.valueOf();
                    v126[1] = v132;
                    v133 = Long.valueOf();
                    v126[2] = v133;
                    v137 = InternalUtil.invokeSpread();
                    v139 = env;
                    if (NativeSupport.hasException()) {
                        v140 = NativeSupport.raw(a1);
                        // label LABEL_230:
                        v147 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_307;
                        }
                        if ((NativeSupport.raw(a1, v140, Pl.class)) == 0) {
                            // goto LABEL_467;
                        }
                        // goto LABEL_232;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (v137 != 0) {
                            Throw(v137);
                        } else {
                            v419 = env;
                            if (NullPointerException.class == 0) {
                                v140 = NativeSupport.raw(a1);
                                // goto LABEL_230;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                    }
                    // label LABEL_133:
                    v140 = NativeSupport.exceptionOccurred();
                    // goto LABEL_230;
                    // goto LABEL_229;
                    // goto LABEL_228;
                    v262 = NativeSupport.raw(a1);
                    // label LABEL_447:
                    if ((v262 instanceof Pl) == 0) {
                        // goto LABEL_467;
                    }
                    // label LABEL_232:
                    if (((int)(NativeSupport.raw(90817, v522))) == 0) {
                        v265 = Object.lookup();
                        return false;
                        v267 = new Class[3];
                        v267[0] = MethodHandles.Lookup.class;
                        v267[1] = String.class;
                        v267[2] = MethodType.class;
                        v274 = MethodType.methodType();
                        return false;
                        v265.findStatic();
                        return false;
                        v279 = new Class[3];
                        v282 = env;
                        NativeSupport.raw(a1, v279, 0, Object.class);
                        v279[1] = Long.TYPE;
                        v279[2] = Long.TYPE;
                        v290 = MethodType.methodType();
                        v292 = new Object[3];
                        v292[0] = v265;
                        v292[1] = aBxes;
                        v292[2] = v290;
                        v522 = InternalUtil.invokeMethodHandle();
                        v522 = InternalUtil.spreadOf();
                        v231 = NewGlobalRef(v522);
                        // goto LABEL_336;
                    }
                    // goto LABEL_292;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v121 = NativeSupport.exceptionOccurred();
            // goto LABEL_114;
        }
        if (EF.class == 0) {
            // goto LABEL_90;
        }
        if (self.P == 0) {
            // goto LABEL_90;
        }
        if (arg0[1] != 0) {
            v34 = arg0[1].P();
            if (v34 == 0) {
                return false;
            }
            // goto LABEL_66;
            // goto LABEL_90;
        }
        v89 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_90:
        v90 = NativeSupport.exceptionOccurred();
        // goto LABEL_91;
        v90 = NativeSupport.raw(a1);
        // label LABEL_91:
        v93 = env;
        if (Pl.class == 0) {
            // goto LABEL_466;
        }
        if ((NativeSupport.raw(a1, v90, Pl.class)) != 0) {
            if (((int)(NativeSupport.raw(90812, v522))) != 0) {
                // goto LABEL_94;
            }
            if (Object.class == 0) {
                // goto LABEL_110;
            }
            if (lookup == 0) {
                // goto LABEL_110;
            }
            v118 = Object.lookup();
            // goto LABEL_110;
            v96 = env;
            if (Class.class == 0) {
                // goto LABEL_176;
            }
            v168 = NativeSupport.raw(a1, 3, Class.class, 0);
            v96 = env;
            // label LABEL_176:
            v111 = NativeSupport.raw(a1);
            // goto LABEL_177;
            NativeSupport.raw(a1, v168, 2, v171);
            if (methodType == 0) {
                // goto LABEL_110;
            }
            v175 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            // goto LABEL_110;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_110;
            }
            v177 = env;
            if (self.findStatic == 0) {
                v111 = NativeSupport.raw(a1);
                // goto LABEL_177;
            }
            v507 = NativeSupport.raw(a1, "a");
            v118.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            if (Pl.class == 0) {
                // goto LABEL_374;
            }
            v182 = env;
            v183 = NativeSupport.raw(a1, 3, Class.class, 0, v507, v175, MethodHandles.Lookup.class, v522);
            v182 = env;
            NativeSupport.raw(a1, v183, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_175;
            }
            v188 = env;
            if (Long.TYPE == 0) {
                v195 = NativeSupport.raw(a1);
                // goto LABEL_438;
            }
            v190 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v183[1] = v190;
            v183[2] = Long.TYPE;
            // label LABEL_175:
            // label LABEL_438:
            v112 = env;
            // goto LABEL_106;
            v182 = env;
            v472 = NativeSupport.raw(a1, 3, Object.class, 0, v183);
            v472[0] = v118;
            v472[1] = aBxes;
            v472[2] = v194;
            v522 = InternalUtil.invokeMethodHandle();
            v522 = InternalUtil.spreadOf();
            v478 = NewGlobalRef(v522);
            v522 = sub_46EF4360ED20(a1, 90812, v478);
            // label LABEL_94:
            v96 = env;
            v97 = NativeSupport.raw(a1, 3, Object.class, 0, v21);
            v97[0] = v195;
            v103 = Long.valueOf();
            v97[1] = v103;
            v104 = Long.valueOf();
            v97[2] = v104;
            v108 = InternalUtil.invokeSpread();
            v110 = env;
            if (NativeSupport.hasException()) {
                v111 = NativeSupport.raw(a1);
                // label LABEL_177:
                v147 = env;
                if (Pl.class == 0) {
                    // goto LABEL_307;
                }
                v116 = NativeSupport.raw(a1, v111, Pl.class);
                // goto LABEL_179;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v108 != 0) {
                    Throw(v108);
                } else {
                    v417 = env;
                    if (NullPointerException.class == 0) {
                        v111 = NativeSupport.raw(a1);
                        // goto LABEL_177;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_110:
            v111 = NativeSupport.exceptionOccurred();
            // goto LABEL_177;
            // goto LABEL_176;
            // goto LABEL_175;
            v195 = NativeSupport.raw(a1);
            // goto LABEL_438;
        }
        v112 = env;
        // label LABEL_106:
        v116 = NativeSupport.raw(a1, v111, Pl.class);
        // label LABEL_179:
        if (v116 == 0) {
            // goto LABEL_467;
        }
        if (((int)(NativeSupport.raw(90814, v522))) == 0) {
            v198 = Object.lookup();
            return false;
            v200 = new Class[3];
            v200[0] = MethodHandles.Lookup.class;
            v200[1] = String.class;
            v200[2] = MethodType.class;
            v207 = MethodType.methodType();
            return false;
            v198.findStatic();
            return false;
            v212 = new Class[3];
            v215 = env;
            NativeSupport.raw(a1, v212, 0, Object.class);
            v212[1] = Long.TYPE;
            v212[2] = Long.TYPE;
            v223 = MethodType.methodType();
            v225 = new Object[3];
            v225[0] = v198;
            v225[1] = aBxes;
            v225[2] = v223;
            v522 = InternalUtil.invokeMethodHandle();
            v522 = InternalUtil.spreadOf();
            v231 = NewGlobalRef(v522);
            // goto LABEL_336;
        }
        // label LABEL_292:
        v333 = new Object[3];
        v333[0] = v111;
        v339 = Long.valueOf();
        v333[1] = v339;
        v340 = Long.valueOf();
        v333[2] = v340;
        v344 = InternalUtil.invokeSpread();
        if (v344 != 0) {
            // label LABEL_302:
            v345 = env;
            // label LABEL_468:
            NativeSupport.raw(a1, v344);
            return false;
        }
        // goto LABEL_303;
    }

    // native EA: 0x46ef3726a710  (([Ljava/lang/Object;)La/wk;)
    // lift confidence: low
    private wk K(Object[] arg0) {
            byte v7;
            long v10;
            long v16;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            long v35;
            long v40;
            long v41;
            long v45;
            long v47;
            long v53;
            long v54;
            long v58;
            long v60;
            long v66;
            long v67;
            long v71;
            long v76;
            long v78;
            long v81;
            long v86;
            long v92;
            long v98;
            long v101;
            long v103;
            long v109;
            long v112;
            long v115;
            long v120;
            long v123;
            long v129;
            long v132;
            long v134;
            long v138;
            long v141;
            long v144;
            long v149;
            long v152;
            long v155;
            long v163;
            long v165;
            long v169;
            long v172;
            long v175;
            long v180;
            long v183;
            long v186;
            long v194;
            long v196;
            long v200;
            byte v203;
            long v220;
            long v221;
            long v222;
            long v223;
            long v224;
            long v229;
            long v232;
            long v233;

        v229 = 0;
        if (arg0 == 0) {
            // goto LABEL_175;
        }
        if (arg0.length <= 0) {
            // label LABEL_58:
            // goto LABEL_176;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // goto LABEL_179;
        }
        if (arg0[0] == 0) {
            // goto LABEL_175;
        }
        v10 = arg0[0].longValue();
        v16 = new wk();
        if (v16 == 0) {
            return null;
        }
        v229 = Qo.h();
        v21 = v10 ^ CF4.a;
        if (((int)(NativeSupport.raw(90835, v220))) == 0) {
            v76 = Object.lookup();
            return null;
            v78 = new Class[3];
            v81 = env;
            NativeSupport.raw(a1, v78, 0, MethodHandles.Lookup.class);
            v78[1] = String.class;
            v78[2] = MethodType.class;
            v86 = MethodType.methodType();
            v222 = v76.findStatic();
            return null;
            v92 = new Class[2];
            v98 = GetStaticObjectField(Long.class);
            v92[0] = v98;
            v92[1] = Long.TYPE;
            v101 = MethodType.methodType();
            v103 = new Object[3];
            v103[0] = v76;
            v103[1] = aBxes;
            v103[2] = v101;
            v220 = InternalUtil.invokeMethodHandle();
            v220 = InternalUtil.spreadOf();
            v109 = NewGlobalRef(v220);
            v220 = sub_46EF4360ED20(a1, 90835, v109);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = Long.valueOf();
        v23[1] = v29;
        v33 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(90836, v220))) == 0) {
            v223 = Object.lookup();
            return null;
            v112 = new Class[3];
            v115 = env;
            NativeSupport.raw(a1, v112, 0, MethodHandles.Lookup.class);
            v112[1] = String.class;
            v112[2] = MethodType.class;
            v120 = MethodType.methodType();
            return null;
            v221 = v223.findStatic();
            v123 = new Class[2];
            v129 = GetStaticObjectField(Long.class);
            v123[0] = v129;
            v123[1] = Long.TYPE;
            v132 = MethodType.methodType();
            v134 = new Object[3];
            v134[0] = v223;
            v134[1] = "\u00d2";
            v134[2] = v132;
            v220 = InternalUtil.invokeMethodHandle();
            v220 = InternalUtil.spreadOf();
            v138 = NewGlobalRef(v220);
            v220 = sub_46EF4360ED20(a1, 90836, v138);
        }
        v35 = new Object[2];
        v40 = Long.valueOf();
        v35[0] = v40;
        v41 = Long.valueOf();
        v35[1] = v41;
        v45 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(90838, v220))) == 0) {
            v223 = Object.lookup();
            v141 = new Class[3];
            v144 = env;
            NativeSupport.raw(a1, v141, 0, MethodHandles.Lookup.class);
            v141[1] = String.class;
            v141[2] = MethodType.class;
            v149 = MethodType.methodType();
            v221 = v223.findStatic();
            v152 = new Class[3];
            v155 = env;
            NativeSupport.raw(a1, v152, 0, Object.class);
            v152[1] = Long.TYPE;
            v152[2] = Long.TYPE;
            v163 = MethodType.methodType();
            v165 = new Object[3];
            v165[0] = v223;
            v165[1] = "\u00e1";
            v165[2] = v163;
            v220 = InternalUtil.invokeMethodHandle();
            v220 = InternalUtil.spreadOf();
            v169 = NewGlobalRef(v220);
            v220 = sub_46EF4360ED20(a1, 90838, v169);
        }
        v47 = new Object[3];
        v47[0] = v45;
        v53 = Long.valueOf();
        v47[1] = v53;
        v54 = Long.valueOf();
        v47[2] = v54;
        v58 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(90839, v220))) == 0) {
            v223 = Object.lookup();
            v172 = new Class[3];
            v175 = env;
            NativeSupport.raw(a1, v172, 0, MethodHandles.Lookup.class);
            v172[1] = String.class;
            v172[2] = MethodType.class;
            v180 = MethodType.methodType();
            v224 = v223.findStatic();
            v183 = new Class[3];
            v186 = env;
            NativeSupport.raw(a1, v183, 0, Object.class);
            v183[1] = Long.TYPE;
            v183[2] = Long.TYPE;
            v194 = MethodType.methodType();
            v196 = new Object[3];
            v196[0] = v223;
            v196[1] = "\u00e1";
            v196[2] = v194;
            v220 = InternalUtil.invokeMethodHandle();
            v220 = InternalUtil.spreadOf();
            v200 = NewGlobalRef(v220);
            v220 = sub_46EF4360ED20(a1, 90839, v200);
        }
        v60 = new Object[3];
        v60[0] = v58;
        v66 = Long.valueOf();
        v60[1] = v66;
        v67 = Long.valueOf();
        v60[2] = v67;
        v71 = InternalUtil.invokeSpread();
        v233 = 1;
        if (arg0.length <= 1) {
            // goto LABEL_58;
        }
        v203 = arg0[1] instanceof EF;
        if (v203 == 0) {
            // label LABEL_179:
            // label LABEL_176:
            return null;
        }
        if (arg0[1] == 0) {
            // label LABEL_175:
            // goto LABEL_176;
        }
        v232 = arg0[1].H();
        super.<init>(v229);
    }

    // native EA: 0x46ef3726cda0  ((JLa/zz;)V)
    // lift confidence: medium
    private void Z(long arg0, zz arg1) {
            long v11;
            long v12;
            long v14;
            long v19;
            long v20;
            long v24;
            long v26;
            long v32;
            long v33;
            long v37;
            long v39;
            long v43;
            long v47;
            long v51;
            long v55;
            long v58;
            long v63;
            long v67;
            long v73;
            long v76;
            long v78;
            long v84;
            long v87;
            long v90;
            long v95;
            long v98;
            long v101;
            long v109;
            long v111;
            long v115;
            long v121;
            long v137;
            long v142;
            long v145;
            long v148;
            long v154;
            long v157;
            long v161;
            long v168;
            long v170;
            long v174;
            long v187;
            long v188;
            long v189;
            long v190;
            long v191;
            long v192;
            long v193;
            long v195;
            long v197;
            long v198;
            long v199;

        v11 = arg0 ^ CF4.a;
        v12 = v11 ^ 0x5EFEEA9A4F28;
        v199 = 48;
        v198 = ((int)v11) ^ 0x4F28;
        if (((int)(NativeSupport.raw(90826, v190))) == 0) {
            v189 = Object.lookup();
            return;
            v55 = new Class[3];
            v58 = env;
            NativeSupport.raw(a1, v55, 0, MethodHandles.Lookup.class);
            v55[1] = String.class;
            v55[2] = MethodType.class;
            v63 = MethodType.methodType();
            v189 = v189.findStatic();
            return;
            v67 = new Class[2];
            v73 = GetStaticObjectField(Long.class);
            v67[0] = v73;
            v67[1] = Long.TYPE;
            v76 = MethodType.methodType();
            v78 = new Object[3];
            v78[0] = v189;
            v78[1] = aBxes;
            v78[2] = v76;
            v190 = InternalUtil.invokeMethodHandle();
            v190 = InternalUtil.spreadOf();
            v84 = NewGlobalRef(v190);
            v190 = sub_46EF4360ED20(a1, 90826, v84);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(90827, v190))) == 0) {
            v189 = Object.lookup();
            v87 = new Class[3];
            v90 = env;
            NativeSupport.raw(a1, v87, 0, MethodHandles.Lookup.class);
            v87[1] = String.class;
            v87[2] = MethodType.class;
            v95 = MethodType.methodType();
            v187 = v189.findStatic();
            v98 = new Class[3];
            v101 = env;
            NativeSupport.raw(a1, v98, 0, Object.class);
            v98[1] = Long.TYPE;
            v98[2] = Long.TYPE;
            v109 = MethodType.methodType();
            v111 = new Object[3];
            v111[0] = v189;
            v111[1] = "\u00e1";
            v111[2] = v109;
            v190 = InternalUtil.invokeMethodHandle();
            v190 = InternalUtil.spreadOf();
            v115 = NewGlobalRef(v190);
            v190 = sub_46EF4360ED20(a1, 90827, v115);
        }
        v26 = new Object[3];
        v26[0] = v24;
        v32 = Long.valueOf();
        v26[1] = v32;
        v33 = Long.valueOf();
        v26[2] = v33;
        v37 = InternalUtil.invokeSpread();
        v197 = v12 >> 16;
        v198 = (int)v12;
        if (((int)(NativeSupport.raw(90828, v190))) == 0) {
            v189 = Object.lookup();
            v121 = env;
            v188 = NativeSupport.raw(a1, Void.class);
            v195 = new Class[0];
            v195 = MethodType.methodType();
            v192 = new Class[3];
            v192[0] = Long.TYPE;
            v192[1] = Character.TYPE;
            v192[2] = zz.class;
            v137 = MethodType.methodType();
            v187 = MethodHandleNatives.linkMethodHandleConstant();
            v142 = new Class[0];
            v193 = MethodType.methodType();
            v145 = new Class[6];
            v148 = env;
            NativeSupport.raw(a1, v145, 0, MethodHandles.Lookup.class);
            v145[1] = String.class;
            v145[2] = MethodType.class;
            v145[3] = MethodType.class;
            v145[4] = MethodHandle.class;
            v145[5] = MethodType.class;
            v154 = MethodType.methodType();
            v191 = v189.findStatic();
            v157 = new Class[3];
            v161 = env;
            NativeSupport.raw(a1, v157, 0, Long.TYPE);
            v157[1] = Character.TYPE;
            v157[2] = zz.class;
            v168 = MethodType.methodType();
            v170 = new Object[6];
            v170[0] = v189;
            v170[1] = "run";
            v170[2] = v168;
            v170[3] = v195;
            v170[4] = v187;
            v170[5] = v193;
            v190 = InternalUtil.invokeMethodHandle();
            v190 = InternalUtil.spreadOf();
            v174 = NewGlobalRef(v190);
            v190 = sub_46EF4360ED20(a1, 90828, v174);
        }
        v39 = new Object[3];
        v43 = Long.valueOf();
        v39[0] = v43;
        v47 = Character.valueOf();
        v39[1] = v47;
        v39[2] = arg1;
        v51 = InternalUtil.invokeSpread();
        if (v37 != 0) {
            v37.execute(v51);
        }
    }

    // native EA: 0x46ef3726efd0  ((JLa/CS;)V)
    // lift confidence: medium
    private void L(long arg0, CS arg1) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v25;
            long v31;
            long v32;
            long v36;
            long v38;
            long v42;
            long v46;
            long v49;
            long v51;
            long v54;
            long v60;
            long v63;
            long v69;
            long v72;
            long v74;
            long v80;
            long v83;
            long v86;
            long v91;
            long v94;
            long v97;
            long v105;
            long v107;
            long v111;
            long v117;
            long v126;
            long v129;
            long v135;
            long v140;
            long v145;
            long v148;
            long v155;
            long v161;
            long v168;
            long v170;
            long v174;
            long v186;
            long v187;
            long v188;
            long v189;
            long v190;
            long v192;
            long v193;
            long v196;

        v11 = arg0 ^ CF4.a;
        if (((int)(NativeSupport.raw(90829, v186))) == 0) {
            v49 = Object.lookup();
            return;
            v51 = new Class[3];
            v54 = env;
            NativeSupport.raw(a1, v51, 0, MethodHandles.Lookup.class);
            v51[1] = String.class;
            v51[2] = MethodType.class;
            v60 = MethodType.methodType();
            v189 = v49.findStatic();
            return;
            v63 = new Class[2];
            v69 = GetStaticObjectField(Long.class);
            v63[0] = v69;
            v63[1] = Long.TYPE;
            v72 = MethodType.methodType();
            v74 = new Object[3];
            v74[0] = v49;
            v74[1] = aBxes;
            v74[2] = v72;
            v186 = InternalUtil.invokeMethodHandle();
            v186 = InternalUtil.spreadOf();
            v80 = NewGlobalRef(v186);
            v186 = sub_46EF4360ED20(a1, 90829, v80);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(90830, v186))) == 0) {
            v189 = Object.lookup();
            return;
            v83 = new Class[3];
            v86 = env;
            NativeSupport.raw(a1, v83, 0, MethodHandles.Lookup.class);
            v83[1] = String.class;
            v83[2] = MethodType.class;
            v91 = MethodType.methodType();
            return;
            v188 = v189.findStatic();
            return;
            v94 = new Class[3];
            v97 = env;
            NativeSupport.raw(a1, v94, 0, Object.class);
            v94[1] = Long.TYPE;
            v94[2] = Long.TYPE;
            v105 = MethodType.methodType();
            v107 = new Object[3];
            v107[0] = v189;
            v107[1] = "\u00e1";
            v107[2] = v105;
            v186 = InternalUtil.invokeMethodHandle();
            v186 = InternalUtil.spreadOf();
            v111 = NewGlobalRef(v186);
            v186 = sub_46EF4360ED20(a1, 90830, v111);
        }
        v25 = new Object[3];
        v25[0] = v23;
        v31 = Long.valueOf();
        v25[1] = v31;
        v32 = Long.valueOf();
        v25[2] = v32;
        v36 = InternalUtil.invokeSpread();
        v196 = v11 ^ 0x5404A10E6E24;
        if (((int)(NativeSupport.raw(90831, v186))) == 0) {
            v189 = Object.lookup();
            v117 = env;
            v187 = NativeSupport.raw(a1, Void.class);
            v192 = new Class[0];
            v192 = MethodType.methodType();
            v126 = new Class[2];
            v129 = env;
            NativeSupport.raw(a1, v126, 0, CS.class);
            v126[1] = Long.TYPE;
            v135 = MethodType.methodType();
            v188 = MethodHandleNatives.linkMethodHandleConstant();
            v140 = new Class[0];
            v193 = MethodType.methodType();
            v145 = new Class[6];
            v148 = env;
            NativeSupport.raw(a1, v145, 0, MethodHandles.Lookup.class);
            v145[1] = String.class;
            v145[2] = MethodType.class;
            v145[3] = MethodType.class;
            v145[4] = MethodHandle.class;
            v145[5] = MethodType.class;
            v155 = MethodType.methodType();
            v190 = v189.findStatic();
            v161 = new Class[2];
            v161[0] = CS.class;
            v161[1] = Long.TYPE;
            v168 = MethodType.methodType();
            v170 = new Object[6];
            v170[0] = v189;
            v170[1] = "run";
            v170[2] = v168;
            v170[3] = v192;
            v170[4] = v188;
            v170[5] = v193;
            v186 = InternalUtil.invokeMethodHandle();
            v186 = InternalUtil.spreadOf();
            v174 = NewGlobalRef(v186);
            v186 = sub_46EF4360ED20(a1, 90831, v174);
        }
        v38 = new Object[2];
        v38[0] = arg1;
        v42 = Long.valueOf();
        v38[1] = v42;
        v46 = InternalUtil.invokeSpread();
        if (v36 != 0) {
            v36.execute(v46);
        }
    }

    // native EA: 0x46ef37270fa0  ((La/CS;J)V)
    // lift confidence: low
    private static void lambda$handleRemotePingRemoved$0(CS arg0, long arg1) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v24;
            long v25;
            long v31;
            long v32;
            long v34;
            long v36;
            long v38;
            long v39;
            long v45;
            long v46;
            long v50;
            long v52;
            long v53;
            long v59;
            long v60;
            long v66;
            long v67;
            long v73;
            long v74;
            long v78;
            long v80;
            long v86;
            long v87;
            long v91;
            long v96;
            long v101;
            long v102;
            long v106;
            long v109;
            long v111;
            long v118;
            long v123;
            long v131;
            long v133;
            long v139;
            long v141;
            long v146;
            long v147;
            long v151;
            long v156;
            long v158;
            long v165;
            long v170;
            long v178;
            long v180;
            long v186;
            long v188;
            long v189;
            long v190;
            long v192;
            long v193;
            long v196;
            long v197;
            long v203;
            long v204;
            long v208;
            long v210;
            long v211;
            long v213;
            long v214;
            long v221;
            long v223;
            long v227;
            long v231;
            long v234;
            long v237;
            long v239;
            long v245;
            long v247;
            long v250;
            long v254;
            long v256;
            long v262;
            long v263;
            long v268;
            long v270;
            long v273;
            long v274;
            long v277;
            long v282;
            long v283;
            long v287;
            long v289;
            long v291;
            long v298;
            long v303;
            long v312;
            long v314;
            long v320;
            long v324;
            long v325;
            long v327;
            long v328;
            long v332;
            long v333;
            long v335;
            long v341;
            long v343;
            long v347;
            long v352;
            long v353;
            long v357;
            long v359;
            long v365;
            long v367;
            long v370;
            long v371;
            long v378;
            long v380;
            long v384;
            long v389;
            long v392;
            long v395;
            long v397;
            long v403;
            long v405;
            long v411;
            long v415;
            long v416;
            long v418;
            long v420;
            long v427;
            long v432;
            long v439;
            long v442;
            long v444;
            long v450;
            long v452;
            long v459;
            long v461;
            long v465;
            long v469;
            long v472;
            long v475;
            long v477;
            long v483;
            long v486;
            long v488;
            long v495;
            long v501;
            long v509;
            long v511;
            long v517;
            long v519;
            long v522;
            long v524;
            long v531;
            long v536;
            long v545;
            long v547;
            long v559;
            long v560;
            long v563;
            long v565;
            long v566;
            long v567;
            long v571;
            long v572;
            long v573;
            long v574;
            long v575;
            long v576;
            long v577;

        v10 = CF4.a ^ arg1;
        if (((int)(NativeSupport.raw(90832, v571))) == 0) {
            v156 = Object.lookup();
            return;
            v158 = new Class[3];
            v158[0] = MethodHandles.Lookup.class;
            v158[1] = String.class;
            v158[2] = MethodType.class;
            v165 = MethodType.methodType();
            v577 = v156.findStatic();
            return;
            v170 = new Class[2];
            v170[0] = Long.TYPE;
            v170[1] = Long.TYPE;
            v178 = MethodType.methodType();
            v180 = new Object[3];
            v180[0] = v156;
            v180[1] = aBxes;
            v180[2] = v178;
            v571 = InternalUtil.invokeMethodHandle();
            v571 = InternalUtil.spreadOf();
            v186 = NewGlobalRef(v571);
            v571 = sub_46EF4360ED20(a1, 90832, v186);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(90833, v571))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_185;
            }
            if (lookup == 0) {
                // goto LABEL_185;
            }
            v188 = Object.lookup();
            // goto LABEL_185;
            v213 = env;
            if (Class.class == 0) {
                // goto LABEL_235;
            }
            v214 = NativeSupport.raw(a1, 3, Class.class, 0);
            v213 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_235;
            }
            NativeSupport.raw(a1, v214, 0, MethodHandles.Lookup.class);
            v213 = env;
            if (String.class == 0) {
                // goto LABEL_235;
            }
            NativeSupport.raw(a1, v214, 1, String.class);
            v213 = env;
            if (MethodType.class == 0) {
                // goto LABEL_235;
            }
            NativeSupport.raw(a1, v214, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_185;
            }
            v221 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_185;
            }
            // goto LABEL_185;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_185;
            }
            v223 = env;
            if (self.findStatic == 0) {
                v189 = NativeSupport.raw(a1);
                // goto LABEL_186;
            }
            v559 = NativeSupport.raw(a1, "a");
            v576 = v188.findStatic();
            // goto LABEL_185;
            v213 = env;
            if (Class.class == 0) {
                // goto LABEL_235;
            }
            v227 = NativeSupport.raw(a1, 2, Class.class, 0, v559, v221, MethodHandles.Lookup.class, v571);
            if (Long.class == 0) {
                // goto LABEL_185;
            }
            v231 = env;
            if (Long.TYPE == 0) {
                v189 = NativeSupport.raw(a1);
                // goto LABEL_186;
            }
            v234 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v227[0] = v234;
            v227[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_185;
            }
            v237 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_185;
            }
            v213 = env;
            if (Object.class == 0) {
                // label LABEL_235:
                v189 = NativeSupport.raw(a1);
                // goto LABEL_186;
            }
            v239 = NativeSupport.raw(a1, 3, Object.class, 0, v227);
            v239[0] = v188;
            v239[1] = "\u00d2";
            v239[2] = v237;
            // label LABEL_185:
            v189 = NativeSupport.exceptionOccurred();
            // label LABEL_186:
            v192 = env;
            if (Pl.class == 0) {
                // goto LABEL_519;
            }
            if ((NativeSupport.raw(a1, v189, Pl.class)) == 0) {
                // goto LABEL_520;
            }
            // goto LABEL_193;
            v245 = NewGlobalRef(v571);
            v571 = sub_46EF4360ED20(a1, 90833, v245);
        }
        v24 = env;
        if (Object.class == 0) {
            v193 = NativeSupport.raw(a1);
            // goto LABEL_191;
        }
        v25 = NativeSupport.raw(a1, 2, Object.class, 0, v12);
        if (Long.class == 0) {
            // goto LABEL_189;
        }
        if (Long.class == 0) {
            // goto LABEL_189;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_189;
        }
        v31 = Long.valueOf();
        v25[0] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_185;
        }
        v32 = Long.valueOf();
        v25[1] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_185;
        }
        // label LABEL_189:
        v193 = NativeSupport.exceptionOccurred();
        // label LABEL_191:
        v192 = env;
        if (Pl.class == 0) {
            // goto LABEL_519;
        }
        if ((NativeSupport.raw(a1, v193, Pl.class)) == 0) {
            // goto LABEL_520;
        }
        // goto LABEL_193;
        v36 = v34.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_185;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_185;
        }
        if (v22 == 0) {
            // goto LABEL_53;
        }
        if (((int)(NativeSupport.raw(90834, v571))) != 0) {
            // goto LABEL_29;
        }
        if (Object.class == 0) {
            // goto LABEL_304;
        }
        if (lookup == 0) {
            // goto LABEL_304;
        }
        v324 = Object.lookup();
        // goto LABEL_304;
        v38 = env;
        if (Class.class == 0) {
            // goto LABEL_345;
        }
        v335 = NativeSupport.raw(a1, 3, Class.class, 0);
        v38 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_345;
        }
        NativeSupport.raw(a1, v335, 0, MethodHandles.Lookup.class);
        v38 = env;
        if (String.class == 0) {
            // goto LABEL_345;
        }
        NativeSupport.raw(a1, v335, 1, String.class);
        v38 = env;
        if (MethodType.class == 0) {
            // goto LABEL_345;
        }
        NativeSupport.raw(a1, v335, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_304;
        }
        v341 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_304;
        }
        // goto LABEL_304;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_304;
        }
        v343 = env;
        if (self.findStatic == 0) {
            v325 = NativeSupport.raw(a1);
            // goto LABEL_346;
        }
        v563 = NativeSupport.raw(a1, "a");
        v324.findStatic();
        // goto LABEL_304;
        v38 = env;
        if (Class.class == 0) {
            // goto LABEL_345;
        }
        v347 = NativeSupport.raw(a1, 3, Class.class, 0, v563, v341, MethodHandles.Lookup.class);
        v38 = env;
        if (Object.class == 0) {
            // goto LABEL_345;
        }
        NativeSupport.raw(a1, v347, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_304:
            v325 = NativeSupport.exceptionOccurred();
            // goto LABEL_346;
        }
        v352 = env;
        if (Long.TYPE == 0) {
            v325 = NativeSupport.raw(a1);
            // label LABEL_346:
            v367 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_520;
            }
            if ((NativeSupport.raw(a1, v325, Pl.class)) == 0) {
                if ((v325 instanceof Pl) == 0) {
                    // goto LABEL_520;
                }
                // label LABEL_258:
                // label LABEL_259:
                if (((int)(NativeSupport.raw(90841, v571))) != 0) {
                    // goto LABEL_260;
                }
                v289 = Object.lookup();
                return;
                v291 = new Class[3];
                v291[0] = MethodHandles.Lookup.class;
                v291[1] = String.class;
                v291[2] = MethodType.class;
                v298 = MethodType.methodType();
                return;
                v289.findStatic();
                return;
                v303 = new Class[3];
                v303[0] = Object.class;
                v303[1] = Long.TYPE;
                v303[2] = Long.TYPE;
                v312 = MethodType.methodType();
                v314 = new Object[3];
                v314[0] = v289;
                v314[1] = aBxes;
                v314[2] = v312;
                v571 = InternalUtil.invokeMethodHandle();
                v571 = InternalUtil.spreadOf();
                v320 = NewGlobalRef(v571);
                // goto LABEL_299;
            }
            // label LABEL_193:
            if (((int)(NativeSupport.raw(90837, v571))) != 0) {
                // goto LABEL_194;
            }
            // label LABEL_210:
            v211 = NativeSupport.exceptionOccurred();
            // label LABEL_256:
            v192 = env;
            if (Pl.class == 0) {
                // goto LABEL_519;
            }
            if ((NativeSupport.raw(a1, v211, Pl.class)) == 0) {
                // goto LABEL_520;
            }
            // goto LABEL_258;
            v196 = env;
            if (Class.class == 0) {
                // goto LABEL_255;
            }
            v247 = NativeSupport.raw(a1, 3, Class.class, 0);
            v196 = env;
            // label LABEL_255:
            v211 = NativeSupport.raw(a1);
            // goto LABEL_256;
            NativeSupport.raw(a1, v247, 2, v250);
            if (methodType == 0) {
                // goto LABEL_210;
            }
            v254 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_210;
            }
            // goto LABEL_210;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_210;
            }
            v256 = env;
            if (self.findStatic == 0) {
                v211 = NativeSupport.raw(a1);
                // goto LABEL_256;
            }
            v560 = NativeSupport.raw(a1, "a");
            v210.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_210;
            }
            if (Pl.class == 0) {
                v190 = NativeSupport.exceptionOccurred();
                // goto LABEL_520;
            }
            v262 = env;
            v263 = NativeSupport.raw(a1, 3, Class.class, 0, v560, v254, MethodHandles.Lookup.class);
            v262 = env;
            NativeSupport.raw(a1, v263, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_254;
            }
            v268 = env;
            if (Long.TYPE == 0) {
                v274 = NativeSupport.raw(a1);
                // goto LABEL_386;
            }
            v270 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v263[1] = v270;
            v263[2] = Long.TYPE;
            // label LABEL_254:
            // label LABEL_386:
            if ((v274 instanceof Pl) == 0) {
                Throw(v274);
                return;
            }
            // goto LABEL_259;
            v262 = env;
            v405 = NativeSupport.raw(a1, 3, Object.class, 0, v263);
            v405[0] = v210;
            v405[1] = aBxes;
            v405[2] = v273;
            v571 = InternalUtil.invokeMethodHandle();
            v571 = InternalUtil.spreadOf();
            v411 = NewGlobalRef(v571);
            v571 = sub_46EF4360ED20(a1, 90837, v411);
            // label LABEL_194:
            v196 = env;
            v197 = NativeSupport.raw(a1, 3, Object.class, 0);
            v197[0] = v274;
            v203 = Long.valueOf();
            v197[1] = v203;
            v204 = Long.valueOf();
            v197[2] = v204;
            v208 = InternalUtil.invokeSpread();
            if (v208 != 0) {
                Throw();
            } else {
                v332 = env;
                if (NullPointerException.class == 0) {
                    v211 = NativeSupport.raw(a1);
                    // goto LABEL_256;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_210;
            // goto LABEL_255;
            // goto LABEL_254;
            v274 = NativeSupport.raw(a1);
            // goto LABEL_386;
        }
        v353 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v347[1] = v353;
        v347[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_304;
        }
        v357 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_304;
        }
        v38 = env;
        if (Object.class == 0) {
            // goto LABEL_345;
        }
        v359 = NativeSupport.raw(a1, 3, Object.class, 0, v347);
        v359[0] = v324;
        v359[1] = "\u00e1";
        v359[2] = v357;
        if (InternalUtil.class == 0) {
            // goto LABEL_304;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_304;
        }
        v571 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_304;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_304;
        }
        v571 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_304;
        }
        v365 = NewGlobalRef(v571);
        v571 = sub_46EF4360ED20(a1, 90834, v365);
        // label LABEL_29:
        v38 = env;
        if (Object.class == 0) {
            // label LABEL_345:
            v325 = NativeSupport.raw(a1);
            // goto LABEL_346;
        }
        v39 = NativeSupport.raw(a1, 3, Object.class, 0, v25);
        v39[0] = v208;
        if (Long.class == 0) {
            // goto LABEL_304;
        }
        if (Long.class == 0) {
            // goto LABEL_304;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_304;
        }
        v45 = Long.valueOf();
        v39[1] = v45;
        if (NativeSupport.hasException()) {
            // goto LABEL_304;
        }
        v46 = Long.valueOf();
        v39[2] = v46;
        if (NativeSupport.hasException()) {
            // goto LABEL_304;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_304;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_304;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_304;
        }
        v50 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_304;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_304;
        }
        if (v50 == 0) {
            // goto LABEL_88;
        }
        if (((int)(NativeSupport.raw(90840, v571))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_393;
            }
            if (lookup == 0) {
                // goto LABEL_393;
            }
            v415 = Object.lookup();
            // goto LABEL_393;
            v52 = env;
            if (Class.class == 0) {
                // goto LABEL_450;
            }
            v452 = NativeSupport.raw(a1, 3, Class.class, 0);
            v52 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_450;
            }
            NativeSupport.raw(a1, v452, 0, MethodHandles.Lookup.class);
            v52 = env;
            if (String.class == 0) {
                // goto LABEL_450;
            }
            NativeSupport.raw(a1, v452, 1, String.class);
            v52 = env;
            if (MethodType.class == 0) {
                // goto LABEL_450;
            }
            NativeSupport.raw(a1, v452, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_393;
            }
            v459 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_393;
            }
            // goto LABEL_393;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_393;
            }
            v461 = env;
            if (self.findStatic == 0) {
                v416 = NativeSupport.raw(a1);
                // goto LABEL_451;
            }
            v567 = NativeSupport.raw(a1, "a");
            v576 = v415.findStatic();
            // goto LABEL_393;
            v52 = env;
            if (Class.class == 0) {
                // goto LABEL_450;
            }
            v465 = NativeSupport.raw(a1, 2, Class.class, 0, v567, v459, MethodHandles.Lookup.class);
            if (Long.class == 0) {
                // goto LABEL_393;
            }
            v469 = env;
            if (Long.TYPE == 0) {
                v416 = NativeSupport.raw(a1);
                // goto LABEL_451;
            }
            v472 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v465[0] = v472;
            v465[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_393;
            }
            v475 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_393;
            }
            v52 = env;
            if (Object.class == 0) {
                // label LABEL_450:
                v416 = NativeSupport.raw(a1);
                // goto LABEL_451;
            }
            v477 = NativeSupport.raw(a1, 3, Object.class, 0, v465);
            v477[0] = v415;
            v477[1] = "\u00d2";
            v477[2] = v475;
            if (InternalUtil.class == 0) {
                // goto LABEL_393;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_393;
            }
            v571 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_393;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_393;
            }
            v571 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_393;
            }
            v483 = NewGlobalRef(v571);
            v571 = sub_46EF4360ED20(a1, 90840, v483);
        }
        v52 = env;
        if (Object.class == 0) {
            // goto LABEL_450;
        }
        v53 = NativeSupport.raw(a1, 2, Object.class, 0, v39);
        if (Long.class == 0) {
            // goto LABEL_393;
        }
        if (Long.class == 0) {
            // goto LABEL_393;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_393;
        }
        v59 = Long.valueOf();
        v53[0] = v59;
        if (NativeSupport.hasException()) {
            // goto LABEL_393;
        }
        v60 = Long.valueOf();
        v53[1] = v60;
        // label LABEL_393:
        v416 = NativeSupport.exceptionOccurred();
        // label LABEL_451:
        v192 = env;
        if (Pl.class == 0) {
            // goto LABEL_519;
        }
        if ((NativeSupport.raw(a1, v416, Pl.class)) == 0) {
            // goto LABEL_520;
        }
        // goto LABEL_258;
        // label LABEL_53:
        if (((int)(NativeSupport.raw(90842, v571))) != 0) {
            // goto LABEL_54;
        }
        if (Object.class == 0) {
            // goto LABEL_309;
        }
        if (lookup == 0) {
            // goto LABEL_309;
        }
        v327 = Object.lookup();
        // goto LABEL_309;
        v370 = env;
        if (Class.class == 0) {
            // goto LABEL_422;
        }
        v371 = NativeSupport.raw(a1, 3, Class.class, 0);
        v370 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_422;
        }
        NativeSupport.raw(a1, v371, 0, MethodHandles.Lookup.class);
        v370 = env;
        if (String.class == 0) {
            // goto LABEL_422;
        }
        NativeSupport.raw(a1, v371, 1, String.class);
        v370 = env;
        if (MethodType.class == 0) {
            // goto LABEL_422;
        }
        NativeSupport.raw(a1, v371, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_309;
        }
        v378 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_309;
        }
        // goto LABEL_309;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_309;
        }
        v380 = env;
        if (self.findStatic == 0) {
            // label LABEL_423:
            v328 = NativeSupport.raw(a1);
            // goto LABEL_310;
        }
        v565 = NativeSupport.raw(a1, "a");
        v327.findStatic();
        // goto LABEL_309;
        v370 = env;
        if (Class.class == 0) {
            // goto LABEL_422;
        }
        v384 = NativeSupport.raw(a1, 3, Class.class, 0, v565, v378, MethodHandles.Lookup.class);
        v370 = env;
        if (Object.class == 0) {
            // goto LABEL_422;
        }
        NativeSupport.raw(a1, v384, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_309;
        }
        v389 = env;
        v392 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v384[1] = v392;
        v384[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_309;
        }
        v395 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_309;
        }
        v370 = env;
        if (Object.class == 0) {
            // goto LABEL_422;
        }
        v397 = NativeSupport.raw(a1, 3, Object.class, 0, v384);
        v397[0] = v327;
        v397[1] = "\u00e1";
        v397[2] = v395;
        if (InternalUtil.class == 0) {
            // goto LABEL_309;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_309;
        }
        v571 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_309;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_309;
        }
        v571 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_309;
        }
        v403 = NewGlobalRef(v571);
        v571 = sub_46EF4360ED20(a1, 90842, v403);
        // label LABEL_54:
        v66 = env;
        if (Object.class == 0) {
            // goto LABEL_317;
        }
        v67 = NativeSupport.raw(a1, 3, Object.class, 0);
        v67[0] = 0x9F6C4C9ACF24A4F7;
        if (Long.class == 0) {
            // goto LABEL_487;
        }
        if (Long.class == 0) {
            // goto LABEL_487;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_487;
        }
        v73 = Long.valueOf();
        v67[1] = v73;
        if (NativeSupport.hasException()) {
            // goto LABEL_309;
        }
        v74 = Long.valueOf();
        v67[2] = v74;
        if (NativeSupport.hasException()) {
            // goto LABEL_309;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_487;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_487;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_487;
        }
        v78 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_309;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_309;
        }
        if (((int)(NativeSupport.raw(90843, v571))) != 0) {
            // label LABEL_66:
            v66 = env;
            v80 = NativeSupport.raw(a1, 3, Object.class, 0, v67);
            v80[0] = v78;
            if (Long.class == 0) {
                // goto LABEL_487;
            }
            if (Long.class == 0) {
                // goto LABEL_487;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_487;
            }
            v86 = Long.valueOf();
            v80[1] = v86;
            v87 = Long.valueOf();
            v80[2] = v87;
            if (InternalUtil.class == 0) {
                // goto LABEL_487;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_487;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_487;
            }
            v91 = InternalUtil.invokeSpread();
            if (CS.class == 0) {
                // goto LABEL_487;
            }
            if (self.kp == 0) {
                // goto LABEL_487;
            }
            if (arg0 == 0) {
                // goto LABEL_485;
            }
            v573 = arg0.kp();
            if (UUID.class == 0) {
                // goto LABEL_487;
            }
            if (self.equals == 0) {
                // goto LABEL_487;
            }
            if (v91 != 0) {
                v572 = v91.equals(v573);
                if (v10 < 2) {
                    // goto LABEL_106;
                }
                if ((v22 == 0) || (((int)v572) != 0)) {
                    return;
                }
                // label LABEL_88:
                if (arg0 == 0) {
                    // goto LABEL_424;
                }
                v572 = arg0.gQ();
                if (((int)(NativeSupport.raw(90848, v571))) == 0) {
                    v486 = Object.lookup();
                    return;
                    v488 = new Class[3];
                    v488[0] = MethodHandles.Lookup.class;
                    v488[1] = String.class;
                    v488[2] = MethodType.class;
                    v495 = MethodType.methodType();
                    return;
                    v576 = v486.findStatic();
                    return;
                    v501 = new Class[2];
                    v501[0] = Long.TYPE;
                    v501[1] = Long.TYPE;
                    v509 = MethodType.methodType();
                    v511 = new Object[3];
                    v511[0] = v486;
                    v511[1] = aBxes;
                    v511[2] = v509;
                    v571 = InternalUtil.invokeMethodHandle();
                    v571 = InternalUtil.spreadOf();
                    v517 = NewGlobalRef(v571);
                    v571 = sub_46EF4360ED20(a1, 90848, v517);
                }
                v96 = new Object[2];
                v101 = Long.valueOf();
                v96[0] = v101;
                v102 = Long.valueOf();
                v96[1] = v102;
                v106 = InternalUtil.invokeSpread();
                if (v572 == 0) {
                    // goto LABEL_424;
                }
                v572 = v572.equals(v106);
                // label LABEL_106:
                if ((v22 == 0) || (((int)v572) == 0)) {
                    return;
                }
                if (((int)(NativeSupport.raw(90850, v571))) == 0) {
                    v109 = Object.lookup();
                    return;
                    v111 = new Class[3];
                    v111[0] = MethodHandles.Lookup.class;
                    v111[1] = String.class;
                    v111[2] = MethodType.class;
                    v118 = MethodType.methodType();
                    return;
                    v575 = v109.findStatic();
                    return;
                    v123 = new Class[2];
                    v123[0] = Long.TYPE;
                    v123[1] = Long.TYPE;
                    v131 = MethodType.methodType();
                    v133 = new Object[3];
                    v133[0] = v109;
                    v133[1] = aBxes;
                    v133[2] = v131;
                    v571 = InternalUtil.invokeMethodHandle();
                    v571 = InternalUtil.spreadOf();
                    v139 = NewGlobalRef(v571);
                    v571 = sub_46EF4360ED20(a1, 90850, v139);
                }
                v141 = new Object[2];
                v146 = Long.valueOf();
                v141[0] = v146;
                v147 = Long.valueOf();
                v141[1] = v147;
                v151 = InternalUtil.invokeSpread();
                v573 = arg0.k2();
                v574 = arg0.kp();
                if (v151 != 0) {
                    v572 = v151.K(v573);
                    return;
                }
                // label LABEL_424:
                // goto LABEL_425;
                // label LABEL_425:
                return;
                // goto LABEL_309;
            }
            // label LABEL_485:
            v519 = env;
            if (NullPointerException.class == 0) {
                v333 = NativeSupport.raw(a1);
                // label LABEL_488:
                v192 = env;
                if ((NativeSupport.raw(a1, v333, Pl.class)) != 0) {
                    // goto LABEL_490;
                }
                // label LABEL_520:
                Throw(v333);
                return;
                // label LABEL_519:
                NativeSupport.raw(a1);
                // goto LABEL_520;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_487:
            v333 = NativeSupport.exceptionOccurred();
            // goto LABEL_488;
            // label LABEL_309:
            v328 = NativeSupport.exceptionOccurred();
            // goto LABEL_310;
            // label LABEL_317:
            v333 = NativeSupport.raw(a1);
            // goto LABEL_488;
        }
        if (Object.class == 0) {
            // goto LABEL_309;
        }
        if (lookup == 0) {
            // goto LABEL_309;
        }
        v418 = Object.lookup();
        // goto LABEL_309;
        v370 = env;
        if (Class.class == 0) {
            // goto LABEL_422;
        }
        v420 = NativeSupport.raw(a1, 3, Class.class, 0);
        v370 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_422;
        }
        NativeSupport.raw(a1, v420, 0, MethodHandles.Lookup.class);
        v370 = env;
        if (String.class == 0) {
            // goto LABEL_422;
        }
        NativeSupport.raw(a1, v420, 1, String.class);
        v370 = env;
        if (MethodType.class == 0) {
            // goto LABEL_422;
        }
        NativeSupport.raw(a1, v420, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_309;
        }
        v427 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_309;
        }
        // goto LABEL_309;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_309;
        }
        v380 = env;
        v566 = NativeSupport.raw(a1, "a");
        v418.findStatic();
        // goto LABEL_309;
        v370 = env;
        v432 = NativeSupport.raw(a1, 3, Class.class, 0, v566, v427, MethodHandles.Lookup.class);
        v370 = env;
        NativeSupport.raw(a1, v432, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_309;
        }
        v389 = env;
        v439 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v432[1] = v439;
        v432[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_309;
        }
        v442 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_309;
        }
        v370 = env;
        v444 = NativeSupport.raw(a1, 3, Object.class, 0, v432);
        v444[0] = v418;
        v444[1] = "\u00e1";
        v444[2] = v442;
        if (InternalUtil.class == 0) {
            // goto LABEL_309;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_309;
        }
        v571 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_309;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_309;
        }
        v571 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_309;
        }
        v450 = NewGlobalRef(v571);
        v571 = sub_46EF4360ED20(a1, 90843, v450);
        // goto LABEL_66;
        // goto LABEL_422;
        // goto LABEL_483;
        // label LABEL_422:
        v328 = NativeSupport.raw(a1);
        // goto LABEL_310;
        // goto LABEL_423;
        // label LABEL_483:
        v328 = NativeSupport.raw(a1);
        // label LABEL_310:
        v192 = env;
        if (Pl.class == 0) {
            // goto LABEL_519;
        }
        if ((NativeSupport.raw(a1, v328, Pl.class)) == 0) {
            // goto LABEL_520;
        }
        // label LABEL_490:
        if (((int)(NativeSupport.raw(90846, v571))) == 0) {
            v522 = Object.lookup();
            return;
            v524 = new Class[3];
            v524[0] = MethodHandles.Lookup.class;
            v524[1] = String.class;
            v524[2] = MethodType.class;
            v531 = MethodType.methodType();
            return;
            v522.findStatic();
            return;
            v536 = new Class[3];
            v536[0] = Object.class;
            v536[1] = Long.TYPE;
            v536[2] = Long.TYPE;
            v545 = MethodType.methodType();
            v547 = new Object[3];
            v547[0] = v522;
            v547[1] = aBxes;
            v547[2] = v545;
            v571 = InternalUtil.invokeMethodHandle();
            v571 = InternalUtil.spreadOf();
            v320 = NewGlobalRef(v571);
            // label LABEL_299:
            v571 = sub_46EF4360ED20(a1, 90846, v320);
        }
        // label LABEL_260:
        v277 = new Object[3];
        v277[0] = v328;
        v282 = Long.valueOf();
        v277[1] = v282;
        v283 = Long.valueOf();
        v277[2] = v283;
        v287 = InternalUtil.invokeSpread();
        if (v287 != 0) {
            Throw();
            return;
        }
        // goto LABEL_425;
    }

    // native EA: 0x46ef37277550  ((JCLa/zz;)V)
    // lift confidence: low
    private static void lambda$handleRemotePingPlaced$0(long arg0, char arg1, zz arg2) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x3, CallObjectMethodA x2, ExceptionCheck x380, ExceptionClear x210, ExceptionOccurred x286, GetStaticLongField x1, GetStaticObjectField x75, IsInstanceOf x209, NewGlobalRef x37, NewObjectArray x146, NewStringUTF x74, SetObjectArrayElement x418, Throw x20, ThrowNew x18
        return arg0;
    }

    public static void A(int[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static int[] j() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef37290e50  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef37290e60  ((JJ)I)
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
        if (CF4.class == 0) {
            // goto LABEL_138;
        }
        if (CF4.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CF4.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= CF4.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (CF4.c[0] != 0) {
            // goto LABEL_7;
        }
        if (CF4.class == 0) {
            // goto LABEL_138;
        }
        if (CF4.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CF4.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= CF4.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((CF4.b[0] != 0) && ((CF4.b[0] instanceof String) != 0)) {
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
                        v26 = CF4.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (CF4.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = CF4.b[0].toCharArray();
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
                        if (CF4.class == 0) {
                            break;
                        }
                        if (CF4.c == 0) {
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
                        if (CF4.c == 0) {
                            // goto LABEL_135;
                        }
                        CF4.c[(int)v6] = v50;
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

    // native EA: 0x46ef37291d20  (()V)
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
            long v89;
            long v91;
            long v93;
            long v95;
            long v104;
            long v106;
            long v108;
            long v110;
            long v112;
            long v114;
            long v116;
            long v118;
            long v120;
            long v122;
            long v124;
            long v126;
            long v128;
            long v130;
            long v132;
            long v134;
            long v136;
            long v138;
            long v140;
            long v142;
            long v144;
            long v146;
            long v148;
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
            long v173;
            long v174;
            long v175;
            long v176;
            long v177;
            long v178;
            long v179;
            long v180;
            long v181;
            long v182;
            long v183;
            long v184;
            long v185;
            long v186;
            long v187;
            long v188;
            long v189;
            long v190;
            long v191;
            long v192;
            long v193;
            long v194;
            long v195;
            long v196;
            long v197;
            long v198;
            long v199;
            long v200;
            long v201;
            long v202;
            long v203;
            long v204;
            long v205;
            long v206;
            long v207;
            Object[] v261 = new Object[3];
            Object[] v263 = new Object[3];
            Object[] v265 = new Object[4];
            Object[] v267 = new Object[4];
            Object[] v269 = new Object[5];
            Object[] v271 = new Object[8];
            Object[] v274 = new Object[8];
            Object[] v277 = new Object[8];
            Object[] v280 = new Object[8];
            Object[] v283 = new Object[4];
            Object[] v284 = new Object[4];
            Object[] v285 = new Object[6];
            Object[] v286 = new Object[6];
            Object[] v287 = new Object[6];
            Object[] v288 = new Object[6];
            Object[] v289 = new Object[6];
            Object[] v290 = new Object[6];
            Object[] v291 = new Object[6];
            Object[] v292 = new Object[6];
            Object[] v293 = new Object[6];
            Object[] v294 = new Object[11];

        if (((int)(NativeSupport.raw(90873, v207))) != 0) {
            if (CF4.b != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v39 = NativeSupport.newString(&0x34004900640029);
            v207 = v39.intern();
            v41 = NewGlobalRef(v207);
            v207 = sub_46EF4360ED20(env, 90873, v41);
            if (CF4.b != 0) {
                // label LABEL_7:
                CF4.b[0] = v207;
                if (((int)(NativeSupport.raw(90874, v206))) != 0) {
                } else {
                    __rdtsc();
                    v43 = NativeSupport.newString(&0x7C001B006F0066);
                    v206 = v43.intern();
                    v45 = NewGlobalRef(v206);
                    v206 = sub_46EF4360ED20(env, 90874, v45);
                }
                CF4.b[1] = v206;
                if (((int)(NativeSupport.raw(90875, v205))) != 0) {
                } else {
                    __rdtsc();
                    v46 = NativeSupport.newString(&0x78006C0054003C);
                    v205 = v46.intern();
                    v48 = NewGlobalRef(v205);
                    v205 = sub_46EF4360ED20(env, 90875, v48);
                }
                CF4.b[2] = v205;
                if (((int)(NativeSupport.raw(90877, v204))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v49 = NativeSupport.newString(&0x210022006A0071);
                    v204 = v49.intern();
                    v51 = NewGlobalRef(v204);
                    v204 = sub_46EF4360ED20(env, 90877, v51);
                }
                CF4.b[3] = v204;
                if (((int)(NativeSupport.raw(90879, v203))) != 0) {
                } else {
                    __rdtsc();
                    v52 = NativeSupport.newString(&1310790);
                    v203 = v52.intern();
                    v54 = NewGlobalRef(v203);
                    v203 = sub_46EF4360ED20(env, 90879, v54);
                }
                CF4.b[4] = v203;
                if (((int)(NativeSupport.raw(90880, v202))) != 0) {
                } else {
                    __rdtsc();
                    v55 = NativeSupport.newString(&0x1001100760069);
                    v202 = v55.intern();
                    v57 = NewGlobalRef(v202);
                    v202 = sub_46EF4360ED20(env, 90880, v57);
                }
                CF4.b[5] = v202;
                if (((int)(NativeSupport.raw(90881, v201))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v58 = NativeSupport.newString(stack);
                    v201 = v58.intern();
                    v60 = NewGlobalRef(v201);
                    v201 = sub_46EF4360ED20(env, 90881, v60);
                }
                CF4.b[6] = v201;
                if (((int)(NativeSupport.raw(90882, v200))) != 0) {
                } else {
                    __rdtsc();
                    v61 = NativeSupport.newString(&0x34000B00200056);
                    v200 = v61.intern();
                    v63 = NewGlobalRef(v200);
                    v200 = sub_46EF4360ED20(env, 90882, v63);
                }
                CF4.b[7] = v200;
                if (((int)(NativeSupport.raw(90884, v199))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v64 = NativeSupport.newString(stack);
                    v199 = v64.intern();
                    v66 = NewGlobalRef(v199);
                    v199 = sub_46EF4360ED20(env, 90884, v66);
                }
                CF4.b[8] = v199;
                if (((int)(NativeSupport.raw(90885, v198))) != 0) {
                } else {
                    __rdtsc();
                    v67 = NativeSupport.newString(&3145835);
                    v198 = v67.intern();
                    v69 = NewGlobalRef(v198);
                    v198 = sub_46EF4360ED20(env, 90885, v69);
                }
                CF4.b[9] = v198;
                CF4.b[10] = Void.TYPE;
                if (((int)(NativeSupport.raw(90886, v197))) != 0) {
                    if (CF4.c != 0) {
                        // label LABEL_44:
                        CF4.c[10] = v197;
                        if (((int)(NativeSupport.raw(90887, v196))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v73 = NativeSupport.newString(&0x6F000100220003);
                            v196 = v73.intern();
                            v75 = NewGlobalRef(v196);
                            v196 = sub_46EF4360ED20(env, 90887, v75);
                        }
                        CF4.b[11] = v196;
                        if (((int)(NativeSupport.raw(90889, v195))) != 0) {
                        } else {
                            __rdtsc();
                            v76 = NativeSupport.newString(&0x12003700490071);
                            v195 = v76.intern();
                            v78 = NewGlobalRef(v195);
                            v195 = sub_46EF4360ED20(env, 90889, v78);
                        }
                        CF4.b[12] = v195;
                        if (((int)(NativeSupport.raw(90890, v194))) != 0) {
                        } else {
                            __rdtsc();
                            v79 = NativeSupport.newString(&0x6007A003E0038);
                            v194 = v79.intern();
                            v81 = NewGlobalRef(v194);
                            v194 = sub_46EF4360ED20(env, 90890, v81);
                        }
                        CF4.b[13] = v194;
                        if (((int)(NativeSupport.raw(90891, v193))) != 0) {
                        } else {
                            __rdtsc();
                            v82 = NativeSupport.newString(&0x66003200760069);
                            v193 = v82.intern();
                            v84 = NewGlobalRef(v193);
                            v193 = sub_46EF4360ED20(env, 90891, v84);
                        }
                        CF4.b[14] = v193;
                        CF4.b[15] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(90892, v192))) == 0) {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v35 = NativeSupport.newString(stack);
                            v192 = v35.intern();
                            v37 = NewGlobalRef(v192);
                            v192 = sub_46EF4360ED20(env, 90892, v37);
                        }
                        if (CF4.c != 0) {
                            CF4.c[15] = v192;
                            if (((int)(NativeSupport.raw(90893, v191))) != 0) {
                            } else {
                                __rdtsc();
                                v85 = NativeSupport.newString(&0xD004500780019);
                                v191 = v85.intern();
                                v87 = NewGlobalRef(v191);
                                v191 = sub_46EF4360ED20(env, 90893, v87);
                            }
                            CF4.b[16] = v191;
                            if (((int)(NativeSupport.raw(90895, v190))) != 0) {
                            } else {
                                __rdtsc();
                                v89 = NativeSupport.newString(&0x2F001200030020);
                                v190 = v89.intern();
                                v91 = NewGlobalRef(v190);
                                v190 = sub_46EF4360ED20(env, 90895, v91);
                            }
                            CF4.b[17] = v190;
                            if (((int)(NativeSupport.raw(90896, v189))) != 0) {
                            } else {
                                __rdtsc();
                                v93 = NativeSupport.newString(&0x1D0059006A005B);
                                v189 = v93.intern();
                                v95 = NewGlobalRef(v189);
                                v189 = sub_46EF4360ED20(env, 90896, v95);
                            }
                            CF4.b[18] = v189;
                            CF4.b[19] = Boolean.TYPE;
                            if (((int)(NativeSupport.raw(90897, v188))) == 0) {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v104 = NativeSupport.newString(stack);
                                v188 = v104.intern();
                                v106 = NewGlobalRef(v188);
                                v188 = sub_46EF4360ED20(env, 90897, v106);
                            }
                            if (CF4.c != 0) {
                                CF4.c[19] = v188;
                                if (((int)(NativeSupport.raw(90898, v187))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v108 = NativeSupport.newString(stack);
                                    v187 = v108.intern();
                                    v110 = NewGlobalRef(v187);
                                    v187 = sub_46EF4360ED20(env, 90898, v110);
                                }
                                CF4.b[20] = v187;
                                if (((int)(NativeSupport.raw(90899, v186))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v112 = NativeSupport.newString(stack);
                                    v186 = v112.intern();
                                    v114 = NewGlobalRef(v186);
                                    v186 = sub_46EF4360ED20(env, 90899, v114);
                                }
                                CF4.b[21] = v186;
                                if (((int)(NativeSupport.raw(90901, v185))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v116 = NativeSupport.newString(stack);
                                    v185 = v116.intern();
                                    v118 = NewGlobalRef(v185);
                                    v185 = sub_46EF4360ED20(env, 90901, v118);
                                }
                                CF4.b[22] = v185;
                                if (((int)(NativeSupport.raw(90902, v184))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v120 = NativeSupport.newString(stack);
                                    v184 = v120.intern();
                                    v122 = NewGlobalRef(v184);
                                    v184 = sub_46EF4360ED20(env, 90902, v122);
                                }
                                CF4.b[23] = v184;
                                if (((int)(NativeSupport.raw(90904, v183))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v124 = NativeSupport.newString(stack);
                                    v183 = v124.intern();
                                    v126 = NewGlobalRef(v183);
                                    v183 = sub_46EF4360ED20(env, 90904, v126);
                                }
                                CF4.b[24] = v183;
                                if (((int)(NativeSupport.raw(90905, v182))) != 0) {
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
                                    v128 = NativeSupport.newString(stack);
                                    v182 = v128.intern();
                                    v130 = NewGlobalRef(v182);
                                    v182 = sub_46EF4360ED20(env, 90905, v130);
                                }
                                CF4.b[25] = v182;
                                if (((int)(NativeSupport.raw(90907, v181))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v132 = NativeSupport.newString(stack);
                                    v181 = v132.intern();
                                    v134 = NewGlobalRef(v181);
                                    v181 = sub_46EF4360ED20(env, 90907, v134);
                                }
                                CF4.b[26] = v181;
                                if (((int)(NativeSupport.raw(90908, v180))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v136 = NativeSupport.newString(stack);
                                    v180 = v136.intern();
                                    v138 = NewGlobalRef(v180);
                                    v180 = sub_46EF4360ED20(env, 90908, v138);
                                }
                                CF4.b[27] = v180;
                                if (((int)(NativeSupport.raw(90910, v179))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v140 = NativeSupport.newString(stack);
                                    v179 = v140.intern();
                                    v142 = NewGlobalRef(v179);
                                    v179 = sub_46EF4360ED20(env, 90910, v142);
                                }
                                CF4.b[28] = v179;
                                if (((int)(NativeSupport.raw(90912, v178))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v144 = NativeSupport.newString(stack);
                                    v178 = v144.intern();
                                    v146 = NewGlobalRef(v178);
                                    v178 = sub_46EF4360ED20(env, 90912, v146);
                                }
                                CF4.b[29] = v178;
                                if (((int)(NativeSupport.raw(90913, v177))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v148 = NativeSupport.newString(stack);
                                    v177 = v148.intern();
                                    v150 = NewGlobalRef(v177);
                                    v177 = sub_46EF4360ED20(env, 90913, v150);
                                }
                                CF4.b[30] = v177;
                                if (((int)(NativeSupport.raw(90914, v176))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v152 = NativeSupport.newString(stack);
                                    v176 = v152.intern();
                                    v154 = NewGlobalRef(v176);
                                    v176 = sub_46EF4360ED20(env, 90914, v154);
                                }
                                CF4.b[31] = v176;
                                if (((int)(NativeSupport.raw(90916, v175))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v156 = NativeSupport.newString(stack);
                                    v175 = v156.intern();
                                    v158 = NewGlobalRef(v175);
                                    v175 = sub_46EF4360ED20(env, 90916, v158);
                                }
                                CF4.b[32] = v175;
                                if (((int)(NativeSupport.raw(90918, v174))) != 0) {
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
                                    v160 = NativeSupport.newString(stack);
                                    v174 = v160.intern();
                                    v162 = NewGlobalRef(v174);
                                    v174 = sub_46EF4360ED20(env, 90918, v162);
                                }
                                CF4.b[33] = v174;
                                if (((int)(NativeSupport.raw(90919, v173))) != 0) {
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
                                    v164 = NativeSupport.newString(stack);
                                    v173 = v164.intern();
                                    v166 = NewGlobalRef(v173);
                                    v173 = sub_46EF4360ED20(env, 90919, v166);
                                }
                                CF4.b[34] = v173;
                                if (((int)(NativeSupport.raw(90921, v172))) != 0) {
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
                                    v168 = NativeSupport.newString(stack);
                                    v172 = v168.intern();
                                    v170 = NewGlobalRef(v172);
                                    v172 = sub_46EF4360ED20(env, 90921, v170);
                                }
                                CF4.b[35] = v172;
                                return;
                            }
        }
                        // label LABEL_175:
                        return;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v70 = NativeSupport.newString(stack);
                    v197 = v70.intern();
                    v72 = NewGlobalRef(v197);
                    v197 = sub_46EF4360ED20(env, 90886, v72);
                    if (CF4.c != 0) {
                        // goto LABEL_44;
                    }
                }
                // goto LABEL_175;
            }
        }
        // goto LABEL_175;
    }

    // native EA: 0x46ef372957f0  ((JJ)Ljava/lang/Class;)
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

        v53 = CF4.a(arg0);
        v54 = v53;
        if (CF4.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= CF4.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((CF4.b[0] == 0) || (v15 = CF4.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((CF4.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (CF4.class == 0) {
            // goto LABEL_41;
        }
        if (CF4.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (CF4.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, CF4.class, CF4.c);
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
        if (CF4.class == 0) {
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
        if (CF4.class == 0) {
            // goto LABEL_41;
        }
        if (CF4.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, CF4.class, CF4.b);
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

    // native EA: 0x46ef37295fd0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef37296450  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (CF4.class == 0) {
            // goto LABEL_4;
        }
        if (CF4.a == 0) {
            // goto LABEL_4;
        }
        v30 = CF4.a(arg0);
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
                if (CF4.class == 0) {
                    // goto LABEL_4;
                }
                if (CF4.b == 0) {
                    // goto LABEL_4;
                }
                v30 = CF4.b(v30);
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

    // native EA: 0x46ef37296830  ((JJ)Ljava/lang/reflect/Field;)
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

        if (CF4.class == 0) {
            // goto LABEL_4;
        }
        if (CF4.a == 0) {
            // goto LABEL_4;
        }
        v150 = CF4.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CF4.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (CF4.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= CF4.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (CF4.b[0] != 0) {
            v16 = CF4.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (CF4.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (CF4.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < CF4.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (CF4.c[0] != 0) {
                        v150 = CF4.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (CF4.c[0] != 0) {
                            v150 = CF4.c[0].substring(v151);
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
                            if (CF4.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CF4.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = CF4.b(v150);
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
                            if (CF4.c[0] != 0) {
                                v150 = CF4.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (CF4.c[0] != 0) {
                                    v150 = CF4.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (CF4.c[0] != 0) {
                                        v150 = CF4.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = CF4.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (CF4.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = CF4.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (CF4.b == 0) {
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
                                                if (CF4.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                CF4.b[(int)v151] = v124;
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
                                                        if (CF4.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (CF4.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = CF4.b(v150);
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
                                            if (CF4.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CF4.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(90924, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 90924, v94);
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
                                                if (((int)(NativeSupport.raw(90925, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 90925, v148);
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
                                            if (CF4.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CF4.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = CF4.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (CF4.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (CF4.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = CF4.b(&0x521936E2C339D);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = CF4.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (CF4.class == 0) {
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
        v108 = CF4.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (CF4.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = CF4.b[0].getKey();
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

    // native EA: 0x46ef37298840  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef37298fc0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (CF4.class == 0) {
            // goto LABEL_4;
        }
        if (CF4.a == 0) {
            // goto LABEL_4;
        }
        v37 = CF4.a(arg0);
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
                if (CF4.class == 0) {
                    // goto LABEL_4;
                }
                if (CF4.b == 0) {
                    // goto LABEL_4;
                }
                v37 = CF4.b(v37);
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

    // native EA: 0x46ef37299420  ((JJ)Ljava/lang/reflect/Method;)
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

        if (CF4.class == 0) {
            // goto LABEL_4;
        }
        if (CF4.a == 0) {
            // goto LABEL_4;
        }
        v315 = CF4.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CF4.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (CF4.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= CF4.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((CF4.b[0] == 0) || (v16 = CF4.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = CF4.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (CF4.b[0] != 0) {
                v315 = CF4.b[0].getKey();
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
        if (CF4.class == 0) {
            // goto LABEL_4;
        }
        if (CF4.b == 0) {
            // goto LABEL_4;
        }
        v315 = CF4.b(v315);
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
                if (CF4.class == 0) {
                    // goto LABEL_4;
                }
                if (CF4.b == 0) {
                    // goto LABEL_4;
                }
                v315 = CF4.b(v315);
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
        if (CF4.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (CF4.a == 0) {
                // goto LABEL_4;
            }
            v315 = CF4.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(90928, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 90928, v105);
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
                v315 = CF4.b(&0x521936E2C339D);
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
                            if (CF4.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CF4.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = CF4.b(v315);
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
                        if (CF4.b == 0) {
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
                        if (CF4.b == 0) {
                            // goto LABEL_289;
                        }
                        CF4.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(90930, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 90930, v172);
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
                        if (((int)(NativeSupport.raw(90932, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 90932, v197);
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
                        if (CF4.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CF4.b[0].getName();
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
                        if (CF4.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CF4.b[0].getName();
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
                                if (((int)(NativeSupport.raw(90934, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 90934, v223);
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
                        if (CF4.class == 0) {
                            // goto LABEL_4;
                        }
                        if (CF4.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = CF4.b(&0x521936E2C339D);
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
            if (CF4.class == 0) {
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

    // native EA: 0x46ef3729c940  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 209) {
            if ((((int)v138) != 100) && (((int)v138) != 165)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 254) || (((int)v138) == 210)) {
            // label LABEL_11:
            if (CF4.class == 0) {
                // goto LABEL_22;
            }
            if (CF4.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (CF4.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, CF4.class, CF4.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (CF4.b == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, CF4.class, CF4.b);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (CF4.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, CF4.class, CF4.a, arg4);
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
                        case 210:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 165:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 100:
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
        if (CF4.class == 0) {
            // goto LABEL_22;
        }
        if (CF4.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, CF4.class, CF4.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (CF4.b == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, CF4.class, CF4.b);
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
        if (CF4.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, CF4.class, CF4.a, arg4);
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
                                if (v138 == 98) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 225) {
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
        if (((int)(NativeSupport.raw(91094, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 91094, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(91096, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 91096, v110);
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
        if (((int)(NativeSupport.raw(91097, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 91097, v113);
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

    // native EA: 0x46ef3729e760  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = CF4.a(arg0);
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

    // native EA: 0x46ef3729ede0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_61:
            return null;
        }
        super.<init>(arg2);
        if (CF4.class == 0) {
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
        if (CF4.class == 0) {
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
        if (((int)(NativeSupport.raw(90942, v93))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v58 = NativeSupport.newString(&0x460043002F0061);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 90942, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(90943, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 90943, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(90944, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 90944, v79);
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
            super.<init>(v86, CF4.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3729ffa0  (()V)
    // lift confidence: medium
    private static void _f6fce076db785ef82202f2e3503b0f76() {
            long v13;
            long v23;
            long v28;
            long v29;
            long v33;
            long v35;
            long v40;
            long v41;
            long v47;
            long v49;
            long v56;
            long v61;
            long v69;
            long v71;
            long v77;
            long v79;
            long v81;
            long v88;
            long v96;
            long v105;
            long v107;
            long v113;
            long v118;
            long v119;
            long v122;

        v119 = Object.lookup();
        if (v119 != 0) {
            v119 = v119.lookupClass();
            v119 = odd.cv(v119);
            CF4.a = v119;
            v13 = CF4.a ^ 0x6BEC4889728B;
            v119 = (int)(((CF4.a ^ 0x6BEC4889728B) >> 32) >>> 32);
            v119 = 36;
            v119 = new Object[(int)v119];
            if (v119 != 0) {
                CF4.b = v119;
                v119 = 36;
                v119 = new String[(int)v119];
                if (v119 != 0) {
                    CF4.c = v119;
                    CF4.a();
                    if (((int)(NativeSupport.raw(90940, v118))) == 0) {
                        v47 = Object.lookup();
                        return;
                        v49 = new Class[3];
                        v49[0] = MethodHandles.Lookup.class;
                        v49[1] = String.class;
                        v49[2] = MethodType.class;
                        v56 = MethodType.methodType();
                        v122 = v47.findStatic();
                        return;
                        v61 = new Class[2];
                        v61[0] = Long.TYPE;
                        v61[1] = Long.TYPE;
                        v69 = MethodType.methodType();
                        v71 = new Object[3];
                        v71[0] = v47;
                        v71[1] = aBxes;
                        v71[2] = v69;
                        v118 = InternalUtil.invokeMethodHandle();
                        v118 = InternalUtil.spreadOf();
                        v77 = NewGlobalRef(v118);
                        v118 = sub_46EF4360ED20(env, 90940, v77);
                    }
                    v23 = new Object[2];
                    v28 = Long.valueOf();
                    v23[0] = v28;
                    v29 = Long.valueOf();
                    v23[1] = v29;
                    v33 = InternalUtil.invokeSpread();
                    v119 = 3;
                    v119 = new int[3];
                    if (v119 != 0) {
                        if (((int)(NativeSupport.raw(90941, v118))) == 0) {
                            v79 = Object.lookup();
                            return;
                            v81 = new Class[3];
                            v81[0] = MethodHandles.Lookup.class;
                            v81[1] = String.class;
                            v81[2] = MethodType.class;
                            v88 = MethodType.methodType();
                            return;
                            v79.findStatic();
                            v96 = new Class[3];
                            v96[0] = Object.class;
                            v96[1] = Long.TYPE;
                            v96[2] = Long.TYPE;
                            v105 = MethodType.methodType();
                            v107 = new Object[3];
                            v107[0] = v79;
                            v107[1] = aBxes;
                            v107[2] = v105;
                            v118 = InternalUtil.invokeMethodHandle();
                            v118 = InternalUtil.spreadOf();
                            v113 = NewGlobalRef(v118);
                            v118 = sub_46EF4360ED20(env, 90941, v113);
                        }
                        v35 = new Object[3];
                        v35[0] = v119;
                        v40 = Long.valueOf();
                        v35[1] = v40;
                        v41 = Long.valueOf();
                        v35[2] = v41;
                        InternalUtil.invokeSpread();
                    }
                }
            }
        }
    }

}
