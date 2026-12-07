package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/QX
public class QX {

    private List x; // Ljava/util/List;
    private String G; // Ljava/lang/String;
    private List N; // Ljava/util/List;
    private List R; // Ljava/util/List;
    private boolean L; // Z
    private CNi p; // La/CNi;
    private static int[] Z; // [I
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] e; // [Ljava/lang/Object;
    private static String[] f; // [Ljava/lang/String;

    public QX(long arg0, String arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3f90d2b0  ((Ljava/lang/String;)La/QX;)
    // lift confidence: low
    public static QX E(String arg0) {
            long v10;

        v10 = new QX();
        if (v10 != 0) {
            super.<init>(QX.a ^ 0x681B56DBB7DF, arg0);
        }
            return v10 = new QX();
    }

    // native EA: 0x46ef3f90d410  ((Ljava/lang/String;Ljava/util/function/Consumer;)La/QX;)
    // lift confidence: low
    public static QX l(String arg0, Consumer arg1) {
            long v12;

        v12 = new QX();
        if (v12 != 0) {
            super.<init>(QX.a ^ 0x681B56DBB7DF, arg0);
            if (arg1 != 0) {
                arg1.accept(v12);
        }
        }
            return v12 = new QX();
    }

    // native EA: 0x46ef3f90d650  (([Ljava/lang/String;)La/QX;)
    // lift confidence: high
    public QX o(String[] arg0) {
            long v14;

        if (self.x != 0) {
            v14 = self.x.addAll(Arrays.asList(arg0));
        }
            return v14 = self.x.addAll(Arrays.asList(arg0));
    }

    // native EA: 0x46ef3f90d8c0  ((Ljava/lang/String;)La/QX;)
    // lift confidence: high
    public QX x(String arg0) {
            return self.G = arg0;
    }

    // native EA: 0x46ef3f90d9c0  ((Ljava/lang/String;Ljava/util/function/Consumer;)La/QX;)
    // lift confidence: low
    public QX u(String arg0, Consumer arg1) {
            long v11;
            long v17;
            long v22;
            long v23;
            long v27;
            long v33;
            long v34;
            long v40;
            long v41;
            long v45;
            long v48;
            long v54;
            long v55;
            long v60;
            long v61;
            long v63;
            long v66;
            long v72;
            long v78;
            long v84;
            long v87;
            long v89;
            long v95;
            long v97;
            long v100;
            long v102;
            long v107;
            long v108;
            long v112;
            long v113;
            long v117;
            long v119;
            long v126;
            long v131;
            long v140;
            long v142;
            long v148;
            long v151;
            long v153;
            long v160;
            long v162;
            long v169;
            long v174;
            long v177;
            long v179;
            long v185;
            long v187;
            long v189;
            long v192;
            long v196;
            long v204;
            long v210;
            long v213;
            long v215;
            long v221;
            long v227;
            long v228;
            long v229;
            long v231;
            long v232;

        v11 = QX.a ^ 0x30C0166B3DC5;
        v228 = CFz.a(arg0);
        if (((int)(NativeSupport.raw(66662, v227))) == 0) {
            v63 = Object.lookup();
            v66 = new Class[3];
            v66[0] = MethodHandles.Lookup.class;
            v66[1] = String.class;
            v66[2] = MethodType.class;
            v72 = MethodType.methodType();
            v232 = v63.findStatic();
            return null;
            v78 = new Class[2];
            v84 = GetStaticObjectField(Long.class);
            v78[0] = v84;
            v78[1] = Long.TYPE;
            v87 = MethodType.methodType();
            v89 = new Object[3];
            v89[0] = v63;
            v89[1] = "c";
            v89[2] = v87;
            v227 = InternalUtil.invokeMethodHandle();
            v227 = InternalUtil.spreadOf();
            v95 = NewGlobalRef(v227);
            v227 = sub_46EF4360ED20(a1, 66662, v95);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        arg1.accept(v228);
        if (self == 0) {
            v97 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_198;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_91;
            }
        }
        if (QX.class == 0) {
            // goto LABEL_91;
        }
        if (self.N == 0) {
            // goto LABEL_91;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_91;
        }
        if (CFz.class == 0) {
            // goto LABEL_91;
        }
        if (self.O == 0) {
            // goto LABEL_91;
        }
        if (v228 == 0) {
            // goto LABEL_139;
        }
        v229 = v228.O();
        if (NativeSupport.hasException()) {
            // goto LABEL_91;
        }
        if (List.class == 0) {
            // goto LABEL_91;
        }
        if (self.add == 0) {
            // goto LABEL_91;
        }
        if (self.N == 0) {
            // label LABEL_139:
            v97 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_91;
            // goto LABEL_198;
        }
        v228 = self.N.add(v229);
        if (NativeSupport.hasException()) {
            // goto LABEL_91;
        }
        if (((int)(NativeSupport.raw(66664, v227))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_91;
            }
            if (lookup == 0) {
                // goto LABEL_91;
            }
            v151 = Object.lookup();
            // goto LABEL_91;
            v33 = env;
            if (Class.class == 0) {
                // goto LABEL_199;
            }
            v153 = NativeSupport.raw(a1, 3, Class.class, 0);
            v33 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_199;
            }
            NativeSupport.raw(a1, v153, 0, MethodHandles.Lookup.class);
            v33 = env;
            if (String.class == 0) {
                // goto LABEL_199;
            }
            NativeSupport.raw(a1, v153, 1, String.class);
            v33 = env;
            if (MethodType.class == 0) {
                // goto LABEL_199;
            }
            NativeSupport.raw(a1, v153, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_91;
            }
            v160 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_91;
            }
            // goto LABEL_91;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_91;
            }
            v162 = env;
            if (self.findStatic == 0) {
                // goto LABEL_200;
            }
            NativeSupport.raw(a1, aBxes);
            v151.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_91;
            }
            if (Boolean.class == 0) {
                // goto LABEL_91;
            }
            v97 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_198;
            }
            v231 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v33 = env;
            if (Class.class == 0) {
                // goto LABEL_199;
            }
            v169 = NativeSupport.raw(a1, 2, Class.class, 0);
            if (Long.class == 0) {
                // goto LABEL_91;
            }
            v97 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_198;
            }
            v174 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v169[0] = v174;
            v169[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_91;
            }
            v177 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_91;
            }
            v33 = env;
            if (Object.class == 0) {
                // goto LABEL_199;
            }
            v179 = NativeSupport.raw(a1, 3, Object.class, 0, v169, v160);
            v179[0] = v151;
            v179[1] = "c";
            v179[2] = v177;
            if (InternalUtil.class == 0) {
                // goto LABEL_91;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_91;
            }
            v227 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_91;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_91;
            }
            v227 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_91;
            }
            v185 = NewGlobalRef(v227);
            v227 = sub_46EF4360ED20(a1, 66664, v185);
        }
        v33 = env;
        if (Object.class == 0) {
            // goto LABEL_199;
        }
        v34 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_91;
        }
        if (Long.class == 0) {
            // goto LABEL_91;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_91;
        }
        v40 = Long.valueOf();
        v34[0] = v40;
        if (NativeSupport.hasException()) {
            // goto LABEL_91;
        }
        v41 = Long.valueOf();
        v34[1] = v41;
        if (NativeSupport.hasException()) {
            // goto LABEL_91;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_91;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_91;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_91;
        }
        v45 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_91;
        }
        if (Boolean.class == 0) {
            // goto LABEL_91;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_91;
        }
        v229 = (int)(v45.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_91;
        }
        if (((int)v229) == 0) {
            return null;
        }
        v229 = 2;
        v229 = new int[2];
        if (v229 == 0) {
            // goto LABEL_91;
        }
        if (((int)(NativeSupport.raw(66665, v227))) != 0) {
            // goto LABEL_51;
        }
        // label LABEL_91:
        v61 = NativeSupport.exceptionOccurred();
        // goto LABEL_92;
        v33 = env;
        if (Class.class == 0) {
            // goto LABEL_199;
        }
        v189 = NativeSupport.raw(a1, 3, Class.class, 0);
        v33 = env;
        // label LABEL_199:
        v61 = NativeSupport.raw(a1);
        // goto LABEL_92;
        NativeSupport.raw(a1, v189, 2, v192);
        if (methodType == 0) {
            // goto LABEL_91;
        }
        v196 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_91;
        }
        // goto LABEL_91;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_91;
        }
        v162 = env;
        NativeSupport.raw(a1, aBxes);
        v231 = v187.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_91;
        }
        if (Void.class == 0) {
            // goto LABEL_91;
        }
        v97 = env;
        NativeSupport.raw(a1, Void.class, Void.TYPE);
        v33 = env;
        if (Class.class == 0) {
            // goto LABEL_199;
        }
        v204 = NativeSupport.raw(a1, 3, Class.class, 0);
        v33 = env;
        if (Object.class == 0) {
            // goto LABEL_199;
        }
        NativeSupport.raw(a1, v204, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_91;
        }
        v97 = env;
        v210 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v204[1] = v210;
        v204[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_91;
        }
        v213 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_91;
        }
        v33 = env;
        v215 = NativeSupport.raw(a1, 3, Object.class, 0, v204, v196);
        v215[0] = v187;
        v215[1] = "c";
        v215[2] = v213;
        v227 = InternalUtil.invokeMethodHandle();
        v227 = InternalUtil.spreadOf();
        v221 = NewGlobalRef(v227);
        v227 = sub_46EF4360ED20(a1, 66665, v221);
        // label LABEL_51:
        v33 = env;
        v48 = NativeSupport.raw(a1, 3, Object.class, 0);
        v48[0] = v229;
        v54 = Long.valueOf();
        v48[1] = v54;
        v55 = Long.valueOf();
        v48[2] = v55;
        InternalUtil.invokeSpread();
        v60 = env;
        if (NativeSupport.hasException()) {
            v61 = NativeSupport.raw(a1);
            // goto LABEL_92;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            return null;
        }
        // goto LABEL_91;
        // goto LABEL_199;
        // goto LABEL_91;
        // goto LABEL_199;
        // label LABEL_198:
        v61 = NativeSupport.raw(a1);
        // goto LABEL_92;
        // label LABEL_200:
        v61 = NativeSupport.raw(a1);
        // label LABEL_92:
        v100 = env;
        if (IllegalStateException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_109;
        }
        if ((NativeSupport.raw(a1, v61, IllegalStateException.class)) == 0) {
            // label LABEL_109:
            v113 = env;
            // goto LABEL_110;
        }
        if (((int)(NativeSupport.raw(66666, v227))) == 0) {
            v117 = Object.lookup();
            return null;
            v119 = new Class[3];
            v119[0] = MethodHandles.Lookup.class;
            v119[1] = String.class;
            v119[2] = MethodType.class;
            v126 = MethodType.methodType();
            return null;
            v117.findStatic();
            return null;
            v131 = new Class[3];
            v131[0] = Object.class;
            v131[1] = Long.TYPE;
            v131[2] = Long.TYPE;
            v140 = MethodType.methodType();
            v142 = new Object[3];
            v142[0] = v117;
            v142[1] = "c";
            v142[2] = v140;
            v227 = InternalUtil.invokeMethodHandle();
            v227 = InternalUtil.spreadOf();
            v148 = NewGlobalRef(v227);
            v227 = sub_46EF4360ED20(a1, 66666, v148);
        }
        v102 = new Object[3];
        v102[0] = v61;
        v107 = Long.valueOf();
        v102[1] = v107;
        v108 = Long.valueOf();
        v102[2] = v108;
        v112 = InternalUtil.invokeSpread();
        if (v112 != 0) {
            v113 = env;
            // label LABEL_110:
            NativeSupport.raw(a1);
            return null;
        }
        // goto LABEL_106;
    }

    // native EA: 0x46ef3f910440  ((La/le;)La/QX;)
    // lift confidence: medium
    public QX M(le arg0) {
            byte v11;
            long v20;

        v11 = Objects.requireNonNull(arg0, 0) instanceof le;
        if (v11 == 0) {
            // label LABEL_18:
            return null;
        }
        if (self.R != 0) {
            v20 = self.R.add(Objects.requireNonNull(arg0, 0));
            return null;
        }
        // goto LABEL_18;
    }

    // native EA: 0x46ef3f910710  (()La/QX;)
    // lift confidence: high
    public QX b() {
            long v8;
            long v12;
            long v16;
            long v20;
            int v22;
            long v25;
            long v27;
            long v34;
            long v43;
            long v50;
            long v52;
            long v58;
            Object[] v62 = new Object[10];

        if (((int)(NativeSupport.raw(66667, stack))) == 0) {
            v25 = Object.lookup();
            return null;
            v27 = new Class[3];
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = MethodType.class;
            v34 = MethodType.methodType();
            v25.findStatic();
            v43 = new Class[2];
            v43[0] = Integer.TYPE;
            v43[1] = Long.TYPE;
            v50 = MethodType.methodType();
            v52 = new Object[3];
            v52[0] = v25;
            v52[1] = "y";
            v52[2] = v50;
            v58 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v8 = new Object[2];
        v12 = Integer.valueOf();
        v8[0] = v12;
        v16 = Long.valueOf();
        v8[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v22 = v20.intValue();
        self.L = v22;
    }

    // native EA: 0x46ef3f9111e0  ((La/CNi;)La/QX;)
    // lift confidence: high
    public QX Y(CNi arg0) {
            return self.p = arg0;
    }

    // native EA: 0x46ef3f9112e0  (()La/le;)
    // lift confidence: low
    public le t() {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v25;
            long v27;
            long v34;
            long v39;
            long v45;
            long v48;
            long v50;
            long v56;
            long v59;
            long v61;
            long v64;
            long v65;
            long v68;
            long v71;
            long v72;
            long v78;
            long v79;
            long v83;
            long v84;
            long v86;
            long v87;
            long v89;
            byte v90;
            long v92;
            long v93;
            long v96;
            long v101;
            long v102;
            long v104;
            long v106;
            long v113;
            long v118;
            long v127;
            long v129;
            long v135;
            long v137;
            long v138;
            long v143;
            long v157;
            long v160;
            long v164;
            long v166;
            long v171;
            long v172;
            long v177;
            long v179;
            long v182;
            long v183;
            long v186;
            long v187;
            long v193;
            long v194;
            long v198;
            long v200;
            long v201;
            long v203;
            long v204;
            long v208;
            long v213;
            long v216;
            long v220;
            long v222;
            long v227;
            long v228;
            long v233;
            long v235;
            long v238;
            long v239;
            long v242;
            long v243;
            long v249;
            long v250;
            long v254;
            long v256;
            long v257;
            long v259;
            long v260;
            long v265;
            long v266;
            long v272;
            long v273;
            long v277;
            long v278;
            long v280;
            long v283;
            long v287;
            long v289;
            long v294;
            long v295;
            long v300;
            long v302;
            long v305;
            long v306;
            long v309;
            long v314;
            long v315;
            long v319;
            long v322;
            long v324;
            long v331;
            long v336;
            long v345;
            long v347;
            long v353;
            long v354;
            long v356;
            long v357;
            long v361;
            long v362;
            long v365;
            long v366;
            long v369;
            long v370;
            long v376;
            long v377;
            long v381;
            long v383;
            byte v385;
            long v387;
            long v388;
            long v391;
            long v394;
            long v397;
            long v401;
            long v403;
            long v408;
            long v409;
            long v414;
            long v416;
            long v419;
            long v420;
            long v424;
            long v426;
            long v433;
            long v438;
            long v447;
            long v449;
            long v455;
            long v457;
            long v460;
            long v464;
            long v466;
            long v471;
            long v472;
            long v477;
            long v479;
            long v482;
            long v483;
            long v484;
            long v485;
            long v486;
            long v491;
            long v492;
            long v494;
            long v496;
            long v499;
            long v502;
            long v504;
            long v508;
            long v510;
            long v517;
            long v522;
            long v531;
            long v533;
            long v539;
            long v541;
            long v547;
            long v551;
            long v557;
            long v561;
            long v567;
            long v571;
            long v577;
            long v581;
            long v587;
            long v594;
            long v595;
            long v601;
            long v602;
            long v606;
            long v609;
            long v611;
            long v618;
            long v626;
            long v638;
            long v640;
            long v646;
            long v648;
            long v652;
            long v657;
            long v658;
            long v663;
            long v665;
            long v672;
            long v674;
            long v680;
            long v682;
            long v687;
            long v690;
            long v692;
            long v698;
            long v701;
            long v705;
            long v707;
            long v709;
            long v712;
            long v715;
            long v721;
            long v722;
            long v724;
            long v725;
            long v727;
            long v728;
            long v729;

        v7 = QX.a ^ 0x28AB7D8C7C2A;
        if (((int)(NativeSupport.raw(66668, v721))) == 0) {
            v25 = Object.lookup();
            return null;
            v27 = new Class[3];
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = MethodType.class;
            v34 = MethodType.methodType();
            v722 = v25.findStatic();
            return null;
            v39 = new Class[2];
            v45 = GetStaticObjectField(Long.class);
            v39[0] = v45;
            v39[1] = Long.TYPE;
            v48 = MethodType.methodType();
            v50 = new Object[3];
            v50[0] = v25;
            v50[1] = "c";
            v50[2] = v48;
            v721 = InternalUtil.invokeMethodHandle();
            v721 = InternalUtil.spreadOf();
            v56 = NewGlobalRef(v721);
            v721 = sub_46EF4360ED20(a1, 66668, v56);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        if (v19 == 0) {
            // goto LABEL_60;
            // goto LABEL_90;
        }
        if (self == 0) {
            v64 = env;
            if (NullPointerException.class == 0) {
                v65 = NativeSupport.raw(a1);
                // label LABEL_73:
                v68 = env;
                if (IllegalStateException.class == 0) {
                    // goto LABEL_719;
                }
                if ((NativeSupport.raw(a1, v65, IllegalStateException.class)) == 0) {
                    if ((v65 instanceof IllegalStateException) == 0) {
                        // goto LABEL_722;
                    }
                    // label LABEL_201:
                    // goto LABEL_202;
                }
                if (((int)(NativeSupport.raw(66669, v721))) != 0) {
                    // label LABEL_76:
                    v71 = env;
                    v72 = NativeSupport.raw(a1, 3, Object.class, 0, v9);
                    v72[0] = v65;
                    v78 = Long.valueOf();
                    v72[1] = v78;
                    v79 = Long.valueOf();
                    v72[2] = v79;
                    v83 = InternalUtil.invokeSpread();
                    if (v83 != 0) {
                        Throw();
                    } else {
                        v494 = env;
                        if (NullPointerException.class == 0) {
                            v93 = NativeSupport.raw(a1);
                            // goto LABEL_199;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_101;
                    // goto LABEL_198;
                }
                // label LABEL_101:
                v93 = NativeSupport.exceptionOccurred();
                // label LABEL_199:
                v89 = env;
                if (IllegalStateException.class == 0) {
                    // goto LABEL_531;
                }
                if ((NativeSupport.raw(a1, v93, IllegalStateException.class)) == 0) {
                    // goto LABEL_722;
                }
                // goto LABEL_201;
                v71 = env;
                if (Class.class == 0) {
                    // goto LABEL_198;
                }
                v157 = NativeSupport.raw(a1, 3, Class.class, 0);
                v71 = env;
                // label LABEL_198:
                v93 = NativeSupport.raw(a1);
                // goto LABEL_199;
                NativeSupport.raw(a1, v157, 2, v160);
                if (methodType == 0) {
                    // goto LABEL_101;
                }
                v164 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_101;
                }
                // goto LABEL_101;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_101;
                }
                v166 = env;
                if (self.findStatic == 0) {
                    v93 = NativeSupport.raw(a1);
                    // goto LABEL_199;
                }
                v705 = NativeSupport.raw(a1, aBxes);
                v92.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_101;
                }
                if (IllegalStateException.class == 0) {
                    // goto LABEL_500;
                }
                v171 = env;
                v172 = NativeSupport.raw(a1, 3, Class.class, 0, v705, v164);
                v171 = env;
                NativeSupport.raw(a1, v172, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_197;
                }
                v177 = env;
                if (Long.TYPE == 0) {
                    v183 = NativeSupport.raw(a1);
                    // goto LABEL_568;
                }
                v179 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v172[1] = v179;
                v172[2] = Long.TYPE;
                // label LABEL_197:
                // label LABEL_568:
                if ((v183 instanceof IllegalStateException) == 0) {
                    // goto LABEL_618;
                }
                // label LABEL_202:
                if (((int)(NativeSupport.raw(66671, v721))) != 0) {
                    // goto LABEL_203;
                }
                // label LABEL_219:
                v201 = NativeSupport.exceptionOccurred();
                // label LABEL_248:
                v89 = env;
                if (IllegalStateException.class == 0) {
                    // goto LABEL_531;
                }
                if ((NativeSupport.raw(a1, v201, IllegalStateException.class)) == 0) {
                    // goto LABEL_722;
                }
                // label LABEL_250:
                // goto LABEL_251;
                v186 = env;
                if (Class.class == 0) {
                    // goto LABEL_247;
                }
                v213 = NativeSupport.raw(a1, 3, Class.class, 0);
                v186 = env;
                // label LABEL_247:
                v201 = NativeSupport.raw(a1);
                // goto LABEL_248;
                NativeSupport.raw(a1, v213, 2, v216);
                if (methodType == 0) {
                    // goto LABEL_219;
                }
                v220 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_219;
                }
                // goto LABEL_219;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_219;
                }
                v222 = env;
                if (self.findStatic == 0) {
                    v201 = NativeSupport.raw(a1);
                    // goto LABEL_248;
                }
                v707 = NativeSupport.raw(a1, aBxes);
                v200.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_219;
                }
                if (IllegalStateException.class == 0) {
                    // goto LABEL_500;
                }
                v227 = env;
                v228 = NativeSupport.raw(a1, 3, Class.class, 0, v707, v220);
                v227 = env;
                NativeSupport.raw(a1, v228, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_246;
                }
                v233 = env;
                if (Long.TYPE == 0) {
                    v239 = NativeSupport.raw(a1);
                    // goto LABEL_579;
                }
                v235 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v228[1] = v235;
                v228[2] = Long.TYPE;
                // label LABEL_246:
                // label LABEL_579:
                if ((v239 instanceof IllegalStateException) == 0) {
                    // goto LABEL_618;
                }
                // label LABEL_251:
                if (((int)(NativeSupport.raw(66674, v721))) != 0) {
                    // goto LABEL_252;
                }
                // label LABEL_268:
                v257 = NativeSupport.exceptionOccurred();
                // label LABEL_309:
                v89 = env;
                if (IllegalStateException.class == 0) {
                    // goto LABEL_531;
                }
                if ((NativeSupport.raw(a1, v257, IllegalStateException.class)) == 0) {
                    // goto LABEL_722;
                }
                // goto LABEL_311;
                v242 = env;
                if (Class.class == 0) {
                    // goto LABEL_308;
                }
                v280 = NativeSupport.raw(a1, 3, Class.class, 0);
                v242 = env;
                // label LABEL_308:
                v257 = NativeSupport.raw(a1);
                // goto LABEL_309;
                NativeSupport.raw(a1, v280, 2, v283);
                if (methodType == 0) {
                    // goto LABEL_268;
                }
                v287 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_268;
                }
                // goto LABEL_268;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_268;
                }
                v289 = env;
                if (self.findStatic == 0) {
                    v257 = NativeSupport.raw(a1);
                    // goto LABEL_309;
                }
                v709 = NativeSupport.raw(a1, aBxes);
                v256.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_268;
                }
                if (IllegalStateException.class == 0) {
                    // goto LABEL_500;
                }
                v294 = env;
                v295 = NativeSupport.raw(a1, 3, Class.class, 0, v709, v287);
                v294 = env;
                NativeSupport.raw(a1, v295, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_307;
                }
                v300 = env;
                if (Long.TYPE == 0) {
                    v306 = NativeSupport.raw(a1);
                    // goto LABEL_592;
                }
                v302 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v295[1] = v302;
                v295[2] = Long.TYPE;
                // label LABEL_307:
                // label LABEL_592:
                v486 = env;
                // goto LABEL_485;
                v294 = env;
                v561 = NativeSupport.raw(a1, 3, Object.class, 0, v295);
                v561[0] = v256;
                v561[1] = "c";
                v561[2] = v305;
                v721 = InternalUtil.invokeMethodHandle();
                v721 = InternalUtil.spreadOf();
                v567 = NewGlobalRef(v721);
                v721 = sub_46EF4360ED20(a1, 66674, v567);
                // label LABEL_252:
                v242 = env;
                v243 = NativeSupport.raw(a1, 3, Object.class, 0);
                v243[0] = v239;
                v249 = Long.valueOf();
                v243[1] = v249;
                v250 = Long.valueOf();
                v243[2] = v250;
                v254 = InternalUtil.invokeSpread();
                if (v254 != 0) {
                    Throw();
                } else {
                    v499 = env;
                    if (NullPointerException.class == 0) {
                        v257 = NativeSupport.raw(a1);
                        // goto LABEL_309;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_268;
                // goto LABEL_308;
                // goto LABEL_307;
                v306 = NativeSupport.raw(a1);
                // goto LABEL_592;
                v227 = env;
                v551 = NativeSupport.raw(a1, 3, Object.class, 0, v228);
                v551[0] = v200;
                v551[1] = "c";
                v551[2] = v238;
                v721 = InternalUtil.invokeMethodHandle();
                v721 = InternalUtil.spreadOf();
                v557 = NewGlobalRef(v721);
                v721 = sub_46EF4360ED20(a1, 66671, v557);
                // label LABEL_203:
                v186 = env;
                v187 = NativeSupport.raw(a1, 3, Object.class, 0);
                v187[0] = v254;
                v193 = Long.valueOf();
                v187[1] = v193;
                v194 = Long.valueOf();
                v187[2] = v194;
                v198 = InternalUtil.invokeSpread();
                if (v198 != 0) {
                    Throw();
                } else {
                    v496 = env;
                    if (NullPointerException.class == 0) {
                        v201 = NativeSupport.raw(a1);
                        // goto LABEL_248;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_219;
                // goto LABEL_247;
                // goto LABEL_246;
                v239 = NativeSupport.raw(a1);
                // goto LABEL_579;
                v171 = env;
                v541 = NativeSupport.raw(a1, 3, Object.class, 0, v172);
                v541[0] = v92;
                v541[1] = "c";
                v541[2] = v182;
                v721 = InternalUtil.invokeMethodHandle();
                v721 = InternalUtil.spreadOf();
                v547 = NewGlobalRef(v721);
                v721 = sub_46EF4360ED20(a1, 66669, v547);
                // goto LABEL_76;
                // goto LABEL_197;
                v183 = NativeSupport.raw(a1);
                // goto LABEL_568;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_72;
            }
        }
        // label LABEL_72:
        v65 = NativeSupport.exceptionOccurred();
        // goto LABEL_73;
        if (((int)v198) == 0) {
            // goto LABEL_26;
        }
        if (self == 0) {
            v203 = env;
            if (NullPointerException.class == 0) {
                v204 = NativeSupport.raw(a1);
                // label LABEL_223:
                v68 = env;
                if (IllegalStateException.class == 0) {
                    // goto LABEL_719;
                }
                if ((NativeSupport.raw(a1, v204, IllegalStateException.class)) == 0) {
                    v208 = env;
                    // label LABEL_226:
                    if ((NativeSupport.raw(a1, v204, IllegalStateException.class)) == 0) {
                        // goto LABEL_722;
                    }
                    // label LABEL_311:
                    // label LABEL_312:
                    if (((int)(NativeSupport.raw(66675, v721))) == 0) {
                        v322 = Object.lookup();
                        return null;
                        v324 = new Class[3];
                        v324[0] = MethodHandles.Lookup.class;
                        v324[1] = String.class;
                        v324[2] = MethodType.class;
                        v331 = MethodType.methodType();
                        return null;
                        v322.findStatic();
                        return null;
                        v336 = new Class[3];
                        v336[0] = Object.class;
                        v336[1] = Long.TYPE;
                        v336[2] = Long.TYPE;
                        v345 = MethodType.methodType();
                        v347 = new Object[3];
                        v347[0] = v322;
                        v347[1] = "c";
                        v347[2] = v345;
                        v721 = InternalUtil.invokeMethodHandle();
                        v721 = InternalUtil.spreadOf();
                        v353 = NewGlobalRef(v721);
                        v721 = sub_46EF4360ED20(a1, 66675, v353);
                    }
                    v309 = new Object[3];
                    v309[0] = v204;
                    // goto LABEL_315;
                }
                // goto LABEL_250;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_222;
            }
        }
        // label LABEL_222:
        v204 = NativeSupport.exceptionOccurred();
        // goto LABEL_223;
        if (v204 == 0) {
            v59 = env;
            if (IllegalStateException.class == 0) {
                // label LABEL_406:
                NativeSupport.raw(a1);
                // label LABEL_407:
                // label LABEL_720:
                v208 = env;
                // goto LABEL_721;
            }
            v391 = NativeSupport.raw(a1, IllegalStateException.class);
            if (v391 != 0) {
                if (v391 != 0) {
                    super.<init>(&0);
                    Throw(v391);
                } else {
                    v491 = env;
                    if (NullPointerException.class == 0) {
                        v492 = NativeSupport.raw(a1);
                        // goto LABEL_490;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                v492 = NativeSupport.exceptionOccurred();
                // label LABEL_490:
                v208 = env;
                if (IllegalStateException.class == 0) {
                    // label LABEL_721:
                    NativeSupport.raw(a1);
                    // goto LABEL_722;
                }
                // goto LABEL_226;
            }
            v485 = NativeSupport.exceptionOccurred();
            v486 = env;
            // label LABEL_485:
            if ((NativeSupport.raw(a1, v485, IllegalStateException.class)) == 0) {
                // goto LABEL_618;
            }
            // goto LABEL_312;
        }
        // label LABEL_26:
        if (self == 0) {
            v259 = env;
            if (NullPointerException.class == 0) {
                v260 = NativeSupport.raw(a1);
                // label LABEL_272:
                v68 = env;
                if (IllegalStateException.class == 0) {
                    // goto LABEL_719;
                }
                if ((NativeSupport.raw(a1, v260, IllegalStateException.class)) == 0) {
                    if ((v260 instanceof IllegalStateException) == 0) {
                        // goto LABEL_722;
                    }
                    // label LABEL_431:
                    // label LABEL_432:
                    if (((int)(NativeSupport.raw(66677, v721))) == 0) {
                        v424 = Object.lookup();
                        return null;
                        v426 = new Class[3];
                        v426[0] = MethodHandles.Lookup.class;
                        v426[1] = String.class;
                        v426[2] = MethodType.class;
                        v433 = MethodType.methodType();
                        return null;
                        v424.findStatic();
                        return null;
                        v438 = new Class[3];
                        v438[0] = Object.class;
                        v438[1] = Long.TYPE;
                        v438[2] = Long.TYPE;
                        v447 = MethodType.methodType();
                        v449 = new Object[3];
                        v449[0] = v424;
                        v449[1] = "c";
                        v449[2] = v447;
                        v721 = InternalUtil.invokeMethodHandle();
                        v721 = InternalUtil.spreadOf();
                        v455 = NewGlobalRef(v721);
                        v721 = sub_46EF4360ED20(a1, 66677, v455);
                    }
                    v309 = new Object[3];
                    v309[0] = v260;
                    // label LABEL_315:
                    v314 = Long.valueOf();
                    v309[1] = v314;
                    v315 = Long.valueOf();
                    v309[2] = v315;
                    v319 = InternalUtil.invokeSpread();
                    if (v319 != 0) {
                        // goto LABEL_368;
                    }
                    // goto LABEL_496;
                }
                if (((int)(NativeSupport.raw(66676, v721))) != 0) {
                    // label LABEL_275:
                    v265 = env;
                    v266 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v266[0] = v260;
                    v272 = Long.valueOf();
                    v266[1] = v272;
                    v273 = Long.valueOf();
                    v266[2] = v273;
                    v277 = InternalUtil.invokeSpread();
                    if (v277 != 0) {
                        Throw();
                    } else {
                        v502 = env;
                        if (NullPointerException.class == 0) {
                            v357 = NativeSupport.raw(a1);
                            // goto LABEL_429;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_361;
                    // goto LABEL_428;
                }
                // label LABEL_361:
                v357 = NativeSupport.exceptionOccurred();
                // label LABEL_429:
                v89 = env;
                if (IllegalStateException.class == 0) {
                    // goto LABEL_531;
                }
                if ((NativeSupport.raw(a1, v357, IllegalStateException.class)) == 0) {
                    // goto LABEL_722;
                }
                // goto LABEL_431;
                v265 = env;
                if (Class.class == 0) {
                    // goto LABEL_428;
                }
                v394 = NativeSupport.raw(a1, 3, Class.class, 0);
                v265 = env;
                // label LABEL_428:
                v357 = NativeSupport.raw(a1);
                // goto LABEL_429;
                NativeSupport.raw(a1, v394, 2, v397);
                if (methodType == 0) {
                    // goto LABEL_361;
                }
                v401 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_361;
                }
                // goto LABEL_361;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_361;
                }
                v403 = env;
                if (self.findStatic == 0) {
                    v357 = NativeSupport.raw(a1);
                    // goto LABEL_429;
                }
                v712 = NativeSupport.raw(a1, aBxes);
                v356.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_361;
                }
                v408 = env;
                v409 = NativeSupport.raw(a1, 3, Class.class, 0, v712, v401);
                v408 = env;
                NativeSupport.raw(a1, v409, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_427;
                }
                v414 = env;
                if (Long.TYPE == 0) {
                    v420 = NativeSupport.raw(a1);
                    // goto LABEL_606;
                }
                v416 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v409[1] = v416;
                v409[2] = Long.TYPE;
                // label LABEL_427:
                // label LABEL_606:
                if ((v420 instanceof IllegalStateException) == 0) {
                    // goto LABEL_618;
                }
                // goto LABEL_432;
                v408 = env;
                v571 = NativeSupport.raw(a1, 3, Object.class, 0, v409);
                v571[0] = v356;
                v571[1] = "c";
                v571[2] = v419;
                v721 = InternalUtil.invokeMethodHandle();
                v721 = InternalUtil.spreadOf();
                v577 = NewGlobalRef(v721);
                v721 = sub_46EF4360ED20(a1, 66676, v577);
                // goto LABEL_275;
                // goto LABEL_427;
                v420 = NativeSupport.raw(a1);
                // goto LABEL_606;
                // label LABEL_500:
                NativeSupport.exceptionOccurred();
                // goto LABEL_407;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_271;
            }
        }
        // label LABEL_271:
        v260 = NativeSupport.exceptionOccurred();
        // goto LABEL_272;
        if (((int)v420) == 0) {
            // goto LABEL_60;
            // label LABEL_90:
            v86 = env;
            if (NullPointerException.class == 0) {
                v84 = NativeSupport.raw(a1);
                // goto LABEL_104;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_92:
                v87 = NativeSupport.exceptionOccurred();
                v89 = env;
                v90 = NativeSupport.raw(a1, v87, IllegalStateException.class);
                // goto LABEL_94;
                // goto LABEL_531;
            }
            // label LABEL_60:
            if (NativeSupport.hasException()) {
                // goto LABEL_92;
            }
            if (self.p != 0) {
                v59 = env;
                v61 = NativeSupport.raw(a1, IllegalStateException.class);
                if (v61 != 0) {
                    if (v61 != 0) {
                        super.<init>(&0);
                        Throw(v61);
                    } else {
                        v387 = env;
                        if (NullPointerException.class == 0) {
                            v388 = NativeSupport.raw(a1);
                            // label LABEL_398:
                            v208 = env;
                            v90 = NativeSupport.raw(a1, v388);
                            // label LABEL_94:
                            if (v90 == 0) {
                                // goto LABEL_722;
                            }
                            // goto LABEL_106;
                            // goto LABEL_721;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    v388 = NativeSupport.exceptionOccurred();
                    // goto LABEL_398;
                }
                v354 = NativeSupport.exceptionOccurred();
                if ((v354 instanceof IllegalStateException) != 0) {
                    // goto LABEL_107;
                }
                // label LABEL_618:
                v362 = env;
                // goto LABEL_723;
                // goto LABEL_406;
            }
            // goto LABEL_142;
            v84 = NativeSupport.exceptionOccurred();
            // label LABEL_104:
            v89 = env;
            if ((NativeSupport.raw(a1, v84, IllegalStateException.class)) != 0) {
                // label LABEL_106:
                // label LABEL_107:
                if (((int)(NativeSupport.raw(66678, v721))) == 0) {
                    v104 = Object.lookup();
                    return null;
                    v106 = new Class[3];
                    v106[0] = MethodHandles.Lookup.class;
                    v106[1] = String.class;
                    v106[2] = MethodType.class;
                    v113 = MethodType.methodType();
                    return null;
                    v104.findStatic();
                    return null;
                    v118 = new Class[3];
                    v118[0] = Object.class;
                    v118[1] = Long.TYPE;
                    v118[2] = Long.TYPE;
                    v127 = MethodType.methodType();
                    v129 = new Object[3];
                    v129[0] = v104;
                    v129[1] = "c";
                    v129[2] = v127;
                    v721 = InternalUtil.invokeMethodHandle();
                    v721 = InternalUtil.spreadOf();
                    v135 = NewGlobalRef(v721);
                    v721 = sub_46EF4360ED20(a1, 66678, v135);
                }
                v96 = new Object[3];
                v96[0] = v84;
                // label LABEL_110:
                v101 = Long.valueOf();
                v96[1] = v101;
                v102 = Long.valueOf();
                v96[2] = v102;
                v361 = InternalUtil.invokeSpread();
                if (v361 != 0) {
                    // label LABEL_368:
                    v362 = env;
                    // label LABEL_723:
                    NativeSupport.raw(a1);
                    return null;
                }
                // label LABEL_496:
                return null;
            }
            // goto LABEL_722;
            // label LABEL_531:
            NativeSupport.raw(a1);
            // goto LABEL_722;
        }
        // label LABEL_142:
        v137 = env;
        if (Ht.class == 0) {
            v278 = NativeSupport.raw(a1);
            // label LABEL_372:
            v89 = env;
            if (IllegalStateException.class == 0) {
                // goto LABEL_531;
            }
            if ((NativeSupport.raw(a1, v278, IllegalStateException.class)) == 0) {
                // goto LABEL_722;
            }
            // label LABEL_374:
            if (((int)(NativeSupport.raw(66682, v721))) != 0) {
                // goto LABEL_375;
            }
            if (Object.class == 0) {
                // goto LABEL_523;
            }
            if (lookup == 0) {
                // goto LABEL_523;
            }
            v383 = Object.lookup();
            // goto LABEL_523;
            v369 = env;
            if (Class.class == 0) {
                // goto LABEL_483;
            }
            v457 = NativeSupport.raw(a1, 3, Class.class, 0);
            v369 = env;
            // label LABEL_483:
            v484 = NativeSupport.raw(a1);
            // goto LABEL_524;
            NativeSupport.raw(a1, v457, 2, v460);
            if (methodType == 0) {
                // goto LABEL_523;
            }
            v464 = Object.methodType();
            // goto LABEL_523;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_523;
            }
            v466 = env;
            if (self.findStatic == 0) {
                v484 = NativeSupport.raw(a1);
                // goto LABEL_524;
            }
            v715 = NativeSupport.raw(a1, aBxes);
            v383.findStatic();
            if (IllegalStateException.class == 0) {
                NativeSupport.exceptionOccurred();
                // goto LABEL_722;
            }
            v471 = env;
            v472 = NativeSupport.raw(a1, 3, Class.class, 0, v715, v464);
            v471 = env;
            NativeSupport.raw(a1, v472, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_482;
            }
            v477 = env;
            if (Long.TYPE == 0) {
                v483 = NativeSupport.raw(a1);
                // goto LABEL_616;
            }
            v479 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v472[1] = v479;
            v472[2] = Long.TYPE;
            // label LABEL_482:
            // label LABEL_616:
            if ((v483 instanceof IllegalStateException) == 0) {
                // goto LABEL_618;
            }
            // label LABEL_527:
            if (((int)(NativeSupport.raw(66684, v721))) == 0) {
                v508 = Object.lookup();
                return null;
                v510 = new Class[3];
                v510[0] = MethodHandles.Lookup.class;
                v510[1] = String.class;
                v510[2] = MethodType.class;
                v517 = MethodType.methodType();
                return null;
                v508.findStatic();
                return null;
                v522 = new Class[3];
                v522[0] = Object.class;
                v522[1] = Long.TYPE;
                v522[2] = Long.TYPE;
                v531 = MethodType.methodType();
                v533 = new Object[3];
                v533[0] = v508;
                v533[1] = "c";
                v533[2] = v531;
                v721 = InternalUtil.invokeMethodHandle();
                v721 = InternalUtil.spreadOf();
                v539 = NewGlobalRef(v721);
                v721 = sub_46EF4360ED20(a1, 66684, v539);
            }
            v96 = new Object[3];
            v96[0] = v483;
            // goto LABEL_110;
            v471 = env;
            v581 = NativeSupport.raw(a1, 3, Object.class, 0, v472);
            v581[0] = v383;
            v581[1] = "c";
            v581[2] = v482;
            v721 = InternalUtil.invokeMethodHandle();
            v721 = InternalUtil.spreadOf();
            v587 = NewGlobalRef(v721);
            v721 = sub_46EF4360ED20(a1, 66682, v587);
            // label LABEL_375:
            v369 = env;
            v370 = NativeSupport.raw(a1, 3, Object.class, 0);
            v370[0] = v483;
            v376 = Long.valueOf();
            v370[1] = v376;
            v377 = Long.valueOf();
            v370[2] = v377;
            v381 = InternalUtil.invokeSpread();
            if (v381 != 0) {
                Throw();
            } else {
                v504 = env;
                if (NullPointerException.class == 0) {
                    v484 = NativeSupport.raw(a1);
                    // label LABEL_524:
                    v89 = env;
                    if ((NativeSupport.raw(a1, v484, IllegalStateException.class)) != 0) {
                        // label LABEL_526:
                        // goto LABEL_527;
                    }
                    // label LABEL_722:
                    v362 = env;
                    // goto LABEL_723;
                    // goto LABEL_531;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // label LABEL_523:
            v484 = NativeSupport.exceptionOccurred();
            // goto LABEL_524;
            // goto LABEL_483;
            // goto LABEL_482;
            v483 = NativeSupport.raw(a1);
            // goto LABEL_616;
            v366 = NativeSupport.exceptionOccurred();
            v89 = env;
            v385 = NativeSupport.raw(a1, v366, IllegalStateException.class);
            // goto LABEL_393;
            // goto LABEL_531;
        }
        v138 = NativeSupport.raw(a1, Ht.class);
        if (v138 == 0) {
            // goto LABEL_371;
        }
        if (self == 0) {
            v365 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_627;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_371;
            }
        }
        if (QX.class == 0) {
            // goto LABEL_371;
        }
        if (self.x == 0) {
            // goto LABEL_371;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_371;
        }
        if (List.class == 0) {
            // goto LABEL_371;
        }
        if (List.class == 0) {
            // goto LABEL_371;
        }
        v143 = env;
        if (List.copyOf == 0) {
            // label LABEL_492:
            v278 = NativeSupport.raw(a1);
            // goto LABEL_372;
        }
        v725 = NativeSupport.raw(a1, List.class, List.copyOf, self.x);
        if (NativeSupport.hasException()) {
            // label LABEL_371:
            v278 = NativeSupport.exceptionOccurred();
            // goto LABEL_372;
        }
        if (self == 0) {
            v365 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_627;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_371;
            }
        }
        if (QX.class == 0) {
            // goto LABEL_371;
        }
        if (self.G == 0) {
            // goto LABEL_371;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_371;
        }
        if (self == 0) {
            v365 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_627;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_371;
            }
        }
        if (self.N == 0) {
            // goto LABEL_371;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_371;
        }
        v143 = env;
        if (List.class == 0) {
            // goto LABEL_492;
        }
        v727 = NativeSupport.raw(a1, List.class, List.copyOf, self.N);
        if (NativeSupport.hasException()) {
            // goto LABEL_371;
        }
        if (self == 0) {
            v365 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_627;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_371;
            }
        }
        if (self.R == 0) {
            // goto LABEL_371;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_371;
        }
        v143 = env;
        if (List.class == 0) {
            // goto LABEL_492;
        }
        v728 = NativeSupport.raw(a1, List.class, List.copyOf, self.R);
        if (NativeSupport.hasException()) {
            // goto LABEL_371;
        }
        if (self == 0) {
            v365 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_627;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_371;
            }
        }
        if (self.L == 0) {
            // goto LABEL_371;
        }
        v729 = self.L;
        if (NativeSupport.hasException()) {
            // goto LABEL_371;
        }
        if (self == 0) {
            v365 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_627;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_371;
            }
        }
        if (self.p == 0) {
            // goto LABEL_371;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_371;
        }
        if (Ht.class == 0) {
            // goto LABEL_371;
        }
        if (Ht.class == 0) {
            // goto LABEL_371;
        }
        if (self. >= init>) {
            // goto LABEL_371;
        }
        if (v138 == 0) {
            v365 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_371;
            // label LABEL_627:
            v278 = NativeSupport.raw(a1);
            // goto LABEL_372;
        }
        super.<init>(v725);
        if (NativeSupport.hasException()) {
            // goto LABEL_371;
        }
        if (v19 != 0) {
            return null;
        }
        if (((int)(NativeSupport.raw(66680, v721))) != 0) {
            // goto LABEL_629;
        }
        if (Object.class == 0) {
            // goto LABEL_712;
        }
        if (lookup == 0) {
            // goto LABEL_712;
        }
        v663 = Object.lookup();
        // goto LABEL_712;
        v594 = env;
        if (Class.class == 0) {
            // goto LABEL_713;
        }
        v665 = NativeSupport.raw(a1, 3, Class.class, 0);
        v594 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_713;
        }
        NativeSupport.raw(a1, v665, 0, MethodHandles.Lookup.class);
        v594 = env;
        if (String.class == 0) {
            // goto LABEL_713;
        }
        NativeSupport.raw(a1, v665, 1, String.class);
        v594 = env;
        if (MethodType.class == 0) {
            // goto LABEL_713;
        }
        NativeSupport.raw(a1, v665, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_712;
        }
        v672 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_712;
        }
        // goto LABEL_712;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_712;
        }
        v674 = env;
        if (self.findStatic == 0) {
            v698 = NativeSupport.raw(a1);
            // goto LABEL_716;
        }
        NativeSupport.raw(a1, aBxes);
        v722 = v663.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_712;
        }
        if (Boolean.class == 0) {
            // goto LABEL_712;
        }
        v680 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_715;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v594 = env;
        if (Class.class == 0) {
            // goto LABEL_713;
        }
        v682 = NativeSupport.raw(a1, 2, Class.class, 0);
        if (Long.class == 0) {
            // label LABEL_712:
            v698 = NativeSupport.exceptionOccurred();
            // goto LABEL_716;
        }
        v680 = env;
        if (Long.TYPE == 0) {
            // label LABEL_715:
            v698 = NativeSupport.raw(a1);
            // label LABEL_716:
            v68 = env;
            if ((NativeSupport.raw(a1, v698, IllegalStateException.class)) == 0) {
                v385 = v698 instanceof IllegalStateException;
                // label LABEL_393:
                if (v385 == 0) {
                    // goto LABEL_722;
                }
                // goto LABEL_526;
            }
            // goto LABEL_374;
            // label LABEL_719:
            NativeSupport.raw(a1);
            // goto LABEL_720;
        }
        v687 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v682[0] = v687;
        v682[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_712;
        }
        v690 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_712;
        }
        v594 = env;
        if (Object.class == 0) {
            // goto LABEL_713;
        }
        v692 = NativeSupport.raw(a1, 3, Object.class, 0, v682, v672);
        v692[0] = v663;
        v692[1] = "c";
        v692[2] = v690;
        if (InternalUtil.class == 0) {
            // goto LABEL_712;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_712;
        }
        v721 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_712;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_712;
        }
        v721 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_712;
        }
        v701 = NewGlobalRef(v721);
        v721 = sub_46EF4360ED20(a1, 66680, v701);
        // label LABEL_629:
        v594 = env;
        if (Object.class == 0) {
            // label LABEL_713:
            v698 = NativeSupport.raw(a1);
            // goto LABEL_716;
        }
        v595 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_712;
        }
        if (Long.class == 0) {
            // goto LABEL_712;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_712;
        }
        v601 = Long.valueOf();
        v595[0] = v601;
        if (NativeSupport.hasException()) {
            // goto LABEL_712;
        }
        v602 = Long.valueOf();
        v595[1] = v602;
        if (NativeSupport.hasException()) {
            // goto LABEL_712;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_712;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_712;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_712;
        }
        v606 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_712;
        }
        if (Boolean.class == 0) {
            // goto LABEL_712;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_712;
        }
        v724 = (int)(v606.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_712;
        }
        v724 = v724 == 0;
        if (((int)(NativeSupport.raw(66685, v721))) == 0) {
            v609 = Object.lookup();
            return null;
            v611 = new Class[3];
            v611[0] = MethodHandles.Lookup.class;
            v611[1] = String.class;
            v611[2] = MethodType.class;
            v618 = MethodType.methodType();
            return null;
            v609.findStatic();
            v626 = new Class[3];
            v626[0] = Boolean.TYPE;
            v626[1] = Long.TYPE;
            v626[2] = Long.TYPE;
            v638 = MethodType.methodType();
            v640 = new Object[3];
            v640[0] = v609;
            v640[1] = "c";
            v640[2] = v638;
            v721 = InternalUtil.invokeMethodHandle();
            v721 = InternalUtil.spreadOf();
            v646 = NewGlobalRef(v721);
            v721 = sub_46EF4360ED20(a1, 66685, v646);
        }
        v648 = new Object[3];
        v652 = Boolean.valueOf();
        v648[0] = v652;
        v657 = Long.valueOf();
        v648[1] = v657;
        v658 = Long.valueOf();
        v648[2] = v658;
        InternalUtil.invokeSpread();
    }

    public static void m(int[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static int[] L() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3f919310  ((Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;)
    // lift confidence: high
    private static IllegalStateException a(IllegalStateException arg0) {
        return arg0;
    }

    // native EA: 0x46ef3f919320  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x6AAD;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (QX.c == 0) {
            // goto LABEL_206;
        }
        v158 = QX.c.get(v9);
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
        if (QX.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= QX.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(QX.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(QX.b, v40, 2);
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
        if (QX.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = QX.d.get(v158);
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
            if (((int)(NativeSupport.raw(66679, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 66679, v119);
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
            if (((int)(NativeSupport.raw(66681, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 66681, v125);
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
                        if (((int)(NativeSupport.raw(66683, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x580051002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 66683, v155);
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
            if (QX.class == 0) {
                // goto LABEL_185;
            }
            if (QX.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (QX.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, QX.class, QX.d);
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
        if (QX.c == 0) {
            // goto LABEL_206;
        }
        v158 = QX.c.putIfAbsent(v9);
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

    // native EA: 0x46ef3f91b630  ((IJIIJ)I)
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

    // native EA: 0x46ef3f91b730  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = QX.a(v73);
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

    // native EA: 0x46ef3f91c330  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (QX.class == 0) {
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
        if (((int)(NativeSupport.raw(66686, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 66686, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(66687, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 66687, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(66688, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 66688, v86);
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

    // native EA: 0x46ef3f91d5a0  ((JJ)I)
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
        if (QX.class == 0) {
            // goto LABEL_138;
        }
        if (QX.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (QX.f == 0) {
            // goto LABEL_135;
        }
        if (v6 >= QX.f.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (QX.f[0] != 0) {
            // goto LABEL_7;
        }
        if (QX.class == 0) {
            // goto LABEL_138;
        }
        if (QX.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (QX.e == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= QX.e.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((QX.e[0] != 0) && ((QX.e[0] instanceof String) != 0)) {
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
                    v62 = ((-21) + ((v5 >> 35) & 0x7F)) + ((((-21) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = QX.e[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (QX.e[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = QX.e[0].toCharArray();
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
                        if (QX.class == 0) {
                            break;
                        }
                        if (QX.f == 0) {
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
                        if (QX.f == 0) {
                            // goto LABEL_135;
                        }
                        QX.f[(int)v6] = v50;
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

    // native EA: 0x46ef3f91e460  (()V)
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
            Object[] v92 = new Object[15];
            Object[] v95 = new Object[3];
            Object[] v97 = new Object[4];
            Object[] v99 = new Object[5];
            Object[] v102 = new Object[5];
            Object[] v105 = new Object[7];
            Object[] v108 = new Object[8];
            Object[] v111 = new Object[8];
            Object[] v114 = new Object[4];
            Object[] v115 = new Object[8];
            Object[] v117 = new Object[11];

        if (((int)(NativeSupport.raw(66689, v90))) != 0) {
            if (QX.e == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            v33 = NativeSupport.newString(&0x4D004A00540023);
            v90 = v33.intern();
            v35 = NewGlobalRef(v90);
            v90 = sub_46EF4360ED20(env, 66689, v35);
            if (QX.e == 0) {
                // goto LABEL_65;
            }
        }
        QX.e[0] = v90;
        QX.e[1] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(66690, v89))) != 0) {
            if (QX.f == 0) {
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
            v89 = sub_46EF4360ED20(env, 66690, v39);
            if (QX.f == 0) {
                // goto LABEL_65;
            }
        }
        QX.f[1] = v89;
        QX.e[2] = Void.TYPE;
        if (((int)(NativeSupport.raw(66691, v88))) != 0) {
            if (QX.f != 0) {
                // goto LABEL_27;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v40 = NativeSupport.newString(stack);
            v88 = v40.intern();
            v42 = NewGlobalRef(v88);
            v88 = sub_46EF4360ED20(env, 66691, v42);
            if (QX.f != 0) {
                // label LABEL_27:
                QX.f[2] = v88;
                if (((int)(NativeSupport.raw(66692, v87))) != 0) {
                } else {
                    __rdtsc();
                    v43 = NativeSupport.newString(&0x7002C007C006A);
                    v87 = v43.intern();
                    v45 = NewGlobalRef(v87);
                    v87 = sub_46EF4360ED20(env, 66692, v45);
                }
                QX.e[3] = v87;
                if (((int)(NativeSupport.raw(66693, v86))) != 0) {
                } else {
                    __rdtsc();
                    v46 = NativeSupport.newString(stack);
                    v86 = v46.intern();
                    v48 = NewGlobalRef(v86);
                    v86 = sub_46EF4360ED20(env, 66693, v48);
                }
                QX.e[4] = v86;
                if (((int)(NativeSupport.raw(66694, v85))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v49 = NativeSupport.newString(stack);
                    v85 = v49.intern();
                    v51 = NewGlobalRef(v85);
                    v85 = sub_46EF4360ED20(env, 66694, v51);
                }
                QX.e[5] = v85;
                if (((int)(NativeSupport.raw(66695, v84))) != 0) {
                } else {
                    __rdtsc();
                    v52 = NativeSupport.newString(&2555992);
                    v84 = v52.intern();
                    v54 = NewGlobalRef(v84);
                    v84 = sub_46EF4360ED20(env, 66695, v54);
                }
                QX.e[6] = v84;
                if (((int)(NativeSupport.raw(66696, v83))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v55 = NativeSupport.newString(stack);
                    v83 = v55.intern();
                    v57 = NewGlobalRef(v83);
                    v83 = sub_46EF4360ED20(env, 66696, v57);
                }
                QX.e[7] = v83;
                if (((int)(NativeSupport.raw(66697, v82))) != 0) {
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
                    v82 = sub_46EF4360ED20(env, 66697, v60);
                }
                QX.e[8] = v82;
                if (((int)(NativeSupport.raw(66698, v81))) != 0) {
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
                    v61 = NativeSupport.newString(stack);
                    v81 = v61.intern();
                    v63 = NewGlobalRef(v81);
                    v81 = sub_46EF4360ED20(env, 66698, v63);
                }
                QX.e[9] = v81;
                if (((int)(NativeSupport.raw(66699, v80))) != 0) {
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
                    v80 = v64.intern();
                    v66 = NewGlobalRef(v80);
                    v80 = sub_46EF4360ED20(env, 66699, v66);
                }
                QX.e[10] = v80;
                if (((int)(NativeSupport.raw(66700, v79))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v67 = NativeSupport.newString(stack);
                    v79 = v67.intern();
                    v69 = NewGlobalRef(v79);
                    v79 = sub_46EF4360ED20(env, 66700, v69);
                }
                QX.e[11] = v79;
                if (((int)(NativeSupport.raw(66701, v78))) != 0) {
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
                    v70 = NativeSupport.newString(stack);
                    v78 = v70.intern();
                    v72 = NewGlobalRef(v78);
                    v78 = sub_46EF4360ED20(env, 66701, v72);
                }
                QX.e[12] = v78;
                if (((int)(NativeSupport.raw(66702, v77))) != 0) {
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
                    v77 = sub_46EF4360ED20(env, 66702, v75);
                }
                QX.e[13] = v77;
                return;
            }
        }
        // label LABEL_65:
    }

    // native EA: 0x46ef3f91fd70  ((JJ)Ljava/lang/Class;)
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

        v53 = QX.a(arg0);
        v54 = v53;
        if (QX.e == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= QX.e.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((QX.e[0] == 0) || (v15 = QX.e[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((QX.e[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (QX.class == 0) {
            // goto LABEL_41;
        }
        if (QX.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (QX.f == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, QX.class, QX.f);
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
        if (QX.class == 0) {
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
        if (QX.class == 0) {
            // goto LABEL_41;
        }
        if (QX.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, QX.class, QX.e);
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

    // native EA: 0x46ef3f920550  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3f9209d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (QX.class == 0) {
            // goto LABEL_4;
        }
        if (QX.a == 0) {
            // goto LABEL_4;
        }
        v30 = QX.a(arg0);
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
                if (QX.class == 0) {
                    // goto LABEL_4;
                }
                if (QX.b == 0) {
                    // goto LABEL_4;
                }
                v30 = QX.b(v30);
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

    // native EA: 0x46ef3f920db0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (QX.class == 0) {
            // goto LABEL_4;
        }
        if (QX.a == 0) {
            // goto LABEL_4;
        }
        v150 = QX.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (QX.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (QX.e == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= QX.e.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (QX.e[0] != 0) {
            v16 = QX.e[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (QX.f == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (QX.f == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < QX.f.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (QX.f[0] != 0) {
                        v150 = QX.f[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (QX.f[0] != 0) {
                            v150 = QX.f[0].substring(v151);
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
                            if (QX.class == 0) {
                                // goto LABEL_4;
                            }
                            if (QX.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = QX.b(v150);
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
                            if (QX.f[0] != 0) {
                                v150 = QX.f[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (QX.f[0] != 0) {
                                    v150 = QX.f[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (QX.f[0] != 0) {
                                        v150 = QX.f[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = QX.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (QX.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = QX.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (QX.e == 0) {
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
                                                if (QX.e == 0) {
                                                    // goto LABEL_182;
                                                }
                                                QX.e[(int)v151] = v124;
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
                                                        if (QX.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (QX.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = QX.b(v150);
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
                                            if (QX.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = QX.f[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(66703, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 66703, v94);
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
                                                if (((int)(NativeSupport.raw(66704, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 66704, v148);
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
                                            if (QX.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = QX.f[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = QX.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (QX.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (QX.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = QX.b(&0x1CFC0427D3A72);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = QX.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (QX.class == 0) {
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
        v108 = QX.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (QX.e[0] == 0) {
            // goto LABEL_182;
        }
        v150 = QX.e[0].getKey();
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

    // native EA: 0x46ef3f922d90  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3f923510  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (QX.class == 0) {
            // goto LABEL_4;
        }
        if (QX.a == 0) {
            // goto LABEL_4;
        }
        v37 = QX.a(arg0);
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
                if (QX.class == 0) {
                    // goto LABEL_4;
                }
                if (QX.b == 0) {
                    // goto LABEL_4;
                }
                v37 = QX.b(v37);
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

    // native EA: 0x46ef3f923970  ((JJ)Ljava/lang/reflect/Method;)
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

        if (QX.class == 0) {
            // goto LABEL_4;
        }
        if (QX.a == 0) {
            // goto LABEL_4;
        }
        v315 = QX.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (QX.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (QX.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= QX.e.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((QX.e[0] == 0) || (v16 = QX.e[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = QX.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (QX.e[0] != 0) {
                v315 = QX.e[0].getKey();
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
        if (QX.class == 0) {
            // goto LABEL_4;
        }
        if (QX.b == 0) {
            // goto LABEL_4;
        }
        v315 = QX.b(v315);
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
                if (QX.class == 0) {
                    // goto LABEL_4;
                }
                if (QX.b == 0) {
                    // goto LABEL_4;
                }
                v315 = QX.b(v315);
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
        if (QX.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (QX.a == 0) {
                // goto LABEL_4;
            }
            v315 = QX.a(&AbstractMap.SimpleImmutableEntry.f[0]);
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
            if (((int)(NativeSupport.raw(66705, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 66705, v105);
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
                v315 = QX.b(&0x1CFC0427D3A72);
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
                            if (QX.class == 0) {
                                // goto LABEL_4;
                            }
                            if (QX.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = QX.b(v315);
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
                        if (QX.e == 0) {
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
                        if (QX.e == 0) {
                            // goto LABEL_289;
                        }
                        QX.e[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(66706, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 66706, v172);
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
                        if (((int)(NativeSupport.raw(66707, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 66707, v197);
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
                        if (QX.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = QX.e[0].getName();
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
                        if (QX.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = QX.e[0].getName();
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
                                if (((int)(NativeSupport.raw(66708, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 66708, v223);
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
                        if (QX.class == 0) {
                            // goto LABEL_4;
                        }
                        if (QX.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = QX.b(&0x1CFC0427D3A72);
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
            if (QX.class == 0) {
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

    // native EA: 0x46ef3f92b3f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 230)) > 0xD) || (, !(_bittest(&8195, (int)(v139 + 26))))) {
            if (((int)v139) != 108) {
                if (QX.class == 0) {
                    // goto LABEL_19;
                }
                if (QX.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (QX.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, QX.class, QX.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (QX.e == 0) {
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
                v139 = NativeSupport.raw(a1, QX.class, QX.e);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (QX.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, QX.class, QX.a, arg4);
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
                                    if (v139 == 99) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 88) {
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
        if (QX.class == 0) {
            // goto LABEL_19;
        }
        if (QX.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, QX.class, QX.c, arg4);
        v20 = env;
        if (QX.e == 0) {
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
        v139 = NativeSupport.raw(a1, QX.class, QX.e);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (QX.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, QX.class, QX.a, arg4);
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
                            case 108:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 230:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 243:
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
        if (((int)(NativeSupport.raw(66782, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 66782, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(66783, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 66783, v111);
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
        if (((int)(NativeSupport.raw(66784, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 66784, v114);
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

    // native EA: 0x46ef3f926e90  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = QX.a(arg0);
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

    // native EA: 0x46ef3f927510  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (QX.class == 0) {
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
        if (QX.class == 0) {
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
        if (((int)(NativeSupport.raw(66709, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 66709, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(66710, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 66710, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(66711, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 66711, v79);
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
            super.<init>(v86, QX.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3f9286c0  (()V)
    // lift confidence: low
    private static void _9e22d2b643ef0e0e608527f82e953c94() {
            long v14;
            long v25;
            long v31;
            long v36;
            long v37;
            long v41;
            long v46;
            long v50;
            long v52;
            int v55;
            long v59;
            long v61;
            long v64;
            long v69;
            long v76;
            long v83;
            long v86;
            long v88;
            long v94;
            long v95;
            long v97;
            long v98;
            long v100;
            int v102;
            int v105;
            long v112;
            long v117;
            long v119;
            long v120;
            long v122;
            int v124;
            long v129;
            long v130;
            long v132;
            long v136;
            long v138;
            long v140;
            long v142;
            long v144;
            long v146;
            long v148;
            long v150;
            long v152;
            int v156;
            int v158;
            long v160;
            int v161;
            long v163;
            int v164;
            long v166;
            int v167;
            long v169;
            int v170;
            int v172;
            int v176;
            long v177;
            int v178;
            long v179;
            int v180;
            long v181;
            int v182;
            long v183;
            int v184;
            long v185;
            int v186;
            long v187;
            int v188;
            long v189;
            int v190;
            long v191;
            int v192;
            int v202;
            int v204;
            long v213;
            long v221;
            long v222;
            long v223;
            long v224;
            long v239;
            long v240;
            long v242;
            long v243;
            long v244;
            long v245;
            int v267;
            Object[] v268 = new Object[2];
            Object[] v270 = new Object[4];
            Object[] v272 = new Object[13];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v221 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v221 == 0) {
            // goto LABEL_224;
        }
        v221 = v221.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Xw == 0) {
            // goto LABEL_4;
        }
        v221 = odd.Xw(v221);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (QX.class == 0) {
            // goto LABEL_4;
        }
        if (QX.a == 0) {
            // goto LABEL_4;
        }
        QX.a = v221;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = QX.a ^ 0x166F30744692;
        v221 = (int)(((QX.a ^ 0x166F30744692) >> 32) >>> 32);
        v221 = 14;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v221 = new Object[(int)v221];
        if (v221 == 0) {
            // goto LABEL_4;
        }
        if (QX.e == 0) {
            // goto LABEL_4;
        }
        QX.e = v221;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v221 = 14;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v221 = new String[(int)v221];
        if (v221 == 0) {
            // goto LABEL_4;
        }
        if (QX.f == 0) {
            // goto LABEL_4;
        }
        QX.f = v221;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (QX.a == 0) {
            // goto LABEL_4;
        }
        QX.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v221 = 3;
        v221 = new int[3];
        if (v221 == 0) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v25 = new HashMap();
        if (v25 == 0) {
            // goto LABEL_4;
        }
        v223.m256i_i64[0] = v25;
        v223.m256i_i32[2] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v223.m256i_i64[0] == 0) {
            // goto LABEL_224;
        }
        super.<init>(v223.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (QX.class == 0) {
            // goto LABEL_4;
        }
        if (QX.d == 0) {
            // goto LABEL_4;
        }
        QX.d = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v223.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(66712, v240))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v59 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v61 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v64 = env;
            NativeSupport.raw(a1, v61, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v61[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v61[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v69 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v59.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Void.class == 0) {
                // goto LABEL_4;
            }
            if (Void.TYPE == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v76 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v76[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v83 = GetStaticObjectField(Long.class);
            v76[1] = v83;
            v76[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v86 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v88 = new Object[3];
            v88[0] = v59;
            v88[1] = "c";
            v88[2] = v86;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v240 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v240 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v94 = NewGlobalRef(v240);
            v240 = sub_46EF4360ED20(a1, 66712, v94);
        }
        v31 = new Object[3];
        v31[0] = v221;
        v36 = Long.valueOf();
        v31[1] = v36;
        v37 = Long.valueOf();
        v31[2] = v37;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(66713, v245))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v95 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v245 = v95.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v97 = NewGlobalRef(v245);
            v41 = sub_46EF4360ED20(a1, 66713, v97);
        }
        v221 = Cipher.getInstance(v41);
        v222 = (int)(((int)(v221 >>> 32)) >>> 32);
        v222 = 2;
        if (((int)(NativeSupport.raw(66714, v244))) != 0) {
        } else {
            __rdtsc();
            v98 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v244 = v98.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v100 = NewGlobalRef(v244);
            v46 = sub_46EF4360ED20(a1, 66714, v100);
        }
        v223.m256i_i64[0] = v46;
        v223.m256i_i64[0] = SecretKeyFactory.getInstance(v223);
        v223.m256i_i32[2] = 8;
        v50 = new byte[8];
        v223.m256i_i64[1] = v50;
        if (v50 != 0) {
            v223.m256i_i64[2] = v50;
            v223.m256i_i32[6] = 0;
            v52 = HIBYTE(QX.a);
            v224 = (int)(((int)(v52 >>> 32)) >>> 32);
            v224 = (byte)v52;
            if ((v223.m256i_i32[6] >= v50.length) || (v223.m256i_i32[6] < 0)) {
                // label LABEL_212:
                // goto LABEL_225;
            }
            NativeSupport.setByteArrayRegion(v50, v223.m256i_u32[6], 1, v224);
            while (1) {
                v223.m256i_i64[2] = v223.m256i_i64[1];
                v223.m256i_i32[6] = 1;
                v224 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v223.m256i_i64[1] == 0) {
                    break;
                }
                v105 = v223.m256i_i64[1].length;
                if ((v223.m256i_i32[6] >= v105) || (v223.m256i_i32[6] < 0)) {
                    // goto LABEL_212;
                }
                NativeSupport.setByteArrayRegion(v223.m256i_i64[1], v223.m256i_u32[6], 1, v224);
                if (0 >= 0xFF) {
                    v267 = *v223.m256i_i8;
                    *v223.m256i_i8 = v267;
                } else {
                    v102 = 0 + 1;
                }
                v223.m256i_i32[4] = ++v55;
                v223.m256i_i32[6] = 8;
                if (8 == 64) {
                    v223.m256i_i64[2] = new DESKeySpec();
                    if (v223.m256i_i64[2] != 0) {
                        *(v223.m256i_u64[2]) = *(v223.m256i_u64[1]);
                        v223.m256i_i64[1] = v223.m256i_i64[3];
                        v223.m256i_i64[2] = v223.m256i_i64[3];
                        v223.m256i_i64[3] = v223.m256i_i64[2];
                        if (v223.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v223.m256i_u64[3]);
                        if (v223.m256i_i64[0] == 0) {
                            break;
                        }
                        v223.m256i_i64[0] = v223.m256i_i64[0].generateSecret(v223.m256i_u64[1]);
                        v112 = new IvParameterSpec();
                        v223.m256i_i64[1] = v112;
                        if (v112 != 0) {
                            v223.m256i_i64[2] = v112;
                            v223.m256i_i32[6] = 8;
                            v223.m256i_i64[3] = new byte[8];
                            if (v223.m256i_i64[3] != 0) {
                                if (v223.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v223.m256i_u64[3]);
                                if (v221 == 0) {
                                    break;
                                }
                                v221.init(v222);
                                v221 = 2;
                                v117 = new long[2];
                                if (v117 != 0) {
                                    v221 = 0;
                                    if (((int)(NativeSupport.raw(66715, v243))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v120 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v243 = v120.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v122 = NewGlobalRef(v243);
                                        v119 = sub_46EF4360ED20(a1, 66715, v122);
                                    }
                                    v221 = sub_46EF4360F510(a1, v119);
                                    v222 = 0;
                                    v223.m256i_i32[0] = 8;
                                    while (1) {
                                        v239 = 0;
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v119 == 0) {
                                            // goto LABEL_224;
                                        }
                                        v221 = v119.substring(v222);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)(NativeSupport.raw(66716, v242))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v130 = NativeSupport.newString(stack);
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v242 = v130.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v132 = NewGlobalRef(v242);
                                            v129 = sub_46EF4360ED20(a1, 66716, v132);
                                        }
                                        if (self.getBytes == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v221 == 0) {
                                            // goto LABEL_224;
                                        }
                                        v221 = v221.getBytes(v129);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v222 = v239;
                                        v223.m256i_i64[0] = v221;
                                        v223.m256i_i32[2] = 0;
                                        if (v221 == 0) {
                                            // goto LABEL_224;
                                        }
                                        if (v223.m256i_i32[2] >= v221.length) {
                                            // goto LABEL_212;
                                        }
                                        if (v223.m256i_i32[2] < 0) {
                                            // goto LABEL_212;
                                        }
                                        v136 = GetPrimitiveArrayCritical(v221, 0);
                                        v223.m256i_i32[0] = *(v136 + v223.m256i_i32[2]);
                                        ReleasePrimitiveArrayCritical(v221, v136, 2);
                                        v223.m256i_i64[0] = ((long)v223.m256i_u32[0]) << 56;
                                        v223.m256i_i64[1] = v221;
                                        v223.m256i_i32[4] = 1;
                                        if (v223.m256i_i32[4] >= v221.length) {
                                            // goto LABEL_212;
                                        }
                                        if (v223.m256i_i32[4] < 0) {
                                            // goto LABEL_212;
                                        }
                                        v138 = GetPrimitiveArrayCritical(v221, 0);
                                        v223.m256i_i32[2] = *(v138 + v223.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v221, v138, 2);
                                        v223.m256i_i64[2] = 2;
                                        v223.m256i_i64[0] = ((long)v223.m256i_u8[8]) << 48;
                                        v223.m256i_i64[1] = v221;
                                        if (v223.m256i_i32[4] >= v221.length) {
                                            // goto LABEL_212;
                                        }
                                        if (v223.m256i_i32[4] < 0) {
                                            // goto LABEL_212;
                                        }
                                        v140 = GetPrimitiveArrayCritical(v221, 0);
                                        v223.m256i_i32[2] = *(v140 + v223.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v221, v140, 2);
                                        v223.m256i_i64[2] = 3;
                                        v223.m256i_i64[0] = ((long)v223.m256i_u8[8]) << 40;
                                        v223.m256i_i64[1] = v221;
                                        if (v223.m256i_i32[4] >= v221.length) {
                                            // goto LABEL_212;
                                        }
                                        if (v223.m256i_i32[4] < 0) {
                                            // goto LABEL_212;
                                        }
                                        v142 = GetPrimitiveArrayCritical(v221, 0);
                                        v223.m256i_i32[2] = *(v142 + v223.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v221, v142, 2);
                                        v223.m256i_i64[2] = 4;
                                        v223.m256i_i64[0] = ((long)v223.m256i_u8[8]) << 32;
                                        v223.m256i_i64[1] = v221;
                                        if (v223.m256i_i32[4] >= v221.length) {
                                            // goto LABEL_212;
                                        }
                                        if (v223.m256i_i32[4] < 0) {
                                            // goto LABEL_212;
                                        }
                                        v144 = GetPrimitiveArrayCritical(v221, 0);
                                        v223.m256i_i32[2] = *(v144 + v223.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v221, v144, 2);
                                        v223.m256i_i64[2] = 5;
                                        v223.m256i_i64[0] = (int)(v223.m256i_i32[2] << 24);
                                        v223.m256i_i64[1] = v221;
                                        if (v223.m256i_i32[4] >= v221.length) {
                                            // goto LABEL_212;
                                        }
                                        if (v223.m256i_i32[4] < 0) {
                                            // goto LABEL_212;
                                        }
                                        v146 = GetPrimitiveArrayCritical(v221, 0);
                                        v223.m256i_i32[2] = *(v146 + v223.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v221, v146, 2);
                                        v223.m256i_i64[2] = 6;
                                        v223.m256i_i64[0] = v223.m256i_u8[8] << 16;
                                        v223.m256i_i64[1] = v221;
                                        if (v223.m256i_i32[4] >= v221.length) {
                                            // goto LABEL_212;
                                        }
                                        if (v223.m256i_i32[4] < 0) {
                                            // goto LABEL_212;
                                        }
                                        v148 = GetPrimitiveArrayCritical(v221, 0);
                                        v223.m256i_i32[2] = *(v148 + v223.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v221, v148, 2);
                                        v223.m256i_i64[2] = 7;
                                        v223.m256i_i64[0] = (int)(v223.m256i_i16[4] << 8);
                                        v223.m256i_i64[1] = v221;
                                        if ((v223.m256i_i32[4] >= v221.length) || (v223.m256i_i32[4] < 0)) {
                                            // goto LABEL_212;
                                        }
                                        v150 = GetPrimitiveArrayCritical(v221, 0);
                                        v223.m256i_i32[2] = *(v150 + v223.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v221, v150, 2);
                                        v223.m256i_i64[0] = v223.m256i_u8[8];
                                        v223.m256i_i64[1] = 0xFFFFFFFF;
                                        *(v223.m256i_u64[1]) = *v223.m256i_i8;
                                        v223.m256i_i64[0] = v223.m256i_i64[2];
                                        v223.m256i_i32[2] = 8;
                                        v152 = new byte[8];
                                        v223.m256i_i64[1] = v152;
                                        if (v152 == 0) {
                                            // goto LABEL_4;
                                        }
                                        v223.m256i_i64[2] = v152;
                                        v223.m256i_i32[6] = 0;
                                        v224 = (int)(SHIBYTE(v223.m256i_u64[1]));
                                        if (v223.m256i_i32[6] >= v152.length) {
                                            // goto LABEL_212;
                                        }
                                        if (v223.m256i_i32[6] < 0) {
                                            // goto LABEL_212;
                                        }
                                        NativeSupport.setByteArrayRegion(v152, v223.m256i_u32[6], 1, v224);
                                        v223.m256i_i64[2] = v223.m256i_i64[1];
                                        v223.m256i_i32[6] = 1;
                                        v224 = (int)(SBYTE6(v223.m256i_u64[1]));
                                        v156 = v223.m256i_i64[1].length;
                                        if (v223.m256i_i32[6] >= v156) {
                                            // goto LABEL_212;
                                        }
                                        if (v223.m256i_i32[6] < 0) {
                                            // goto LABEL_212;
                                        }
                                        NativeSupport.setByteArrayRegion(v223.m256i_i64[1], v223.m256i_u32[6], 1, v224);
                                        v223.m256i_i64[2] = v223.m256i_i64[1];
                                        v223.m256i_i32[6] = 2;
                                        v224 = (int)(SBYTE5(v223.m256i_u64[1]));
                                        v158 = v223.m256i_i64[1].length;
                                        if (v223.m256i_i32[6] >= v158) {
                                            // goto LABEL_212;
                                        }
                                        if (v223.m256i_i32[6] < 0) {
                                            // goto LABEL_212;
                                        }
                                        NativeSupport.setByteArrayRegion(v223.m256i_i64[1], v223.m256i_u32[6], 1, v224);
                                        v223.m256i_i64[2] = v223.m256i_i64[1];
                                        v223.m256i_i32[6] = 3;
                                        v160 = (int)(v223.m256i_u64[1] >>> 32);
                                        v160 = SBYTE4(v223.m256i_u64[1]);
                                        v161 = v223.m256i_i64[1].length;
                                        if (v223.m256i_i32[6] >= v161) {
                                            // goto LABEL_212;
                                        }
                                        if (v223.m256i_i32[6] < 0) {
                                            // goto LABEL_212;
                                        }
                                        NativeSupport.setByteArrayRegion(v223.m256i_i64[1], v223.m256i_u32[6], 1, v160);
                                        v223.m256i_i64[2] = v223.m256i_i64[1];
                                        v223.m256i_i32[6] = 4;
                                        v163 = v223.m256i_u64[1] >> 24;
                                        v163 = SBYTE3(v223.m256i_u64[1]);
                                        v164 = v223.m256i_i64[1].length;
                                        if (v223.m256i_i32[6] >= v164) {
                                            // goto LABEL_212;
                                        }
                                        if (v223.m256i_i32[6] < 0) {
                                            // goto LABEL_212;
                                        }
                                        NativeSupport.setByteArrayRegion(v223.m256i_i64[1], v223.m256i_u32[6], 1, v163);
                                        v223.m256i_i64[2] = v223.m256i_i64[1];
                                        v223.m256i_i32[6] = 5;
                                        v166 = v223.m256i_u64[1] >> 16;
                                        v166 = SBYTE2(v223.m256i_u64[1]);
                                        v167 = v223.m256i_i64[1].length;
                                        if (v223.m256i_i32[6] >= v167) {
                                            // goto LABEL_212;
                                        }
                                        if (v223.m256i_i32[6] < 0) {
                                            // goto LABEL_212;
                                        }
                                        NativeSupport.setByteArrayRegion(v223.m256i_i64[1], v223.m256i_u32[6], 1, v166);
                                        v223.m256i_i64[2] = v223.m256i_i64[1];
                                        v223.m256i_i32[6] = 6;
                                        v169 = v223.m256i_u64[1] >> 8;
                                        v169 = SBYTE1(v223.m256i_u64[1]);
                                        v170 = v223.m256i_i64[1].length;
                                        if (v223.m256i_i32[6] >= v170) {
                                            // goto LABEL_212;
                                        }
                                        if (v223.m256i_i32[6] < 0) {
                                            // goto LABEL_212;
                                        }
                                        NativeSupport.setByteArrayRegion(v223.m256i_i64[1], v223.m256i_u32[6], 1, v169);
                                        v223.m256i_i64[2] = v223.m256i_i64[1];
                                        v223.m256i_i32[6] = 7;
                                        v224 = (int)(((int)(v223.m256i_u64[1] >>> 32)) >>> 32);
                                        v224 = (byte)v223.m256i_u64[1];
                                        v172 = v223.m256i_i64[1].length;
                                        if ((v223.m256i_i32[6] >= v172) || (v223.m256i_i32[6] < 0)) {
                                            // goto LABEL_212;
                                        }
                                        NativeSupport.setByteArrayRegion(v223.m256i_i64[1], v223.m256i_u32[6], 1, v224);
                                        v223.m256i_i64[1] = v221;
                                        v223.m256i_i64[2] = v223.m256i_i64[1];
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v223.m256i_i64[1] == 0) {
                                            // goto LABEL_224;
                                        }
                                        v223.m256i_i64[1] = v223.m256i_i64[1].doFinal(v223.m256i_u64[2]);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v223.m256i_i32[4] = 0;
                                        if (v223.m256i_i64[1] == 0) {
                                            // goto LABEL_224;
                                        }
                                        v176 = v223.m256i_i64[1].length;
                                        if (v223.m256i_i32[4] >= v176) {
                                            // goto LABEL_212;
                                        }
                                        if (v223.m256i_i32[4] < 0) {
                                            // goto LABEL_212;
                                        }
                                        v177 = GetPrimitiveArrayCritical(v223.m256i_i64[1], 0);
                                        v223.m256i_i32[2] = *(v177 + v223.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v223.m256i_i64[1], v177, 2);
                                        v223.m256i_i64[1] = ((long)v223.m256i_u32[2]) << 56;
                                        v223.m256i_i64[2] = v223.m256i_i64[1];
                                        v223.m256i_i32[6] = 1;
                                        v178 = v223.m256i_i64[1].length;
                                        if (v223.m256i_i32[6] >= v178) {
                                            // goto LABEL_212;
                                        }
                                        if (v223.m256i_i32[6] < 0) {
                                            // goto LABEL_212;
                                        }
                                        v179 = GetPrimitiveArrayCritical(v223.m256i_i64[1], 0);
                                        v223.m256i_i32[4] = *(v179 + v223.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v223.m256i_i64[1], v179, 2);
                                        v223.m256i_i64[3] = 2;
                                        v223.m256i_i64[1] = ((long)v223.m256i_u8[16]) << 48;
                                        v223.m256i_i64[2] = v223.m256i_i64[1];
                                        v180 = v223.m256i_i64[1].length;
                                        if (v223.m256i_i32[6] >= v180) {
                                            // goto LABEL_212;
                                        }
                                        if (v223.m256i_i32[6] < 0) {
                                            // goto LABEL_212;
                                        }
                                        v181 = GetPrimitiveArrayCritical(v223.m256i_i64[1], 0);
                                        v223.m256i_i32[4] = *(v181 + v223.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v223.m256i_i64[1], v181, 2);
                                        v223.m256i_i64[3] = 3;
                                        v223.m256i_i64[1] = ((long)v223.m256i_u8[16]) << 40;
                                        v223.m256i_i64[2] = v223.m256i_i64[1];
                                        v182 = v223.m256i_i64[1].length;
                                        if (v223.m256i_i32[6] >= v182) {
                                            // goto LABEL_212;
                                        }
                                        if (v223.m256i_i32[6] < 0) {
                                            // goto LABEL_212;
                                        }
                                        v183 = GetPrimitiveArrayCritical(v223.m256i_i64[1], 0);
                                        v223.m256i_i32[4] = *(v183 + v223.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v223.m256i_i64[1], v183, 2);
                                        v223.m256i_i64[3] = 4;
                                        v223.m256i_i64[1] = ((long)v223.m256i_u8[16]) << 32;
                                        v223.m256i_i64[2] = v223.m256i_i64[1];
                                        v184 = v223.m256i_i64[1].length;
                                        if (v223.m256i_i32[6] >= v184) {
                                            // goto LABEL_212;
                                        }
                                        if (v223.m256i_i32[6] < 0) {
                                            // goto LABEL_212;
                                        }
                                        v185 = GetPrimitiveArrayCritical(v223.m256i_i64[1], 0);
                                        v223.m256i_i32[4] = *(v185 + v223.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v223.m256i_i64[1], v185, 2);
                                        v223.m256i_i64[3] = 5;
                                        v223.m256i_i64[1] = (int)(v223.m256i_i32[4] << 24);
                                        v223.m256i_i64[2] = v223.m256i_i64[1];
                                        v186 = v223.m256i_i64[1].length;
                                        if (v223.m256i_i32[6] >= v186) {
                                            // goto LABEL_212;
                                        }
                                        if (v223.m256i_i32[6] < 0) {
                                            // goto LABEL_212;
                                        }
                                        v187 = GetPrimitiveArrayCritical(v223.m256i_i64[1], 0);
                                        v223.m256i_i32[4] = *(v187 + v223.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v223.m256i_i64[1], v187, 2);
                                        v223.m256i_i64[3] = 6;
                                        v223.m256i_i64[1] = v223.m256i_u8[16] << 16;
                                        v223.m256i_i64[2] = v223.m256i_i64[1];
                                        v188 = v223.m256i_i64[1].length;
                                        if (v223.m256i_i32[6] >= v188) {
                                            // goto LABEL_212;
                                        }
                                        if (v223.m256i_i32[6] < 0) {
                                            // goto LABEL_212;
                                        }
                                        v189 = GetPrimitiveArrayCritical(v223.m256i_i64[1], 0);
                                        v223.m256i_i32[4] = *(v189 + v223.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v223.m256i_i64[1], v189, 2);
                                        v223.m256i_i64[3] = 7;
                                        v223.m256i_i64[1] = (int)(v223.m256i_i16[8] << 8);
                                        v223.m256i_i64[2] = v223.m256i_i64[1];
                                        v190 = v223.m256i_i64[1].length;
                                        if ((v223.m256i_i32[6] >= v190) || (v223.m256i_i32[6] < 0)) {
                                            // goto LABEL_212;
                                        }
                                        v191 = GetPrimitiveArrayCritical(v223.m256i_i64[1], 0);
                                        v223.m256i_i32[4] = *(v191 + v223.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v223.m256i_i64[1], v191, 2);
                                        v223.m256i_i64[3] = 255;
                                        v223.m256i_i64[1] = v223.m256i_u8[16];
                                        *(v223.m256i_u64[1]) = *v223.m256i_i8;
                                        v223.m256i_i64[0] = v223.m256i_i64[2];
                                        v192 = v102 + 1;
                                        if ((v102 + 1) < 0x100) {
        }
                                        if (v117 == 0) {
                                            // goto LABEL_224;
                                        }
                                        if ((((int)v222) >= v117.length) || (((int)v222) < 0)) {
                                            // goto LABEL_212;
                                        }
                                        SetLongArrayRegion(v117, (int)v222, 1, v223.m256i_i64[0]);
                                        v221 = 8;
                                        v222 = v221;
                                        if (8 >= v221) {
                                            QX.b = v117;
                                            v213 = new ConcurrentHashMap();
                                            if (v213 != 0) {
                                                if (v213 == 0) {
                                                    // goto LABEL_224;
                                                }
                                                super.<init>();
                                                QX.c = v213;
                                            }
                                            // goto LABEL_4;
                                        }
                                        if (0 == 255) {
                                        } else {
                                            v202 = 0 + 1;
                                        }
                                        v222 = 8;
                                        v204 = 8 + 8;
                                        v223.m256i_i32[0] = 8 + 8;
                                        v124 = v239 + 1;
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
            // label LABEL_224:
            // label LABEL_225:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
