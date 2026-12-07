package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/hB
public abstract class hB extends hS {

    private Predicate n; // Ljava/util/function/Predicate;
    private static long cb; // J
    private static Object[] wb; // [Ljava/lang/Object;
    private static String[] xb; // [Ljava/lang/String;

    public hB(int arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef39b84400  (()La/Priority;)
    // lift confidence: high
    protected Priority Q() {
            long v6;
            long v11;
            long v12;
            long v17;
            long v19;
            long v26;
            long v31;
            long v39;
            long v41;
            long v47;
            Object[] v50 = new Object[10];

        if (((int)(NativeSupport.raw(46955, stack))) == 0) {
            v17 = Object.lookup();
            return null;
            v19 = new Class[3];
            v19[0] = MethodHandles.Lookup.class;
            v19[1] = String.class;
            v19[2] = MethodType.class;
            v26 = MethodType.methodType();
            return null;
            v31 = new Class[2];
            v31[0] = Long.TYPE;
            v31[1] = Long.TYPE;
            v39 = MethodType.methodType();
            v41 = new Object[3];
            v41[0] = v17;
            v41[1] = "S";
            v41[2] = v39;
            v47 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v6 = new Object[2];
        v11 = Long.valueOf();
        v6[0] = v11;
        v12 = Long.valueOf();
        v6[1] = v12;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef39b84d00  (()Z)
    // lift confidence: low
    protected boolean v() {
            long v5;
            long v7;
            long v10;
            long v14;
            long v17;

        if (self == 0) {
            v5 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_9;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_8;
            }
        }
        if (hB.class == 0) {
            // label LABEL_8:
            v7 = NativeSupport.exceptionOccurred();
            // goto LABEL_10;
        }
        v5 = env;
        NativeSupport.raw(a1, self, self.p);
        return false;
        // goto LABEL_8;
        // label LABEL_9:
        v7 = NativeSupport.raw(a1);
        // label LABEL_10:
        v10 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_18;
        }
        if ((NativeSupport.raw(a1, v7, Pl.class)) == 0) {
            // label LABEL_18:
            v14 = env;
            // goto LABEL_19;
        }
        v17 = hB.a(v7);
        if (v17 != 0) {
            v14 = env;
            // label LABEL_19:
            NativeSupport.raw(a1);
            return false;
        }
    }

    // native EA: 0x46ef39b84f60  (()Z)
    // lift confidence: medium
    protected boolean E() {
        return true;
    }

    // native EA: 0x46ef39b84f70  ((La/Pg;)Z)
    // lift confidence: medium
    protected boolean W(Pg arg0) {
            long v9;
            long v14;
            long v15;
            long v19;
            long v22;
            long v28;
            long v29;
            long v33;
            long v36;
            long v38;
            long v45;
            long v50;
            long v56;
            long v59;
            long v61;
            long v67;
            long v69;
            long v71;
            long v74;
            long v79;
            long v89;
            long v92;
            long v101;
            long v103;
            long v107;
            long v113;
            long v114;
            long v115;

        if (((int)(NativeSupport.raw(46959, v113))) == 0) {
            v36 = Object.lookup();
            return false;
            v38 = new Class[3];
            v38[0] = MethodHandles.Lookup.class;
            v38[1] = String.class;
            v38[2] = MethodType.class;
            v45 = MethodType.methodType();
            v114 = v36.findStatic();
            return false;
            v50 = new Class[2];
            v56 = GetStaticObjectField(Long.class);
            v50[0] = v56;
            v50[1] = Long.TYPE;
            v59 = MethodType.methodType();
            v61 = new Object[3];
            v61[0] = v36;
            v61[1] = "S";
            v61[2] = v59;
            v113 = InternalUtil.invokeMethodHandle();
            v113 = InternalUtil.spreadOf();
            v67 = NewGlobalRef(v113);
            v113 = sub_46EF4360ED20(a1, 46959, v67);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(46960, v113))) == 0) {
            v69 = Object.lookup();
            return false;
            v71 = new Class[3];
            v74 = env;
            NativeSupport.raw(a1, v71, 0, MethodHandles.Lookup.class);
            v71[1] = String.class;
            v71[2] = MethodType.class;
            v79 = MethodType.methodType();
            v115 = v69.findStatic();
            v89 = new Class[4];
            v89[0] = Object.class;
            v92 = env;
            NativeSupport.raw(a1, v89, 1, Object.class);
            v89[2] = Long.TYPE;
            v89[3] = Long.TYPE;
            v101 = MethodType.methodType();
            v103 = new Object[3];
            v103[0] = v69;
            v103[1] = "\u00ca";
            v103[2] = v101;
            v113 = InternalUtil.invokeMethodHandle();
            v113 = InternalUtil.spreadOf();
            v107 = NewGlobalRef(v113);
            v113 = sub_46EF4360ED20(a1, 46960, v107);
        }
        v22 = new Object[4];
        v22[0] = arg0;
        v22[1] = v19;
        v28 = Long.valueOf();
        v22[2] = v28;
        v29 = Long.valueOf();
        v22[3] = v29;
        v33 = InternalUtil.invokeSpread();
        v33.booleanValue();
    }

    // native EA: 0x46ef39b86190  (()La/C01;)
    // lift confidence: medium
    protected C01 D() {
            long v6;
            long v11;
            long v12;
            long v16;
            long v18;
            long v23;
            long v24;
            long v28;
            long v31;
            long v36;
            long v37;
            long v41;
            long v45;
            long v47;
            long v54;
            long v59;
            long v67;
            long v69;
            long v75;
            long v77;
            long v79;
            long v85;
            long v90;
            long v96;
            long v99;
            long v101;
            long v105;
            long v107;
            long v109;
            long v112;
            long v117;
            long v123;
            long v126;
            long v135;
            long v137;
            long v141;
            long v149;
            long v150;
            long v151;

        if (((int)(NativeSupport.raw(46961, v149))) == 0) {
            v45 = Object.lookup();
            return null;
            v47 = new Class[3];
            v47[0] = MethodHandles.Lookup.class;
            v47[1] = String.class;
            v47[2] = MethodType.class;
            v54 = MethodType.methodType();
            v150 = v45.findStatic();
            return null;
            v59 = new Class[2];
            v59[0] = Long.TYPE;
            v59[1] = Long.TYPE;
            v67 = MethodType.methodType();
            v69 = new Object[3];
            v69[0] = v45;
            v69[1] = "\u00df";
            v69[2] = v67;
            v149 = InternalUtil.invokeMethodHandle();
            v149 = InternalUtil.spreadOf();
            v75 = NewGlobalRef(v149);
            v149 = sub_46EF4360ED20(a1, 46961, v75);
        }
        v6 = new Object[2];
        v11 = Long.valueOf();
        v6[0] = v11;
        v12 = Long.valueOf();
        v6[1] = v12;
        v16 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(46962, v149))) == 0) {
            v77 = Object.lookup();
            return null;
            v79 = new Class[3];
            v79[0] = MethodHandles.Lookup.class;
            v79[1] = String.class;
            v79[2] = MethodType.class;
            v85 = MethodType.methodType();
            return null;
            v151 = v77.findStatic();
            return null;
            v90 = new Class[2];
            v96 = GetStaticObjectField(Long.class);
            v90[0] = v96;
            v90[1] = Long.TYPE;
            v99 = MethodType.methodType();
            v101 = new Object[3];
            v101[0] = v77;
            v101[1] = "S";
            v101[2] = v99;
            v149 = InternalUtil.invokeMethodHandle();
            v149 = InternalUtil.spreadOf();
            v105 = NewGlobalRef(v149);
            v149 = sub_46EF4360ED20(a1, 46962, v105);
        }
        v18 = new Object[2];
        v23 = Long.valueOf();
        v18[0] = v23;
        v24 = Long.valueOf();
        v18[1] = v24;
        v28 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(46963, v149))) == 0) {
            v107 = Object.lookup();
            return null;
            v109 = new Class[3];
            v112 = env;
            NativeSupport.raw(a1, v109, 0, MethodHandles.Lookup.class);
            v109[1] = String.class;
            v109[2] = MethodType.class;
            v117 = MethodType.methodType();
            v151 = v107.findStatic();
            return null;
            v123 = new Class[4];
            v123[0] = Object.class;
            v126 = env;
            NativeSupport.raw(a1, v123, 1, Object.class);
            v123[2] = Long.TYPE;
            v123[3] = Long.TYPE;
            v135 = MethodType.methodType();
            v137 = new Object[3];
            v137[0] = v107;
            v137[1] = "\u00ca";
            v137[2] = v135;
            v149 = InternalUtil.invokeMethodHandle();
            v149 = InternalUtil.spreadOf();
            v141 = NewGlobalRef(v149);
            v149 = sub_46EF4360ED20(a1, 46963, v141);
        }
        v31 = new Object[4];
        v31[0] = v16;
        v31[1] = v28;
        v36 = Long.valueOf();
        v31[2] = v36;
        v37 = Long.valueOf();
        v31[3] = v37;
        v41 = InternalUtil.invokeSpread();
        if ((C01.class != 0) && ((v41 instanceof C01) == 0)) {
        }
    }

    // native EA: 0x46ef39b87b40  ((La/F_;)Z)
    // lift confidence: low
    protected boolean i(F_ arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v35;
            long v41;
            long v42;
            long v43;
            long v47;
            long v51;
            long v53;
            long v60;
            long v68;
            long v74;
            long v77;
            long v79;
            long v85;
            long v89;
            long v92;
            long v97;
            long v103;
            long v106;
            long v114;
            long v116;
            long v122;
            long v124;
            long v125;
            long v131;
            long v132;
            long v136;
            long v139;
            long v142;
            long v144;
            long v145;
            long v151;
            long v153;
            long v161;
            long v167;
            long v170;
            long v172;
            long v178;
            long v180;
            long v186;
            long v187;
            long v192;
            long v193;
            long v195;
            long v197;
            long v203;
            long v207;
            long v211;
            long v215;
            long v217;
            long v220;
            long v222;
            long v228;
            long v229;
            long v231;
            long v234;
            long v240;
            long v241;
            long v245;
            long v247;
            long v249;
            long v256;
            long v263;
            long v264;
            long v269;
            long v271;
            long v274;
            long v276;
            long v282;
            long v288;
            long v290;
            long v297;
            long v305;
            long v315;
            long v317;
            long v323;
            long v325;
            long v330;
            long v331;
            long v337;
            long v338;
            long v344;
            long v349;
            long v350;
            long v354;
            long v357;
            long v359;
            long v366;
            long v371;
            long v380;
            long v382;
            long v388;
            long v389;
            long v392;
            long v394;
            long v401;
            long v402;
            long v403;
            long v404;
            long v406;
            long v407;
            long v408;

        v9 = hB.cb ^ 0x65E4D1061BA;
        if (((int)(NativeSupport.raw(46964, v401))) == 0) {
            v51 = Object.lookup();
            return false;
            v53 = new Class[3];
            v53[0] = MethodHandles.Lookup.class;
            v53[1] = String.class;
            v53[2] = MethodType.class;
            v60 = MethodType.methodType();
            v51.findStatic();
            v68 = new Class[2];
            v74 = GetStaticObjectField(Long.class);
            v68[0] = v74;
            v68[1] = Long.TYPE;
            v77 = MethodType.methodType();
            v79 = new Object[3];
            v79[0] = v51;
            v79[1] = "\u00df";
            v79[2] = v77;
            v401 = InternalUtil.invokeMethodHandle();
            v401 = InternalUtil.spreadOf();
            v85 = NewGlobalRef(v401);
            v401 = sub_46EF4360ED20(a1, 46964, v85);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v402 = v21.intValue();
        v404 = 1;
        if (self == 0) {
            // goto LABEL_338;
        }
        v403 = self.X(v404);
        v403 = v402;
        if ((v402 != 0) || (v403 != 0)) {
            v402 = Lf.s(v403);
            if (v402 == 0) {
                // goto LABEL_338;
            }
            v402 = v402.R(&CNb.q);
            if (((int)(NativeSupport.raw(46971, v401))) == 0) {
                v407 = Object.lookup();
                return false;
                v89 = new Class[3];
                v92 = env;
                NativeSupport.raw(a1, v89, 0, MethodHandles.Lookup.class);
                v89[1] = String.class;
                v89[2] = MethodType.class;
                v97 = MethodType.methodType();
                v408 = v407.findStatic();
                return false;
                v103 = new Class[3];
                v106 = env;
                NativeSupport.raw(a1, v103, 0, Object.class);
                v103[1] = Long.TYPE;
                v103[2] = Long.TYPE;
                v114 = MethodType.methodType();
                v116 = new Object[3];
                v116[0] = v407;
                v116[1] = "\u00ca";
                v116[2] = v114;
                v401 = InternalUtil.invokeMethodHandle();
                v401 = InternalUtil.spreadOf();
                v122 = NewGlobalRef(v401);
                v401 = sub_46EF4360ED20(a1, 46971, v122);
            }
            v35 = new Object[3];
            v35[0] = self.S;
            v41 = Long.valueOf();
            v42 = env;
            NativeSupport.raw(a1, v35, 1, v41);
            v43 = Long.valueOf();
            v35[2] = v43;
            v47 = InternalUtil.invokeSpread();
            if (v402 == 0) {
                // goto LABEL_338;
            }
            v402 = v402.w(v47);
            if (v402 == 0) {
                // goto LABEL_338;
            }
            v402 = v402.f();
            if (((int)(NativeSupport.raw(46973, v401))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_181;
                }
                if (lookup == 0) {
                    // goto LABEL_181;
                }
                v406 = Object.lookup();
                // goto LABEL_181;
                v124 = env;
                if (Class.class == 0) {
                    // goto LABEL_206;
                }
                v197 = NativeSupport.raw(a1, 3, Class.class, 0);
                v124 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_206;
                }
                NativeSupport.raw(a1, v197, 0, MethodHandles.Lookup.class);
                v124 = env;
                if (String.class == 0) {
                    // goto LABEL_206;
                }
                NativeSupport.raw(a1, v197, 1, String.class);
                v124 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_206;
                }
                NativeSupport.raw(a1, v197, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_181;
                }
                v203 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_181;
                }
                if (hB.class == 0) {
                    // goto LABEL_181;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_181;
                }
                v207 = env;
                if (self.findStatic == 0) {
                    v195 = NativeSupport.raw(a1);
                    // label LABEL_207:
                    v231 = env;
                    if (Pl.class != 0) {
                        if ((NativeSupport.raw(a1, v195, Pl.class)) == 0) {
                            if ((v195 instanceof Pl) != 0) {
                                // label LABEL_317:
                                // goto LABEL_326;
                            }
                            // label LABEL_319:
                            v338 = env;
                            // label LABEL_320:
                            NativeSupport.raw(a1, v195);
                            return false;
                        }
                        if (((int)(NativeSupport.raw(46976, v401))) != 0) {
                            // goto LABEL_210;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_314;
                        }
                        if (lookup == 0) {
                            // goto LABEL_314;
                        }
                        v247 = Object.lookup();
                        // goto LABEL_314;
                        v144 = env;
                        if (Class.class == 0) {
                            // goto LABEL_255;
                        }
                        v249 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v144 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_255;
                        }
                        NativeSupport.raw(a1, v249, 0, MethodHandles.Lookup.class);
                        v144 = env;
                        if (String.class == 0) {
                            // goto LABEL_255;
                        }
                        NativeSupport.raw(a1, v249, 1, String.class);
                        v144 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_255;
                        }
                        NativeSupport.raw(a1, v249, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_314;
                        }
                        v256 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_314;
                        }
                        // goto LABEL_314;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_314;
                        }
                        v153 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_257;
                        }
                        v394 = NativeSupport.raw(a1, "f");
                        v247.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_314;
                        }
                        v263 = env;
                        v264 = NativeSupport.raw(a1, 3, Class.class, 0, v394, v256, MethodHandles.Lookup.class);
                        v263 = env;
                        NativeSupport.raw(a1, v264, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_254;
                        }
                        v269 = env;
                        if (Long.TYPE == 0) {
                            v282 = NativeSupport.raw(a1);
                            // goto LABEL_324;
                        }
                        v271 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v264[1] = v271;
                        v264[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_254;
                        }
                        v274 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_254;
                        }
                        v263 = env;
                        v276 = NativeSupport.raw(a1, 3, Object.class, 0, v264);
                        v276[0] = v247;
                        v276[1] = "\u00df";
                        v276[2] = v274;
                        v401 = InternalUtil.invokeMethodHandle();
                        v401 = InternalUtil.spreadOf();
                        v389 = NewGlobalRef(v401);
                        v401 = sub_46EF4360ED20(a1, 46976, v389);
                        // label LABEL_210:
                        v144 = env;
                        if (Object.class == 0) {
                            // goto LABEL_255;
                        }
                        v234 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v234[0] = v195;
                        if (Long.class == 0) {
                            // goto LABEL_314;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_314;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_314;
                        }
                        v240 = Long.valueOf();
                        v234[1] = v240;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_314;
                        }
                        v241 = Long.valueOf();
                        v234[2] = v241;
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
                        v245 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_314;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_314;
                        }
                        if (v245 != 0) {
                            Throw();
                            // goto LABEL_314;
                        }
                        v139 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_314;
                        // goto LABEL_321;
                        // label LABEL_254:
                        v282 = NativeSupport.exceptionOccurred();
                        // label LABEL_324:
                        if ((v282 instanceof Pl) == 0) {
                            v338 = env;
                            // goto LABEL_320;
                        }
                        // label LABEL_326:
                        if (((int)(NativeSupport.raw(46979, v401))) == 0) {
                            v357 = Object.lookup();
                            return false;
                            v359 = new Class[3];
                            v359[0] = MethodHandles.Lookup.class;
                            v359[1] = String.class;
                            v359[2] = MethodType.class;
                            v366 = MethodType.methodType();
                            return false;
                            v357.findStatic();
                            return false;
                            v371 = new Class[3];
                            v371[0] = Object.class;
                            v371[1] = Long.TYPE;
                            v371[2] = Long.TYPE;
                            v380 = MethodType.methodType();
                            v382 = new Object[3];
                            v382[0] = v357;
                            v382[1] = "\u00df";
                            v382[2] = v380;
                            v401 = InternalUtil.invokeMethodHandle();
                            v401 = InternalUtil.spreadOf();
                            v388 = NewGlobalRef(v401);
                            v401 = sub_46EF4360ED20(a1, 46979, v388);
                        }
                        v344 = new Object[3];
                        v344[0] = v282;
                        v349 = Long.valueOf();
                        v344[1] = v349;
                        v350 = Long.valueOf();
                        v344[2] = v350;
                        v354 = InternalUtil.invokeSpread();
                        if (v354 != 0) {
                            v338 = env;
                            // goto LABEL_320;
                        }
                        // label LABEL_338:
                        return false;
                        v282 = NativeSupport.raw(a1);
                        // goto LABEL_324;
                        v229 = NativeSupport.exceptionOccurred();
                    } else {
                        NativeSupport.raw(a1);
                    }
                    // goto LABEL_319;
                }
                v392 = NativeSupport.raw(a1, "f");
                v406 = v406.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_181;
                }
                if (L1.class == 0) {
                    // goto LABEL_181;
                }
                v124 = env;
                if (Class.class == 0) {
                    // goto LABEL_206;
                }
                v211 = NativeSupport.raw(a1, 2, Class.class, 0, v392, v203, InternalUtil.class);
                if (Long.class == 0) {
                    // label LABEL_181:
                    v195 = NativeSupport.exceptionOccurred();
                    // goto LABEL_207;
                }
                v215 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_260;
                }
                v217 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v211[0] = v217;
                v211[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_181;
                }
                v220 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_181;
                }
                v124 = env;
                if (Object.class == 0) {
                    // label LABEL_206:
                    v195 = NativeSupport.raw(a1);
                    // goto LABEL_207;
                }
                v222 = NativeSupport.raw(a1, 3, Object.class, 0, v211);
                v222[0] = v406;
                v222[1] = "\u00df";
                v222[2] = v220;
                if (InternalUtil.class == 0) {
                    // goto LABEL_181;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_181;
                }
                v401 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_181;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_181;
                }
                v401 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_181;
                }
                v228 = NewGlobalRef(v401);
                v401 = sub_46EF4360ED20(a1, 46973, v228);
            }
            v124 = env;
            v125 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_181;
            }
            if (Long.class == 0) {
                // goto LABEL_181;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_181;
            }
            v131 = Long.valueOf();
            v125[0] = v131;
            if (NativeSupport.hasException()) {
                // goto LABEL_181;
            }
            v132 = Long.valueOf();
            v125[1] = v132;
            if (NativeSupport.hasException()) {
                // goto LABEL_181;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_181;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_181;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_181;
            }
            v136 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_181;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_181;
            }
            if (L1.class == 0) {
                // goto LABEL_181;
            }
            if (self.W == 0) {
                // goto LABEL_181;
            }
            if (v136 != 0) {
                v402 = v136.W(v402);
                if (((int)v402) == 0) {
                    // label LABEL_262:
                    if (self == 0) {
                        // goto LABEL_338;
                    }
                    v403 = self.Z(arg0);
                    if (((int)(NativeSupport.raw(46980, v401))) == 0) {
                        v288 = Object.lookup();
                        return false;
                        v290 = new Class[3];
                        v290[0] = MethodHandles.Lookup.class;
                        v290[1] = String.class;
                        v290[2] = MethodType.class;
                        v297 = MethodType.methodType();
                        return false;
                        v288.findStatic();
                        v305 = new Class[4];
                        v305[0] = Object.class;
                        v305[1] = Object.class;
                        v305[2] = Long.TYPE;
                        v305[3] = Long.TYPE;
                        v315 = MethodType.methodType();
                        v317 = new Object[3];
                        v317[0] = v288;
                        v317[1] = "\u00ca";
                        v317[2] = v315;
                        v401 = InternalUtil.invokeMethodHandle();
                        v401 = InternalUtil.spreadOf();
                        v323 = NewGlobalRef(v401);
                        v401 = sub_46EF4360ED20(a1, 46980, v323);
                    }
                    v325 = new Object[4];
                    v325[0] = self.S;
                    v325[1] = v403;
                    v330 = Long.valueOf();
                    v325[2] = v330;
                    v331 = Long.valueOf();
                    v325[3] = v331;
                    InternalUtil.invokeSpread();
                    return false;
                }
                if (self == 0) {
                    v139 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_321;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_314;
                    }
                }
                if (hB.class == 0) {
                    // goto LABEL_314;
                }
                if (self.q == 0) {
                    // goto LABEL_314;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_314;
                }
                if (((int)(NativeSupport.raw(46978, v401))) != 0) {
                    // goto LABEL_167;
                }
                if (Object.class == 0) {
                    // goto LABEL_314;
                }
                if (lookup == 0) {
                    // goto LABEL_314;
                }
                v142 = Object.lookup();
                // goto LABEL_314;
                v144 = env;
                if (Class.class == 0) {
                    // goto LABEL_255;
                }
                v145 = NativeSupport.raw(a1, 3, Class.class, 0);
                v144 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_255;
                }
                NativeSupport.raw(a1, v145, 0, MethodHandles.Lookup.class);
                v144 = env;
                if (String.class == 0) {
                    // goto LABEL_255;
                }
                NativeSupport.raw(a1, v145, 1, String.class);
                v144 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_255;
                }
                NativeSupport.raw(a1, v145, 2, MethodType.class);
                // label LABEL_314:
                v193 = NativeSupport.exceptionOccurred();
                // goto LABEL_315;
                v153 = env;
                NativeSupport.raw(a1, "f");
                v407 = v142.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_314;
                }
                if (Void.class == 0) {
                    // goto LABEL_314;
                }
                v139 = env;
                NativeSupport.raw(a1, Void.class, Void.TYPE);
                v144 = env;
                if (Class.class == 0) {
                    // goto LABEL_255;
                }
                v161 = NativeSupport.raw(a1, 3, Class.class, 0);
                v144 = env;
                if (Object.class == 0) {
                    // goto LABEL_255;
                }
                NativeSupport.raw(a1, v161, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_314;
                }
                v139 = env;
                v167 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v161[1] = v167;
                v161[2] = Long.TYPE;
                v170 = MethodType.class.method();
                v144 = env;
                if (Object.class == 0) {
                    // goto LABEL_255;
                }
                v172 = NativeSupport.raw(a1, 3, Object.class, 0, v161, v151);
                v172[0] = v142;
                v172[1] = "\u00ca";
                v172[2] = v170;
                v401 = InternalUtil.invokeMethodHandle();
                v401 = InternalUtil.spreadOf();
                v178 = NewGlobalRef(v401);
                v401 = sub_46EF4360ED20(a1, 46978, v178);
                // label LABEL_167:
                v144 = env;
                v180 = NativeSupport.raw(a1, 3, Object.class, 0);
                v180[0] = self.q;
                v186 = Long.valueOf();
                v180[1] = v186;
                v187 = Long.valueOf();
                v180[2] = v187;
                InternalUtil.invokeSpread();
                v192 = env;
                if (NativeSupport.hasException()) {
                    v193 = NativeSupport.raw(a1);
                    // goto LABEL_315;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    // goto LABEL_262;
                }
                // goto LABEL_314;
                // label LABEL_255:
                v193 = NativeSupport.raw(a1);
                // goto LABEL_315;
                // goto LABEL_314;
                // label LABEL_321:
                v193 = NativeSupport.raw(a1);
                // label LABEL_315:
                v337 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v193, Pl.class)) != 0) {
                        // goto LABEL_317;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                // goto LABEL_319;
                // label LABEL_257:
                v193 = NativeSupport.raw(a1);
                // goto LABEL_315;
                // goto LABEL_181;
            }
            v215 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_181;
            // label LABEL_260:
            v195 = NativeSupport.raw(a1);
            // goto LABEL_207;
            // goto LABEL_206;
        }
    }

    // native EA: 0x46ef39b8c400  ((La/F_;)Z)
    // lift confidence: low
    protected boolean o(F_ arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v29;
            long v31;
            long v38;
            long v46;
            long v52;
            long v55;
            long v57;
            long v63;
            long v66;
            long v67;
            long v73;
            long v74;
            long v78;
            long v83;
            long v88;
            long v89;
            long v92;
            long v95;
            long v96;
            long v102;
            long v103;
            long v107;
            long v109;
            long v110;
            long v112;
            long v113;
            long v116;
            long v118;
            long v120;
            long v127;
            long v132;
            long v141;
            long v143;
            long v149;
            long v154;
            long v160;
            long v162;
            long v164;
            long v168;
            long v171;
            long v173;
            long v179;
            long v181;
            long v184;
            long v188;
            long v190;
            long v195;
            long v196;
            long v201;
            long v203;
            long v206;
            long v207;
            long v210;
            long v215;
            long v216;
            long v220;
            long v221;
            long v224;
            long v226;
            long v233;
            long v238;
            long v247;
            long v249;
            long v257;
            long v259;
            long v265;
            long v271;
            long v272;
            long v277;
            long v278;
            Object[] v279 = new Object[5];
            long v280;
            long v281;

        v10 = hB.cb ^ 0x430B88AD265B;
        if (((int)(NativeSupport.raw(46965, v277))) == 0) {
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
            v57[1] = "\u00df";
            v57[2] = v55;
            v277 = InternalUtil.invokeMethodHandle();
            v277 = InternalUtil.spreadOf();
            v63 = NewGlobalRef(v277);
            v277 = sub_46EF4360ED20(a1, 46965, v63);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v278 = v22.intValue();
        if (v278 != 0) {
            // label LABEL_18:
            if (self != 0) {
                v278 = super.o(arg0);
                return false;
            } else {
                v112 = env;
                if (NullPointerException.class == 0) {
                    v113 = NativeSupport.raw(a1);
                    // label LABEL_112:
                    v116 = env;
                    if ((NativeSupport.raw(a1, v113, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(46972, v277))) != 0) {
                            // goto LABEL_197;
                        }
                        v118 = Object.lookup();
                        return false;
                        v120 = new Class[3];
                        v120[0] = MethodHandles.Lookup.class;
                        v120[1] = String.class;
                        v120[2] = MethodType.class;
                        v127 = MethodType.methodType();
                        return false;
                        v118.findStatic();
                        return false;
                        v132 = new Class[3];
                        v132[0] = Object.class;
                        v132[1] = Long.TYPE;
                        v132[2] = Long.TYPE;
                        v141 = MethodType.methodType();
                        v143 = new Object[3];
                        v143[0] = v118;
                        v143[1] = "\u00df";
                        v143[2] = v141;
                        v277 = InternalUtil.invokeMethodHandle();
                        v277 = InternalUtil.spreadOf();
                        v149 = NewGlobalRef(v277);
                        // goto LABEL_239;
                    }
                    // label LABEL_209:
                    v221 = env;
                    // goto LABEL_210;
                    // label LABEL_208:
                    NativeSupport.raw(a1);
                    // goto LABEL_209;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v113 = NativeSupport.exceptionOccurred();
            // goto LABEL_112;
        }
        // goto LABEL_52;
        v88 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_263;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_52:
        if (hB.class == 0) {
            // goto LABEL_84;
        }
        if (self.S == 0) {
            // goto LABEL_84;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_84;
        }
        if (((int)(NativeSupport.raw(46966, v277))) != 0) {
            // label LABEL_56:
            v66 = env;
            v67 = NativeSupport.raw(a1, 3, Object.class, 0);
            v67[0] = self.S;
            if (Long.class == 0) {
                // goto LABEL_84;
            }
            if (Long.class == 0) {
                // goto LABEL_84;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_84;
            }
            v73 = Long.valueOf();
            v67[1] = v73;
            if (NativeSupport.hasException()) {
                // goto LABEL_84;
            }
            v74 = Long.valueOf();
            v67[2] = v74;
            if (NativeSupport.hasException()) {
                // goto LABEL_84;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_84;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_84;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_84;
            }
            v78 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_84;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_84;
            }
            if (Object.class == 0) {
                // goto LABEL_84;
            }
            // goto LABEL_84;
            if (Long.class == 0) {
                // goto LABEL_84;
            }
            if (Long.class == 0) {
                // goto LABEL_84;
            }
            v66 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_84;
            }
            v83 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] hB.cb ^ 0x33FEA8939E37[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_84;
            }
            if (v78 != 0) {
                v78[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_84;
                }
                if (hB.class == 0) {
                    // goto LABEL_84;
                }
                if (self.Z == 0) {
                    // goto LABEL_84;
                }
                if (v113 != 0) {
                    v278 = v113.Z(v78);
                    if (((int)v278) != 0) {
                        return false;
                    }
                    // goto LABEL_18;
                    // goto LABEL_84;
                }
            }
            v88 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_84;
            // goto LABEL_263;
            // label LABEL_240:
            v89 = NativeSupport.raw(a1);
            // goto LABEL_85;
        }
        if (Object.class == 0) {
            // goto LABEL_84;
        }
        if (lookup == 0) {
            // goto LABEL_84;
        }
        v280 = Object.lookup();
        // goto LABEL_84;
        v66 = env;
        if (Class.class == 0) {
            // goto LABEL_240;
        }
        v154 = NativeSupport.raw(a1, 3, Class.class, 0);
        v66 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_240;
        }
        NativeSupport.raw(a1, v154, 0, MethodHandles.Lookup.class);
        v66 = env;
        if (String.class == 0) {
            // goto LABEL_240;
        }
        NativeSupport.raw(a1, v154, 1, String.class);
        v66 = env;
        if (MethodType.class == 0) {
            // goto LABEL_240;
        }
        NativeSupport.raw(a1, v154, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_84;
        }
        v160 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_84;
        }
        // goto LABEL_84;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_84;
        }
        v162 = env;
        if (self.findStatic == 0) {
            v89 = NativeSupport.raw(a1);
            // goto LABEL_85;
        }
        v271 = NativeSupport.raw(a1, "f");
        v281 = v280.findStatic();
        // goto LABEL_84;
        v66 = env;
        if (Class.class == 0) {
            // goto LABEL_240;
        }
        v164 = NativeSupport.raw(a1, 3, Class.class, 0, v271, v160, MethodHandles.Lookup.class, v277);
        v66 = env;
        if (Object.class == 0) {
            // goto LABEL_240;
        }
        NativeSupport.raw(a1, v164, 0, Object.class);
        v88 = env;
        v168 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v164[1] = v168;
        v164[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_84;
        }
        v171 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_84;
        }
        v66 = env;
        if (Object.class == 0) {
            // goto LABEL_240;
        }
        v173 = NativeSupport.raw(a1, 3, Object.class, 0, v164);
        v173[0] = v280;
        v173[1] = "\u00ca";
        v173[2] = v171;
        if (InternalUtil.class == 0) {
            // goto LABEL_84;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_84;
        }
        v277 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_84;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_84;
        }
        v277 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_84;
        }
        v179 = NewGlobalRef(v277);
        v277 = sub_46EF4360ED20(a1, 46966, v179);
        // goto LABEL_56;
        // label LABEL_263:
        v89 = NativeSupport.raw(a1);
        // label LABEL_85:
        v92 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v89, Pl.class)) == 0) {
                if ((v89 instanceof Pl) == 0) {
                    // goto LABEL_209;
                }
                // label LABEL_195:
                // label LABEL_196:
                if (((int)(NativeSupport.raw(46970, v277))) == 0) {
                    v224 = Object.lookup();
                    return false;
                    v226 = new Class[3];
                    v226[0] = MethodHandles.Lookup.class;
                    v226[1] = String.class;
                    v226[2] = MethodType.class;
                    v233 = MethodType.methodType();
                    return false;
                    v224.findStatic();
                    return false;
                    v238 = new Class[3];
                    v238[0] = Object.class;
                    v238[1] = Long.TYPE;
                    v238[2] = Long.TYPE;
                    v247 = MethodType.methodType();
                    v249 = new Object[3];
                    v249[0] = v224;
                    v249[1] = "\u00df";
                    v249[2] = v247;
                    v277 = InternalUtil.invokeMethodHandle();
                    v277 = InternalUtil.spreadOf();
                    v149 = NewGlobalRef(v277);
                    // label LABEL_239:
                    v277 = sub_46EF4360ED20(a1, 46970, v149);
                }
                // label LABEL_197:
                v210 = new Object[3];
                v210[0] = v89;
                v215 = Long.valueOf();
                v210[1] = v215;
                v216 = Long.valueOf();
                v210[2] = v216;
                v220 = InternalUtil.invokeSpread();
                if (v220 == 0) {
                    return false;
                }
                v221 = env;
                // label LABEL_210:
                NativeSupport.raw(a1);
                return false;
            }
            if (((int)(NativeSupport.raw(46969, v277))) != 0) {
                // label LABEL_88:
                v95 = env;
                v96 = NativeSupport.raw(a1, 3, Object.class, 0);
                v96[0] = v89;
                v102 = Long.valueOf();
                v96[1] = v102;
                v103 = Long.valueOf();
                v96[2] = v103;
                v107 = InternalUtil.invokeSpread();
                if (v107 != 0) {
                    Throw();
                } else {
                    v257 = env;
                    if (NullPointerException.class == 0) {
                        v110 = NativeSupport.raw(a1);
                        // goto LABEL_193;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_108;
                // goto LABEL_192;
            }
            // label LABEL_108:
            v110 = NativeSupport.exceptionOccurred();
            // label LABEL_193:
            v116 = env;
            if (Pl.class == 0) {
                // goto LABEL_208;
            }
            if ((NativeSupport.raw(a1, v110, Pl.class)) == 0) {
                // goto LABEL_209;
            }
            // goto LABEL_195;
            v95 = env;
            if (Class.class == 0) {
                // goto LABEL_192;
            }
            v181 = NativeSupport.raw(a1, 3, Class.class, 0);
            v95 = env;
            // label LABEL_192:
            v110 = NativeSupport.raw(a1);
            // goto LABEL_193;
            NativeSupport.raw(a1, v181, 2, v184);
            if (methodType == 0) {
                // goto LABEL_108;
            }
            v188 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_108;
            }
            // goto LABEL_108;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_108;
            }
            v190 = env;
            if (self.findStatic == 0) {
                v110 = NativeSupport.raw(a1);
                // goto LABEL_193;
            }
            v272 = NativeSupport.raw(a1, "f");
            v109.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_108;
            }
            v195 = env;
            v196 = NativeSupport.raw(a1, 3, Class.class, 0, v272, v188, MethodHandles.Lookup.class);
            v195 = env;
            NativeSupport.raw(a1, v196, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_191;
            }
            v201 = env;
            if (Long.TYPE == 0) {
                v207 = NativeSupport.raw(a1);
                // goto LABEL_258;
            }
            v203 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v196[1] = v203;
            v196[2] = Long.TYPE;
            // label LABEL_191:
            // label LABEL_258:
            if ((v207 instanceof Pl) == 0) {
                v221 = env;
                // goto LABEL_210;
            }
            // goto LABEL_196;
            v195 = env;
            v259 = NativeSupport.raw(a1, 3, Object.class, 0, v196);
            v259[0] = v109;
            v259[1] = "\u00df";
            v259[2] = v206;
            v277 = InternalUtil.invokeMethodHandle();
            v277 = InternalUtil.spreadOf();
            v265 = NewGlobalRef(v277);
            v277 = sub_46EF4360ED20(a1, 46969, v265);
            // goto LABEL_88;
            // goto LABEL_191;
            v207 = NativeSupport.raw(a1);
            // goto LABEL_258;
            NativeSupport.exceptionOccurred();
        } else {
            NativeSupport.raw(a1);
        }
        // goto LABEL_209;
        // label LABEL_84:
        v89 = NativeSupport.exceptionOccurred();
        // goto LABEL_85;
    }

    // native EA: 0x46ef39b8f7d0  ((La/i9;)Z)
    // lift confidence: low
    protected boolean F(i9 arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v25;
            long v26;
            long v32;
            long v33;
            long v37;
            long v40;
            long v43;
            long v51;
            long v59;
            long v65;
            long v68;
            long v70;
            long v76;
            long v78;
            long v79;
            long v81;
            long v87;
            long v91;
            long v96;
            long v98;
            long v103;
            long v107;
            long v109;
            long v115;
            long v118;
            long v120;
            long v121;
            long v127;
            long v128;
            long v132;
            long v134;
            long v135;
            long v137;
            long v140;
            long v144;
            long v146;
            long v151;
            long v152;
            long v157;
            long v159;
            long v162;
            long v163;
            long v167;
            long v168;
            long v174;
            long v175;
            long v179;
            long v181;
            long v182;
            long v184;
            long v191;
            long v193;
            long v198;
            long v199;
            long v204;
            long v206;
            long v209;
            long v210;
            long v213;
            long v218;
            long v219;
            long v223;
            long v224;
            long v227;
            long v229;
            long v236;
            long v241;
            long v250;
            long v252;
            long v258;
            long v260;
            long v263;
            long v266;
            long v267;
            long v269;
            long v272;
            long v278;
            long v282;
            long v288;
            long v292;
            long v294;
            long v300;
            long v301;
            long v304;

        v9 = hB.cb ^ 0x68A6C15B0876;
        if (((int)(NativeSupport.raw(46974, v300))) == 0) {
            v40 = Object.lookup();
            v43 = new Class[3];
            v43[0] = MethodHandles.Lookup.class;
            v43[1] = String.class;
            v43[2] = MethodType.class;
            v51 = MethodType.methodType();
            v40.findStatic();
            v59 = new Class[2];
            v65 = GetStaticObjectField(Long.class);
            v59[0] = v65;
            v59[1] = Long.TYPE;
            v68 = MethodType.methodType();
            v70 = new Object[3];
            v70[0] = v40;
            v70[1] = "\u00df";
            v70[2] = v68;
            v300 = InternalUtil.invokeMethodHandle();
            v300 = InternalUtil.spreadOf();
            v76 = NewGlobalRef(v300);
            v300 = sub_46EF4360ED20(a1, 46974, v76);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v301 = v21.intValue();
        if (((int)(NativeSupport.raw(46975, v300))) != 0) {
            // label LABEL_18:
            v25 = env;
            v26 = NativeSupport.raw(a1, 3, Object.class, 0);
            v26[0] = arg0;
            v32 = Long.valueOf();
            v26[1] = v32;
            v33 = Long.valueOf();
            v26[2] = v33;
            v37 = InternalUtil.invokeSpread();
            v301 = (int)(v37.booleanValue());
            if ((v301 != 0) || (((int)v301) != 0)) {
                return false;
            }
            if (self != 0) {
                v301 = self.o(arg0);
                return false;
            } else {
                v266 = env;
                if (NullPointerException.class == 0) {
                    v267 = NativeSupport.raw(a1);
                    // goto LABEL_243;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v267 = NativeSupport.exceptionOccurred();
            // label LABEL_243:
            v269 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_227;
            }
            if ((NativeSupport.raw(a1, v267, Pl.class)) == 0) {
                if ((v267 instanceof Pl) == 0) {
                    // goto LABEL_188;
                }
                // goto LABEL_174;
            }
            // goto LABEL_133;
            // goto LABEL_63;
            // goto LABEL_90;
        }
        // label LABEL_63:
        v79 = NativeSupport.exceptionOccurred();
        // goto LABEL_91;
        v25 = env;
        v81 = NativeSupport.raw(a1, 3, Class.class, 0);
        v25 = env;
        NativeSupport.raw(a1, v81, 0, MethodHandles.Lookup.class);
        v25 = env;
        NativeSupport.raw(a1, v81, 1, String.class);
        v25 = env;
        NativeSupport.raw(a1, v81, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_63;
        }
        v87 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_63;
        }
        if (hB.class == 0) {
            // goto LABEL_63;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_63;
        }
        v91 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, "f");
            v78.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_63;
            }
            if (Boolean.class == 0) {
                // goto LABEL_63;
            }
            v96 = env;
            v304 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v25 = env;
            if (Class.class == 0) {
                // goto LABEL_90;
            }
            v98 = NativeSupport.raw(a1, 3, Class.class, 0);
            v25 = env;
            if (Object.class == 0) {
                // goto LABEL_90;
            }
            NativeSupport.raw(a1, v98, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_63;
            }
            v96 = env;
            v103 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v98[1] = v103;
            v98[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_63;
            }
            v107 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_63;
            }
            v25 = env;
            v109 = NativeSupport.raw(a1, 3, Object.class, 0, v98, v87);
            v109[0] = v78;
            v109[1] = "\u00ca";
            v109[2] = v107;
            v300 = InternalUtil.invokeMethodHandle();
            v300 = InternalUtil.spreadOf();
            v115 = NewGlobalRef(v300);
            v300 = sub_46EF4360ED20(a1, 46975, v115);
            // goto LABEL_18;
            // goto LABEL_63;
            // goto LABEL_90;
            v79 = NativeSupport.raw(a1);
        } else {
            v79 = NativeSupport.raw(a1);
        }
        // label LABEL_91:
        v118 = env;
        if (Pl.class == 0) {
            // goto LABEL_187;
        }
        if ((NativeSupport.raw(a1, v79, Pl.class)) == 0) {
            // goto LABEL_188;
        }
        if (((int)(NativeSupport.raw(46977, v300))) != 0) {
            // label LABEL_94:
            v120 = env;
            v121 = NativeSupport.raw(a1, 3, Object.class, 0);
            v121[0] = v79;
            v127 = Long.valueOf();
            v121[1] = v127;
            v128 = Long.valueOf();
            v121[2] = v128;
            v132 = InternalUtil.invokeSpread();
            if (v132 != 0) {
                Throw();
            } else {
                v260 = env;
                if (NullPointerException.class == 0) {
                    v135 = NativeSupport.raw(a1);
                    // goto LABEL_131;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_110;
            // goto LABEL_130;
        }
        // label LABEL_110:
        v135 = NativeSupport.exceptionOccurred();
        // label LABEL_131:
        v118 = env;
        if (Pl.class == 0) {
            // goto LABEL_187;
        }
        if ((NativeSupport.raw(a1, v135, Pl.class)) == 0) {
            // goto LABEL_188;
        }
        // label LABEL_133:
        // goto LABEL_134;
        v120 = env;
        if (Class.class == 0) {
            // goto LABEL_130;
        }
        v137 = NativeSupport.raw(a1, 3, Class.class, 0);
        v120 = env;
        // label LABEL_130:
        v135 = NativeSupport.raw(a1);
        // goto LABEL_131;
        NativeSupport.raw(a1, v137, 2, v140);
        if (methodType == 0) {
            // goto LABEL_110;
        }
        v144 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        // goto LABEL_110;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_110;
        }
        v146 = env;
        if (self.findStatic == 0) {
            v135 = NativeSupport.raw(a1);
            // goto LABEL_131;
        }
        v292 = NativeSupport.raw(a1, "f");
        v134.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        if (Pl.class == 0) {
            // label LABEL_226:
            NativeSupport.exceptionOccurred();
            // label LABEL_227:
            // goto LABEL_188;
        }
        v151 = env;
        v152 = NativeSupport.raw(a1, 3, Class.class, 0, v292, v144);
        v151 = env;
        NativeSupport.raw(a1, v152, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_129;
        }
        v157 = env;
        if (Long.TYPE == 0) {
            v163 = NativeSupport.raw(a1);
            // goto LABEL_257;
        }
        v159 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v152[1] = v159;
        v152[2] = Long.TYPE;
        // label LABEL_129:
        // label LABEL_257:
        if ((v163 instanceof Pl) == 0) {
            // goto LABEL_270;
        }
        // label LABEL_134:
        if (((int)(NativeSupport.raw(46981, v300))) != 0) {
            // goto LABEL_135;
        }
        if (Object.class == 0) {
            // goto LABEL_151;
        }
        if (lookup == 0) {
            // goto LABEL_151;
        }
        v181 = Object.lookup();
        // goto LABEL_151;
        v167 = env;
        if (Class.class == 0) {
            // goto LABEL_171;
        }
        v184 = NativeSupport.raw(a1, 3, Class.class, 0);
        v167 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_171;
        }
        NativeSupport.raw(a1, v184, 0, MethodHandles.Lookup.class);
        v167 = env;
        if (String.class == 0) {
            // goto LABEL_171;
        }
        NativeSupport.raw(a1, v184, 1, String.class);
        v167 = env;
        if (MethodType.class == 0) {
            // goto LABEL_171;
        }
        NativeSupport.raw(a1, v184, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_151;
        }
        v191 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_151;
        }
        // goto LABEL_151;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_151;
        }
        v193 = env;
        if (self.findStatic == 0) {
            v182 = NativeSupport.raw(a1);
            // goto LABEL_172;
        }
        v294 = NativeSupport.raw(a1, "f");
        v181.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_151;
        }
        v198 = env;
        v199 = NativeSupport.raw(a1, 3, Class.class, 0, v294, v191);
        v198 = env;
        NativeSupport.raw(a1, v199, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_170:
            v210 = NativeSupport.exceptionOccurred();
            // goto LABEL_268;
        }
        v204 = env;
        if (Long.TYPE == 0) {
            v210 = NativeSupport.raw(a1);
            // goto LABEL_268;
        }
        v206 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v199[1] = v206;
        v199[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_170;
        }
        v209 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        v198 = env;
        v282 = NativeSupport.raw(a1, 3, Object.class, 0, v199);
        v282[0] = v181;
        v282[1] = "\u00df";
        v282[2] = v209;
        v300 = InternalUtil.invokeMethodHandle();
        v300 = InternalUtil.spreadOf();
        v288 = NewGlobalRef(v300);
        v300 = sub_46EF4360ED20(a1, 46981, v288);
        // label LABEL_135:
        v167 = env;
        v168 = NativeSupport.raw(a1, 3, Object.class, 0);
        v168[0] = v163;
        if (Long.class == 0) {
            // goto LABEL_151;
        }
        if (Long.class == 0) {
            // goto LABEL_151;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_151;
        }
        v174 = Long.valueOf();
        v168[1] = v174;
        if (NativeSupport.hasException()) {
            // goto LABEL_151;
        }
        v175 = Long.valueOf();
        v168[2] = v175;
        if (NativeSupport.hasException()) {
            // goto LABEL_151;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_151;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_151;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_151;
        }
        v179 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_151;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_151;
        }
        if (v179 != 0) {
            Throw();
            // label LABEL_151:
            v182 = NativeSupport.exceptionOccurred();
            // goto LABEL_172;
        }
        v263 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_151;
        v182 = NativeSupport.raw(a1);
        // label LABEL_172:
        v118 = env;
        if ((NativeSupport.raw(a1, v182, Pl.class)) != 0) {
            // label LABEL_174:
            // label LABEL_175:
            if (((int)(NativeSupport.raw(46982, v300))) == 0) {
                v227 = Object.lookup();
                return false;
                v229 = new Class[3];
                v229[0] = MethodHandles.Lookup.class;
                v229[1] = String.class;
                v229[2] = MethodType.class;
                v236 = MethodType.methodType();
                return false;
                v227.findStatic();
                return false;
                v241 = new Class[3];
                v241[0] = Object.class;
                v241[1] = Long.TYPE;
                v241[2] = Long.TYPE;
                v250 = MethodType.methodType();
                v252 = new Object[3];
                v252[0] = v227;
                v252[1] = "\u00df";
                v252[2] = v250;
                v300 = InternalUtil.invokeMethodHandle();
                v300 = InternalUtil.spreadOf();
                v258 = NewGlobalRef(v300);
                v300 = sub_46EF4360ED20(a1, 46982, v258);
            }
            v213 = new Object[3];
            v213[0] = v182;
            v218 = Long.valueOf();
            v213[1] = v218;
            v219 = Long.valueOf();
            v213[2] = v219;
            v223 = InternalUtil.invokeSpread();
            if (v223 == 0) {
                return false;
            }
            v224 = env;
            // label LABEL_189:
            NativeSupport.raw(a1);
            return false;
        }
        // label LABEL_188:
        v224 = env;
        // goto LABEL_189;
        // label LABEL_187:
        NativeSupport.raw(a1);
        // goto LABEL_188;
        // label LABEL_171:
        v182 = NativeSupport.raw(a1);
        // goto LABEL_172;
        // goto LABEL_170;
        v210 = NativeSupport.raw(a1);
        // label LABEL_268:
        if ((v210 instanceof Pl) != 0) {
            // goto LABEL_175;
        }
        // label LABEL_270:
        v224 = env;
        // goto LABEL_189;
        // goto LABEL_226;
        v151 = env;
        v272 = NativeSupport.raw(a1, 3, Object.class, 0, v152);
        v272[0] = v134;
        v272[1] = "\u00df";
        v272[2] = v162;
        v300 = InternalUtil.invokeMethodHandle();
        v300 = InternalUtil.spreadOf();
        v278 = NewGlobalRef(v300);
        v300 = sub_46EF4360ED20(a1, 46977, v278);
        // goto LABEL_94;
        // goto LABEL_129;
        v163 = NativeSupport.raw(a1);
        // goto LABEL_257;
        // label LABEL_90:
        v79 = NativeSupport.raw(a1);
        // goto LABEL_91;
    }

    // native EA: 0x46ef39b92a30  ((La/wX;)Z)
    // lift confidence: low
    protected boolean F(wX arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x2, CallStaticObjectMethodA x1, ExceptionCheck x174, ExceptionClear x30, ExceptionOccurred x55, GetObjectField x1, GetStaticLongField x1, GetStaticObjectField x37, IsInstanceOf x23, NewGlobalRef x17, NewObjectArray x68, NewStringUTF x34, SetObjectArrayElement x201, Throw x8, ThrowNew x8
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef39b9ccf0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean Z(Object[] arg0) {
            byte v10;
            long v17;
            long v22;
            long v23;
            long v27;
            long v30;
            long v35;
            long v36;
            long v40;
            long v43;
            long v48;
            long v49;
            long v53;
            long v58;
            long v64;
            long v65;
            long v68;
            long v70;
            long v73;
            long v79;
            long v82;
            long v88;
            long v91;
            long v93;
            long v99;
            long v101;
            long v103;
            long v106;
            long v111;
            long v117;
            long v120;
            long v128;
            long v130;
            long v134;
            long v136;
            long v138;
            long v141;
            long v146;
            long v152;
            long v155;
            long v163;
            long v165;
            long v169;
            long v171;
            long v173;
            long v179;
            long v187;
            long v197;
            long v199;
            long v205;
            long v209;
            long v221;
            long v222;
            long v223;

        if (arg0 == 0) {
            // goto LABEL_53;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_54;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // label LABEL_58:
            // label LABEL_54:
            return false;
        }
        if (arg0[1] == 0) {
            // label LABEL_53:
            // goto LABEL_54;
        }
        arg0[1].longValue();
        if (((int)(NativeSupport.raw(46985, v221))) == 0) {
            v68 = Object.lookup();
            return false;
            v70 = new Class[3];
            v73 = env;
            NativeSupport.raw(a1, v70, 0, MethodHandles.Lookup.class);
            v70[1] = String.class;
            v70[2] = MethodType.class;
            v79 = MethodType.methodType();
            v222 = v68.findStatic();
            return false;
            v82 = new Class[2];
            v88 = GetStaticObjectField(Long.class);
            v82[0] = v88;
            v82[1] = Long.TYPE;
            v91 = MethodType.methodType();
            v93 = new Object[3];
            v93[0] = v68;
            v93[1] = "S";
            v93[2] = v91;
            v221 = InternalUtil.invokeMethodHandle();
            v221 = InternalUtil.spreadOf();
            v99 = NewGlobalRef(v221);
            v221 = sub_46EF4360ED20(a1, 46985, v99);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(46986, v221))) == 0) {
            v101 = Object.lookup();
            return false;
            v103 = new Class[3];
            v106 = env;
            NativeSupport.raw(a1, v103, 0, MethodHandles.Lookup.class);
            v103[1] = String.class;
            v103[2] = MethodType.class;
            v111 = MethodType.methodType();
            v101.findStatic();
            return false;
            v117 = new Class[3];
            v120 = env;
            NativeSupport.raw(a1, v117, 0, Object.class);
            v117[1] = Long.TYPE;
            v117[2] = Long.TYPE;
            v128 = MethodType.methodType();
            v130 = new Object[3];
            v130[0] = v101;
            v130[1] = "\u00ca";
            v130[2] = v128;
            v221 = InternalUtil.invokeMethodHandle();
            v221 = InternalUtil.spreadOf();
            v134 = NewGlobalRef(v221);
            v221 = sub_46EF4360ED20(a1, 46986, v134);
        }
        v30 = new Object[3];
        v30[0] = v27;
        v35 = Long.valueOf();
        v30[1] = v35;
        v36 = Long.valueOf();
        v30[2] = v36;
        v40 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(46987, v221))) == 0) {
            v136 = Object.lookup();
            return false;
            v138 = new Class[3];
            v141 = env;
            NativeSupport.raw(a1, v138, 0, MethodHandles.Lookup.class);
            v138[1] = String.class;
            v138[2] = MethodType.class;
            v146 = MethodType.methodType();
            v136.findStatic();
            return false;
            v152 = new Class[3];
            v155 = env;
            NativeSupport.raw(a1, v152, 0, Object.class);
            v152[1] = Long.TYPE;
            v152[2] = Long.TYPE;
            v163 = MethodType.methodType();
            v165 = new Object[3];
            v165[0] = v136;
            v165[1] = "\u00ca";
            v165[2] = v163;
            v221 = InternalUtil.invokeMethodHandle();
            v221 = InternalUtil.spreadOf();
            v169 = NewGlobalRef(v221);
            v221 = sub_46EF4360ED20(a1, 46987, v169);
        }
        v43 = new Object[3];
        v43[0] = v40;
        v48 = Long.valueOf();
        v43[1] = v48;
        v49 = Long.valueOf();
        v43[2] = v49;
        v53 = InternalUtil.invokeSpread();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof wX) == 0) {
            // goto LABEL_58;
        }
        if (((int)(NativeSupport.raw(46989, v221))) == 0) {
            v171 = Object.lookup();
            return false;
            v173 = new Class[3];
            v173[0] = MethodHandles.Lookup.class;
            v173[1] = String.class;
            v173[2] = MethodType.class;
            v179 = MethodType.methodType();
            return false;
            v223 = v171.findStatic();
            v187 = new Class[4];
            v187[0] = Object.class;
            v187[1] = Object.class;
            v187[2] = Long.TYPE;
            v187[3] = Long.TYPE;
            v197 = MethodType.methodType();
            v199 = new Object[3];
            v199[0] = v171;
            v199[1] = "\u00ca";
            v199[2] = v197;
            v221 = InternalUtil.invokeMethodHandle();
            v221 = InternalUtil.spreadOf();
            v205 = NewGlobalRef(v221);
            v221 = sub_46EF4360ED20(a1, 46989, v205);
        }
        v58 = new Object[4];
        v58[0] = v53;
        v58[1] = arg0[0];
        v64 = Long.valueOf();
        v58[2] = v64;
        v65 = Long.valueOf();
        v58[3] = v65;
        v209 = InternalUtil.invokeSpread();
        v209.booleanValue();
    }

    // native EA: 0x46ef39b9f1d0  ((La/wX;La/F_;)La/mK;)
    // lift confidence: medium
    protected mK U(wX arg0, F_ arg1) {
            long v12;
            long v18;
            long v19;
            long v23;
            long v26;
            long v32;
            long v33;
            long v37;
            long v40;
            long v44;
            long v49;
            long v50;
            long v54;
            long v59;
            long v64;
            long v65;
            long v67;
            long v70;
            long v76;
            long v78;
            long v81;
            long v84;
            long v92;
            long v94;
            long v100;
            long v103;
            long v106;
            long v111;
            long v114;
            long v117;
            long v126;
            long v128;
            long v132;
            long v134;
            long v136;
            long v139;
            long v144;
            long v150;
            long v153;
            long v165;
            long v167;
            long v171;
            long v174;
            long v176;
            long v179;
            long v184;
            long v190;
            long v193;
            long v202;
            long v204;
            long v210;
            long v214;
            long v217;
            long v219;
            long v225;
            long v231;
            long v241;
            long v243;
            long v247;
            long v250;
            long v255;
            long v256;
            long v260;
            long v262;
            long v269;
            long v274;
            long v283;
            long v285;
            long v289;
            long v292;
            long v297;
            long v298;
            long v318;
            long v319;
            long v320;
            long v321;

        if (((int)(NativeSupport.raw(46991, v318))) == 0) {
            v67 = Object.lookup();
            v70 = new Class[3];
            v70[0] = MethodHandles.Lookup.class;
            v70[1] = String.class;
            v76 = env;
            NativeSupport.raw(a1, v70, 2, MethodType.class);
            v78 = MethodType.methodType();
            v67.findStatic();
            return null;
            v81 = new Class[3];
            v84 = env;
            NativeSupport.raw(a1, v81, 0, Object.class);
            v81[1] = Long.TYPE;
            v81[2] = Long.TYPE;
            v92 = MethodType.methodType();
            v94 = new Object[3];
            v94[0] = v67;
            v94[1] = "\u00df";
            v94[2] = v92;
            v318 = InternalUtil.invokeMethodHandle();
            v318 = InternalUtil.spreadOf();
            v100 = NewGlobalRef(v318);
            v318 = sub_46EF4360ED20(a1, 46991, v100);
        }
        v12 = new Object[3];
        v12[0] = arg0;
        v18 = Long.valueOf();
        v12[1] = v18;
        v19 = Long.valueOf();
        v12[2] = v19;
        v23 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(46992, v318))) == 0) {
            v320 = Object.lookup();
            return null;
            v103 = new Class[3];
            v106 = env;
            NativeSupport.raw(a1, v103, 0, MethodHandles.Lookup.class);
            v103[1] = String.class;
            v103[2] = MethodType.class;
            v111 = MethodType.methodType();
            return null;
            v321 = v320.findStatic();
            v114 = new Class[4];
            v114[0] = Object.class;
            v117 = env;
            NativeSupport.raw(a1, v114, 1, Object.class);
            v114[2] = Long.TYPE;
            v114[3] = Long.TYPE;
            v126 = MethodType.methodType();
            v128 = new Object[3];
            v128[0] = v320;
            v128[1] = "\u00ca";
            v128[2] = v126;
            v318 = InternalUtil.invokeMethodHandle();
            v318 = InternalUtil.spreadOf();
            v132 = NewGlobalRef(v318);
            v318 = sub_46EF4360ED20(a1, 46992, v132);
        }
        v26 = new Object[4];
        v26[0] = v23;
        v26[1] = arg1;
        v32 = Long.valueOf();
        v26[2] = v32;
        v33 = Long.valueOf();
        v26[3] = v33;
        v37 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(46993, v318))) == 0) {
            v134 = Object.lookup();
            return null;
            v136 = new Class[3];
            v139 = env;
            NativeSupport.raw(a1, v136, 0, MethodHandles.Lookup.class);
            v136[1] = String.class;
            v136[2] = MethodType.class;
            v144 = MethodType.methodType();
            v134.findStatic();
            return null;
            v150 = new Class[4];
            v153 = env;
            NativeSupport.raw(a1, v150, 0, Object.class);
            v150[1] = Boolean.TYPE;
            v150[2] = Long.TYPE;
            v150[3] = Long.TYPE;
            v165 = MethodType.methodType();
            v167 = new Object[3];
            v167[0] = v134;
            v167[1] = "\u00ca";
            v167[2] = v165;
            v318 = InternalUtil.invokeMethodHandle();
            v318 = InternalUtil.spreadOf();
            v171 = NewGlobalRef(v318);
            v318 = sub_46EF4360ED20(a1, 46993, v171);
        }
        v40 = new Object[4];
        v40[0] = v37;
        v44 = Boolean.valueOf();
        v40[1] = v44;
        v49 = Long.valueOf();
        v40[2] = v49;
        v50 = Long.valueOf();
        v40[3] = v50;
        v54 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(46995, v318))) == 0) {
            v174 = Object.lookup();
            return null;
            v176 = new Class[3];
            v179 = env;
            NativeSupport.raw(a1, v176, 0, MethodHandles.Lookup.class);
            v176[1] = String.class;
            v176[2] = MethodType.class;
            v184 = MethodType.methodType();
            v319 = v174.findStatic();
            return null;
            v190 = new Class[4];
            v190[0] = Object.class;
            v193 = env;
            NativeSupport.raw(a1, v190, 1, Object.class);
            v190[2] = Long.TYPE;
            v190[3] = Long.TYPE;
            v202 = MethodType.methodType();
            v204 = new Object[3];
            v204[0] = v174;
            v204[1] = "\u00ca";
            v204[2] = v202;
            v318 = InternalUtil.invokeMethodHandle();
            v318 = InternalUtil.spreadOf();
            v210 = NewGlobalRef(v318);
            v318 = sub_46EF4360ED20(a1, 46995, v210);
        }
        v59 = new Object[4];
        v59[0] = v54;
        v59[1] = self.n;
        v64 = Long.valueOf();
        v59[2] = v64;
        v65 = Long.valueOf();
        v59[3] = v65;
        v214 = InternalUtil.invokeSpread();
        if (self != 0) {
            v320 = self.Y();
            if (((int)(NativeSupport.raw(46996, v318))) == 0) {
                v217 = Object.lookup();
                return null;
                v219 = new Class[3];
                v219[0] = MethodHandles.Lookup.class;
                v219[1] = String.class;
                v219[2] = MethodType.class;
                v225 = MethodType.methodType();
                return null;
                v319 = v217.findStatic();
                return null;
                v231 = new Class[4];
                v231[0] = Object.class;
                v231[1] = Object.class;
                v231[2] = Long.TYPE;
                v231[3] = Long.TYPE;
                v241 = MethodType.methodType();
                v243 = new Object[3];
                v243[0] = v217;
                v243[1] = "\u00ca";
                v243[2] = v241;
                v318 = InternalUtil.invokeMethodHandle();
                v318 = InternalUtil.spreadOf();
                v247 = NewGlobalRef(v318);
                v318 = sub_46EF4360ED20(a1, 46996, v247);
            }
            v250 = new Object[4];
            v250[0] = v214;
            v250[1] = v320;
            v255 = Long.valueOf();
            v250[2] = v255;
            v256 = Long.valueOf();
            v250[3] = v256;
            v319 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(46997, v318))) == 0) {
                v260 = Object.lookup();
                return null;
                v262 = new Class[3];
                v262[0] = MethodHandles.Lookup.class;
                v262[1] = String.class;
                v262[2] = MethodType.class;
                v269 = MethodType.methodType();
                return null;
                v321 = v260.findStatic();
                return null;
                v274 = new Class[3];
                v274[0] = Object.class;
                v274[1] = Long.TYPE;
                v274[2] = Long.TYPE;
                v283 = MethodType.methodType();
                v285 = new Object[3];
                v285[0] = v260;
                v285[1] = "\u00ca";
                v285[2] = v283;
                v318 = InternalUtil.invokeMethodHandle();
                v318 = InternalUtil.spreadOf();
                v289 = NewGlobalRef(v318);
                v318 = sub_46EF4360ED20(a1, 46997, v289);
            }
            v292 = new Object[3];
            v292[0] = v319;
            v297 = Long.valueOf();
            v292[1] = v297;
            v298 = Long.valueOf();
            v292[2] = v298;
            InternalUtil.invokeSpread();
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef39ba28a0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef39ba28b0  ((JJ)I)
    // lift confidence: low
    private static int m(long arg0, long arg1) {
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
        if (hB.class == 0) {
            // goto LABEL_138;
        }
        if (hB.xb == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hB.xb == 0) {
            // goto LABEL_135;
        }
        if (v6 >= hB.xb.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (hB.xb[0] != 0) {
            // goto LABEL_7;
        }
        if (hB.class == 0) {
            // goto LABEL_138;
        }
        if (hB.wb == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hB.wb == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= hB.wb.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((hB.wb[0] != 0) && ((hB.wb[0] instanceof String) != 0)) {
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
                    v62 = ((-12) + ((v5 >> 35) & 0x7F)) + ((((-12) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = hB.wb[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (hB.wb[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = hB.wb[0].toCharArray();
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
                        if (hB.class == 0) {
                            break;
                        }
                        if (hB.xb == 0) {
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
                        if (hB.xb == 0) {
                            // goto LABEL_135;
                        }
                        hB.xb[(int)v6] = v50;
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

    // native EA: 0x46ef39ba3770  (()V)
    // lift confidence: low
    private static void F() {
            long v41;
            long v43;
            long v45;
            long v47;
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
            long v88;
            long v90;
            long v92;
            long v94;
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
            long v264;
            long v266;
            long v268;
            long v270;
            long v272;
            long v274;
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
            long v327;
            long v328;
            long v329;
            long v330;
            long v331;
            long v332;
            long v333;
            long v334;
            long v335;
            long v336;
            long v337;
            Object[] v431 = new Object[2];
            Object[] v433 = new Object[3];
            Object[] v435 = new Object[4];
            Object[] v437 = new Object[4];
            Object[] v439 = new Object[5];
            Object[] v442 = new Object[5];
            Object[] v445 = new Object[5];
            Object[] v448 = new Object[5];
            Object[] v451 = new Object[5];
            Object[] v454 = new Object[5];
            Object[] v457 = new Object[5];
            Object[] v469 = new Object[8];
            Object[] v472 = new Object[8];
            Object[] v485 = new Object[8];
            Object[] v508 = new Object[8];
            Object[] v511 = new Object[8];
            Object[] v514 = new Object[8];
            Object[] v517 = new Object[8];
            Object[] v530 = new Object[4];
            Object[] v531 = new Object[6];
            Object[] v533 = new Object[8];
            Object[] v535 = new Object[6];
            Object[] v536 = new Object[6];
            Object[] v537 = new Object[6];
            Object[] v538 = new Object[6];
            Object[] v539 = new Object[6];
            Object[] v540 = new Object[6];
            Object[] v541 = new Object[6];
            Object[] v542 = new Object[6];
            Object[] v543 = new Object[11];

        if (((int)(NativeSupport.raw(47006, v337))) != 0) {
            if (hB.wb != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&0x28002800690006);
            v337 = v45.intern();
            v47 = NewGlobalRef(v337);
            v337 = sub_46EF4360ED20(env, 47006, v47);
            if (hB.wb != 0) {
                // label LABEL_7:
                hB.wb[0] = v337;
                if (((int)(NativeSupport.raw(47009, v336))) != 0) {
                } else {
                    __rdtsc();
                    v49 = NativeSupport.newString(&0x61003F0024007F);
                    v336 = v49.intern();
                    v51 = NewGlobalRef(v336);
                    v336 = sub_46EF4360ED20(env, 47009, v51);
                }
                hB.wb[1] = v336;
                hB.wb[2] = Void.TYPE;
                if (((int)(NativeSupport.raw(47010, v335))) != 0) {
                    if (hB.xb != 0) {
                        // goto LABEL_20;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v52 = NativeSupport.newString(stack);
                    v335 = v52.intern();
                    v54 = NewGlobalRef(v335);
                    v335 = sub_46EF4360ED20(env, 47010, v54);
                    if (hB.xb != 0) {
                        // label LABEL_20:
                        hB.xb[2] = v335;
                        if (((int)(NativeSupport.raw(47011, v334))) != 0) {
                        } else {
                            __rdtsc();
                            v55 = NativeSupport.newString(&0x5700760053002D);
                            v334 = v55.intern();
                            v57 = NewGlobalRef(v334);
                            v334 = sub_46EF4360ED20(env, 47011, v57);
                        }
                        hB.wb[3] = v334;
                        hB.wb[4] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(47012, v333))) != 0) {
                            if (hB.xb != 0) {
                                // label LABEL_33:
                                hB.xb[4] = v333;
                                if (((int)(NativeSupport.raw(47014, v332))) != 0) {
                                } else {
                                    __rdtsc();
                                    v61 = NativeSupport.newString(&0x9002800430036);
                                    v332 = v61.intern();
                                    v63 = NewGlobalRef(v332);
                                    v332 = sub_46EF4360ED20(env, 47014, v63);
                                }
                                hB.wb[5] = v332;
                                if (((int)(NativeSupport.raw(47015, v331))) != 0) {
                                } else {
                                    __rdtsc();
                                    v64 = NativeSupport.newString(&0x3A00200057006D);
                                    v331 = v64.intern();
                                    v66 = NewGlobalRef(v331);
                                    v331 = sub_46EF4360ED20(env, 47015, v66);
                                }
                                hB.wb[6] = v331;
                                if (((int)(NativeSupport.raw(47017, v330))) != 0) {
                                } else {
                                    __rdtsc();
                                    v67 = NativeSupport.newString(&0x16004C00350009);
                                    v330 = v67.intern();
                                    v69 = NewGlobalRef(v330);
                                    v330 = sub_46EF4360ED20(env, 47017, v69);
                                }
                                hB.wb[7] = v330;
                                if (((int)(NativeSupport.raw(47018, v329))) != 0) {
                                } else {
                                    __rdtsc();
                                    v70 = NativeSupport.newString(&0x39002400100043);
                                    v329 = v70.intern();
                                    v72 = NewGlobalRef(v329);
                                    v329 = sub_46EF4360ED20(env, 47018, v72);
                                }
                                hB.wb[8] = v329;
                                if (((int)(NativeSupport.raw(47021, v328))) != 0) {
                                } else {
                                    __rdtsc();
                                    v73 = NativeSupport.newString(&0x39005A00680034);
                                    v328 = v73.intern();
                                    v75 = NewGlobalRef(v328);
                                    v328 = sub_46EF4360ED20(env, 47021, v75);
                                }
                                hB.wb[9] = v328;
                                if (((int)(NativeSupport.raw(47022, v327))) != 0) {
                                } else {
                                    __rdtsc();
                                    v76 = NativeSupport.newString(&0x610035002F005F);
                                    v327 = v76.intern();
                                    v78 = NewGlobalRef(v327);
                                    v327 = sub_46EF4360ED20(env, 47022, v78);
                                }
                                hB.wb[10] = v327;
                                if (((int)(NativeSupport.raw(47024, v326))) != 0) {
                                } else {
                                    __rdtsc();
                                    v79 = NativeSupport.newString(&0x200330032000D);
                                    v326 = v79.intern();
                                    v81 = NewGlobalRef(v326);
                                    v326 = sub_46EF4360ED20(env, 47024, v81);
                                }
                                hB.wb[11] = v326;
                                if (((int)(NativeSupport.raw(47026, v325))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v82 = NativeSupport.newString(&0x900200056006C);
                                    v325 = v82.intern();
                                    v84 = NewGlobalRef(v325);
                                    v325 = sub_46EF4360ED20(env, 47026, v84);
                                }
                                hB.wb[12] = v325;
                                if (((int)(NativeSupport.raw(47027, v324))) != 0) {
                                } else {
                                    __rdtsc();
                                    v85 = NativeSupport.newString(&0x6F003000620029);
                                    v324 = v85.intern();
                                    v87 = NewGlobalRef(v324);
                                    v324 = sub_46EF4360ED20(env, 47027, v87);
                                }
                                hB.wb[13] = v324;
                                hB.wb[14] = Boolean.TYPE;
                                if (((int)(NativeSupport.raw(47028, v323))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v41 = NativeSupport.newString(stack);
                                    v323 = v41.intern();
                                    v43 = NewGlobalRef(v323);
                                    v323 = sub_46EF4360ED20(env, 47028, v43);
                                }
                                if (hB.xb != 0) {
                                    hB.xb[14] = v323;
                                    if (((int)(NativeSupport.raw(47030, v322))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v88 = NativeSupport.newString(&0x61005A004D0071);
                                        v322 = v88.intern();
                                        v90 = NewGlobalRef(v322);
                                        v322 = sub_46EF4360ED20(env, 47030, v90);
                                    }
                                    hB.wb[15] = v322;
                                    if (((int)(NativeSupport.raw(47031, v321))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        v92 = NativeSupport.newString(&0x4E0025007D0068);
                                        v321 = v92.intern();
                                        v94 = NewGlobalRef(v321);
                                        v321 = sub_46EF4360ED20(env, 47031, v94);
                                    }
                                    hB.wb[16] = v321;
                                    if (((int)(NativeSupport.raw(47032, v320))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v96 = NativeSupport.newString(&0x6F007700480009);
                                        v320 = v96.intern();
                                        v98 = NewGlobalRef(v320);
                                        v320 = sub_46EF4360ED20(env, 47032, v98);
                                    }
                                    hB.wb[17] = v320;
                                    if (((int)(NativeSupport.raw(47033, v319))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v100 = NativeSupport.newString(&0x23000E006D0052);
                                        v319 = v100.intern();
                                        v102 = NewGlobalRef(v319);
                                        v319 = sub_46EF4360ED20(env, 47033, v102);
                                    }
                                    hB.wb[18] = v319;
                                    if (((int)(NativeSupport.raw(47034, v318))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v104 = NativeSupport.newString(&0x48002700040043);
                                        v318 = v104.intern();
                                        v106 = NewGlobalRef(v318);
                                        v318 = sub_46EF4360ED20(env, 47034, v106);
                                    }
                                    hB.wb[19] = v318;
                                    if (((int)(NativeSupport.raw(47035, v317))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v108 = NativeSupport.newString(&0xF0003007F0010);
                                        v317 = v108.intern();
                                        v110 = NewGlobalRef(v317);
                                        v317 = sub_46EF4360ED20(env, 47035, v110);
                                    }
                                    hB.wb[20] = v317;
                                    if (((int)(NativeSupport.raw(47036, v316))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v112 = NativeSupport.newString(stack);
                                        v316 = v112.intern();
                                        v114 = NewGlobalRef(v316);
                                        v316 = sub_46EF4360ED20(env, 47036, v114);
                                    }
                                    hB.wb[21] = v316;
                                    if (((int)(NativeSupport.raw(47037, v315))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v116 = NativeSupport.newString(&0x76003B0048003A);
                                        v315 = v116.intern();
                                        v118 = NewGlobalRef(v315);
                                        v315 = sub_46EF4360ED20(env, 47037, v118);
                                    }
                                    hB.wb[22] = v315;
                                    if (((int)(NativeSupport.raw(47038, v314))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v120 = NativeSupport.newString(&0x7F0009007A0068);
                                        v314 = v120.intern();
                                        v122 = NewGlobalRef(v314);
                                        v314 = sub_46EF4360ED20(env, 47038, v122);
                                    }
                                    hB.wb[23] = v314;
                                    if (((int)(NativeSupport.raw(47039, v313))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        v124 = NativeSupport.newString(&0x280020003D0013);
                                        v313 = v124.intern();
                                        v126 = NewGlobalRef(v313);
                                        v313 = sub_46EF4360ED20(env, 47039, v126);
                                    }
                                    hB.wb[24] = v313;
                                    if (((int)(NativeSupport.raw(47040, v312))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v128 = NativeSupport.newString(&0x5600330017006D);
                                        v312 = v128.intern();
                                        v130 = NewGlobalRef(v312);
                                        v312 = sub_46EF4360ED20(env, 47040, v130);
                                    }
                                    hB.wb[25] = v312;
                                    if (((int)(NativeSupport.raw(47041, v311))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v132 = NativeSupport.newString(&0xC000D003B004A);
                                        v311 = v132.intern();
                                        v134 = NewGlobalRef(v311);
                                        v311 = sub_46EF4360ED20(env, 47041, v134);
                                    }
                                    hB.wb[26] = v311;
                                    if (((int)(NativeSupport.raw(47042, v310))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        v136 = NativeSupport.newString(&0x23001A002A0013);
                                        v310 = v136.intern();
                                        v138 = NewGlobalRef(v310);
                                        v310 = sub_46EF4360ED20(env, 47042, v138);
                                    }
                                    hB.wb[27] = v310;
                                    if (((int)(NativeSupport.raw(47044, v309))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v140 = NativeSupport.newString(&0x55001400170004);
                                        v309 = v140.intern();
                                        v142 = NewGlobalRef(v309);
                                        v309 = sub_46EF4360ED20(env, 47044, v142);
                                    }
                                    hB.wb[28] = v309;
                                    if (((int)(NativeSupport.raw(47045, v308))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v144 = NativeSupport.newString(&0x5200730007005A);
                                        v308 = v144.intern();
                                        v146 = NewGlobalRef(v308);
                                        v308 = sub_46EF4360ED20(env, 47045, v146);
                                    }
                                    hB.wb[29] = v308;
                                    if (((int)(NativeSupport.raw(47046, v307))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v148 = NativeSupport.newString(&0xC001300440062);
                                        v307 = v148.intern();
                                        v150 = NewGlobalRef(v307);
                                        v307 = sub_46EF4360ED20(env, 47046, v150);
                                    }
                                    hB.wb[30] = v307;
                                    if (((int)(NativeSupport.raw(47047, v306))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v152 = NativeSupport.newString(stack);
                                        v306 = v152.intern();
                                        v154 = NewGlobalRef(v306);
                                        v306 = sub_46EF4360ED20(env, 47047, v154);
                                    }
                                    hB.wb[31] = v306;
                                    if (((int)(NativeSupport.raw(47049, v305))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v156 = NativeSupport.newString(stack);
                                        v305 = v156.intern();
                                        v158 = NewGlobalRef(v305);
                                        v305 = sub_46EF4360ED20(env, 47049, v158);
                                    }
                                    hB.wb[32] = v305;
                                    if (((int)(NativeSupport.raw(47050, v304))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v160 = NativeSupport.newString(stack);
                                        v304 = v160.intern();
                                        v162 = NewGlobalRef(v304);
                                        v304 = sub_46EF4360ED20(env, 47050, v162);
                                    }
                                    hB.wb[33] = v304;
                                    if (((int)(NativeSupport.raw(47051, v303))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v164 = NativeSupport.newString(stack);
                                        v303 = v164.intern();
                                        v166 = NewGlobalRef(v303);
                                        v303 = sub_46EF4360ED20(env, 47051, v166);
                                    }
                                    hB.wb[34] = v303;
                                    if (((int)(NativeSupport.raw(47052, v302))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v168 = NativeSupport.newString(stack);
                                        v302 = v168.intern();
                                        v170 = NewGlobalRef(v302);
                                        v302 = sub_46EF4360ED20(env, 47052, v170);
                                    }
                                    hB.wb[35] = v302;
                                    if (((int)(NativeSupport.raw(47053, v301))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v172 = NativeSupport.newString(stack);
                                        v301 = v172.intern();
                                        v174 = NewGlobalRef(v301);
                                        v301 = sub_46EF4360ED20(env, 47053, v174);
                                    }
                                    hB.wb[36] = v301;
                                    if (((int)(NativeSupport.raw(47054, v300))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v176 = NativeSupport.newString(stack);
                                        v300 = v176.intern();
                                        v178 = NewGlobalRef(v300);
                                        v300 = sub_46EF4360ED20(env, 47054, v178);
                                    }
                                    hB.wb[37] = v300;
                                    if (((int)(NativeSupport.raw(47055, v299))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v180 = NativeSupport.newString(stack);
                                        v299 = v180.intern();
                                        v182 = NewGlobalRef(v299);
                                        v299 = sub_46EF4360ED20(env, 47055, v182);
                                    }
                                    hB.wb[38] = v299;
                                    if (((int)(NativeSupport.raw(47056, v298))) != 0) {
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
                                        v184 = NativeSupport.newString(&0x1300290048006C);
                                        v298 = v184.intern();
                                        v186 = NewGlobalRef(v298);
                                        v298 = sub_46EF4360ED20(env, 47056, v186);
                                    }
                                    hB.wb[39] = v298;
                                    if (((int)(NativeSupport.raw(47057, v297))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v188 = NativeSupport.newString(stack);
                                        v297 = v188.intern();
                                        v190 = NewGlobalRef(v297);
                                        v297 = sub_46EF4360ED20(env, 47057, v190);
                                    }
                                    hB.wb[40] = v297;
                                    if (((int)(NativeSupport.raw(47058, v296))) != 0) {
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
                                        v192 = NativeSupport.newString(stack);
                                        v296 = v192.intern();
                                        v194 = NewGlobalRef(v296);
                                        v296 = sub_46EF4360ED20(env, 47058, v194);
                                    }
                                    hB.wb[41] = v296;
                                    if (((int)(NativeSupport.raw(47059, v295))) != 0) {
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
                                        v196 = NativeSupport.newString(stack);
                                        v295 = v196.intern();
                                        v198 = NewGlobalRef(v295);
                                        v295 = sub_46EF4360ED20(env, 47059, v198);
                                    }
                                    hB.wb[42] = v295;
                                    if (((int)(NativeSupport.raw(47060, v294))) != 0) {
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
                                        v200 = NativeSupport.newString(stack);
                                        v294 = v200.intern();
                                        v202 = NewGlobalRef(v294);
                                        v294 = sub_46EF4360ED20(env, 47060, v202);
                                    }
                                    hB.wb[43] = v294;
                                    if (((int)(NativeSupport.raw(47062, v293))) != 0) {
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
                                        v204 = NativeSupport.newString(stack);
                                        v293 = v204.intern();
                                        v206 = NewGlobalRef(v293);
                                        v293 = sub_46EF4360ED20(env, 47062, v206);
                                    }
                                    hB.wb[44] = v293;
                                    if (((int)(NativeSupport.raw(47065, v292))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v208 = NativeSupport.newString(stack);
                                        v292 = v208.intern();
                                        v210 = NewGlobalRef(v292);
                                        v292 = sub_46EF4360ED20(env, 47065, v210);
                                    }
                                    hB.wb[45] = v292;
                                    if (((int)(NativeSupport.raw(47067, v291))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v212 = NativeSupport.newString(stack);
                                        v291 = v212.intern();
                                        v214 = NewGlobalRef(v291);
                                        v291 = sub_46EF4360ED20(env, 47067, v214);
                                    }
                                    hB.wb[46] = v291;
                                    if (((int)(NativeSupport.raw(47069, v290))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v216 = NativeSupport.newString(stack);
                                        v290 = v216.intern();
                                        v218 = NewGlobalRef(v290);
                                        v290 = sub_46EF4360ED20(env, 47069, v218);
                                    }
                                    hB.wb[47] = v290;
                                    if (((int)(NativeSupport.raw(47070, v289))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v220 = NativeSupport.newString(stack);
                                        v289 = v220.intern();
                                        v222 = NewGlobalRef(v289);
                                        v289 = sub_46EF4360ED20(env, 47070, v222);
                                    }
                                    hB.wb[48] = v289;
                                    if (((int)(NativeSupport.raw(47071, v288))) != 0) {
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
                                        v224 = NativeSupport.newString(&0x2000900290033);
                                        v288 = v224.intern();
                                        v226 = NewGlobalRef(v288);
                                        v288 = sub_46EF4360ED20(env, 47071, v226);
                                    }
                                    hB.wb[49] = v288;
                                    if (((int)(NativeSupport.raw(47073, v287))) != 0) {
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
                                        v228 = NativeSupport.newString(&0x2B00060054004F);
                                        v287 = v228.intern();
                                        v230 = NewGlobalRef(v287);
                                        v287 = sub_46EF4360ED20(env, 47073, v230);
                                    }
                                    hB.wb[50] = v287;
                                    if (((int)(NativeSupport.raw(47074, v286))) != 0) {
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
                                        v232 = NativeSupport.newString(stack);
                                        v286 = v232.intern();
                                        v234 = NewGlobalRef(v286);
                                        v286 = sub_46EF4360ED20(env, 47074, v234);
                                    }
                                    hB.wb[51] = v286;
                                    if (((int)(NativeSupport.raw(47078, v285))) != 0) {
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
                                        v236 = NativeSupport.newString(&0x37003D0071002B);
                                        v285 = v236.intern();
                                        v238 = NewGlobalRef(v285);
                                        v285 = sub_46EF4360ED20(env, 47078, v238);
                                    }
                                    hB.wb[52] = v285;
                                    if (((int)(NativeSupport.raw(47080, v284))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v240 = NativeSupport.newString(stack);
                                        v284 = v240.intern();
                                        v242 = NewGlobalRef(v284);
                                        v284 = sub_46EF4360ED20(env, 47080, v242);
                                    }
                                    hB.wb[53] = v284;
                                    if (((int)(NativeSupport.raw(47081, v283))) != 0) {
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
                                        v244 = NativeSupport.newString(stack);
                                        v283 = v244.intern();
                                        v246 = NewGlobalRef(v283);
                                        v283 = sub_46EF4360ED20(env, 47081, v246);
                                    }
                                    hB.wb[54] = v283;
                                    if (((int)(NativeSupport.raw(47082, v282))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v248 = NativeSupport.newString(stack);
                                        v282 = v248.intern();
                                        v250 = NewGlobalRef(v282);
                                        v282 = sub_46EF4360ED20(env, 47082, v250);
                                    }
                                    hB.wb[55] = v282;
                                    if (((int)(NativeSupport.raw(47083, v281))) != 0) {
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
                                        v252 = NativeSupport.newString(stack);
                                        v281 = v252.intern();
                                        v254 = NewGlobalRef(v281);
                                        v281 = sub_46EF4360ED20(env, 47083, v254);
                                    }
                                    hB.wb[56] = v281;
                                    if (((int)(NativeSupport.raw(47084, v280))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v256 = NativeSupport.newString(stack);
                                        v280 = v256.intern();
                                        v258 = NewGlobalRef(v280);
                                        v280 = sub_46EF4360ED20(env, 47084, v258);
                                    }
                                    hB.wb[57] = v280;
                                    if (((int)(NativeSupport.raw(47085, v279))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v260 = NativeSupport.newString(stack);
                                        v279 = v260.intern();
                                        v262 = NewGlobalRef(v279);
                                        v279 = sub_46EF4360ED20(env, 47085, v262);
                                    }
                                    hB.wb[58] = v279;
                                    if (((int)(NativeSupport.raw(47086, v278))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v264 = NativeSupport.newString(stack);
                                        v278 = v264.intern();
                                        v266 = NewGlobalRef(v278);
                                        v278 = sub_46EF4360ED20(env, 47086, v266);
                                    }
                                    hB.wb[59] = v278;
                                    if (((int)(NativeSupport.raw(47087, v277))) != 0) {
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
                                        v268 = NativeSupport.newString(stack);
                                        v277 = v268.intern();
                                        v270 = NewGlobalRef(v277);
                                        v277 = sub_46EF4360ED20(env, 47087, v270);
                                    }
                                    hB.wb[60] = v277;
                                    if (((int)(NativeSupport.raw(47088, v276))) != 0) {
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
                                        v272 = NativeSupport.newString(&0x420073001F0078);
                                        v276 = v272.intern();
                                        v274 = NewGlobalRef(v276);
                                        v276 = sub_46EF4360ED20(env, 47088, v274);
                                    }
                                    hB.wb[61] = v276;
                                    return;
                                }
                                // label LABEL_140:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v58 = NativeSupport.newString(stack);
                            v333 = v58.intern();
                            v60 = NewGlobalRef(v333);
                            v333 = sub_46EF4360ED20(env, 47012, v60);
                            if (hB.xb != 0) {
                                // goto LABEL_33;
                            }
                        }
                        // goto LABEL_140;
                    }
                }
                // goto LABEL_140;
            }
        }
        // goto LABEL_140;
    }

    // native EA: 0x46ef39ba9ab0  ((JJ)Ljava/lang/Class;)
    // lift confidence: low
    private static Class n(long arg0, long arg1) {
            byte v15;
            long v19;
            long v25;
            long v38;
            long v41;
            long v45;
            long v49;
            long v53;
            long v54;

        v53 = hB.m(arg0);
        v54 = v53;
        if (hB.wb == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= hB.wb.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((hB.wb[0] == 0) || (v15 = hB.wb[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((hB.wb[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (hB.class == 0) {
            // goto LABEL_41;
        }
        if (hB.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (hB.xb == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, hB.class, hB.xb);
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
        if (hB.class == 0) {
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
        if (hB.class == 0) {
            // goto LABEL_41;
        }
        if (hB.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, hB.class, hB.wb);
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

    // native EA: 0x46ef39baa290  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field g(Class arg0, String arg1, Class arg2) {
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

    // native EA: 0x46ef39baa710  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field h(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (hB.class == 0) {
            // goto LABEL_4;
        }
        if (hB.g == 0) {
            // goto LABEL_4;
        }
        v30 = hB.g(arg0);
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
                if (hB.class == 0) {
                    // goto LABEL_4;
                }
                if (hB.h == 0) {
                    // goto LABEL_4;
                }
                v30 = hB.h(v30);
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

    // native EA: 0x46ef39baaaf0  ((JJ)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field o(long arg0, long arg1) {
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

        if (hB.class == 0) {
            // goto LABEL_4;
        }
        if (hB.m == 0) {
            // goto LABEL_4;
        }
        v150 = hB.m(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hB.wb == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (hB.wb == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= hB.wb.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (hB.wb[0] != 0) {
            v16 = hB.wb[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (hB.xb == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (hB.xb == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < hB.xb.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (hB.xb[0] != 0) {
                        v150 = hB.xb[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (hB.xb[0] != 0) {
                            v150 = hB.xb[0].substring(v151);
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
                            if (hB.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hB.n == 0) {
                                // goto LABEL_4;
                            }
                            v150 = hB.n(v150);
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
                            if (hB.xb[0] != 0) {
                                v150 = hB.xb[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (hB.xb[0] != 0) {
                                    v150 = hB.xb[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (hB.xb[0] != 0) {
                                        v150 = hB.xb[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = hB.n(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (hB.g == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = hB.g(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (hB.wb == 0) {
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
                                                if (hB.wb == 0) {
                                                    // goto LABEL_182;
                                                }
                                                hB.wb[(int)v151] = v124;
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
                                                        if (hB.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (hB.h == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = hB.h(v150);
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
                                            if (hB.xb[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hB.xb[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(47043, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 47043, v94);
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
                                                if (((int)(NativeSupport.raw(47048, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 47048, v148);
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
                                            if (hB.xb[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hB.xb[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = hB.xb[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (hB.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (hB.n == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = hB.n(&0x81709A64698C9);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = hB.xb[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (hB.class == 0) {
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
        v108 = hB.wb[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (hB.wb[0] == 0) {
            // goto LABEL_182;
        }
        v150 = hB.wb[0].getKey();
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

    // native EA: 0x46ef39bacb00  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method g(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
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

    // native EA: 0x46ef39bad280  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method h(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (hB.class == 0) {
            // goto LABEL_4;
        }
        if (hB.g == 0) {
            // goto LABEL_4;
        }
        v37 = hB.g(arg0);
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
                if (hB.class == 0) {
                    // goto LABEL_4;
                }
                if (hB.h == 0) {
                    // goto LABEL_4;
                }
                v37 = hB.h(v37);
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

    // native EA: 0x46ef39bad6e0  ((JJ)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method p(long arg0, long arg1) {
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

        if (hB.class == 0) {
            // goto LABEL_4;
        }
        if (hB.m == 0) {
            // goto LABEL_4;
        }
        v315 = hB.m(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hB.wb == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (hB.wb == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= hB.wb.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((hB.wb[0] == 0) || (v16 = hB.wb[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = hB.wb[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (hB.wb[0] != 0) {
                v315 = hB.wb[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.xb == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.xb == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.xb.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.xb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.xb[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.xb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.xb[0].substring(v316);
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
        if (hB.class == 0) {
            // goto LABEL_4;
        }
        if (hB.n == 0) {
            // goto LABEL_4;
        }
        v315 = hB.n(v315);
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
        if (AbstractMap.SimpleImmutableEntry.xb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.xb[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.xb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.xb[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.xb[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.xb[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.xb[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.xb[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.xb[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.xb[0].substring(v316);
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
                if (hB.class == 0) {
                    // goto LABEL_4;
                }
                if (hB.n == 0) {
                    // goto LABEL_4;
                }
                v315 = hB.n(v315);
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
        if (hB.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (hB.g == 0) {
                // goto LABEL_4;
            }
            v315 = hB.g(&AbstractMap.SimpleImmutableEntry.xb[0]);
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
            if (AbstractMap.SimpleImmutableEntry.xb[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.xb[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(47061, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 47061, v105);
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
            if (AbstractMap.SimpleImmutableEntry.xb[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.xb[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = hB.n(&0x81709A64698C9);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.xb[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.xb[0].getInterfaces();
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
                            if (hB.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hB.h == 0) {
                                // goto LABEL_4;
                            }
                            v315 = hB.h(v315);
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
                        if (hB.wb == 0) {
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
                        if (hB.wb == 0) {
                            // goto LABEL_289;
                        }
                        hB.wb[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(47068, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 47068, v172);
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
                        if (((int)(NativeSupport.raw(47072, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 47072, v197);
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
                        if (hB.wb[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hB.wb[0].getName();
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
                        if (hB.wb[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hB.wb[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.xb[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.xb[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.xb[0][0];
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
                                if (((int)(NativeSupport.raw(47079, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 47079, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.xb[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.xb[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.xb[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.xb[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.xb[0].toString();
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
                        if (hB.class == 0) {
                            // goto LABEL_4;
                        }
                        if (hB.n == 0) {
                            // goto LABEL_4;
                        }
                        v315 = hB.n(&0x81709A64698C9);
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
            if (hB.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.wb == 0) {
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
        if (Class.wb == 0) {
            // goto LABEL_289;
        }
        Class.wb[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef39bb0c00  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
    // lift confidence: low
    private static MethodHandle d(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, long arg4, long arg5) {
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
        if (((int)v138) <= 162) {
            if ((((int)v138) != 83) && (((int)v138) != 112)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 205) || (((int)v138) == 163)) {
            // label LABEL_11:
            if (hB.class == 0) {
                // goto LABEL_22;
            }
            if (hB.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (hB.o == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, hB.class, hB.o, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (hB.wb == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, hB.class, hB.wb);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (hB.m == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, hB.class, hB.m, arg4);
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
                        case 83:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 112:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 205:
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
        if (hB.class == 0) {
            // goto LABEL_22;
        }
        if (hB.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, hB.class, hB.p, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (hB.wb == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, hB.class, hB.wb);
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
        if (hB.m == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, hB.class, hB.m, arg4);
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
                                if (v138 == 223) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 202) {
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
        if (((int)(NativeSupport.raw(47063, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 47063, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(47064, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 47064, v110);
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
        if (((int)(NativeSupport.raw(47066, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 47066, v113);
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

    // native EA: 0x46ef39bb2a20  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
    // lift confidence: low
    private static Object d(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, Object[] arg4) {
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
                            v42 = hB.d(arg0);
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

    // native EA: 0x46ef39bb30a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite f(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (hB.class == 0) {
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
        if (hB.class == 0) {
            v30 = NativeSupport.raw(a1);
            // goto LABEL_20;
        }
        v81 = NativeSupport.raw(a1, "d");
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
        if (((int)(NativeSupport.raw(47075, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 47075, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(47076, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 47076, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(47077, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 47077, v79);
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
            super.<init>(v86, hB.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef39bb4250  (()V)
    // lift confidence: high
    private static void _965288ee8a219bd177605fe9a2edc9a6() {
            long v5;

        v5 = Object.lookup();
        if (v5 != 0) {
            hB.cb = odd.aA(v5.lookupClass());
            hB.wb = new Object[(int)62];
            hB.xb = new String[(int)62];
            hB.F();
        }
    }

}
