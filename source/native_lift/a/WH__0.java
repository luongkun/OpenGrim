package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/WH
public class WH {

    private static double[] A; // [D
    private static double B; // D
    private static int n; // I
    private static int H; // I
    private static double O; // D
    private static double[] b; // [D
    private static int l; // I
    private static int R; // I
    private static int m; // I
    private o_ T; // La/o_;
    private C0U g; // La/C0U;
    private Gd r; // La/Gd;
    private Nd F; // La/Nd;
    private int P; // I
    private int u; // I
    private boolean p; // Z
    private static long a; // J
    private static long[] c; // [J
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map e; // Ljava/util/Map;
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] h; // [Ljava/lang/String;

    // native EA: 0x46ef420ff120  (([Ljava/lang/Object;)I)
    // lift confidence: low
    private static int i(Object[] arg0) {
            byte v7;
            long v14;
            long v18;
            long v22;
            long v26;
            int v29;
            long v34;
            long v36;
            long v39;
            long v44;
            long v52;
            long v59;
            long v61;
            long v67;
            int v69;
            long v71;
            long v75;
            long v79;
            long v83;
            int v85;
            int v86;
            long v89;
            long v91;
            long v98;
            long v108;
            long v115;
            long v117;
            long v123;
            long v127;
            long v128;
            long v130;

        if (arg0 == 0) {
            // goto LABEL_76;
        }
        if (arg0.length <= 0) {
            // label LABEL_27:
            // goto LABEL_77;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_29:
            // goto LABEL_77;
        }
        if (arg0[0] == 0) {
            // goto LABEL_76;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(61181, v127))) == 0) {
            v34 = Object.lookup();
            return 0;
            v36 = new Class[3];
            v39 = env;
            NativeSupport.raw(a1, v36, 0, MethodHandles.Lookup.class);
            v36[1] = String.class;
            v36[2] = MethodType.class;
            v44 = MethodType.methodType();
            v130 = v34.findStatic();
            v52 = new Class[2];
            v52[0] = Integer.TYPE;
            v52[1] = Long.TYPE;
            v59 = MethodType.methodType();
            v61 = new Object[3];
            v61[0] = v34;
            v61[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v61[2] = v59;
            v127 = InternalUtil.invokeMethodHandle();
            v127 = InternalUtil.spreadOf();
            v67 = NewGlobalRef(v127);
            v127 = sub_46EF4360ED20(a1, 61181, v67);
        }
        v14 = new Object[2];
        v18 = Integer.valueOf();
        v14[0] = v18;
        v22 = Long.valueOf();
        v14[1] = v22;
        v26 = InternalUtil.invokeSpread();
        v29 = v26.intValue();
        if (arg0.length <= 1) {
            // goto LABEL_27;
        }
        if ((arg0[1] instanceof Integer) == 0) {
            // goto LABEL_29;
        }
        if (arg0[1] == 0) {
            // label LABEL_76:
            // label LABEL_77:
            return 0;
        }
        v69 = arg0[1].intValue();
        if (((int)(NativeSupport.raw(61183, v127))) == 0) {
            v89 = Object.lookup();
            return 0;
            v91 = new Class[3];
            v91[0] = MethodHandles.Lookup.class;
            v91[1] = String.class;
            v91[2] = MethodType.class;
            v98 = MethodType.methodType();
            v128 = v89.findStatic();
            v108 = new Class[2];
            v108[0] = Integer.TYPE;
            v108[1] = Long.TYPE;
            v115 = MethodType.methodType();
            v117 = new Object[3];
            v117[0] = v89;
            v117[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v117[2] = v115;
            v127 = InternalUtil.invokeMethodHandle();
            v127 = InternalUtil.spreadOf();
            v123 = NewGlobalRef(v127);
            v127 = sub_46EF4360ED20(a1, 61183, v123);
        }
        v71 = new Object[2];
        v75 = Integer.valueOf();
        v71[0] = v75;
        v79 = Long.valueOf();
        v71[1] = v79;
        v83 = InternalUtil.invokeSpread();
        v85 = v83.intValue();
        v86 = NativeSupport.raw(a1, v69, v85);
        NativeSupport.raw(a1, v29, v86);
    }

    public WH(o_ arg0, C0U arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef42100770  (()V)
    // lift confidence: high
    public void o() {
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

        if (((int)(NativeSupport.raw(61186, stack))) == 0) {
            v25 = Object.lookup();
            return;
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
            v52[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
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
        self.p = v22;
    }

    // native EA: 0x46ef421011f0  ((La/wX;La/TI;)La/Hj;)
    // lift confidence: low
    public Hj a(wX arg0, TI arg1) {
            long v16;
            long v18;
            long v23;
            long v24;
            long v28;
            long v34;
            long v38;
            long v42;
            long v46;
            long v49;
            long v55;
            long v60;
            long v68;
            long v70;
            long v72;
            long v74;
            long v76;
            long v83;
            long v99;
            long v101;
            long v107;
            long v109;
            long v111;
            long v117;
            long v126;
            long v134;
            long v136;
            long v142;
            long v146;
            long v149;
            long v152;
            long v153;
            long v162;
            long v164;
            long v165;
            long v168;
            long v172;
            long v174;
            long v180;
            long v181;
            long v186;
            long v188;
            long v191;
            long v193;
            long v199;
            long v202;
            long v205;
            long v216;
            long v218;
            long v220;
            long v225;
            long v227;
            long v229;
            long v234;
            long v236;
            long v239;
            long v240;
            long v244;
            long v248;
            long v257;
            long v262;
            long v268;
            long v277;
            long v281;
            long v283;
            long v284;
            long v287;
            long v291;
            long v293;
            long v299;
            long v300;
            long v305;
            long v307;
            long v310;
            long v312;
            long v318;
            long v319;
            long v321;
            long v327;
            long v328;
            long v332;
            long v333;
            long v337;
            long v339;
            long v340;
            long v343;
            long v347;
            long v349;
            long v355;
            long v356;
            long v361;
            long v363;
            long v366;
            long v368;
            long v374;
            long v375;
            long v377;
            long v383;
            long v384;
            long v388;
            long v390;
            long v392;
            long v393;
            long v397;
            long v399;
            long v400;
            long v403;
            long v407;
            long v409;
            long v415;
            long v416;
            long v421;
            long v423;
            long v426;
            long v428;
            long v434;
            long v435;
            long v437;
            long v443;
            long v444;
            long v448;
            long v450;
            long v452;
            long v456;
            long v458;
            long v459;
            long v462;
            long v466;
            long v468;
            long v474;
            long v475;
            long v480;
            long v482;
            long v485;
            long v487;
            long v493;
            long v494;
            long v496;
            long v502;
            long v503;
            long v507;
            long v509;
            long v510;
            long v514;
            long v516;
            long v523;
            long v528;
            long v537;
            long v539;
            long v545;
            long v547;
            long v552;
            long v553;
            long v557;
            long v558;
            long v560;
            long v562;
            long v568;
            long v569;
            long v573;
            long v575;
            long v578;
            long v583;
            long v586;
            long v588;
            long v590;
            long v592;
            long v598;
            long v599;
            long v601;
            long v602;
            long v603;
            long v604;
            long v606;

        v599 = Objects.requireNonNull(arg0);
        v599 = Objects.requireNonNull(arg1);
        v16 = WH.a ^ 0x636209446021;
        if (((int)(NativeSupport.raw(61187, v598))) == 0) {
            v74 = Object.lookup();
            return null;
            v601 = WH.a ^ 0x636209446021;
            v76 = new Class[3];
            v76[0] = MethodHandles.Lookup.class;
            v76[1] = String.class;
            v76[2] = MethodType.class;
            v83 = MethodType.methodType();
            v74.findStatic();
            v602 = new Class[2];
            v602[0] = Long.TYPE;
            v602[1] = Long.TYPE;
            v99 = MethodType.methodType();
            v101 = new Object[3];
            v101[0] = v74;
            v101[1] = "\u00cd";
            v101[2] = v99;
            v598 = InternalUtil.invokeMethodHandle();
            v598 = InternalUtil.spreadOf();
            v107 = NewGlobalRef(v598);
            v598 = sub_46EF4360ED20(a1, 61187, v107);
        }
        v18 = new Object[2];
        v23 = Long.valueOf();
        v18[0] = v23;
        v24 = Long.valueOf();
        v18[1] = v24;
        v28 = InternalUtil.invokeSpread();
        v599 = (int)(v28.booleanValue());
        v606 = System.nanoTime();
        v602 = v599;
        if (((int)(NativeSupport.raw(61188, v598))) == 0) {
            v109 = Object.lookup();
            return null;
            v111 = new Class[3];
            v111[0] = MethodHandles.Lookup.class;
            v111[1] = String.class;
            v111[2] = MethodType.class;
            v117 = MethodType.methodType();
            return null;
            v109.findStatic();
            v126 = new Class[2];
            v126[0] = Integer.TYPE;
            v126[1] = Long.TYPE;
            v134 = MethodType.methodType();
            v136 = new Object[3];
            v136[0] = v109;
            v136[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v136[2] = v134;
            v598 = InternalUtil.invokeMethodHandle();
            v598 = InternalUtil.spreadOf();
            v142 = NewGlobalRef(v598);
            v598 = sub_46EF4360ED20(a1, 61188, v142);
        }
        v34 = new Object[2];
        v38 = Integer.valueOf();
        v34[0] = v38;
        v42 = Long.valueOf();
        v34[1] = v42;
        v46 = InternalUtil.invokeSpread();
        if (self == 0) {
        }
        self.P = (int)(v46.intValue());
        v49 = WH.a ^ 0x63ECF84EA2A1;
        return null;
        v55 = Long.valueOf();
        v606[0] = /*value unresolved*/ null;
        if (arg1 == 0) {
            // goto LABEL_143;
        }
        arg1[0] = /*value unresolved*/ null;
        if (arg0 == 0) {
            // goto LABEL_143;
        }
        arg0[0] = /*value unresolved*/ null;
        v60 = Long.valueOf();
        // [invalid target] WH.a ^ 0x63ECF84EA2A1[0] = /*value unresolved*/ null;
        v599 = self.N(WH.a ^ 0x63ECF84EA2A1);
        if (((int)v602) != 0) {
            // goto LABEL_163;
        }
        if (Dn.class == 0) {
            // goto LABEL_155;
        }
        if (self.vr == 0) {
            // goto LABEL_155;
        }
        if (v599 == 0) {
            v152 = env;
            if (NullPointerException.class == 0) {
                v153 = NativeSupport.raw(a1);
                // label LABEL_168:
                v149 = env;
                if (Pl.class == 0) {
                    // goto LABEL_169;
                }
                if ((NativeSupport.raw(a1, v153, Pl.class)) == 0) {
                    if ((v153 instanceof Pl) == 0) {
                        // goto LABEL_591;
                    }
                    // label LABEL_398:
                    // goto LABEL_299;
                }
                if (((int)(NativeSupport.raw(61189, v598))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_395;
                    }
                    if (lookup == 0) {
                        // goto LABEL_395;
                    }
                    v162 = Object.lookup();
                    // goto LABEL_395;
                    v164 = env;
                    if (Class.class == 0) {
                        // goto LABEL_343;
                    }
                    v165 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v164 = env;
                    // label LABEL_343:
                    v277 = NativeSupport.raw(a1);
                    // goto LABEL_396;
                    NativeSupport.raw(a1, v165, 2, v168);
                    if (methodType == 0) {
                        // goto LABEL_395;
                    }
                    v172 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_395;
                    }
                    // goto LABEL_395;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_395;
                    }
                    v174 = env;
                    if (self.findStatic == 0) {
                        v277 = NativeSupport.raw(a1);
                        // label LABEL_396:
                        v392 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_590;
                        }
                        if ((NativeSupport.raw(a1, v277, Pl.class)) == 0) {
                            // goto LABEL_591;
                        }
                        // goto LABEL_398;
                    }
                    v583 = NativeSupport.raw(a1, aBxes);
                    v162.findStatic();
                    if (NativeSupport.hasException()) {
                        // label LABEL_395:
                        v277 = NativeSupport.exceptionOccurred();
                        // goto LABEL_396;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_489;
                    }
                    v180 = env;
                    if (Class.class == 0) {
                        // goto LABEL_202;
                    }
                    v181 = NativeSupport.raw(a1, 3, Class.class, 0, v583, v172, MethodHandles.Lookup.class, v598);
                    v180 = env;
                    if (Object.class == 0) {
                        // goto LABEL_202;
                    }
                    NativeSupport.raw(a1, v181, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_199;
                    }
                    v186 = env;
                    if (Long.TYPE == 0) {
                        v199 = NativeSupport.raw(a1);
                        // goto LABEL_297;
                    }
                    v188 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v181[1] = v188;
                    v181[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_199;
                    }
                    v191 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_199;
                    }
                    v180 = env;
                    if (Object.class == 0) {
                        // label LABEL_202:
                        v199 = NativeSupport.raw(a1);
                        // goto LABEL_297;
                    }
                    v193 = NativeSupport.raw(a1, 3, Object.class, 0, v181);
                    v193[0] = v162;
                    v193[1] = "\u00cd";
                    v193[2] = v191;
                    // label LABEL_199:
                    v199 = NativeSupport.exceptionOccurred();
                    // label LABEL_297:
                    if ((v199 instanceof Pl) == 0) {
                        // goto LABEL_555;
                    }
                    // label LABEL_299:
                    if (((int)(NativeSupport.raw(61190, v598))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_450;
                        }
                        if (lookup == 0) {
                            // goto LABEL_450;
                        }
                        v281 = Object.lookup();
                        // goto LABEL_450;
                        v283 = env;
                        if (Class.class == 0) {
                            // goto LABEL_392;
                        }
                        v284 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v283 = env;
                        // label LABEL_392:
                        v333 = NativeSupport.raw(a1);
                        // goto LABEL_451;
                        NativeSupport.raw(a1, v284, 2, v287);
                        if (methodType == 0) {
                            // goto LABEL_450;
                        }
                        v291 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_450;
                        }
                        // goto LABEL_450;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_450;
                        }
                        v293 = env;
                        if (self.findStatic == 0) {
                            v333 = NativeSupport.raw(a1);
                            // label LABEL_451:
                            v392 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_590;
                            }
                            if ((NativeSupport.raw(a1, v333, Pl.class)) == 0) {
                                // goto LABEL_591;
                            }
                            // label LABEL_453:
                            // goto LABEL_348;
                        }
                        v586 = NativeSupport.raw(a1, aBxes);
                        v281.findStatic();
                        if (NativeSupport.hasException()) {
                            // label LABEL_450:
                            v333 = NativeSupport.exceptionOccurred();
                            // goto LABEL_451;
                        }
                        if (Pl.class == 0) {
                            // goto LABEL_489;
                        }
                        v299 = env;
                        if (Class.class == 0) {
                            // goto LABEL_328;
                        }
                        v300 = NativeSupport.raw(a1, 3, Class.class, 0, v586, v291, MethodHandles.Lookup.class);
                        v299 = env;
                        if (Object.class == 0) {
                            // goto LABEL_328;
                        }
                        NativeSupport.raw(a1, v300, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_327;
                        }
                        v305 = env;
                        if (Long.TYPE == 0) {
                            v318 = NativeSupport.raw(a1);
                            // goto LABEL_346;
                        }
                        v307 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v300[1] = v307;
                        v300[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_327;
                        }
                        v310 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_327;
                        }
                        v299 = env;
                        if (Object.class == 0) {
                            // label LABEL_328:
                            v318 = NativeSupport.raw(a1);
                            // goto LABEL_346;
                        }
                        v312 = NativeSupport.raw(a1, 3, Object.class, 0, v300);
                        v312[0] = v281;
                        v312[1] = "\u00cd";
                        v312[2] = v310;
                        // label LABEL_327:
                        v318 = NativeSupport.exceptionOccurred();
                        // label LABEL_346:
                        if ((v318 instanceof Pl) == 0) {
                            // goto LABEL_555;
                        }
                        // label LABEL_348:
                        if (((int)(NativeSupport.raw(61194, v598))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_507;
                            }
                            if (lookup == 0) {
                                // goto LABEL_507;
                            }
                            v337 = Object.lookup();
                            // goto LABEL_507;
                            v339 = env;
                            if (Class.class == 0) {
                                // goto LABEL_447;
                            }
                            v340 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v339 = env;
                            // label LABEL_447:
                            v393 = NativeSupport.raw(a1);
                            // goto LABEL_575;
                            NativeSupport.raw(a1, v340, 2, v343);
                            if (methodType == 0) {
                                // goto LABEL_507;
                            }
                            v347 = Object.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_507;
                            }
                            // goto LABEL_507;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_507;
                            }
                            v349 = env;
                            if (self.findStatic == 0) {
                                v393 = NativeSupport.raw(a1);
                                // label LABEL_575:
                                v392 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_590;
                                }
                                if ((NativeSupport.raw(a1, v393, Pl.class)) == 0) {
                                    // goto LABEL_591;
                                }
                                // goto LABEL_577;
                            }
                            v588 = NativeSupport.raw(a1, aBxes);
                            v337.findStatic();
                            if (NativeSupport.hasException()) {
                                // label LABEL_507:
                                v393 = NativeSupport.exceptionOccurred();
                                // goto LABEL_575;
                            }
                            if (Pl.class == 0) {
                                // goto LABEL_489;
                            }
                            v355 = env;
                            if (Class.class == 0) {
                                // goto LABEL_377;
                            }
                            v356 = NativeSupport.raw(a1, 3, Class.class, 0, v588, v347, MethodHandles.Lookup.class);
                            v355 = env;
                            if (Object.class == 0) {
                                // goto LABEL_377;
                            }
                            NativeSupport.raw(a1, v356, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_376;
                            }
                            v361 = env;
                            if (Long.TYPE == 0) {
                                v374 = NativeSupport.raw(a1);
                                // goto LABEL_401;
                            }
                            v363 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v356[1] = v363;
                            v356[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_376;
                            }
                            v366 = Object.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_376;
                            }
                            v355 = env;
                            if (Object.class == 0) {
                                // label LABEL_377:
                                v374 = NativeSupport.raw(a1);
                                // goto LABEL_401;
                            }
                            v368 = NativeSupport.raw(a1, 3, Object.class, 0, v356);
                            v368[0] = v337;
                            v368[1] = "\u00cd";
                            v368[2] = v366;
                            // label LABEL_376:
                            v374 = NativeSupport.exceptionOccurred();
                            // label LABEL_401:
                            if ((v374 instanceof Pl) == 0) {
                                // goto LABEL_555;
                            }
                            // goto LABEL_403;
                            v435 = NewGlobalRef(v598);
                            v598 = sub_46EF4360ED20(a1, 61194, v435);
                        }
                        v339 = env;
                        v437 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v437[0] = v374;
                        v443 = Long.valueOf();
                        v437[1] = v443;
                        v444 = Long.valueOf();
                        v437[2] = v444;
                        v448 = InternalUtil.invokeSpread();
                        if (v448 != 0) {
                            Throw();
                        } else {
                            v509 = env;
                            if (NullPointerException.class == 0) {
                                v393 = NativeSupport.raw(a1);
                                // goto LABEL_575;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_507;
                        // goto LABEL_447;
                        v375 = NewGlobalRef(v598);
                        v598 = sub_46EF4360ED20(a1, 61190, v375);
                    }
                    v283 = env;
                    v377 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v377[0] = v448;
                    v383 = Long.valueOf();
                    v377[1] = v383;
                    v384 = Long.valueOf();
                    v377[2] = v384;
                    v388 = InternalUtil.invokeSpread();
                    if (v388 != 0) {
                        Throw();
                    } else {
                        v450 = env;
                        if (NullPointerException.class == 0) {
                            v333 = NativeSupport.raw(a1);
                            // goto LABEL_451;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_450;
                    // goto LABEL_392;
                    v319 = NewGlobalRef(v598);
                    v598 = sub_46EF4360ED20(a1, 61189, v319);
                }
                v164 = env;
                v321 = NativeSupport.raw(a1, 3, Object.class, 0);
                v321[0] = v388;
                v327 = Long.valueOf();
                v321[1] = v327;
                v328 = Long.valueOf();
                v321[2] = v328;
                v332 = InternalUtil.invokeSpread();
                if (v332 != 0) {
                    Throw();
                } else {
                    v390 = env;
                    if (NullPointerException.class == 0) {
                        v277 = NativeSupport.raw(a1);
                        // goto LABEL_396;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_395;
                // goto LABEL_343;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_155:
            v153 = NativeSupport.exceptionOccurred();
            // goto LABEL_168;
        }
        v599 = (int)(v332.vr());
        if (NativeSupport.hasException()) {
            // goto LABEL_155;
        }
        if (((int)v599) == 0) {
            // label LABEL_162:
            // label LABEL_163:
            if (v599 == 0) {
                // goto LABEL_553;
            }
            v599 = v599.Rj();
            // label LABEL_294:
            return null;
        }
        if (Dn.class == 0) {
            // goto LABEL_147;
        }
        if (self.Rj == 0) {
            // goto LABEL_147;
        }
        if (v599 == 0) {
            // goto LABEL_145;
        }
        v599 = v599.Rj();
        if (NativeSupport.hasException()) {
            // goto LABEL_147;
        }
        if (Hj.class == 0) {
            // goto LABEL_147;
        }
        if (self.sI == 0) {
            // goto LABEL_147;
        }
        if (v599 == 0) {
            // label LABEL_145:
            v68 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_147;
            // label LABEL_148:
            v146 = NativeSupport.raw(a1);
            // label LABEL_149:
            v149 = env;
            if (Pl.class == 0) {
                // goto LABEL_169;
            }
            if ((NativeSupport.raw(a1, v146, Pl.class)) == 0) {
                if ((v146 instanceof Pl) == 0) {
                    // goto LABEL_591;
                }
                // label LABEL_577:
                // label LABEL_403:
                if (((int)(NativeSupport.raw(61195, v598))) != 0) {
                    // goto LABEL_492;
                }
                if (Object.class == 0) {
                    // goto LABEL_573;
                }
                if (lookup == 0) {
                    // goto LABEL_573;
                }
                v397 = Object.lookup();
                // goto LABEL_573;
                v399 = env;
                if (Class.class == 0) {
                    // goto LABEL_570;
                }
                v400 = NativeSupport.raw(a1, 3, Class.class, 0);
                v399 = env;
                // label LABEL_570:
                v452 = NativeSupport.raw(a1);
                // goto LABEL_583;
                NativeSupport.raw(a1, v400, 2, v403);
                if (methodType == 0) {
                    // goto LABEL_573;
                }
                v407 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_573;
                }
                // goto LABEL_573;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_573;
                }
                v409 = env;
                if (self.findStatic == 0) {
                    v452 = NativeSupport.raw(a1);
                    // label LABEL_583:
                    v392 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_590;
                    }
                    if ((NativeSupport.raw(a1, v452, Pl.class)) == 0) {
                        // goto LABEL_591;
                    }
                    // goto LABEL_585;
                }
                v590 = NativeSupport.raw(a1, aBxes);
                v397.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_573:
                    v452 = NativeSupport.exceptionOccurred();
                    // goto LABEL_583;
                }
                v415 = env;
                v416 = NativeSupport.raw(a1, 3, Class.class, 0, v590, v407, MethodHandles.Lookup.class);
                v415 = env;
                NativeSupport.raw(a1, v416, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_431;
                }
                v421 = env;
                if (Long.TYPE == 0) {
                    v434 = NativeSupport.raw(a1);
                    // goto LABEL_457;
                }
                v423 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v416[1] = v423;
                v416[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_431;
                }
                v426 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_431;
                }
                v415 = env;
                v428 = NativeSupport.raw(a1, 3, Object.class, 0, v416);
                v428[0] = v397;
                v428[1] = "\u00cd";
                v428[2] = v426;
                // label LABEL_431:
                v434 = NativeSupport.exceptionOccurred();
                // label LABEL_457:
                if ((v434 instanceof Pl) == 0) {
                    // goto LABEL_555;
                }
                // label LABEL_459:
                if (((int)(NativeSupport.raw(61196, v598))) != 0) {
                    // goto LABEL_557;
                }
                if (Object.class == 0) {
                    // goto LABEL_581;
                }
                if (lookup == 0) {
                    // goto LABEL_581;
                }
                v456 = Object.lookup();
                // goto LABEL_581;
                v458 = env;
                if (Class.class == 0) {
                    // goto LABEL_578;
                }
                v459 = NativeSupport.raw(a1, 3, Class.class, 0);
                v458 = env;
                // label LABEL_578:
                v510 = NativeSupport.raw(a1);
                // goto LABEL_587;
                NativeSupport.raw(a1, v459, 2, v462);
                if (methodType == 0) {
                    // goto LABEL_581;
                }
                v466 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_581;
                }
                // goto LABEL_581;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_581;
                }
                v468 = env;
                if (self.findStatic == 0) {
                    v510 = NativeSupport.raw(a1);
                    // goto LABEL_587;
                }
                v592 = NativeSupport.raw(a1, aBxes);
                v456.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_581;
                }
                v474 = env;
                v475 = NativeSupport.raw(a1, 3, Class.class, 0, v592, v466, MethodHandles.Lookup.class);
                v474 = env;
                NativeSupport.raw(a1, v475, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_487:
                    v493 = NativeSupport.exceptionOccurred();
                    // goto LABEL_511;
                }
                v480 = env;
                if (Long.TYPE == 0) {
                    v493 = NativeSupport.raw(a1);
                    // label LABEL_511:
                    if ((v493 instanceof Pl) != 0) {
                        // label LABEL_513:
                        if (((int)(NativeSupport.raw(61199, v598))) == 0) {
                            v514 = Object.lookup();
                            return null;
                            v516 = new Class[3];
                            v516[0] = MethodHandles.Lookup.class;
                            v516[1] = String.class;
                            v516[2] = MethodType.class;
                            v523 = MethodType.methodType();
                            return null;
                            v514.findStatic();
                            return null;
                            v528 = new Class[3];
                            v528[0] = Object.class;
                            v528[1] = Long.TYPE;
                            v528[2] = Long.TYPE;
                            v537 = MethodType.methodType();
                            v539 = new Object[3];
                            v539[0] = v514;
                            v539[1] = "\u00cd";
                            v539[2] = v537;
                            v598 = InternalUtil.invokeMethodHandle();
                            v598 = InternalUtil.spreadOf();
                            v545 = NewGlobalRef(v598);
                            v598 = sub_46EF4360ED20(a1, 61199, v545);
                        }
                        v547 = new Object[3];
                        v547[0] = v493;
                        v552 = Long.valueOf();
                        v547[1] = v552;
                        v553 = Long.valueOf();
                        v547[2] = v553;
                        v557 = InternalUtil.invokeSpread();
                        if (v557 != 0) {
                            v558 = env;
                            // label LABEL_592:
                            NativeSupport.raw(a1);
                            return null;
                        }
                        // goto LABEL_553;
                        return null;
                    }
                    // label LABEL_555:
                    v558 = env;
                    // goto LABEL_592;
                }
                v482 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v475[1] = v482;
                v475[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_487;
                }
                v485 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_487;
                }
                v474 = env;
                v487 = NativeSupport.raw(a1, 3, Object.class, 0, v475);
                v487[0] = v456;
                v487[1] = "\u00cd";
                v487[2] = v485;
                if (InternalUtil.class == 0) {
                    // goto LABEL_487;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_487;
                }
                v598 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_487;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_487;
                }
                v598 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_487;
                }
                v560 = NewGlobalRef(v598);
                v598 = sub_46EF4360ED20(a1, 61196, v560);
                // label LABEL_557:
                v458 = env;
                v562 = NativeSupport.raw(a1, 3, Object.class, 0);
                v562[0] = v557;
                v568 = Long.valueOf();
                v562[1] = v568;
                v569 = Long.valueOf();
                v562[2] = v569;
                v573 = InternalUtil.invokeSpread();
                if (v573 != 0) {
                    Throw();
                } else {
                    v578 = env;
                    if (NullPointerException.class == 0) {
                        v510 = NativeSupport.raw(a1);
                        // label LABEL_587:
                        v392 = env;
                        if ((NativeSupport.raw(a1, v510, Pl.class)) != 0) {
                            // label LABEL_589:
                            // goto LABEL_513;
                        }
                        // label LABEL_591:
                        v558 = env;
                        // goto LABEL_592;
                        // label LABEL_590:
                        NativeSupport.raw(a1);
                        // goto LABEL_591;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // label LABEL_581:
                v510 = NativeSupport.exceptionOccurred();
                // goto LABEL_587;
                // goto LABEL_578;
                v493 = NativeSupport.raw(a1);
                // goto LABEL_511;
                // goto LABEL_489;
                v494 = NewGlobalRef(v598);
                v598 = sub_46EF4360ED20(a1, 61195, v494);
                // label LABEL_492:
                v399 = env;
                v496 = NativeSupport.raw(a1, 3, Object.class, 0);
                v496[0] = v510;
                v502 = Long.valueOf();
                v496[1] = v502;
                v503 = Long.valueOf();
                v496[2] = v503;
                v507 = InternalUtil.invokeSpread();
                if (v507 != 0) {
                    Throw();
                } else {
                    v575 = env;
                    if (NullPointerException.class == 0) {
                        v452 = NativeSupport.raw(a1);
                        // goto LABEL_583;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_573;
                // goto LABEL_570;
                v434 = NativeSupport.raw(a1);
                // goto LABEL_457;
                // label LABEL_489:
                NativeSupport.exceptionOccurred();
                // goto LABEL_490;
            }
            // goto LABEL_453;
        }
        v599 = v507.sI();
        if (NativeSupport.hasException()) {
            // goto LABEL_147;
        }
        if (JZ.class == 0) {
            // goto LABEL_147;
        }
        if (JZ.class == 0) {
            // goto LABEL_147;
        }
        v68 = env;
        if (JZ.L == 0) {
            // goto LABEL_148;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_147:
            v146 = NativeSupport.exceptionOccurred();
            // goto LABEL_149;
        }
        if (v599 != NativeSupport.raw(a1, JZ.class, JZ.L)) {
            // goto LABEL_162;
        }
        if (self == 0) {
            v70 = env;
            if (NullPointerException.class == 0) {
                v72 = NativeSupport.raw(a1);
                // label LABEL_157:
                v149 = env;
                if ((NativeSupport.raw(a1, v72, Pl.class)) == 0) {
                    if ((v72 instanceof Pl) == 0) {
                        // goto LABEL_591;
                    }
                    // goto LABEL_589;
                }
                // label LABEL_585:
                // goto LABEL_459;
                // label LABEL_169:
                NativeSupport.raw(a1);
                // label LABEL_490:
                // goto LABEL_591;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_83;
            }
        }
        // label LABEL_83:
        v72 = NativeSupport.exceptionOccurred();
        // goto LABEL_157;
        if (((int)v72) != 0) {
            // goto LABEL_162;
        }
        if (((int)(NativeSupport.raw(61201, v598))) == 0) {
            v603 = Object.lookup();
            v202 = new Class[3];
            v205 = env;
            NativeSupport.raw(a1, v202, 0, MethodHandles.Lookup.class);
            v202[1] = String.class;
            v202[2] = MethodType.class;
            v602 = MethodType.methodType();
            v603 = v603.findStatic();
            v216 = env;
            v604 = NativeSupport.raw(a1, Integer.class);
            v218 = new Class[2];
            v220 = env;
            NativeSupport.raw(a1, v218, 0, Integer.TYPE);
            v225 = env;
            NativeSupport.raw(a1, v218, 1, Long.TYPE);
            v227 = MethodType.methodType();
            v229 = new Object[3];
            v229[0] = v603;
            v229[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v229[2] = v227;
            v598 = InternalUtil.invokeMethodHandle();
            v598 = InternalUtil.spreadOf();
            v234 = NewGlobalRef(v598);
            v598 = sub_46EF4360ED20(a1, 61201, v234);
        }
        v236 = new Object[2];
        v239 = Integer.valueOf();
        v240 = env;
        NativeSupport.raw(a1, v236, 0, v239);
        v244 = Long.valueOf();
        v236[1] = v244;
        v248 = InternalUtil.invokeSpread();
        self.P = (int)(v248.intValue());
        v257 = Long.valueOf(v606);
        v606[0] = /*value unresolved*/ null;
        if (arg1 == 0) {
            // goto LABEL_553;
        }
        arg1[0] = /*value unresolved*/ null;
        if (arg0 == 0) {
            // goto LABEL_553;
        }
        arg0[0] = /*value unresolved*/ null;
        v262 = Long.valueOf();
        v49[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_553;
        }
        v599 = self.N(v49);
        if (v599 == 0) {
            // goto LABEL_553;
        }
        v599 = v599.Rj();
        v268 = new Hj();
        if (v268 == 0) {
            return null;
        }
        if (v599 == 0) {
            // goto LABEL_553;
        }
        if (v599 == 0) {
            // goto LABEL_553;
        }
        if (v599 == 0) {
            // goto LABEL_553;
        }
        if ((v599.Rj()) == 0) {
            // goto LABEL_553;
        }
        if (v599 == 0) {
            // label LABEL_553:
            // label LABEL_144:
            return null;
        }
        if (v599 == 0) {
            // goto LABEL_553;
        }
        if (v268 == 0) {
            // goto LABEL_553;
        }
        super.<init>(v599.sI(), v599.O6(), (int)(v599.rj()), v599.lV());
        // goto LABEL_294;
    }

    // native EA: 0x46ef42108140  (([Ljava/lang/Object;)La/Dn;)
    // lift confidence: low
    private Dn N(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x4, CallNonvirtualVoidMethodA x4, CallObjectMethodA x2, CallStaticIntMethodA x1, CallStaticObjectMethodA x9, ExceptionCheck x227, ExceptionClear x35, ExceptionOccurred x80, GetArrayLength x6, GetBooleanField x6, GetIntField x1, GetObjectArrayElement x4, GetObjectField x4, GetPrimitiveArrayCritical x1, GetStaticLongField x1, GetStaticObjectField x41, IsInstanceOf x36, NewGlobalRef x17, 
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef421153d0  (([Ljava/lang/Object;)La/JZ;)
    // lift confidence: low
    private JZ N(Object[] arg0) {
            byte v12;
            byte v16;
            byte v18;
            byte v21;
            long v23;
            byte v26;
            long v31;
            long v37;
            long v38;
            long v39;
            long v43;
            byte v45;
            long v47;
            byte v48;
            long v52;
            long v53;
            long v56;
            long v58;
            long v62;
            long v65;
            long v76;
            long v81;
            long v83;
            long v85;
            long v90;
            long v92;
            long v95;
            long v96;
            long v102;
            long v103;
            long v107;
            long v109;
            long v110;
            long v112;
            long v116;
            long v118;
            long v121;
            long v125;
            long v127;
            long v132;
            long v133;
            long v138;
            long v140;
            long v144;
            long v145;
            long v157;
            long v158;
            long v163;
            long v165;
            long v172;
            long v177;
            long v180;
            long v189;
            long v191;
            long v197;
            long v201;
            long v202;
            long v205;
            long v210;
            long v211;
            long v218;
            long v219;
            long v262;
            long v264;
            long v271;
            long v276;
            long v279;
            long v288;
            long v290;
            long v296;
            long v298;
            long v300;
            long v307;
            long v312;
            long v321;
            long v323;
            long v329;
            long v332;
            long v338;
            long v341;
            long v352;
            long v353;
            long v354;

        if (arg0 == 0) {
            // goto LABEL_148;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_149;
        }
        v12 = arg0[1] instanceof Boolean;
        if (v12 == 0) {
            // goto LABEL_56;
        }
        if (arg0[1] == 0) {
            // goto LABEL_148;
        }
        v16 = arg0[1].booleanValue();
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        if ((arg0[2] instanceof Boolean) == 0) {
            // goto LABEL_57;
        }
        if (arg0[2] == 0) {
            // goto LABEL_148;
        }
        v18 = arg0[2].booleanValue();
        if (arg0.length <= 3) {
            // goto LABEL_3;
        }
        v21 = arg0[3] instanceof Long;
        if (v21 == 0) {
            // goto LABEL_56;
        }
        if (arg0[3] == 0) {
            // label LABEL_148:
            // label LABEL_149:
            // goto LABEL_150;
        }
        v23 = arg0[3].longValue();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v26 = arg0[0] instanceof kj;
        if (v26 == 0) {
            // label LABEL_56:
            // label LABEL_57:
            // goto LABEL_149;
        }
        if (((int)(NativeSupport.raw(61207, v352))) == 0) {
            v353 = Object.lookup();
            v62 = new Class[3];
            v65 = env;
            NativeSupport.raw(a1, v62, 0, MethodHandles.Lookup.class);
            v62[1] = String.class;
            v62[2] = MethodType.class;
            v354 = MethodType.methodType();
            v353.findStatic();
            v76 = new Class[2];
            v76[0] = Long.TYPE;
            v81 = env;
            NativeSupport.raw(a1, v76, 1, Long.TYPE);
            v83 = MethodType.methodType();
            v85 = new Object[3];
            v85[0] = v353;
            v85[1] = "\u00cd";
            v85[2] = v83;
            v352 = InternalUtil.invokeMethodHandle();
            v352 = InternalUtil.spreadOf();
            v90 = NewGlobalRef(v352);
            v352 = sub_46EF4360ED20(a1, 61207, v90);
        }
        v31 = new Object[2];
        v37 = Long.valueOf();
        v38 = env;
        NativeSupport.raw(a1, v31, 0, v37);
        v39 = Long.valueOf();
        v31[1] = v39;
        v43 = InternalUtil.invokeSpread();
        v45 = v43.booleanValue();
        if (self == 0) {
            v47 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_89;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_88;
            }
        }
        if (WH.class == 0) {
            // label LABEL_88:
            v92 = NativeSupport.exceptionOccurred();
            // goto LABEL_90;
        }
        v47 = env;
        v48 = NativeSupport.raw(a1, self, self.p);
        if (v45 != 0) {
            if (v48 != 0) {
                // label LABEL_45:
                v52 = env;
                NativeSupport.raw(a1, JZ.class, JZ.L);
                return null;
                v53 = NativeSupport.exceptionOccurred();
                // goto LABEL_50;
            }
            // label LABEL_181:
            if (arg0[0] != 0) {
                v201 = env;
                if (JZ.m == 0) {
                    v202 = NativeSupport.raw(a1);
                    // goto LABEL_187;
                }
                NativeSupport.raw(a1, JZ.class, JZ.m);
                return null;
                v202 = NativeSupport.exceptionOccurred();
                // label LABEL_187:
                v56 = env;
                if (Pl.class == 0) {
                    // goto LABEL_214;
                }
                if ((NativeSupport.raw(a1, v202, Pl.class)) == 0) {
                    // goto LABEL_215;
                }
                if (((int)(NativeSupport.raw(61215, v352))) == 0) {
                    v262 = Object.lookup();
                    return null;
                    v264 = new Class[3];
                    v264[0] = MethodHandles.Lookup.class;
                    v264[1] = String.class;
                    v264[2] = MethodType.class;
                    v271 = MethodType.methodType();
                    return null;
                    v353 = v262.findStatic();
                    return null;
                    v276 = new Class[3];
                    v279 = env;
                    NativeSupport.raw(a1, v276, 0, Object.class);
                    v276[1] = Long.TYPE;
                    v276[2] = Long.TYPE;
                    v288 = MethodType.methodType();
                    v290 = new Object[3];
                    v290[0] = v262;
                    v290[1] = "\u00cd";
                    v290[2] = v288;
                    v352 = InternalUtil.invokeMethodHandle();
                    v352 = InternalUtil.spreadOf();
                    v296 = NewGlobalRef(v352);
                    v352 = sub_46EF4360ED20(a1, 61215, v296);
                }
                v205 = new Object[3];
                v205[0] = v202;
                // goto LABEL_204;
            }
            if (v18 == 0) {
                return null;
            }
            v210 = env;
            if (JZ.W == 0) {
                v211 = NativeSupport.raw(a1);
                // goto LABEL_199;
            }
            NativeSupport.raw(a1, JZ.class, JZ.W);
            return null;
            v211 = NativeSupport.exceptionOccurred();
            // label LABEL_199:
            v56 = env;
            if (Pl.class == 0) {
                // goto LABEL_214;
            }
            if ((NativeSupport.raw(a1, v211, Pl.class)) == 0) {
                // goto LABEL_215;
            }
            if (((int)(NativeSupport.raw(61216, v352))) == 0) {
                v298 = Object.lookup();
                return null;
                v300 = new Class[3];
                v300[0] = MethodHandles.Lookup.class;
                v300[1] = String.class;
                v300[2] = MethodType.class;
                v307 = MethodType.methodType();
                return null;
                v353 = v298.findStatic();
                v312 = new Class[3];
                v312[0] = Object.class;
                v312[1] = Long.TYPE;
                v312[2] = Long.TYPE;
                v321 = MethodType.methodType();
                v323 = new Object[3];
                v323[0] = v298;
                v323[1] = "\u00cd";
                v323[2] = v321;
                v352 = InternalUtil.invokeMethodHandle();
                v352 = InternalUtil.spreadOf();
                v329 = NewGlobalRef(v352);
                v352 = sub_46EF4360ED20(a1, 61216, v329);
            }
            v205 = new Object[3];
            v205[0] = v211;
            // label LABEL_204:
            v218 = Long.valueOf();
            v205[1] = v218;
            v219 = Long.valueOf();
            v205[2] = v219;
            v157 = InternalUtil.invokeSpread();
            if (v157 == 0) {
                // label LABEL_150:
                return null;
                return null;
            }
            // label LABEL_147:
            v158 = env;
            // label LABEL_216:
            NativeSupport.raw(a1, v157);
            return null;
        }
        if (v48 == 0) {
            if (v16 != 0) {
                // goto LABEL_45;
            }
            // goto LABEL_181;
        }
        if (JZ.class == 0) {
            // goto LABEL_107;
        }
        if (JZ.class == 0) {
            // goto LABEL_107;
        }
        v116 = env;
        NativeSupport.raw(a1, JZ.class, JZ.o);
        return null;
        // goto LABEL_107;
        // label LABEL_316:
        v110 = NativeSupport.raw(a1);
        // goto LABEL_134;
        // goto LABEL_88;
        // label LABEL_89:
        v92 = NativeSupport.raw(a1);
        // label LABEL_90:
        v56 = env;
        if (Pl.class == 0) {
            // goto LABEL_214;
        }
        if ((NativeSupport.raw(a1, v92, Pl.class)) == 0) {
            // goto LABEL_215;
        }
        if (((int)(NativeSupport.raw(61209, v352))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_107;
            }
            if (lookup == 0) {
                // goto LABEL_107;
            }
            v112 = Object.lookup();
            // goto LABEL_107;
            v95 = env;
            if (Class.class == 0) {
                // goto LABEL_133;
            }
            v118 = NativeSupport.raw(a1, 3, Class.class, 0);
            v95 = env;
            // label LABEL_133:
            v110 = NativeSupport.raw(a1);
            // goto LABEL_134;
            NativeSupport.raw(a1, v118, 2, v121);
            if (methodType == 0) {
                // goto LABEL_107;
            }
            v125 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_107;
            }
            // goto LABEL_107;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_107;
            }
            v127 = env;
            if (self.findStatic == 0) {
                v110 = NativeSupport.raw(a1);
                // goto LABEL_134;
            }
            v341 = NativeSupport.raw(a1, aBxes);
            v112.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_107;
            }
            if (Pl.class == 0) {
                v157 = NativeSupport.exceptionOccurred();
                // goto LABEL_147;
            }
            v132 = env;
            v133 = NativeSupport.raw(a1, 3, Class.class, 0, v341, v125);
            v132 = env;
            NativeSupport.raw(a1, v133, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_132:
                v145 = NativeSupport.exceptionOccurred();
                // goto LABEL_327;
            }
            v138 = env;
            if (Long.TYPE == 0) {
                v145 = NativeSupport.raw(a1);
                // goto LABEL_327;
            }
            v140 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v133[1] = v140;
            v133[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_132;
            }
            v144 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_132;
            }
            v132 = env;
            v332 = NativeSupport.raw(a1, 3, Object.class, 0, v133);
            v332[0] = v112;
            v332[1] = "\u00cd";
            v332[2] = v144;
            v352 = InternalUtil.invokeMethodHandle();
            v352 = InternalUtil.spreadOf();
            v338 = NewGlobalRef(v352);
            v352 = sub_46EF4360ED20(a1, 61209, v338);
            // goto LABEL_93;
            // goto LABEL_132;
            v145 = NativeSupport.raw(a1);
            // label LABEL_327:
            if ((v145 instanceof Pl) == 0) {
                // goto LABEL_215;
            }
            // goto LABEL_136;
        }
        // label LABEL_93:
        v95 = env;
        if (Object.class == 0) {
            // goto LABEL_133;
        }
        v96 = NativeSupport.raw(a1, 3, Object.class, 0);
        v96[0] = v145;
        if (Long.class == 0) {
            // goto LABEL_107;
        }
        if (Long.class == 0) {
            // goto LABEL_107;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_107;
        }
        v102 = Long.valueOf();
        v96[1] = v102;
        if (NativeSupport.hasException()) {
            // goto LABEL_107;
        }
        v103 = Long.valueOf();
        v96[2] = v103;
        if (NativeSupport.hasException()) {
            // goto LABEL_107;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_107;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_107;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_107;
        }
        v107 = InternalUtil.invokeSpread();
        v109 = env;
        if ((NativeSupport.raw(a1)) == 0) {
            if (v107 != 0) {
                Throw(v107);
            } else {
                v116 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_316;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_107:
        v110 = NativeSupport.exceptionOccurred();
        // goto LABEL_134;
        v110 = NativeSupport.raw(a1);
        // label LABEL_134:
        v56 = env;
        if (Pl.class == 0) {
            // goto LABEL_214;
        }
        if ((NativeSupport.raw(a1, v110, Pl.class)) == 0) {
            // goto LABEL_215;
        }
        // label LABEL_136:
        if (((int)(NativeSupport.raw(61211, v352))) == 0) {
            v163 = Object.lookup();
            return null;
            v165 = new Class[3];
            v165[0] = MethodHandles.Lookup.class;
            v165[1] = String.class;
            v165[2] = MethodType.class;
            v172 = MethodType.methodType();
            return null;
            v163.findStatic();
            return null;
            v177 = new Class[3];
            v180 = env;
            NativeSupport.raw(a1, v177, 0, Object.class);
            v177[1] = Long.TYPE;
            v177[2] = Long.TYPE;
            v189 = MethodType.methodType();
            v191 = new Object[3];
            v191[0] = v163;
            v191[1] = "\u00cd";
            v191[2] = v189;
            v352 = InternalUtil.invokeMethodHandle();
            v352 = InternalUtil.spreadOf();
            v197 = NewGlobalRef(v352);
            v352 = sub_46EF4360ED20(a1, 61211, v197);
        }
        v58 = new Object[3];
        v58[0] = v110;
        // goto LABEL_139;
    }

    // native EA: 0x46ef42119050  (([Ljava/lang/Object;)La/Tq;)
    // lift confidence: low
    private Tq u(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x3, CallBooleanMethodA x3, CallDoubleMethodA x2, CallIntMethodA x1, CallNonvirtualVoidMethodA x3, CallObjectMethodA x2, CallStaticIntMethodA x2, CallStaticObjectMethodA x24, CallStaticVoidMethodA x2, CallVoidMethodA x4, ExceptionCheck x563, ExceptionClear x62, ExceptionOccurred x161, GetArrayLength x9, GetBooleanField x1, GetIntField x1, GetObjectArrayElement x7, GetObjectField x1, Get
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef4213e380  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void g(Object[] arg0) {
            byte v11;
            int v17;
            long v21;
            long v27;
            long v33;
            long v34;
            long v38;
            byte v42;
            long v46;
            long v50;
            long v55;
            long v56;
            long v60;
            int v62;
            long v65;
            long v67;
            int v68;
            long v69;
            long v73;
            long v76;
            long v87;
            long v92;
            long v94;
            long v96;
            long v101;
            long v104;
            long v110;
            long v121;
            long v131;
            long v133;
            long v139;
            long v140;
            long v142;
            byte v144;
            long v146;
            int v156;
            int v159;
            int v160;
            int v166;
            long v168;
            long v170;
            long v177;
            long v185;
            long v198;
            long v200;
            long v206;
            long v208;
            long v212;
            long v217;
            long v218;
            long v222;
            long v224;
            long v229;
            long v231;
            long v238;
            long v246;
            long v256;
            long v258;
            long v264;
            long v266;
            long v271;
            long v273;
            long v274;
            long v277;
            int v279;
            long v281;
            long v283;
            long v290;
            long v298;
            long v308;
            long v310;
            long v314;
            long v316;
            long v321;
            long v323;
            long v324;
            long v327;
            int v329;
            long v331;
            long v333;
            long v340;
            long v348;
            long v358;
            long v360;
            long v364;
            long v366;
            long v371;
            long v373;
            long v374;
            long v377;
            int v379;
            long v381;
            long v383;
            long v390;
            long v398;
            long v415;
            long v417;
            long v421;
            long v423;
            long v428;
            long v430;
            long v431;
            long v436;
            long v437;
            long v441;
            long v443;
            long v450;
            long v459;
            long v469;
            long v471;
            long v475;
            long v477;
            long v481;
            long v486;
            long v487;
            long v491;
            int v493;
            long v496;
            long v498;
            long v499;
            long v502;
            long v506;
            long v508;
            long v512;
            long v513;
            long v518;
            long v520;
            long v523;
            long v525;
            long v531;
            long v532;
            long v535;
            long v536;
            byte v538;
            long v539;
            long v541;
            long v542;
            long v547;
            long v548;
            long v552;
            long v554;
            long v555;
            long v557;
            long v558;
            long v562;
            long v564;
            long v566;
            long v568;
            long v575;
            long v579;
            long v588;
            long v590;
            long v596;
            long v598;
            long v603;
            long v604;
            long v608;
            long v612;
            long v621;
            long v622;
            long v623;
            long v625;
            long v627;
            long v629;
            long v633;
            long v634;

        if (arg0 == 0) {
            // goto LABEL_70;
        }
        if (arg0.length <= 5) {
            // label LABEL_3:
            // goto LABEL_71;
        }
        if (Integer.class == 0) {
            // goto LABEL_73;
        }
        v11 = arg0[5] instanceof Integer;
        if (v11 == 0) {
            // label LABEL_77:
            // goto LABEL_71;
        }
        if (Integer.class == 0) {
            // goto LABEL_73;
        }
        if (self.intValue == 0) {
            // goto LABEL_73;
        }
        if (arg0[5] == 0) {
            // goto LABEL_70;
        }
        arg0[5].intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        if (arg0.length <= 4) {
            // goto LABEL_3;
        }
        if ((arg0[4] instanceof Integer) == 0) {
            // goto LABEL_78;
        }
        if (arg0[4] == 0) {
            // label LABEL_70:
            // goto LABEL_71;
        }
        arg0[4].intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        if (arg0.length <= 3) {
            // goto LABEL_3;
        }
        if ((arg0[3] instanceof Integer) == 0) {
            // label LABEL_78:
            // goto LABEL_77;
        }
        if (arg0[3] == 0) {
            // goto LABEL_70;
        }
        v17 = arg0[3].intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if (Mc.class == 0) {
            // goto LABEL_73;
        }
        v21 = env;
        if ((NativeSupport.raw(a1, arg0[0], Mc.class)) == 0) {
            // goto LABEL_78;
        }
        if (arg0.length <= 1) {
            // goto LABEL_3;
        }
        if ((arg0[1] instanceof Integer) == 0) {
            // goto LABEL_78;
        }
        if (arg0[1] == 0) {
            // goto LABEL_70;
        }
        v629 = arg0[1].intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        if (WH.class == 0) {
            // goto LABEL_73;
        }
        if (WH.a == 0) {
            // goto LABEL_73;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        if (((int)(NativeSupport.raw(61225, v621))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_73;
            }
            if (lookup == 0) {
                // goto LABEL_73;
            }
            v623 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            if (CallSite.class == 0) {
                // goto LABEL_73;
            }
            if (Class.class == 0) {
                // goto LABEL_73;
            }
            v73 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_73;
            }
            v76 = env;
            NativeSupport.raw(a1, v73, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_73;
            }
            v73[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_73;
            }
            v73[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_73;
            }
            v622 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_73;
            }
            if (self.findStatic == 0) {
                // goto LABEL_73;
            }
            v623.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            if (Boolean.class == 0) {
                // goto LABEL_73;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_73;
            }
            if (Class.class == 0) {
                // goto LABEL_73;
            }
            v87 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_73;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_73;
            }
            v87[0] = Long.TYPE;
            v92 = env;
            NativeSupport.raw(a1, v87, 1, Long.TYPE);
            if (MethodType.class == 0) {
                // goto LABEL_73;
            }
            v94 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            if (Object.class == 0) {
                // goto LABEL_73;
            }
            v96 = new Object[3];
            v96[0] = v623;
            v96[1] = "\u00cd";
            v96[2] = v94;
            if (InternalUtil.class == 0) {
                // goto LABEL_73;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_73;
            }
            v621 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_73;
            }
            v621 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            v101 = NewGlobalRef(v621);
            v621 = sub_46EF4360ED20(a1, 61225, v101);
        }
        if (Object.class == 0) {
            // goto LABEL_73;
        }
        v27 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_73;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_73;
        }
        v33 = Long.valueOf();
        v27[0] = v33;
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        v34 = Long.valueOf();
        v27[1] = v34;
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_73;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_73;
        }
        v38 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        if (Boolean.class == 0) {
            // goto LABEL_73;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_73;
        }
        LOBYTE(WH.a) = v38.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        if (Integer.class == 0) {
            // goto LABEL_73;
        }
        v42 = arg0[2] instanceof Integer;
        if (v42 == 0) {
            // goto LABEL_71;
        }
        if (Integer.class == 0) {
            // goto LABEL_73;
        }
        if (self.intValue == 0) {
            // goto LABEL_73;
        }
        if (arg0[2] == 0) {
            // label LABEL_71:
            if (NullPointerException.class == 0) {
                // goto LABEL_73;
            }
            // goto LABEL_72;
        }
        v623 = arg0[2].intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        if (((int)(NativeSupport.raw(61226, v621))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_73;
            }
            if (lookup == 0) {
                // goto LABEL_73;
            }
            v622 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            // goto LABEL_73;
            if (Class.class == 0) {
                // goto LABEL_73;
            }
            v104 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_73;
            }
            v104[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_73;
            }
            v104[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_73;
            }
            v104[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_73;
            }
            v110 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            if (WH.class == 0) {
                // goto LABEL_73;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_73;
            }
            if (self.findStatic == 0) {
                // goto LABEL_73;
            }
            v622 = v622.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            if (Integer.class == 0) {
                // goto LABEL_73;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_73;
            }
            if (Class.class == 0) {
                // goto LABEL_73;
            }
            v121 = new Class[4];
            if (Object.class == 0) {
                // goto LABEL_73;
            }
            v121[0] = Object.class;
            v121[1] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_73;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_73;
            }
            v121[2] = Long.TYPE;
            v121[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_73;
            }
            v131 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            if (Object.class == 0) {
                // goto LABEL_73;
            }
            v133 = new Object[3];
            v133[0] = v622;
            v133[1] = "\u00fe";
            v133[2] = v131;
            if (InternalUtil.class == 0) {
                // goto LABEL_73;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_73;
            }
            v621 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_73;
            }
            v621 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            v139 = NewGlobalRef(v621);
            v621 = sub_46EF4360ED20(a1, 61226, v139);
        }
        if (Object.class == 0) {
            // goto LABEL_73;
        }
        v46 = new Object[4];
        v46[0] = arg0[0];
        if (Integer.class == 0) {
            // goto LABEL_73;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_73;
        }
        v50 = Integer.valueOf();
        v46[1] = v50;
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        if (Long.class == 0) {
            // goto LABEL_73;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_73;
        }
        v55 = Long.valueOf();
        v46[2] = v55;
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        v56 = Long.valueOf();
        v46[3] = v56;
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_73;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_73;
        }
        v60 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        if (Integer.class == 0) {
            // goto LABEL_73;
        }
        if (self.intValue == 0) {
            // goto LABEL_73;
        }
        v62 = v60.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        if (((int)WH.a) == 0) {
            // label LABEL_159:
            while (1) {
                do {
                    if (v62 == (-1)) {
                        // goto LABEL_165;
                    }
                    v159 = v17 - 1;
                    v160 = v17 - 1;
                    if (v17 > 0) {
                        // goto LABEL_169;
                    }
                    while (1) {
                        // label LABEL_165:
                        if (((int)v629) >= 0) {
                            // goto LABEL_73;
                        }
                        v166 = 0 + 1;
                        if (v166 >= 0x100) {
        }
                        // label LABEL_169:
                        v627 = v160;
                        if (((int)(NativeSupport.raw(61234, v621))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_73;
                            }
                            if (lookup == 0) {
                                // goto LABEL_73;
                            }
                            v168 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_73;
                            }
                            // goto LABEL_73;
                            if (Class.class == 0) {
                                // goto LABEL_73;
                            }
                            v170 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_73;
                            }
                            v170[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_73;
                            }
                            v170[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_73;
                            }
                            v170[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_73;
                            }
                            v177 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_73;
                            }
                            // goto LABEL_73;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_73;
                            }
                            if (self.findStatic == 0) {
                                // goto LABEL_73;
                            }
                            v622 = v168.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_73;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_73;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_73;
                            }
                            if (Class.class == 0) {
                                // goto LABEL_73;
                            }
                            v185 = new Class[4];
                            if (Object.class == 0) {
                                // goto LABEL_73;
                            }
                            v185[0] = Object.class;
                            if (Integer.class == 0) {
                                // goto LABEL_73;
                            }
                            if (Integer.TYPE == 0) {
                                // goto LABEL_73;
                            }
                            v185[1] = Integer.TYPE;
                            if (Long.class == 0) {
                                // goto LABEL_73;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_73;
                            }
                            v185[2] = Long.TYPE;
                            v185[3] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_73;
                            }
                            v198 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_73;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_73;
                            }
                            v200 = new Object[3];
                            v200[0] = v168;
                            v200[1] = "\u00fe";
                            v200[2] = v198;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_73;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_73;
                            }
                            v621 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_73;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_73;
                            }
                            v621 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_73;
                            }
                            v206 = NewGlobalRef(v621);
                            v621 = sub_46EF4360ED20(a1, 61234, v206);
                        }
                        if (Object.class == 0) {
                            // goto LABEL_73;
                        }
                        v208 = new Object[4];
                        v208[0] = arg0[0];
                        if (Integer.class == 0) {
                            // goto LABEL_73;
                        }
                        if (Integer.valueOf == 0) {
                            // goto LABEL_73;
                        }
                        v212 = Integer.valueOf();
                        v208[1] = v212;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_73;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_73;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_73;
                        }
                        v217 = Long.valueOf();
                        v208[2] = v217;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_73;
                        }
                        v218 = Long.valueOf();
                        v208[3] = v218;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_73;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_73;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_73;
                        }
                        v222 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_73;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_73;
                        }
                        if (self.longValue == 0) {
                            // goto LABEL_73;
                        }
                        v224 = v222.longValue();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_73;
                        }
                        if (self == 0) {
                            if (NullPointerException.class == 0) {
                                // goto LABEL_73;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_73;
                            }
                        }
                        if (WH.class == 0) {
                            // goto LABEL_73;
                        }
                        if (self.T == 0) {
                            // goto LABEL_73;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_73;
                        }
                        if (((int)(NativeSupport.raw(61236, v621))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_73;
                            }
                            if (lookup == 0) {
                                // goto LABEL_73;
                            }
                            v229 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_73;
                            }
                            // goto LABEL_73;
                            if (Class.class == 0) {
                                // goto LABEL_73;
                            }
                            v231 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_73;
                            }
                            v231[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_73;
                            }
                            v231[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_73;
                            }
                            v231[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_73;
                            }
                            v238 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_73;
                            }
                            // goto LABEL_73;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_73;
                            }
                            if (self.findStatic == 0) {
                                // goto LABEL_73;
                            }
                            v622 = v229.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_73;
                            }
                            if (Integer.class == 0) {
                                // goto LABEL_73;
                            }
                            if (Integer.TYPE == 0) {
                                // goto LABEL_73;
                            }
                            if (Class.class == 0) {
                                // goto LABEL_73;
                            }
                            v246 = new Class[3];
                            if (Long.class == 0) {
                                // goto LABEL_73;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_73;
                            }
                            v246[0] = Long.TYPE;
                            v246[1] = Long.TYPE;
                            v246[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_73;
                            }
                            v256 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_73;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_73;
                            }
                            v258 = new Object[3];
                            v258[0] = v229;
                            v258[1] = "\u00cd";
                            v258[2] = v256;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_73;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_73;
                            }
                            v621 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_73;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_73;
                            }
                            v621 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_73;
                            }
                            v264 = NewGlobalRef(v621);
                            v621 = sub_46EF4360ED20(a1, 61236, v264);
                        }
                        if (Object.class == 0) {
                            // goto LABEL_73;
                        }
                        v266 = new Object[3];
                        if (Long.class == 0) {
                            // goto LABEL_73;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_73;
                        }
                        v271 = Long.valueOf();
                        v266[0] = v271;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_73;
                        }
                        v273 = Long.valueOf();
                        v266[1] = v273;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_73;
                        }
                        v274 = Long.valueOf();
                        v266[2] = v274;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_73;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_73;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_73;
                        }
                        v277 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_73;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_73;
                        }
                        if (self.intValue == 0) {
                            // goto LABEL_73;
                        }
                        v279 = v277.intValue();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_73;
                        }
                        if (((int)(NativeSupport.raw(61238, v621))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_73;
                            }
                            if (lookup == 0) {
                                // goto LABEL_73;
                            }
                            v281 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_73;
                            }
                            // goto LABEL_73;
                            if (Class.class == 0) {
                                // goto LABEL_73;
                            }
                            v283 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_73;
                            }
                            v283[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_73;
                            }
                            v283[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_73;
                            }
                            v283[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_73;
                            }
                            v290 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_73;
                            }
                            // goto LABEL_73;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_73;
                            }
                            if (self.findStatic == 0) {
                                // goto LABEL_73;
                            }
                            v634 = v281.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_73;
                            }
                            if (Integer.class == 0) {
                                // goto LABEL_73;
                            }
                            if (Integer.TYPE == 0) {
                                // goto LABEL_73;
                            }
                            if (Class.class == 0) {
                                // goto LABEL_73;
                            }
                            v298 = new Class[3];
                            if (Long.class == 0) {
                                // goto LABEL_73;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_73;
                            }
                            v298[0] = Long.TYPE;
                            v298[1] = Long.TYPE;
                            v298[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_73;
                            }
                            v308 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_73;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_73;
                            }
                            v310 = new Object[3];
                            v310[0] = v281;
                            v310[1] = "\u00cd";
                            v310[2] = v308;
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_73;
                            }
                            v621 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_73;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_73;
                            }
                            v621 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_73;
                            }
                            v314 = NewGlobalRef(v621);
                            v621 = sub_46EF4360ED20(a1, 61238, v314);
                        }
                        if (Object.class == 0) {
                            // goto LABEL_73;
                        }
                        v316 = new Object[3];
                        if (Long.class == 0) {
                            // goto LABEL_73;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_73;
                        }
                        v321 = Long.valueOf();
                        v316[0] = v321;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_73;
                        }
                        v323 = Long.valueOf();
                        v316[1] = v323;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_73;
                        }
                        v324 = Long.valueOf();
                        v316[2] = v324;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_73;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_73;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_73;
                        }
                        v327 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_73;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_73;
                        }
                        if (self.intValue == 0) {
                            // goto LABEL_73;
                        }
                        v329 = v327.intValue();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_73;
                        }
                        v634 = v329;
                        if (((int)(NativeSupport.raw(61240, v621))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_73;
                            }
                            if (lookup == 0) {
                                // goto LABEL_73;
                            }
                            v331 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_73;
                            }
                            // goto LABEL_73;
                            if (Class.class == 0) {
                                // goto LABEL_73;
                            }
                            v333 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_73;
                            }
                            v333[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_73;
                            }
                            v333[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_73;
                            }
                            v333[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_73;
                            }
                            v340 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_73;
                            }
                            // goto LABEL_73;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_73;
                            }
                            if (self.findStatic == 0) {
                                // goto LABEL_73;
                            }
                            v633 = v331.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_73;
                            }
                            if (Integer.class == 0) {
                                // goto LABEL_73;
                            }
                            if (Integer.TYPE == 0) {
                                // goto LABEL_73;
                            }
                            if (Class.class == 0) {
                                // goto LABEL_73;
                            }
                            v348 = new Class[3];
                            if (Long.class == 0) {
                                // goto LABEL_73;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_73;
                            }
                            v348[0] = Long.TYPE;
                            v348[1] = Long.TYPE;
                            v348[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_73;
                            }
                            v358 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_73;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_73;
                            }
                            v360 = new Object[3];
                            v360[0] = v331;
                            v360[1] = "\u00cd";
                            v360[2] = v358;
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_73;
                            }
                            v621 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_73;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_73;
                            }
                            v621 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_73;
                            }
                            v364 = NewGlobalRef(v621);
                            v621 = sub_46EF4360ED20(a1, 61240, v364);
                        }
                        if (Object.class == 0) {
                            // goto LABEL_73;
                        }
                        v366 = new Object[3];
                        if (Long.class == 0) {
                            // goto LABEL_73;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_73;
                        }
                        v371 = Long.valueOf();
                        v366[0] = v371;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_73;
                        }
                        v373 = Long.valueOf();
                        v366[1] = v373;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_73;
                        }
                        v374 = Long.valueOf();
                        v366[2] = v374;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_73;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_73;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_73;
                        }
                        v377 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_73;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_73;
                        }
                        if (self.intValue == 0) {
                            // goto LABEL_73;
                        }
                        v379 = v377.intValue();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_73;
                        }
                        v625 = v379;
                        if (((int)(NativeSupport.raw(61241, v621))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_73;
                            }
                            if (lookup == 0) {
                                // goto LABEL_73;
                            }
                            v381 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_73;
                            }
                            // goto LABEL_73;
                            if (Class.class == 0) {
                                // goto LABEL_73;
                            }
                            v383 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_73;
                            }
                            v383[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_73;
                            }
                            v383[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_73;
                            }
                            v383[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_73;
                            }
                            v390 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_73;
                            }
                            // goto LABEL_73;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_73;
                            }
                            if (self.findStatic == 0) {
                                // goto LABEL_73;
                            }
                            v633 = v381.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_73;
                            }
                            if (Void.class == 0) {
                                // goto LABEL_73;
                            }
                            if (Void.TYPE == 0) {
                                // goto LABEL_73;
                            }
                            if (Class.class == 0) {
                                // goto LABEL_73;
                            }
                            v398 = new Class[6];
                            if (Object.class == 0) {
                                // goto LABEL_73;
                            }
                            v398[0] = Object.class;
                            if (Integer.class == 0) {
                                // goto LABEL_73;
                            }
                            if (Integer.TYPE == 0) {
                                // goto LABEL_73;
                            }
                            v398[1] = Integer.TYPE;
                            v398[2] = Integer.TYPE;
                            v398[3] = Integer.TYPE;
                            if (Long.class == 0) {
                                // goto LABEL_73;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_73;
                            }
                            v398[4] = Long.TYPE;
                            v398[5] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_73;
                            }
                            v415 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_73;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_73;
                            }
                            v417 = new Object[3];
                            v417[0] = v381;
                            v417[1] = "\u00fe";
                            v417[2] = v415;
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_73;
                            }
                            v621 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_73;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_73;
                            }
                            v621 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_73;
                            }
                            v421 = NewGlobalRef(v621);
                            v621 = sub_46EF4360ED20(a1, 61241, v421);
                        }
                        if (Object.class == 0) {
                            // goto LABEL_73;
                        }
                        v423 = new Object[6];
                        v423[0] = self.T;
                        if (Integer.class == 0) {
                            // goto LABEL_73;
                        }
                        if (Integer.valueOf == 0) {
                            // goto LABEL_73;
                        }
                        v428 = Integer.valueOf();
                        v423[1] = v428;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_73;
                        }
                        v430 = Integer.valueOf();
                        v423[2] = v430;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_73;
                        }
                        v431 = Integer.valueOf();
                        v423[3] = v431;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_73;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_73;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_73;
                        }
                        v436 = Long.valueOf();
                        v423[4] = v436;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_73;
                        }
                        v437 = Long.valueOf();
                        v423[5] = v437;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_73;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_73;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_73;
                        }
                        InternalUtil.invokeSpread();
                        if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                            // goto LABEL_73;
                        }
                        if (((int)(NativeSupport.raw(61242, v621))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_73;
                            }
                            if (lookup == 0) {
                                // goto LABEL_73;
                            }
                            v441 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_73;
                            }
                            // goto LABEL_73;
                            if (Class.class == 0) {
                                // goto LABEL_73;
                            }
                            v443 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_73;
                            }
                            v443[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_73;
                            }
                            v443[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_73;
                            }
                            v443[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_73;
                            }
                            v450 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_73;
                            }
                            // goto LABEL_73;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_73;
                            }
                            if (self.findStatic == 0) {
                                // goto LABEL_73;
                            }
                            v625 = v441.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_73;
                            }
                            if (Integer.class == 0) {
                                // goto LABEL_73;
                            }
                            if (Integer.TYPE == 0) {
                                // goto LABEL_73;
                            }
                            if (Class.class == 0) {
                                // goto LABEL_73;
                            }
                            v459 = new Class[4];
                            if (Object.class == 0) {
                                // goto LABEL_73;
                            }
                            v459[0] = Object.class;
                            v459[1] = Integer.TYPE;
                            if (Long.class == 0) {
                                // goto LABEL_73;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_73;
                            }
                            v459[2] = Long.TYPE;
                            v459[3] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_73;
                            }
                            v469 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_73;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_73;
                            }
                            v471 = new Object[3];
                            v471[0] = v441;
                            v471[1] = "\u00fe";
                            v471[2] = v469;
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_73;
                            }
                            v621 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_73;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_73;
                            }
                            v621 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_73;
                            }
                            v475 = NewGlobalRef(v621);
                            v621 = sub_46EF4360ED20(a1, 61242, v475);
                        }
                        if (Object.class == 0) {
                            // goto LABEL_73;
                        }
                        v477 = new Object[4];
                        v477[0] = arg0[0];
                        if (Integer.class == 0) {
                            // goto LABEL_73;
                        }
                        if (Integer.valueOf == 0) {
                            // goto LABEL_73;
                        }
                        v481 = Integer.valueOf();
                        v477[1] = v481;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_73;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_73;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_73;
                        }
                        v486 = Long.valueOf();
                        v477[2] = v486;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_73;
                        }
                        v487 = Long.valueOf();
                        v477[3] = v487;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_73;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_73;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_73;
                        }
                        v491 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_73;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_73;
                        }
                        if (self.intValue == 0) {
                            // goto LABEL_73;
                        }
                        v493 = v491.intValue();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_73;
                        }
                        if (((int)WH.a) != 0) {
                            break;
                        }
                    }
                    v156 = v166 + 1;
                } while ((v166 + 1) < 0x100);
            }
        }
        // label LABEL_66:
        if (WH.class == 0) {
            // goto LABEL_69;
        }
        v67 = env;
        if (self.u == 0) {
            v69 = NativeSupport.raw(a1);
            // label LABEL_141:
            v146 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // label LABEL_547:
                Throw(v69);
                // goto LABEL_73;
            }
            if ((NativeSupport.raw(a1, v69, Pl.class)) == 0) {
                v532 = env;
                // label LABEL_474:
                v538 = NativeSupport.raw(a1, v69, Pl.class);
                // goto LABEL_504;
            }
            // goto LABEL_436;
        }
        v68 = NativeSupport.raw(a1, self, self.u);
        if (NativeSupport.hasException()) {
            // label LABEL_69:
            v69 = NativeSupport.exceptionOccurred();
            // goto LABEL_141;
        }
        if (v62 == v68) {
            // goto LABEL_73;
        }
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_73;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
        }
        if (WH.class == 0) {
            // goto LABEL_73;
        }
        if (self.u == 0) {
            // goto LABEL_73;
        }
        self.u = v62;
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_73;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
        }
        if (self.T == 0) {
            // goto LABEL_73;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        if (o_.class == 0) {
            // goto LABEL_73;
        }
        if (self.A == 0) {
            // goto LABEL_73;
        }
        if (self.T == 0) {
            // goto LABEL_72;
            // goto LABEL_73;
        }
        self.T.A();
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        // goto LABEL_159;
        v65 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        if (NativeSupport.hasException()) {
            // goto LABEL_69;
        }
        // goto LABEL_66;
        v140 = NativeSupport.raw(a1);
        v142 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // label LABEL_497:
            v558 = env;
            // label LABEL_545:
            NativeSupport.raw(a1, v140);
            // goto LABEL_73;
        }
        if ((NativeSupport.raw(a1, v140, Pl.class)) == 0) {
            v144 = v140 instanceof Pl;
            // goto LABEL_491;
        }
        // label LABEL_436:
        if (((int)(NativeSupport.raw(61227, v621))) != 0) {
            // goto LABEL_476;
        }
        if (Object.class == 0) {
            // goto LABEL_500;
        }
        if (lookup == 0) {
            // goto LABEL_500;
        }
        v496 = Object.lookup();
        // goto LABEL_500;
        v498 = env;
        if (Class.class == 0) {
            // goto LABEL_468;
        }
        v499 = NativeSupport.raw(a1, 3, Class.class, 0);
        v498 = env;
        // label LABEL_468:
        v535 = NativeSupport.raw(a1);
        // label LABEL_502:
        v564 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_547;
        }
        v538 = NativeSupport.raw(a1, v535, Pl.class);
        // label LABEL_504:
        if (v538 == 0) {
            // goto LABEL_547;
        }
        // goto LABEL_505;
        NativeSupport.raw(a1, v499, 2, v502);
        if (methodType == 0) {
            // goto LABEL_500;
        }
        v506 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_500;
        }
        // goto LABEL_500;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_500;
        }
        v508 = env;
        if (self.findStatic == 0) {
            v535 = NativeSupport.raw(a1);
            // goto LABEL_502;
        }
        v612 = NativeSupport.raw(a1, aBxes);
        v629 = v496.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_500;
        }
        if (Pl.class == 0) {
            v536 = NativeSupport.exceptionOccurred();
            Throw(v536);
            // goto LABEL_73;
        }
        v512 = env;
        if (Class.class == 0) {
            // goto LABEL_472;
        }
        v513 = NativeSupport.raw(a1, 3, Class.class, 0, v612, v506);
        v512 = env;
        if (Object.class == 0) {
            // goto LABEL_472;
        }
        NativeSupport.raw(a1, v513, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_464;
        }
        v518 = env;
        if (Long.TYPE == 0) {
            v531 = NativeSupport.raw(a1);
            // goto LABEL_473;
        }
        v520 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v513[1] = v520;
        v513[2] = Long.TYPE;
        // label LABEL_464:
        // label LABEL_473:
        v532 = env;
        // goto LABEL_474;
        v512 = env;
        if (Object.class == 0) {
            // label LABEL_472:
            v531 = NativeSupport.raw(a1);
            // goto LABEL_473;
        }
        v525 = NativeSupport.raw(a1, 3, Object.class, 0, v513);
        v525[0] = v496;
        v525[1] = "\u00cd";
        v525[2] = v523;
        if (InternalUtil.class == 0) {
            // goto LABEL_464;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_464;
        }
        v621 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_464;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_464;
        }
        v621 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_464;
        }
        v539 = NewGlobalRef(v621);
        v621 = sub_46EF4360ED20(a1, 61227, v539);
        // label LABEL_476:
        v541 = env;
        if (Object.class != 0) {
            v542 = NativeSupport.raw(a1, 3, Object.class, 0);
            v542[0] = v140;
            v547 = Long.valueOf();
            v542[1] = v547;
            v548 = Long.valueOf();
            v542[2] = v548;
            v552 = InternalUtil.invokeSpread();
            v554 = env;
            if (NativeSupport.hasException()) {
                v535 = NativeSupport.raw(a1);
                // goto LABEL_502;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v552 != 0) {
                    Throw(v552);
                } else {
                    v562 = env;
                    if (NullPointerException.class == 0) {
                        v535 = NativeSupport.raw(a1);
                        // goto LABEL_502;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_500:
            v535 = NativeSupport.exceptionOccurred();
            // goto LABEL_502;
            v555 = NativeSupport.exceptionOccurred();
        } else {
            v555 = NativeSupport.raw(a1);
        }
        v557 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_497;
        }
        v144 = NativeSupport.raw(a1, v555, Pl.class);
        // label LABEL_491:
        if (v144 == 0) {
            // goto LABEL_497;
        }
        // label LABEL_505:
        if (((int)(NativeSupport.raw(61228, v621))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_73;
            }
            if (lookup == 0) {
                // goto LABEL_73;
            }
            v566 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            // goto LABEL_73;
            if (Class.class == 0) {
                // goto LABEL_73;
            }
            v568 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_73;
            }
            v568[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_73;
            }
            v568[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_73;
            }
            v568[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_73;
            }
            v575 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            // goto LABEL_73;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_73;
            }
            if (self.findStatic == 0) {
                // goto LABEL_73;
            }
            v629 = v566.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            // goto LABEL_73;
            if (Class.class == 0) {
                // goto LABEL_73;
            }
            v579 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_73;
            }
            v579[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_73;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_73;
            }
            v579[1] = Long.TYPE;
            v579[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_73;
            }
            v588 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            if (Object.class == 0) {
                // goto LABEL_73;
            }
            v590 = new Object[3];
            v590[0] = v566;
            v590[1] = "\u00cd";
            v590[2] = v588;
            if (InternalUtil.class == 0) {
                // goto LABEL_73;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_73;
            }
            v621 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_73;
            }
            v621 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            v596 = NewGlobalRef(v621);
            v621 = sub_46EF4360ED20(a1, 61228, v596);
        }
        v598 = new Object[3];
        v598[0] = v555;
        v603 = Long.valueOf();
        v598[1] = v603;
        v604 = Long.valueOf();
        v598[2] = v604;
        v608 = InternalUtil.invokeSpread();
        if (v608 != 0) {
            v558 = env;
            // goto LABEL_545;
        }
        // label LABEL_72:
        // label LABEL_73:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef42145170  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean m(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, CallStaticObjectMethodA x6, ExceptionCheck x222, ExceptionClear x11, ExceptionOccurred x24, GetArrayLength x6, GetIntField x1, GetObjectArrayElement x3, GetObjectField x3, GetPrimitiveArrayCritical x2, GetStaticLongField x1, GetStaticObjectField x61, IsInstanceOf x11, NewGlobalRef x19, NewObjectArray x77, NewStringUTF x38, PopLocalFrame x3, ReleasePrimitiveArrayCritical x2, 
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef42152280  (([Ljava/lang/Object;)[I)
    // lift confidence: low
    private static int[] A(Object[] arg0) {
            byte v12;
            int v15;
            byte v18;
            long v20;
            long v25;
            long v31;
            long v32;
            long v33;
            long v37;
            long v43;
            long v45;
            long v52;
            long v60;
            long v73;
            long v75;
            long v81;
            long v83;
            long v87;
            long v92;
            long v93;
            long v97;
            byte v99;
            int v101;
            int v102;
            long v105;
            long v107;
            long v113;
            long v122;
            long v132;
            long v134;
            long v140;
            long v142;
            long v146;
            long v151;
            long v152;
            long v156;
            long v160;
            int v161;
            int v163;
            long v166;
            long v169;
            long v180;
            long v185;
            long v187;
            long v189;
            long v194;
            int v196;
            long v200;
            int v201;
            int v204;
            long v205;
            long v206;
            long i;
            long v209;
            int v212;
            long v215;
            long v221;
            long v230;
            long v240;
            long v242;
            long v248;
            long v250;
            long v254;
            long v259;
            long v260;
            long v264;
            int v266;
            int v268;
            long v274;
            long v275;
            long v277;
            long v278;
            long v281;
            long v283;
            byte v287;
            long v291;
            long v292;
            long v298;
            long v299;
            long v303;
            long v305;
            long v306;
            long v308;
            long v310;
            long v316;
            long v318;
            long v323;
            long v324;
            long v329;
            long v331;
            long v334;
            long v336;
            long v342;
            long v344;
            long v346;
            long v352;
            long v353;
            long v357;
            long v360;
            long v362;
            long v368;
            long v373;
            long v382;
            long v384;
            long v390;
            long v392;
            long v394;
            long v396;
            Object[] v402 = new Object[4];
            long v406;
            long v414;
            long v415;
            long v417;
            int v418;
            long v419;
            long v420;
            long v422;
            long v423;
            long v424;
            long v425;
            long v426;
            long v427;

        if (arg0 == 0) {
            // label LABEL_324:
            // label LABEL_325:
            // goto LABEL_327;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_325;
        }
        if (Mc.class == 0) {
            // goto LABEL_327;
        }
        if ((arg0[0] instanceof Mc) == 0) {
            // label LABEL_8:
            // goto LABEL_325;
        }
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        if (Integer.class == 0) {
            // goto LABEL_327;
        }
        v12 = arg0[1] instanceof Integer;
        if (v12 == 0) {
            // goto LABEL_145;
        }
        if (Integer.class == 0) {
            // goto LABEL_327;
        }
        if (self.intValue == 0) {
            // goto LABEL_327;
        }
        if (arg0[1] == 0) {
            // goto LABEL_324;
        }
        v15 = arg0[1].intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_327;
        }
        if (arg0.length <= 2) {
            // goto LABEL_6;
        }
        if (Long.class == 0) {
            // goto LABEL_327;
        }
        v18 = arg0[2] instanceof Long;
        if (v18 == 0) {
            // label LABEL_145:
            // goto LABEL_8;
        }
        if (Long.class == 0) {
            // goto LABEL_327;
        }
        if (self.longValue == 0) {
            // goto LABEL_327;
        }
        if (arg0[2] == 0) {
            // goto LABEL_324;
        }
        v20 = arg0[2].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_327;
        }
        if (WH.class == 0) {
            // goto LABEL_327;
        }
        if (WH.a == 0) {
            // goto LABEL_327;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_327;
        }
        if (((int)(NativeSupport.raw(61250, v427))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_327;
            }
            if (lookup == 0) {
                // goto LABEL_327;
            }
            v425 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_327;
            }
            if (CallSite.class == 0) {
                // goto LABEL_327;
            }
            if (Class.class == 0) {
                // goto LABEL_327;
            }
            v166 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_327;
            }
            v169 = env;
            NativeSupport.raw(a1, v166, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_327;
            }
            v166[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_327;
            }
            v166[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_327;
            }
            v426 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_327;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_327;
            }
            if (self.findStatic == 0) {
                // goto LABEL_327;
            }
            v425.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_327;
            }
            if (Boolean.class == 0) {
                // goto LABEL_327;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_327;
            }
            if (Class.class == 0) {
                // goto LABEL_327;
            }
            v180 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_327;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_327;
            }
            v180[0] = Long.TYPE;
            v185 = env;
            NativeSupport.raw(a1, v180, 1, Long.TYPE);
            if (MethodType.class == 0) {
                // goto LABEL_327;
            }
            v187 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_327;
            }
            if (Object.class == 0) {
                // goto LABEL_327;
            }
            v189 = new Object[3];
            v189[0] = v425;
            v189[1] = "\u00cd";
            v189[2] = v187;
            if (InternalUtil.class == 0) {
                // goto LABEL_327;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_327;
            }
            v427 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_327;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_327;
            }
            v427 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_327;
            }
            v194 = NewGlobalRef(v427);
            v427 = sub_46EF4360ED20(a1, 61250, v194);
        }
        if (Object.class == 0) {
            // goto LABEL_327;
        }
        v25 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_327;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_327;
        }
        v31 = Long.valueOf();
        v32 = env;
        NativeSupport.raw(a1, v25, 0, v31);
        if (NativeSupport.hasException()) {
            // goto LABEL_327;
        }
        v33 = Long.valueOf();
        v25[1] = v33;
        if (NativeSupport.hasException()) {
            // goto LABEL_327;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_327;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_327;
        }
        v37 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_327;
        }
        if (Boolean.class == 0) {
            // goto LABEL_327;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_327;
        }
        LOBYTE(v25) = v37.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_327;
        }
        v415 = v15;
        v418 = (int)v25;
        // label LABEL_38:
        while (1) {
            v424 = 0;
            v422 = 1;
            if (((int)(NativeSupport.raw(61252, v427))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_327;
                }
                if (lookup == 0) {
                    // goto LABEL_327;
                }
                v43 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_327;
                }
                // goto LABEL_327;
                if (Class.class == 0) {
                    // goto LABEL_327;
                }
                v45 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_327;
                }
                v45[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_327;
                }
                v45[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_327;
                }
                v45[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_327;
                }
                v52 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_327;
                }
                // goto LABEL_327;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_327;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_327;
                }
                v417 = v43.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_327;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_327;
                }
                if (Boolean.TYPE == 0) {
                    // goto LABEL_327;
                }
                if (Class.class == 0) {
                    // goto LABEL_327;
                }
                v60 = new Class[4];
                if (Object.class == 0) {
                    // goto LABEL_327;
                }
                v60[0] = Object.class;
                if (Integer.class == 0) {
                    // goto LABEL_327;
                }
                if (Integer.TYPE == 0) {
                    // goto LABEL_327;
                }
                v60[1] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_327;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_327;
                }
                v60[2] = Long.TYPE;
                v60[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_327;
                }
                v73 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_327;
                }
                if (Object.class == 0) {
                    // goto LABEL_327;
                }
                v75 = new Object[3];
                v75[0] = v43;
                v75[1] = "\u00fe";
                v75[2] = v73;
                if (InternalUtil.class == 0) {
                    // goto LABEL_327;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_327;
                }
                v427 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_327;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_327;
                }
                v427 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_327;
                }
                v81 = NewGlobalRef(v427);
                v427 = sub_46EF4360ED20(a1, 61252, v81);
            }
            if (Object.class == 0) {
                // goto LABEL_327;
            }
            v83 = new Object[4];
            v83[0] = arg0[0];
            if (Integer.class == 0) {
                // goto LABEL_327;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_327;
            }
            v87 = Integer.valueOf();
            v83[1] = v87;
            if (NativeSupport.hasException()) {
                // goto LABEL_327;
            }
            if (Long.class == 0) {
                // goto LABEL_327;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_327;
            }
            v92 = Long.valueOf();
            v83[2] = v92;
            if (NativeSupport.hasException()) {
                // goto LABEL_327;
            }
            v93 = Long.valueOf();
            v83[3] = v93;
            if (NativeSupport.hasException()) {
                // goto LABEL_327;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_327;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_327;
            }
            v97 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_327;
            }
            if (Boolean.class == 0) {
                // goto LABEL_327;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_327;
            }
            v99 = v97.booleanValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_327;
            }
            if (v99 != 0) {
                if (v20 >= 0) {
                    v101 = v422 + 1;
                    // goto LABEL_95;
                }
                if (((int)v25) == 0) {
                    v161 = v422 + 1;
                    // goto LABEL_142;
                }
                v101 = v422 + 1;
            } else {
                if (v20 > 0) {
                    // goto LABEL_174;
                }
            }
            if (((int)v424) >= 0xFF) {
                // goto LABEL_96;
            }
            v102 = v424 + 1;
            // label LABEL_95:
            // label LABEL_96:
            v422 = v102;
            v419 = v422;
            if (((int)(NativeSupport.raw(61253, v427))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_327;
                }
                if (lookup == 0) {
                    // goto LABEL_327;
                }
                v105 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_327;
                }
                // goto LABEL_327;
                if (Class.class == 0) {
                    // goto LABEL_327;
                }
                v107 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_327;
                }
                v107[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_327;
                }
                v107[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_327;
                }
                v107[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_327;
                }
                v113 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_327;
                }
                // goto LABEL_327;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_327;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_327;
                }
                v414 = v105.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_327;
                }
                if (Integer.class == 0) {
                    // goto LABEL_327;
                }
                if (Integer.TYPE == 0) {
                    // goto LABEL_327;
                }
                if (Class.class == 0) {
                    // goto LABEL_327;
                }
                v122 = new Class[4];
                if (Object.class == 0) {
                    // goto LABEL_327;
                }
                v122[0] = Object.class;
                v122[1] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_327;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_327;
                }
                v122[2] = Long.TYPE;
                v122[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_327;
                }
                v132 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_327;
                }
                if (Object.class == 0) {
                    // goto LABEL_327;
                }
                v134 = new Object[3];
                v134[0] = v105;
                v134[1] = "\u00fe";
                v134[2] = v132;
                if (InternalUtil.class == 0) {
                    // goto LABEL_327;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_327;
                }
                v427 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_327;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_327;
                }
                v427 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_327;
                }
                v140 = NewGlobalRef(v427);
                v427 = sub_46EF4360ED20(a1, 61253, v140);
            }
            if (Object.class == 0) {
                // goto LABEL_327;
            }
            v142 = new Object[4];
            v142[0] = arg0[0];
            if (Integer.class == 0) {
                // goto LABEL_327;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_327;
            }
            v146 = Integer.valueOf();
            v142[1] = v146;
            if (NativeSupport.hasException()) {
                // goto LABEL_327;
            }
            if (Long.class == 0) {
                // goto LABEL_327;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_327;
            }
            v151 = Long.valueOf();
            v142[2] = v151;
            if (NativeSupport.hasException()) {
                // goto LABEL_327;
            }
            v152 = Long.valueOf();
            v142[3] = v152;
            if (NativeSupport.hasException()) {
                // goto LABEL_327;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_327;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_327;
            }
            v156 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_327;
            }
            if (Integer.class == 0) {
                // goto LABEL_327;
            }
            if (self.intValue == 0) {
                // goto LABEL_327;
            }
            v196 = v156.intValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_327;
            }
            if (((int)v25) != 0) {
                break;
            }
            v160 = v196 | (v15 & 0xFFFFFFFF00000000);
            // label LABEL_142:
            v163 = v422 + 1;
            if (v163 >= 0x100) {
                // goto LABEL_38;
            }
        }
        // label LABEL_174:
        if ((v196 & 0x80000000) != 0) {
            sub_46EF43746ED0(stack, v196);
            if (v402[3] >= 0x10) {
            }
            NativeSupport.raw(stack);
            // goto LABEL_327;
        }
        v200 = new int[v196];
        if (v200 == 0) {
            // goto LABEL_327;
        }
        v201 = v419 - 1;
        LOBYTE(v419) = (((int)v25) == 0) && (v20 >= 0);
        while (2) {
            v424 = v415;
            v422 = v201;
            if (v201 >= 0) {
                if (v20 < 0) {
                    // goto LABEL_187;
                }
                if (((int)v25) == 0) {
                    // goto LABEL_188;
                }
                // label LABEL_249:
                if (0 != 0) {
                    PopLocalFrame(v200);
                }
                return null;
            }
            // [for] for ( i = v205; ; i = v426 )     {       if ( v420 >= 0 )       {         v206 = v209;         goto LABEL_249;       }       v212 = v204 + 1;       if ( v212 >= 0x100 )       {         v406 = i;      
            if (v20 >= 0) {
                // goto LABEL_249;
            }
            v212 = v422 + 1;
            if (v212 >= 0x100) {
        }
            // label LABEL_187:
            // label LABEL_188:
            v423 = v212;
            if (v200 == 0) {
                v274 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    v275 = NativeSupport.exceptionOccurred();
                } else {
                    v275 = NativeSupport.raw(a1);
                }
                v281 = env;
                if ((NativeSupport.raw(a1, v275, Pl.class)) == 0) {
                    v283 = env;
                    // goto LABEL_260;
                }
                // label LABEL_264:
                if (((int)(NativeSupport.raw(61255, v427))) != 0) {
                    // label LABEL_265:
                    v291 = env;
                    v292 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v292[0] = v275;
                    v298 = Long.valueOf();
                    v292[1] = v298;
                    v299 = Long.valueOf();
                    v292[2] = v299;
                    v303 = InternalUtil.invokeSpread();
                    v305 = env;
                    if (NativeSupport.hasException()) {
                        v306 = NativeSupport.raw(a1);
                        // goto LABEL_309;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (v303 != 0) {
                            Throw(v303);
                            // goto LABEL_280;
                        }
                        v392 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_280;
                        v306 = NativeSupport.raw(a1);
                        // label LABEL_309:
                        v344 = env;
                        v287 = NativeSupport.raw(a1, v306, Pl.class);
                        // goto LABEL_311;
                        NativeSupport.raw(a1);
                        // label LABEL_359:
                        Throw(v306);
                        // goto LABEL_327;
                    }
                    // label LABEL_280:
                    v306 = NativeSupport.exceptionOccurred();
                    // goto LABEL_309;
                    // label LABEL_308:
                    v306 = NativeSupport.raw(a1);
                    // goto LABEL_309;
                }
                if (Object.class == 0) {
                    // goto LABEL_280;
                }
                if (lookup == 0) {
                    // goto LABEL_280;
                }
                v308 = Object.lookup();
                // goto LABEL_280;
                v291 = env;
                if (Class.class == 0) {
                    // goto LABEL_308;
                }
                v310 = NativeSupport.raw(a1, 3, Class.class, 0);
                v291 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_308;
                }
                NativeSupport.raw(a1, v310, 0, MethodHandles.Lookup.class);
                v291 = env;
                if (String.class == 0) {
                    // goto LABEL_308;
                }
                NativeSupport.raw(a1, v310, 1, String.class);
                v291 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_308;
                }
                NativeSupport.raw(a1, v310, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_280;
                }
                v316 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_280;
                }
                // goto LABEL_280;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_280;
                }
                v318 = env;
                if (self.findStatic == 0) {
                    v306 = NativeSupport.raw(a1);
                    // goto LABEL_309;
                }
                v396 = NativeSupport.raw(a1, aBxes);
                v423 = v308.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_280;
                }
                if (Pl.class != 0) {
                    v323 = env;
                    if (Class.class == 0) {
                        // goto LABEL_368;
                    }
                    v324 = NativeSupport.raw(a1, 3, Class.class, 0, v396, v316);
                    v323 = env;
                    if (Object.class == 0) {
                        // goto LABEL_368;
                    }
                    NativeSupport.raw(a1, v324, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_307;
                    }
                    v329 = env;
                    if (Long.TYPE == 0) {
                        v342 = NativeSupport.raw(a1);
                        // goto LABEL_369;
                    }
                    v331 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v324[1] = v331;
                    v324[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_307;
                    }
                    v334 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_307;
                    }
                    v323 = env;
                    if (Object.class == 0) {
                        // label LABEL_368:
                        v342 = NativeSupport.raw(a1);
                        // goto LABEL_369;
                    }
                    v336 = NativeSupport.raw(a1, 3, Object.class, 0, v324);
                    v336[0] = v308;
                    v336[1] = "\u00cd";
                    v336[2] = v334;
                    v427 = InternalUtil.invokeMethodHandle();
                    v427 = InternalUtil.spreadOf();
                    v394 = NewGlobalRef(v427);
                    v427 = sub_46EF4360ED20(a1, 61255, v394);
                    // goto LABEL_265;
                    // label LABEL_307:
                    v342 = NativeSupport.exceptionOccurred();
                    // label LABEL_369:
                    v283 = env;
                    // label LABEL_260:
                    v287 = NativeSupport.raw(a1, v342, Pl.class);
                    // label LABEL_311:
                    if (v287 == 0) {
                        // goto LABEL_359;
                    }
                    // label LABEL_312:
                    if (((int)(NativeSupport.raw(61257, v427))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_327;
                        }
                        if (lookup == 0) {
                            // goto LABEL_327;
                        }
                        v360 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_327;
                        }
                        // goto LABEL_327;
                        if (Class.class == 0) {
                            // goto LABEL_327;
                        }
                        v362 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_327;
                        }
                        v362[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_327;
                        }
                        v362[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_327;
                        }
                        v362[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_327;
                        }
                        v368 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_327;
                        }
                        // goto LABEL_327;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_327;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_327;
                        }
                        v426 = v360.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_327;
                        }
                        if (Pl.class == 0) {
                            // goto LABEL_327;
                        }
                        if (Class.class == 0) {
                            // goto LABEL_327;
                        }
                        v373 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_327;
                        }
                        v373[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_327;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_327;
                        }
                        v373[1] = Long.TYPE;
                        v373[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_327;
                        }
                        v382 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_327;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_327;
                        }
                        v384 = new Object[3];
                        v384[0] = v360;
                        v384[1] = "\u00cd";
                        v384[2] = v382;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_327;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_327;
                        }
                        v427 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_327;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_327;
                        }
                        v427 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_327;
                        }
                        v390 = NewGlobalRef(v427);
                        v427 = sub_46EF4360ED20(a1, 61257, v390);
                    }
                    if (Object.class == 0) {
                        // goto LABEL_327;
                    }
                    v346 = new Object[3];
                    v346[0] = v342;
                    if (Long.class == 0) {
                        // goto LABEL_327;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_327;
                    }
                    v352 = Long.valueOf();
                    v346[1] = v352;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_327;
                    }
                    v353 = Long.valueOf();
                    v346[2] = v353;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_327;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_327;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_327;
                    }
                    v357 = InternalUtil.invokeSpread();
                    if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                        // goto LABEL_327;
                    }
                    if (v357 == 0) {
                        // goto LABEL_324;
                    }
                } else {
                    v357 = NativeSupport.exceptionOccurred();
                }
                Throw(v357);
                // goto LABEL_327;
                // label LABEL_276:
                NativeSupport.raw(a1);
                // goto LABEL_359;
            }
            if (v418 >= v200.length) {
                v277 = env;
                if (ArrayIndexOutOfBoundsException.class != 0) {
                    NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
                    v278 = NativeSupport.exceptionOccurred();
                } else {
                    v278 = NativeSupport.raw(a1);
                }
                v281 = env;
                if ((NativeSupport.raw(a1, v278, Pl.class)) != 0) {
                    // goto LABEL_264;
                }
                if ((v278 instanceof Pl) == 0) {
                    // goto LABEL_359;
                }
                // goto LABEL_312;
                // goto LABEL_276;
            }
            NativeSupport.setIntArrayRegion(v200, (int)v418, 1, v424);
            if (((int)v419) != 0) {
                break;
            }
            if (MethodType.methodType == 0) {
                // goto LABEL_242;
            }
            if (((int)v422) <= 0) {
                // label LABEL_240:
                v268 = v422 - 1;
                // label LABEL_242:
                v204 = Pl.class + 1;
                if (((int)(Pl.class + 1)) >= 0x100) {
                }
                continue;
            }
            break;
        }
        if (((int)(NativeSupport.raw(61258, v427))) != 0) {
            // label LABEL_222:
            if (Object.class == 0) {
                // goto LABEL_327;
            }
            v250 = new Object[4];
            v250[0] = arg0[0];
            if (Integer.class == 0) {
                // goto LABEL_327;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_327;
            }
            v254 = Integer.valueOf();
            v250[1] = v254;
            if (NativeSupport.hasException()) {
                // goto LABEL_327;
            }
            if (Long.class == 0) {
                // goto LABEL_327;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_327;
            }
            v259 = Long.valueOf();
            v250[2] = v259;
            if (NativeSupport.hasException()) {
                // goto LABEL_327;
            }
            v260 = Long.valueOf();
            v250[3] = v260;
            if (NativeSupport.hasException()) {
                // goto LABEL_327;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_327;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_327;
            }
            v264 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_327;
            }
            if (Integer.class == 0) {
                // goto LABEL_327;
            }
            if (self.intValue == 0) {
                // goto LABEL_327;
            }
            v266 = v264.intValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_327;
            }
            // goto LABEL_240;
        }
        v415 = Object.lookup();
        v215 = new Class[3];
        v215[0] = MethodHandles.Lookup.class;
        v215[1] = String.class;
        v215[2] = MethodType.class;
        v221 = MethodType.methodType();
        v414 = v415.findStatic();
        v230 = new Class[4];
        v230[0] = Object.class;
        v230[1] = Integer.TYPE;
        v230[2] = Long.TYPE;
        v230[3] = Long.TYPE;
        v240 = MethodType.methodType();
        v242 = new Object[3];
        v242[0] = v415;
        v242[1] = "\u00fe";
        v242[2] = v240;
        v427 = InternalUtil.invokeMethodHandle();
        v427 = InternalUtil.spreadOf();
        v248 = NewGlobalRef(v427);
        v427 = sub_46EF4360ED20(a1, 61258, v248);
        // goto LABEL_222;
        // label LABEL_327:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef42156860  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean U(Object[] arg0) {
            byte v10;
            int v13;
            byte v17;
            long v20;
            byte v26;
            long v31;
            long v34;
            long v38;
            long v43;
            long v44;
            long v48;
            long v50;
            long v54;
            long v59;
            long v60;
            long v64;
            long v67;
            long v69;
            long v75;
            long v84;
            long v94;
            long v96;
            long v100;
            long v102;
            long v106;
            long v111;
            long v112;
            long v115;
            long v118;
            long v120;
            long v126;
            long v135;
            long v145;
            long v147;
            long v151;
            long v153;
            long v157;
            long v162;
            long v163;
            long v167;
            long v170;
            long v174;
            long v175;
            long v176;
            long v177;
            long v178;
            long v184;
            long v189;
            long v191;
            long v198;
            long v207;
            long v217;
            long v219;
            long v225;
            long v227;
            long v231;
            long v236;
            long v237;
            long v240;
            long v243;
            long v245;
            long v252;
            long v261;
            long v271;
            long v273;
            long v277;
            long v279;
            long v283;
            long v288;
            long v289;
            long v293;
            long v296;
            long v298;
            long v305;
            long v314;
            long v324;
            long v326;
            long v330;
            long v332;
            long v336;
            long v341;
            long v342;
            long v346;
            long v355;
            long v357;
            long v359;
            long v366;
            long v374;
            long v389;
            long v391;
            long v397;
            long v399;
            long v404;
            long v406;
            long v407;
            long v412;
            long v413;
            long v417;
            long v426;
            long v428;
            long v435;
            long v440;
            long v443;
            long v455;
            long v457;
            long v463;
            long v465;
            long v467;
            long v473;
            long v482;
            long v492;
            long v494;
            long v498;
            long v509;
            long v510;
            long v512;
            long v513;
            long v514;
            long v515;
            long v516;
            long v517;

        if (arg0 == 0) {
            // goto LABEL_388;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_389;
        }
        v10 = arg0[1] instanceof Integer;
        if (v10 == 0) {
            // goto LABEL_392;
        }
        if (arg0[1] == 0) {
            // goto LABEL_388;
        }
        v13 = arg0[1].intValue();
        if (arg0 == 0) {
            // goto LABEL_388;
        }
        if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
            // goto LABEL_3;
        }
        v17 = arg0[2] instanceof Long;
        if (v17 == 0) {
            // goto LABEL_392;
        }
        if (arg0[2] == 0) {
            // goto LABEL_388;
        }
        v20 = arg0[2].longValue();
        if (arg0 == 0) {
            // goto LABEL_388;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof Mc) == 0) {
            // goto LABEL_393;
        }
        if (arg0 == 0) {
            // label LABEL_388:
            // goto LABEL_389;
        }
        if ((((int)3) >= arg0.length) || (((int)3) < 0)) {
            // goto LABEL_3;
        }
        v26 = arg0[3] instanceof Integer;
        if (v26 == 0) {
            // label LABEL_392:
            // label LABEL_393:
            // label LABEL_389:
            // goto LABEL_390;
        }
        if (arg0[3] == 0) {
            // goto LABEL_388;
        }
        v514 = arg0[3].intValue();
        v516 = WH.a ^ v20;
        v31 = (WH.a ^ v20) ^ 0x6C9695D3A298;
        if (((int)(NativeSupport.raw(61261, v509))) == 0) {
            v426 = Object.lookup();
            return false;
            v428 = new Class[3];
            v428[0] = MethodHandles.Lookup.class;
            v428[1] = String.class;
            v428[2] = MethodType.class;
            v435 = MethodType.methodType();
            return false;
            v426.findStatic();
            return false;
            v440 = new Class[4];
            v443 = env;
            NativeSupport.raw(a1, v440, 0, Object.class);
            v440[1] = Integer.TYPE;
            v440[2] = Long.TYPE;
            v440[3] = Long.TYPE;
            v455 = MethodType.methodType();
            v457 = new Object[3];
            v457[0] = v426;
            v457[1] = "\u00fe";
            v457[2] = v455;
            v509 = InternalUtil.invokeMethodHandle();
            v509 = InternalUtil.spreadOf();
            v463 = NewGlobalRef(v509);
            v509 = sub_46EF4360ED20(a1, 61261, v463);
        }
        v34 = new Object[4];
        v34[0] = arg0[0];
        v38 = Integer.valueOf();
        v34[1] = v38;
        v43 = Long.valueOf();
        v34[2] = v43;
        v44 = Long.valueOf();
        v34[3] = v44;
        v48 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(61262, v509))) == 0) {
            v465 = Object.lookup();
            return false;
            v467 = new Class[3];
            v467[0] = MethodHandles.Lookup.class;
            v467[1] = String.class;
            v467[2] = MethodType.class;
            v473 = MethodType.methodType();
            return false;
            v517 = v465.findStatic();
            v482 = new Class[4];
            v482[0] = Object.class;
            v482[1] = Integer.TYPE;
            v482[2] = Long.TYPE;
            v482[3] = Long.TYPE;
            v492 = MethodType.methodType();
            v494 = new Object[3];
            v494[0] = v465;
            v494[1] = "\u00fe";
            v494[2] = v492;
            v509 = InternalUtil.invokeMethodHandle();
            v509 = InternalUtil.spreadOf();
            v498 = NewGlobalRef(v509);
            v509 = sub_46EF4360ED20(a1, 61262, v498);
        }
        v50 = new Object[4];
        v50[0] = arg0[0];
        v54 = Integer.valueOf();
        v50[1] = v54;
        v59 = Long.valueOf();
        v50[2] = v59;
        v60 = Long.valueOf();
        v50[3] = v60;
        v64 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(61264, v509))) == 0) {
            v67 = Object.lookup();
            return false;
            v69 = new Class[3];
            v69[0] = MethodHandles.Lookup.class;
            v69[1] = String.class;
            v69[2] = MethodType.class;
            v75 = MethodType.methodType();
            return false;
            v513 = v67.findStatic();
            v84 = new Class[4];
            v84[0] = Object.class;
            v84[1] = Integer.TYPE;
            v84[2] = Long.TYPE;
            v84[3] = Long.TYPE;
            v94 = MethodType.methodType();
            v96 = new Object[3];
            v96[0] = v67;
            v96[1] = "\u00fe";
            v96[2] = v94;
            v509 = InternalUtil.invokeMethodHandle();
            v509 = InternalUtil.spreadOf();
            v100 = NewGlobalRef(v509);
            v509 = sub_46EF4360ED20(a1, 61264, v100);
        }
        v102 = new Object[4];
        v102[0] = arg0[0];
        v106 = Integer.valueOf();
        v102[1] = v106;
        v111 = Long.valueOf();
        v102[2] = v111;
        v112 = Long.valueOf();
        v102[3] = v112;
        v115 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(61266, v509))) == 0) {
            v118 = Object.lookup();
            return false;
            v120 = new Class[3];
            v120[0] = MethodHandles.Lookup.class;
            v120[1] = String.class;
            v120[2] = MethodType.class;
            v126 = MethodType.methodType();
            return false;
            v514 = v118.findStatic();
            v135 = new Class[4];
            v135[0] = Object.class;
            v135[1] = Integer.TYPE;
            v135[2] = Long.TYPE;
            v135[3] = Long.TYPE;
            v145 = MethodType.methodType();
            v147 = new Object[3];
            v147[0] = v118;
            v147[1] = "\u00fe";
            v147[2] = v145;
            v509 = InternalUtil.invokeMethodHandle();
            v509 = InternalUtil.spreadOf();
            v151 = NewGlobalRef(v509);
            v509 = sub_46EF4360ED20(a1, 61266, v151);
        }
        v153 = new Object[4];
        v153[0] = arg0[0];
        v157 = Integer.valueOf();
        v153[1] = v157;
        v162 = Long.valueOf();
        v153[2] = v162;
        v163 = Long.valueOf();
        v153[3] = v163;
        v167 = InternalUtil.invokeSpread();
        v170 = v167.intValue();
        v512 = 4;
        v174 = Integer.valueOf(v170);
        if ((v167.intValue()) == 0) {
            // goto LABEL_456;
        }
        v167.intValue()[0] = /*value unresolved*/ null;
        v175 = v115.intValue();
        v176 = Integer.valueOf(v175);
        if ((v115.intValue()) == 0) {
            // goto LABEL_456;
        }
        v115.intValue()[0] = /*value unresolved*/ null;
        v177 = v64.intValue();
        v178 = Integer.valueOf(v177);
        if ((v64.intValue()) == 0) {
            // goto LABEL_456;
        }
        v64.intValue()[0] = /*value unresolved*/ null;
        if (v48 == 0) {
            // goto LABEL_456;
        }
        v48[0] = /*value unresolved*/ null;
        v184 = Long.valueOf(v48);
        v48[0] = /*value unresolved*/ null;
        if (self.F == 0) {
            // label LABEL_456:
            // label LABEL_390:
            return false;
        }
        self.F.l(v48);
        if (((int)(NativeSupport.raw(61275, v509))) == 0) {
            v189 = Object.lookup();
            return false;
            v191 = new Class[3];
            v191[0] = MethodHandles.Lookup.class;
            v191[1] = String.class;
            v191[2] = MethodType.class;
            v198 = MethodType.methodType();
            return false;
            v514 = v189.findStatic();
            v207 = new Class[4];
            v207[0] = Object.class;
            v207[1] = Integer.TYPE;
            v207[2] = Long.TYPE;
            v207[3] = Long.TYPE;
            v217 = MethodType.methodType();
            v219 = new Object[3];
            v219[0] = v189;
            v219[1] = "\u00fe";
            v219[2] = v217;
            v509 = InternalUtil.invokeMethodHandle();
            v509 = InternalUtil.spreadOf();
            v225 = NewGlobalRef(v509);
            v509 = sub_46EF4360ED20(a1, 61275, v225);
        }
        v227 = new Object[4];
        v227[0] = arg0[0];
        v231 = Integer.valueOf();
        v227[1] = v231;
        v236 = Long.valueOf();
        v227[2] = v236;
        v237 = Long.valueOf();
        v227[3] = v237;
        v240 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(61276, v509))) == 0) {
            v243 = Object.lookup();
            return false;
            v245 = new Class[3];
            v245[0] = MethodHandles.Lookup.class;
            v245[1] = String.class;
            v245[2] = MethodType.class;
            v252 = MethodType.methodType();
            return false;
            v513 = v243.findStatic();
            v261 = new Class[4];
            v261[0] = Object.class;
            v261[1] = Integer.TYPE;
            v261[2] = Long.TYPE;
            v261[3] = Long.TYPE;
            v271 = MethodType.methodType();
            v273 = new Object[3];
            v273[0] = v243;
            v273[1] = "\u00fe";
            v273[2] = v271;
            v509 = InternalUtil.invokeMethodHandle();
            v509 = InternalUtil.spreadOf();
            v277 = NewGlobalRef(v509);
            v509 = sub_46EF4360ED20(a1, 61276, v277);
        }
        v279 = new Object[4];
        v279[0] = arg0[0];
        v283 = Integer.valueOf();
        v279[1] = v283;
        v288 = Long.valueOf();
        v279[2] = v288;
        v289 = Long.valueOf();
        v279[3] = v289;
        v293 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(61278, v509))) == 0) {
            v296 = Object.lookup();
            return false;
            v298 = new Class[3];
            v298[0] = MethodHandles.Lookup.class;
            v298[1] = String.class;
            v298[2] = MethodType.class;
            v305 = MethodType.methodType();
            return false;
            v515 = v296.findStatic();
            v314 = new Class[4];
            v314[0] = Object.class;
            v314[1] = Integer.TYPE;
            v314[2] = Long.TYPE;
            v314[3] = Long.TYPE;
            v324 = MethodType.methodType();
            v326 = new Object[3];
            v326[0] = v296;
            v326[1] = "\u00fe";
            v326[2] = v324;
            v509 = InternalUtil.invokeMethodHandle();
            v509 = InternalUtil.spreadOf();
            v330 = NewGlobalRef(v509);
            v509 = sub_46EF4360ED20(a1, 61278, v330);
        }
        v332 = new Object[4];
        v332[0] = arg0[0];
        v336 = Integer.valueOf();
        v332[1] = v336;
        v341 = Long.valueOf();
        v332[2] = v341;
        v342 = Long.valueOf();
        v332[3] = v342;
        v346 = InternalUtil.invokeSpread();
        v355 = env;
        if (((int)(NativeSupport.raw(61280, v509))) == 0) {
            v357 = Object.lookup();
            return false;
            v359 = new Class[3];
            v359[0] = MethodHandles.Lookup.class;
            v359[1] = String.class;
            v359[2] = MethodType.class;
            v366 = MethodType.methodType();
            return false;
            v357.findStatic();
            v374 = new Class[8];
            v374[0] = Object.class;
            v374[1] = Integer.TYPE;
            v374[2] = Integer.TYPE;
            v374[3] = Integer.TYPE;
            v374[4] = Object.class;
            v374[5] = Object.class;
            v374[6] = Long.TYPE;
            v374[7] = Long.TYPE;
            v389 = MethodType.methodType();
            v391 = new Object[3];
            v391[0] = v357;
            v391[1] = "\u00cd";
            v391[2] = v389;
            v509 = InternalUtil.invokeMethodHandle();
            v509 = InternalUtil.spreadOf();
            v397 = NewGlobalRef(v509);
            v509 = sub_46EF4360ED20(a1, 61280, v397);
        }
        v399 = new Object[8];
        v399[0] = self.T;
        v404 = Integer.valueOf();
        v399[1] = v404;
        v406 = Integer.valueOf();
        v399[2] = v406;
        v407 = Integer.valueOf();
        v399[3] = v407;
        v399[4] = self.F.V;
        v399[5] = NativeSupport.raw(a1, self);
        v412 = Long.valueOf();
        v399[6] = v412;
        v413 = Long.valueOf();
        v399[7] = v413;
        v417 = InternalUtil.invokeSpread();
        v510 = v417.intValue();
        if (self == 0) {
        }
        v510 = self.F.z;
    }

    // native EA: 0x46ef4215ca20  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean n(Object[] arg0) {
            byte v11;
            long v18;
            long v23;
            long v24;
            long v28;
            byte v30;
            long v34;
            long v38;
            long v42;
            long v46;
            int v50;
            long v67;
            long v69;
            long v75;
            long v85;
            long v100;
            long v102;
            long v108;
            long v111;
            long v116;
            long v118;
            long v119;
            long v125;
            long v126;
            long v130;
            int v132;
            long v134;
            long v136;
            long v139;
            long v142;
            long v144;
            long v147;
            long v152;
            long v159;
            long v165;
            long v168;
            long v170;
            long v176;
            long v180;
            long v183;
            long v188;
            long v195;
            long v203;
            long v205;
            long v211;
            long v216;
            long v219;
            long v221;
            long v222;
            long v229;
            long v231;
            long v237;
            long v238;
            long v243;
            long v245;
            long v248;
            long v250;
            long v256;
            long v257;
            long v261;
            long v262;
            byte v264;
            long v265;
            long v267;
            long v272;
            long v273;
            long v277;
            long v279;
            long v281;
            long v283;
            long v285;
            long v287;
            long v294;
            long v299;
            long v308;
            long v310;
            long v316;
            long v318;
            long v323;
            long v324;
            long v328;
            long v334;
            long v340;
            long v341;
            long v342;
            long v343;
            long v344;
            long v347;

        if (arg0 == 0) {
            // goto LABEL_145;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_146;
        }
        v11 = arg0[2] instanceof Long;
        if (v11 == 0) {
            // label LABEL_150:
            // label LABEL_146:
            // goto LABEL_147;
        }
        if (arg0[2] == 0) {
            // goto LABEL_145;
        }
        arg0[2].longValue();
        if (((int)(NativeSupport.raw(61281, v340))) == 0) {
            v142 = Object.lookup();
            return false;
            v144 = new Class[3];
            v147 = env;
            NativeSupport.raw(a1, v144, 0, MethodHandles.Lookup.class);
            v144[1] = String.class;
            v144[2] = MethodType.class;
            v152 = MethodType.methodType();
            v142.findStatic();
            v159 = new Class[2];
            v165 = GetStaticObjectField(Long.class);
            v159[0] = v165;
            v159[1] = Long.TYPE;
            v168 = MethodType.methodType();
            v170 = new Object[3];
            v170[0] = v142;
            v170[1] = "\u00cd";
            v170[2] = v168;
            v340 = InternalUtil.invokeMethodHandle();
            v340 = InternalUtil.spreadOf();
            v176 = NewGlobalRef(v340);
            v340 = sub_46EF4360ED20(a1, 61281, v176);
        }
        v18 = new Object[2];
        v23 = Long.valueOf();
        v18[0] = v23;
        v24 = Long.valueOf();
        v18[1] = v24;
        v28 = InternalUtil.invokeSpread();
        v30 = v28.booleanValue();
        if (((int)(NativeSupport.raw(61282, v340))) == 0) {
            v342 = Object.lookup();
            return false;
            v180 = new Class[3];
            v183 = env;
            NativeSupport.raw(a1, v180, 0, MethodHandles.Lookup.class);
            v180[1] = String.class;
            v180[2] = MethodType.class;
            v188 = MethodType.methodType();
            return false;
            v343 = v342.findStatic();
            v195 = new Class[2];
            v195[0] = Integer.TYPE;
            v195[1] = Long.TYPE;
            v203 = MethodType.methodType();
            v205 = new Object[3];
            v205[0] = v342;
            v205[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v205[2] = v203;
            v340 = InternalUtil.invokeMethodHandle();
            v340 = InternalUtil.spreadOf();
            v211 = NewGlobalRef(v340);
            v340 = sub_46EF4360ED20(a1, 61282, v211);
        }
        v34 = new Object[2];
        v38 = Integer.valueOf();
        v34[0] = v38;
        v42 = Long.valueOf();
        v34[1] = v42;
        v46 = InternalUtil.invokeSpread();
        v50 = v46.intValue();
        self.r.b = v50;
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof Integer) == 0) {
            // goto LABEL_215;
        }
        if (arg0[0] == 0) {
            // goto LABEL_145;
        }
        v341 = arg0[0].intValue();
        if (arg0.length <= 1) {
            // goto LABEL_3;
        }
        if ((arg0[1] instanceof Integer) == 0) {
            // label LABEL_215:
            // goto LABEL_150;
        }
        if (arg0[1] != 0) {
            v343 = arg0[1].intValue();
            if (arg0.length <= 3) {
                // goto LABEL_3;
            }
            if ((arg0[3] instanceof Integer) != 0) {
                if (arg0[3] != 0) {
                    v344 = arg0[3].intValue();
                    if (self == 0) {
                    }
                    if (self.r == 0) {
                    }
                    if (self == 0) {
                    }
                    if (((int)(NativeSupport.raw(61284, v340))) == 0) {
                        v67 = Object.lookup();
                        return false;
                        v69 = new Class[3];
                        v69[0] = MethodHandles.Lookup.class;
                        v69[1] = String.class;
                        v69[2] = MethodType.class;
                        v75 = MethodType.methodType();
                        return false;
                        v347 = v67.findStatic();
                        v85 = new Class[8];
                        v85[0] = Object.class;
                        v85[1] = Integer.TYPE;
                        v85[2] = Integer.TYPE;
                        v85[3] = Integer.TYPE;
                        v85[4] = Object.class;
                        v85[5] = Object.class;
                        v85[6] = Long.TYPE;
                        v85[7] = Long.TYPE;
                        v100 = MethodType.methodType();
                        v102 = new Object[3];
                        v102[0] = v67;
                        v102[1] = "\u00cd";
                        v102[2] = v100;
                        v340 = InternalUtil.invokeMethodHandle();
                        v340 = InternalUtil.spreadOf();
                        v108 = NewGlobalRef(v340);
                        v340 = sub_46EF4360ED20(a1, 61284, v108);
                    }
                    v111 = new Object[8];
                    v111[0] = self.T;
                    v116 = Integer.valueOf();
                    v111[1] = v116;
                    v118 = Integer.valueOf();
                    v111[2] = v118;
                    v119 = Integer.valueOf();
                    v111[3] = v119;
                    v111[4] = self.r.F;
                    v111[5] = self.r;
                    v125 = Long.valueOf();
                    v111[6] = v125;
                    v126 = Long.valueOf();
                    v111[7] = v126;
                    v130 = InternalUtil.invokeSpread();
                    v132 = v130.intValue();
                    return false;
                    // goto LABEL_135;
                    v134 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_217;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_135:
                    v134 = env;
                    if (self.r == 0) {
                        // goto LABEL_217;
                    }
                    v136 = NativeSupport.raw(a1, self, self.r);
                    if (v136 != 0) {
                        // goto LABEL_327;
                    }
                    v134 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_217;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_327:
                    v134 = env;
                    NativeSupport.raw(a1, v136, self.b);
                    return false;
                    // goto LABEL_144;
                    // label LABEL_217:
                    v139 = NativeSupport.raw(a1);
                    // label LABEL_218:
                    v216 = env;
                    if (Pl.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_322;
                    }
                    if ((NativeSupport.raw(a1, v139, Pl.class)) == 0) {
                        v257 = env;
                        // label LABEL_257:
                        v264 = NativeSupport.raw(a1, v139, Pl.class);
                        // label LABEL_280:
                        if (v264 != 0) {
                            if (((int)(NativeSupport.raw(61292, v340))) == 0) {
                                v285 = Object.lookup();
                                return false;
                                v287 = new Class[3];
                                v287[0] = MethodHandles.Lookup.class;
                                v287[1] = String.class;
                                v287[2] = MethodType.class;
                                v294 = MethodType.methodType();
                                return false;
                                v341 = v285.findStatic();
                                return false;
                                v299 = new Class[3];
                                v299[0] = Object.class;
                                v299[1] = Long.TYPE;
                                v299[2] = Long.TYPE;
                                v308 = MethodType.methodType();
                                v310 = new Object[3];
                                v310[0] = v285;
                                v310[1] = "\u00cd";
                                v310[2] = v308;
                                v340 = InternalUtil.invokeMethodHandle();
                                v340 = InternalUtil.spreadOf();
                                v316 = NewGlobalRef(v340);
                                v340 = sub_46EF4360ED20(a1, 61292, v316);
                            }
                            v318 = new Object[3];
                            v318[0] = v139;
                            v323 = Long.valueOf();
                            v318[1] = v323;
                            v324 = Long.valueOf();
                            v318[2] = v324;
                            v262 = InternalUtil.invokeSpread();
                            if (v262 == 0) {
                                // label LABEL_147:
                                return false;
                            }
                            // goto LABEL_320;
                            return false;
                        }
                        // label LABEL_322:
                        v328 = env;
                        // goto LABEL_323;
                    }
                    if (((int)(NativeSupport.raw(61289, v340))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_276;
                        }
                        if (lookup == 0) {
                            // goto LABEL_276;
                        }
                        v219 = Object.lookup();
                        // goto LABEL_276;
                        v221 = env;
                        if (Class.class == 0) {
                            // goto LABEL_270;
                        }
                        v222 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v221 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_270;
                        }
                        NativeSupport.raw(a1, v222, 0, MethodHandles.Lookup.class);
                        v221 = env;
                        if (String.class == 0) {
                            // goto LABEL_270;
                        }
                        NativeSupport.raw(a1, v222, 1, String.class);
                        v221 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_270;
                        }
                        NativeSupport.raw(a1, v222, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_276;
                        }
                        v229 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_276;
                        }
                        // goto LABEL_276;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_276;
                        }
                        v231 = env;
                        if (self.findStatic == 0) {
                            v261 = NativeSupport.raw(a1);
                            // label LABEL_278:
                            v283 = env;
                            if (Pl.class == 0) {
                                NativeSupport.raw(a1);
                                // goto LABEL_322;
                            }
                            v264 = NativeSupport.raw(a1, v261, Pl.class);
                            // goto LABEL_280;
                        }
                        v334 = NativeSupport.raw(a1, aBxes);
                        v341 = v219.findStatic();
                        if (NativeSupport.hasException()) {
                            // label LABEL_276:
                            v261 = NativeSupport.exceptionOccurred();
                            // goto LABEL_278;
                        }
                        if (Pl.class == 0) {
                            v262 = NativeSupport.exceptionOccurred();
                            // label LABEL_320:
                            v328 = env;
                            // label LABEL_323:
                            NativeSupport.raw(a1, v262);
                            return false;
                        }
                        v237 = env;
                        if (Class.class == 0) {
                            // goto LABEL_255;
                        }
                        v238 = NativeSupport.raw(a1, 3, Class.class, 0, v334, v229, MethodHandles.Lookup.class, v340);
                        v237 = env;
                        if (Object.class == 0) {
                            // goto LABEL_255;
                        }
                        NativeSupport.raw(a1, v238, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_248;
                        }
                        v243 = env;
                        if (Long.TYPE == 0) {
                            v256 = NativeSupport.raw(a1);
                            // goto LABEL_256;
                        }
                        v245 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v238[1] = v245;
                        v238[2] = Long.TYPE;
                        // label LABEL_248:
                        v256 = NativeSupport.exceptionOccurred();
                        // label LABEL_256:
                        v257 = env;
                        // goto LABEL_257;
                        v237 = env;
                        if (Object.class == 0) {
                            // label LABEL_255:
                            v256 = NativeSupport.raw(a1);
                            // goto LABEL_256;
                        }
                        v250 = NativeSupport.raw(a1, 3, Object.class, 0, v238);
                        v250[0] = v219;
                        v250[1] = "\u00cd";
                        v250[2] = v248;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_248;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_248;
                        }
                        v340 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_248;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_248;
                        }
                        v340 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_248;
                        }
                        v265 = NewGlobalRef(v340);
                        v340 = sub_46EF4360ED20(a1, 61289, v265);
                    }
                    v221 = env;
                    v267 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v267[0] = v139;
                    v272 = Long.valueOf();
                    v267[1] = v272;
                    v273 = Long.valueOf();
                    v267[2] = v273;
                    v277 = InternalUtil.invokeSpread();
                    v279 = env;
                    if (NativeSupport.hasException()) {
                        v261 = NativeSupport.raw(a1);
                        // goto LABEL_278;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (v277 != 0) {
                            Throw(v277);
                        } else {
                            v281 = env;
                            if (NullPointerException.class == 0) {
                                v261 = NativeSupport.raw(a1);
                                // goto LABEL_278;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                    }
                    // goto LABEL_276;
                    // label LABEL_270:
                    v261 = NativeSupport.raw(a1);
                    // goto LABEL_278;
                    // label LABEL_144:
                    v139 = NativeSupport.exceptionOccurred();
                    // goto LABEL_218;
                }
                // goto LABEL_145;
            }
            // goto LABEL_215;
        }
        // label LABEL_145:
        // goto LABEL_146;
    }

    // native EA: 0x46ef421605e0  (([Ljava/lang/Object;)I)
    // lift confidence: low
    private static int y(Object[] arg0) {
            byte v15;
            long v25;
            long v27;
            long v33;
            long v34;
            long v35;
            int v41;
            int v45;
            int v49;
            int v50;
            long v51;
            long v59;
            long v60;
            long v66;
            long v73;
            long v76;
            long v81;
            long v94;
            long v96;
            long v98;
            long v103;
            long v105;
            long v106;
            long v107;
            long v109;
            long v112;
            long v113;
            long v119;
            long v120;
            long v124;
            byte v125;
            long v127;
            long v128;
            long v130;
            long v137;
            long v139;
            long v145;
            long v146;
            long v151;
            long v153;
            long v156;
            long v157;
            long v159;
            long v161;
            long v166;
            long v167;
            long v171;
            long v174;
            long v176;
            long v183;
            long v188;
            long v197;
            long v199;
            long v205;
            long v207;
            long v209;
            long v215;
            long v219;
            Object[] v224 = new Object[6];
            long v225;
            long v226;
            long v227;
            long v230;
            long v231;
            long v233;
            long v240;

        if (arg0 == 0) {
            // goto LABEL_173;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_174;
        }
        if (int[].class == 0) {
            // goto LABEL_176;
        }
        if ((arg0[1] instanceof int[]) == 0) {
            // goto LABEL_77;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if (Mc.class == 0) {
            // goto LABEL_176;
        }
        if ((arg0[0] instanceof Mc) == 0) {
            // goto LABEL_77;
        }
        if (arg0.length <= 3) {
            // goto LABEL_3;
        }
        if (Long.class == 0) {
            // goto LABEL_176;
        }
        v15 = arg0[3] instanceof Long;
        if (v15 == 0) {
            // goto LABEL_78;
        }
        if (Long.class == 0) {
            // goto LABEL_176;
        }
        if (self.longValue == 0) {
            // goto LABEL_176;
        }
        if (arg0[3] == 0) {
            // goto LABEL_173;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_176;
        }
        if (arg0 == 0) {
            // label LABEL_173:
            // label LABEL_174:
            // goto LABEL_176;
        }
        if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
            // goto LABEL_3;
        }
        if (wX.class == 0) {
            // goto LABEL_176;
        }
        if ((arg0[2] instanceof wX) == 0) {
            // label LABEL_77:
            // label LABEL_78:
            // goto LABEL_174;
        }
        if (WH.class == 0) {
            // goto LABEL_176;
        }
        if (WH.a == 0) {
            // goto LABEL_176;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_176;
        }
        v25 = WH.a ^ (*(arg0 + 1));
        if (((int)(NativeSupport.raw(61287, v226))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_176;
            }
            if (lookup == 0) {
                // goto LABEL_176;
            }
            v227 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_176;
            }
            if (CallSite.class == 0) {
                // goto LABEL_176;
            }
            if (Class.class == 0) {
                // goto LABEL_176;
            }
            v73 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_176;
            }
            v76 = env;
            NativeSupport.raw(a1, v73, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_176;
            }
            v73[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_176;
            }
            v73[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_176;
            }
            v81 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_176;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_176;
            }
            if (self.findStatic == 0) {
                // goto LABEL_176;
            }
            v227.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_176;
            }
            if (Boolean.class == 0) {
                // goto LABEL_176;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_176;
            }
            if (Class.class == 0) {
                // goto LABEL_176;
            }
            v230 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_176;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_176;
            }
            v230[0] = Long.TYPE;
            v230[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_176;
            }
            v94 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_176;
            }
            if (Object.class == 0) {
                // goto LABEL_176;
            }
            v96 = new Object[3];
            v96[0] = v227;
            v96[1] = "\u00cd";
            v98 = env;
            NativeSupport.raw(a1, v96, 2, v94);
            if (InternalUtil.class == 0) {
                // goto LABEL_176;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_176;
            }
            v226 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_176;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_176;
            }
            v226 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_176;
            }
            v103 = NewGlobalRef(v226);
            v226 = sub_46EF4360ED20(a1, 61287, v103);
        }
        if (Object.class == 0) {
            // goto LABEL_176;
        }
        v27 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_176;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_176;
        }
        v33 = Long.valueOf();
        v34 = env;
        NativeSupport.raw(a1, v27, 0, v33);
        if (NativeSupport.hasException()) {
            // goto LABEL_176;
        }
        v35 = Long.valueOf();
        v27[1] = v35;
        if (NativeSupport.hasException()) {
            // goto LABEL_176;
        }
        // label LABEL_176:
        if (0 != 0) {
            PopLocalFrame(0);
        }
        return 0;
        v227 = 0x618493866A4D794C;
        if (arg0[1] == 0) {
            // goto LABEL_173;
        }
        v231 = arg0[1].length;
        if (((int)arg0[1].length) > 0) {
            v240 = v25 ^ 0x3CA674287B87;
            if (v25 <= 0) {
                v41 = -(v25 != 0);
            }
            v233 = v41;
            do {
                if (arg0[1] == 0) {
                    // goto LABEL_173;
                }
                v50 = arg0[1].length;
                if ((((int)0) >= v50) || (((int)0) < 0)) {
                    // goto LABEL_3;
                }
                v51 = GetPrimitiveArrayCritical(arg0[1], 0);
                ReleasePrimitiveArrayCritical(arg0[1], v51, 2);
                if (((int)v227) == 0) {
                    // goto LABEL_74;
                }
                v230 = *(v51 + (4 * ((int)0)));
                if (v25 > 0) {
                    if (Object.class == 0) {
                        // goto LABEL_109;
                    }
                    // goto LABEL_109;
                    v225 = 3;
                    if (arg0[2] == 0) {
                        // goto LABEL_107;
                    }
                    arg0[2][0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_109;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_109;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_109;
                    }
                    v59 = env;
                    if (Integer.valueOf == 0) {
                        // goto LABEL_133;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_109;
                    }
                    v60 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack+4);
                    if (v230 == 0) {
                        // goto LABEL_107;
                    }
                    v230[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_109;
                    }
                    if (arg0[0] == 0) {
                        // label LABEL_107:
                        v105 = env;
                        if (NullPointerException.class != 0) {
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // label LABEL_109:
                            v106 = NativeSupport.exceptionOccurred();
                        } else {
                            v106 = NativeSupport.raw(a1);
                        }
                        // label LABEL_110:
                        v109 = env;
                        if (Pl.class != 0) {
                            if ((NativeSupport.raw(a1, v106, Pl.class)) == 0) {
                                v125 = v106 instanceof Pl;
                                // goto LABEL_159;
                            }
                            if (((int)(NativeSupport.raw(61291, v226))) != 0) {
                                // goto LABEL_113;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_132;
                            }
                            if (lookup == 0) {
                                // goto LABEL_132;
                            }
                            v127 = Object.lookup();
                            // goto LABEL_132;
                            v112 = env;
                            if (Class.class == 0) {
                                // goto LABEL_156;
                            }
                            v130 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v112 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_156;
                            }
                            NativeSupport.raw(a1, v130, 0, MethodHandles.Lookup.class);
                            v112 = env;
                            if (String.class == 0) {
                                // goto LABEL_156;
                            }
                            NativeSupport.raw(a1, v130, 1, String.class);
                            v112 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_156;
                            }
                            NativeSupport.raw(a1, v130, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_132;
                            }
                            v137 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_132;
                            }
                            // goto LABEL_132;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_132;
                            }
                            v139 = env;
                            if (self.findStatic == 0) {
                                v128 = NativeSupport.raw(a1);
                                // goto LABEL_157;
                            }
                            v219 = NativeSupport.raw(a1, aBxes);
                            v127.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_132;
                            }
                            v145 = env;
                            if (Class.class == 0) {
                                // goto LABEL_222;
                            }
                            v146 = NativeSupport.raw(a1, 3, Class.class, 0, v219, v137);
                            v145 = env;
                            if (Object.class == 0) {
                                // goto LABEL_222;
                            }
                            NativeSupport.raw(a1, v146, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_155;
                            }
                            v151 = env;
                            if (Long.TYPE != 0) {
                                v153 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v146[1] = v153;
                                v146[2] = Long.TYPE;
                                // label LABEL_155:
                                // goto LABEL_223;
                                v145 = env;
                                v209 = NativeSupport.raw(a1, 3, Object.class, 0, v146);
                                v209[0] = v127;
                                v209[1] = "\u00cd";
                                v209[2] = v156;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_155;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_155;
                                }
                                v226 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_155;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_155;
                                }
                                v226 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_155;
                                }
                                v215 = NewGlobalRef(v226);
                                v226 = sub_46EF4360ED20(a1, 61291, v215);
                                // label LABEL_113:
                                v112 = env;
                                v113 = NativeSupport.raw(a1, 3, Object.class, 0);
                                v113[0] = v106;
                                v119 = Long.valueOf();
                                v113[1] = v119;
                                v120 = Long.valueOf();
                                v113[2] = v120;
                                v124 = InternalUtil.invokeSpread();
                                if (v124 != 0) {
                                    Throw();
                                    // goto LABEL_132;
                                }
                                v207 = env;
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // goto LABEL_132;
                                v128 = NativeSupport.raw(a1);
                                // label LABEL_157:
                                v159 = env;
                                if (Pl.class != 0) {
                                    v125 = NativeSupport.raw(a1, v128, Pl.class);
                                    // label LABEL_159:
                                    if (v125 != 0) {
                                        // goto LABEL_161;
                                    }
                                } else {
                                    NativeSupport.raw(a1);
                                }
                                // label LABEL_208:
                                Throw(v128);
                                // goto LABEL_176;
                                // label LABEL_132:
                                v128 = NativeSupport.exceptionOccurred();
                                // goto LABEL_157;
                                // label LABEL_156:
                                v128 = NativeSupport.raw(a1);
                                // goto LABEL_157;
                                // label LABEL_222:
                                v157 = NativeSupport.raw(a1);
                            } else {
                                v157 = NativeSupport.raw(a1);
                            }
                            // label LABEL_223:
                            if ((v157 instanceof Pl) != 0) {
                                // label LABEL_161:
                                if (((int)(NativeSupport.raw(61294, v226))) != 0) {
                                    // label LABEL_162:
                                    v161 = new Object[3];
                                    v161[0] = v157;
                                    v166 = Long.valueOf();
                                    v161[1] = v166;
                                    v167 = Long.valueOf();
                                    v161[2] = v167;
                                    v171 = InternalUtil.invokeSpread();
                                    if (v171 == 0) {
                                        // goto LABEL_173;
                                    }
                                    Throw();
                                } else {
                                    v174 = Object.lookup();
                                    v176 = new Class[3];
                                    v176[0] = MethodHandles.Lookup.class;
                                    v176[1] = String.class;
                                    v176[2] = MethodType.class;
                                    v183 = MethodType.methodType();
                                    v174.findStatic();
                                    v188 = new Class[3];
                                    v188[0] = Object.class;
                                    v188[1] = Long.TYPE;
                                    v188[2] = Long.TYPE;
                                    v197 = MethodType.methodType();
                                    v199 = new Object[3];
                                    v199[0] = v174;
                                    v199[1] = "\u00cd";
                                    v199[2] = v197;
                                    v226 = InternalUtil.invokeMethodHandle();
                                    v226 = InternalUtil.spreadOf();
                                    v205 = NewGlobalRef(v226);
                                    v226 = sub_46EF4360ED20(a1, 61294, v205);
                                    // goto LABEL_162;
                                }
                            } else {
                                Throw(v157);
                            }
                            // goto LABEL_176;
                            v107 = NativeSupport.exceptionOccurred();
                        } else {
                            NativeSupport.raw(a1);
                        }
                        // goto LABEL_208;
                    }
                    arg0[0][0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_109;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_109;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_109;
                    }
                    v59 = env;
                    if (Long.valueOf == 0) {
                        // goto LABEL_133;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_109;
                    }
                    v66 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
                    v171[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_109;
                    }
                    if (WH.class == 0) {
                        // goto LABEL_109;
                    }
                    if (WH.class == 0) {
                        // goto LABEL_109;
                    }
                    v59 = env;
                    if (WH.M == 0) {
                        // label LABEL_133:
                        v106 = NativeSupport.raw(a1);
                        // goto LABEL_110;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_109;
                    }
                    if (((int)(NativeSupport.raw(a1, WH.class, WH.M, stack))) != 0) {
                        if (0 != 0) {
                            // goto LABEL_75;
                        }
                        return 0;
                    }
                    ++v49;
                }
                if (0 >= 0xFF) {
                } else {
                    ++v45;
                }
            } while (0 < ((int)v231));
        }
        // label LABEL_74:
        if (0 != 0) {
            // label LABEL_75:
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef42162e30  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean M(Object[] arg0) {
            byte v14;
            byte v19;
            int v21;
            long v26;
            long v31;
            long v32;
            long v36;
            byte v38;
            long v40;
            long v41;
            long v45;
            long v51;
            long v52;
            long v56;
            byte v58;
            long v60;
            long v64;
            long v69;
            long v70;
            long v74;
            long v77;
            long v82;
            long v83;
            long v86;
            long v89;
            long v94;
            long v109;
            long v111;
            long v116;
            long v118;
            long v119;
            long v121;
            long v123;
            long v126;
            long v131;
            long v141;
            long v144;
            long v153;
            long v155;
            long v161;
            long v163;
            long v169;
            long v173;
            long v178;
            long v180;
            long v185;
            long v190;
            long v194;
            long v196;
            long v202;
            long v313;
            long v316;
            long v322;
            long v329;
            long v332;
            long v341;
            long v343;
            long v347;
            long v359;
            long v363;
            long v369;
            long v380;
            long v390;
            long v392;
            long v396;
            long v398;
            long v402;
            long v407;
            long v408;
            long v411;
            long v415;
            long v421;
            long v431;
            long v440;
            long v442;
            long v446;
            long v448;
            long v453;
            long v454;
            long v457;
            long v461;
            long v467;
            long v478;
            long v488;
            long v490;
            long v494;
            long v496;
            long v501;
            long v506;
            long v507;
            long v510;
            long v513;
            long v515;
            long v521;
            long v528;
            long v537;
            long v539;
            long v543;
            long v545;
            long v551;
            long v552;
            long v556;
            long v576;
            long v577;
            long v578;
            long v579;
            long v580;
            long v581;
            long v582;
            long v583;

        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_228;
        }
        if ((arg0[1] instanceof Mc) == 0) {
            // goto LABEL_80;
        }
        if (arg0.length <= 3) {
            // goto LABEL_3;
        }
        if ((arg0[3] instanceof wX) == 0) {
            // label LABEL_80:
            // label LABEL_81:
            // goto LABEL_228;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v14 = arg0[0] instanceof Long;
        if (v14 == 0) {
            // goto LABEL_82;
        }
        if (arg0[0] == 0) {
            // goto LABEL_227;
        }
        arg0[0].longValue();
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        v19 = arg0[2] instanceof Integer;
        if (v19 == 0) {
            // label LABEL_82:
            // goto LABEL_81;
        }
        if (arg0[2] == 0) {
            // goto LABEL_227;
        }
        v21 = arg0[2].intValue();
        if (((int)(NativeSupport.raw(61308, v576))) == 0) {
            v578 = Object.lookup();
            return false;
            v86 = new Class[3];
            v89 = env;
            NativeSupport.raw(a1, v86, 0, MethodHandles.Lookup.class);
            v86[1] = String.class;
            v86[2] = MethodType.class;
            v94 = MethodType.methodType();
            v578.findStatic();
            v580 = new Class[2];
            v580[0] = Long.TYPE;
            v580[1] = Long.TYPE;
            v109 = MethodType.methodType();
            v111 = new Object[3];
            v111[0] = v578;
            v111[1] = "\u00cd";
            v111[2] = v109;
            v576 = InternalUtil.invokeMethodHandle();
            v576 = InternalUtil.spreadOf();
            v116 = NewGlobalRef(v576);
            v576 = sub_46EF4360ED20(a1, 61308, v116);
        }
        v26 = new Object[2];
        v31 = Long.valueOf();
        v26[0] = v31;
        v32 = Long.valueOf();
        v26[1] = v32;
        v36 = InternalUtil.invokeSpread();
        v38 = v36.booleanValue();
        v579 = v21;
        if (v38 == 0) {
            // goto LABEL_58;
        }
        if (((int)(NativeSupport.raw(61310, v576))) != 0) {
            // goto LABEL_40;
        }
        if (Object.class == 0) {
            // goto LABEL_113;
        }
        if (lookup == 0) {
            // goto LABEL_113;
        }
        v118 = Object.lookup();
        // goto LABEL_113;
        v40 = env;
        if (Class.class == 0) {
            // goto LABEL_171;
        }
        v163 = NativeSupport.raw(a1, 3, Class.class, 0);
        v40 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_171;
        }
        NativeSupport.raw(a1, v163, 0, MethodHandles.Lookup.class);
        v40 = env;
        if (String.class == 0) {
            // goto LABEL_171;
        }
        NativeSupport.raw(a1, v163, 1, String.class);
        v40 = env;
        if (MethodType.class == 0) {
            // goto LABEL_171;
        }
        NativeSupport.raw(a1, v163, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_113;
        }
        v169 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_113;
        }
        if (WH.class == 0) {
            // goto LABEL_113;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_113;
        }
        v173 = env;
        if (self.findStatic == 0) {
            v119 = NativeSupport.raw(a1);
            // goto LABEL_172;
        }
        NativeSupport.raw(a1, aBxes);
        v577 = v118.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_113;
        }
        if (Boolean.class == 0) {
            // goto LABEL_113;
        }
        v178 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_269;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v40 = env;
        if (Class.class == 0) {
            // goto LABEL_171;
        }
        v180 = NativeSupport.raw(a1, 4, Class.class, 0);
        v40 = env;
        if (Object.class == 0) {
            // goto LABEL_171;
        }
        NativeSupport.raw(a1, v180, 0, Object.class);
        if (Integer.class == 0) {
            // label LABEL_113:
            v119 = NativeSupport.exceptionOccurred();
            // goto LABEL_172;
        }
        v178 = env;
        v185 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v180[1] = v185;
        if (Long.class == 0) {
            // goto LABEL_113;
        }
        v178 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_269;
        }
        v190 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v180[2] = v190;
        v180[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_113;
        }
        v194 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_113;
        }
        v40 = env;
        if (Object.class == 0) {
            // goto LABEL_171;
        }
        v196 = NativeSupport.raw(a1, 3, Object.class, 0, v180, v169);
        v196[0] = v118;
        v196[1] = "\u00fe";
        v196[2] = v194;
        if (InternalUtil.class == 0) {
            // goto LABEL_113;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_113;
        }
        v576 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_113;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_113;
        }
        v576 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_113;
        }
        v202 = NewGlobalRef(v576);
        v576 = sub_46EF4360ED20(a1, 61310, v202);
        // label LABEL_40:
        v40 = env;
        if (Object.class == 0) {
            // label LABEL_171:
            v119 = NativeSupport.raw(a1);
            // goto LABEL_172;
        }
        v41 = NativeSupport.raw(a1, 4, Object.class, 0);
        v41[0] = arg0[1];
        if (Integer.class == 0) {
            // goto LABEL_113;
        }
        if (Integer.class == 0) {
            // goto LABEL_113;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_113;
        }
        v45 = Integer.valueOf();
        v41[1] = v45;
        if (NativeSupport.hasException()) {
            // goto LABEL_113;
        }
        if (Long.class == 0) {
            // goto LABEL_113;
        }
        if (Long.class == 0) {
            // goto LABEL_113;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_113;
        }
        v51 = Long.valueOf();
        v41[2] = v51;
        if (NativeSupport.hasException()) {
            // goto LABEL_113;
        }
        v52 = Long.valueOf();
        v41[3] = v52;
        if (NativeSupport.hasException()) {
            // goto LABEL_113;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_113;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_113;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_113;
        }
        v56 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_113;
        }
        if (Boolean.class == 0) {
            // goto LABEL_113;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_113;
        }
        v58 = v56.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_113;
        }
        if (v58 == 0) {
            return false;
        }
        // label LABEL_58:
        if (((int)(NativeSupport.raw(61321, v576))) == 0) {
            v121 = Object.lookup();
            return false;
            v123 = new Class[3];
            v126 = env;
            NativeSupport.raw(a1, v123, 0, MethodHandles.Lookup.class);
            v123[1] = String.class;
            v123[2] = MethodType.class;
            v131 = MethodType.methodType();
            v577 = v121.findStatic();
            v141 = new Class[4];
            v141[0] = Object.class;
            v144 = env;
            NativeSupport.raw(a1, v141, 1, Integer.TYPE);
            v141[2] = Long.TYPE;
            v141[3] = Long.TYPE;
            v153 = MethodType.methodType();
            v155 = new Object[3];
            v155[0] = v121;
            v155[1] = "\u00fe";
            v155[2] = v153;
            v576 = InternalUtil.invokeMethodHandle();
            v576 = InternalUtil.spreadOf();
            v161 = NewGlobalRef(v576);
            v576 = sub_46EF4360ED20(a1, 61321, v161);
        }
        v60 = new Object[4];
        v60[0] = arg0[1];
        v64 = Integer.valueOf();
        v60[1] = v64;
        v69 = Long.valueOf();
        v60[2] = v69;
        v70 = Long.valueOf();
        v60[3] = v70;
        v74 = InternalUtil.invokeSpread();
        v578 = v74.intValue();
        if (((int)(NativeSupport.raw(61322, v576))) == 0) {
            v577 = Object.lookup();
            return false;
            v313 = new Class[3];
            v316 = env;
            NativeSupport.raw(a1, v313, 0, MethodHandles.Lookup.class);
            v313[1] = String.class;
            v313[2] = MethodType.class;
            v322 = MethodType.methodType();
            v580 = v577.findStatic();
            v329 = new Class[3];
            v332 = env;
            NativeSupport.raw(a1, v329, 0, Object.class);
            v329[1] = Long.TYPE;
            v329[2] = Long.TYPE;
            v341 = MethodType.methodType();
            v343 = new Object[3];
            v343[0] = v577;
            v343[1] = "\u00fe";
            v343[2] = v341;
            v576 = InternalUtil.invokeMethodHandle();
            v576 = InternalUtil.spreadOf();
            v347 = NewGlobalRef(v576);
            v576 = sub_46EF4360ED20(a1, 61322, v347);
        }
        v77 = new Object[3];
        v77[0] = arg0[3];
        v82 = Long.valueOf();
        v77[1] = v82;
        v83 = Long.valueOf();
        v77[2] = v83;
        v359 = InternalUtil.invokeSpread();
        v580 = v359.intValue();
        if (((int)(NativeSupport.raw(61323, v576))) == 0) {
            v581 = Object.lookup();
            return false;
            v363 = new Class[3];
            v363[0] = MethodHandles.Lookup.class;
            v363[1] = String.class;
            v363[2] = MethodType.class;
            v369 = MethodType.methodType();
            v581 = v581.findStatic();
            v380 = new Class[4];
            v380[0] = Object.class;
            v380[1] = Integer.TYPE;
            v380[2] = Long.TYPE;
            v380[3] = Long.TYPE;
            v390 = MethodType.methodType();
            v392 = new Object[3];
            v392[0] = v581;
            v392[1] = "\u00fe";
            v392[2] = v390;
            v576 = InternalUtil.invokeMethodHandle();
            v576 = InternalUtil.spreadOf();
            v396 = NewGlobalRef(v576);
            v576 = sub_46EF4360ED20(a1, 61323, v396);
        }
        v398 = new Object[4];
        v398[0] = arg0[1];
        v402 = Integer.valueOf();
        v398[1] = v402;
        v407 = Long.valueOf();
        v398[2] = v407;
        v408 = Long.valueOf();
        v398[3] = v408;
        v411 = InternalUtil.invokeSpread();
        v581 = v411.intValue();
        if (((int)(NativeSupport.raw(61325, v576))) == 0) {
            v583 = Object.lookup();
            return false;
            v415 = new Class[3];
            v415[0] = MethodHandles.Lookup.class;
            v415[1] = String.class;
            v415[2] = MethodType.class;
            v421 = MethodType.methodType();
            v583 = v583.findStatic();
            v431 = new Class[3];
            v431[0] = Object.class;
            v431[1] = Long.TYPE;
            v431[2] = Long.TYPE;
            v440 = MethodType.methodType();
            v442 = new Object[3];
            v442[0] = v583;
            v442[1] = "\u00fe";
            v442[2] = v440;
            v576 = InternalUtil.invokeMethodHandle();
            v576 = InternalUtil.spreadOf();
            v446 = NewGlobalRef(v576);
            v576 = sub_46EF4360ED20(a1, 61325, v446);
        }
        v448 = new Object[3];
        v448[0] = arg0[3];
        v453 = Long.valueOf();
        v448[1] = v453;
        v454 = Long.valueOf();
        v448[2] = v454;
        v457 = InternalUtil.invokeSpread();
        v583 = v457.intValue();
        if (((int)(NativeSupport.raw(61328, v576))) == 0) {
            v582 = Object.lookup();
            return false;
            v461 = new Class[3];
            v461[0] = MethodHandles.Lookup.class;
            v461[1] = String.class;
            v461[2] = MethodType.class;
            v467 = MethodType.methodType();
            v582 = v582.findStatic();
            v478 = new Class[4];
            v478[0] = Object.class;
            v478[1] = Integer.TYPE;
            v478[2] = Long.TYPE;
            v478[3] = Long.TYPE;
            v488 = MethodType.methodType();
            v490 = new Object[3];
            v490[0] = v582;
            v490[1] = "\u00fe";
            v490[2] = v488;
            v576 = InternalUtil.invokeMethodHandle();
            v576 = InternalUtil.spreadOf();
            v494 = NewGlobalRef(v576);
            v576 = sub_46EF4360ED20(a1, 61328, v494);
        }
        v496 = new Object[4];
        v496[0] = arg0[1];
        v501 = Integer.valueOf();
        v496[1] = v501;
        v506 = Long.valueOf();
        v496[2] = v506;
        v507 = Long.valueOf();
        v496[3] = v507;
        v510 = InternalUtil.invokeSpread();
        v577 = v510.intValue();
        if (((int)(NativeSupport.raw(61330, v576))) == 0) {
            v513 = Object.lookup();
            return false;
            v515 = new Class[3];
            v515[0] = MethodHandles.Lookup.class;
            v515[1] = String.class;
            v515[2] = MethodType.class;
            v521 = MethodType.methodType();
            return false;
            v582 = v513.findStatic();
            v528 = new Class[3];
            v528[0] = Object.class;
            v528[1] = Long.TYPE;
            v528[2] = Long.TYPE;
            v537 = MethodType.methodType();
            v539 = new Object[3];
            v539[0] = v513;
            v539[1] = "\u00fe";
            v539[2] = v537;
            v576 = InternalUtil.invokeMethodHandle();
            v576 = InternalUtil.spreadOf();
            v543 = NewGlobalRef(v576);
            v576 = sub_46EF4360ED20(a1, 61330, v543);
        }
        v545 = new Object[3];
        v545[0] = arg0[3];
        v551 = Long.valueOf();
        v545[1] = v551;
        v552 = Long.valueOf();
        v545[2] = v552;
        v556 = InternalUtil.invokeSpread();
        v556.intValue();
    }

    // native EA: 0x46ef42169350  (([Ljava/lang/Object;)La/kj;)
    // lift confidence: low
    private kj h(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x3, CallBooleanMethodA x1, CallNonvirtualVoidMethodA x2, CallStaticObjectMethodA x6, CallStaticVoidMethodA x1, CallVoidMethodA x1, ExceptionCheck x188, GetArrayLength x4, GetObjectArrayElement x4, GetObjectField x2, GetStaticLongField x1, GetStaticObjectField x54, IsInstanceOf x4, NewGlobalRef x15, NewObjectArray x61, NewStringUTF x30, PopLocalFrame x2, SetIntField x1, SetObjectArrayEl
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef42173d50  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef42173d60  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0xE27;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (WH.d == 0) {
            // goto LABEL_206;
        }
        v158 = WH.d.get(v9);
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
        if (WH.c == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= WH.c.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(WH.c, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(WH.c, v40, 2);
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
        if (WH.e == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = WH.e.get(v158);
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
            if (((int)(NativeSupport.raw(61340, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 61340, v119);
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
            if (((int)(NativeSupport.raw(61342, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 61342, v125);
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
                        if (((int)(NativeSupport.raw(61343, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x480057002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 61343, v155);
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
            if (WH.class == 0) {
                // goto LABEL_185;
            }
            if (WH.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (WH.e == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, WH.class, WH.e);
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
        if (WH.d == 0) {
            // goto LABEL_206;
        }
        v158 = WH.d.putIfAbsent(v9);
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

    // native EA: 0x46ef42176040  ((IJIIJ)I)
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

    // native EA: 0x46ef42176110  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = WH.a(v73);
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

    // native EA: 0x46ef42176d10  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (WH.class == 0) {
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
        if (((int)(NativeSupport.raw(61349, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 61349, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(61350, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 61350, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(61351, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 61351, v86);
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

    // native EA: 0x46ef42177f80  ((JJ)I)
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
        if (WH.class == 0) {
            // goto LABEL_138;
        }
        if (WH.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (WH.h == 0) {
            // goto LABEL_135;
        }
        if (v6 >= WH.h.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (WH.h[0] != 0) {
            // goto LABEL_7;
        }
        if (WH.class == 0) {
            // goto LABEL_138;
        }
        if (WH.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (WH.f == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= WH.f.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((WH.f[0] != 0) && ((WH.f[0] instanceof String) != 0)) {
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
                    v62 = ((-27) + ((v5 >> 35) & 0x7F)) + ((((-27) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = WH.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (WH.f[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = WH.f[0].toCharArray();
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
                        if (WH.class == 0) {
                            break;
                        }
                        if (WH.h == 0) {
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
                        if (WH.h == 0) {
                            // goto LABEL_135;
                        }
                        WH.h[(int)v6] = v50;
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

    // native EA: 0x46ef42178e40  (()V)
    // lift confidence: low
    private static void a() {
            long v38;
            long v40;
            long v42;
            long v44;
            long v45;
            long v47;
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
            long v83;
            long v85;
            long v87;
            long v89;
            long v98;
            long v100;
            long v102;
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
            long v280;
            long v281;
            long v282;
            long v283;
            long v284;
            long v285;
            long v286;
            long v287;
            long v288;
            long v289;
            long v290;
            long v291;
            long v292;
            long v293;
            long v294;
            long v295;
            long v296;
            long v297;
            long v298;
            long v299;
            long v300;
            long v301;
            long v302;
            long v303;
            long v304;
            long v305;
            long v306;
            long v307;
            long v308;
            long v309;
            long v310;
            long v311;
            long v312;
            long v313;
            long v314;
            long v315;
            long v316;
            Object[] v389 = new Object[4];
            Object[] v392 = new Object[3];
            Object[] v394 = new Object[3];
            Object[] v396 = new Object[4];
            Object[] v398 = new Object[4];
            Object[] v400 = new Object[5];
            Object[] v403 = new Object[5];
            Object[] v406 = new Object[6];
            Object[] v408 = new Object[6];
            Object[] v410 = new Object[8];
            Object[] v413 = new Object[8];
            Object[] v416 = new Object[8];
            Object[] v419 = new Object[8];
            Object[] v422 = new Object[8];
            Object[] v425 = new Object[8];
            Object[] v428 = new Object[8];
            Object[] v431 = new Object[8];
            Object[] v434 = new Object[8];
            Object[] v437 = new Object[8];
            Object[] v440 = new Object[8];
            Object[] v443 = new Object[8];
            Object[] v446 = new Object[8];
            Object[] v449 = new Object[8];
            Object[] v452 = new Object[8];
            Object[] v455 = new Object[8];
            Object[] v458 = new Object[8];
            Object[] v461 = new Object[8];
            Object[] v464 = new Object[4];
            Object[] v465 = new Object[4];
            Object[] v466 = new Object[6];
            Object[] v467 = new Object[6];
            Object[] v468 = new Object[6];
            Object[] v469 = new Object[6];
            Object[] v470 = new Object[6];
            Object[] v471 = new Object[6];
            Object[] v472 = new Object[6];
            Object[] v473 = new Object[14];
            Object[] v475 = new Object[14];
            Object[] v477 = new Object[22];

        if (((int)(NativeSupport.raw(61358, v316))) != 0) {
            if (WH.f != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x3D007C00050050);
            v316 = v38.intern();
            v40 = NewGlobalRef(v316);
            v316 = sub_46EF4360ED20(env, 61358, v40);
            if (WH.f != 0) {
                // label LABEL_7:
                WH.f[0] = v316;
                WH.f[1] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(61360, v315))) != 0) {
                    if (WH.h != 0) {
                        // goto LABEL_17;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v42 = NativeSupport.newString(stack);
                    v315 = v42.intern();
                    v44 = NewGlobalRef(v315);
                    v315 = sub_46EF4360ED20(env, 61360, v44);
                    if (WH.h != 0) {
                        // label LABEL_17:
                        WH.h[1] = v315;
                        if (((int)(NativeSupport.raw(61362, v314))) != 0) {
                        } else {
                            __rdtsc();
                            v45 = NativeSupport.newString(&0x2A003F006D006E);
                            v314 = v45.intern();
                            v47 = NewGlobalRef(v314);
                            v314 = sub_46EF4360ED20(env, 61362, v47);
                        }
                        WH.f[2] = v314;
                        if (((int)(NativeSupport.raw(61363, v313))) != 0) {
                        } else {
                            __rdtsc();
                            v48 = NativeSupport.newString(&0x720045003E006A);
                            v313 = v48.intern();
                            v50 = NewGlobalRef(v313);
                            v313 = sub_46EF4360ED20(env, 61363, v50);
                        }
                        WH.f[3] = v313;
                        if (((int)(NativeSupport.raw(61364, v312))) != 0) {
                        } else {
                            __rdtsc();
                            v51 = NativeSupport.newString(&0x71000000440007);
                            v312 = v51.intern();
                            v53 = NewGlobalRef(v312);
                            v312 = sub_46EF4360ED20(env, 61364, v53);
                        }
                        WH.f[4] = v312;
                        if (((int)(NativeSupport.raw(61365, v311))) != 0) {
                        } else {
                            __rdtsc();
                            v54 = NativeSupport.newString(&0x1D004C000C007F);
                            v311 = v54.intern();
                            v56 = NewGlobalRef(v311);
                            v311 = sub_46EF4360ED20(env, 61365, v56);
                        }
                        WH.f[5] = v311;
                        WH.f[6] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(61366, v310))) != 0) {
                            if (WH.h != 0) {
                                // goto LABEL_39;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v57 = NativeSupport.newString(stack);
                            v310 = v57.intern();
                            v59 = NewGlobalRef(v310);
                            v310 = sub_46EF4360ED20(env, 61366, v59);
                            if (WH.h != 0) {
                                // label LABEL_39:
                                WH.h[6] = v310;
                                if (((int)(NativeSupport.raw(61367, v309))) != 0) {
                                } else {
                                    __rdtsc();
                                    v60 = NativeSupport.newString(&0x21002E00670032);
                                    v309 = v60.intern();
                                    v62 = NewGlobalRef(v309);
                                    v309 = sub_46EF4360ED20(env, 61367, v62);
                                }
                                WH.f[7] = v309;
                                if (((int)(NativeSupport.raw(61368, v308))) != 0) {
                                } else {
                                    __rdtsc();
                                    v63 = NativeSupport.newString(&0x61005D00210007);
                                    v308 = v63.intern();
                                    v65 = NewGlobalRef(v308);
                                    v308 = sub_46EF4360ED20(env, 61368, v65);
                                }
                                WH.f[8] = v308;
                                if (((int)(NativeSupport.raw(61369, v307))) != 0) {
                                } else {
                                    __rdtsc();
                                    v66 = NativeSupport.newString(&0x5A004700720052);
                                    v307 = v66.intern();
                                    v68 = NewGlobalRef(v307);
                                    v307 = sub_46EF4360ED20(env, 61369, v68);
                                }
                                WH.f[9] = v307;
                                WH.f[10] = Long.TYPE;
                                if (((int)(NativeSupport.raw(61370, v306))) != 0) {
                                    if (WH.h != 0) {
                                        // label LABEL_58:
                                        WH.h[10] = v306;
                                        if (((int)(NativeSupport.raw(61371, v305))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v72 = NativeSupport.newString(&0x62004700480042);
                                            v305 = v72.intern();
                                            v74 = NewGlobalRef(v305);
                                            v305 = sub_46EF4360ED20(env, 61371, v74);
                                        }
                                        WH.f[11] = v305;
                                        WH.f[12] = Void.TYPE;
                                        if (((int)(NativeSupport.raw(61372, v304))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v83 = NativeSupport.newString(stack);
                                            v304 = v83.intern();
                                            v85 = NewGlobalRef(v304);
                                            v304 = sub_46EF4360ED20(env, 61372, v85);
                                        }
                                        if (WH.h != 0) {
                                            WH.h[12] = v304;
                                            if (((int)(NativeSupport.raw(61373, v303))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v87 = NativeSupport.newString(&0x3700340009005F);
                                                v303 = v87.intern();
                                                v89 = NewGlobalRef(v303);
                                                v303 = sub_46EF4360ED20(env, 61373, v89);
                                            }
                                            WH.f[13] = v303;
                                            WH.f[14] = Double.TYPE;
                                            if (((int)(NativeSupport.raw(61374, v302))) == 0) {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v98 = NativeSupport.newString(stack);
                                                v302 = v98.intern();
                                                v100 = NewGlobalRef(v302);
                                                v302 = sub_46EF4360ED20(env, 61374, v100);
                                            }
                                            if (WH.h != 0) {
                                                WH.h[14] = v302;
                                                if (((int)(NativeSupport.raw(61375, v301))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v102 = NativeSupport.newString(&0x32007D00270068);
                                                    v301 = v102.intern();
                                                    v104 = NewGlobalRef(v301);
                                                    v301 = sub_46EF4360ED20(env, 61375, v104);
                                                }
                                                WH.f[15] = v301;
                                                if (((int)(NativeSupport.raw(61376, v300))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v106 = NativeSupport.newString(&0x31003D003D004F);
                                                    v300 = v106.intern();
                                                    v108 = NewGlobalRef(v300);
                                                    v300 = sub_46EF4360ED20(env, 61376, v108);
                                                }
                                                WH.f[16] = v300;
                                                if (((int)(NativeSupport.raw(61377, v299))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v110 = NativeSupport.newString(stack);
                                                    v299 = v110.intern();
                                                    v112 = NewGlobalRef(v299);
                                                    v299 = sub_46EF4360ED20(env, 61377, v112);
                                                }
                                                WH.f[17] = v299;
                                                if (((int)(NativeSupport.raw(61379, v298))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v114 = NativeSupport.newString(&0x3B000A00050075);
                                                    v298 = v114.intern();
                                                    v116 = NewGlobalRef(v298);
                                                    v298 = sub_46EF4360ED20(env, 61379, v116);
                                                }
                                                WH.f[18] = v298;
                                                if (((int)(NativeSupport.raw(61381, v297))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v118 = NativeSupport.newString(&0x2500460011006A);
                                                    v297 = v118.intern();
                                                    v120 = NewGlobalRef(v297);
                                                    v297 = sub_46EF4360ED20(env, 61381, v120);
                                                }
                                                WH.f[19] = v297;
                                                if (((int)(NativeSupport.raw(61382, v296))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v122 = NativeSupport.newString(&0x3E00200050006C);
                                                    v296 = v122.intern();
                                                    v124 = NewGlobalRef(v296);
                                                    v296 = sub_46EF4360ED20(env, 61382, v124);
                                                }
                                                WH.f[20] = v296;
                                                if (((int)(NativeSupport.raw(61383, v295))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v126 = NativeSupport.newString(&0x60006007A000B);
                                                    v295 = v126.intern();
                                                    v128 = NewGlobalRef(v295);
                                                    v295 = sub_46EF4360ED20(env, 61383, v128);
                                                }
                                                WH.f[21] = v295;
                                                if (((int)(NativeSupport.raw(61384, v294))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v130 = NativeSupport.newString(stack);
                                                    v294 = v130.intern();
                                                    v132 = NewGlobalRef(v294);
                                                    v294 = sub_46EF4360ED20(env, 61384, v132);
                                                }
                                                WH.f[22] = v294;
                                                if (((int)(NativeSupport.raw(61385, v293))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v134 = NativeSupport.newString(stack);
                                                    v293 = v134.intern();
                                                    v136 = NewGlobalRef(v293);
                                                    v293 = sub_46EF4360ED20(env, 61385, v136);
                                                }
                                                WH.f[23] = v293;
                                                if (((int)(NativeSupport.raw(61386, v292))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v138 = NativeSupport.newString(stack);
                                                    v292 = v138.intern();
                                                    v140 = NewGlobalRef(v292);
                                                    v292 = sub_46EF4360ED20(env, 61386, v140);
                                                }
                                                WH.f[24] = v292;
                                                if (((int)(NativeSupport.raw(61387, v291))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v142 = NativeSupport.newString(stack);
                                                    v291 = v142.intern();
                                                    v144 = NewGlobalRef(v291);
                                                    v291 = sub_46EF4360ED20(env, 61387, v144);
                                                }
                                                WH.f[25] = v291;
                                                if (((int)(NativeSupport.raw(61388, v290))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v146 = NativeSupport.newString(stack);
                                                    v290 = v146.intern();
                                                    v148 = NewGlobalRef(v290);
                                                    v290 = sub_46EF4360ED20(env, 61388, v148);
                                                }
                                                WH.f[26] = v290;
                                                if (((int)(NativeSupport.raw(61389, v289))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v150 = NativeSupport.newString(stack);
                                                    v289 = v150.intern();
                                                    v152 = NewGlobalRef(v289);
                                                    v289 = sub_46EF4360ED20(env, 61389, v152);
                                                }
                                                WH.f[27] = v289;
                                                if (((int)(NativeSupport.raw(61390, v288))) != 0) {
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
                                                    v154 = NativeSupport.newString(stack);
                                                    v288 = v154.intern();
                                                    v156 = NewGlobalRef(v288);
                                                    v288 = sub_46EF4360ED20(env, 61390, v156);
                                                }
                                                WH.f[28] = v288;
                                                if (((int)(NativeSupport.raw(61391, v287))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v158 = NativeSupport.newString(stack);
                                                    v287 = v158.intern();
                                                    v160 = NewGlobalRef(v287);
                                                    v287 = sub_46EF4360ED20(env, 61391, v160);
                                                }
                                                WH.f[29] = v287;
                                                if (((int)(NativeSupport.raw(61392, v286))) != 0) {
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
                                                    v162 = NativeSupport.newString(stack);
                                                    v286 = v162.intern();
                                                    v164 = NewGlobalRef(v286);
                                                    v286 = sub_46EF4360ED20(env, 61392, v164);
                                                }
                                                WH.f[30] = v286;
                                                if (((int)(NativeSupport.raw(61394, v285))) != 0) {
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
                                                    v166 = NativeSupport.newString(stack);
                                                    v285 = v166.intern();
                                                    v168 = NewGlobalRef(v285);
                                                    v285 = sub_46EF4360ED20(env, 61394, v168);
                                                }
                                                WH.f[31] = v285;
                                                if (((int)(NativeSupport.raw(61397, v284))) != 0) {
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
                                                    v170 = NativeSupport.newString(stack);
                                                    v284 = v170.intern();
                                                    v172 = NewGlobalRef(v284);
                                                    v284 = sub_46EF4360ED20(env, 61397, v172);
                                                }
                                                WH.f[32] = v284;
                                                if (((int)(NativeSupport.raw(61399, v283))) != 0) {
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
                                                    v174 = NativeSupport.newString(stack);
                                                    v283 = v174.intern();
                                                    v176 = NewGlobalRef(v283);
                                                    v283 = sub_46EF4360ED20(env, 61399, v176);
                                                }
                                                WH.f[33] = v283;
                                                if (((int)(NativeSupport.raw(61401, v282))) != 0) {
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
                                                    v178 = NativeSupport.newString(stack);
                                                    v282 = v178.intern();
                                                    v180 = NewGlobalRef(v282);
                                                    v282 = sub_46EF4360ED20(env, 61401, v180);
                                                }
                                                WH.f[34] = v282;
                                                if (((int)(NativeSupport.raw(61402, v281))) != 0) {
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
                                                    v182 = NativeSupport.newString(stack);
                                                    v281 = v182.intern();
                                                    v184 = NewGlobalRef(v281);
                                                    v281 = sub_46EF4360ED20(env, 61402, v184);
                                                }
                                                WH.f[35] = v281;
                                                if (((int)(NativeSupport.raw(61403, v280))) != 0) {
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
                                                    v186 = NativeSupport.newString(stack);
                                                    v280 = v186.intern();
                                                    v188 = NewGlobalRef(v280);
                                                    v280 = sub_46EF4360ED20(env, 61403, v188);
                                                }
                                                WH.f[36] = v280;
                                                if (((int)(NativeSupport.raw(61404, v279))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v190 = NativeSupport.newString(stack);
                                                    v279 = v190.intern();
                                                    v192 = NewGlobalRef(v279);
                                                    v279 = sub_46EF4360ED20(env, 61404, v192);
                                                }
                                                WH.f[37] = v279;
                                                if (((int)(NativeSupport.raw(61407, v278))) != 0) {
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
                                                    v194 = NativeSupport.newString(stack);
                                                    v278 = v194.intern();
                                                    v196 = NewGlobalRef(v278);
                                                    v278 = sub_46EF4360ED20(env, 61407, v196);
                                                }
                                                WH.f[38] = v278;
                                                if (((int)(NativeSupport.raw(61412, v277))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v198 = NativeSupport.newString(stack);
                                                    v277 = v198.intern();
                                                    v200 = NewGlobalRef(v277);
                                                    v277 = sub_46EF4360ED20(env, 61412, v200);
                                                }
                                                WH.f[39] = v277;
                                                if (((int)(NativeSupport.raw(61413, v276))) != 0) {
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
                                                    v202 = NativeSupport.newString(stack);
                                                    v276 = v202.intern();
                                                    v204 = NewGlobalRef(v276);
                                                    v276 = sub_46EF4360ED20(env, 61413, v204);
                                                }
                                                WH.f[40] = v276;
                                                if (((int)(NativeSupport.raw(61414, v275))) != 0) {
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
                                                    v275 = v206.intern();
                                                    v208 = NewGlobalRef(v275);
                                                    v275 = sub_46EF4360ED20(env, 61414, v208);
                                                }
                                                WH.f[41] = v275;
                                                if (((int)(NativeSupport.raw(61415, v274))) != 0) {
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
                                                    v210 = NativeSupport.newString(stack);
                                                    v274 = v210.intern();
                                                    v212 = NewGlobalRef(v274);
                                                    v274 = sub_46EF4360ED20(env, 61415, v212);
                                                }
                                                WH.f[42] = v274;
                                                if (((int)(NativeSupport.raw(61416, v273))) != 0) {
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
                                                    v214 = NativeSupport.newString(stack);
                                                    v273 = v214.intern();
                                                    v216 = NewGlobalRef(v273);
                                                    v273 = sub_46EF4360ED20(env, 61416, v216);
                                                }
                                                WH.f[43] = v273;
                                                if (((int)(NativeSupport.raw(61419, v272))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v218 = NativeSupport.newString(stack);
                                                    v272 = v218.intern();
                                                    v220 = NewGlobalRef(v272);
                                                    v272 = sub_46EF4360ED20(env, 61419, v220);
                                                }
                                                WH.f[44] = v272;
                                                if (((int)(NativeSupport.raw(61423, v271))) != 0) {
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
                                                    v271 = v222.intern();
                                                    v224 = NewGlobalRef(v271);
                                                    v271 = sub_46EF4360ED20(env, 61423, v224);
                                                }
                                                WH.f[45] = v271;
                                                if (((int)(NativeSupport.raw(61426, v270))) != 0) {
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
                                                    v226 = NativeSupport.newString(stack);
                                                    v270 = v226.intern();
                                                    v228 = NewGlobalRef(v270);
                                                    v270 = sub_46EF4360ED20(env, 61426, v228);
                                                }
                                                WH.f[46] = v270;
                                                if (((int)(NativeSupport.raw(61428, v269))) != 0) {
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
                                                    v230 = NativeSupport.newString(stack);
                                                    v269 = v230.intern();
                                                    v232 = NewGlobalRef(v269);
                                                    v269 = sub_46EF4360ED20(env, 61428, v232);
                                                }
                                                WH.f[47] = v269;
                                                if (((int)(NativeSupport.raw(61430, v268))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v234 = NativeSupport.newString(stack);
                                                    v268 = v234.intern();
                                                    v236 = NewGlobalRef(v268);
                                                    v268 = sub_46EF4360ED20(env, 61430, v236);
                                                }
                                                WH.f[48] = v268;
                                                if (((int)(NativeSupport.raw(61432, v267))) != 0) {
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
                                                    v238 = NativeSupport.newString(stack);
                                                    v267 = v238.intern();
                                                    v240 = NewGlobalRef(v267);
                                                    v267 = sub_46EF4360ED20(env, 61432, v240);
                                                }
                                                WH.f[49] = v267;
                                                if (((int)(NativeSupport.raw(61435, v266))) != 0) {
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
                                                    v242 = NativeSupport.newString(stack);
                                                    v266 = v242.intern();
                                                    v244 = NewGlobalRef(v266);
                                                    v266 = sub_46EF4360ED20(env, 61435, v244);
                                                }
                                                WH.f[50] = v266;
                                                if (((int)(NativeSupport.raw(61438, v265))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v246 = NativeSupport.newString(stack);
                                                    v265 = v246.intern();
                                                    v248 = NewGlobalRef(v265);
                                                    v265 = sub_46EF4360ED20(env, 61438, v248);
                                                }
                                                WH.f[51] = v265;
                                                if (((int)(NativeSupport.raw(61440, v264))) != 0) {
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
                                                    v250 = NativeSupport.newString(stack);
                                                    v264 = v250.intern();
                                                    v252 = NewGlobalRef(v264);
                                                    v264 = sub_46EF4360ED20(env, 61440, v252);
                                                }
                                                WH.f[52] = v264;
                                                if (((int)(NativeSupport.raw(61443, v263))) != 0) {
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
                                                    v254 = NativeSupport.newString(stack);
                                                    v263 = v254.intern();
                                                    v256 = NewGlobalRef(v263);
                                                    v263 = sub_46EF4360ED20(env, 61443, v256);
                                                }
                                                WH.f[53] = v263;
                                                if (((int)(NativeSupport.raw(61446, v262))) != 0) {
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
                                                    v262 = v258.intern();
                                                    v260 = NewGlobalRef(v262);
                                                    v262 = sub_46EF4360ED20(env, 61446, v260);
                                                }
                                                WH.f[54] = v262;
                                                return;
                                            }
        }
                                        // label LABEL_158:
                                        return;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v69 = NativeSupport.newString(stack);
                                    v306 = v69.intern();
                                    v71 = NewGlobalRef(v306);
                                    v306 = sub_46EF4360ED20(env, 61370, v71);
                                    if (WH.h != 0) {
                                        // goto LABEL_58;
                                    }
                                }
                                // goto LABEL_158;
                            }
                        }
                        // goto LABEL_158;
                    }
                }
                // goto LABEL_158;
            }
        }
        // goto LABEL_158;
    }

    // native EA: 0x46ef4217f130  ((JJ)Ljava/lang/Class;)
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

        v53 = WH.a(arg0);
        v54 = v53;
        if (WH.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= WH.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((WH.f[0] == 0) || (v15 = WH.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((WH.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (WH.class == 0) {
            // goto LABEL_41;
        }
        if (WH.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (WH.h == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, WH.class, WH.h);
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
        if (WH.class == 0) {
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
        if (WH.class == 0) {
            // goto LABEL_41;
        }
        if (WH.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, WH.class, WH.f);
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

    // native EA: 0x46ef4217f910  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef4217fd90  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (WH.class == 0) {
            // goto LABEL_4;
        }
        if (WH.a == 0) {
            // goto LABEL_4;
        }
        v30 = WH.a(arg0);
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
                if (WH.class == 0) {
                    // goto LABEL_4;
                }
                if (WH.b == 0) {
                    // goto LABEL_4;
                }
                v30 = WH.b(v30);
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

    // native EA: 0x46ef42180170  ((JJ)Ljava/lang/reflect/Field;)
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

        if (WH.class == 0) {
            // goto LABEL_4;
        }
        if (WH.a == 0) {
            // goto LABEL_4;
        }
        v150 = WH.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (WH.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (WH.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= WH.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (WH.f[0] != 0) {
            v16 = WH.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (WH.h == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (WH.h == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < WH.h.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (WH.h[0] != 0) {
                        v150 = WH.h[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (WH.h[0] != 0) {
                            v150 = WH.h[0].substring(v151);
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
                            if (WH.class == 0) {
                                // goto LABEL_4;
                            }
                            if (WH.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = WH.b(v150);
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
                            if (WH.h[0] != 0) {
                                v150 = WH.h[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (WH.h[0] != 0) {
                                    v150 = WH.h[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (WH.h[0] != 0) {
                                        v150 = WH.h[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = WH.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (WH.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = WH.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (WH.f == 0) {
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
                                                if (WH.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                WH.f[(int)v151] = v124;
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
                                                        if (WH.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (WH.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = WH.b(v150);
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
                                            if (WH.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = WH.h[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(61378, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 61378, v94);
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
                                                if (((int)(NativeSupport.raw(61380, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 61380, v148);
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
                                            if (WH.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = WH.h[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = WH.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (WH.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (WH.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = WH.b(&0x5A051B0A3C0B5);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = WH.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (WH.class == 0) {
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
        v108 = WH.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (WH.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = WH.f[0].getKey();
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

    // native EA: 0x46ef42182150  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef421828d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (WH.class == 0) {
            // goto LABEL_4;
        }
        if (WH.a == 0) {
            // goto LABEL_4;
        }
        v37 = WH.a(arg0);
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
                if (WH.class == 0) {
                    // goto LABEL_4;
                }
                if (WH.b == 0) {
                    // goto LABEL_4;
                }
                v37 = WH.b(v37);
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

    // native EA: 0x46ef42182d30  ((JJ)Ljava/lang/reflect/Method;)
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

        if (WH.class == 0) {
            // goto LABEL_4;
        }
        if (WH.a == 0) {
            // goto LABEL_4;
        }
        v315 = WH.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (WH.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (WH.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= WH.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((WH.f[0] == 0) || (v16 = WH.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = WH.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (WH.f[0] != 0) {
                v315 = WH.f[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.h == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.h.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].substring(v316);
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
        if (WH.class == 0) {
            // goto LABEL_4;
        }
        if (WH.b == 0) {
            // goto LABEL_4;
        }
        v315 = WH.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.h[0].substring(v316);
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
                if (WH.class == 0) {
                    // goto LABEL_4;
                }
                if (WH.b == 0) {
                    // goto LABEL_4;
                }
                v315 = WH.b(v315);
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
        if (WH.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (WH.a == 0) {
                // goto LABEL_4;
            }
            v315 = WH.a(&AbstractMap.SimpleImmutableEntry.h[0]);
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
            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.h[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(61393, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 61393, v105);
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
            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.h[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = WH.b(&0x5A051B0A3C0B5);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.h[0].getInterfaces();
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
                            if (WH.class == 0) {
                                // goto LABEL_4;
                            }
                            if (WH.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = WH.b(v315);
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
                        if (WH.f == 0) {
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
                        if (WH.f == 0) {
                            // goto LABEL_289;
                        }
                        WH.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(61396, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 61396, v172);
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
                        if (((int)(NativeSupport.raw(61398, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 61398, v197);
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
                        if (WH.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = WH.f[0].getName();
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
                        if (WH.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = WH.f[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.h[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.h[0][0];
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
                                if (((int)(NativeSupport.raw(61400, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 61400, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.h[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.h[0].toString();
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
                        if (WH.class == 0) {
                            // goto LABEL_4;
                        }
                        if (WH.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = WH.b(&0x5A051B0A3C0B5);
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
            if (WH.class == 0) {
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

    // native EA: 0x46ef42186250  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
            if ((((int)v138) != 113) && (((int)v138) != 115)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 249) || (((int)v138) == 210)) {
            // label LABEL_11:
            if (WH.class == 0) {
                // goto LABEL_22;
            }
            if (WH.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (WH.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, WH.class, WH.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (WH.f == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, WH.class, WH.f);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (WH.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, WH.class, WH.a, arg4);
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
                        case 115:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 249:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 210:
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
        if (WH.class == 0) {
            // goto LABEL_22;
        }
        if (WH.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, WH.class, WH.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (WH.f == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, WH.class, WH.f);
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
        if (WH.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, WH.class, WH.a, arg4);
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
                                if (v138 == 205) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 254) {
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
        if (((int)(NativeSupport.raw(61408, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 61408, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(61410, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 61410, v110);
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
        if (((int)(NativeSupport.raw(61411, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 61411, v113);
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

    // native EA: 0x46ef42188070  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = WH.a(arg0);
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

    // native EA: 0x46ef421886f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (WH.class == 0) {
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
        if (WH.class == 0) {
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
        if (((int)(NativeSupport.raw(61405, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 61405, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(61406, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 61406, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(61409, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 61409, v79);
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
            super.<init>(v86, WH.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef421898a0  (()V)
    // lift confidence: low
    private static void _627b90d6f1adc0e8646f884b1a23c238() {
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
            int v120;
            int v122;
            int v124;
            long v126;
            int v127;
            long v129;
            int v130;
            long v132;
            int v133;
            long v135;
            int v136;
            int v138;
            int v142;
            long v143;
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
            long v165;
            long v170;
            long v172;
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
            int v200;
            long v206;
            long v212;
            long v214;
            long v221;
            long v230;
            long v237;
            long v239;
            long v245;
            long v247;
            long v251;
            long v255;
            long v259;
            long v265;
            long v267;
            long v274;
            long v283;
            long v290;
            long v292;
            long v298;
            long v300;
            long v304;
            long v308;
            long v312;
            long v318;
            long v320;
            long v327;
            long v336;
            long v343;
            long v345;
            long v351;
            long v353;
            long v357;
            long v361;
            long v365;
            long v371;
            long v373;
            long v380;
            long v389;
            long v396;
            long v398;
            long v404;
            long v406;
            long v410;
            long v414;
            long v418;
            long v424;
            long v426;
            long v433;
            long v442;
            long v449;
            long v451;
            long v457;
            long v459;
            long v463;
            long v467;
            long v471;
            long v476;
            long v486;
            long v507;
            long v508;
            long v509;
            long v510;
            long v513;
            long v527;
            long v530;
            long v531;
            long v532;
            long v533;
            long v534;
            long v535;
            int v571;
            Object[] v572 = new Object[2];
            Object[] v574 = new Object[2];
            Object[] v576 = new Object[4];
            Object[] v578 = new Object[4];
            Object[] v579 = new Object[49];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v507 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v507 == 0) {
            // goto LABEL_475;
        }
        v507 = v507.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Kj == 0) {
            // goto LABEL_4;
        }
        v507 = odd.Kj(v507);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (WH.class == 0) {
            // goto LABEL_4;
        }
        if (WH.a == 0) {
            // goto LABEL_4;
        }
        WH.a = v507;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v507 = 55;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v507 = new Object[(int)v507];
        if (v507 == 0) {
            // goto LABEL_4;
        }
        if (WH.f == 0) {
            // goto LABEL_4;
        }
        WH.f = v507;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v507 = 55;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v507 = new String[(int)v507];
        if (v507 == 0) {
            // goto LABEL_4;
        }
        if (WH.h == 0) {
            // goto LABEL_4;
        }
        WH.h = v507;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (WH.a == 0) {
            // goto LABEL_4;
        }
        WH.a();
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
        v509.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_475;
        }
        super.<init>(v509);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (WH.class == 0) {
            // goto LABEL_4;
        }
        if (WH.e == 0) {
            // goto LABEL_4;
        }
        WH.e = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (WH.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v29 = WH.a ^ 0x25A7E6399C3;
        if (((int)(NativeSupport.raw(61418, v535))) != 0) {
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
            v535 = v47.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v49 = NewGlobalRef(v535);
            v30 = sub_46EF4360ED20(env, 61418, v49);
        }
        v507 = Cipher.getInstance(v30);
        v508 = (int)(((int)(v507 >>> 32)) >>> 32);
        v508 = 2;
        if (((int)(NativeSupport.raw(61422, v534))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v534 = v50.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v52 = NewGlobalRef(v534);
            v35 = sub_46EF4360ED20(env, 61422, v52);
        }
        v509.m256i_i64[0] = v35;
        v509.m256i_i64[0] = SecretKeyFactory.getInstance(v509);
        v509.m256i_i32[2] = 8;
        v39 = new byte[8];
        v509.m256i_i64[1] = v39;
        if (v39 != 0) {
            v509.m256i_i64[2] = v39;
            v509.m256i_i32[6] = 0;
            v510 = (int)(SHIBYTE(WH.a));
            if ((v509.m256i_i32[6] >= v39.length) || (v509.m256i_i32[6] < 0)) {
                // label LABEL_478:
                // label LABEL_476:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v39, v509.m256i_u32[6], 1, v510);
            do {
                v509.m256i_i64[2] = v509.m256i_i64[1];
                v509.m256i_i32[6] = 1;
                v510 = (int)((byte)(((long)(v29 << 8)) >> 56));
                if (v509.m256i_i64[1] == 0) {
                    // goto LABEL_475;
                }
                v57 = v509.m256i_i64[1].length;
                if ((v509.m256i_i32[6] >= v57) || (v509.m256i_i32[6] < 0)) {
                    // goto LABEL_478;
                }
                NativeSupport.setByteArrayRegion(v509.m256i_i64[1], v509.m256i_u32[6], 1, v510);
                if (0 >= 0xFF) {
                    v571 = *v509.m256i_i8;
                    *v509.m256i_i8 = v571;
                } else {
                    v54 = 0 + 1;
                }
                v509.m256i_i32[4] = ++v44;
                v509.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v509.m256i_i64[2] = new DESKeySpec();
            if (v509.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v509.m256i_u64[2]) = *(v509.m256i_u64[1]);
            v509.m256i_i64[1] = v509.m256i_i64[3];
            v509.m256i_i64[2] = v509.m256i_i64[3];
            v509.m256i_i64[3] = v509.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v509.m256i_i64[2] == 0) {
                // goto LABEL_475;
            }
            super.<init>(v509.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v509.m256i_i64[0] == 0) {
                // goto LABEL_475;
            }
            v509.m256i_i64[0] = v509.m256i_i64[0].generateSecret(v509.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v64 = new IvParameterSpec();
            v509.m256i_i64[1] = v64;
            if (v64 == 0) {
                // goto LABEL_4;
            }
            v509.m256i_i64[2] = v64;
            v509.m256i_i32[6] = 8;
            v509.m256i_i64[3] = new byte[8];
            if (v509.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v509.m256i_i64[2] == 0) {
                // goto LABEL_475;
            }
            super.<init>(v509.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v507 == 0) {
                // label LABEL_475:
                // goto LABEL_476;
            }
            v507.init(v508);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v507 = 22;
            v69 = new long[22];
            if (v69 == 0) {
                // goto LABEL_4;
            }
            v507 = 0;
            if (((int)(NativeSupport.raw(61424, v533))) != 0) {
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
                v72 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v533 = v72.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v74 = NewGlobalRef(v533);
                v71 = sub_46EF4360ED20(env, 61424, v74);
            }
            v507 = sub_46EF4360F510(env, v71);
            v508 = 0;
            v509.m256i_i32[0] = 8;
            // label LABEL_96:
            if (v71 == 0) {
                // goto LABEL_475;
            }
            v507 = v71.substring(v508);
            if (((int)(NativeSupport.raw(61433, v532))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v84 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v532 = v84.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v86 = NewGlobalRef(v532);
                v83 = sub_46EF4360ED20(env, 61433, v86);
            }
            if (v507 != 0) {
                v507 = v507.getBytes(v83);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v508 = 0;
                v509.m256i_i64[0] = v507;
                v509.m256i_i32[2] = 0;
                if (v507 != 0) {
                    if ((v509.m256i_i32[2] < v507.length) && (v509.m256i_i32[2] >= 0)) {
                        v90 = GetPrimitiveArrayCritical(v507, 0);
                        v509.m256i_i32[0] = *(v90 + v509.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v507, v90, 2);
                        v509.m256i_i64[0] = ((long)v509.m256i_u32[0]) << 56;
                        v509.m256i_i64[1] = v507;
                        v509.m256i_i32[4] = 1;
                        if ((v509.m256i_i32[4] < v507.length) && (v509.m256i_i32[4] >= 0)) {
                            v92 = GetPrimitiveArrayCritical(v507, 0);
                            v509.m256i_i32[2] = *(v92 + v509.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v507, v92, 2);
                            v509.m256i_i64[2] = 2;
                            v509.m256i_i64[0] = ((long)v509.m256i_u8[8]) << 48;
                            v509.m256i_i64[1] = v507;
                            if ((v509.m256i_i32[4] < v507.length) && (v509.m256i_i32[4] >= 0)) {
                                v94 = GetPrimitiveArrayCritical(v507, 0);
                                v509.m256i_i32[2] = *(v94 + v509.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v507, v94, 2);
                                v509.m256i_i64[2] = 3;
                                v509.m256i_i64[0] = ((long)v509.m256i_u8[8]) << 40;
                                v509.m256i_i64[1] = v507;
                                if ((v509.m256i_i32[4] < v507.length) && (v509.m256i_i32[4] >= 0)) {
                                    v96 = GetPrimitiveArrayCritical(v507, 0);
                                    v509.m256i_i32[2] = *(v96 + v509.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v507, v96, 2);
                                    v509.m256i_i64[2] = 4;
                                    v509.m256i_i64[0] = ((long)v509.m256i_u8[8]) << 32;
                                    v509.m256i_i64[1] = v507;
                                    if ((v509.m256i_i32[4] < v507.length) && (v509.m256i_i32[4] >= 0)) {
                                        v98 = GetPrimitiveArrayCritical(v507, 0);
                                        v509.m256i_i32[2] = *(v98 + v509.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v507, v98, 2);
                                        v509.m256i_i64[2] = 5;
                                        v509.m256i_i64[0] = (int)(v509.m256i_i32[2] << 24);
                                        v509.m256i_i64[1] = v507;
                                        if ((v509.m256i_i32[4] < v507.length) && (v509.m256i_i32[4] >= 0)) {
                                            v100 = GetPrimitiveArrayCritical(v507, 0);
                                            v509.m256i_i32[2] = *(v100 + v509.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v507, v100, 2);
                                            v509.m256i_i64[2] = 6;
                                            v509.m256i_i64[0] = v509.m256i_u8[8] << 16;
                                            v509.m256i_i64[1] = v507;
                                            if ((v509.m256i_i32[4] < v507.length) && (v509.m256i_i32[4] >= 0)) {
                                                v102 = GetPrimitiveArrayCritical(v507, 0);
                                                v509.m256i_i32[2] = *(v102 + v509.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v507, v102, 2);
                                                v509.m256i_i64[2] = 7;
                                                v509.m256i_i64[0] = (int)(v509.m256i_i16[4] << 8);
                                                v509.m256i_i64[1] = v507;
                                                if ((v509.m256i_i32[4] < v507.length) && (v509.m256i_i32[4] >= 0)) {
                                                    v104 = GetPrimitiveArrayCritical(v507, 0);
                                                    v509.m256i_i32[2] = *(v104 + v509.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v507, v104, 2);
                                                    v509.m256i_i64[0] = v509.m256i_u8[8];
                                                    v509.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v509.m256i_u64[1]) = *v509.m256i_i8;
                                                    v509.m256i_i64[0] = v509.m256i_i64[2];
                                                    v509.m256i_i32[2] = 8;
                                                    v106 = new byte[8];
                                                    v509.m256i_i64[1] = v106;
                                                    if (v106 != 0) {
                                                        v107 = 0 + 1;
                                                        while (1) {
                                                            v527 = v507;
                                                            v509.m256i_i64[2] = v106;
                                                            v509.m256i_i32[6] = 0;
                                                            v510 = (int)(SHIBYTE(v509.m256i_i64[1]));
                                                            v120 = jni_558(env);
                                                            if (v509.m256i_i32[6] >= v120) {
                                                                // goto LABEL_478;
                                                            }
                                                            if (v509.m256i_i32[6] < 0) {
                                                                // goto LABEL_478;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v106, v509.m256i_u32[6], 1, v510);
                                                            v509.m256i_i64[2] = v509.m256i_i64[1];
                                                            v509.m256i_i32[6] = 1;
                                                            v510 = (int)(SBYTE6(v509.m256i_i64[1]));
                                                            v122 = v509.m256i_i64[1].length;
                                                            if (v509.m256i_i32[6] >= v122) {
                                                                // goto LABEL_478;
                                                            }
                                                            if (v509.m256i_i32[6] < 0) {
                                                                // goto LABEL_478;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v509.m256i_i64[1], v509.m256i_u32[6], 1, v510);
                                                            v509.m256i_i64[2] = v509.m256i_i64[1];
                                                            v509.m256i_i32[6] = 2;
                                                            v510 = (int)(SBYTE5(v509.m256i_i64[1]));
                                                            v124 = v509.m256i_i64[1].length;
                                                            if (v509.m256i_i32[6] >= v124) {
                                                                // goto LABEL_478;
                                                            }
                                                            if (v509.m256i_i32[6] < 0) {
                                                                // goto LABEL_478;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v509.m256i_i64[1], v509.m256i_u32[6], 1, v510);
                                                            v509.m256i_i64[2] = v509.m256i_i64[1];
                                                            v509.m256i_i32[6] = 3;
                                                            v126 = (int)(v509.m256i_i64[1] >>> 32);
                                                            v126 = SBYTE4(v509.m256i_i64[1]);
                                                            v127 = v509.m256i_i64[1].length;
                                                            if (v509.m256i_i32[6] >= v127) {
                                                                // goto LABEL_478;
                                                            }
                                                            if (v509.m256i_i32[6] < 0) {
                                                                // goto LABEL_478;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v509.m256i_i64[1], v509.m256i_u32[6], 1, v126);
                                                            v509.m256i_i64[2] = v509.m256i_i64[1];
                                                            v509.m256i_i32[6] = 4;
                                                            v129 = v509.m256i_i64[1] >> 24;
                                                            v129 = SBYTE3(v509.m256i_i64[1]);
                                                            v130 = v509.m256i_i64[1].length;
                                                            if (v509.m256i_i32[6] >= v130) {
                                                                // goto LABEL_478;
                                                            }
                                                            if (v509.m256i_i32[6] < 0) {
                                                                // goto LABEL_478;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v509.m256i_i64[1], v509.m256i_u32[6], 1, v129);
                                                            v509.m256i_i64[2] = v509.m256i_i64[1];
                                                            v509.m256i_i32[6] = 5;
                                                            v132 = v509.m256i_i64[1] >> 16;
                                                            v132 = SBYTE2(v509.m256i_i64[1]);
                                                            v133 = v509.m256i_i64[1].length;
                                                            if (v509.m256i_i32[6] >= v133) {
                                                                // goto LABEL_478;
                                                            }
                                                            if (v509.m256i_i32[6] < 0) {
                                                                // goto LABEL_478;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v509.m256i_i64[1], v509.m256i_u32[6], 1, v132);
                                                            v509.m256i_i64[2] = v509.m256i_i64[1];
                                                            v509.m256i_i32[6] = 6;
                                                            v135 = v509.m256i_i64[1] >> 8;
                                                            v135 = SBYTE1(v509.m256i_i64[1]);
                                                            v136 = v509.m256i_i64[1].length;
                                                            if (v509.m256i_i32[6] >= v136) {
                                                                // goto LABEL_478;
                                                            }
                                                            if (v509.m256i_i32[6] < 0) {
                                                                // goto LABEL_478;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v509.m256i_i64[1], v509.m256i_u32[6], 1, v135);
                                                            v509.m256i_i64[2] = v509.m256i_i64[1];
                                                            v509.m256i_i32[6] = 7;
                                                            v510 = (int)(((int)(v509.m256i_i64[1] >>> 32)) >>> 32);
                                                            v510 = (byte)v509.m256i_i64[1];
                                                            v138 = v509.m256i_i64[1].length;
                                                            if ((v509.m256i_i32[6] >= v138) || (v509.m256i_i32[6] < 0)) {
                                                                // goto LABEL_478;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v509.m256i_i64[1], v509.m256i_u32[6], 1, v510);
                                                            v509.m256i_i64[1] = v507;
                                                            v509.m256i_i64[2] = v509.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v509.m256i_i64[1] == 0) {
                                                                // goto LABEL_475;
                                                            }
                                                            v509.m256i_i64[1] = v509.m256i_i64[1].doFinal(v509.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v509.m256i_i32[4] = 0;
                                                            if (v509.m256i_i64[1] == 0) {
                                                                // goto LABEL_475;
                                                            }
                                                            v142 = v509.m256i_i64[1].length;
                                                            if (v509.m256i_i32[4] >= v142) {
                                                                // goto LABEL_478;
                                                            }
                                                            if (v509.m256i_i32[4] < 0) {
                                                                // goto LABEL_478;
                                                            }
                                                            v143 = GetPrimitiveArrayCritical(v509.m256i_i64[1], 0);
                                                            v509.m256i_i32[2] = *(v143 + v509.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v509.m256i_i64[1], v143, 2);
                                                            v509.m256i_i64[1] = ((long)v509.m256i_u32[2]) << 56;
                                                            v509.m256i_i64[2] = v509.m256i_i64[1];
                                                            v509.m256i_i32[6] = 1;
                                                            v144 = v509.m256i_i64[1].length;
                                                            if (v509.m256i_i32[6] >= v144) {
                                                                // goto LABEL_478;
                                                            }
                                                            if (v509.m256i_i32[6] < 0) {
                                                                // goto LABEL_478;
                                                            }
                                                            v145 = GetPrimitiveArrayCritical(v509.m256i_i64[1], 0);
                                                            v509.m256i_i32[4] = *(v145 + v509.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v509.m256i_i64[1], v145, 2);
                                                            v509.m256i_i64[3] = 2;
                                                            v509.m256i_i64[1] = ((long)v509.m256i_u8[16]) << 48;
                                                            v509.m256i_i64[2] = v509.m256i_i64[1];
                                                            v146 = v509.m256i_i64[1].length;
                                                            if (v509.m256i_i32[6] >= v146) {
                                                                // goto LABEL_478;
                                                            }
                                                            if (v509.m256i_i32[6] < 0) {
                                                                // goto LABEL_478;
                                                            }
                                                            v147 = GetPrimitiveArrayCritical(v509.m256i_i64[1], 0);
                                                            v509.m256i_i32[4] = *(v147 + v509.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v509.m256i_i64[1], v147, 2);
                                                            v509.m256i_i64[3] = 3;
                                                            v509.m256i_i64[1] = ((long)v509.m256i_u8[16]) << 40;
                                                            v509.m256i_i64[2] = v509.m256i_i64[1];
                                                            v148 = v509.m256i_i64[1].length;
                                                            if (v509.m256i_i32[6] >= v148) {
                                                                // goto LABEL_478;
                                                            }
                                                            if (v509.m256i_i32[6] < 0) {
                                                                // goto LABEL_478;
                                                            }
                                                            v149 = GetPrimitiveArrayCritical(v509.m256i_i64[1], 0);
                                                            v509.m256i_i32[4] = *(v149 + v509.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v509.m256i_i64[1], v149, 2);
                                                            v509.m256i_i64[3] = 4;
                                                            v509.m256i_i64[1] = ((long)v509.m256i_u8[16]) << 32;
                                                            v509.m256i_i64[2] = v509.m256i_i64[1];
                                                            v150 = v509.m256i_i64[1].length;
                                                            if (v509.m256i_i32[6] >= v150) {
                                                                // goto LABEL_478;
                                                            }
                                                            if (v509.m256i_i32[6] < 0) {
                                                                // goto LABEL_478;
                                                            }
                                                            v151 = GetPrimitiveArrayCritical(v509.m256i_i64[1], 0);
                                                            v509.m256i_i32[4] = *(v151 + v509.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v509.m256i_i64[1], v151, 2);
                                                            v509.m256i_i64[3] = 5;
                                                            v509.m256i_i64[1] = (int)(v509.m256i_i32[4] << 24);
                                                            v509.m256i_i64[2] = v509.m256i_i64[1];
                                                            v152 = v509.m256i_i64[1].length;
                                                            if (v509.m256i_i32[6] >= v152) {
                                                                // goto LABEL_478;
                                                            }
                                                            if (v509.m256i_i32[6] < 0) {
                                                                // goto LABEL_478;
                                                            }
                                                            v153 = GetPrimitiveArrayCritical(v509.m256i_i64[1], 0);
                                                            v509.m256i_i32[4] = *(v153 + v509.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v509.m256i_i64[1], v153, 2);
                                                            v509.m256i_i64[3] = 6;
                                                            v509.m256i_i64[1] = v509.m256i_u8[16] << 16;
                                                            v509.m256i_i64[2] = v509.m256i_i64[1];
                                                            v154 = v509.m256i_i64[1].length;
                                                            if (v509.m256i_i32[6] >= v154) {
                                                                // goto LABEL_478;
                                                            }
                                                            if (v509.m256i_i32[6] < 0) {
                                                                // goto LABEL_478;
                                                            }
                                                            v155 = GetPrimitiveArrayCritical(v509.m256i_i64[1], 0);
                                                            v509.m256i_i32[4] = *(v155 + v509.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v509.m256i_i64[1], v155, 2);
                                                            v509.m256i_i64[3] = 7;
                                                            v509.m256i_i64[1] = (int)(v509.m256i_i16[8] << 8);
                                                            v509.m256i_i64[2] = v509.m256i_i64[1];
                                                            v156 = v509.m256i_i64[1].length;
                                                            if ((v509.m256i_i32[6] >= v156) || (v509.m256i_i32[6] < 0)) {
                                                                // goto LABEL_478;
                                                            }
                                                            v157 = GetPrimitiveArrayCritical(v509.m256i_i64[1], 0);
                                                            v509.m256i_i32[4] = *(v157 + v509.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v509.m256i_i64[1], v157, 2);
                                                            v509.m256i_i64[3] = 255;
                                                            v509.m256i_i64[1] = v509.m256i_u8[16];
                                                            *(v509.m256i_u64[1]) = *v509.m256i_i8;
                                                            v509.m256i_i64[0] = v509.m256i_i64[2];
                                                            if (v54 >= 0xFF) {
                                                            } else {
                                                                v158 = v54 + 1;
                                                            }
                                                            if (v509.m256i_i32[2] != 0) {
                                                                if (v69 == 0) {
                                                                    // goto LABEL_475;
                                                                }
                                                                if ((((int)v508) >= v69.length) || (((int)v508) < 0)) {
                                                                    // goto LABEL_478;
                                                                }
                                                                SetLongArrayRegion(v69, (int)v508, 1, v509.m256i_i64[0]);
                                                                v507 = 8;
                                                                v508 = v527;
                                                                if (8 < ((int)v527)) {
                                                                    if (v158 == 255) {
                                                                    } else {
                                                                        v198 = v158 + 1;
                                                                    }
                                                                    v508 = 8;
                                                                    v200 = 8 + 8;
                                                                    v509.m256i_i32[0] = 8 + 8;
                                                                    // goto LABEL_96;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(61437, v531))) != 0) {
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
                                                                    v531 = v170.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v172 = NewGlobalRef(v531);
                                                                    v165 = sub_46EF4360ED20(env, 61437, v172);
                                                                }
                                                                v507 = sub_46EF4360F510(env, v165);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v507 == 0) {
                                                                    // goto LABEL_475;
                                                                }
                                                                if ((((int)v165) >= v507.length) || (((int)v165) < 0)) {
                                                                    // goto LABEL_478;
                                                                }
                                                                SetLongArrayRegion(v69, (int)v165, 1, v509.m256i_i64[0]);
                                                                v507 = 8;
                                                                v508 = v527;
                                                                if (8 >= ((int)v527)) {
                                                                    WH.c = v69;
                                                                    v206 = new ConcurrentHashMap();
                                                                    if (v206 != 0) {
                                                                        if (v206 == 0) {
                                                                            // goto LABEL_475;
                                                                        }
                                                                        super.<init>();
                                                                        WH.d = v206;
                                                                        v507 = 15733;
                                                                        v509.m256i_i64[0] = 0x1DE03423137A2553;
                                                                        v508 = WH.a ^ 0x1DE036796D19BC90;
                                                                        if (((int)(NativeSupport.raw(61441, v513))) == 0) {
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
                                                                            v221 = MethodType.methodType();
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
                                                                            v230 = new Class[2];
                                                                            v230[0] = Integer.TYPE;
                                                                            if (Long.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Long.TYPE == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v230[1] = Long.TYPE;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v237 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v239 = new Object[3];
                                                                            v239[0] = v212;
                                                                            v239[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                                                                            v239[2] = v237;
                                                                            if (InternalUtil.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v513 = InternalUtil.invokeMethodHandle();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.spreadOf == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v513 = InternalUtil.spreadOf();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v245 = NewGlobalRef(v513);
                                                                            v513 = sub_46EF4360ED20(env, 61441, v245);
                                                                        }
                                                                        v247 = new Object[2];
                                                                        v251 = Integer.valueOf();
                                                                        v247[0] = v251;
                                                                        v255 = Long.valueOf();
                                                                        v247[1] = v255;
                                                                        v259 = InternalUtil.invokeSpread();
                                                                        v507 = v259.intValue();
                                                                        WH.H = (int)v507;
                                                                        v507 = 14426;
                                                                        v509.m256i_i64[0] = 0x23543A2CA70A077;
                                                                        v508 = WH.a ^ 0x23541F8B41339B4;
                                                                        if (((int)(NativeSupport.raw(61442, v513))) == 0) {
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (lookup == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v265 = Object.lookup();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            // goto LABEL_4;
                                                                            if (Class.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v267 = new Class[3];
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v267[0] = MethodHandles.Lookup.class;
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v267[1] = String.class;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v267[2] = MethodType.class;
                                                                            if (MethodType.methodType == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v274 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.findStatic == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v265.findStatic();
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
                                                                            v283 = new Class[2];
                                                                            v283[0] = Integer.TYPE;
                                                                            if (Long.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Long.TYPE == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v283[1] = Long.TYPE;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v290 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v292 = new Object[3];
                                                                            v292[0] = v265;
                                                                            v292[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                                                                            v292[2] = v290;
                                                                            if (InternalUtil.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v513 = InternalUtil.invokeMethodHandle();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.spreadOf == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v513 = InternalUtil.spreadOf();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v298 = NewGlobalRef(v513);
                                                                            v513 = sub_46EF4360ED20(env, 61442, v298);
                                                                        }
                                                                        v300 = new Object[2];
                                                                        v304 = Integer.valueOf();
                                                                        v300[0] = v304;
                                                                        v308 = Long.valueOf();
                                                                        v300[1] = v308;
                                                                        v312 = InternalUtil.invokeSpread();
                                                                        v507 = v312.intValue();
                                                                        WH.n = (int)v507;
                                                                        v507 = 7407;
                                                                        v509.m256i_i64[0] = 0x46542CBBB27404C8;
                                                                        v508 = WH.a ^ 0x46542EE1CC179D0B;
                                                                        if (((int)(NativeSupport.raw(61444, v513))) == 0) {
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (lookup == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v318 = Object.lookup();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            // goto LABEL_4;
                                                                            if (Class.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v320 = new Class[3];
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v320[0] = MethodHandles.Lookup.class;
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v320[1] = String.class;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v320[2] = MethodType.class;
                                                                            if (MethodType.methodType == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v327 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.findStatic == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v318.findStatic();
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
                                                                            v336 = new Class[2];
                                                                            v336[0] = Integer.TYPE;
                                                                            if (Long.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Long.TYPE == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v336[1] = Long.TYPE;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v343 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v345 = new Object[3];
                                                                            v345[0] = v318;
                                                                            v345[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                                                                            v345[2] = v343;
                                                                            if (InternalUtil.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v513 = InternalUtil.invokeMethodHandle();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.spreadOf == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v513 = InternalUtil.spreadOf();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v351 = NewGlobalRef(v513);
                                                                            v513 = sub_46EF4360ED20(env, 61444, v351);
                                                                        }
                                                                        v353 = new Object[2];
                                                                        v357 = Integer.valueOf();
                                                                        v353[0] = v357;
                                                                        v361 = Long.valueOf();
                                                                        v353[1] = v361;
                                                                        v365 = InternalUtil.invokeSpread();
                                                                        v507 = v365.intValue();
                                                                        WH.R = (int)v507;
                                                                        v507 = 31789;
                                                                        v509.m256i_i64[0] = 0x4C6EED4AFB8B640D;
                                                                        v508 = WH.a ^ 0x4C6EEF1085E8FDCE;
                                                                        if (((int)(NativeSupport.raw(61445, v513))) == 0) {
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (lookup == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v371 = Object.lookup();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            // goto LABEL_4;
                                                                            if (Class.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v373 = new Class[3];
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v373[0] = MethodHandles.Lookup.class;
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v373[1] = String.class;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v373[2] = MethodType.class;
                                                                            if (MethodType.methodType == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v380 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.findStatic == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v371.findStatic();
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
                                                                            v389 = new Class[2];
                                                                            v389[0] = Integer.TYPE;
                                                                            if (Long.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Long.TYPE == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v389[1] = Long.TYPE;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v396 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v398 = new Object[3];
                                                                            v398[0] = v371;
                                                                            v398[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                                                                            v398[2] = v396;
                                                                            if (InternalUtil.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v513 = InternalUtil.invokeMethodHandle();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.spreadOf == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v513 = InternalUtil.spreadOf();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v404 = NewGlobalRef(v513);
                                                                            v513 = sub_46EF4360ED20(env, 61445, v404);
                                                                        }
                                                                        v406 = new Object[2];
                                                                        v410 = Integer.valueOf();
                                                                        v406[0] = v410;
                                                                        v414 = Long.valueOf();
                                                                        v406[1] = v414;
                                                                        v418 = InternalUtil.invokeSpread();
                                                                        v507 = v418.intValue();
                                                                        WH.l = (int)v507;
                                                                        v507 = 19291;
                                                                        v509.m256i_i64[0] = 0x3081F6F4BE49537E;
                                                                        v508 = WH.a ^ 0x3081F4AEC02ACABD;
                                                                        if (((int)(NativeSupport.raw(61447, v513))) == 0) {
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (lookup == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v424 = Object.lookup();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            // goto LABEL_4;
                                                                            if (Class.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v426 = new Class[3];
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v426[0] = MethodHandles.Lookup.class;
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v426[1] = String.class;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v426[2] = MethodType.class;
                                                                            if (MethodType.methodType == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v433 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.findStatic == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v424.findStatic();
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
                                                                            v442 = new Class[2];
                                                                            v442[0] = Integer.TYPE;
                                                                            if (Long.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Long.TYPE == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v442[1] = Long.TYPE;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v449 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v451 = new Object[3];
                                                                            v451[0] = v424;
                                                                            v451[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                                                                            v451[2] = v449;
                                                                            if (InternalUtil.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v513 = InternalUtil.invokeMethodHandle();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.spreadOf == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v513 = InternalUtil.spreadOf();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v457 = NewGlobalRef(v513);
                                                                            v513 = sub_46EF4360ED20(env, 61447, v457);
                                                                        }
                                                                        v459 = new Object[2];
                                                                        v463 = Integer.valueOf();
                                                                        v459[0] = v463;
                                                                        v467 = Long.valueOf();
                                                                        v459[1] = v467;
                                                                        v471 = InternalUtil.invokeSpread();
                                                                        v507 = v471.intValue();
                                                                        WH.m = (int)v507;
                                                                        v507 = 3;
                                                                        v476 = new double[3];
                                                                        if (v476 != 0) {
                                                                            v509.m256i_i32[0] = 0;
                                                                            v509.m256i_i64[1] = 0x4008000000000000;
                                                                            if (v509.m256i_i32[0] >= v476.length) {
                                                                                // goto LABEL_478;
                                                                            }
                                                                            if (v509.m256i_i32[0] < 0) {
                                                                                // goto LABEL_478;
                                                                            }
                                                                            SetDoubleArrayRegion(v476, v509.m256i_u32[0], 1, v509.m256i_i64[1]);
                                                                            v509.m256i_i32[0] = 1;
                                                                            v509.m256i_i64[1] = 0x3FF8000000000000;
                                                                            if (v509.m256i_i32[0] >= v476.length) {
                                                                                // goto LABEL_478;
                                                                            }
                                                                            if (v509.m256i_i32[0] < 0) {
                                                                                // goto LABEL_478;
                                                                            }
                                                                            SetDoubleArrayRegion(v476, v509.m256i_u32[0], 1, v509.m256i_i64[1]);
                                                                            v509.m256i_i32[0] = 2;
                                                                            v509.m256i_i64[1] = 0x3FF0000000000000;
                                                                            if ((v509.m256i_i32[0] >= v476.length) || (v509.m256i_i32[0] < 0)) {
                                                                                // goto LABEL_478;
                                                                            }
                                                                            SetDoubleArrayRegion(v476, v509.m256i_u32[0], 1, v509.m256i_i64[1]);
                                                                            WH.A = v476;
                                                                            v507 = 4;
                                                                            v486 = new double[4];
                                                                            if (v486 != 0) {
                                                                                v509.m256i_i32[0] = 0;
                                                                                v509.m256i_i64[1] = 0x3FF8000000000000;
                                                                                if (v509.m256i_i32[0] >= v486.length) {
                                                                                    // goto LABEL_478;
                                                                                }
                                                                                if (v509.m256i_i32[0] < 0) {
                                                                                    // goto LABEL_478;
                                                                                }
                                                                                SetDoubleArrayRegion(v486, v509.m256i_u32[0], 1, v509.m256i_i64[1]);
                                                                                v509.m256i_i32[0] = 1;
                                                                                v509.m256i_i64[1] = 0x4004000000000000;
                                                                                if (v509.m256i_i32[0] >= v486.length) {
                                                                                    // goto LABEL_478;
                                                                                }
                                                                                if (v509.m256i_i32[0] < 0) {
                                                                                    // goto LABEL_478;
                                                                                }
                                                                                SetDoubleArrayRegion(v486, v509.m256i_u32[0], 1, v509.m256i_i64[1]);
                                                                                v509.m256i_i32[0] = 2;
                                                                                v509.m256i_i64[1] = 0x4014000000000000;
                                                                                if (v509.m256i_i32[0] >= v486.length) {
                                                                                    // goto LABEL_478;
                                                                                }
                                                                                if (v509.m256i_i32[0] < 0) {
                                                                                    // goto LABEL_478;
                                                                                }
                                                                                SetDoubleArrayRegion(v486, v509.m256i_u32[0], 1, v509.m256i_i64[1]);
                                                                                v509.m256i_i32[0] = 3;
                                                                                v509.m256i_i64[1] = 0x4024000000000000;
                                                                                if ((v509.m256i_i32[0] >= v486.length) || (v509.m256i_i32[0] < 0)) {
                                                                                    // goto LABEL_478;
                                                                                }
                                                                                SetDoubleArrayRegion(v486, v509.m256i_u32[0], 1, v509.m256i_i64[1]);
                                                                                WH.b = v486;
                                                                            }
                                                                        }
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v158 == 255) {
                                                                    // goto LABEL_187;
                                                                }
                                                                ++v158;
                                                            }
                                                            // label LABEL_187:
                                                            v508 = 8;
                                                            v115 = 8 + 8;
                                                            v509.m256i_i32[0] = v115;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v165 == 0) {
                                                                // goto LABEL_475;
                                                            }
                                                            v507 = v165.substring(v508);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(61439, v530))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v176 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v530 = v176.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v178 = NewGlobalRef(v530);
                                                                v175 = sub_46EF4360ED20(env, 61439, v178);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v507 == 0) {
                                                                // goto LABEL_475;
                                                            }
                                                            v507 = v507.getBytes(v175);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v508 = v107;
                                                            v509.m256i_i64[0] = v507;
                                                            v509.m256i_i32[2] = 0;
                                                            if (v507 == 0) {
                                                                // goto LABEL_475;
                                                            }
                                                            if (v509.m256i_i32[2] >= v507.length) {
                                                                // goto LABEL_478;
                                                            }
                                                            if (v509.m256i_i32[2] < 0) {
                                                                // goto LABEL_478;
                                                            }
                                                            v181 = GetPrimitiveArrayCritical(v507, 0);
                                                            v509.m256i_i32[0] = *(v181 + v509.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v507, v181, 2);
                                                            v509.m256i_i64[0] = ((long)v509.m256i_u32[0]) << 56;
                                                            v509.m256i_i64[1] = v507;
                                                            v509.m256i_i32[4] = 1;
                                                            if (v509.m256i_i32[4] >= v507.length) {
                                                                // goto LABEL_478;
                                                            }
                                                            if (v509.m256i_i32[4] < 0) {
                                                                // goto LABEL_478;
                                                            }
                                                            v183 = GetPrimitiveArrayCritical(v507, 0);
                                                            v509.m256i_i32[2] = *(v183 + v509.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v507, v183, 2);
                                                            v509.m256i_i64[2] = 2;
                                                            v509.m256i_i64[0] = ((long)v509.m256i_u8[8]) << 48;
                                                            v509.m256i_i64[1] = v507;
                                                            if (v509.m256i_i32[4] >= v507.length) {
                                                                // goto LABEL_478;
                                                            }
                                                            if (v509.m256i_i32[4] < 0) {
                                                                // goto LABEL_478;
                                                            }
                                                            v185 = GetPrimitiveArrayCritical(v507, 0);
                                                            v509.m256i_i32[2] = *(v185 + v509.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v507, v185, 2);
                                                            v509.m256i_i64[2] = 3;
                                                            v509.m256i_i64[0] = ((long)v509.m256i_u8[8]) << 40;
                                                            v509.m256i_i64[1] = v507;
                                                            if (v509.m256i_i32[4] >= v507.length) {
                                                                // goto LABEL_478;
                                                            }
                                                            if (v509.m256i_i32[4] < 0) {
                                                                // goto LABEL_478;
                                                            }
                                                            v187 = GetPrimitiveArrayCritical(v507, 0);
                                                            v509.m256i_i32[2] = *(v187 + v509.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v507, v187, 2);
                                                            v509.m256i_i64[2] = 4;
                                                            v509.m256i_i64[0] = ((long)v509.m256i_u8[8]) << 32;
                                                            v509.m256i_i64[1] = v507;
                                                            if (v509.m256i_i32[4] >= v507.length) {
                                                                // goto LABEL_478;
                                                            }
                                                            if (v509.m256i_i32[4] < 0) {
                                                                // goto LABEL_478;
                                                            }
                                                            v189 = GetPrimitiveArrayCritical(v507, 0);
                                                            v509.m256i_i32[2] = *(v189 + v509.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v507, v189, 2);
                                                            v509.m256i_i64[2] = 5;
                                                            v509.m256i_i64[0] = (int)(v509.m256i_i32[2] << 24);
                                                            v509.m256i_i64[1] = v507;
                                                            if (v509.m256i_i32[4] >= v507.length) {
                                                                // goto LABEL_478;
                                                            }
                                                            if (v509.m256i_i32[4] < 0) {
                                                                // goto LABEL_478;
                                                            }
                                                            v191 = GetPrimitiveArrayCritical(v507, 0);
                                                            v509.m256i_i32[2] = *(v191 + v509.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v507, v191, 2);
                                                            v509.m256i_i64[2] = 6;
                                                            v509.m256i_i64[0] = v509.m256i_u8[8] << 16;
                                                            v509.m256i_i64[1] = v507;
                                                            if (v509.m256i_i32[4] >= v507.length) {
                                                                // goto LABEL_478;
                                                            }
                                                            if (v509.m256i_i32[4] < 0) {
                                                                // goto LABEL_478;
                                                            }
                                                            v193 = GetPrimitiveArrayCritical(v507, 0);
                                                            v509.m256i_i32[2] = *(v193 + v509.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v507, v193, 2);
                                                            v509.m256i_i64[2] = 7;
                                                            v509.m256i_i64[0] = (int)(v509.m256i_i16[4] << 8);
                                                            v509.m256i_i64[1] = v507;
                                                            if ((v509.m256i_i32[4] >= v507.length) || (v509.m256i_i32[4] < 0)) {
                                                                // goto LABEL_478;
                                                            }
                                                            v195 = GetPrimitiveArrayCritical(v507, 0);
                                                            v509.m256i_i32[2] = *(v195 + v509.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v507, v195, 2);
                                                            *v509.m256i_i8 = v509.m256i_u8[8] | ((int)v509.m256i_u64[0]);
                                                            *(v509.m256i_u64[1]) = *v509.m256i_i8;
                                                            v509.m256i_i64[0] = v509.m256i_i64[2];
                                                            v509.m256i_i32[2] = 8;
                                                            v509.m256i_i64[1] = new byte[8];
                                                            v107 = v107 + 1;
                                                            if (v509.m256i_i64[1] == 0) {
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
                    // goto LABEL_478;
                }
            }
            // goto LABEL_475;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
