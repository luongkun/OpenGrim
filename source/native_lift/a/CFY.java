package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CFY
public class CFY implements Predicate {

    public static int k; // I
    private double Q; // D
    private int J; // I
    private int g; // I
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] e; // [Ljava/lang/Object;
    private static String[] f; // [Ljava/lang/String;

    public CFY() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef374f3630  ((D)V)
    // lift confidence: medium
    public void Q(double arg0) {
            long v9;
            long v13;
            long v17;
            long v21;
            int v23;
            long v26;
            long v30;
            long v34;
            long v38;
            int v40;
            long v44;
            long v46;
            long v53;
            long v62;
            long v69;
            long v71;
            long v77;
            long v80;
            long v82;
            long v89;
            long v98;
            long v105;
            long v107;
            long v113;
            long v118;

        self.Q = arg0;
        if (((int)(NativeSupport.raw(90159, v118))) == 0) {
            v44 = Object.lookup();
            return;
            v46 = new Class[3];
            v46[0] = MethodHandles.Lookup.class;
            v46[1] = String.class;
            v46[2] = MethodType.class;
            v53 = MethodType.methodType();
            return;
            v44.findStatic();
            v62 = new Class[2];
            v62[0] = Integer.TYPE;
            v62[1] = Long.TYPE;
            v69 = MethodType.methodType();
            v71 = new Object[3];
            v71[0] = v44;
            v71[1] = "i";
            v71[2] = v69;
            v118 = InternalUtil.invokeMethodHandle();
            v118 = InternalUtil.spreadOf();
            v77 = NewGlobalRef(v118);
            v118 = sub_46EF4360ED20(env, 90159, v77);
        }
        v9 = new Object[2];
        v13 = Integer.valueOf();
        v9[0] = v13;
        v17 = Long.valueOf();
        v9[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v23 = v21.intValue();
        self.J = v23;
        if (((int)(NativeSupport.raw(90162, v118))) == 0) {
            v80 = Object.lookup();
            return;
            v82 = new Class[3];
            v82[0] = MethodHandles.Lookup.class;
            v82[1] = String.class;
            v82[2] = MethodType.class;
            v89 = MethodType.methodType();
            return;
            v80.findStatic();
            v98 = new Class[2];
            v98[0] = Integer.TYPE;
            v98[1] = Long.TYPE;
            v105 = MethodType.methodType();
            v107 = new Object[3];
            v107[0] = v80;
            v107[1] = "i";
            v107[2] = v105;
            v118 = InternalUtil.invokeMethodHandle();
            v118 = InternalUtil.spreadOf();
            v113 = NewGlobalRef(v118);
            v118 = sub_46EF4360ED20(env, 90162, v113);
        }
        v26 = new Object[2];
        v30 = Integer.valueOf();
        v26[0] = v30;
        v34 = Long.valueOf();
        v26[1] = v34;
        v38 = InternalUtil.invokeSpread();
        v40 = v38.intValue();
        self.g = v40;
    }

    // native EA: 0x46ef374f14c0  ((DZ)Z)
    // lift confidence: low
    public boolean h(double arg0, boolean arg1) {
            long v12;
            long v17;
            long v18;
            long v22;
            long v28;
            long v30;
            int v31;
            long v33;
            long v35;
            long v38;
            long v46;
            long v50;
            long v56;
            long v59;
            long v61;
            long v67;
            long v73;
            long v76;
            long v78;
            long v84;
            long v85;
            long v89;
            long v91;
            long v92;
            long v94;
            long v97;
            long v104;
            long v106;
            long v111;
            long v112;
            long v117;
            long v119;
            long v123;
            long v124;
            long v127;
            long v133;
            long v134;
            long v138;
            long v139;
            long v143;
            long v145;
            long v152;
            long v157;
            long v160;
            long v168;
            long v170;
            long v176;
            long v182;
            long v188;
            long v191;
            long v197;
            long v198;

        if (((int)(NativeSupport.raw(90158, v197))) == 0) {
            v35 = Object.lookup();
            v38 = new Class[3];
            v38[0] = MethodHandles.Lookup.class;
            v38[1] = String.class;
            v38[2] = MethodType.class;
            v46 = MethodType.methodType();
            v198 = v35.findStatic();
            return false;
            v50 = new Class[2];
            v56 = GetStaticObjectField(Long.class);
            v50[0] = v56;
            v50[1] = Long.TYPE;
            v59 = MethodType.methodType();
            v61 = new Object[3];
            v61[0] = v35;
            v61[1] = "R";
            v61[2] = v59;
            v197 = InternalUtil.invokeMethodHandle();
            v197 = InternalUtil.spreadOf();
            v67 = NewGlobalRef(v197);
            v197 = sub_46EF4360ED20(a1, 90158, v67);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        self.J = (int)(self.J + 1);
        if (v22 != 0) {
            // label LABEL_23:
            // goto LABEL_24;
            v28 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_80;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_24:
            v28 = env;
            NativeSupport.raw(a1, self, self.Q);
            // label LABEL_30:
            if (CFY.class == 0) {
                // goto LABEL_98;
            }
            v30 = env;
            v31 = NativeSupport.raw(a1, self, self.J);
            if (NativeSupport.hasException()) {
                // goto LABEL_98;
            }
            // goto LABEL_34;
            v30 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_34:
            v33 = env;
            NativeSupport.raw(a1, self, self.g, v31);
            return false;
            // goto LABEL_98;
            // goto LABEL_121;
            // label LABEL_98:
            v92 = NativeSupport.exceptionOccurred();
            // goto LABEL_122;
            // goto LABEL_181;
            v30 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_98;
            }
            // goto LABEL_30;
            // label LABEL_181:
            v92 = NativeSupport.raw(a1);
            // label LABEL_122:
            v76 = env;
            if ((NativeSupport.raw(a1, v92, Pl.class)) != 0) {
                // label LABEL_124:
                if (((int)(NativeSupport.raw(90174, v197))) == 0) {
                    v143 = Object.lookup();
                    return false;
                    v145 = new Class[3];
                    v145[0] = MethodHandles.Lookup.class;
                    v145[1] = String.class;
                    v145[2] = MethodType.class;
                    v152 = MethodType.methodType();
                    return false;
                    v143.findStatic();
                    return false;
                    v157 = new Class[3];
                    v160 = env;
                    NativeSupport.raw(a1, v157, 0, Object.class);
                    v157[1] = Long.TYPE;
                    v157[2] = Long.TYPE;
                    v168 = MethodType.methodType();
                    v170 = new Object[3];
                    v170[0] = v143;
                    v170[1] = "R";
                    v170[2] = v168;
                    v197 = InternalUtil.invokeMethodHandle();
                    v197 = InternalUtil.spreadOf();
                    v176 = NewGlobalRef(v197);
                    v197 = sub_46EF4360ED20(a1, 90174, v176);
                }
                v127 = new Object[3];
                v127[0] = v92;
                v133 = Long.valueOf();
                v127[1] = v133;
                v134 = Long.valueOf();
                v127[2] = v134;
                v138 = InternalUtil.invokeSpread();
                if (v138 == 0) {
                    return false;
                }
                // goto LABEL_135;
            }
            // label LABEL_137:
            v139 = env;
            // goto LABEL_138;
            // label LABEL_136:
            NativeSupport.raw(a1);
            // goto LABEL_137;
            // goto LABEL_79;
            // label LABEL_80:
            v73 = NativeSupport.raw(a1);
            // label LABEL_81:
            v76 = env;
            if (Pl.class == 0) {
                // goto LABEL_136;
            }
            if ((NativeSupport.raw(a1, v73, Pl.class)) == 0) {
                // goto LABEL_137;
            }
            if (((int)(NativeSupport.raw(90170, v197))) != 0) {
                // label LABEL_84:
                v33 = env;
                v78 = NativeSupport.raw(a1, 3, Object.class, 0);
                v78[0] = v73;
                if (Long.class == 0) {
                    // goto LABEL_98;
                }
                if (Long.class == 0) {
                    // goto LABEL_98;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_98;
                }
                v84 = Long.valueOf();
                v78[1] = v84;
                if (NativeSupport.hasException()) {
                    // goto LABEL_98;
                }
                v85 = Long.valueOf();
                v78[2] = v85;
                if (NativeSupport.hasException()) {
                    // goto LABEL_98;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_98;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_98;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_98;
                }
                v89 = InternalUtil.invokeSpread();
                v91 = env;
                if (NativeSupport.hasException()) {
                    v92 = NativeSupport.raw(a1);
                    // goto LABEL_122;
                }
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_98;
                }
                if (v89 != 0) {
                    Throw(v89);
                    // goto LABEL_98;
                }
                v30 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_98;
                // goto LABEL_181;
                // label LABEL_121:
                v92 = NativeSupport.raw(a1);
                // goto LABEL_122;
            }
            if (Object.class == 0) {
                // goto LABEL_98;
            }
            if (lookup == 0) {
                // goto LABEL_98;
            }
            v94 = Object.lookup();
            // goto LABEL_98;
            v33 = env;
            if (Class.class == 0) {
                // goto LABEL_121;
            }
            v97 = NativeSupport.raw(a1, 3, Class.class, 0);
            v33 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_121;
            }
            NativeSupport.raw(a1, v97, 0, MethodHandles.Lookup.class);
            v33 = env;
            if (String.class == 0) {
                // goto LABEL_121;
            }
            NativeSupport.raw(a1, v97, 1, String.class);
            v33 = env;
            if (MethodType.class == 0) {
                // goto LABEL_121;
            }
            NativeSupport.raw(a1, v97, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_98;
            }
            v104 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_98;
            }
            // goto LABEL_98;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_98;
            }
            v106 = env;
            if (self.findStatic == 0) {
                v92 = NativeSupport.raw(a1);
                // goto LABEL_122;
            }
            v191 = NativeSupport.raw(a1, aBxes);
            v94.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_98;
            }
            if (Pl.class == 0) {
                v138 = NativeSupport.exceptionOccurred();
                // label LABEL_135:
                v139 = env;
                // label LABEL_138:
                NativeSupport.raw(a1, v138);
                return false;
            }
            v111 = env;
            v112 = NativeSupport.raw(a1, 3, Class.class, 0, v191, v104, MethodHandles.Lookup.class);
            v111 = env;
            NativeSupport.raw(a1, v112, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_120:
                v124 = NativeSupport.exceptionOccurred();
                // goto LABEL_192;
            }
            v117 = env;
            if (Long.TYPE == 0) {
                v124 = NativeSupport.raw(a1);
                // goto LABEL_192;
            }
            v119 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v112[1] = v119;
            v112[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_120;
            }
            v123 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_120;
            }
            v111 = env;
            v182 = NativeSupport.raw(a1, 3, Object.class, 0, v112);
            v182[0] = v94;
            v182[1] = "R";
            v182[2] = v123;
            v197 = InternalUtil.invokeMethodHandle();
            v197 = InternalUtil.spreadOf();
            v188 = NewGlobalRef(v197);
            v197 = sub_46EF4360ED20(a1, 90170, v188);
            // goto LABEL_84;
            // goto LABEL_120;
            v124 = NativeSupport.raw(a1);
            // label LABEL_192:
            if ((v124 instanceof Pl) != 0) {
                // goto LABEL_124;
            }
            // goto LABEL_137;
            // label LABEL_79:
            v73 = NativeSupport.exceptionOccurred();
            // goto LABEL_81;
        }
        if (arg1 == 0) {
            if ((arg0 > self.Q) || (, self.Q <= arg0)) {
            }
            // goto LABEL_23;
        }
    }

    // native EA: 0x46ef374f4bd0  ((La/z1;)Z)
    // lift confidence: low
    public boolean V(z1 arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v24;
            long v25;
            long v31;
            long v32;
            long v36;
            long v39;
            long v45;
            long v46;
            long v50;
            long v52;
            long v55;
            long v57;
            long v64;
            long v69;
            long v75;
            long v78;
            long v80;
            long v86;
            long v88;
            long v89;
            long v91;
            long v97;
            long v99;
            long v105;
            long v107;
            long v113;
            long v117;
            long v119;
            long v125;
            long v127;
            long v129;
            long v132;
            long v135;
            long v143;
            long v149;
            long v153;
            long v155;
            long v161;
            long v164;
            long v166;
            long v167;
            long v173;
            long v174;
            long v178;
            long v180;
            long v181;
            long v183;
            long v186;
            long v190;
            long v192;
            long v197;
            long v198;
            long v203;
            long v205;
            long v208;
            long v209;
            long v213;
            long v214;
            long v220;
            long v221;
            long v225;
            long v227;
            long v228;
            long v230;
            long v233;
            long v237;
            long v239;
            long v244;
            long v245;
            long v250;
            long v252;
            long v255;
            long v256;
            long v259;
            long v260;
            long v266;
            long v267;
            long v271;
            long v273;
            long v274;
            long v276;
            long v279;
            long v283;
            long v285;
            long v290;
            long v291;
            long v296;
            long v298;
            long v301;
            long v302;
            long v306;
            long v307;
            long v313;
            long v314;
            long v318;
            long v320;
            long v321;
            long v323;
            long v330;
            long v332;
            long v337;
            long v338;
            long v343;
            long v345;
            long v348;
            long v349;
            long v352;
            long v357;
            long v358;
            long v362;
            long v363;
            long v366;
            long v368;
            long v375;
            long v380;
            long v389;
            long v391;
            long v397;
            long v399;
            long v401;
            long v403;
            long v406;
            long v408;
            long v414;
            long v418;
            long v424;
            long v428;
            long v434;
            long v438;
            long v444;
            long v448;
            long v449;
            long v455;
            long v456;
            long v460;
            long v463;
            long v465;
            long v466;
            long v473;
            long v475;
            long v481;
            long v483;
            long v489;
            long v492;
            long v494;
            long v500;
            long v502;
            long v508;
            long v509;
            long v513;
            long v515;
            long v517;
            long v518;
            long v520;
            long v527;
            long v529;
            long v535;
            long v537;
            long v543;
            long v546;
            long v548;
            long v554;
            long v556;
            long v564;
            long v566;
            long v568;
            long v570;
            long v578;
            long v579;
            long v580;
            double v581;
            long v582;
            long v585;

        v9 = CFY.a ^ 0x52946644B2D;
        if (((int)(NativeSupport.raw(90166, v578))) == 0) {
            v55 = Object.lookup();
            return false;
            v57 = new Class[3];
            v57[0] = MethodHandles.Lookup.class;
            v57[1] = String.class;
            v57[2] = MethodType.class;
            v64 = MethodType.methodType();
            v585 = v55.findStatic();
            return false;
            v69 = new Class[2];
            v75 = GetStaticObjectField(Long.class);
            v69[0] = v75;
            v69[1] = Long.TYPE;
            v78 = MethodType.methodType();
            v80 = new Object[3];
            v80[0] = v55;
            v80[1] = "R";
            v80[2] = v78;
            v578 = InternalUtil.invokeMethodHandle();
            v578 = InternalUtil.spreadOf();
            v86 = NewGlobalRef(v578);
            v578 = sub_46EF4360ED20(a1, 90166, v86);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(90169, v578))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_79;
            }
            if (lookup == 0) {
                // goto LABEL_79;
            }
            v88 = Object.lookup();
            // goto LABEL_79;
            v24 = env;
            if (Class.class == 0) {
                // goto LABEL_135;
            }
            v91 = NativeSupport.raw(a1, 3, Class.class, 0);
            v24 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_135;
            }
            NativeSupport.raw(a1, v91, 0, MethodHandles.Lookup.class);
            v24 = env;
            if (String.class == 0) {
                // goto LABEL_135;
            }
            NativeSupport.raw(a1, v91, 1, String.class);
            v24 = env;
            if (MethodType.class == 0) {
                // goto LABEL_135;
            }
            NativeSupport.raw(a1, v91, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_79;
            }
            v97 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_79;
            }
            // goto LABEL_79;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_79;
            }
            v99 = env;
            if (self.findStatic == 0) {
                // goto LABEL_345;
            }
            NativeSupport.raw(a1, aBxes);
            v88.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_79;
            }
            if (Double.class == 0) {
                // goto LABEL_79;
            }
            v105 = env;
            if (Double.TYPE == 0) {
                // goto LABEL_349;
            }
            v585 = NativeSupport.raw(a1, Double.class, Double.TYPE);
            v24 = env;
            if (Class.class == 0) {
                // goto LABEL_135;
            }
            v107 = NativeSupport.raw(a1, 3, Class.class, 0);
            v24 = env;
            if (Object.class == 0) {
                // goto LABEL_135;
            }
            NativeSupport.raw(a1, v107, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_79;
            }
            v105 = env;
            if (Long.TYPE == 0) {
                // label LABEL_349:
                v89 = NativeSupport.raw(a1);
                // label LABEL_136:
                v164 = env;
                if (Pl.class == 0) {
                    // goto LABEL_314;
                }
                if ((NativeSupport.raw(a1, v89, Pl.class)) == 0) {
                    // goto LABEL_315;
                }
                v581 = 3.146829416234387e-229;
                if (((int)(NativeSupport.raw(90175, v578))) != 0) {
                    // label LABEL_139:
                    v166 = env;
                    v167 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v167[0] = v89;
                    v173 = Long.valueOf();
                    v167[1] = v173;
                    v174 = Long.valueOf();
                    v167[2] = v174;
                    v178 = InternalUtil.invokeSpread();
                    if (v178 != 0) {
                        Throw();
                    } else {
                        v399 = env;
                        if (NullPointerException.class == 0) {
                            v181 = NativeSupport.raw(a1);
                            // goto LABEL_176;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_155;
                    // goto LABEL_175;
                }
                // label LABEL_155:
                v181 = NativeSupport.exceptionOccurred();
                // label LABEL_176:
                v164 = env;
                if (Pl.class == 0) {
                    // goto LABEL_314;
                }
                if ((NativeSupport.raw(a1, v181, Pl.class)) == 0) {
                    // goto LABEL_315;
                }
                // label LABEL_178:
                // goto LABEL_179;
                v166 = env;
                if (Class.class == 0) {
                    // goto LABEL_175;
                }
                v183 = NativeSupport.raw(a1, 3, Class.class, 0);
                v166 = env;
                // label LABEL_175:
                v181 = NativeSupport.raw(a1);
                // goto LABEL_176;
                NativeSupport.raw(a1, v183, 2, v186);
                if (methodType == 0) {
                    // goto LABEL_155;
                }
                v190 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_155;
                }
                // goto LABEL_155;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_155;
                }
                v192 = env;
                if (self.findStatic == 0) {
                    v181 = NativeSupport.raw(a1);
                    // goto LABEL_176;
                }
                v564 = NativeSupport.raw(a1, aBxes);
                v180.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_155;
                }
                if (Pl.class == 0) {
                    // goto LABEL_351;
                }
                v197 = env;
                v198 = NativeSupport.raw(a1, 3, Class.class, 0, v564, v190);
                v197 = env;
                NativeSupport.raw(a1, v198, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_174;
                }
                v203 = env;
                if (Long.TYPE == 0) {
                    v209 = NativeSupport.raw(a1);
                    // goto LABEL_375;
                }
                v205 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v198[1] = v205;
                v198[2] = Long.TYPE;
                // label LABEL_174:
                // label LABEL_375:
                if ((v209 instanceof Pl) == 0) {
                    // goto LABEL_411;
                }
                // label LABEL_179:
                v581 = 3.146829416234387e-229;
                if (((int)(NativeSupport.raw(90182, v578))) != 0) {
                    // goto LABEL_180;
                }
                // label LABEL_196:
                v228 = NativeSupport.exceptionOccurred();
                // label LABEL_217:
                v164 = env;
                if (Pl.class == 0) {
                    // goto LABEL_314;
                }
                if ((NativeSupport.raw(a1, v228, Pl.class)) == 0) {
                    // goto LABEL_315;
                }
                // goto LABEL_219;
                v213 = env;
                if (Class.class == 0) {
                    // goto LABEL_216;
                }
                v230 = NativeSupport.raw(a1, 3, Class.class, 0);
                v213 = env;
                // label LABEL_216:
                v228 = NativeSupport.raw(a1);
                // goto LABEL_217;
                NativeSupport.raw(a1, v230, 2, v233);
                if (methodType == 0) {
                    // goto LABEL_196;
                }
                v237 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_196;
                }
                // goto LABEL_196;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_196;
                }
                v239 = env;
                if (self.findStatic == 0) {
                    v228 = NativeSupport.raw(a1);
                    // goto LABEL_217;
                }
                v566 = NativeSupport.raw(a1, aBxes);
                v227.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_196;
                }
                if (Pl.class == 0) {
                    // goto LABEL_351;
                }
                v244 = env;
                v245 = NativeSupport.raw(a1, 3, Class.class, 0, v566, v237);
                v244 = env;
                NativeSupport.raw(a1, v245, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_215;
                }
                v250 = env;
                if (Long.TYPE == 0) {
                    v256 = NativeSupport.raw(a1);
                    // goto LABEL_387;
                }
                v252 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v245[1] = v252;
                v245[2] = Long.TYPE;
                // label LABEL_215:
                // label LABEL_387:
                if ((v256 instanceof Pl) == 0) {
                    // goto LABEL_411;
                }
                // label LABEL_220:
                v581 = 3.146829416234387e-229;
                if (((int)(NativeSupport.raw(90185, v578))) != 0) {
                    // goto LABEL_221;
                }
                // label LABEL_237:
                v274 = NativeSupport.exceptionOccurred();
                // label LABEL_258:
                v164 = env;
                if (Pl.class == 0) {
                    // goto LABEL_314;
                }
                if ((NativeSupport.raw(a1, v274, Pl.class)) == 0) {
                    // goto LABEL_315;
                }
                // goto LABEL_260;
                v259 = env;
                if (Class.class == 0) {
                    // goto LABEL_257;
                }
                v276 = NativeSupport.raw(a1, 3, Class.class, 0);
                v259 = env;
                // label LABEL_257:
                v274 = NativeSupport.raw(a1);
                // goto LABEL_258;
                NativeSupport.raw(a1, v276, 2, v279);
                if (methodType == 0) {
                    // goto LABEL_237;
                }
                v283 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_237;
                }
                // goto LABEL_237;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_237;
                }
                v285 = env;
                if (self.findStatic == 0) {
                    v274 = NativeSupport.raw(a1);
                    // goto LABEL_258;
                }
                v568 = NativeSupport.raw(a1, aBxes);
                v273.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_237;
                }
                v290 = env;
                v291 = NativeSupport.raw(a1, 3, Class.class, 0, v568, v283);
                v290 = env;
                NativeSupport.raw(a1, v291, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_256;
                }
                v296 = env;
                if (Long.TYPE == 0) {
                    v302 = NativeSupport.raw(a1);
                    // goto LABEL_398;
                }
                v298 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v291[1] = v298;
                v291[2] = Long.TYPE;
                // label LABEL_256:
                // label LABEL_398:
                if ((v302 instanceof Pl) == 0) {
                    // goto LABEL_411;
                }
                // label LABEL_261:
                v581 = 3.146829416234387e-229;
                if (((int)(NativeSupport.raw(90191, v578))) != 0) {
                    // goto LABEL_262;
                }
                if (Object.class == 0) {
                    // goto LABEL_278;
                }
                if (lookup == 0) {
                    // goto LABEL_278;
                }
                v320 = Object.lookup();
                // goto LABEL_278;
                v306 = env;
                if (Class.class == 0) {
                    // goto LABEL_298;
                }
                v323 = NativeSupport.raw(a1, 3, Class.class, 0);
                v306 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_298;
                }
                NativeSupport.raw(a1, v323, 0, MethodHandles.Lookup.class);
                v306 = env;
                if (String.class == 0) {
                    // goto LABEL_298;
                }
                NativeSupport.raw(a1, v323, 1, String.class);
                v306 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_298;
                }
                NativeSupport.raw(a1, v323, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_278;
                }
                v330 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_278;
                }
                // goto LABEL_278;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_278;
                }
                v332 = env;
                if (self.findStatic == 0) {
                    v321 = NativeSupport.raw(a1);
                    // goto LABEL_299;
                }
                v570 = NativeSupport.raw(a1, aBxes);
                v320.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_278;
                }
                v337 = env;
                v338 = NativeSupport.raw(a1, 3, Class.class, 0, v570, v330);
                v337 = env;
                NativeSupport.raw(a1, v338, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_297:
                    v349 = NativeSupport.exceptionOccurred();
                    // goto LABEL_409;
                }
                v343 = env;
                if (Long.TYPE == 0) {
                    v349 = NativeSupport.raw(a1);
                    // goto LABEL_409;
                }
                v345 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v338[1] = v345;
                v338[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_297;
                }
                v348 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_297;
                }
                v337 = env;
                v438 = NativeSupport.raw(a1, 3, Object.class, 0, v338);
                v438[0] = v320;
                v438[1] = "R";
                v438[2] = v348;
                v578 = InternalUtil.invokeMethodHandle();
                v578 = InternalUtil.spreadOf();
                v444 = NewGlobalRef(v578);
                v578 = sub_46EF4360ED20(a1, 90191, v444);
                // label LABEL_262:
                v306 = env;
                v307 = NativeSupport.raw(a1, 3, Object.class, 0);
                v307[0] = v302;
                if (Long.class == 0) {
                    // goto LABEL_278;
                }
                if (Long.class == 0) {
                    // goto LABEL_278;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_278;
                }
                v313 = Long.valueOf();
                v307[1] = v313;
                if (NativeSupport.hasException()) {
                    // goto LABEL_278;
                }
                v314 = Long.valueOf();
                v307[2] = v314;
                if (NativeSupport.hasException()) {
                    // goto LABEL_278;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_278;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_278;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_278;
                }
                v318 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_278;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_278;
                }
                if (v318 != 0) {
                    Throw();
                    // label LABEL_278:
                    v321 = NativeSupport.exceptionOccurred();
                    // goto LABEL_299;
                }
                v406 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_278;
                v321 = NativeSupport.raw(a1);
                // label LABEL_299:
                v164 = env;
                if ((NativeSupport.raw(a1, v321, Pl.class)) != 0) {
                    // label LABEL_301:
                    // label LABEL_302:
                    v581 = 3.146829416234387e-229;
                    if (((int)(NativeSupport.raw(90194, v578))) == 0) {
                        v366 = Object.lookup();
                        return false;
                        v368 = new Class[3];
                        v368[0] = MethodHandles.Lookup.class;
                        v368[1] = String.class;
                        v368[2] = MethodType.class;
                        v375 = MethodType.methodType();
                        return false;
                        v366.findStatic();
                        return false;
                        v380 = new Class[3];
                        v380[0] = Object.class;
                        v380[1] = Long.TYPE;
                        v380[2] = Long.TYPE;
                        v389 = MethodType.methodType();
                        v391 = new Object[3];
                        v391[0] = v366;
                        v391[1] = "R";
                        v391[2] = v389;
                        v578 = InternalUtil.invokeMethodHandle();
                        v578 = InternalUtil.spreadOf();
                        v397 = NewGlobalRef(v578);
                        v578 = sub_46EF4360ED20(a1, 90194, v397);
                    }
                    v352 = new Object[3];
                    v352[0] = v321;
                    v357 = Long.valueOf();
                    v352[1] = v357;
                    v358 = Long.valueOf();
                    v352[2] = v358;
                    v362 = InternalUtil.invokeSpread();
                    if (v362 == 0) {
                        // label LABEL_362:
                        return false;
                    }
                    v363 = env;
                    // label LABEL_316:
                    NativeSupport.raw(a1);
                    return false;
                }
                // label LABEL_315:
                v363 = env;
                // goto LABEL_316;
                // label LABEL_314:
                NativeSupport.raw(a1);
                // goto LABEL_315;
                // label LABEL_298:
                v321 = NativeSupport.raw(a1);
                // goto LABEL_299;
                // goto LABEL_297;
                v349 = NativeSupport.raw(a1);
                // label LABEL_409:
                if ((v349 instanceof Pl) != 0) {
                    // goto LABEL_302;
                }
                // label LABEL_411:
                v363 = env;
                // goto LABEL_316;
                // goto LABEL_351;
                v290 = env;
                v428 = NativeSupport.raw(a1, 3, Object.class, 0, v291);
                v428[0] = v273;
                v428[1] = "R";
                v428[2] = v301;
                v578 = InternalUtil.invokeMethodHandle();
                v578 = InternalUtil.spreadOf();
                v434 = NewGlobalRef(v578);
                v578 = sub_46EF4360ED20(a1, 90185, v434);
                // label LABEL_221:
                v259 = env;
                v260 = NativeSupport.raw(a1, 3, Object.class, 0);
                v260[0] = v349;
                v266 = Long.valueOf();
                v260[1] = v266;
                v267 = Long.valueOf();
                v260[2] = v267;
                v271 = InternalUtil.invokeSpread();
                if (v271 != 0) {
                    Throw();
                } else {
                    v403 = env;
                    if (NullPointerException.class == 0) {
                        v274 = NativeSupport.raw(a1);
                        // goto LABEL_258;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_237;
                // goto LABEL_257;
                // goto LABEL_256;
                v302 = NativeSupport.raw(a1);
                // goto LABEL_398;
                // label LABEL_351:
                NativeSupport.exceptionOccurred();
                // label LABEL_352:
                // goto LABEL_315;
                v244 = env;
                v418 = NativeSupport.raw(a1, 3, Object.class, 0, v245);
                v418[0] = v227;
                v418[1] = "R";
                v418[2] = v255;
                v578 = InternalUtil.invokeMethodHandle();
                v578 = InternalUtil.spreadOf();
                v424 = NewGlobalRef(v578);
                v578 = sub_46EF4360ED20(a1, 90182, v424);
                // label LABEL_180:
                v213 = env;
                v214 = NativeSupport.raw(a1, 3, Object.class, 0);
                v214[0] = v271;
                v220 = Long.valueOf();
                v214[1] = v220;
                v221 = Long.valueOf();
                v214[2] = v221;
                v225 = InternalUtil.invokeSpread();
                if (v225 != 0) {
                    Throw();
                } else {
                    v401 = env;
                    if (NullPointerException.class == 0) {
                        v228 = NativeSupport.raw(a1);
                        // goto LABEL_217;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_196;
                // goto LABEL_216;
                // goto LABEL_215;
                v256 = NativeSupport.raw(a1);
                // goto LABEL_387;
                v197 = env;
                v408 = NativeSupport.raw(a1, 3, Object.class, 0, v198);
                v408[0] = v180;
                v408[1] = "R";
                v408[2] = v208;
                v578 = InternalUtil.invokeMethodHandle();
                v578 = InternalUtil.spreadOf();
                v414 = NewGlobalRef(v578);
                v578 = sub_46EF4360ED20(a1, 90175, v414);
                // goto LABEL_139;
                // goto LABEL_174;
                v209 = NativeSupport.raw(a1);
                // goto LABEL_375;
            }
            v113 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v107[1] = v113;
            v107[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_79;
            }
            v117 = MethodType.class.method();
            if (NativeSupport.hasException()) {
                // goto LABEL_79;
            }
            v24 = env;
            if (Object.class == 0) {
                // goto LABEL_135;
            }
            v119 = NativeSupport.raw(a1, 3, Object.class, 0, v107, v97);
            v119[0] = v88;
            v119[1] = "a";
            v119[2] = v117;
            if (InternalUtil.class == 0) {
                // goto LABEL_79;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_79;
            }
            v578 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_79;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_79;
            }
            v578 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_79;
            }
            v125 = NewGlobalRef(v578);
            v578 = sub_46EF4360ED20(a1, 90169, v125);
        }
        v24 = env;
        if (Object.class == 0) {
            // goto LABEL_135;
        }
        v25 = NativeSupport.raw(a1, 3, Object.class, 0, v11);
        v25[0] = COERCE_DOUBLE(v581);
        if (Long.class == 0) {
            // goto LABEL_79;
        }
        if (Long.class == 0) {
            // goto LABEL_79;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_79;
        }
        v31 = Long.valueOf();
        v25[1] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_79;
        }
        v32 = Long.valueOf();
        v25[2] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_79;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_79;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_79;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_79;
        }
        v36 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_79;
        }
        if (Double.class == 0) {
            // goto LABEL_79;
        }
        if (self.doubleValue == 0) {
            // goto LABEL_79;
        }
        v581 = v36.doubleValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_79;
        }
        if (((int)(NativeSupport.raw(90172, v578))) != 0) {
            // goto LABEL_30;
        }
        // label LABEL_79:
        v89 = NativeSupport.exceptionOccurred();
        // goto LABEL_136;
        v24 = env;
        if (Class.class == 0) {
            // goto LABEL_135;
        }
        v129 = NativeSupport.raw(a1, 3, Class.class, 0);
        v24 = env;
        // label LABEL_135:
        v89 = NativeSupport.raw(a1);
        // goto LABEL_136;
        NativeSupport.raw(a1, v129, 2, v132);
        if (methodType == 0) {
            // goto LABEL_79;
        }
        v135 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_79;
        }
        // goto LABEL_79;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_79;
        }
        v99 = env;
        NativeSupport.raw(a1, aBxes);
        v127.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_79;
        }
        if (Boolean.class == 0) {
            // goto LABEL_79;
        }
        v105 = env;
        v585 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v24 = env;
        if (Class.class == 0) {
            // goto LABEL_135;
        }
        v143 = NativeSupport.raw(a1, 3, Class.class, 0);
        v24 = env;
        if (Object.class == 0) {
            // goto LABEL_135;
        }
        NativeSupport.raw(a1, v143, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_79;
        }
        v105 = env;
        v149 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v143[1] = v149;
        v143[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_79;
        }
        v153 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_79;
        }
        v24 = env;
        v155 = NativeSupport.raw(a1, 3, Object.class, 0, v143, v135);
        v155[0] = v127;
        v155[1] = "a";
        v155[2] = v153;
        v578 = InternalUtil.invokeMethodHandle();
        v578 = InternalUtil.spreadOf();
        v161 = NewGlobalRef(v578);
        v578 = sub_46EF4360ED20(a1, 90172, v161);
        // label LABEL_30:
        v24 = env;
        v39 = NativeSupport.raw(a1, 3, Object.class, 0);
        v39[0] = arg0;
        v45 = Long.valueOf();
        v39[1] = v45;
        v46 = Long.valueOf();
        v39[2] = v46;
        v50 = InternalUtil.invokeSpread();
        v582 = (int)(v50.booleanValue());
        if (v21 != 0) {
            // goto LABEL_46;
        }
        if (((int)v582) != 0) {
            // label LABEL_45:
            v582 = true;
            // label LABEL_46:
            if (v225 != 0) {
                v580 = v225.h(v581);
                return false;
            }
            // goto LABEL_362;
        }
        if (((int)(NativeSupport.raw(90178, v578))) != 0) {
            // label LABEL_413:
            v448 = env;
            v449 = NativeSupport.raw(a1, 3, Object.class, 0);
            v449[0] = arg0;
            v455 = Long.valueOf();
            v449[1] = v455;
            v456 = Long.valueOf();
            v449[2] = v456;
            v460 = InternalUtil.invokeSpread();
            v582 = (int)(v460.booleanValue());
            if (((int)v582) != 0) {
                // goto LABEL_45;
            }
            if (((int)(NativeSupport.raw(90187, v578))) != 0) {
                // label LABEL_457:
                v465 = env;
                v502 = NativeSupport.raw(a1, 3, Object.class, 0);
                v502[0] = arg0;
                v508 = Long.valueOf();
                v502[1] = v508;
                v509 = Long.valueOf();
                v502[2] = v509;
                v513 = InternalUtil.invokeSpread();
                v582 = (int)(v513.booleanValue());
                v52 = v582 != 0;
                // goto LABEL_45;
                // goto LABEL_470;
                // goto LABEL_508;
            }
            // label LABEL_470:
            v515 = NativeSupport.exceptionOccurred();
            // goto LABEL_509;
            v465 = env;
            v466 = NativeSupport.raw(a1, 3, Class.class, 0);
            v465 = env;
            NativeSupport.raw(a1, v466, 0, MethodHandles.Lookup.class);
            v465 = env;
            NativeSupport.raw(a1, v466, 1, String.class);
            v465 = env;
            NativeSupport.raw(a1, v466, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_470;
            }
            v473 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_470;
            }
            // goto LABEL_470;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_470;
            }
            v475 = env;
            if (self.findStatic == 0) {
                v515 = NativeSupport.raw(a1);
                // goto LABEL_509;
            }
            NativeSupport.raw(a1, aBxes);
            v579 = v463.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_470;
            }
            if (Boolean.class == 0) {
                // goto LABEL_470;
            }
            v481 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_507;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v465 = env;
            if (Class.class == 0) {
                // goto LABEL_508;
            }
            v483 = NativeSupport.raw(a1, 3, Class.class, 0);
            v465 = env;
            if (Object.class == 0) {
                // goto LABEL_508;
            }
            NativeSupport.raw(a1, v483, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_470;
            }
            v481 = env;
            if (Long.TYPE == 0) {
                // label LABEL_507:
                v515 = NativeSupport.raw(a1);
                // goto LABEL_509;
            }
            v489 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v483[1] = v489;
            v483[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_470;
            }
            v492 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_470;
            }
            v465 = env;
            v494 = NativeSupport.raw(a1, 3, Object.class, 0, v483, v473);
            v494[0] = v463;
            v494[1] = "a";
            v494[2] = v492;
            v578 = InternalUtil.invokeMethodHandle();
            v578 = InternalUtil.spreadOf();
            v500 = NewGlobalRef(v578);
            v578 = sub_46EF4360ED20(a1, 90187, v500);
            // goto LABEL_457;
            // goto LABEL_470;
            // label LABEL_508:
            v515 = NativeSupport.raw(a1);
            // label LABEL_509:
            v556 = env;
            if ((NativeSupport.raw(a1, v515, Pl.class)) == 0) {
                if ((v515 instanceof Pl) == 0) {
                    // goto LABEL_315;
                }
                // goto LABEL_301;
            }
            // label LABEL_260:
            // goto LABEL_261;
            // label LABEL_513:
            NativeSupport.raw(a1);
            // goto LABEL_352;
            // goto LABEL_474;
            // goto LABEL_501;
        }
        // label LABEL_474:
        v518 = NativeSupport.exceptionOccurred();
        // goto LABEL_502;
        v448 = env;
        v520 = NativeSupport.raw(a1, 3, Class.class, 0);
        v448 = env;
        NativeSupport.raw(a1, v520, 0, MethodHandles.Lookup.class);
        v448 = env;
        NativeSupport.raw(a1, v520, 1, String.class);
        v448 = env;
        NativeSupport.raw(a1, v520, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_474;
        }
        v527 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_474;
        }
        // goto LABEL_474;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_474;
        }
        v529 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, aBxes);
            v579 = v517.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_474;
            }
            if (Boolean.class == 0) {
                // goto LABEL_474;
            }
            v535 = env;
            v585 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v448 = env;
            if (Class.class == 0) {
                // goto LABEL_501;
            }
            v537 = NativeSupport.raw(a1, 3, Class.class, 0);
            v448 = env;
            if (Object.class == 0) {
                // goto LABEL_501;
            }
            NativeSupport.raw(a1, v537, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_474;
            }
            v535 = env;
            v543 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v537[1] = v543;
            v537[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_474;
            }
            v546 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_474;
            }
            v448 = env;
            v548 = NativeSupport.raw(a1, 3, Object.class, 0, v537, v527);
            v548[0] = v517;
            v548[1] = "a";
            v548[2] = v546;
            v578 = InternalUtil.invokeMethodHandle();
            v578 = InternalUtil.spreadOf();
            v554 = NewGlobalRef(v578);
            v578 = sub_46EF4360ED20(a1, 90178, v554);
            // goto LABEL_413;
            // goto LABEL_474;
            // goto LABEL_501;
            v518 = NativeSupport.raw(a1);
        } else {
            v518 = NativeSupport.raw(a1);
        }
        // label LABEL_502:
        v556 = env;
        if (Pl.class == 0) {
            // goto LABEL_513;
        }
        if ((NativeSupport.raw(a1, v518, Pl.class)) == 0) {
            if ((v518 instanceof Pl) == 0) {
                // goto LABEL_315;
            }
            // label LABEL_219:
            // goto LABEL_220;
        }
        // goto LABEL_178;
        // label LABEL_501:
        v518 = NativeSupport.raw(a1);
        // goto LABEL_502;
        // goto LABEL_79;
        // goto LABEL_135;
        // goto LABEL_79;
        // goto LABEL_135;
        // goto LABEL_349;
        // label LABEL_345:
        v89 = NativeSupport.raw(a1);
        // goto LABEL_136;
    }

    // native EA: 0x46ef374faea0  (()I)
    // lift confidence: high
    public int v() {
            return self.g;
    }

    // native EA: 0x46ef374fafa0  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean test(Object arg0) {
            byte v7;

        v7 = arg0 instanceof z1;
        if (v7 == 0) {
            // label LABEL_8:
            return false;
        }
        self.V(arg0);
        return false;
        // goto LABEL_8;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef374fb0f0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef374fb100  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0xCFB;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (CFY.c == 0) {
            // goto LABEL_206;
        }
        v158 = CFY.c.get(v9);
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
        if (CFY.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= CFY.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(CFY.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(CFY.b, v40, 2);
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
        if (CFY.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = CFY.d.get(v158);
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
            if (((int)(NativeSupport.raw(90189, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 90189, v119);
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
            if (((int)(NativeSupport.raw(90193, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 90193, v125);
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
                        if (((int)(NativeSupport.raw(90197, v181))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x460043002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 90197, v155);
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
            if (CFY.class == 0) {
                // goto LABEL_185;
            }
            if (CFY.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (CFY.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, CFY.class, CFY.d);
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
        if (CFY.c == 0) {
            // goto LABEL_206;
        }
        v158 = CFY.c.putIfAbsent(v9);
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

    // native EA: 0x46ef374fd580  ((IJIIJ)I)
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

    // native EA: 0x46ef374fd680  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = CFY.a(v73);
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

    // native EA: 0x46ef374fe280  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (CFY.class == 0) {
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
        if (((int)(NativeSupport.raw(90201, v100))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(&0x460043002F0061);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 90201, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(90203, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 90203, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(90204, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 90204, v86);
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

    // native EA: 0x46ef374ff4f0  ((JJ)I)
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
        if (CFY.class == 0) {
            // goto LABEL_138;
        }
        if (CFY.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CFY.f == 0) {
            // goto LABEL_135;
        }
        if (v6 >= CFY.f.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (CFY.f[0] != 0) {
            // goto LABEL_7;
        }
        if (CFY.class == 0) {
            // goto LABEL_138;
        }
        if (CFY.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CFY.e == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= CFY.e.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((CFY.e[0] != 0) && ((CFY.e[0] instanceof String) != 0)) {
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
                    v62 = (0 + ((v5 >> 35) & 0x7F)) + (((0 + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = CFY.e[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (CFY.e[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = CFY.e[0].toCharArray();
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
                        if (CFY.class == 0) {
                            break;
                        }
                        if (CFY.f == 0) {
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
                        if (CFY.f == 0) {
                            // goto LABEL_135;
                        }
                        CFY.f[(int)v6] = v50;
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

    // native EA: 0x46ef375003b0  (()V)
    // lift confidence: low
    private static void a() {
            long v33;
            long v35;
            long v37;
            long v39;
            long v40;
            long v42;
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
            long v77;
            long v78;
            long v79;
            long v80;
            long v81;
            long v82;
            long v83;
            long v84;
            long v85;
            long v86;
            long v87;
            long v88;
            long v89;
            long v90;
            Object[] v110 = new Object[4];
            Object[] v112 = new Object[5];
            Object[] v115 = new Object[5];
            Object[] v117 = new Object[5];
            Object[] v119 = new Object[5];
            Object[] v121 = new Object[8];
            Object[] v124 = new Object[4];
            Object[] v125 = new Object[4];
            Object[] v126 = new Object[4];
            Object[] v127 = new Object[11];

        if (((int)(NativeSupport.raw(90205, v90))) != 0) {
            if (CFY.e == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            v33 = NativeSupport.newString(&0x500065007C000D);
            v90 = v33.intern();
            v35 = NewGlobalRef(v90);
            v90 = sub_46EF4360ED20(env, 90205, v35);
            if (CFY.e == 0) {
                // goto LABEL_65;
            }
        }
        CFY.e[0] = v90;
        CFY.e[1] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(90206, v89))) != 0) {
            if (CFY.f == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v37 = NativeSupport.newString(stack);
            v89 = v37.intern();
            v39 = NewGlobalRef(v89);
            v89 = sub_46EF4360ED20(env, 90206, v39);
            if (CFY.f == 0) {
                // goto LABEL_65;
            }
        }
        CFY.f[1] = v89;
        if (((int)(NativeSupport.raw(90207, v88))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v40 = NativeSupport.newString(&0x100069001C0009);
            v88 = v40.intern();
            v42 = NewGlobalRef(v88);
            v88 = sub_46EF4360ED20(env, 90207, v42);
        }
        CFY.e[2] = v88;
        if (((int)(NativeSupport.raw(90208, v87))) != 0) {
        } else {
            __rdtsc();
            v43 = NativeSupport.newString(&0x1004F0047002B);
            v87 = v43.intern();
            v45 = NewGlobalRef(v87);
            v87 = sub_46EF4360ED20(env, 90208, v45);
        }
        CFY.e[3] = v87;
        CFY.e[4] = Double.TYPE;
        if (((int)(NativeSupport.raw(90209, v86))) != 0) {
            if (CFY.f != 0) {
                // goto LABEL_33;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v46 = NativeSupport.newString(stack);
            v86 = v46.intern();
            v48 = NewGlobalRef(v86);
            v86 = sub_46EF4360ED20(env, 90209, v48);
            if (CFY.f != 0) {
                // label LABEL_33:
                CFY.f[4] = v86;
                if (((int)(NativeSupport.raw(90210, v85))) != 0) {
                } else {
                    __rdtsc();
                    v49 = NativeSupport.newString(&0x4005E003A005E);
                    v85 = v49.intern();
                    v51 = NewGlobalRef(v85);
                    v85 = sub_46EF4360ED20(env, 90210, v51);
                }
                CFY.e[5] = v85;
                if (((int)(NativeSupport.raw(90211, v84))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v52 = NativeSupport.newString(stack);
                    v84 = v52.intern();
                    v54 = NewGlobalRef(v84);
                    v84 = sub_46EF4360ED20(env, 90211, v54);
                }
                CFY.e[6] = v84;
                if (((int)(NativeSupport.raw(90212, v83))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v55 = NativeSupport.newString(stack);
                    v83 = v55.intern();
                    v57 = NewGlobalRef(v83);
                    v83 = sub_46EF4360ED20(env, 90212, v57);
                }
                CFY.e[7] = v83;
                if (((int)(NativeSupport.raw(90213, v82))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v58 = NativeSupport.newString(stack);
                    v82 = v58.intern();
                    v60 = NewGlobalRef(v82);
                    v82 = sub_46EF4360ED20(env, 90213, v60);
                }
                CFY.e[8] = v82;
                if (((int)(NativeSupport.raw(90214, v81))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v61 = NativeSupport.newString(stack);
                    v81 = v61.intern();
                    v63 = NewGlobalRef(v81);
                    v81 = sub_46EF4360ED20(env, 90214, v63);
                }
                CFY.e[9] = v81;
                if (((int)(NativeSupport.raw(90216, v80))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v64 = NativeSupport.newString(stack);
                    v80 = v64.intern();
                    v66 = NewGlobalRef(v80);
                    v80 = sub_46EF4360ED20(env, 90216, v66);
                }
                CFY.e[10] = v80;
                if (((int)(NativeSupport.raw(90218, v79))) != 0) {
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
                    v67 = NativeSupport.newString(stack);
                    v79 = v67.intern();
                    v69 = NewGlobalRef(v79);
                    v79 = sub_46EF4360ED20(env, 90218, v69);
                }
                CFY.e[11] = v79;
                if (((int)(NativeSupport.raw(90219, v78))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v70 = NativeSupport.newString(stack);
                    v78 = v70.intern();
                    v72 = NewGlobalRef(v78);
                    v78 = sub_46EF4360ED20(env, 90219, v72);
                }
                CFY.e[12] = v78;
                if (((int)(NativeSupport.raw(90220, v77))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v73 = NativeSupport.newString(stack);
                    v77 = v73.intern();
                    v75 = NewGlobalRef(v77);
                    v77 = sub_46EF4360ED20(env, 90220, v75);
                }
                CFY.e[13] = v77;
                return;
            }
        }
        // label LABEL_65:
    }

    // native EA: 0x46ef37501c00  ((JJ)Ljava/lang/Class;)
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

        v53 = CFY.a(arg0);
        v54 = v53;
        if (CFY.e == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= CFY.e.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((CFY.e[0] == 0) || (v15 = CFY.e[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((CFY.e[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (CFY.class == 0) {
            // goto LABEL_41;
        }
        if (CFY.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (CFY.f == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, CFY.class, CFY.f);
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
        if (CFY.class == 0) {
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
        if (CFY.class == 0) {
            // goto LABEL_41;
        }
        if (CFY.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, CFY.class, CFY.e);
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

    // native EA: 0x46ef375023e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef37502860  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (CFY.class == 0) {
            // goto LABEL_4;
        }
        if (CFY.a == 0) {
            // goto LABEL_4;
        }
        v30 = CFY.a(arg0);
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
                if (CFY.class == 0) {
                    // goto LABEL_4;
                }
                if (CFY.b == 0) {
                    // goto LABEL_4;
                }
                v30 = CFY.b(v30);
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

    // native EA: 0x46ef37502c40  ((JJ)Ljava/lang/reflect/Field;)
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

        if (CFY.class == 0) {
            // goto LABEL_4;
        }
        if (CFY.a == 0) {
            // goto LABEL_4;
        }
        v150 = CFY.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CFY.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (CFY.e == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= CFY.e.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (CFY.e[0] != 0) {
            v16 = CFY.e[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (CFY.f == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (CFY.f == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < CFY.f.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (CFY.f[0] != 0) {
                        v150 = CFY.f[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (CFY.f[0] != 0) {
                            v150 = CFY.f[0].substring(v151);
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
                            if (CFY.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CFY.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = CFY.b(v150);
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
                            if (CFY.f[0] != 0) {
                                v150 = CFY.f[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (CFY.f[0] != 0) {
                                    v150 = CFY.f[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (CFY.f[0] != 0) {
                                        v150 = CFY.f[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = CFY.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (CFY.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = CFY.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (CFY.e == 0) {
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
                                                if (CFY.e == 0) {
                                                    // goto LABEL_182;
                                                }
                                                CFY.e[(int)v151] = v124;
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
                                                        if (CFY.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (CFY.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = CFY.b(v150);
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
                                            if (CFY.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CFY.f[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(90215, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 90215, v94);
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
                                                if (((int)(NativeSupport.raw(90217, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 90217, v148);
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
                                            if (CFY.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CFY.f[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = CFY.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (CFY.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (CFY.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = CFY.b(&0x1C83B737D9954);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = CFY.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (CFY.class == 0) {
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
        v108 = CFY.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (CFY.e[0] == 0) {
            // goto LABEL_182;
        }
        v150 = CFY.e[0].getKey();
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

    // native EA: 0x46ef37504c20  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef375053a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (CFY.class == 0) {
            // goto LABEL_4;
        }
        if (CFY.a == 0) {
            // goto LABEL_4;
        }
        v37 = CFY.a(arg0);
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
                if (CFY.class == 0) {
                    // goto LABEL_4;
                }
                if (CFY.b == 0) {
                    // goto LABEL_4;
                }
                v37 = CFY.b(v37);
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

    // native EA: 0x46ef37505800  ((JJ)Ljava/lang/reflect/Method;)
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

        if (CFY.class == 0) {
            // goto LABEL_4;
        }
        if (CFY.a == 0) {
            // goto LABEL_4;
        }
        v315 = CFY.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CFY.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (CFY.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= CFY.e.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((CFY.e[0] == 0) || (v16 = CFY.e[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = CFY.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (CFY.e[0] != 0) {
                v315 = CFY.e[0].getKey();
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
        if (CFY.class == 0) {
            // goto LABEL_4;
        }
        if (CFY.b == 0) {
            // goto LABEL_4;
        }
        v315 = CFY.b(v315);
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
                if (CFY.class == 0) {
                    // goto LABEL_4;
                }
                if (CFY.b == 0) {
                    // goto LABEL_4;
                }
                v315 = CFY.b(v315);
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
        if (CFY.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (CFY.a == 0) {
                // goto LABEL_4;
            }
            v315 = CFY.a(&AbstractMap.SimpleImmutableEntry.f[0]);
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
            if (((int)(NativeSupport.raw(90221, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 90221, v105);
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
                v315 = CFY.b(&0x1C83B737D9954);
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
                            if (CFY.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CFY.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = CFY.b(v315);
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
                        if (CFY.e == 0) {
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
                        if (CFY.e == 0) {
                            // goto LABEL_289;
                        }
                        CFY.e[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(90224, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 90224, v172);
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
                        if (((int)(NativeSupport.raw(90226, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 90226, v197);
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
                        if (CFY.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CFY.e[0].getName();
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
                        if (CFY.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CFY.e[0].getName();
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
                                if (((int)(NativeSupport.raw(90227, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 90227, v223);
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
                        if (CFY.class == 0) {
                            // goto LABEL_4;
                        }
                        if (CFY.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = CFY.b(&0x1C83B737D9954);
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
            if (CFY.class == 0) {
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

    // native EA: 0x46ef37508d20  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 204)) > 0x1B) || (, !(_bittest(&135266305, (int)(v139 + 52))))) {
            if (((int)v139) != 162) {
                if (CFY.class == 0) {
                    // goto LABEL_19;
                }
                if (CFY.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (CFY.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, CFY.class, CFY.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (CFY.e == 0) {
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
                v139 = NativeSupport.raw(a1, CFY.class, CFY.e);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (CFY.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, CFY.class, CFY.a, arg4);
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
                                    if (v139 == 82) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 97) {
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
        if (CFY.class == 0) {
            // goto LABEL_19;
        }
        if (CFY.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, CFY.class, CFY.c, arg4);
        v20 = env;
        if (CFY.e == 0) {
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
        v139 = NativeSupport.raw(a1, CFY.class, CFY.e);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (CFY.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, CFY.class, CFY.a, arg4);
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
                            case 231:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 204:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 162:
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
        if (((int)(NativeSupport.raw(90228, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 90228, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(90229, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 90229, v111);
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
        if (((int)(NativeSupport.raw(90230, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 90230, v114);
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

    // native EA: 0x46ef3750ab30  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = CFY.a(arg0);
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

    // native EA: 0x46ef3750b1b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (CFY.class == 0) {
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
        if (CFY.class == 0) {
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
        if (((int)(NativeSupport.raw(90222, v93))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v58 = NativeSupport.newString(&0x460043002F0061);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 90222, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(90223, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 90223, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(90225, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 90225, v79);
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
            super.<init>(v86, CFY.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3750c370  (()V)
    // lift confidence: low
    private static void _d6c50dd85130a2b4556de80ef1d99d6f() {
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
            long v224;
            long v225;
            long v226;
            long v227;
            long v241;
            long v245;
            long v246;
            long v247;
            long v248;
            int v271;
            Object[] v272 = new Object[2];
            Object[] v274 = new Object[4];
            Object[] v276 = new Object[15];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v224 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v224 == 0) {
            // goto LABEL_230;
        }
        v224 = v224.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Xf == 0) {
            // goto LABEL_4;
        }
        v224 = odd.Xf(v224);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CFY.class == 0) {
            // goto LABEL_4;
        }
        if (CFY.a == 0) {
            // goto LABEL_4;
        }
        CFY.a = v224;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v224 = 14;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v224 = new Object[(int)v224];
        if (v224 == 0) {
            // goto LABEL_4;
        }
        if (CFY.e == 0) {
            // goto LABEL_4;
        }
        CFY.e = v224;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v224 = 14;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v224 = new String[(int)v224];
        if (v224 == 0) {
            // goto LABEL_4;
        }
        if (CFY.f == 0) {
            // goto LABEL_4;
        }
        CFY.f = v224;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CFY.a == 0) {
            // goto LABEL_4;
        }
        CFY.a();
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
        v226.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_230;
        }
        super.<init>(v226);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CFY.class == 0) {
            // goto LABEL_4;
        }
        if (CFY.d == 0) {
            // goto LABEL_4;
        }
        CFY.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CFY.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v29 = CFY.a ^ 0x60E6E61B2D0;
        if (((int)(NativeSupport.raw(90231, v248))) != 0) {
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
            v248 = v47.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v49 = NewGlobalRef(v248);
            v30 = sub_46EF4360ED20(env, 90231, v49);
        }
        v224 = Cipher.getInstance(v30);
        v225 = (int)(((int)(v224 >>> 32)) >>> 32);
        v225 = 2;
        if (((int)(NativeSupport.raw(90232, v247))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v247 = v50.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v52 = NewGlobalRef(v247);
            v35 = sub_46EF4360ED20(env, 90232, v52);
        }
        v226.m256i_i64[0] = v35;
        v226.m256i_i64[0] = SecretKeyFactory.getInstance(v226);
        v226.m256i_i32[2] = 8;
        v39 = new byte[8];
        v226.m256i_i64[1] = v39;
        if (v39 != 0) {
            v226.m256i_i64[2] = v39;
            v226.m256i_i32[6] = 0;
            v227 = (int)(SHIBYTE(CFY.a));
            if ((v226.m256i_i32[6] >= v39.length) || (v226.m256i_i32[6] < 0)) {
                // label LABEL_174:
                // goto LABEL_231;
            }
            NativeSupport.setByteArrayRegion(v39, v226.m256i_u32[6], 1, v227);
            while (1) {
                v226.m256i_i64[2] = v226.m256i_i64[1];
                v226.m256i_i32[6] = 1;
                v227 = (int)((byte)(((long)(v29 << 8)) >> 56));
                if (v226.m256i_i64[1] == 0) {
                    break;
                }
                v57 = v226.m256i_i64[1].length;
                if ((v226.m256i_i32[6] >= v57) || (v226.m256i_i32[6] < 0)) {
                    // goto LABEL_174;
                }
                NativeSupport.setByteArrayRegion(v226.m256i_i64[1], v226.m256i_u32[6], 1, v227);
                if (0 >= 0xFF) {
                    v271 = *v226.m256i_i8;
                    *v226.m256i_i8 = v271;
                } else {
                    v54 = 0 + 1;
                }
                v226.m256i_i32[4] = ++v44;
                v226.m256i_i32[6] = 8;
                if (8 == 64) {
                    v226.m256i_i64[2] = new DESKeySpec();
                    if (v226.m256i_i64[2] != 0) {
                        *(v226.m256i_u64[2]) = *(v226.m256i_u64[1]);
                        v226.m256i_i64[1] = v226.m256i_i64[3];
                        v226.m256i_i64[2] = v226.m256i_i64[3];
                        v226.m256i_i64[3] = v226.m256i_i64[2];
                        if (v226.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v226.m256i_u64[3]);
                        if (v226.m256i_i64[0] == 0) {
                            break;
                        }
                        v226.m256i_i64[0] = v226.m256i_i64[0].generateSecret(v226.m256i_u64[1]);
                        v64 = new IvParameterSpec();
                        v226.m256i_i64[1] = v64;
                        if (v64 != 0) {
                            v226.m256i_i64[2] = v64;
                            v226.m256i_i32[6] = 8;
                            v226.m256i_i64[3] = new byte[8];
                            if (v226.m256i_i64[3] != 0) {
                                if (v226.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v226.m256i_u64[3]);
                                if (v224 == 0) {
                                    break;
                                }
                                v224.init(v225);
                                v224 = 3;
                                v69 = new long[3];
                                if (v69 != 0) {
                                    v224 = 0;
                                    if (((int)(NativeSupport.raw(90233, v246))) != 0) {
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
                                        v246 = v72.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v74 = NewGlobalRef(v246);
                                        v71 = sub_46EF4360ED20(env, 90233, v74);
                                    }
                                    v224 = sub_46EF4360F510(env, v71);
                                    v225 = 0;
                                    v226.m256i_i32[0] = 8;
                                    while (1) {
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v71 == 0) {
                                            // goto LABEL_230;
                                        }
                                        v224 = v71.substring(v225);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)(NativeSupport.raw(90234, v245))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v82 = NativeSupport.newString(stack);
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v245 = v82.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v84 = NewGlobalRef(v245);
                                            v81 = sub_46EF4360ED20(env, 90234, v84);
                                        }
                                        if (self.getBytes == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v224 == 0) {
                                            // goto LABEL_230;
                                        }
                                        v224 = v224.getBytes(v81);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v225 = 0;
                                        v226.m256i_i64[0] = v224;
                                        v226.m256i_i32[2] = 0;
                                        if (v224 == 0) {
                                            // goto LABEL_230;
                                        }
                                        if (v226.m256i_i32[2] >= v224.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[2] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v88 = GetPrimitiveArrayCritical(v224, 0);
                                        v226.m256i_i32[0] = *(v88 + v226.m256i_i32[2]);
                                        ReleasePrimitiveArrayCritical(v224, v88, 2);
                                        v226.m256i_i64[0] = ((long)v226.m256i_u32[0]) << 56;
                                        v226.m256i_i64[1] = v224;
                                        v226.m256i_i32[4] = 1;
                                        if (v226.m256i_i32[4] >= v224.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v90 = GetPrimitiveArrayCritical(v224, 0);
                                        v226.m256i_i32[2] = *(v90 + v226.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v224, v90, 2);
                                        v226.m256i_i64[2] = 2;
                                        v226.m256i_i64[0] = ((long)v226.m256i_u8[8]) << 48;
                                        v226.m256i_i64[1] = v224;
                                        if (v226.m256i_i32[4] >= v224.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v92 = GetPrimitiveArrayCritical(v224, 0);
                                        v226.m256i_i32[2] = *(v92 + v226.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v224, v92, 2);
                                        v226.m256i_i64[2] = 3;
                                        v226.m256i_i64[0] = ((long)v226.m256i_u8[8]) << 40;
                                        v226.m256i_i64[1] = v224;
                                        if (v226.m256i_i32[4] >= v224.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v94 = GetPrimitiveArrayCritical(v224, 0);
                                        v226.m256i_i32[2] = *(v94 + v226.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v224, v94, 2);
                                        v226.m256i_i64[2] = 4;
                                        v226.m256i_i64[0] = ((long)v226.m256i_u8[8]) << 32;
                                        v226.m256i_i64[1] = v224;
                                        if (v226.m256i_i32[4] >= v224.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v96 = GetPrimitiveArrayCritical(v224, 0);
                                        v226.m256i_i32[2] = *(v96 + v226.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v224, v96, 2);
                                        v226.m256i_i64[2] = 5;
                                        v226.m256i_i64[0] = (int)(v226.m256i_i32[2] << 24);
                                        v226.m256i_i64[1] = v224;
                                        if (v226.m256i_i32[4] >= v224.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v98 = GetPrimitiveArrayCritical(v224, 0);
                                        v226.m256i_i32[2] = *(v98 + v226.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v224, v98, 2);
                                        v226.m256i_i64[2] = 6;
                                        v226.m256i_i64[0] = v226.m256i_u8[8] << 16;
                                        v226.m256i_i64[1] = v224;
                                        if (v226.m256i_i32[4] >= v224.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v100 = GetPrimitiveArrayCritical(v224, 0);
                                        v226.m256i_i32[2] = *(v100 + v226.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v224, v100, 2);
                                        v226.m256i_i64[2] = 7;
                                        v226.m256i_i64[0] = (int)(v226.m256i_i16[4] << 8);
                                        v226.m256i_i64[1] = v224;
                                        if ((v226.m256i_i32[4] >= v224.length) || (v226.m256i_i32[4] < 0)) {
                                            // goto LABEL_174;
                                        }
                                        v102 = GetPrimitiveArrayCritical(v224, 0);
                                        v226.m256i_i32[2] = *(v102 + v226.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v224, v102, 2);
                                        v226.m256i_i64[0] = v226.m256i_u8[8];
                                        v226.m256i_i64[1] = 0xFFFFFFFF;
                                        *(v226.m256i_u64[1]) = *v226.m256i_i8;
                                        v226.m256i_i64[0] = v226.m256i_i64[2];
                                        v226.m256i_i32[2] = 8;
                                        v104 = new byte[8];
                                        v226.m256i_i64[1] = v104;
                                        if (v104 == 0) {
                                            // goto LABEL_4;
                                        }
                                        v226.m256i_i64[2] = v104;
                                        v226.m256i_i32[6] = 0;
                                        v227 = (int)(SHIBYTE(v226.m256i_u64[1]));
                                        if (v226.m256i_i32[6] >= v104.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v104, v226.m256i_u32[6], 1, v227);
                                        v226.m256i_i64[2] = v226.m256i_i64[1];
                                        v226.m256i_i32[6] = 1;
                                        v227 = (int)(SBYTE6(v226.m256i_u64[1]));
                                        v108 = v226.m256i_i64[1].length;
                                        if (v226.m256i_i32[6] >= v108) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v226.m256i_i64[1], v226.m256i_u32[6], 1, v227);
                                        v226.m256i_i64[2] = v226.m256i_i64[1];
                                        v226.m256i_i32[6] = 2;
                                        v227 = (int)(SBYTE5(v226.m256i_u64[1]));
                                        v110 = v226.m256i_i64[1].length;
                                        if (v226.m256i_i32[6] >= v110) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v226.m256i_i64[1], v226.m256i_u32[6], 1, v227);
                                        v226.m256i_i64[2] = v226.m256i_i64[1];
                                        v226.m256i_i32[6] = 3;
                                        v112 = (int)(v226.m256i_u64[1] >>> 32);
                                        v112 = SBYTE4(v226.m256i_u64[1]);
                                        v113 = v226.m256i_i64[1].length;
                                        if (v226.m256i_i32[6] >= v113) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v226.m256i_i64[1], v226.m256i_u32[6], 1, v112);
                                        v226.m256i_i64[2] = v226.m256i_i64[1];
                                        v226.m256i_i32[6] = 4;
                                        v115 = v226.m256i_u64[1] >> 24;
                                        v115 = SBYTE3(v226.m256i_u64[1]);
                                        v116 = v226.m256i_i64[1].length;
                                        if (v226.m256i_i32[6] >= v116) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v226.m256i_i64[1], v226.m256i_u32[6], 1, v115);
                                        v226.m256i_i64[2] = v226.m256i_i64[1];
                                        v226.m256i_i32[6] = 5;
                                        v118 = v226.m256i_u64[1] >> 16;
                                        v118 = SBYTE2(v226.m256i_u64[1]);
                                        v119 = v226.m256i_i64[1].length;
                                        if (v226.m256i_i32[6] >= v119) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v226.m256i_i64[1], v226.m256i_u32[6], 1, v118);
                                        v226.m256i_i64[2] = v226.m256i_i64[1];
                                        v226.m256i_i32[6] = 6;
                                        v121 = v226.m256i_u64[1] >> 8;
                                        v121 = SBYTE1(v226.m256i_u64[1]);
                                        v122 = v226.m256i_i64[1].length;
                                        if (v226.m256i_i32[6] >= v122) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v226.m256i_i64[1], v226.m256i_u32[6], 1, v121);
                                        v226.m256i_i64[2] = v226.m256i_i64[1];
                                        v226.m256i_i32[6] = 7;
                                        v227 = (int)(((int)(v226.m256i_u64[1] >>> 32)) >>> 32);
                                        v227 = (byte)v226.m256i_u64[1];
                                        v124 = v226.m256i_i64[1].length;
                                        if ((v226.m256i_i32[6] >= v124) || (v226.m256i_i32[6] < 0)) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v226.m256i_i64[1], v226.m256i_u32[6], 1, v227);
                                        v226.m256i_i64[1] = v224;
                                        v226.m256i_i64[2] = v226.m256i_i64[1];
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v226.m256i_i64[1] == 0) {
                                            // goto LABEL_230;
                                        }
                                        v226.m256i_i64[1] = v226.m256i_i64[1].doFinal(v226.m256i_u64[2]);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v226.m256i_i32[4] = 0;
                                        if (v226.m256i_i64[1] == 0) {
                                            // goto LABEL_230;
                                        }
                                        v128 = v226.m256i_i64[1].length;
                                        if (v226.m256i_i32[4] >= v128) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v129 = GetPrimitiveArrayCritical(v226.m256i_i64[1], 0);
                                        v226.m256i_i32[2] = *(v129 + v226.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v226.m256i_i64[1], v129, 2);
                                        v226.m256i_i64[1] = ((long)v226.m256i_u32[2]) << 56;
                                        v226.m256i_i64[2] = v226.m256i_i64[1];
                                        v226.m256i_i32[6] = 1;
                                        v130 = v226.m256i_i64[1].length;
                                        if (v226.m256i_i32[6] >= v130) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v131 = GetPrimitiveArrayCritical(v226.m256i_i64[1], 0);
                                        v226.m256i_i32[4] = *(v131 + v226.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v226.m256i_i64[1], v131, 2);
                                        v226.m256i_i64[3] = 2;
                                        v226.m256i_i64[1] = ((long)v226.m256i_u8[16]) << 48;
                                        v226.m256i_i64[2] = v226.m256i_i64[1];
                                        v132 = v226.m256i_i64[1].length;
                                        if (v226.m256i_i32[6] >= v132) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v133 = GetPrimitiveArrayCritical(v226.m256i_i64[1], 0);
                                        v226.m256i_i32[4] = *(v133 + v226.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v226.m256i_i64[1], v133, 2);
                                        v226.m256i_i64[3] = 3;
                                        v226.m256i_i64[1] = ((long)v226.m256i_u8[16]) << 40;
                                        v226.m256i_i64[2] = v226.m256i_i64[1];
                                        v134 = v226.m256i_i64[1].length;
                                        if (v226.m256i_i32[6] >= v134) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v135 = GetPrimitiveArrayCritical(v226.m256i_i64[1], 0);
                                        v226.m256i_i32[4] = *(v135 + v226.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v226.m256i_i64[1], v135, 2);
                                        v226.m256i_i64[3] = 4;
                                        v226.m256i_i64[1] = ((long)v226.m256i_u8[16]) << 32;
                                        v226.m256i_i64[2] = v226.m256i_i64[1];
                                        v136 = v226.m256i_i64[1].length;
                                        if (v226.m256i_i32[6] >= v136) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v137 = GetPrimitiveArrayCritical(v226.m256i_i64[1], 0);
                                        v226.m256i_i32[4] = *(v137 + v226.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v226.m256i_i64[1], v137, 2);
                                        v226.m256i_i64[3] = 5;
                                        v226.m256i_i64[1] = (int)(v226.m256i_i32[4] << 24);
                                        v226.m256i_i64[2] = v226.m256i_i64[1];
                                        v138 = v226.m256i_i64[1].length;
                                        if (v226.m256i_i32[6] >= v138) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v139 = GetPrimitiveArrayCritical(v226.m256i_i64[1], 0);
                                        v226.m256i_i32[4] = *(v139 + v226.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v226.m256i_i64[1], v139, 2);
                                        v226.m256i_i64[3] = 6;
                                        v226.m256i_i64[1] = v226.m256i_u8[16] << 16;
                                        v226.m256i_i64[2] = v226.m256i_i64[1];
                                        v140 = v226.m256i_i64[1].length;
                                        if (v226.m256i_i32[6] >= v140) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v141 = GetPrimitiveArrayCritical(v226.m256i_i64[1], 0);
                                        v226.m256i_i32[4] = *(v141 + v226.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v226.m256i_i64[1], v141, 2);
                                        v226.m256i_i64[3] = 7;
                                        v226.m256i_i64[1] = (int)(v226.m256i_i16[8] << 8);
                                        v226.m256i_i64[2] = v226.m256i_i64[1];
                                        v142 = v226.m256i_i64[1].length;
                                        if ((v226.m256i_i32[6] >= v142) || (v226.m256i_i32[6] < 0)) {
                                            // goto LABEL_174;
                                        }
                                        v143 = GetPrimitiveArrayCritical(v226.m256i_i64[1], 0);
                                        v226.m256i_i32[4] = *(v143 + v226.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v226.m256i_i64[1], v143, 2);
                                        v226.m256i_i64[3] = 255;
                                        v226.m256i_i64[1] = v226.m256i_u8[16];
                                        *(v226.m256i_u64[1]) = *v226.m256i_i8;
                                        v226.m256i_i64[0] = v226.m256i_i64[2];
                                        v144 = v54 + 1;
                                        if ((v54 + 1) < 0x100) {
        }
                                        if (v69 == 0) {
                                            // goto LABEL_230;
                                        }
                                        if ((((int)v225) >= v69.length) || (((int)v225) < 0)) {
                                            // goto LABEL_174;
                                        }
                                        SetLongArrayRegion(v69, (int)v225, 1, v226.m256i_i64[0]);
                                        v224 = 8;
                                        v225 = v224;
                                        if (8 >= v224) {
                                            CFY.b = v69;
                                            v163 = new ConcurrentHashMap();
                                            if (v163 != 0) {
                                                if (v163 == 0) {
                                                    // goto LABEL_230;
                                                }
                                                super.<init>();
                                                CFY.c = v163;
                                                v224 = 28292;
                                                v226.m256i_i64[0] = 0x3F4087ED4CA30BFC;
                                                v225 = CFY.a ^ 0x3F4081E322C2B92C;
                                                if (((int)(NativeSupport.raw(90235, v241))) == 0) {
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
                                                    v196[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                                                    v196[2] = v194;
                                                    if (InternalUtil.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v241 = InternalUtil.invokeMethodHandle();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.spreadOf == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v241 = InternalUtil.spreadOf();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v202 = NewGlobalRef(v241);
                                                    v241 = sub_46EF4360ED20(env, 90235, v202);
                                                }
                                                v204 = new Object[2];
                                                v208 = Integer.valueOf();
                                                v204[0] = v208;
                                                v212 = Long.valueOf();
                                                v204[1] = v212;
                                                v216 = InternalUtil.invokeSpread();
                                                v224 = v216.intValue();
                                                CFY.k = (int)v224;
                                            }
                                            // goto LABEL_4;
                                        }
                                        if (0 == 255) {
                                        } else {
                                            v152 = 0 + 1;
                                        }
                                        v225 = 8;
                                        v154 = 8 + 8;
                                        v226.m256i_i32[0] = 8 + 8;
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
            // label LABEL_230:
            // label LABEL_231:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
