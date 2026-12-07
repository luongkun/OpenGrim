package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/F7
public class F7 {

    public static TU b; // La/TU;
    public static TU F; // La/TU;
    public static TU f; // La/TU;
    public static TU C; // La/TU;
    public static TU M; // La/TU;
    public static TU w; // La/TU;
    private static long a; // J
    private static long c; // J
    private static long d; // J
    private static Object[] e; // [Ljava/lang/Object;
    private static String[] g; // [Ljava/lang/String;

    public F7() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef38896710  ((FF)La/TU;)
    // lift confidence: medium
    public static TU m(float arg0, float arg1) {
            long v6;
            long v10;
            long v15;
            long v16;
            long v20;
            long v23;
            long v27;
            long v32;
            long v33;
            long v37;
            long v40;
            long v45;
            long v47;
            long v48;
            long v53;
            long v54;
            long v58;
            long v61;
            long v66;
            long v67;
            long v72;
            long v73;
            long v78;
            long v80;
            long v87;
            long v96;
            long v105;
            long v107;
            long v113;
            long v115;
            long v117;
            long v123;
            long v132;
            long v140;
            long v143;
            long v145;
            long v149;
            long v151;
            long v153;
            long v160;
            long v169;
            long v181;
            long v183;
            long v187;
            long v189;
            long v191;
            long v197;
            long v202;
            long v216;
            long v218;
            long v222;
            long v229;
            long v230;

        if (((int)(NativeSupport.raw(83070, v229))) == 0) {
            v78 = Object.lookup();
            return null;
            v80 = new Class[3];
            v80[0] = MethodHandles.Lookup.class;
            v80[1] = String.class;
            v80[2] = MethodType.class;
            v87 = MethodType.methodType();
            v78.findStatic();
            v96 = new Class[3];
            v96[0] = Float.TYPE;
            v96[1] = Long.TYPE;
            v96[2] = Long.TYPE;
            v105 = MethodType.methodType();
            v107 = new Object[3];
            v107[0] = v78;
            v107[1] = "\u00d8";
            v107[2] = v105;
            v229 = InternalUtil.invokeMethodHandle();
            v229 = InternalUtil.spreadOf();
            v113 = NewGlobalRef(v229);
            v229 = sub_46EF4360ED20(env, 83070, v113);
        }
        v6 = new Object[3];
        v10 = Float.valueOf();
        v6[0] = v10;
        v15 = Long.valueOf();
        v6[1] = v15;
        v16 = Long.valueOf();
        v6[2] = v16;
        v20 = InternalUtil.invokeSpread();
        v20.floatValue();
        if (((int)(NativeSupport.raw(83071, v229))) == 0) {
            v115 = Object.lookup();
            return null;
            v117 = new Class[3];
            v117[0] = MethodHandles.Lookup.class;
            v117[1] = String.class;
            v117[2] = MethodType.class;
            v123 = MethodType.methodType();
            return null;
            v115.findStatic();
            v132 = new Class[3];
            v132[0] = Float.TYPE;
            v140 = GetStaticObjectField(Long.class);
            v132[1] = v140;
            v132[2] = Long.TYPE;
            v143 = MethodType.methodType();
            v145 = new Object[3];
            v145[0] = v115;
            v145[1] = "\u00d8";
            v145[2] = v143;
            v229 = InternalUtil.invokeMethodHandle();
            v229 = InternalUtil.spreadOf();
            v149 = NewGlobalRef(v229);
            v229 = sub_46EF4360ED20(env, 83071, v149);
        }
        v23 = new Object[3];
        v27 = Float.valueOf();
        v23[0] = v27;
        v32 = Long.valueOf();
        v23[1] = v32;
        v33 = Long.valueOf();
        v23[2] = v33;
        v37 = InternalUtil.invokeSpread();
        v37.floatValue();
        if (((int)(NativeSupport.raw(83072, v229))) == 0) {
            v151 = Object.lookup();
            return null;
            v153 = new Class[3];
            v153[0] = MethodHandles.Lookup.class;
            v153[1] = String.class;
            v153[2] = MethodType.class;
            v160 = MethodType.methodType();
            return null;
            v230 = v151.findStatic();
            v169 = new Class[5];
            v169[0] = Float.TYPE;
            v169[1] = Float.TYPE;
            v169[2] = Float.TYPE;
            v169[3] = Long.TYPE;
            v169[4] = Long.TYPE;
            v181 = MethodType.methodType();
            v183 = new Object[3];
            v183[0] = v151;
            v183[1] = "\u00d8";
            v183[2] = v181;
            v229 = InternalUtil.invokeMethodHandle();
            v229 = InternalUtil.spreadOf();
            v187 = NewGlobalRef(v229);
            v229 = sub_46EF4360ED20(env, 83072, v187);
        }
        v40 = new Object[5];
        v45 = Float.valueOf();
        v40[0] = v45;
        v47 = Float.valueOf();
        v40[1] = v47;
        v48 = Float.valueOf();
        v40[2] = v48;
        v53 = Long.valueOf();
        v40[3] = v53;
        v54 = Long.valueOf();
        v40[4] = v54;
        v58 = InternalUtil.invokeSpread();
        v58.floatValue();
        if (((int)(NativeSupport.raw(83073, v229))) == 0) {
            v189 = Object.lookup();
            return null;
            v191 = new Class[3];
            v191[0] = MethodHandles.Lookup.class;
            v191[1] = String.class;
            v191[2] = MethodType.class;
            v197 = MethodType.methodType();
            return null;
            v230 = v189.findStatic();
            return null;
            v202 = new Class[4];
            v202[0] = Float.TYPE;
            v202[1] = Float.TYPE;
            v202[2] = Long.TYPE;
            v202[3] = Long.TYPE;
            v216 = MethodType.methodType();
            v218 = new Object[3];
            v218[0] = v189;
            v218[1] = "\u00d8";
            v218[2] = v216;
            v229 = InternalUtil.invokeMethodHandle();
            v229 = InternalUtil.spreadOf();
            v222 = NewGlobalRef(v229);
            v229 = sub_46EF4360ED20(env, 83073, v222);
        }
        v61 = new Object[4];
        v66 = Float.valueOf();
        v61[0] = v66;
        v67 = Float.valueOf();
        v61[1] = v67;
        v72 = Long.valueOf();
        v61[2] = v72;
        v73 = Long.valueOf();
        v61[3] = v73;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef38898f90  ((FF)F)
    // lift confidence: high
    public static float V(float arg0, float arg1) {
            long v6;
            long v10;
            long v15;
            long v16;
            long v20;
            long v23;
            long v25;
            long v32;
            long v41;
            long v50;
            long v52;
            long v58;
            Object[] v61 = new Object[2];

        if (((int)(NativeSupport.raw(83074, stack))) == 0) {
            v23 = Object.lookup();
            return 0.0f;
            v25 = new Class[3];
            v25[0] = MethodHandles.Lookup.class;
            v25[1] = String.class;
            v25[2] = MethodType.class;
            v32 = MethodType.methodType();
            v23.findStatic();
            v41 = new Class[3];
            v41[0] = Float.TYPE;
            v41[1] = Long.TYPE;
            v41[2] = Long.TYPE;
            v50 = MethodType.methodType();
            v52 = new Object[3];
            v52[0] = v23;
            v52[1] = "\u00d8";
            v52[2] = v50;
            v58 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v6 = new Object[3];
        v10 = Float.valueOf();
        v6[0] = v10;
        v15 = Long.valueOf();
        v6[1] = v15;
        v16 = Long.valueOf();
        v6[2] = v16;
        v20 = InternalUtil.invokeSpread();
        v20.floatValue();
    }

    // native EA: 0x46ef388999d0  ((La/TU;La/TU;)La/TU;)
    // lift confidence: low
    public static TU I(TU arg0, TU arg1) {
            long v11;
            long v16;
            long v17;
            long v22;
            long v27;
            long v28;
            long v32;
            long v35;
            long v41;
            long v42;
            long v45;
            long v48;
            long v52;
            long v54;
            long v57;
            long v65;
            long v69;
            long v75;
            long v78;
            long v80;
            long v86;
            long v89;
            long v92;
            long v97;
            long v103;
            long v106;
            long v115;
            long v117;
            long v121;
            long v124;
            long v127;
            long v132;
            long v138;
            long v141;
            long v149;
            long v151;
            long v155;
            long v158;
            long v161;
            long v166;
            long v175;
            long v184;
            long v186;
            long v190;
            long v195;
            long v196;
            long v200;
            long v203;
            long v209;
            long v210;
            long v213;
            long v216;
            long v218;
            long v224;
            long v233;
            long v242;
            long v244;
            long v248;
            long v250;
            long v255;
            long v256;
            long v259;
            long v262;
            long v264;
            long v270;
            long v279;
            long v288;
            long v290;
            long v294;
            long v296;
            long v300;
            long v305;
            long v306;
            long v310;
            long v314;
            long v320;
            long v327;
            long v330;
            long v339;
            long v341;
            long v345;
            long v347;
            long v349;
            long v356;
            long v361;
            long v375;
            long v377;
            long v383;
            long v385;
            long v390;
            long v391;
            long v396;
            long v397;
            long v415;
            long v416;
            long v417;
            long v418;
            long v420;

        if (((int)(NativeSupport.raw(83075, v415))) == 0) {
            v54 = Object.lookup();
            v57 = new Class[3];
            v57[0] = MethodHandles.Lookup.class;
            v57[1] = String.class;
            v57[2] = MethodType.class;
            v65 = MethodType.methodType();
            v417 = v54.findStatic();
            return null;
            v69 = new Class[2];
            v75 = GetStaticObjectField(Long.class);
            v69[0] = v75;
            v69[1] = Long.TYPE;
            v78 = MethodType.methodType();
            v80 = new Object[3];
            v80[0] = v54;
            v80[1] = "\u00d8";
            v80[2] = v78;
            v415 = InternalUtil.invokeMethodHandle();
            v415 = InternalUtil.spreadOf();
            v86 = NewGlobalRef(v415);
            v415 = sub_46EF4360ED20(a1, 83075, v86);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(83076, v415))) == 0) {
            v416 = Object.lookup();
            return null;
            v89 = new Class[3];
            v92 = env;
            NativeSupport.raw(a1, v89, 0, MethodHandles.Lookup.class);
            v89[1] = String.class;
            v89[2] = MethodType.class;
            v97 = MethodType.methodType();
            return null;
            v418 = v416.findStatic();
            v103 = new Class[3];
            v106 = env;
            NativeSupport.raw(a1, v103, 0, Object.class);
            v103[1] = Long.TYPE;
            v103[2] = Long.TYPE;
            v115 = MethodType.methodType();
            v117 = new Object[3];
            v117[0] = v416;
            v117[1] = "\u00fb";
            v117[2] = v115;
            v415 = InternalUtil.invokeMethodHandle();
            v415 = InternalUtil.spreadOf();
            v121 = NewGlobalRef(v415);
            v415 = sub_46EF4360ED20(a1, 83076, v121);
        }
        v22 = new Object[3];
        v22[0] = arg1;
        v27 = Long.valueOf();
        v22[1] = v27;
        v28 = Long.valueOf();
        v22[2] = v28;
        v32 = InternalUtil.invokeSpread();
        v32.floatValue();
        if (((int)(NativeSupport.raw(83077, v415))) == 0) {
            v416 = Object.lookup();
            v124 = new Class[3];
            v127 = env;
            NativeSupport.raw(a1, v124, 0, MethodHandles.Lookup.class);
            v124[1] = String.class;
            v124[2] = MethodType.class;
            v132 = MethodType.methodType();
            v418 = v416.findStatic();
            v138 = new Class[3];
            v141 = env;
            NativeSupport.raw(a1, v138, 0, Object.class);
            v138[1] = Long.TYPE;
            v138[2] = Long.TYPE;
            v149 = MethodType.methodType();
            v151 = new Object[3];
            v151[0] = v416;
            v151[1] = "\u00fb";
            v151[2] = v149;
            v415 = InternalUtil.invokeMethodHandle();
            v415 = InternalUtil.spreadOf();
            v155 = NewGlobalRef(v415);
            v415 = sub_46EF4360ED20(a1, 83077, v155);
        }
        v35 = new Object[3];
        v35[0] = arg0;
        v41 = Long.valueOf();
        v35[1] = v41;
        v42 = Long.valueOf();
        v35[2] = v42;
        v45 = InternalUtil.invokeSpread();
        v45.floatValue();
        if (((int)(NativeSupport.raw(83078, v415))) == 0) {
            v417 = Object.lookup();
            return null;
            v158 = new Class[3];
            v161 = env;
            NativeSupport.raw(a1, v158, 0, MethodHandles.Lookup.class);
            v158[1] = String.class;
            v158[2] = MethodType.class;
            v166 = MethodType.methodType();
            return null;
            v417 = v417.findStatic();
            v420 = GetStaticObjectField(Float.class);
            v175 = new Class[3];
            v175[0] = Float.TYPE;
            v175[1] = Long.TYPE;
            v175[2] = Long.TYPE;
            v184 = MethodType.methodType();
            v186 = new Object[3];
            v186[0] = v417;
            v186[1] = "\u00d8";
            v186[2] = v184;
            v415 = InternalUtil.invokeMethodHandle();
            v415 = InternalUtil.spreadOf();
            v190 = NewGlobalRef(v415);
            v415 = sub_46EF4360ED20(a1, 83078, v190);
        }
        v48 = new Object[3];
        v52 = Float.valueOf();
        v48[0] = v52;
        v195 = Long.valueOf();
        v48[1] = v195;
        v196 = Long.valueOf();
        v48[2] = v196;
        v200 = InternalUtil.invokeSpread();
        v200.floatValue();
        if (((int)(NativeSupport.raw(83079, v415))) == 0) {
            v416 = Object.lookup();
            v314 = new Class[3];
            v314[0] = MethodHandles.Lookup.class;
            v314[1] = String.class;
            v314[2] = MethodType.class;
            v320 = MethodType.methodType();
            v417 = v416.findStatic();
            v327 = new Class[3];
            v330 = env;
            NativeSupport.raw(a1, v327, 0, Object.class);
            v327[1] = Long.TYPE;
            v327[2] = Long.TYPE;
            v339 = MethodType.methodType();
            v341 = new Object[3];
            v341[0] = v416;
            v341[1] = "\u00fb";
            v341[2] = v339;
            v415 = InternalUtil.invokeMethodHandle();
            v415 = InternalUtil.spreadOf();
            v345 = NewGlobalRef(v415);
            v415 = sub_46EF4360ED20(a1, 83079, v345);
        }
        v203 = new Object[3];
        v203[0] = arg1;
        v209 = Long.valueOf();
        v203[1] = v209;
        v210 = Long.valueOf();
        v203[2] = v210;
        v213 = InternalUtil.invokeSpread();
        v213.floatValue();
        if (((int)(NativeSupport.raw(83080, v415))) == 0) {
            v216 = Object.lookup();
            return null;
            v218 = new Class[3];
            v218[0] = MethodHandles.Lookup.class;
            v218[1] = String.class;
            v218[2] = MethodType.class;
            v224 = MethodType.methodType();
            return null;
            v417 = v216.findStatic();
            v233 = new Class[3];
            v233[0] = Object.class;
            v233[1] = Long.TYPE;
            v233[2] = Long.TYPE;
            v242 = MethodType.methodType();
            v244 = new Object[3];
            v244[0] = v216;
            v244[1] = "\u00fb";
            v244[2] = v242;
            v415 = InternalUtil.invokeMethodHandle();
            v415 = InternalUtil.spreadOf();
            v248 = NewGlobalRef(v415);
            v415 = sub_46EF4360ED20(a1, 83080, v248);
        }
        v250 = new Object[3];
        v250[0] = arg0;
        v255 = Long.valueOf();
        v250[1] = v255;
        v256 = Long.valueOf();
        v250[2] = v256;
        v259 = InternalUtil.invokeSpread();
        v259.floatValue();
        if (((int)(NativeSupport.raw(83081, v415))) == 0) {
            v262 = Object.lookup();
            return null;
            v264 = new Class[3];
            v264[0] = MethodHandles.Lookup.class;
            v264[1] = String.class;
            v264[2] = MethodType.class;
            v270 = MethodType.methodType();
            return null;
            v417 = v262.findStatic();
            v279 = new Class[3];
            v279[0] = Float.TYPE;
            v279[1] = Long.TYPE;
            v279[2] = Long.TYPE;
            v288 = MethodType.methodType();
            v290 = new Object[3];
            v290[0] = v262;
            v290[1] = "\u00d8";
            v290[2] = v288;
            v415 = InternalUtil.invokeMethodHandle();
            v415 = InternalUtil.spreadOf();
            v294 = NewGlobalRef(v415);
            v415 = sub_46EF4360ED20(a1, 83081, v294);
        }
        v296 = new Object[3];
        v300 = Float.valueOf();
        v296[0] = v300;
        v305 = Long.valueOf();
        v296[1] = v305;
        v306 = Long.valueOf();
        v296[2] = v306;
        v310 = InternalUtil.invokeSpread();
        v310.floatValue();
        if (((int)(NativeSupport.raw(83084, v415))) == 0) {
            v347 = Object.lookup();
            return null;
            v349 = new Class[3];
            v349[0] = MethodHandles.Lookup.class;
            v349[1] = String.class;
            v349[2] = MethodType.class;
            v356 = MethodType.methodType();
            return null;
            v416 = v347.findStatic();
            return null;
            v361 = new Class[4];
            v361[0] = Float.TYPE;
            v361[1] = Float.TYPE;
            v361[2] = Long.TYPE;
            v361[3] = Long.TYPE;
            v375 = MethodType.methodType();
            v377 = new Object[3];
            v377[0] = v347;
            v377[1] = "\u00d8";
            v377[2] = v375;
            v415 = InternalUtil.invokeMethodHandle();
            v415 = InternalUtil.spreadOf();
            v383 = NewGlobalRef(v415);
            v415 = sub_46EF4360ED20(a1, 83084, v383);
        }
        v385 = new Object[4];
        v390 = Float.valueOf();
        v385[0] = v390;
        v391 = Float.valueOf();
        v385[1] = v391;
        v396 = Long.valueOf();
        v385[2] = v396;
        v397 = Long.valueOf();
        v385[3] = v397;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3889e500  ((DD)La/TU;)
    // lift confidence: low
    public static TU x(double arg0, double arg1) {
            long v9;
            long v10;
            long v15;
            long v16;
            long v20;
            long v22;
            long v24;
            long v26;
            long v28;
            long v35;
            long v37;
            long v41;
            long v45;
            long v47;
            long v50;
            long v52;
            long v58;
            long v60;
            long v65;
            long v66;
            long v70;
            long v74;
            long v80;
            long v81;
            long v85;
            long v88;
            long v89;
            long v95;
            long v96;
            long v100;
            long v102;
            long v104;
            long v106;
            long v108;
            long v114;
            long v119;
            long v124;
            long v128;
            long v130;
            long v136;
            long v138;
            long v140;
            long v146;
            long v155;
            long v160;
            long v164;
            long v166;
            long v172;
            long v175;
            long v177;
            long v183;
            long v184;
            long v188;
            long v189;
            long v193;
            long v195;
            long v202;
            long v207;
            long v210;
            long v218;
            long v220;
            long v226;
            long v231;
            long v233;
            long v240;
            long v244;
            long v247;
            long v251;
            long v253;
            long v256;
            long v258;
            long v264;
            long v266;
            long v268;
            long v274;
            long v280;
            long v286;
            long v289;
            long v291;
            long v297;
            long v300;
            long v306;
            long v307;
            long v313;
            long v315;
            long v322;
            long v329;
            long v335;
            long v338;
            long v340;
            long v346;
            long v349;
            long v355;
            long v356;
            long v360;
            long v363;
            long v365;
            long v372;
            long v377;
            long v391;
            long v393;
            long v399;
            long v401;
            long v406;
            long v407;
            long v412;
            long v413;
            long v419;
            long v421;
            long v428;
            long v434;
            long v443;
            long v445;
            long v452;
            long v455;
            long v460;
            long v462;
            long v468;
            long v469;
            long v470;

        X.i();
        if (((int)(NativeSupport.raw(83085, v468))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_23;
            }
            if (lookup == 0) {
                // goto LABEL_23;
            }
            v26 = Object.lookup();
            // goto LABEL_23;
            v9 = env;
            if (Class.class == 0) {
                // goto LABEL_144;
            }
            v28 = NativeSupport.raw(a1, 3, Class.class, 0);
            v9 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_144;
            }
            NativeSupport.raw(a1, v28, 0, MethodHandles.Lookup.class);
            v9 = env;
            if (String.class == 0) {
                // goto LABEL_144;
            }
            NativeSupport.raw(a1, v28, 1, String.class);
            v9 = env;
            if (MethodType.class == 0) {
                // goto LABEL_144;
            }
            NativeSupport.raw(a1, v28, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_23;
            }
            v35 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            // goto LABEL_23;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_23;
            }
            v37 = env;
            if (self.findStatic == 0) {
                // goto LABEL_188;
            }
            v452 = NativeSupport.raw(a1, "a");
            v469 = v26.findStatic();
            // goto LABEL_23;
            v9 = env;
            if (Class.class == 0) {
                // goto LABEL_144;
            }
            v41 = NativeSupport.raw(a1, 2, Class.class, 0, v452, v35, MethodHandles.Lookup.class);
            if (Long.class == 0) {
                // goto LABEL_23;
            }
            v45 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_191;
            }
            v47 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v41[0] = v47;
            v41[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_23;
            }
            v50 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            v9 = env;
            if (Object.class == 0) {
                // goto LABEL_144;
            }
            v52 = NativeSupport.raw(a1, 3, Object.class, 0, v41);
            v52[0] = v26;
            v52[1] = "\u00d8";
            v52[2] = v50;
            if (InternalUtil.class == 0) {
                // goto LABEL_23;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_23;
            }
            v468 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_23;
            }
            v468 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            v58 = NewGlobalRef(v468);
            v468 = sub_46EF4360ED20(a1, 83085, v58);
        }
        v9 = env;
        if (Object.class == 0) {
            // label LABEL_144:
            v24 = NativeSupport.raw(a1);
            // goto LABEL_145;
        }
        v10 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_23;
        }
        if (Long.class == 0) {
            // goto LABEL_23;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_23;
        }
        v15 = Long.valueOf();
        v10[0] = v15;
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        v16 = Long.valueOf();
        v10[1] = v16;
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_23;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_23;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_23;
        }
        v20 = InternalUtil.invokeSpread();
        v22 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_19:
            v24 = NativeSupport.raw(a1);
            // goto LABEL_145;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_23;
        }
        if (((int)(NativeSupport.raw(83086, v468))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_23;
            }
            if (lookup == 0) {
                // goto LABEL_23;
            }
            v106 = Object.lookup();
            // goto LABEL_23;
            v9 = env;
            if (Class.class == 0) {
                // goto LABEL_144;
            }
            v108 = NativeSupport.raw(a1, 3, Class.class, 0);
            v9 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_144;
            }
            NativeSupport.raw(a1, v108, 0, MethodHandles.Lookup.class);
            v9 = env;
            if (String.class == 0) {
                // goto LABEL_144;
            }
            NativeSupport.raw(a1, v108, 1, String.class);
            v9 = env;
            if (MethodType.class == 0) {
                // goto LABEL_144;
            }
            NativeSupport.raw(a1, v108, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_23;
            }
            v114 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            // goto LABEL_23;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_23;
            }
            v37 = env;
            v455 = NativeSupport.raw(a1, "a");
            v106.findStatic();
            // goto LABEL_23;
            v9 = env;
            if (Class.class == 0) {
                // goto LABEL_144;
            }
            v119 = NativeSupport.raw(a1, 3, Class.class, 0, v455, v114, MethodHandles.Lookup.class, v468);
            v9 = env;
            if (Object.class == 0) {
                // goto LABEL_144;
            }
            NativeSupport.raw(a1, v119, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_23;
            }
            v45 = env;
            v124 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v119[1] = v124;
            v119[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_23;
            }
            v128 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            v9 = env;
            if (Object.class == 0) {
                // goto LABEL_144;
            }
            v130 = NativeSupport.raw(a1, 3, Object.class, 0, v119);
            v130[0] = v106;
            v130[1] = "\u00fb";
            v130[2] = v128;
            if (InternalUtil.class == 0) {
                // goto LABEL_23;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_23;
            }
            v468 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_23;
            }
            v468 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            v136 = NewGlobalRef(v468);
            v468 = sub_46EF4360ED20(a1, 83086, v136);
            // goto LABEL_50;
            // label LABEL_191:
            v24 = NativeSupport.raw(a1);
            // label LABEL_145:
            v175 = env;
            if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(83088, v468))) != 0) {
                    // label LABEL_148:
                    v177 = new Object[3];
                    v177[0] = v24;
                    v183 = Long.valueOf();
                    v177[1] = v183;
                    v184 = Long.valueOf();
                    v177[2] = v184;
                    v188 = InternalUtil.invokeSpread();
                    if (v188 != 0) {
                        v189 = env;
                        // label LABEL_381:
                        NativeSupport.raw(a1, v188);
                        return null;
                    }
                    return null;
                }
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
                v207 = new Class[3];
                v210 = env;
                NativeSupport.raw(a1, v207, 0, Object.class);
                v207[1] = Long.TYPE;
                v207[2] = Long.TYPE;
                v218 = MethodType.methodType();
                v220 = new Object[3];
                v220[0] = v193;
                v220[1] = "\u00d8";
                v220[2] = v218;
                v468 = InternalUtil.invokeMethodHandle();
                v468 = InternalUtil.spreadOf();
                v226 = NewGlobalRef(v468);
                // label LABEL_187:
                v468 = sub_46EF4360ED20(a1, 83088, v226);
                // goto LABEL_148;
            }
            // goto LABEL_380;
            // goto LABEL_379;
            // label LABEL_188:
            v24 = NativeSupport.raw(a1);
            // goto LABEL_145;
        }
        // label LABEL_50:
        v9 = env;
        if (Object.class == 0) {
            // goto LABEL_144;
        }
        v60 = NativeSupport.raw(a1, 3, Object.class, 0, v10);
        v60[0] = v20;
        if (Long.class == 0) {
            // goto LABEL_23;
        }
        if (Long.class == 0) {
            // goto LABEL_23;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_23;
        }
        v65 = Long.valueOf();
        v60[1] = v65;
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        v66 = Long.valueOf();
        v60[2] = v66;
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_23;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_23;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_23;
        }
        v70 = InternalUtil.invokeSpread();
        v22 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_23;
        }
        if (((int)(NativeSupport.raw(83087, v468))) != 0) {
            // goto LABEL_62;
        }
        if (Object.class == 0) {
            // goto LABEL_23;
        }
        if (lookup == 0) {
            // goto LABEL_23;
        }
        v138 = Object.lookup();
        // goto LABEL_23;
        v9 = env;
        if (Class.class == 0) {
            // goto LABEL_144;
        }
        v140 = NativeSupport.raw(a1, 3, Class.class, 0);
        v9 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_144;
        }
        NativeSupport.raw(a1, v140, 0, MethodHandles.Lookup.class);
        v9 = env;
        if (String.class == 0) {
            // goto LABEL_144;
        }
        NativeSupport.raw(a1, v140, 1, String.class);
        v9 = env;
        if (MethodType.class == 0) {
            // goto LABEL_144;
        }
        NativeSupport.raw(a1, v140, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_23;
        }
        v146 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (F7.class == 0) {
            // goto LABEL_23;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_23;
        }
        v37 = env;
        if (self.findStatic == 0) {
            // goto LABEL_188;
        }
        NativeSupport.raw(a1, "a");
        v138.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (Boolean.class == 0) {
            // goto LABEL_23;
        }
        v45 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_191;
        }
        v470 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v9 = env;
        if (Class.class == 0) {
            // goto LABEL_144;
        }
        v155 = NativeSupport.raw(a1, 3, Class.class, 0);
        v9 = env;
        if (Object.class == 0) {
            // goto LABEL_144;
        }
        NativeSupport.raw(a1, v155, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_23:
            v24 = NativeSupport.exceptionOccurred();
            // goto LABEL_145;
        }
        v45 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_191;
        }
        v160 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v155[1] = v160;
        v155[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_23;
        }
        v164 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        v9 = env;
        if (Object.class == 0) {
            // goto LABEL_144;
        }
        v166 = NativeSupport.raw(a1, 3, Object.class, 0, v155, v146);
        v166[0] = v138;
        v166[1] = "\u00fb";
        v166[2] = v164;
        if (InternalUtil.class == 0) {
            // goto LABEL_23;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_23;
        }
        v468 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_23;
        }
        v468 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        v172 = NewGlobalRef(v468);
        v468 = sub_46EF4360ED20(a1, 83087, v172);
        // label LABEL_62:
        v9 = env;
        if (Object.class == 0) {
            // goto LABEL_144;
        }
        v74 = NativeSupport.raw(a1, 3, Object.class, 0, v60);
        v74[0] = v70;
        if (Long.class == 0) {
            // goto LABEL_23;
        }
        if (Long.class == 0) {
            // goto LABEL_23;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_23;
        }
        v80 = Long.valueOf();
        v74[1] = v80;
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        v81 = Long.valueOf();
        v74[2] = v81;
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_23;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_23;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_23;
        }
        v85 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (Boolean.class == 0) {
            // goto LABEL_23;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_23;
        }
        v85.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (((int)(NativeSupport.raw(83089, v468))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_195;
            }
            if (lookup == 0) {
                // goto LABEL_195;
            }
            v231 = Object.lookup();
            // goto LABEL_195;
            v88 = env;
            if (Class.class == 0) {
                // goto LABEL_347;
            }
            v233 = NativeSupport.raw(a1, 3, Class.class, 0);
            v88 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_347;
            }
            NativeSupport.raw(a1, v233, 0, MethodHandles.Lookup.class);
            v88 = env;
            if (String.class == 0) {
                // goto LABEL_347;
            }
            NativeSupport.raw(a1, v233, 1, String.class);
            v88 = env;
            if (MethodType.class == 0) {
                // goto LABEL_347;
            }
            NativeSupport.raw(a1, v233, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_195;
            }
            v240 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_195;
            }
            if (F7.class == 0) {
                // goto LABEL_195;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_195;
            }
            v244 = env;
            if (self.findStatic == 0) {
                // goto LABEL_382;
            }
            v460 = NativeSupport.raw(a1, "a");
            v469 = v231.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_195;
            }
            if (ia.class == 0) {
                // goto LABEL_195;
            }
            v88 = env;
            if (Class.class == 0) {
                // goto LABEL_347;
            }
            v247 = NativeSupport.raw(a1, 2, Class.class, 0, v460, v240, MethodHandles.Lookup.class);
            if (Long.class == 0) {
                // goto LABEL_195;
            }
            v251 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_383;
            }
            v253 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v247[0] = v253;
            v247[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_195;
            }
            v256 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_195;
            }
            v88 = env;
            if (Object.class == 0) {
                // goto LABEL_347;
            }
            v258 = NativeSupport.raw(a1, 3, Object.class, 0, v247);
            v258[0] = v231;
            v258[1] = "\u00d8";
            v258[2] = v256;
            if (InternalUtil.class == 0) {
                // goto LABEL_195;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_195;
            }
            v468 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_195;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_195;
            }
            v468 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_195;
            }
            v264 = NewGlobalRef(v468);
            v468 = sub_46EF4360ED20(a1, 83089, v264);
        }
        v88 = env;
        if (Object.class == 0) {
            // label LABEL_347:
            v104 = NativeSupport.raw(a1);
            // goto LABEL_348;
        }
        v89 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_195;
        }
        if (Long.class == 0) {
            // goto LABEL_195;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_195;
        }
        v95 = Long.valueOf();
        v89[0] = v95;
        if (NativeSupport.hasException()) {
            // goto LABEL_195;
        }
        v96 = Long.valueOf();
        v89[1] = v96;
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
        v100 = InternalUtil.invokeSpread();
        v102 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_86:
            v104 = NativeSupport.raw(a1);
            // goto LABEL_348;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_195;
        }
        if (((int)(NativeSupport.raw(83090, v468))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_195;
            }
            if (lookup == 0) {
                // goto LABEL_195;
            }
            v266 = Object.lookup();
            // goto LABEL_195;
            v88 = env;
            if (Class.class == 0) {
                // goto LABEL_347;
            }
            v268 = NativeSupport.raw(a1, 3, Class.class, 0);
            v88 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_347;
            }
            NativeSupport.raw(a1, v268, 0, MethodHandles.Lookup.class);
            v88 = env;
            if (String.class == 0) {
                // goto LABEL_347;
            }
            NativeSupport.raw(a1, v268, 1, String.class);
            v88 = env;
            if (MethodType.class == 0) {
                // goto LABEL_347;
            }
            NativeSupport.raw(a1, v268, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_195;
            }
            v274 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_195;
            }
            // goto LABEL_195;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_195;
            }
            v244 = env;
            v462 = NativeSupport.raw(a1, "a");
            v469 = v266.findStatic();
            // goto LABEL_195;
            v88 = env;
            if (Class.class == 0) {
                // goto LABEL_347;
            }
            v280 = NativeSupport.raw(a1, 3, Class.class, 0, v462, v274, MethodHandles.Lookup.class);
            v88 = env;
            if (Object.class == 0) {
                // goto LABEL_347;
            }
            NativeSupport.raw(a1, v280, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_195;
            }
            v251 = env;
            v286 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v280[1] = v286;
            v280[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_195;
            }
            v289 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_195;
            }
            v88 = env;
            if (Object.class == 0) {
                // goto LABEL_347;
            }
            v291 = NativeSupport.raw(a1, 3, Object.class, 0, v280);
            v291[0] = v266;
            v291[1] = "\u00fb";
            v291[2] = v289;
            if (InternalUtil.class == 0) {
                // goto LABEL_195;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_195;
            }
            v468 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_195;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_195;
            }
            v468 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_195;
            }
            v297 = NewGlobalRef(v468);
            v468 = sub_46EF4360ED20(a1, 83090, v297);
            // goto LABEL_250;
            // label LABEL_383:
            v104 = NativeSupport.raw(a1);
            // label LABEL_348:
            v175 = env;
            if ((NativeSupport.raw(a1, v104, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(83092, v468))) != 0) {
                    // goto LABEL_148;
                }
                v419 = Object.lookup();
                return null;
                v421 = new Class[3];
                v421[0] = MethodHandles.Lookup.class;
                v421[1] = String.class;
                v421[2] = MethodType.class;
                v428 = MethodType.methodType();
                return null;
                v469 = v419.findStatic();
                return null;
                v434 = new Class[3];
                v434[0] = Object.class;
                v434[1] = Long.TYPE;
                v434[2] = Long.TYPE;
                v443 = MethodType.methodType();
                v445 = new Object[3];
                v445[0] = v419;
                v445[1] = "\u00d8";
                v445[2] = v443;
                v468 = InternalUtil.invokeMethodHandle();
                v468 = InternalUtil.spreadOf();
                v226 = NewGlobalRef(v468);
                // goto LABEL_187;
            }
            // label LABEL_380:
            v189 = env;
            // goto LABEL_381;
            // label LABEL_379:
            NativeSupport.raw(a1);
            // goto LABEL_380;
            // label LABEL_382:
            v104 = NativeSupport.raw(a1);
            // goto LABEL_348;
        }
        // label LABEL_250:
        v88 = env;
        if (Object.class == 0) {
            // goto LABEL_347;
        }
        v300 = NativeSupport.raw(a1, 3, Object.class, 0, v89);
        v300[0] = v100;
        if (Long.class == 0) {
            // goto LABEL_195;
        }
        if (Long.class == 0) {
            // goto LABEL_195;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_195;
        }
        v306 = Long.valueOf();
        v300[1] = v306;
        if (NativeSupport.hasException()) {
            // goto LABEL_195;
        }
        v307 = Long.valueOf();
        v300[2] = v307;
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
        v469 = InternalUtil.invokeSpread();
        v102 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_86;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_195;
        }
        if (((int)(NativeSupport.raw(83091, v468))) != 0) {
            // goto LABEL_291;
        }
        if (Object.class == 0) {
            // goto LABEL_195;
        }
        if (lookup == 0) {
            // goto LABEL_195;
        }
        v313 = Object.lookup();
        // goto LABEL_195;
        v88 = env;
        if (Class.class == 0) {
            // goto LABEL_347;
        }
        v315 = NativeSupport.raw(a1, 3, Class.class, 0);
        v88 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_347;
        }
        NativeSupport.raw(a1, v315, 0, MethodHandles.Lookup.class);
        v88 = env;
        if (String.class == 0) {
            // goto LABEL_347;
        }
        NativeSupport.raw(a1, v315, 1, String.class);
        v88 = env;
        if (MethodType.class == 0) {
            // goto LABEL_347;
        }
        NativeSupport.raw(a1, v315, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_195;
        }
        v322 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_195;
        }
        // goto LABEL_195;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_195;
        }
        v244 = env;
        if (self.findStatic == 0) {
            // goto LABEL_382;
        }
        NativeSupport.raw(a1, "a");
        v470 = v313.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_195;
        }
        if (Boolean.class == 0) {
            // goto LABEL_195;
        }
        v251 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_383;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v88 = env;
        if (Class.class == 0) {
            // goto LABEL_347;
        }
        v329 = NativeSupport.raw(a1, 3, Class.class, 0);
        v88 = env;
        if (Object.class == 0) {
            // goto LABEL_347;
        }
        NativeSupport.raw(a1, v329, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_195:
            v104 = NativeSupport.exceptionOccurred();
            // goto LABEL_348;
        }
        v251 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_383;
        }
        v335 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v329[1] = v335;
        v329[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_195;
        }
        v338 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_195;
        }
        v88 = env;
        if (Object.class == 0) {
            // goto LABEL_347;
        }
        v340 = NativeSupport.raw(a1, 3, Object.class, 0, v329, v322);
        v340[0] = v313;
        v340[1] = "\u00fb";
        v340[2] = v338;
        if (InternalUtil.class == 0) {
            // goto LABEL_195;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_195;
        }
        v468 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_195;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_195;
        }
        v468 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_195;
        }
        v346 = NewGlobalRef(v468);
        v468 = sub_46EF4360ED20(a1, 83091, v346);
        // label LABEL_291:
        v88 = env;
        if (Object.class == 0) {
            // goto LABEL_347;
        }
        v349 = NativeSupport.raw(a1, 3, Object.class, 0, v300);
        v349[0] = v469;
        if (Long.class == 0) {
            // goto LABEL_195;
        }
        if (Long.class == 0) {
            // goto LABEL_195;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_195;
        }
        v355 = Long.valueOf();
        v349[1] = v355;
        if (NativeSupport.hasException()) {
            // goto LABEL_195;
        }
        v356 = Long.valueOf();
        v349[2] = v356;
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
        v360 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_195;
        }
        if (Boolean.class == 0) {
            // goto LABEL_195;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_195;
        }
        v360.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_195;
        }
        if (((int)(NativeSupport.raw(83093, v468))) == 0) {
            v363 = Object.lookup();
            return null;
            v365 = new Class[3];
            v365[0] = MethodHandles.Lookup.class;
            v365[1] = String.class;
            v365[2] = MethodType.class;
            v372 = MethodType.methodType();
            return null;
            v469 = v363.findStatic();
            return null;
            v377 = new Class[4];
            v377[0] = Float.TYPE;
            v377[1] = Float.TYPE;
            v377[2] = Long.TYPE;
            v377[3] = Long.TYPE;
            v391 = MethodType.methodType();
            v393 = new Object[3];
            v393[0] = v363;
            v393[1] = "\u00d8";
            v393[2] = v391;
            v468 = InternalUtil.invokeMethodHandle();
            v468 = InternalUtil.spreadOf();
            v399 = NewGlobalRef(v468);
            v468 = sub_46EF4360ED20(a1, 83093, v399);
        }
        v401 = new Object[4];
        v406 = Float.valueOf();
        v401[0] = v406;
        v407 = Float.valueOf();
        v401[1] = v407;
        v412 = Long.valueOf();
        v401[2] = v412;
        v413 = Long.valueOf();
        v401[3] = v413;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef388a3650  ((La/mz;La/mz;La/TU;)D)
    // lift confidence: medium
    public static double V(mz arg0, mz arg1, TU arg2) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v25;
            long v30;
            long v31;
            long v35;
            long v42;
            long v47;
            long v48;
            long v52;
            double v54;
            long v56;
            long v61;
            long v62;
            long v66;
            long v68;
            long v70;
            long v77;
            long v82;
            long v90;
            long v93;
            long v95;
            long v101;
            long v103;
            long v105;
            long v112;
            long v117;
            long v120;
            long v128;
            long v130;
            long v134;
            long v136;
            long v138;
            long v145;
            long v153;
            long v156;
            long v165;
            long v167;
            long v173;
            long v175;
            long v177;
            long v184;
            long v192;
            long v201;
            long v203;
            long v207;
            double v209;
            long v221;
            double v223;
            double v224;

        v223 = COERCE_DOUBLE(F7.a);
        v11 = v223 ^ 0x621B5DD9FE54;
        if (((int)(NativeSupport.raw(83094, v221))) == 0) {
            v68 = Object.lookup();
            return 0.0;
            v70 = new Class[3];
            v70[0] = MethodHandles.Lookup.class;
            v70[1] = String.class;
            v70[2] = MethodType.class;
            v77 = MethodType.methodType();
            v68.findStatic();
            return 0.0;
            v82 = new Class[4];
            v82[0] = Object.class;
            v82[1] = Object.class;
            v90 = GetStaticObjectField(Long.class);
            v82[2] = v90;
            v82[3] = Long.TYPE;
            v93 = MethodType.methodType();
            v95 = new Object[3];
            v95[0] = v68;
            v95[1] = "\u00fb";
            v95[2] = v93;
            v221 = InternalUtil.invokeMethodHandle();
            v221 = InternalUtil.spreadOf();
            v101 = NewGlobalRef(v221);
            v221 = sub_46EF4360ED20(a1, 83094, v101);
        }
        v13 = new Object[4];
        v13[0] = COERCE_DOUBLE(arg1);
        v13[1] = COERCE_DOUBLE(arg0);
        v18 = Long.valueOf();
        v13[2] = v18;
        v19 = Long.valueOf();
        v13[3] = v19;
        v23 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        v224 = 3.4290048522110735e-113;
        if (((int)(NativeSupport.raw(83095, v221))) == 0) {
            v103 = Object.lookup();
            return 0.0;
            v105 = new Class[3];
            v105[0] = MethodHandles.Lookup.class;
            v105[1] = String.class;
            v105[2] = MethodType.class;
            v112 = MethodType.methodType();
            return 0.0;
            v103.findStatic();
            return 0.0;
            v117 = new Class[3];
            v120 = env;
            NativeSupport.raw(a1, v117, 0, Object.class);
            v117[1] = Long.TYPE;
            v117[2] = Long.TYPE;
            v128 = MethodType.methodType();
            v130 = new Object[3];
            v130[0] = v103;
            v130[1] = "\u00d8";
            v130[2] = v128;
            v221 = InternalUtil.invokeMethodHandle();
            v221 = InternalUtil.spreadOf();
            v134 = NewGlobalRef(v221);
            v221 = sub_46EF4360ED20(a1, 83095, v134);
        }
        v25 = new Object[3];
        v25[0] = COERCE_DOUBLE(v23);
        v30 = Long.valueOf();
        v25[1] = v30;
        v31 = Long.valueOf();
        v25[2] = v31;
        v35 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        v223 = COERCE_DOUBLE(F7.I(arg2));
        v224 = 3.817287204929908e-113;
        if (((int)(NativeSupport.raw(83096, v221))) == 0) {
            v136 = Object.lookup();
            return 0.0;
            v138 = new Class[3];
            v138[0] = MethodHandles.Lookup.class;
            v138[1] = String.class;
            v138[2] = MethodType.class;
            v145 = MethodType.methodType();
            v136.findStatic();
            v153 = new Class[3];
            v156 = env;
            NativeSupport.raw(a1, v153, 0, Object.class);
            v153[1] = Long.TYPE;
            v153[2] = Long.TYPE;
            v165 = MethodType.methodType();
            v167 = new Object[3];
            v167[0] = v136;
            v167[1] = "\u00fb";
            v167[2] = v165;
            v221 = InternalUtil.invokeMethodHandle();
            v221 = InternalUtil.spreadOf();
            v173 = NewGlobalRef(v221);
            v221 = sub_46EF4360ED20(a1, 83096, v173);
        }
        v42 = new Object[3];
        v42[0] = COERCE_DOUBLE(v223);
        v47 = Long.valueOf();
        v42[1] = v47;
        v48 = Long.valueOf();
        v42[2] = v48;
        v52 = InternalUtil.invokeSpread();
        v54 = v52.floatValue();
        v223 = (int)v54;
        if (((int)(NativeSupport.raw(83097, v221))) == 0) {
            v175 = Object.lookup();
            return 0.0;
            v177 = new Class[3];
            v177[0] = MethodHandles.Lookup.class;
            v177[1] = String.class;
            v177[2] = MethodType.class;
            v184 = MethodType.methodType();
            return 0.0;
            v175.findStatic();
            v192 = new Class[3];
            v192[0] = Object.class;
            v192[1] = Long.TYPE;
            v192[2] = Long.TYPE;
            v201 = MethodType.methodType();
            v203 = new Object[3];
            v203[0] = v175;
            v203[1] = "\u00fb";
            v203[2] = v201;
            v221 = InternalUtil.invokeMethodHandle();
            v221 = InternalUtil.spreadOf();
            v207 = NewGlobalRef(v221);
            v221 = sub_46EF4360ED20(a1, 83097, v207);
        }
        v56 = new Object[3];
        v56[0] = COERCE_DOUBLE(v223);
        v61 = Long.valueOf();
        v56[1] = v61;
        v62 = Long.valueOf();
        v56[2] = v62;
        v66 = InternalUtil.invokeSpread();
        v209 = v66.floatValue();
        v224 = (int)v209;
        v223 = Math.hypot(v223);
    }

    public static double L(SI arg0) {
        // non-native method; body present in original jar bytecode
        return 0.0;
    }

    // native EA: 0x46ef388a5b70  ((La/TU;La/SI;)D)
    // lift confidence: low
    public static double t(TU arg0, SI arg1) {
            long v11;
            long v16;
            long v17;
            long v21;
            long v24;
            long v28;
            long v33;
            long v34;
            long v38;
            long v41;
            long v46;
            long v47;
            long v51;
            long v54;
            long v58;
            long v60;
            long v63;
            long v71;
            long v78;
            long v81;
            long v90;
            long v92;
            long v98;
            long v100;
            long v102;
            long v105;
            long v110;
            long v120;
            long v128;
            long v131;
            long v133;
            long v137;
            long v140;
            long v143;
            long v148;
            long v154;
            long v157;
            long v166;
            long v168;
            long v172;
            long v174;
            long v176;
            long v179;
            long v184;
            long v194;
            long v203;
            long v205;
            long v209;
            long v214;
            long v215;
            long v219;
            long v222;
            long v224;
            long v230;
            long v239;
            long v248;
            long v250;
            long v254;
            long v256;
            long v261;
            long v262;
            long v265;
            long v268;
            long v270;
            long v276;
            long v285;
            long v294;
            long v296;
            long v300;
            long v302;
            long v306;
            long v311;
            long v312;
            long v315;
            long v318;
            long v320;
            long v326;
            long v334;
            long v343;
            long v345;
            long v349;
            long v351;
            long v356;
            long v357;
            long v360;
            long v363;
            long v365;
            long v372;
            long v381;
            long v390;
            long v392;
            long v396;
            long v398;
            long v402;
            long v407;
            long v408;
            long v412;
            long v428;
            long v429;
            long v430;
            long v431;

        if (((int)(NativeSupport.raw(83098, v428))) == 0) {
            v60 = Object.lookup();
            v63 = new Class[3];
            v63[0] = MethodHandles.Lookup.class;
            v63[1] = String.class;
            v63[2] = MethodType.class;
            v71 = MethodType.methodType();
            v60.findStatic();
            v78 = new Class[3];
            v81 = env;
            NativeSupport.raw(a1, v78, 0, Object.class);
            v78[1] = Long.TYPE;
            v78[2] = Long.TYPE;
            v90 = MethodType.methodType();
            v92 = new Object[3];
            v92[0] = v60;
            v92[1] = "\u00fb";
            v92[2] = v90;
            v428 = InternalUtil.invokeMethodHandle();
            v428 = InternalUtil.spreadOf();
            v98 = NewGlobalRef(v428);
            v428 = sub_46EF4360ED20(a1, 83098, v98);
        }
        v11 = new Object[3];
        v11[0] = arg1;
        v16 = Long.valueOf();
        v11[1] = v16;
        v17 = Long.valueOf();
        v11[2] = v17;
        v21 = InternalUtil.invokeSpread();
        v21.floatValue();
        if (((int)(NativeSupport.raw(83099, v428))) == 0) {
            v100 = Object.lookup();
            return 0.0;
            v102 = new Class[3];
            v105 = env;
            NativeSupport.raw(a1, v102, 0, MethodHandles.Lookup.class);
            v102[1] = String.class;
            v102[2] = MethodType.class;
            v110 = MethodType.methodType();
            v100.findStatic();
            v120 = new Class[3];
            v120[0] = Float.TYPE;
            v128 = GetStaticObjectField(Long.class);
            v120[1] = v128;
            v120[2] = Long.TYPE;
            v131 = MethodType.methodType();
            v133 = new Object[3];
            v133[0] = v100;
            v133[1] = "\u00d8";
            v133[2] = v131;
            v428 = InternalUtil.invokeMethodHandle();
            v428 = InternalUtil.spreadOf();
            v137 = NewGlobalRef(v428);
            v428 = sub_46EF4360ED20(a1, 83099, v137);
        }
        v24 = new Object[3];
        v28 = Float.valueOf();
        v24[0] = v28;
        v33 = Long.valueOf();
        v24[1] = v33;
        v34 = Long.valueOf();
        v24[2] = v34;
        v38 = InternalUtil.invokeSpread();
        v38.floatValue();
        if (((int)(NativeSupport.raw(83100, v428))) == 0) {
            v429 = Object.lookup();
            return 0.0;
            v140 = new Class[3];
            v143 = env;
            NativeSupport.raw(a1, v140, 0, MethodHandles.Lookup.class);
            v140[1] = String.class;
            v140[2] = MethodType.class;
            v148 = MethodType.methodType();
            return 0.0;
            v431 = v429.findStatic();
            v154 = new Class[3];
            v157 = env;
            NativeSupport.raw(a1, v154, 0, Object.class);
            v154[1] = Long.TYPE;
            v154[2] = Long.TYPE;
            v166 = MethodType.methodType();
            v168 = new Object[3];
            v168[0] = v429;
            v168[1] = "\u00fb";
            v168[2] = v166;
            v428 = InternalUtil.invokeMethodHandle();
            v428 = InternalUtil.spreadOf();
            v172 = NewGlobalRef(v428);
            v428 = sub_46EF4360ED20(a1, 83100, v172);
        }
        v41 = new Object[3];
        v41[0] = arg1;
        v46 = Long.valueOf();
        v41[1] = v46;
        v47 = Long.valueOf();
        v41[2] = v47;
        v51 = InternalUtil.invokeSpread();
        v51.floatValue();
        if (((int)(NativeSupport.raw(83101, v428))) == 0) {
            v174 = Object.lookup();
            return 0.0;
            v176 = new Class[3];
            v179 = env;
            NativeSupport.raw(a1, v176, 0, MethodHandles.Lookup.class);
            v176[1] = String.class;
            v176[2] = MethodType.class;
            v184 = MethodType.methodType();
            v430 = v174.findStatic();
            v194 = new Class[3];
            v194[0] = Float.TYPE;
            v194[1] = Long.TYPE;
            v194[2] = Long.TYPE;
            v203 = MethodType.methodType();
            v205 = new Object[3];
            v205[0] = v174;
            v205[1] = "\u00d8";
            v205[2] = v203;
            v428 = InternalUtil.invokeMethodHandle();
            v428 = InternalUtil.spreadOf();
            v209 = NewGlobalRef(v428);
            v428 = sub_46EF4360ED20(a1, 83101, v209);
        }
        v54 = new Object[3];
        v58 = Float.valueOf();
        v54[0] = v58;
        v214 = Long.valueOf();
        v54[1] = v214;
        v215 = Long.valueOf();
        v54[2] = v215;
        v219 = InternalUtil.invokeSpread();
        v219.floatValue();
        if (((int)(NativeSupport.raw(83102, v428))) == 0) {
            v222 = Object.lookup();
            return 0.0;
            v224 = new Class[3];
            v224[0] = MethodHandles.Lookup.class;
            v224[1] = String.class;
            v224[2] = MethodType.class;
            v230 = MethodType.methodType();
            return 0.0;
            v429 = v222.findStatic();
            v239 = new Class[3];
            v239[0] = Object.class;
            v239[1] = Long.TYPE;
            v239[2] = Long.TYPE;
            v248 = MethodType.methodType();
            v250 = new Object[3];
            v250[0] = v222;
            v250[1] = "\u00fb";
            v250[2] = v248;
            v428 = InternalUtil.invokeMethodHandle();
            v428 = InternalUtil.spreadOf();
            v254 = NewGlobalRef(v428);
            v428 = sub_46EF4360ED20(a1, 83102, v254);
        }
        v256 = new Object[3];
        v256[0] = arg0;
        v261 = Long.valueOf();
        v256[1] = v261;
        v262 = Long.valueOf();
        v256[2] = v262;
        v265 = InternalUtil.invokeSpread();
        v265.floatValue();
        if (((int)(NativeSupport.raw(83103, v428))) == 0) {
            v268 = Object.lookup();
            return 0.0;
            v270 = new Class[3];
            v270[0] = MethodHandles.Lookup.class;
            v270[1] = String.class;
            v270[2] = MethodType.class;
            v276 = MethodType.methodType();
            return 0.0;
            v430 = v268.findStatic();
            v285 = new Class[3];
            v285[0] = Double.TYPE;
            v285[1] = Long.TYPE;
            v285[2] = Long.TYPE;
            v294 = MethodType.methodType();
            v296 = new Object[3];
            v296[0] = v268;
            v296[1] = "\u00d8";
            v296[2] = v294;
            v428 = InternalUtil.invokeMethodHandle();
            v428 = InternalUtil.spreadOf();
            v300 = NewGlobalRef(v428);
            v428 = sub_46EF4360ED20(a1, 83103, v300);
        }
        v302 = new Object[3];
        v306 = Double.valueOf();
        v302[0] = v306;
        v311 = Long.valueOf();
        v302[1] = v311;
        v312 = Long.valueOf();
        v302[2] = v312;
        v315 = InternalUtil.invokeSpread();
        v315.doubleValue();
        if (((int)(NativeSupport.raw(83104, v428))) == 0) {
            v318 = Object.lookup();
            return 0.0;
            v320 = new Class[3];
            v320[0] = MethodHandles.Lookup.class;
            v320[1] = String.class;
            v320[2] = MethodType.class;
            v326 = MethodType.methodType();
            return 0.0;
            v430 = v318.findStatic();
            v334 = new Class[3];
            v334[0] = Object.class;
            v334[1] = Long.TYPE;
            v334[2] = Long.TYPE;
            v343 = MethodType.methodType();
            v345 = new Object[3];
            v345[0] = v318;
            v345[1] = "\u00fb";
            v345[2] = v343;
            v428 = InternalUtil.invokeMethodHandle();
            v428 = InternalUtil.spreadOf();
            v349 = NewGlobalRef(v428);
            v428 = sub_46EF4360ED20(a1, 83104, v349);
        }
        v351 = new Object[3];
        v351[0] = arg0;
        v356 = Long.valueOf();
        v351[1] = v356;
        v357 = Long.valueOf();
        v351[2] = v357;
        v360 = InternalUtil.invokeSpread();
        v360.floatValue();
        if (((int)(NativeSupport.raw(83105, v428))) == 0) {
            v363 = Object.lookup();
            return 0.0;
            v365 = new Class[3];
            v365[0] = MethodHandles.Lookup.class;
            v365[1] = String.class;
            v365[2] = MethodType.class;
            v372 = MethodType.methodType();
            return 0.0;
            v430 = v363.findStatic();
            v381 = new Class[3];
            v381[0] = Double.TYPE;
            v381[1] = Long.TYPE;
            v381[2] = Long.TYPE;
            v390 = MethodType.methodType();
            v392 = new Object[3];
            v392[0] = v363;
            v392[1] = "\u00d8";
            v392[2] = v390;
            v428 = InternalUtil.invokeMethodHandle();
            v428 = InternalUtil.spreadOf();
            v396 = NewGlobalRef(v428);
            v428 = sub_46EF4360ED20(a1, 83105, v396);
        }
        v398 = new Object[3];
        v402 = Double.valueOf();
        v398[0] = v402;
        v407 = Long.valueOf();
        v398[1] = v407;
        v408 = Long.valueOf();
        v398[2] = v408;
        v412 = InternalUtil.invokeSpread();
        v412.doubleValue();
        NativeSupport.raw(a1);
    }

    // native EA: 0x46ef388aa710  ((La/SI;La/SI;)Z)
    // lift confidence: low
    public static boolean Q(SI arg0, SI arg1) {
            long v11;
            long v16;
            long v17;
            long v21;
            long v23;
            long v29;
            long v30;
            long v34;
            long v36;
            long v41;
            long v42;
            long v46;
            long v48;
            long v53;
            long v54;
            long v58;
            long v61;
            long v66;
            long v67;
            long v70;
            long v74;
            long v80;
            long v87;
            long v96;
            long v98;
            long v102;
            long v104;
            long v110;
            long v111;
            long v115;
            long v117;
            long v123;
            long v128;
            long v141;
            long v143;
            long v147;
            long v150;
            long v154;
            long v159;
            long v160;
            long v164;
            long v166;
            long v172;
            long v177;
            long v187;
            long v189;
            long v193;
            long v196;
            long v201;
            long v202;
            long v206;
            long v208;
            long v214;
            long v222;
            long v232;
            long v234;
            long v238;
            long v241;
            long v247;
            long v248;
            long v252;
            long v255;
            long v258;
            long v266;
            long v270;
            long v273;
            long v281;
            long v283;
            long v289;
            long v292;
            long v295;
            long v300;
            long v303;
            long v306;
            long v314;
            long v316;
            long v320;
            long v323;
            long v326;
            long v331;
            long v334;
            long v337;
            long v345;
            long v347;
            long v351;
            long v354;
            long v357;
            long v362;
            long v368;
            long v370;
            long v378;
            long v380;
            long v384;
            long v387;
            long v390;
            long v395;
            long v402;
            long v405;
            long v414;
            long v416;
            long v420;
            long v442;
            long v443;
            long v444;
            long v445;

        if (((int)(NativeSupport.raw(83106, v442))) == 0) {
            v255 = Object.lookup();
            v258 = new Class[3];
            v258[0] = MethodHandles.Lookup.class;
            v258[1] = String.class;
            v258[2] = MethodType.class;
            v266 = MethodType.methodType();
            v255.findStatic();
            return false;
            v270 = new Class[3];
            v273 = env;
            NativeSupport.raw(a1, v270, 0, Object.class);
            v270[1] = Long.TYPE;
            v270[2] = Long.TYPE;
            v281 = MethodType.methodType();
            v283 = new Object[3];
            v283[0] = v255;
            v283[1] = "\u00fb";
            v283[2] = v281;
            v442 = InternalUtil.invokeMethodHandle();
            v442 = InternalUtil.spreadOf();
            v289 = NewGlobalRef(v442);
            v442 = sub_46EF4360ED20(a1, 83106, v289);
        }
        v11 = new Object[3];
        v11[0] = arg0;
        v16 = Long.valueOf();
        v11[1] = v16;
        v17 = Long.valueOf();
        v11[2] = v17;
        v21 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(83107, v442))) == 0) {
            v443 = Object.lookup();
            return false;
            v292 = new Class[3];
            v295 = env;
            NativeSupport.raw(a1, v292, 0, MethodHandles.Lookup.class);
            v292[1] = String.class;
            v292[2] = MethodType.class;
            v300 = MethodType.methodType();
            return false;
            v445 = v443.findStatic();
            return false;
            v303 = new Class[3];
            v306 = env;
            NativeSupport.raw(a1, v303, 0, Object.class);
            v303[1] = Long.TYPE;
            v303[2] = Long.TYPE;
            v314 = MethodType.methodType();
            v316 = new Object[3];
            v316[0] = v443;
            v316[1] = "\u00fb";
            v316[2] = v314;
            v442 = InternalUtil.invokeMethodHandle();
            v442 = InternalUtil.spreadOf();
            v320 = NewGlobalRef(v442);
            v442 = sub_46EF4360ED20(a1, 83107, v320);
        }
        v23 = new Object[3];
        v23[0] = arg1;
        v29 = Long.valueOf();
        v23[1] = v29;
        v30 = Long.valueOf();
        v23[2] = v30;
        v34 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(83108, v442))) == 0) {
            v443 = Object.lookup();
            return false;
            v323 = new Class[3];
            v326 = env;
            NativeSupport.raw(a1, v323, 0, MethodHandles.Lookup.class);
            v323[1] = String.class;
            v323[2] = MethodType.class;
            v331 = MethodType.methodType();
            return false;
            v445 = v443.findStatic();
            return false;
            v334 = new Class[3];
            v337 = env;
            NativeSupport.raw(a1, v334, 0, Object.class);
            v334[1] = Long.TYPE;
            v334[2] = Long.TYPE;
            v345 = MethodType.methodType();
            v347 = new Object[3];
            v347[0] = v443;
            v347[1] = "\u00fb";
            v347[2] = v345;
            v442 = InternalUtil.invokeMethodHandle();
            v442 = InternalUtil.spreadOf();
            v351 = NewGlobalRef(v442);
            v442 = sub_46EF4360ED20(a1, 83108, v351);
        }
        v36 = new Object[3];
        v36[0] = v34;
        v41 = Long.valueOf();
        v36[1] = v41;
        v42 = Long.valueOf();
        v36[2] = v42;
        v46 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(83109, v442))) == 0) {
            v443 = Object.lookup();
            v354 = new Class[3];
            v357 = env;
            NativeSupport.raw(a1, v354, 0, MethodHandles.Lookup.class);
            v354[1] = String.class;
            v354[2] = MethodType.class;
            v362 = MethodType.methodType();
            v445 = v443.findStatic();
            v368 = new Class[4];
            v368[0] = Object.class;
            v370 = env;
            NativeSupport.raw(a1, v368, 1, Object.class);
            v368[2] = Long.TYPE;
            v368[3] = Long.TYPE;
            v378 = MethodType.methodType();
            v380 = new Object[3];
            v380[0] = v443;
            v380[1] = "\u00fb";
            v380[2] = v378;
            v442 = InternalUtil.invokeMethodHandle();
            v442 = InternalUtil.spreadOf();
            v384 = NewGlobalRef(v442);
            v442 = sub_46EF4360ED20(a1, 83109, v384);
        }
        v48 = new Object[4];
        v48[0] = v21;
        v48[1] = v46;
        v53 = Long.valueOf();
        v48[2] = v53;
        v54 = Long.valueOf();
        v48[3] = v54;
        v58 = InternalUtil.invokeSpread();
        v58.doubleValue();
        if (((int)(NativeSupport.raw(83110, v442))) == 0) {
            v443 = Object.lookup();
            return false;
            v387 = new Class[3];
            v390 = env;
            NativeSupport.raw(a1, v387, 0, MethodHandles.Lookup.class);
            v387[1] = String.class;
            v387[2] = MethodType.class;
            v395 = MethodType.methodType();
            v445 = v443.findStatic();
            v402 = new Class[3];
            v405 = env;
            NativeSupport.raw(a1, v402, 0, Object.class);
            v402[1] = Long.TYPE;
            v402[2] = Long.TYPE;
            v414 = MethodType.methodType();
            v416 = new Object[3];
            v416[0] = v443;
            v416[1] = "\u00fb";
            v416[2] = v414;
            v442 = InternalUtil.invokeMethodHandle();
            v442 = InternalUtil.spreadOf();
            v420 = NewGlobalRef(v442);
            v442 = sub_46EF4360ED20(a1, 83110, v420);
        }
        v61 = new Object[3];
        v61[0] = v34;
        v66 = Long.valueOf();
        v61[1] = v66;
        v67 = Long.valueOf();
        v61[2] = v67;
        v70 = InternalUtil.invokeSpread();
        v70.doubleValue();
        if (((int)(NativeSupport.raw(83111, v442))) == 0) {
            v444 = Object.lookup();
            return false;
            v74 = new Class[3];
            v74[0] = MethodHandles.Lookup.class;
            v74[1] = String.class;
            v74[2] = MethodType.class;
            v80 = MethodType.methodType();
            v444 = v444.findStatic();
            v87 = new Class[3];
            v87[0] = Object.class;
            v87[1] = Long.TYPE;
            v87[2] = Long.TYPE;
            v96 = MethodType.methodType();
            v98 = new Object[3];
            v98[0] = v444;
            v98[1] = "\u00fb";
            v98[2] = v96;
            v442 = InternalUtil.invokeMethodHandle();
            v442 = InternalUtil.spreadOf();
            v102 = NewGlobalRef(v442);
            v442 = sub_46EF4360ED20(a1, 83111, v102);
        }
        v104 = new Object[3];
        v104[0] = arg0;
        v110 = Long.valueOf();
        v104[1] = v110;
        v111 = Long.valueOf();
        v104[2] = v111;
        v444 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(83112, v442))) == 0) {
            v115 = Object.lookup();
            return false;
            v117 = new Class[3];
            v117[0] = MethodHandles.Lookup.class;
            v117[1] = String.class;
            v117[2] = MethodType.class;
            v123 = MethodType.methodType();
            return false;
            v445 = v115.findStatic();
            return false;
            v128 = new Class[4];
            v128[0] = Object.class;
            v128[1] = Double.TYPE;
            v128[2] = Long.TYPE;
            v128[3] = Long.TYPE;
            v141 = MethodType.methodType();
            v143 = new Object[3];
            v143[0] = v115;
            v143[1] = "\u00fb";
            v143[2] = v141;
            v442 = InternalUtil.invokeMethodHandle();
            v442 = InternalUtil.spreadOf();
            v147 = NewGlobalRef(v442);
            v442 = sub_46EF4360ED20(a1, 83112, v147);
        }
        v150 = new Object[4];
        v150[0] = v444;
        v154 = Double.valueOf();
        v150[1] = v154;
        v159 = Long.valueOf();
        v150[2] = v159;
        v160 = Long.valueOf();
        v150[3] = v160;
        v444 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(83113, v442))) == 0) {
            v164 = Object.lookup();
            return false;
            v166 = new Class[3];
            v166[0] = MethodHandles.Lookup.class;
            v166[1] = String.class;
            v166[2] = MethodType.class;
            v172 = MethodType.methodType();
            return false;
            v445 = v164.findStatic();
            return false;
            v177 = new Class[4];
            v177[0] = Object.class;
            v177[1] = Object.class;
            v177[2] = Long.TYPE;
            v177[3] = Long.TYPE;
            v187 = MethodType.methodType();
            v189 = new Object[3];
            v189[0] = v164;
            v189[1] = "\u00fb";
            v189[2] = v187;
            v442 = InternalUtil.invokeMethodHandle();
            v442 = InternalUtil.spreadOf();
            v193 = NewGlobalRef(v442);
            v442 = sub_46EF4360ED20(a1, 83113, v193);
        }
        v196 = new Object[4];
        v196[0] = v21;
        v196[1] = v444;
        v201 = Long.valueOf();
        v196[2] = v201;
        v202 = Long.valueOf();
        v196[3] = v202;
        v444 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(83114, v442))) == 0) {
            v206 = Object.lookup();
            return false;
            v208 = new Class[3];
            v208[0] = MethodHandles.Lookup.class;
            v208[1] = String.class;
            v208[2] = MethodType.class;
            v214 = MethodType.methodType();
            return false;
            v445 = v206.findStatic();
            v222 = new Class[5];
            v222[0] = Object.class;
            v222[1] = Object.class;
            v222[2] = Object.class;
            v222[3] = Long.TYPE;
            v222[4] = Long.TYPE;
            v232 = MethodType.methodType();
            v234 = new Object[3];
            v234[0] = v206;
            v234[1] = "\u00d8";
            v234[2] = v232;
            v442 = InternalUtil.invokeMethodHandle();
            v442 = InternalUtil.spreadOf();
            v238 = NewGlobalRef(v442);
            v442 = sub_46EF4360ED20(a1, 83114, v238);
        }
        v241 = new Object[5];
        v241[0] = v34;
        v241[1] = v21;
        v241[2] = v444;
        v247 = Long.valueOf();
        v241[3] = v247;
        v248 = Long.valueOf();
        v241[4] = v248;
        v252 = InternalUtil.invokeSpread();
        v252.booleanValue();
    }

    // native EA: 0x46ef388af730  ((FF)La/mz;)
    // lift confidence: low
    public static mz G(float arg0, float arg1) {
            long v11;
            double v12;
            long v14;
            long v18;
            long v23;
            long v24;
            long v28;
            float v30;
            long v32;
            long v36;
            long v41;
            long v42;
            long v46;
            float v48;
            double v49;
            long v51;
            long v55;
            long v60;
            long v61;
            long v65;
            float v67;
            long v69;
            long v73;
            long v75;
            long v77;
            long v84;
            long v92;
            long v97;
            long v106;
            long v108;
            long v114;
            long v116;
            long v118;
            long v124;
            long v131;
            long v136;
            long v145;
            long v147;
            long v151;
            long v153;
            long v155;
            long v161;
            long v168;
            long v173;
            long v182;
            long v184;
            long v188;
            long v190;
            long v192;
            long v198;
            long v205;
            long v217;
            long v219;
            long v223;
            long v228;
            long v229;
            long v233;
            float v235;
            long v238;
            long v247;
            long v249;
            long v251;
            Object[] v253 = new Object[3];

        v11 = F7.a ^ 0x5CCCCC0F;
        v12 = (float)(arg1 * (-0.017453292));
        v251 = v12;
        v253 = v11;
        if (((int)(NativeSupport.raw(83115, v247))) == 0) {
            v75 = Object.lookup();
            return null;
            v77 = new Class[3];
            v77[0] = MethodHandles.Lookup.class;
            v77[1] = String.class;
            v77[2] = MethodType.class;
            v84 = MethodType.methodType();
            v75.findStatic();
            v92 = new Class[3];
            v97 = env;
            NativeSupport.raw(a1, v92, 0, Double.TYPE);
            v92[1] = Long.TYPE;
            v92[2] = Long.TYPE;
            v106 = MethodType.methodType();
            v108 = new Object[3];
            v108[0] = v75;
            v108[1] = "\u00d8";
            v108[2] = v106;
            v247 = InternalUtil.invokeMethodHandle();
            v247 = InternalUtil.spreadOf();
            v114 = NewGlobalRef(v247);
            v247 = sub_46EF4360ED20(a1, 83115, v114);
        }
        v14 = new Object[3];
        v18 = Double.valueOf();
        v14[0] = v18;
        v23 = Long.valueOf();
        v14[1] = v23;
        v24 = Long.valueOf();
        v14[2] = v24;
        v28 = InternalUtil.invokeSpread();
        v30 = v28.floatValue();
        v251 = v12;
        v253 = v11;
        if (((int)(NativeSupport.raw(83116, v247))) == 0) {
            v116 = Object.lookup();
            return null;
            v118 = new Class[3];
            v118[0] = MethodHandles.Lookup.class;
            v118[1] = String.class;
            v118[2] = MethodType.class;
            v124 = MethodType.methodType();
            return null;
            v116.findStatic();
            v131 = new Class[3];
            v136 = env;
            NativeSupport.raw(a1, v131, 0, Double.TYPE);
            v131[1] = Long.TYPE;
            v131[2] = Long.TYPE;
            v145 = MethodType.methodType();
            v147 = new Object[3];
            v147[0] = v116;
            v147[1] = "\u00d8";
            v147[2] = v145;
            v247 = InternalUtil.invokeMethodHandle();
            v247 = InternalUtil.spreadOf();
            v151 = NewGlobalRef(v247);
            v247 = sub_46EF4360ED20(a1, 83116, v151);
        }
        v32 = new Object[3];
        v36 = Double.valueOf();
        v32[0] = v36;
        v41 = Long.valueOf();
        v32[1] = v41;
        v42 = Long.valueOf();
        v32[2] = v42;
        v46 = InternalUtil.invokeSpread();
        v48 = v46.floatValue();
        v49 = (float)(arg0 * 0.017453292);
        v251 = v49;
        v253 = v11;
        if (((int)(NativeSupport.raw(83117, v247))) == 0) {
            v153 = Object.lookup();
            return null;
            v155 = new Class[3];
            v155[0] = MethodHandles.Lookup.class;
            v155[1] = String.class;
            v155[2] = MethodType.class;
            v161 = MethodType.methodType();
            return null;
            v153.findStatic();
            v168 = new Class[3];
            v173 = env;
            NativeSupport.raw(a1, v168, 0, Double.TYPE);
            v168[1] = Long.TYPE;
            v168[2] = Long.TYPE;
            v182 = MethodType.methodType();
            v184 = new Object[3];
            v184[0] = v153;
            v184[1] = "\u00d8";
            v184[2] = v182;
            v247 = InternalUtil.invokeMethodHandle();
            v247 = InternalUtil.spreadOf();
            v188 = NewGlobalRef(v247);
            v247 = sub_46EF4360ED20(a1, 83117, v188);
        }
        v51 = new Object[3];
        v55 = Double.valueOf();
        v51[0] = v55;
        v60 = Long.valueOf();
        v51[1] = v60;
        v61 = Long.valueOf();
        v51[2] = v61;
        v65 = InternalUtil.invokeSpread();
        v67 = v65.floatValue();
        v251 = v49;
        v253 = v11;
        if (((int)(NativeSupport.raw(83118, v247))) == 0) {
            v190 = Object.lookup();
            return null;
            v192 = new Class[3];
            v192[0] = MethodHandles.Lookup.class;
            v192[1] = String.class;
            v192[2] = MethodType.class;
            v198 = MethodType.methodType();
            return null;
            v249 = v190.findStatic();
            v205 = new Class[3];
            v205[0] = Double.TYPE;
            v205[1] = Long.TYPE;
            v205[2] = Long.TYPE;
            v217 = MethodType.methodType();
            v219 = new Object[3];
            v219[0] = v190;
            v219[1] = "\u00d8";
            v219[2] = v217;
            v247 = InternalUtil.invokeMethodHandle();
            v247 = InternalUtil.spreadOf();
            v223 = NewGlobalRef(v247);
            v247 = sub_46EF4360ED20(a1, 83118, v223);
        }
        v69 = new Object[3];
        v73 = Double.valueOf();
        v69[0] = v73;
        v228 = Long.valueOf();
        v69[1] = v228;
        v229 = Long.valueOf();
        v69[2] = v229;
        v233 = InternalUtil.invokeSpread();
        v235 = v233.floatValue();
        v238 = COERCE_DOUBLE(new mz());
        if (v238 != 0.0) {
            super.<init>((float)(v48 * v67), (float)(-v235), (float)(v30 * v67));
        }
    }

    // native EA: 0x46ef388b2160  ((F)F)
    // lift confidence: high
    public static float m(float arg0) {
            double v8;

        v8 = (float)(arg0 / 45.0);
            return v8 = Math.rint(v8);
    }

    // native EA: 0x46ef388b2230  ((FF)[F)
    // lift confidence: low
    public static float[] E(float arg0, float arg1) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v24;
            long v29;
            long v30;
            long v34;
            long v40;
            long v41;
            long v44;
            long v46;
            long v51;
            long v52;
            long v56;
            long v57;
            long v60;
            long v62;
            long v69;
            long v74;
            long v80;
            long v83;
            long v85;
            long v91;
            long v93;
            long v95;
            long v101;
            long v106;
            long v112;
            long v115;
            long v117;
            long v121;
            long v127;
            long v128;
            long v132;
            long v133;
            long v139;
            long v140;
            long v144;
            long v146;
            long v148;
            long v155;
            long v160;
            long v163;
            long v171;
            long v173;
            long v179;
            long v182;
            long v183;
            int v186;
            long v188;
            long v193;
            long v194;
            Object v195;
            long v199;
            long v201;
            long v206;
            long v208;
            long v209;
            long v213;
            long v218;
            long v223;
            long v225;
            long v226;
            long v230;
            long v234;
            long v241;
            long v243;
            long v248;
            long v249;
            long v250;
            long v254;
            long v256;
            long v259;
            long v260;
            long v263;
            long v269;
            long v274;
            long v275;
            long v279;
            long v284;
            long v286;
            long v293;
            long v298;
            long v301;
            long v310;
            long v312;
            long v318;
            long v320;
            long v325;
            long v327;
            long v333;
            long v341;
            long v347;
            long v351;
            long v353;
            long v359;
            long v360;
            long v363;
            long v364;
            long v370;
            long v372;
            long v374;
            long v381;
            long v389;
            long v399;
            long v401;
            long v407;
            long v413;
            Object[] v418 = new Object[4];
            long v424;
            long v425;
            long v426;
            long v427;
            long v428;
            long v431;
            long v432;

        v10 = F7.a ^ 0x544747D859C9;
        if (((int)(NativeSupport.raw(83120, v432))) == 0) {
            v60 = Object.lookup();
            return null;
            v62 = new Class[3];
            v62[0] = MethodHandles.Lookup.class;
            v62[1] = String.class;
            v62[2] = MethodType.class;
            v69 = MethodType.methodType();
            v431 = v60.findStatic();
            return null;
            v74 = new Class[2];
            v80 = GetStaticObjectField(Long.class);
            v74[0] = v80;
            v74[1] = Long.TYPE;
            v83 = MethodType.methodType();
            v85 = new Object[3];
            v85[0] = v60;
            v85[1] = "\u00d8";
            v85[2] = v83;
            v432 = InternalUtil.invokeMethodHandle();
            v432 = InternalUtil.spreadOf();
            v91 = NewGlobalRef(v432);
            v432 = sub_46EF4360ED20(a1, 83120, v91);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(83122, v432))) == 0) {
            v93 = Object.lookup();
            return null;
            v95 = new Class[3];
            v95[0] = MethodHandles.Lookup.class;
            v95[1] = String.class;
            v95[2] = MethodType.class;
            v101 = MethodType.methodType();
            return null;
            v424 = v93.findStatic();
            return null;
            v106 = new Class[2];
            v112 = GetStaticObjectField(Long.class);
            v106[0] = v112;
            v106[1] = Long.TYPE;
            v115 = MethodType.methodType();
            v117 = new Object[3];
            v117[0] = v93;
            v117[1] = "\u00d8";
            v117[2] = v115;
            v432 = InternalUtil.invokeMethodHandle();
            v432 = InternalUtil.spreadOf();
            v121 = NewGlobalRef(v432);
            v432 = sub_46EF4360ED20(a1, 83122, v121);
        }
        v24 = new Object[2];
        v29 = Long.valueOf();
        v24[0] = v29;
        v30 = Long.valueOf();
        v24[1] = v30;
        v34 = InternalUtil.invokeSpread();
        if ((v22 == 0) || (v34 != 0)) {
            v22 = arg0;
            v10 = arg1;
            if (v34 == 0) {
                // label LABEL_151:
                // goto LABEL_152;
            }
            v425 = v34.l(v22);
        } else {
            if (F7.class == 0) {
                // goto LABEL_31;
            }
            if (F7.class == 0) {
                // goto LABEL_31;
            }
            v40 = env;
            if (F7.d == 0) {
                v41 = NativeSupport.raw(a1);
                // label LABEL_32:
                v44 = env;
                if ((NativeSupport.raw(a1, v41, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(83126, v432))) == 0) {
                        v146 = Object.lookup();
                        return null;
                        v148 = new Class[3];
                        v148[0] = MethodHandles.Lookup.class;
                        v148[1] = String.class;
                        v148[2] = MethodType.class;
                        v155 = MethodType.methodType();
                        return null;
                        v146.findStatic();
                        return null;
                        v160 = new Class[3];
                        v163 = env;
                        NativeSupport.raw(a1, v160, 0, Object.class);
                        v160[1] = Long.TYPE;
                        v160[2] = Long.TYPE;
                        v171 = MethodType.methodType();
                        v173 = new Object[3];
                        v173[0] = v146;
                        v173[1] = "\u00d8";
                        v173[2] = v171;
                        v432 = InternalUtil.invokeMethodHandle();
                        v432 = InternalUtil.spreadOf();
                        v179 = NewGlobalRef(v432);
                        v432 = sub_46EF4360ED20(a1, 83126, v179);
                    }
                    v46 = new Object[3];
                    v46[0] = v41;
                    v51 = Long.valueOf();
                    v46[1] = v51;
                    v52 = Long.valueOf();
                    v46[2] = v52;
                    v56 = InternalUtil.invokeSpread();
                    if (v56 != 0) {
                        // label LABEL_45:
                        v57 = env;
                        // label LABEL_247:
                        NativeSupport.raw(a1);
                        return null;
                    }
                    // goto LABEL_151;
                }
                // label LABEL_246:
                v57 = env;
                // goto LABEL_247;
                // label LABEL_245:
                NativeSupport.raw(a1);
                // goto LABEL_246;
            }
            v425 = NativeSupport.raw(a1, F7.class, F7.d);
            if (NativeSupport.hasException()) {
                // label LABEL_31:
                v41 = NativeSupport.exceptionOccurred();
                // goto LABEL_32;
            }
        }
        if (F7.class == 0) {
            // goto LABEL_106;
        }
        if (F7.class == 0) {
            // goto LABEL_106;
        }
        v127 = env;
        if (F7.d == 0) {
            v128 = NativeSupport.raw(a1);
            // label LABEL_107:
            v44 = env;
            if (Pl.class == 0) {
                // goto LABEL_245;
            }
            if ((NativeSupport.raw(a1, v128, Pl.class)) == 0) {
                // goto LABEL_246;
            }
            if (((int)(NativeSupport.raw(83127, v432))) != 0) {
                // label LABEL_110:
                v132 = env;
                v133 = NativeSupport.raw(a1, 3, Object.class, 0);
                v133[0] = v128;
                if (Long.class == 0) {
                    // goto LABEL_157;
                }
                if (Long.class == 0) {
                    // goto LABEL_157;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_157;
                }
                v139 = Long.valueOf();
                v133[1] = v139;
                if (NativeSupport.hasException()) {
                    // goto LABEL_157;
                }
                v140 = Long.valueOf();
                v133[2] = v140;
                if (NativeSupport.hasException()) {
                    // goto LABEL_157;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_157;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_157;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_157;
                }
                v144 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_157;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_157;
                }
                if (v144 != 0) {
                    Throw();
                    // label LABEL_157:
                    v183 = NativeSupport.exceptionOccurred();
                    // label LABEL_228:
                    v44 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_245;
                    }
                    if ((NativeSupport.raw(a1, v183, Pl.class)) == 0) {
                        // goto LABEL_246;
                    }
                    // goto LABEL_231;
                }
                // label LABEL_281:
                v325 = env;
                if (NullPointerException.class == 0) {
                    v183 = NativeSupport.raw(a1);
                    // goto LABEL_228;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_157;
                // label LABEL_227:
                v183 = NativeSupport.raw(a1);
                // goto LABEL_228;
            }
            if (Object.class == 0) {
                // goto LABEL_157;
            }
            if (lookup == 0) {
                // goto LABEL_157;
            }
            v182 = Object.lookup();
            // goto LABEL_157;
            v132 = env;
            if (Class.class == 0) {
                // goto LABEL_227;
            }
            v234 = NativeSupport.raw(a1, 3, Class.class, 0);
            v132 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_227;
            }
            NativeSupport.raw(a1, v234, 0, MethodHandles.Lookup.class);
            v132 = env;
            if (String.class == 0) {
                // goto LABEL_227;
            }
            NativeSupport.raw(a1, v234, 1, String.class);
            v132 = env;
            if (MethodType.class == 0) {
                // goto LABEL_227;
            }
            NativeSupport.raw(a1, v234, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_157;
            }
            v241 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_157;
            }
            // goto LABEL_157;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_157;
            }
            v243 = env;
            if (self.findStatic == 0) {
                v183 = NativeSupport.raw(a1);
                // goto LABEL_228;
            }
            v413 = NativeSupport.raw(a1, "a");
            v182.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_157;
            }
            if (Pl.class == 0) {
                NativeSupport.exceptionOccurred();
                // goto LABEL_246;
            }
            v248 = env;
            NativeSupport.raw(a1, v249, 0, v250);
            if (Long.class != 0) {
                v254 = env;
                v256 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v249[1] = v256;
                v249[2] = Long.TYPE;
                v259 = MethodType.methodType();
                v363 = env;
                if (Object.class == 0) {
                    v260 = NativeSupport.raw(a1);
                    // goto LABEL_226;
                }
                v364 = NativeSupport.raw(a1, 3, Object.class, 0, v249);
                v364[0] = v182;
                v364[1] = "\u00d8";
                v364[2] = v259;
                v432 = InternalUtil.invokeMethodHandle();
                v432 = InternalUtil.spreadOf();
                v370 = NewGlobalRef(v432);
                v432 = sub_46EF4360ED20(a1, 83127, v370);
                // goto LABEL_110;
                v260 = NativeSupport.exceptionOccurred();
                // label LABEL_226:
                v263 = env;
                // label LABEL_313:
                if ((NativeSupport.raw(a1, v260, Pl.class)) == 0) {
                    v57 = env;
                    // goto LABEL_247;
                }
                // label LABEL_231:
                if (((int)(NativeSupport.raw(83129, v432))) == 0) {
                    v284 = Object.lookup();
                    return null;
                    v286 = new Class[3];
                    v286[0] = MethodHandles.Lookup.class;
                    v286[1] = String.class;
                    v286[2] = MethodType.class;
                    v293 = MethodType.methodType();
                    return null;
                    v284.findStatic();
                    return null;
                    v298 = new Class[3];
                    v301 = env;
                    NativeSupport.raw(a1, v298, 0, Object.class);
                    v298[1] = Long.TYPE;
                    v298[2] = Long.TYPE;
                    v310 = MethodType.methodType();
                    v312 = new Object[3];
                    v312[0] = v284;
                    v312[1] = "\u00d8";
                    v312[2] = v310;
                    v432 = InternalUtil.invokeMethodHandle();
                    v432 = InternalUtil.spreadOf();
                    v318 = NewGlobalRef(v432);
                    v432 = sub_46EF4360ED20(a1, 83129, v318);
                }
                v269 = new Object[3];
                v269[0] = v260;
                v274 = Long.valueOf();
                v269[1] = v274;
                v275 = Long.valueOf();
                v269[2] = v275;
                v279 = InternalUtil.invokeSpread();
                if (v279 != 0) {
                    // goto LABEL_45;
                }
                // goto LABEL_243;
                v360 = NativeSupport.raw(a1);
            } else {
                v360 = NativeSupport.exceptionOccurred();
            }
            v263 = env;
            // goto LABEL_313;
        }
        v426 = NativeSupport.raw(a1, F7.class, F7.d);
        if (NativeSupport.hasException()) {
            // label LABEL_106:
            v128 = NativeSupport.exceptionOccurred();
            // goto LABEL_107;
        }
        if (v279 <= v426) {
            v186 = -(v279 < v426);
        }
        v425 = v186;
        if (v22 != 0) {
            v425 = 2;
            if (v186 == 0) {
                v188 = new float[2];
                if (v188 == 0) {
                    // goto LABEL_157;
                }
                v427 = 0;
                v428 = arg0;
                if ((((int)v427) < v188.length) && (((int)v427) >= 0)) {
                    SetFloatArrayRegion(v188, (int)v427, 1, v428);
                    v427 = 1;
                    v428 = arg1;
                    v193 = (int)v427;
                    if ((((int)v427) < v188.length) && (((int)v427) >= 0)) {
                        v194 = env;
                        v195 = v428;
                        // label LABEL_169:
                        NativeSupport.raw(a1, v188, v193, 1, v195);
                        return null;
                    }
                }
                // goto LABEL_281;
            }
            // label LABEL_175:
            v199 = new float[2];
            if (v199 == 0) {
                return null;
            }
            v427 = 0;
            if (((int)(NativeSupport.raw(83131, v432))) == 0) {
                v320 = Object.lookup();
                return null;
                v327 = new Class[3];
                v327[0] = MethodHandles.Lookup.class;
                v327[1] = String.class;
                v327[2] = MethodType.class;
                v333 = MethodType.methodType();
                return null;
                v320.findStatic();
                v341 = new Class[3];
                v347 = GetStaticObjectField(Long.class);
                v341[0] = v347;
                v341[1] = Long.TYPE;
                v341[2] = Long.TYPE;
                v351 = MethodType.methodType();
                v353 = new Object[3];
                v353[0] = v320;
                v353[1] = "\u00d8";
                v353[2] = v351;
                v432 = InternalUtil.invokeMethodHandle();
                v432 = InternalUtil.spreadOf();
                v359 = NewGlobalRef(v432);
                v432 = sub_46EF4360ED20(a1, 83131, v359);
            }
            v201 = new Object[3];
            v206 = Long.valueOf();
            v201[0] = v206;
            v208 = Long.valueOf();
            v201[1] = v208;
            v209 = Long.valueOf();
            v201[2] = v209;
            v213 = InternalUtil.invokeSpread();
            v428 = v213.floatValue();
            if ((((int)v427) < v199.length) && (((int)v427) >= 0)) {
                SetFloatArrayRegion(v199, (int)v427, 1, v428);
                v427 = 1;
                if (((int)(NativeSupport.raw(83133, v432))) == 0) {
                    v372 = Object.lookup();
                    return null;
                    v374 = new Class[3];
                    v374[0] = MethodHandles.Lookup.class;
                    v374[1] = String.class;
                    v374[2] = MethodType.class;
                    v381 = MethodType.methodType();
                    return null;
                    v431 = v372.findStatic();
                    v389 = new Class[3];
                    v389[0] = Long.TYPE;
                    v389[1] = Long.TYPE;
                    v389[2] = Long.TYPE;
                    v399 = MethodType.methodType();
                    v401 = new Object[3];
                    v401[0] = v372;
                    v401[1] = "\u00d8";
                    v401[2] = v399;
                    v432 = InternalUtil.invokeMethodHandle();
                    v432 = InternalUtil.spreadOf();
                    v407 = NewGlobalRef(v432);
                    v432 = sub_46EF4360ED20(a1, 83133, v407);
                }
                v218 = new Object[3];
                v223 = Long.valueOf();
                v218[0] = v223;
                v225 = Long.valueOf();
                v218[1] = v225;
                v226 = Long.valueOf();
                v218[2] = v226;
                v230 = InternalUtil.invokeSpread();
                v428 = v230.floatValue();
                v193 = (int)v427;
                if ((((int)v427) < v199.length) && (((int)v427) >= 0)) {
                    v194 = env;
                    v195 = v428;
                    // goto LABEL_169;
                }
            }
            // label LABEL_243:
            // label LABEL_152:
            return null;
        }
        if (v279 >= v426) {
            // goto LABEL_175;
        }
        sub_46EF43746ED0(stack, (int)v199);
        if (v418[3] >= 0x10) {
        }
        NativeSupport.raw(stack);
    }

    // native EA: 0x46ef388b6820  ((La/SI;)La/TU;)
    // lift confidence: low
    public static TU E(SI arg0) {
            long v9;
            long v14;
            long v15;
            long v19;
            long v21;
            long v26;
            long v27;
            long v31;
            long v34;
            long v35;
            long v40;
            long v41;
            long v45;
            long v47;
            long v49;
            long v51;
            long v53;
            long v60;
            long v65;
            long v71;
            long v74;
            long v76;
            long v82;
            long v84;
            long v86;
            long v89;
            long v94;
            long v100;
            long v106;
            long v109;
            long v111;
            long v115;
            long v117;
            long v120;
            long v123;
            long v124;
            long v130;
            long v134;
            long v137;
            long v141;
            long v144;
            long v147;
            long v149;
            long v155;
            long v157;
            long v163;
            long v164;
            long v166;
            long v168;
            long v170;
            long v227;
            long v229;
            long v281;
            long v287;
            long v290;
            long v295;
            long v299;
            long v301;
            long v306;
            long v320;
            long v321;
            long v326;
            long v327;
            long v332;
            long v335;
            long v337;
            long v340;
            long v343;
            long v345;
            long v350;
            long v355;
            long v357;
            long v360;
            long v362;
            long v368;
            long v371;
            long v377;
            long v378;
            long v382;
            long v384;
            long v386;
            long v388;
            long v394;
            long v400;
            long v405;
            long v408;
            long v410;
            long v416;
            long v420;
            long v422;
            long v428;
            long v433;
            long v442;
            long v444;
            long v450;
            byte v451;
            long v458;
            long v464;
            long v467;
            long v469;
            long v473;
            long v474;
            long v475;
            long v476;

        if (((int)(NativeSupport.raw(83119, v473))) == 0) {
            v51 = Object.lookup();
            return null;
            v53 = new Class[3];
            v53[0] = MethodHandles.Lookup.class;
            v53[1] = String.class;
            v53[2] = MethodType.class;
            v60 = MethodType.methodType();
            v474 = v51.findStatic();
            return null;
            v65 = new Class[2];
            v71 = GetStaticObjectField(Long.class);
            v65[0] = v71;
            v65[1] = Long.TYPE;
            v74 = MethodType.methodType();
            v76 = new Object[3];
            v76[0] = v51;
            v76[1] = "\u00d8";
            v76[2] = v74;
            v473 = InternalUtil.invokeMethodHandle();
            v473 = InternalUtil.spreadOf();
            v82 = NewGlobalRef(v473);
            v473 = sub_46EF4360ED20(a1, 83119, v82);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(83121, v473))) == 0) {
            v84 = Object.lookup();
            return null;
            v86 = new Class[3];
            v89 = env;
            NativeSupport.raw(a1, v86, 0, MethodHandles.Lookup.class);
            v86[1] = String.class;
            v86[2] = MethodType.class;
            v94 = MethodType.methodType();
            v475 = v84.findStatic();
            return null;
            v100 = new Class[2];
            v106 = GetStaticObjectField(Long.class);
            v100[0] = v106;
            v100[1] = Long.TYPE;
            v109 = MethodType.methodType();
            v111 = new Object[3];
            v111[0] = v84;
            v111[1] = "\u00d8";
            v111[2] = v109;
            v473 = InternalUtil.invokeMethodHandle();
            v473 = InternalUtil.spreadOf();
            v115 = NewGlobalRef(v473);
            v473 = sub_46EF4360ED20(a1, 83121, v115);
        }
        v21 = new Object[2];
        v26 = Long.valueOf();
        v21[0] = v26;
        v27 = Long.valueOf();
        v21[1] = v27;
        v31 = InternalUtil.invokeSpread();
        return null;
        if (((int)(NativeSupport.raw(83123, v473))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_93;
            }
            if (lookup == 0) {
                // goto LABEL_93;
            }
            v117 = Object.lookup();
            // goto LABEL_93;
            v123 = env;
            if (Class.class == 0) {
                // goto LABEL_255;
            }
            v124 = NativeSupport.raw(a1, 3, Class.class, 0);
            v123 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_255;
            }
            NativeSupport.raw(a1, v124, 0, MethodHandles.Lookup.class);
            v123 = env;
            if (String.class == 0) {
                // goto LABEL_255;
            }
            NativeSupport.raw(a1, v124, 1, String.class);
            v123 = env;
            if (MethodType.class == 0) {
                // goto LABEL_255;
            }
            NativeSupport.raw(a1, v124, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_93;
            }
            v130 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_93;
            }
            if (F7.class == 0) {
                // goto LABEL_93;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_93;
            }
            v134 = env;
            if (self.findStatic == 0) {
                // goto LABEL_256;
            }
            v458 = NativeSupport.raw(a1, "a");
            v475 = v117.findStatic();
            // goto LABEL_93;
            v123 = env;
            if (Class.class == 0) {
                // goto LABEL_255;
            }
            v137 = NativeSupport.raw(a1, 2, Class.class, 0, v458, v130);
            if (Long.class == 0) {
                // goto LABEL_93;
            }
            v141 = env;
            if (Long.TYPE == 0) {
                // label LABEL_264:
                v49 = NativeSupport.raw(a1);
                // label LABEL_94:
                v120 = env;
                if ((NativeSupport.raw(a1, v49, Pl.class)) == 0) {
                    if ((v49 instanceof Pl) == 0) {
                        // goto LABEL_364;
                    }
                    // goto LABEL_184;
                }
                // goto LABEL_142;
                // goto LABEL_154;
            }
            v144 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v137[0] = v144;
            v137[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_93;
            }
            v147 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_93;
            }
            v123 = env;
            if (Object.class == 0) {
                // label LABEL_255:
                v49 = NativeSupport.raw(a1);
                // goto LABEL_94;
            }
            v149 = NativeSupport.raw(a1, 3, Object.class, 0, v137);
            v149[0] = v117;
            v149[1] = "\u00f2";
            v149[2] = v147;
            if (InternalUtil.class == 0) {
                // goto LABEL_93;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_93;
            }
            v473 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_93;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_93;
            }
            v473 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_93;
            }
            v155 = NewGlobalRef(v473);
            v473 = sub_46EF4360ED20(a1, 83123, v155);
        }
        v34 = env;
        v35 = NativeSupport.raw(a1, 2, Object.class, 0, v21);
        if (Long.class == 0) {
            // goto LABEL_138;
        }
        if (Long.class == 0) {
            // goto LABEL_138;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_138;
        }
        v40 = Long.valueOf();
        v35[0] = v40;
        if (NativeSupport.hasException()) {
            // goto LABEL_93;
        }
        v41 = Long.valueOf();
        v35[1] = v41;
        if (NativeSupport.hasException()) {
            // goto LABEL_93;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_138;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_138;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_138;
        }
        v45 = InternalUtil.invokeSpread();
        v47 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_37:
            v49 = NativeSupport.raw(a1);
            // goto LABEL_94;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_93;
        }
        if (((int)(NativeSupport.raw(83125, v473))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_93;
            }
            if (lookup == 0) {
                // goto LABEL_93;
            }
            v474 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_93;
            }
            if (CallSite.class == 0) {
                // goto LABEL_93;
            }
            v123 = env;
            if (Class.class == 0) {
                // goto LABEL_255;
            }
            v281 = NativeSupport.raw(a1, 3, Class.class, 0);
            v123 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_255;
            }
            NativeSupport.raw(a1, v281, 0, MethodHandles.Lookup.class);
            v123 = env;
            if (String.class == 0) {
                // goto LABEL_255;
            }
            NativeSupport.raw(a1, v281, 1, String.class);
            v123 = env;
            if (MethodType.class == 0) {
                // goto LABEL_255;
            }
            NativeSupport.raw(a1, v281, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_93;
            }
            v287 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_93;
            }
            if (F7.class == 0) {
                // goto LABEL_93;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_93;
            }
            v134 = env;
            v464 = NativeSupport.raw(a1, "a");
            v476 = v474.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_93;
            }
            if (z1.class == 0) {
                // goto LABEL_93;
            }
            v123 = env;
            v290 = NativeSupport.raw(a1, 3, Class.class, 0, v464, v287);
            v123 = env;
            NativeSupport.raw(a1, v290, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_93;
            }
            v141 = env;
            v295 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v290[1] = v295;
            v290[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_93;
            }
            v299 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_93;
            }
            v123 = env;
            v301 = NativeSupport.raw(a1, 3, Object.class, 0, v290);
            v301[0] = v474;
            v301[1] = "\u00fb";
            v301[2] = v299;
            if (InternalUtil.class == 0) {
                // goto LABEL_93;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_93;
            }
            v473 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_93;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_93;
            }
            v473 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_93;
            }
            v306 = NewGlobalRef(v473);
            v473 = sub_46EF4360ED20(a1, 83125, v306);
            // goto LABEL_124;
            // goto LABEL_255;
            // goto LABEL_264;
            // goto LABEL_255;
            // label LABEL_256:
            v49 = NativeSupport.raw(a1);
            // goto LABEL_94;
        }
        // label LABEL_124:
        v34 = env;
        if (Object.class == 0) {
            // goto LABEL_139;
        }
        v157 = NativeSupport.raw(a1, 3, Object.class, 0, v35);
        v157[0] = v45;
        if (Long.class == 0) {
            // goto LABEL_138;
        }
        if (Long.class == 0) {
            // goto LABEL_138;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_138;
        }
        v163 = Long.valueOf();
        v157[1] = v163;
        if ((NativeSupport.hasException()) || (v164 = Long.valueOf(), v157[2] = v164, NativeSupport.hasException())) {
            // label LABEL_93:
            v49 = NativeSupport.exceptionOccurred();
            // goto LABEL_94;
        }
        // label LABEL_138:
        v170 = NativeSupport.exceptionOccurred();
        // goto LABEL_140;
        v168 = v166.method();
        v47 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_37;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_93;
        }
        if (v19 != 0) {
            if (v168 == 0) {
                return null;
            }
        }
        if (((int)(NativeSupport.raw(83132, v473))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_331;
            }
            if (lookup == 0) {
                // goto LABEL_331;
            }
            v386 = Object.lookup();
            // goto LABEL_331;
            v320 = env;
            if (Class.class == 0) {
                // goto LABEL_356;
            }
            v388 = NativeSupport.raw(a1, 3, Class.class, 0);
            v320 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_356;
            }
            NativeSupport.raw(a1, v388, 0, MethodHandles.Lookup.class);
            v320 = env;
            if (String.class == 0) {
                // goto LABEL_356;
            }
            NativeSupport.raw(a1, v388, 1, String.class);
            v320 = env;
            if (MethodType.class == 0) {
                // goto LABEL_356;
            }
            NativeSupport.raw(a1, v388, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_331;
            }
            v394 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_331;
            }
            if (F7.class == 0) {
                // goto LABEL_331;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_331;
            }
            v345 = env;
            if (self.findStatic == 0) {
                // goto LABEL_394;
            }
            v469 = NativeSupport.raw(a1, "a");
            v474 = v386.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_331;
            }
            if (mx.class == 0) {
                // goto LABEL_331;
            }
            v320 = env;
            if (Class.class == 0) {
                // goto LABEL_356;
            }
            v400 = NativeSupport.raw(a1, 2, Class.class, 0, v469, v394);
            if (Long.class == 0) {
                // goto LABEL_331;
            }
            v355 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_396;
            }
            v405 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v400[0] = v405;
            v400[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_331;
            }
            v408 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_331;
            }
            v320 = env;
            if (Object.class == 0) {
                // goto LABEL_356;
            }
            v410 = NativeSupport.raw(a1, 3, Object.class, 0, v400);
            v410[0] = v386;
            v410[1] = "\u00f2";
            v410[2] = v408;
            if (InternalUtil.class == 0) {
                // goto LABEL_331;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_331;
            }
            v473 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_331;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_331;
            }
            v473 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_331;
            }
            v416 = NewGlobalRef(v473);
            v473 = sub_46EF4360ED20(a1, 83132, v416);
        }
        v320 = env;
        if (Object.class == 0) {
            // goto LABEL_356;
        }
        v321 = NativeSupport.raw(a1, 2, Object.class, 0, v157);
        if (Long.class == 0) {
            // goto LABEL_331;
        }
        if (Long.class == 0) {
            // goto LABEL_331;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_331;
        }
        v326 = Long.valueOf();
        v321[0] = v326;
        if (NativeSupport.hasException()) {
            // goto LABEL_331;
        }
        v327 = Long.valueOf();
        v321[1] = v327;
        if (NativeSupport.hasException()) {
            // goto LABEL_331;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_331;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_331;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_331;
        }
        v474 = InternalUtil.invokeSpread();
        v332 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_327:
            v384 = NativeSupport.raw(a1);
            // goto LABEL_357;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_331;
        }
        if (((int)(NativeSupport.raw(83134, v473))) != 0) {
            // goto LABEL_317;
        }
        if (Object.class == 0) {
            // goto LABEL_331;
        }
        if (lookup == 0) {
            // goto LABEL_331;
        }
        v335 = Object.lookup();
        // goto LABEL_331;
        v320 = env;
        if (Class.class == 0) {
            // goto LABEL_356;
        }
        v337 = NativeSupport.raw(a1, 3, Class.class, 0);
        v320 = env;
        // label LABEL_356:
        v384 = NativeSupport.raw(a1);
        // goto LABEL_357;
        NativeSupport.raw(a1, v337, 2, v340);
        if (methodType == 0) {
            // goto LABEL_331;
        }
        v343 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_331;
        }
        // goto LABEL_331;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_331;
        }
        v345 = env;
        if (self.findStatic == 0) {
            // label LABEL_394:
            v384 = NativeSupport.raw(a1);
            // goto LABEL_357;
        }
        v467 = NativeSupport.raw(a1, "a");
        v475 = v335.findStatic();
        // goto LABEL_331;
        v320 = env;
        if (Class.class == 0) {
            // goto LABEL_356;
        }
        v350 = NativeSupport.raw(a1, 3, Class.class, 0, v467, v343);
        v320 = env;
        if (Object.class == 0) {
            // goto LABEL_356;
        }
        NativeSupport.raw(a1, v350, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_331:
            v384 = NativeSupport.exceptionOccurred();
            // goto LABEL_357;
        }
        v355 = env;
        if (Long.TYPE == 0) {
            // label LABEL_396:
            v384 = NativeSupport.raw(a1);
            // label LABEL_357:
            v227 = env;
            if ((NativeSupport.raw(a1, v384, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(83137, v473))) == 0) {
                    v420 = Object.lookup();
                    return null;
                    v422 = new Class[3];
                    v422[0] = MethodHandles.Lookup.class;
                    v422[1] = String.class;
                    v422[2] = MethodType.class;
                    v428 = MethodType.methodType();
                    return null;
                    v474 = v420.findStatic();
                    return null;
                    v433 = new Class[3];
                    v433[0] = Object.class;
                    v433[1] = Long.TYPE;
                    v433[2] = Long.TYPE;
                    v442 = MethodType.methodType();
                    v444 = new Object[3];
                    v444[0] = v420;
                    v444[1] = "\u00d8";
                    v444[2] = v442;
                    v473 = InternalUtil.invokeMethodHandle();
                    v473 = InternalUtil.spreadOf();
                    v450 = NewGlobalRef(v473);
                    v473 = sub_46EF4360ED20(a1, 83137, v450);
                }
                v229 = new Object[3];
                v229[0] = v384;
                // goto LABEL_187;
            }
            // goto LABEL_364;
            // goto LABEL_363;
        }
        v357 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v350[1] = v357;
        v350[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_331;
        }
        v360 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_331;
        }
        v320 = env;
        if (Object.class == 0) {
            // goto LABEL_356;
        }
        v362 = NativeSupport.raw(a1, 3, Object.class, 0, v350);
        v362[0] = v335;
        v362[1] = "\u00fb";
        v362[2] = v360;
        if (InternalUtil.class == 0) {
            // goto LABEL_331;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_331;
        }
        v473 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_331;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_331;
        }
        v473 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_331;
        }
        v368 = NewGlobalRef(v473);
        v473 = sub_46EF4360ED20(a1, 83134, v368);
        // label LABEL_317:
        v320 = env;
        if (Object.class == 0) {
            // goto LABEL_356;
        }
        v371 = NativeSupport.raw(a1, 3, Object.class, 0, v321);
        v371[0] = v474;
        if (Long.class == 0) {
            // goto LABEL_331;
        }
        if (Long.class == 0) {
            // goto LABEL_331;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_331;
        }
        v377 = Long.valueOf();
        v371[1] = v377;
        if (NativeSupport.hasException()) {
            // goto LABEL_331;
        }
        v378 = Long.valueOf();
        v371[2] = v378;
        if (NativeSupport.hasException()) {
            // goto LABEL_331;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_331;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_331;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_331;
        }
        v382 = InternalUtil.invokeSpread();
        v332 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_327;
        }
        v451 = NativeSupport.raw(a1);
        v355 = env;
        if (v451 != 0) {
            // goto LABEL_396;
        }
        if ((NativeSupport.raw(a1, v168, v382)) != 0) {
            v31.y();
        }
    }

    // native EA: 0x46ef388bb7c0  ((La/mz;)D)
    // lift confidence: medium
    public static double T(mz arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v24;
            long v30;
            long v31;
            long v35;
            long v43;
            long v46;
            long v54;
            long v61;
            long v64;
            long v73;
            long v75;
            long v81;
            long v83;
            long v85;
            long v88;
            long v93;
            long v102;
            long v105;
            long v113;
            long v115;
            long v119;
            long v124;
            double v129;
            double v130;

        v9 = F7.a ^ 0x77E9EFF1E590;
        v130 = 1.7726344904508698e-61;
        if (((int)(NativeSupport.raw(83135, v124))) == 0) {
            v43 = Object.lookup();
            v46 = new Class[3];
            v46[0] = MethodHandles.Lookup.class;
            v46[1] = String.class;
            v46[2] = MethodType.class;
            v54 = MethodType.methodType();
            v43.findStatic();
            v61 = new Class[3];
            v64 = env;
            NativeSupport.raw(a1, v61, 0, Object.class);
            v61[1] = Long.TYPE;
            v61[2] = Long.TYPE;
            v73 = MethodType.methodType();
            v75 = new Object[3];
            v75[0] = v43;
            v75[1] = "\u00fb";
            v75[2] = v73;
            v124 = InternalUtil.invokeMethodHandle();
            v124 = InternalUtil.spreadOf();
            v81 = NewGlobalRef(v124);
            v124 = sub_46EF4360ED20(a1, 83135, v81);
        }
        v11 = new Object[3];
        v11[0] = arg0;
        v16 = Long.valueOf();
        v11[1] = v16;
        v17 = Long.valueOf();
        v11[2] = v17;
        v21 = InternalUtil.invokeSpread();
        v129 = v21.doubleValue();
        if (((int)(NativeSupport.raw(83136, v124))) == 0) {
            v83 = Object.lookup();
            return 0.0;
            v85 = new Class[3];
            v88 = env;
            NativeSupport.raw(a1, v85, 0, MethodHandles.Lookup.class);
            v85[1] = String.class;
            v85[2] = MethodType.class;
            v93 = MethodType.methodType();
            v83.findStatic();
            v102 = new Class[3];
            v105 = env;
            NativeSupport.raw(a1, v102, 0, Object.class);
            v102[1] = Long.TYPE;
            v102[2] = Long.TYPE;
            v113 = MethodType.methodType();
            v115 = new Object[3];
            v115[0] = v83;
            v115[1] = "\u00fb";
            v115[2] = v113;
            v124 = InternalUtil.invokeMethodHandle();
            v124 = InternalUtil.spreadOf();
            v119 = NewGlobalRef(v124);
            v124 = sub_46EF4360ED20(a1, 83136, v119);
        }
        v24 = new Object[3];
        v24[0] = arg0;
        v30 = Long.valueOf();
        v24[1] = v30;
        v31 = Long.valueOf();
        v24[2] = v31;
        v35 = InternalUtil.invokeSpread();
        v130 = v35.doubleValue();
        v129 = Math.atan2(v129);
        v129 = Math.toDegrees(v129);
    }

    // native EA: 0x46ef388bcbe0  ((Ljava/lang/Object;La/mz;)V)
    // lift confidence: high
    public static void C(Object arg0, mz arg1) {
            long v9;

        v9 = F7.q(arg1);
        F7.A(arg0, v9);
    }

    // native EA: 0x46ef388bcd00  ((Ljava/lang/Object;La/TU;)V)
    // lift confidence: low
    public static void A(Object arg0, TU arg1) {
        // assembly fallback; JNI calls observed: CallStaticLongMethodA x1, ExceptionCheck x188, ExceptionClear x6, ExceptionOccurred x14, GetArrayLength x2, GetStaticLongField x2, GetStaticObjectField x48, IsInstanceOf x4, NewFloatArray x1, NewGlobalRef x18, NewObjectArray x72, NewStringUTF x36, SetFloatArrayRegion x2, SetObjectArrayElement x220, Throw x3, ThrowNew x2
        return;
    }

    // native EA: 0x46ef388c71e0  ((La/mz;)La/TU;)
    // lift confidence: low
    public static TU q(mz arg0) {
            long v8;
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v24;
            long v29;
            long v30;
            long v34;
            long v36;
            long v41;
            long v42;
            long v44;
            long v46;
            long v53;
            long v58;
            long v64;
            long v67;
            long v69;
            long v75;
            long v77;
            long v79;
            long v86;
            long v91;
            long v94;
            long v102;
            long v104;
            long v108;
            long v110;
            long v112;
            long v119;
            long v127;
            long v130;
            long v139;
            long v141;
            long v145;
            long v149;
            long v152;
            long v157;
            long v158;
            long v162;
            long v164;
            long v169;
            long v170;
            long v174;
            long v176;
            long v178;
            long v184;
            long v192;
            long v201;
            long v203;
            long v207;
            long v209;
            long v214;
            long v215;
            long v218;
            long v221;
            long v223;
            long v230;
            long v235;
            long v243;
            long v245;
            long v249;
            long v251;
            long v256;
            long v257;
            long v260;
            long v262;
            long v264;
            long v271;
            long v276;
            long v285;
            long v287;
            long v291;
            long v293;
            long v298;
            long v299;
            long v302;
            long v304;
            long v306;
            long v313;
            long v318;
            long v326;
            long v328;
            long v332;
            long v334;
            long v339;
            long v340;
            long v343;
            long v345;
            long v347;
            long v354;
            long v359;
            long v368;
            long v370;
            long v374;
            long v376;
            long v381;
            long v382;
            long v385;
            long v387;
            long v389;
            long v396;
            long v401;
            long v410;
            long v412;
            long v416;
            long v418;
            long v423;
            long v424;
            long v427;
            long v429;
            long v431;
            long v438;
            long v446;
            long v456;
            long v458;
            long v462;
            long v464;
            long v469;
            long v470;
            long v473;
            long v476;
            long v478;
            long v485;
            long v490;
            long v498;
            long v500;
            long v504;
            long v506;
            long v511;
            long v512;
            long v515;
            long v517;
            long v519;
            long v526;
            long v531;
            long v540;
            long v542;
            long v546;
            long v548;
            long v553;
            long v554;
            long v557;
            long v559;
            long v561;
            long v568;
            long v576;
            long v585;
            long v587;
            long v591;
            long v593;
            long v598;
            long v599;
            long v603;
            long v612;
            long v614;
            long v621;
            long v633;
            long v635;
            long v639;
            long v641;
            long v643;
            long v649;
            long v654;
            long v663;
            long v665;
            long v669;
            long v700;
            long v701;
            long v702;
            long v703;
            long v704;
            double v706;
            double v707;
            double v708;

        v8 = F7.a ^ 0x662D3F8D23C4;
        v10 = new mz();
        if (v10 != 0) {
            v706 = -5.224025819225767e255;
            if (((int)(NativeSupport.raw(83139, v700))) == 0) {
                v44 = Object.lookup();
                return null;
                v46 = new Class[3];
                v46[0] = MethodHandles.Lookup.class;
                v46[1] = String.class;
                v46[2] = MethodType.class;
                v53 = MethodType.methodType();
                return null;
                v703 = v44.findStatic();
                return null;
                v58 = new Class[2];
                v64 = GetStaticObjectField(Long.class);
                v58[0] = v64;
                v58[1] = Long.TYPE;
                v67 = MethodType.methodType();
                v69 = new Object[3];
                v69[0] = v44;
                v69[1] = "\u00f2";
                v69[2] = v67;
                v700 = InternalUtil.invokeMethodHandle();
                v700 = InternalUtil.spreadOf();
                v75 = NewGlobalRef(v700);
                v700 = sub_46EF4360ED20(a1, 83139, v75);
            }
            v12 = new Object[2];
            v17 = Long.valueOf();
            v12[0] = v17;
            v18 = Long.valueOf();
            v12[1] = v18;
            v22 = InternalUtil.invokeSpread();
            v707 = -4.574224462025728e255;
            if (((int)(NativeSupport.raw(83140, v700))) == 0) {
                v77 = Object.lookup();
                return null;
                v79 = new Class[3];
                v79[0] = MethodHandles.Lookup.class;
                v79[1] = String.class;
                v79[2] = MethodType.class;
                v86 = MethodType.methodType();
                return null;
                v77.findStatic();
                return null;
                v91 = new Class[3];
                v94 = env;
                NativeSupport.raw(a1, v91, 0, Object.class);
                v91[1] = Long.TYPE;
                v91[2] = Long.TYPE;
                v102 = MethodType.methodType();
                v104 = new Object[3];
                v104[0] = v77;
                v104[1] = "\u00fb";
                v104[2] = v102;
                v700 = InternalUtil.invokeMethodHandle();
                v700 = InternalUtil.spreadOf();
                v108 = NewGlobalRef(v700);
                v700 = sub_46EF4360ED20(a1, 83140, v108);
            }
            v24 = new Object[3];
            v24[0] = COERCE_DOUBLE(v22);
            v29 = Long.valueOf();
            v24[1] = v29;
            v30 = Long.valueOf();
            v24[2] = v30;
            v34 = InternalUtil.invokeSpread();
            v707 = -4.465695291050408e255;
            if (((int)(NativeSupport.raw(83142, v700))) == 0) {
                v110 = Object.lookup();
                return null;
                v112 = new Class[3];
                v112[0] = MethodHandles.Lookup.class;
                v112[1] = String.class;
                v112[2] = MethodType.class;
                v119 = MethodType.methodType();
                return null;
                v110.findStatic();
                v127 = new Class[3];
                v130 = env;
                NativeSupport.raw(a1, v127, 0, Object.class);
                v127[1] = Long.TYPE;
                v127[2] = Long.TYPE;
                v139 = MethodType.methodType();
                v141 = new Object[3];
                v141[0] = v110;
                v141[1] = "\u00fb";
                v141[2] = v139;
                v700 = InternalUtil.invokeMethodHandle();
                v700 = InternalUtil.spreadOf();
                v145 = NewGlobalRef(v700);
                v700 = sub_46EF4360ED20(a1, 83142, v145);
            }
            v36 = new Object[3];
            v36[0] = COERCE_DOUBLE(v34);
            v41 = Long.valueOf();
            v36[1] = v41;
            v42 = Long.valueOf();
            v36[2] = v42;
            v149 = InternalUtil.invokeSpread();
            v706 = v149.doubleValue();
            v707 = -5.224025819225767e255;
            if (((int)(NativeSupport.raw(83144, v700))) == 0) {
                v612 = Object.lookup();
                return null;
                v614 = new Class[3];
                v614[0] = MethodHandles.Lookup.class;
                v614[1] = String.class;
                v614[2] = MethodType.class;
                v621 = MethodType.methodType();
                return null;
                v612.findStatic();
                return null;
                v701 = new Class[2];
                v701[0] = Long.TYPE;
                v701[1] = Long.TYPE;
                v633 = MethodType.methodType();
                v635 = new Object[3];
                v635[0] = v612;
                v635[1] = "\u00f2";
                v635[2] = v633;
                v700 = InternalUtil.invokeMethodHandle();
                v700 = InternalUtil.spreadOf();
                v639 = NewGlobalRef(v700);
                v700 = sub_46EF4360ED20(a1, 83144, v639);
            }
            v152 = new Object[2];
            v157 = Long.valueOf();
            v152[0] = v157;
            v158 = Long.valueOf();
            v152[1] = v158;
            v162 = COERCE_DOUBLE(InternalUtil.invokeSpread());
            v708 = -4.574224462025728e255;
            if (((int)(NativeSupport.raw(83146, v700))) == 0) {
                v641 = Object.lookup();
                return null;
                v643 = new Class[3];
                v643[0] = MethodHandles.Lookup.class;
                v643[1] = String.class;
                v643[2] = MethodType.class;
                v649 = MethodType.methodType();
                return null;
                v701 = v641.findStatic();
                return null;
                v654 = new Class[3];
                v654[0] = Object.class;
                v654[1] = Long.TYPE;
                v654[2] = Long.TYPE;
                v663 = MethodType.methodType();
                v665 = new Object[3];
                v665[0] = v641;
                v665[1] = "\u00fb";
                v665[2] = v663;
                v700 = InternalUtil.invokeMethodHandle();
                v700 = InternalUtil.spreadOf();
                v669 = NewGlobalRef(v700);
                v700 = sub_46EF4360ED20(a1, 83146, v669);
            }
            v164 = new Object[3];
            v164[0] = COERCE_DOUBLE(v162);
            v169 = Long.valueOf();
            v164[1] = v169;
            v170 = Long.valueOf();
            v164[2] = v170;
            v174 = COERCE_DOUBLE(InternalUtil.invokeSpread());
            v708 = -1.2466715235088623e256;
            if (((int)(NativeSupport.raw(83148, v700))) == 0) {
                v176 = Object.lookup();
                return null;
                v178 = new Class[3];
                v178[0] = MethodHandles.Lookup.class;
                v178[1] = String.class;
                v178[2] = MethodType.class;
                v184 = MethodType.methodType();
                return null;
                v701 = v176.findStatic();
                v192 = new Class[3];
                v192[0] = Object.class;
                v192[1] = Long.TYPE;
                v192[2] = Long.TYPE;
                v201 = MethodType.methodType();
                v203 = new Object[3];
                v203[0] = v176;
                v203[1] = "\u00fb";
                v203[2] = v201;
                v700 = InternalUtil.invokeMethodHandle();
                v700 = InternalUtil.spreadOf();
                v207 = NewGlobalRef(v700);
                v700 = sub_46EF4360ED20(a1, 83148, v207);
            }
            v209 = new Object[3];
            v209[0] = COERCE_DOUBLE(v174);
            v214 = Long.valueOf();
            v209[1] = v214;
            v215 = Long.valueOf();
            v209[2] = v215;
            v218 = InternalUtil.invokeSpread();
            v707 = v218.doubleValue();
            v708 = -5.224025819225767e255;
            if (((int)(NativeSupport.raw(83151, v700))) == 0) {
                v221 = Object.lookup();
                return null;
                v223 = new Class[3];
                v223[0] = MethodHandles.Lookup.class;
                v223[1] = String.class;
                v223[2] = MethodType.class;
                v230 = MethodType.methodType();
                return null;
                v702 = v221.findStatic();
                return null;
                v235 = new Class[2];
                v235[0] = Long.TYPE;
                v235[1] = Long.TYPE;
                v243 = MethodType.methodType();
                v245 = new Object[3];
                v245[0] = v221;
                v245[1] = "\u00f2";
                v245[2] = v243;
                v700 = InternalUtil.invokeMethodHandle();
                v700 = InternalUtil.spreadOf();
                v249 = NewGlobalRef(v700);
                v700 = sub_46EF4360ED20(a1, 83151, v249);
            }
            v251 = new Object[2];
            v256 = Long.valueOf();
            v251[0] = v256;
            v257 = Long.valueOf();
            v251[1] = v257;
            v260 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(83152, v700))) == 0) {
                v262 = Object.lookup();
                return null;
                v264 = new Class[3];
                v264[0] = MethodHandles.Lookup.class;
                v264[1] = String.class;
                v264[2] = MethodType.class;
                v271 = MethodType.methodType();
                return null;
                v702 = v262.findStatic();
                return null;
                v276 = new Class[3];
                v276[0] = Object.class;
                v276[1] = Long.TYPE;
                v276[2] = Long.TYPE;
                v285 = MethodType.methodType();
                v287 = new Object[3];
                v287[0] = v262;
                v287[1] = "\u00fb";
                v287[2] = v285;
                v700 = InternalUtil.invokeMethodHandle();
                v700 = InternalUtil.spreadOf();
                v291 = NewGlobalRef(v700);
                v700 = sub_46EF4360ED20(a1, 83152, v291);
            }
            v293 = new Object[3];
            v293[0] = COERCE_DOUBLE(v260);
            v298 = Long.valueOf();
            v293[1] = v298;
            v299 = Long.valueOf();
            v293[2] = v299;
            v302 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(83154, v700))) == 0) {
                v304 = Object.lookup();
                return null;
                v306 = new Class[3];
                v306[0] = MethodHandles.Lookup.class;
                v306[1] = String.class;
                v306[2] = MethodType.class;
                v313 = MethodType.methodType();
                return null;
                v702 = v304.findStatic();
                return null;
                v318 = new Class[2];
                v318[0] = Long.TYPE;
                v318[1] = Long.TYPE;
                v326 = MethodType.methodType();
                v328 = new Object[3];
                v328[0] = v304;
                v328[1] = "\u00f2";
                v328[2] = v326;
                v700 = InternalUtil.invokeMethodHandle();
                v700 = InternalUtil.spreadOf();
                v332 = NewGlobalRef(v700);
                v700 = sub_46EF4360ED20(a1, 83154, v332);
            }
            v334 = new Object[2];
            v339 = Long.valueOf();
            v334[0] = v339;
            v340 = Long.valueOf();
            v334[1] = v340;
            v343 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(83156, v700))) == 0) {
                v345 = Object.lookup();
                return null;
                v347 = new Class[3];
                v347[0] = MethodHandles.Lookup.class;
                v347[1] = String.class;
                v347[2] = MethodType.class;
                v354 = MethodType.methodType();
                return null;
                v702 = v345.findStatic();
                return null;
                v359 = new Class[3];
                v359[0] = Object.class;
                v359[1] = Long.TYPE;
                v359[2] = Long.TYPE;
                v368 = MethodType.methodType();
                v370 = new Object[3];
                v370[0] = v345;
                v370[1] = "\u00fb";
                v370[2] = v368;
                v700 = InternalUtil.invokeMethodHandle();
                v700 = InternalUtil.spreadOf();
                v374 = NewGlobalRef(v700);
                v700 = sub_46EF4360ED20(a1, 83156, v374);
            }
            v376 = new Object[3];
            v376[0] = v343;
            v381 = Long.valueOf();
            v376[1] = v381;
            v382 = Long.valueOf();
            v376[2] = v382;
            v385 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(83158, v700))) == 0) {
                v387 = Object.lookup();
                return null;
                v389 = new Class[3];
                v389[0] = MethodHandles.Lookup.class;
                v389[1] = String.class;
                v389[2] = MethodType.class;
                v396 = MethodType.methodType();
                return null;
                v702 = v387.findStatic();
                return null;
                v401 = new Class[3];
                v401[0] = Object.class;
                v401[1] = Long.TYPE;
                v401[2] = Long.TYPE;
                v410 = MethodType.methodType();
                v412 = new Object[3];
                v412[0] = v387;
                v412[1] = "\u00fb";
                v412[2] = v410;
                v700 = InternalUtil.invokeMethodHandle();
                v700 = InternalUtil.spreadOf();
                v416 = NewGlobalRef(v700);
                v700 = sub_46EF4360ED20(a1, 83158, v416);
            }
            v418 = new Object[3];
            v418[0] = v385;
            v423 = Long.valueOf();
            v418[1] = v423;
            v424 = Long.valueOf();
            v418[2] = v424;
            v427 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(83160, v700))) == 0) {
                v429 = Object.lookup();
                return null;
                v431 = new Class[3];
                v431[0] = MethodHandles.Lookup.class;
                v431[1] = String.class;
                v431[2] = MethodType.class;
                v438 = MethodType.methodType();
                return null;
                v702 = v429.findStatic();
                v446 = new Class[4];
                v446[0] = Object.class;
                v446[1] = Object.class;
                v446[2] = Long.TYPE;
                v446[3] = Long.TYPE;
                v456 = MethodType.methodType();
                v458 = new Object[3];
                v458[0] = v429;
                v458[1] = "\u00fb";
                v458[2] = v456;
                v700 = InternalUtil.invokeMethodHandle();
                v700 = InternalUtil.spreadOf();
                v462 = NewGlobalRef(v700);
                v700 = sub_46EF4360ED20(a1, 83160, v462);
            }
            v464 = new Object[4];
            v464[0] = COERCE_DOUBLE(v302);
            v464[1] = v427;
            v469 = Long.valueOf();
            v464[2] = v469;
            v470 = Long.valueOf();
            v464[3] = v470;
            v473 = InternalUtil.invokeSpread();
            v708 = v473.floatValue();
            v707 = v708 + v707;
            v708 = -5.224025819225767e255;
            if (((int)(NativeSupport.raw(83163, v700))) == 0) {
                v476 = Object.lookup();
                return null;
                v478 = new Class[3];
                v478[0] = MethodHandles.Lookup.class;
                v478[1] = String.class;
                v478[2] = MethodType.class;
                v485 = MethodType.methodType();
                return null;
                v702 = v476.findStatic();
                return null;
                v490 = new Class[2];
                v490[0] = Long.TYPE;
                v490[1] = Long.TYPE;
                v498 = MethodType.methodType();
                v500 = new Object[3];
                v500[0] = v476;
                v500[1] = "\u00f2";
                v500[2] = v498;
                v700 = InternalUtil.invokeMethodHandle();
                v700 = InternalUtil.spreadOf();
                v504 = NewGlobalRef(v700);
                v700 = sub_46EF4360ED20(a1, 83163, v504);
            }
            v506 = new Object[2];
            v511 = Long.valueOf();
            v506[0] = v511;
            v512 = Long.valueOf();
            v506[1] = v512;
            v515 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(83164, v700))) == 0) {
                v517 = Object.lookup();
                return null;
                v519 = new Class[3];
                v519[0] = MethodHandles.Lookup.class;
                v519[1] = String.class;
                v519[2] = MethodType.class;
                v526 = MethodType.methodType();
                return null;
                v702 = v517.findStatic();
                return null;
                v531 = new Class[3];
                v531[0] = Object.class;
                v531[1] = Long.TYPE;
                v531[2] = Long.TYPE;
                v540 = MethodType.methodType();
                v542 = new Object[3];
                v542[0] = v517;
                v542[1] = "\u00fb";
                v542[2] = v540;
                v700 = InternalUtil.invokeMethodHandle();
                v700 = InternalUtil.spreadOf();
                v546 = NewGlobalRef(v700);
                v700 = sub_46EF4360ED20(a1, 83164, v546);
            }
            v548 = new Object[3];
            v548[0] = COERCE_DOUBLE(v515);
            v553 = Long.valueOf();
            v548[1] = v553;
            v554 = Long.valueOf();
            v548[2] = v554;
            v557 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(83166, v700))) == 0) {
                v559 = Object.lookup();
                return null;
                v561 = new Class[3];
                v561[0] = MethodHandles.Lookup.class;
                v561[1] = String.class;
                v561[2] = MethodType.class;
                v568 = MethodType.methodType();
                return null;
                v703 = v559.findStatic();
                v576 = new Class[3];
                v576[0] = Object.class;
                v576[1] = Long.TYPE;
                v576[2] = Long.TYPE;
                v585 = MethodType.methodType();
                v587 = new Object[3];
                v587[0] = v559;
                v587[1] = "\u00fb";
                v587[2] = v585;
                v700 = InternalUtil.invokeMethodHandle();
                v700 = InternalUtil.spreadOf();
                v591 = NewGlobalRef(v700);
                v700 = sub_46EF4360ED20(a1, 83166, v591);
            }
            v593 = new Object[3];
            v593[0] = COERCE_DOUBLE(v557);
            v598 = Long.valueOf();
            v593[1] = v598;
            v599 = Long.valueOf();
            v593[2] = v599;
            v603 = InternalUtil.invokeSpread();
            v708 = v603.doubleValue();
            if (v10 != 0) {
                super.<init>(v706);
                v704 = F7.Z(v10);
        }
        }
    }

    // native EA: 0x46ef388cf4b0  ((La/mz;La/mz;)La/TU;)
    // lift confidence: low
    public static TU Z(mz arg0, mz arg1) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v24;
            long v29;
            long v30;
            long v34;
            long v37;
            long v42;
            long v43;
            long v47;
            double v49;
            long v51;
            long v56;
            long v57;
            long v59;
            long v61;
            long v68;
            long v73;
            long v79;
            long v82;
            long v84;
            long v90;
            long v92;
            long v94;
            long v97;
            long v102;
            long v111;
            long v114;
            long v123;
            long v125;
            long v129;
            long v131;
            long v133;
            long v139;
            long v147;
            long v150;
            long v159;
            long v161;
            long v165;
            long v167;
            long v169;
            long v172;
            long v177;
            long v186;
            long v189;
            long v198;
            long v200;
            long v204;
            long v208;
            long v211;
            long v216;
            long v217;
            long v220;
            double v222;
            long v224;
            long v226;
            long v233;
            long v241;
            long v250;
            long v252;
            long v256;
            long v258;
            long v263;
            long v264;
            long v268;
            long v271;
            long v273;
            long v280;
            long v288;
            long v297;
            long v299;
            long v303;
            long v305;
            long v310;
            long v311;
            long v315;
            double v317;
            long v330;
            long v332;
            long v334;
            long v335;
            long v342;
            long v344;
            long v348;
            long v352;
            long v354;
            long v360;
            long v363;
            long v365;
            long v371;
            long v373;
            long v379;
            long v380;
            long v386;
            long v387;
            long v391;
            long v392;
            long v395;
            long v397;
            long v399;
            long v405;
            long v413;
            long v422;
            long v424;
            long v428;
            long v430;
            long v432;
            long v433;
            long v440;
            long v442;
            long v448;
            long v450;
            long v455;
            long v458;
            long v460;
            long v466;
            long v468;
            long v474;
            long v475;
            long v477;
            long v480;
            long v482;
            long v483;
            long v486;
            long v490;
            long v492;
            long v498;
            long v499;
            long v504;
            long v506;
            long v509;
            long v511;
            long v517;
            long v518;
            byte v526;
            long v527;
            long v531;
            long v533;
            long v540;
            long v545;
            long v554;
            long v556;
            long v562;
            long v564;
            long v569;
            long v570;
            long v574;
            long v575;
            long v577;
            long v579;
            long v580;
            long v586;
            long v587;
            long v591;
            long v593;
            long v595;
            long v602;
            long v610;
            long v622;
            long v624;
            long v630;
            long v632;
            long v636;
            long v641;
            long v642;
            long v647;
            long v650;
            long v657;
            long v659;
            long v669;
            double v670;
            double v671;
            double v672;
            long v675;
            long v676;

        v670 = COERCE_DOUBLE(F7.a);
        v10 = v670 ^ 0x33F536C2FB94;
        v670 = 2.4869520581449157e-90;
        if (((int)(NativeSupport.raw(83171, v669))) == 0) {
            v59 = Object.lookup();
            return null;
            v61 = new Class[3];
            v61[0] = MethodHandles.Lookup.class;
            v61[1] = String.class;
            v61[2] = MethodType.class;
            v68 = MethodType.methodType();
            v675 = v59.findStatic();
            return null;
            v73 = new Class[2];
            v79 = GetStaticObjectField(Long.class);
            v73[0] = v79;
            v73[1] = Long.TYPE;
            v82 = MethodType.methodType();
            v84 = new Object[3];
            v84[0] = v59;
            v84[1] = "\u00d8";
            v84[2] = v82;
            v669 = InternalUtil.invokeMethodHandle();
            v669 = InternalUtil.spreadOf();
            v90 = NewGlobalRef(v669);
            v669 = sub_46EF4360ED20(a1, 83171, v90);
            v10 = v10;
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        v672 = 2.6591114199234228e-90;
        if (((int)(NativeSupport.raw(83172, v669))) == 0) {
            v92 = Object.lookup();
            return null;
            v94 = new Class[3];
            v97 = env;
            NativeSupport.raw(a1, v94, 0, MethodHandles.Lookup.class);
            v94[1] = String.class;
            v94[2] = MethodType.class;
            v102 = MethodType.methodType();
            v92.findStatic();
            v111 = new Class[3];
            v114 = env;
            NativeSupport.raw(a1, v111, 0, Object.class);
            v111[1] = Long.TYPE;
            v111[2] = Long.TYPE;
            v123 = MethodType.methodType();
            v125 = new Object[3];
            v125[0] = v92;
            v125[1] = "\u00c2";
            v125[2] = v123;
            v669 = InternalUtil.invokeMethodHandle();
            v669 = InternalUtil.spreadOf();
            v129 = NewGlobalRef(v669);
            v669 = sub_46EF4360ED20(a1, 83172, v129);
        }
        v24 = new Object[3];
        v24[0] = COERCE_DOUBLE(arg1);
        v29 = Long.valueOf();
        v24[1] = v29;
        v30 = Long.valueOf();
        v24[2] = v30;
        v34 = InternalUtil.invokeSpread();
        v671 = v34.doubleValue();
        if (((int)(NativeSupport.raw(83173, v669))) == 0) {
            v131 = Object.lookup();
            return null;
            v133 = new Class[3];
            v133[0] = MethodHandles.Lookup.class;
            v133[1] = String.class;
            v133[2] = MethodType.class;
            v139 = MethodType.methodType();
            return null;
            v131.findStatic();
            v147 = new Class[3];
            v150 = env;
            NativeSupport.raw(a1, v147, 0, Object.class);
            v147[1] = Long.TYPE;
            v147[2] = Long.TYPE;
            v159 = MethodType.methodType();
            v161 = new Object[3];
            v161[0] = v131;
            v161[1] = "\u00c2";
            v161[2] = v159;
            v669 = InternalUtil.invokeMethodHandle();
            v669 = InternalUtil.spreadOf();
            v165 = NewGlobalRef(v669);
            v669 = sub_46EF4360ED20(a1, 83173, v165);
        }
        v37 = new Object[3];
        v37[0] = COERCE_DOUBLE(arg0);
        v42 = Long.valueOf();
        v37[1] = v42;
        v43 = Long.valueOf();
        v37[2] = v43;
        v47 = InternalUtil.invokeSpread();
        v672 = v47.doubleValue();
        v49 = v671 - v672;
        v672 = 2.106690317197398e-90;
        if (((int)(NativeSupport.raw(83174, v669))) == 0) {
            v167 = Object.lookup();
            return null;
            v169 = new Class[3];
            v172 = env;
            NativeSupport.raw(a1, v169, 0, MethodHandles.Lookup.class);
            v169[1] = String.class;
            v169[2] = MethodType.class;
            v177 = MethodType.methodType();
            v167.findStatic();
            v186 = new Class[3];
            v189 = env;
            NativeSupport.raw(a1, v186, 0, Object.class);
            v186[1] = Long.TYPE;
            v186[2] = Long.TYPE;
            v198 = MethodType.methodType();
            v200 = new Object[3];
            v200[0] = v167;
            v200[1] = "\u00c2";
            v200[2] = v198;
            v669 = InternalUtil.invokeMethodHandle();
            v669 = InternalUtil.spreadOf();
            v204 = NewGlobalRef(v669);
            v669 = sub_46EF4360ED20(a1, 83174, v204);
        }
        v51 = new Object[3];
        v51[0] = COERCE_DOUBLE(arg1);
        v56 = Long.valueOf();
        v51[1] = v56;
        v57 = Long.valueOf();
        v51[2] = v57;
        v208 = InternalUtil.invokeSpread();
        v671 = v208.doubleValue();
        if (((int)(NativeSupport.raw(83175, v669))) == 0) {
            v397 = Object.lookup();
            return null;
            v399 = new Class[3];
            v399[0] = MethodHandles.Lookup.class;
            v399[1] = String.class;
            v399[2] = MethodType.class;
            v405 = MethodType.methodType();
            return null;
            v675 = v397.findStatic();
            v413 = new Class[3];
            v413[0] = Object.class;
            v413[1] = Long.TYPE;
            v413[2] = Long.TYPE;
            v422 = MethodType.methodType();
            v424 = new Object[3];
            v424[0] = v397;
            v424[1] = "\u00c2";
            v424[2] = v422;
            v669 = InternalUtil.invokeMethodHandle();
            v669 = InternalUtil.spreadOf();
            v428 = NewGlobalRef(v669);
            v669 = sub_46EF4360ED20(a1, 83175, v428);
        }
        v211 = new Object[3];
        v211[0] = COERCE_DOUBLE(arg0);
        v216 = Long.valueOf();
        v211[1] = v216;
        v217 = Long.valueOf();
        v211[2] = v217;
        v220 = InternalUtil.invokeSpread();
        v672 = v220.doubleValue();
        v222 = v671 - v672;
        v672 = 3.9106929850310707e-90;
        if (((int)(NativeSupport.raw(83176, v669))) == 0) {
            v224 = Object.lookup();
            return null;
            v226 = new Class[3];
            v226[0] = MethodHandles.Lookup.class;
            v226[1] = String.class;
            v226[2] = MethodType.class;
            v233 = MethodType.methodType();
            return null;
            v676 = v224.findStatic();
            v241 = new Class[3];
            v241[0] = Object.class;
            v241[1] = Long.TYPE;
            v241[2] = Long.TYPE;
            v250 = MethodType.methodType();
            v252 = new Object[3];
            v252[0] = v224;
            v252[1] = "\u00c2";
            v252[2] = v250;
            v669 = InternalUtil.invokeMethodHandle();
            v669 = InternalUtil.spreadOf();
            v256 = NewGlobalRef(v669);
            v669 = sub_46EF4360ED20(a1, 83176, v256);
        }
        v258 = new Object[3];
        v258[0] = COERCE_DOUBLE(arg1);
        v263 = Long.valueOf();
        v258[1] = v263;
        v264 = Long.valueOf();
        v258[2] = v264;
        v268 = InternalUtil.invokeSpread();
        v671 = v268.doubleValue();
        if (((int)(NativeSupport.raw(83177, v669))) == 0) {
            v271 = Object.lookup();
            return null;
            v273 = new Class[3];
            v273[0] = MethodHandles.Lookup.class;
            v273[1] = String.class;
            v273[2] = MethodType.class;
            v280 = MethodType.methodType();
            return null;
            v675 = v271.findStatic();
            v288 = new Class[3];
            v288[0] = Object.class;
            v288[1] = Long.TYPE;
            v288[2] = Long.TYPE;
            v297 = MethodType.methodType();
            v299 = new Object[3];
            v299[0] = v271;
            v299[1] = "\u00c2";
            v299[2] = v297;
            v669 = InternalUtil.invokeMethodHandle();
            v669 = InternalUtil.spreadOf();
            v303 = NewGlobalRef(v669);
            v669 = sub_46EF4360ED20(a1, 83177, v303);
        }
        v305 = new Object[3];
        v305[0] = COERCE_DOUBLE(arg0);
        v310 = Long.valueOf();
        v305[1] = v310;
        v311 = Long.valueOf();
        v305[2] = v311;
        v315 = InternalUtil.invokeSpread();
        v672 = v315.doubleValue();
        v317 = v671 - v672;
        v670 = v671 - v672;
        v670 = Math.atan2(v670);
        v670 = Math.toDegrees(v670);
        v671 = v317 * v317;
        v670 = (v317 * v317) + (v49 * v49);
        v670 = double(a1);
        v670 = Math.atan2(v222);
        v670 = Math.toDegrees(v670);
        v330 = _mm_xor_ps(__m128 * (v670), (long)xmmword_46EF43B85A50);
        _mm_storel_ps(v670, v330);
        v330.m128_f32[0] = *v330.m128_u64;
        v670 = v670 + (-90.0);
        v671 = v330.m128_i32[0];
        v672 = 2.04298364762107e-90;
        if (((int)(NativeSupport.raw(83178, v669))) != 0) {
            // goto LABEL_294;
        }
        if (Object.class == 0) {
            // goto LABEL_310;
        }
        if (lookup == 0) {
            // goto LABEL_310;
        }
        v332 = Object.lookup();
        // goto LABEL_310;
        v334 = env;
        if (Class.class == 0) {
            // goto LABEL_342;
        }
        v335 = NativeSupport.raw(a1, 3, Class.class, 0);
        v334 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_342;
        }
        NativeSupport.raw(a1, v335, 0, MethodHandles.Lookup.class);
        v334 = env;
        if (String.class == 0) {
            // goto LABEL_342;
        }
        NativeSupport.raw(a1, v335, 1, String.class);
        v334 = env;
        if (MethodType.class == 0) {
            // goto LABEL_342;
        }
        NativeSupport.raw(a1, v335, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_310;
        }
        v342 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_310;
        }
        // goto LABEL_310;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_310;
        }
        v344 = env;
        if (self.findStatic == 0) {
            v392 = COERCE_DOUBLE(NativeSupport.raw(a1));
            // goto LABEL_311;
        }
        v657 = NativeSupport.raw(a1, "a");
        v332.findStatic();
        // goto LABEL_310;
        v334 = env;
        if (Class.class == 0) {
            // label LABEL_342:
            v392 = COERCE_DOUBLE(NativeSupport.raw(a1));
            // goto LABEL_311;
        }
        v348 = NativeSupport.raw(a1, 4, Class.class, 0, v657, v342, MethodHandles.Lookup.class, v669);
        if (Float.class == 0) {
            // goto LABEL_310;
        }
        v352 = env;
        if (Float.TYPE == 0) {
            // label LABEL_343:
            v392 = COERCE_DOUBLE(NativeSupport.raw(a1));
            // goto LABEL_311;
        }
        v354 = NativeSupport.raw(a1, Float.class, Float.TYPE);
        v348[0] = v354;
        v348[1] = Float.TYPE;
        if (Long.class == 0) {
            // label LABEL_310:
            v392 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            // label LABEL_311:
            v395 = env;
            if (Pl.class == 0) {
                // goto LABEL_552;
            }
            if ((NativeSupport.raw(a1, v392, Pl.class)) == 0) {
                // goto LABEL_553;
            }
            // goto LABEL_386;
        }
        v352 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_343;
        }
        v360 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v348[2] = v360;
        v348[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_310;
        }
        v363 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_310;
        }
        v334 = env;
        if (Object.class == 0) {
            // goto LABEL_342;
        }
        v365 = NativeSupport.raw(a1, 3, Object.class, 0, v348);
        v365[0] = v332;
        v365[1] = "\u00d8";
        v365[2] = v363;
        if (InternalUtil.class == 0) {
            // goto LABEL_310;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_310;
        }
        v669 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_310;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_310;
        }
        v669 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_310;
        }
        v371 = NewGlobalRef(v669);
        v669 = sub_46EF4360ED20(a1, 83178, v371);
        // label LABEL_294:
        v334 = env;
        if (Object.class == 0) {
            // goto LABEL_342;
        }
        v373 = NativeSupport.raw(a1, 4, Object.class, 0);
        if (Float.class == 0) {
            // goto LABEL_310;
        }
        if (Float.class == 0) {
            // goto LABEL_310;
        }
        if (Float.valueOf == 0) {
            // goto LABEL_310;
        }
        v379 = Float.valueOf();
        v373[0] = v379;
        if (NativeSupport.hasException()) {
            // goto LABEL_310;
        }
        v380 = Float.valueOf();
        v373[1] = v380;
        if (NativeSupport.hasException()) {
            // goto LABEL_310;
        }
        if (Long.class == 0) {
            // goto LABEL_310;
        }
        if (Long.class == 0) {
            // goto LABEL_310;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_310;
        }
        v386 = Long.valueOf();
        v373[2] = v386;
        if (NativeSupport.hasException()) {
            // goto LABEL_310;
        }
        v387 = Long.valueOf();
        v373[3] = v387;
        if (NativeSupport.hasException()) {
            // goto LABEL_310;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_310;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_310;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_310;
        }
        v391 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        if (NativeSupport.hasException()) {
            // goto LABEL_310;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_310;
        }
        if (v22 != 0) {
            return null;
        }
        v671 = 2.8593934823974175e-90;
        if (((int)(NativeSupport.raw(83179, v669))) != 0) {
            // goto LABEL_375;
        }
        if (Object.class == 0) {
            // goto LABEL_380;
        }
        if (lookup == 0) {
            // goto LABEL_380;
        }
        v430 = Object.lookup();
        // goto LABEL_380;
        v432 = env;
        if (Class.class == 0) {
            // goto LABEL_381;
        }
        v433 = NativeSupport.raw(a1, 3, Class.class, 0);
        v432 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_381;
        }
        NativeSupport.raw(a1, v433, 0, MethodHandles.Lookup.class);
        v432 = env;
        if (String.class == 0) {
            // goto LABEL_381;
        }
        NativeSupport.raw(a1, v433, 1, String.class);
        v432 = env;
        if (MethodType.class == 0) {
            // goto LABEL_381;
        }
        NativeSupport.raw(a1, v433, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_380;
        }
        v440 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_380;
        }
        // goto LABEL_380;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_380;
        }
        v442 = env;
        if (self.findStatic == 0) {
            v475 = COERCE_DOUBLE(NativeSupport.raw(a1));
            // label LABEL_384:
            v477 = env;
            if ((NativeSupport.raw(a1, v475, Pl.class)) == 0) {
                if ((v475 instanceof Pl) != 0) {
                    // label LABEL_416:
                    // goto LABEL_437;
                }
                // label LABEL_553:
                v575 = env;
                // goto LABEL_554;
            }
            // goto LABEL_386;
            // goto LABEL_428;
        }
        NativeSupport.raw(a1, "a");
        v430.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_380;
        }
        if (Boolean.class == 0) {
            // goto LABEL_380;
        }
        v448 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_382;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v432 = env;
        if (Class.class == 0) {
            // label LABEL_381:
            v475 = COERCE_DOUBLE(NativeSupport.raw(a1));
            // goto LABEL_384;
        }
        v450 = NativeSupport.raw(a1, 2, Class.class, 0);
        if (Long.class == 0) {
            // label LABEL_380:
            v475 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            // goto LABEL_384;
        }
        v448 = env;
        if (Long.TYPE == 0) {
            // label LABEL_382:
            v475 = COERCE_DOUBLE(NativeSupport.raw(a1));
            // goto LABEL_384;
        }
        v455 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v450[0] = v455;
        v450[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_380;
        }
        v458 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_380;
        }
        v432 = env;
        if (Object.class == 0) {
            // goto LABEL_381;
        }
        v460 = NativeSupport.raw(a1, 3, Object.class, 0, v450, v440);
        v460[0] = v430;
        v460[1] = "\u00d8";
        v460[2] = v458;
        if (InternalUtil.class == 0) {
            // goto LABEL_380;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_380;
        }
        v669 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_380;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_380;
        }
        v669 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_380;
        }
        v466 = NewGlobalRef(v669);
        v669 = sub_46EF4360ED20(a1, 83179, v466);
        // label LABEL_375:
        v432 = env;
        if (Object.class == 0) {
            // goto LABEL_381;
        }
        v468 = NativeSupport.raw(a1, 2, Object.class, 0, v373);
        if (Long.class == 0) {
            // goto LABEL_380;
        }
        if (Long.class == 0) {
            // goto LABEL_380;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_380;
        }
        v474 = Long.valueOf();
        v468[0] = v474;
        if (NativeSupport.hasException()) {
            // goto LABEL_380;
        }
        v518 = Long.valueOf();
        v468[1] = v518;
        if (NativeSupport.hasException()) {
            // goto LABEL_425;
        }
        // label LABEL_425:
        v475 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
        v477 = env;
        if ((NativeSupport.raw(a1, v475, Pl.class)) == 0) {
            v526 = v475 instanceof Pl;
            // goto LABEL_550;
        }
        // label LABEL_386:
        v671 = 1.7132096597688745e-90;
        if (((int)(NativeSupport.raw(83180, v669))) != 0) {
            // label LABEL_478:
            v579 = env;
            if (Object.class != 0) {
                v580 = NativeSupport.raw(a1, 3, Object.class, 0);
                v580[0] = COERCE_DOUBLE(v475);
                v586 = Long.valueOf();
                v580[1] = v586;
                if (NativeSupport.hasException()) {
                    // goto LABEL_546;
                }
                v587 = Long.valueOf();
                v580[2] = v587;
                if (NativeSupport.hasException()) {
                    // goto LABEL_546;
                }
                v591 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                if (v591 == 0.0) {
                    v650 = env;
                    if (NullPointerException.class == 0) {
                        v527 = COERCE_DOUBLE(NativeSupport.raw(a1));
                        // label LABEL_548:
                        v395 = env;
                        v526 = NativeSupport.raw(a1, v527, Pl.class);
                        // label LABEL_550:
                        if (v526 == 0) {
                            // goto LABEL_553;
                        }
                        // goto LABEL_416;
                        // goto LABEL_552;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                } else {
                    Throw();
                }
                // label LABEL_546:
                v527 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                // goto LABEL_548;
                v647 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            } else {
                v647 = COERCE_DOUBLE(NativeSupport.raw(a1));
            }
            v395 = env;
            if ((NativeSupport.raw(a1, v647, Pl.class)) == 0) {
                // goto LABEL_553;
            }
            // goto LABEL_416;
            // label LABEL_552:
            NativeSupport.raw(a1);
            // goto LABEL_553;
        }
        if (Object.class == 0) {
            // goto LABEL_546;
        }
        if (lookup == 0) {
            // goto LABEL_546;
        }
        v480 = Object.lookup();
        // goto LABEL_546;
        v482 = env;
        if (Class.class == 0) {
            // goto LABEL_429;
        }
        v483 = NativeSupport.raw(a1, 3, Class.class, 0);
        v482 = env;
        // label LABEL_429:
        v527 = COERCE_DOUBLE(NativeSupport.raw(a1));
        // goto LABEL_548;
        NativeSupport.raw(a1, v483, 2, v486);
        if (methodType == 0) {
            // goto LABEL_546;
        }
        v490 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_546;
        }
        // goto LABEL_546;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_546;
        }
        v492 = env;
        if (self.findStatic == 0) {
            v527 = COERCE_DOUBLE(NativeSupport.raw(a1));
            // goto LABEL_548;
        }
        v659 = NativeSupport.raw(a1, "a");
        v480.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_546;
        }
        v498 = env;
        v499 = NativeSupport.raw(a1, 3, Class.class, 0, v659, v490, MethodHandles.Lookup.class);
        v498 = env;
        NativeSupport.raw(a1, v499, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_414;
        }
        v504 = env;
        if (Long.TYPE == 0) {
            v517 = COERCE_DOUBLE(NativeSupport.raw(a1));
            // goto LABEL_435;
        }
        v506 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v499[1] = v506;
        v499[2] = Long.TYPE;
        // label LABEL_414:
        // label LABEL_435:
        if ((v517 instanceof Pl) == 0) {
            v575 = env;
            // goto LABEL_554;
        }
        // label LABEL_437:
        v671 = 1.7132096597688745e-90;
        if (((int)(NativeSupport.raw(83181, v669))) == 0) {
            v531 = Object.lookup();
            return null;
            v533 = new Class[3];
            v533[0] = MethodHandles.Lookup.class;
            v533[1] = String.class;
            v533[2] = MethodType.class;
            v540 = MethodType.methodType();
            return null;
            v531.findStatic();
            return null;
            v545 = new Class[3];
            v545[0] = Object.class;
            v545[1] = Long.TYPE;
            v545[2] = Long.TYPE;
            v554 = MethodType.methodType();
            v556 = new Object[3];
            v556[0] = v531;
            v556[1] = "\u00d8";
            v556[2] = v554;
            v669 = InternalUtil.invokeMethodHandle();
            v669 = InternalUtil.spreadOf();
            v562 = NewGlobalRef(v669);
            v669 = sub_46EF4360ED20(a1, 83181, v562);
        }
        v564 = new Object[3];
        v564[0] = COERCE_DOUBLE(v517);
        v569 = Long.valueOf();
        v564[1] = v569;
        v570 = Long.valueOf();
        v564[2] = v570;
        v574 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        if (v574 == 0.0) {
            return null;
        }
        v575 = env;
        // label LABEL_554:
        NativeSupport.raw(a1);
        return null;
        v498 = env;
        v511 = NativeSupport.raw(a1, 3, Object.class, 0, v499);
        v511[0] = v480;
        v511[1] = "\u00d8";
        v511[2] = v509;
        if (InternalUtil.class == 0) {
            // goto LABEL_414;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_414;
        }
        v669 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_414;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_414;
        }
        v669 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_414;
        }
        v577 = NewGlobalRef(v669);
        v669 = sub_46EF4360ED20(a1, 83180, v577);
        // goto LABEL_478;
        v517 = COERCE_DOUBLE(NativeSupport.raw(a1));
        // goto LABEL_435;
        NativeSupport.exceptionOccurred();
        // goto LABEL_432;
        // label LABEL_428:
        NativeSupport.raw(a1);
        // label LABEL_432:
        // goto LABEL_553;
        v671 = ((int)v671) == 0;
        v672 = 3.847806839673325e-90;
        if (((int)(NativeSupport.raw(83182, v669))) == 0) {
            v593 = Object.lookup();
            return null;
            v595 = new Class[3];
            v595[0] = MethodHandles.Lookup.class;
            v595[1] = String.class;
            v595[2] = MethodType.class;
            v602 = MethodType.methodType();
            return null;
            v593.findStatic();
            v610 = new Class[3];
            v610[0] = Boolean.TYPE;
            v610[1] = Long.TYPE;
            v610[2] = Long.TYPE;
            v622 = MethodType.methodType();
            v624 = new Object[3];
            v624[0] = v593;
            v624[1] = "\u00d8";
            v624[2] = v622;
            v669 = InternalUtil.invokeMethodHandle();
            v669 = InternalUtil.spreadOf();
            v630 = NewGlobalRef(v669);
            v669 = sub_46EF4360ED20(a1, 83182, v630);
        }
        v632 = new Object[3];
        v636 = Boolean.valueOf();
        v632[0] = v636;
        v641 = Long.valueOf();
        v632[1] = v641;
        v642 = Long.valueOf();
        v632[2] = v642;
        InternalUtil.invokeSpread();
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef388d6a90  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef388d6aa0  ((JJ)I)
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
        if (F7.class == 0) {
            // goto LABEL_138;
        }
        if (F7.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (F7.g == 0) {
            // goto LABEL_135;
        }
        if (v6 >= F7.g.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (F7.g[0] != 0) {
            // goto LABEL_7;
        }
        if (F7.class == 0) {
            // goto LABEL_138;
        }
        if (F7.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (F7.e == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= F7.e.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((F7.e[0] != 0) && ((F7.e[0] instanceof String) != 0)) {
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
                    v62 = ((-54) + ((v5 >> 35) & 0x7F)) + ((((-54) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = F7.e[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (F7.e[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = F7.e[0].toCharArray();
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
                        if (F7.class == 0) {
                            break;
                        }
                        if (F7.g == 0) {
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
                        if (F7.g == 0) {
                            // goto LABEL_135;
                        }
                        F7.g[(int)v6] = v50;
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

    // native EA: 0x46ef388d7960  (()V)
    // lift confidence: low
    private static void a() {
            long v42;
            long v44;
            long v46;
            long v48;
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
            long v96;
            long v98;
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
            long v278;
            long v280;
            long v282;
            long v284;
            long v286;
            long v288;
            long v290;
            long v292;
            long v294;
            long v296;
            long v298;
            long v300;
            long v302;
            long v304;
            long v306;
            long v308;
            long v310;
            long v312;
            long v314;
            long v316;
            long v318;
            long v320;
            long v322;
            long v324;
            long v326;
            long v328;
            long v330;
            long v332;
            long v334;
            long v336;
            long v338;
            long v340;
            long v342;
            long v344;
            long v346;
            long v348;
            long v350;
            long v352;
            long v354;
            long v356;
            long v358;
            long v360;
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
            long v425;
            long v426;
            long v427;
            long v428;
            long v429;
            long v430;
            long v431;
            long v432;
            long v433;
            long v434;
            long v435;
            long v436;
            long v437;
            long v438;
            long v439;
            long v440;
            long v441;
            Object[] v547 = new Object[3];
            Object[] v550 = new Object[3];
            Object[] v552 = new Object[3];
            Object[] v554 = new Object[4];
            Object[] v556 = new Object[5];
            Object[] v559 = new Object[5];
            Object[] v562 = new Object[5];
            Object[] v565 = new Object[5];
            Object[] v568 = new Object[8];
            Object[] v571 = new Object[8];
            Object[] v584 = new Object[8];
            Object[] v587 = new Object[8];
            Object[] v590 = new Object[8];
            Object[] v613 = new Object[8];
            Object[] v616 = new Object[8];
            Object[] v639 = new Object[8];
            Object[] v642 = new Object[4];
            Object[] v643 = new Object[4];
            Object[] v644 = new Object[8];
            Object[] v646 = new Object[8];
            Object[] v648 = new Object[8];
            Object[] v650 = new Object[8];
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
            Object[] v662 = new Object[6];
            Object[] v663 = new Object[6];
            Object[] v664 = new Object[6];
            Object[] v665 = new Object[6];
            Object[] v666 = new Object[6];
            Object[] v667 = new Object[6];
            Object[] v668 = new Object[6];
            Object[] v669 = new Object[6];
            Object[] v670 = new Object[6];
            Object[] v671 = new Object[6];
            Object[] v672 = new Object[6];
            Object[] v673 = new Object[6];
            Object[] v674 = new Object[6];
            Object[] v675 = new Object[6];
            Object[] v676 = new Object[6];
            Object[] v677 = new Object[6];
            Object[] v678 = new Object[6];
            Object[] v679 = new Object[11];
            Object[] v681 = new Object[14];
            Object[] v683 = new Object[19];
            Object[] v686 = new Object[19];

        if (((int)(NativeSupport.raw(83183, v441))) != 0) {
            if (F7.e != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v46 = NativeSupport.newString(&0x6F007400790002);
            v441 = v46.intern();
            v48 = NewGlobalRef(v441);
            v441 = sub_46EF4360ED20(env, 83183, v48);
            if (F7.e != 0) {
                // label LABEL_7:
                F7.e[0] = v441;
                F7.e[1] = Float.TYPE;
                if (((int)(NativeSupport.raw(83184, v440))) != 0) {
                    if (F7.g != 0) {
                        // goto LABEL_17;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v50 = NativeSupport.newString(stack);
                    v440 = v50.intern();
                    v52 = NewGlobalRef(v440);
                    v440 = sub_46EF4360ED20(env, 83184, v52);
                    if (F7.g != 0) {
                        // label LABEL_17:
                        F7.g[1] = v440;
                        if (((int)(NativeSupport.raw(83185, v439))) != 0) {
                        } else {
                            __rdtsc();
                            v53 = NativeSupport.newString(&0x2A003000160008);
                            v439 = v53.intern();
                            v55 = NewGlobalRef(v439);
                            v439 = sub_46EF4360ED20(env, 83185, v55);
                        }
                        F7.e[2] = v439;
                        if (((int)(NativeSupport.raw(83186, v438))) != 0) {
                        } else {
                            __rdtsc();
                            v56 = NativeSupport.newString(&0x4B0024007B0014);
                            v438 = v56.intern();
                            v58 = NewGlobalRef(v438);
                            v438 = sub_46EF4360ED20(env, 83186, v58);
                        }
                        F7.e[3] = v438;
                        if (((int)(NativeSupport.raw(83187, v437))) != 0) {
                        } else {
                            __rdtsc();
                            v59 = NativeSupport.newString(&0x4C000F007F006F);
                            v437 = v59.intern();
                            v61 = NewGlobalRef(v437);
                            v437 = sub_46EF4360ED20(env, 83187, v61);
                        }
                        F7.e[4] = v437;
                        if (((int)(NativeSupport.raw(83188, v436))) != 0) {
                        } else {
                            __rdtsc();
                            v62 = NativeSupport.newString(&0x2001800120055);
                            v436 = v62.intern();
                            v64 = NewGlobalRef(v436);
                            v436 = sub_46EF4360ED20(env, 83188, v64);
                        }
                        F7.e[5] = v436;
                        if (((int)(NativeSupport.raw(83189, v435))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v65 = NativeSupport.newString(&0x64006E0070006C);
                            v435 = v65.intern();
                            v67 = NewGlobalRef(v435);
                            v435 = sub_46EF4360ED20(env, 83189, v67);
                        }
                        F7.e[6] = v435;
                        if (((int)(NativeSupport.raw(83190, v434))) != 0) {
                        } else {
                            __rdtsc();
                            v68 = NativeSupport.newString(&0x76000E00390059);
                            v434 = v68.intern();
                            v70 = NewGlobalRef(v434);
                            v434 = sub_46EF4360ED20(env, 83190, v70);
                        }
                        F7.e[7] = v434;
                        if (((int)(NativeSupport.raw(83191, v433))) != 0) {
                        } else {
                            __rdtsc();
                            v71 = NativeSupport.newString(&0x7900610014001D);
                            v433 = v71.intern();
                            v73 = NewGlobalRef(v433);
                            v433 = sub_46EF4360ED20(env, 83191, v73);
                        }
                        F7.e[8] = v433;
                        if (((int)(NativeSupport.raw(83192, v432))) != 0) {
                        } else {
                            __rdtsc();
                            v74 = NativeSupport.newString(&0x34007A002A005C);
                            v432 = v74.intern();
                            v76 = NewGlobalRef(v432);
                            v432 = sub_46EF4360ED20(env, 83192, v76);
                        }
                        F7.e[9] = v432;
                        if (((int)(NativeSupport.raw(83193, v431))) != 0) {
                        } else {
                            __rdtsc();
                            v77 = NativeSupport.newString(&0x4F004B000E003D);
                            v431 = v77.intern();
                            v79 = NewGlobalRef(v431);
                            v431 = sub_46EF4360ED20(env, 83193, v79);
                        }
                        F7.e[10] = v431;
                        F7.e[11] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(83194, v430))) != 0) {
                            if (F7.g != 0) {
                                // label LABEL_54:
                                F7.g[11] = v430;
                                if (((int)(NativeSupport.raw(83195, v429))) != 0) {
                                } else {
                                    __rdtsc();
                                    v83 = NativeSupport.newString(&0x26001D006E0028);
                                    v429 = v83.intern();
                                    v85 = NewGlobalRef(v429);
                                    v429 = sub_46EF4360ED20(env, 83195, v85);
                                }
                                F7.e[12] = v429;
                                if (((int)(NativeSupport.raw(83196, v428))) != 0) {
                                } else {
                                    __rdtsc();
                                    v86 = NativeSupport.newString(&0x37007700080000);
                                    v428 = v86.intern();
                                    v88 = NewGlobalRef(v428);
                                    v428 = sub_46EF4360ED20(env, 83196, v88);
                                }
                                F7.e[13] = v428;
                                if (((int)(NativeSupport.raw(83197, v427))) != 0) {
                                } else {
                                    __rdtsc();
                                    v89 = NativeSupport.newString(&0x800190021007B);
                                    v427 = v89.intern();
                                    v91 = NewGlobalRef(v427);
                                    v427 = sub_46EF4360ED20(env, 83197, v91);
                                }
                                F7.e[14] = v427;
                                F7.e[15] = Void.TYPE;
                                if (((int)(NativeSupport.raw(83198, v426))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v42 = NativeSupport.newString(stack);
                                    v426 = v42.intern();
                                    v44 = NewGlobalRef(v426);
                                    v426 = sub_46EF4360ED20(env, 83198, v44);
                                }
                                if (F7.g != 0) {
                                    F7.g[15] = v426;
                                    if (((int)(NativeSupport.raw(83199, v425))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v92 = NativeSupport.newString(&0x720051006D004B);
                                        v425 = v92.intern();
                                        v94 = NewGlobalRef(v425);
                                        v425 = sub_46EF4360ED20(env, 83199, v94);
                                    }
                                    F7.e[16] = v425;
                                    if (((int)(NativeSupport.raw(83200, v424))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v96 = NativeSupport.newString(&0x39007000100057);
                                        v424 = v96.intern();
                                        v98 = NewGlobalRef(v424);
                                        v424 = sub_46EF4360ED20(env, 83200, v98);
                                    }
                                    F7.e[17] = v424;
                                    F7.e[18] = Double.TYPE;
                                    if (((int)(NativeSupport.raw(83201, v423))) == 0) {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v107 = NativeSupport.newString(stack);
                                        v423 = v107.intern();
                                        v109 = NewGlobalRef(v423);
                                        v423 = sub_46EF4360ED20(env, 83201, v109);
                                    }
                                    if (F7.g != 0) {
                                        F7.g[18] = v423;
                                        if (((int)(NativeSupport.raw(83202, v422))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v111 = NativeSupport.newString(&0x23003800460064);
                                            v422 = v111.intern();
                                            v113 = NewGlobalRef(v422);
                                            v422 = sub_46EF4360ED20(env, 83202, v113);
                                        }
                                        F7.e[19] = v422;
                                        if (((int)(NativeSupport.raw(83203, v421))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v115 = NativeSupport.newString(&0x20069002A0019);
                                            v421 = v115.intern();
                                            v117 = NewGlobalRef(v421);
                                            v421 = sub_46EF4360ED20(env, 83203, v117);
                                        }
                                        F7.e[20] = v421;
                                        if (((int)(NativeSupport.raw(83204, v420))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v119 = NativeSupport.newString(&0x6C0007000C0004);
                                            v420 = v119.intern();
                                            v121 = NewGlobalRef(v420);
                                            v420 = sub_46EF4360ED20(env, 83204, v121);
                                        }
                                        F7.e[21] = v420;
                                        if (((int)(NativeSupport.raw(83205, v419))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v123 = NativeSupport.newString(&0x55007700590068);
                                            v419 = v123.intern();
                                            v125 = NewGlobalRef(v419);
                                            v419 = sub_46EF4360ED20(env, 83205, v125);
                                        }
                                        F7.e[22] = v419;
                                        F7.e[23] = Long.TYPE;
                                        if (((int)(NativeSupport.raw(83206, v418))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v134 = NativeSupport.newString(stack);
                                            v418 = v134.intern();
                                            v136 = NewGlobalRef(v418);
                                            v418 = sub_46EF4360ED20(env, 83206, v136);
                                        }
                                        if (F7.g != 0) {
                                            F7.g[23] = v418;
                                            if (((int)(NativeSupport.raw(83207, v417))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v138 = NativeSupport.newString(&0x28001200530003);
                                                v417 = v138.intern();
                                                v140 = NewGlobalRef(v417);
                                                v417 = sub_46EF4360ED20(env, 83207, v140);
                                            }
                                            F7.e[24] = v417;
                                            if (((int)(NativeSupport.raw(83208, v416))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v142 = NativeSupport.newString(&0x32001C0075006A);
                                                v416 = v142.intern();
                                                v144 = NewGlobalRef(v416);
                                                v416 = sub_46EF4360ED20(env, 83208, v144);
                                            }
                                            F7.e[25] = v416;
                                            if (((int)(NativeSupport.raw(83209, v415))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                v146 = NativeSupport.newString(&0xF00250046000E);
                                                v415 = v146.intern();
                                                v148 = NewGlobalRef(v415);
                                                v415 = sub_46EF4360ED20(env, 83209, v148);
                                            }
                                            F7.e[26] = v415;
                                            if (((int)(NativeSupport.raw(83210, v414))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v150 = NativeSupport.newString(stack);
                                                v414 = v150.intern();
                                                v152 = NewGlobalRef(v414);
                                                v414 = sub_46EF4360ED20(env, 83210, v152);
                                            }
                                            F7.e[27] = v414;
                                            if (((int)(NativeSupport.raw(83211, v413))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v154 = NativeSupport.newString(stack);
                                                v413 = v154.intern();
                                                v156 = NewGlobalRef(v413);
                                                v413 = sub_46EF4360ED20(env, 83211, v156);
                                            }
                                            F7.e[28] = v413;
                                            if (((int)(NativeSupport.raw(83212, v412))) != 0) {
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
                                                v158 = NativeSupport.newString(stack);
                                                v412 = v158.intern();
                                                v160 = NewGlobalRef(v412);
                                                v412 = sub_46EF4360ED20(env, 83212, v160);
                                            }
                                            F7.e[29] = v412;
                                            if (((int)(NativeSupport.raw(83213, v411))) != 0) {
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
                                                v411 = v162.intern();
                                                v164 = NewGlobalRef(v411);
                                                v411 = sub_46EF4360ED20(env, 83213, v164);
                                            }
                                            F7.e[30] = v411;
                                            if (((int)(NativeSupport.raw(83214, v410))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v166 = NativeSupport.newString(stack);
                                                v410 = v166.intern();
                                                v168 = NewGlobalRef(v410);
                                                v410 = sub_46EF4360ED20(env, 83214, v168);
                                            }
                                            F7.e[31] = v410;
                                            if (((int)(NativeSupport.raw(83215, v409))) != 0) {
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
                                                v170 = NativeSupport.newString(&0x4D004700550032);
                                                v409 = v170.intern();
                                                v172 = NewGlobalRef(v409);
                                                v409 = sub_46EF4360ED20(env, 83215, v172);
                                            }
                                            F7.e[32] = v409;
                                            if (((int)(NativeSupport.raw(83216, v408))) != 0) {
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
                                                v174 = NativeSupport.newString(stack);
                                                v408 = v174.intern();
                                                v176 = NewGlobalRef(v408);
                                                v408 = sub_46EF4360ED20(env, 83216, v176);
                                            }
                                            F7.e[33] = v408;
                                            if (((int)(NativeSupport.raw(83217, v407))) != 0) {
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
                                                v178 = NativeSupport.newString(stack);
                                                v407 = v178.intern();
                                                v180 = NewGlobalRef(v407);
                                                v407 = sub_46EF4360ED20(env, 83217, v180);
                                            }
                                            F7.e[34] = v407;
                                            if (((int)(NativeSupport.raw(83218, v406))) != 0) {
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
                                                v182 = NativeSupport.newString(&0x64000100700040);
                                                v406 = v182.intern();
                                                v184 = NewGlobalRef(v406);
                                                v406 = sub_46EF4360ED20(env, 83218, v184);
                                            }
                                            F7.e[35] = v406;
                                            if (((int)(NativeSupport.raw(83219, v405))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v186 = NativeSupport.newString(stack);
                                                v405 = v186.intern();
                                                v188 = NewGlobalRef(v405);
                                                v405 = sub_46EF4360ED20(env, 83219, v188);
                                            }
                                            F7.e[36] = v405;
                                            if (((int)(NativeSupport.raw(83220, v404))) != 0) {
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
                                                v190 = NativeSupport.newString(stack);
                                                v404 = v190.intern();
                                                v192 = NewGlobalRef(v404);
                                                v404 = sub_46EF4360ED20(env, 83220, v192);
                                            }
                                            F7.e[37] = v404;
                                            if (((int)(NativeSupport.raw(83221, v403))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v194 = NativeSupport.newString(stack);
                                                v403 = v194.intern();
                                                v196 = NewGlobalRef(v403);
                                                v403 = sub_46EF4360ED20(env, 83221, v196);
                                            }
                                            F7.e[38] = v403;
                                            if (((int)(NativeSupport.raw(83222, v402))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v198 = NativeSupport.newString(stack);
                                                v402 = v198.intern();
                                                v200 = NewGlobalRef(v402);
                                                v402 = sub_46EF4360ED20(env, 83222, v200);
                                            }
                                            F7.e[39] = v402;
                                            if (((int)(NativeSupport.raw(83223, v401))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v202 = NativeSupport.newString(stack);
                                                v401 = v202.intern();
                                                v204 = NewGlobalRef(v401);
                                                v401 = sub_46EF4360ED20(env, 83223, v204);
                                            }
                                            F7.e[40] = v401;
                                            if (((int)(NativeSupport.raw(83224, v400))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v206 = NativeSupport.newString(stack);
                                                v400 = v206.intern();
                                                v208 = NewGlobalRef(v400);
                                                v400 = sub_46EF4360ED20(env, 83224, v208);
                                            }
                                            F7.e[41] = v400;
                                            if (((int)(NativeSupport.raw(83225, v399))) != 0) {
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
                                                v399 = v210.intern();
                                                v212 = NewGlobalRef(v399);
                                                v399 = sub_46EF4360ED20(env, 83225, v212);
                                            }
                                            F7.e[42] = v399;
                                            if (((int)(NativeSupport.raw(83226, v398))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v214 = NativeSupport.newString(stack);
                                                v398 = v214.intern();
                                                v216 = NewGlobalRef(v398);
                                                v398 = sub_46EF4360ED20(env, 83226, v216);
                                            }
                                            F7.e[43] = v398;
                                            if (((int)(NativeSupport.raw(83227, v397))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v218 = NativeSupport.newString(stack);
                                                v397 = v218.intern();
                                                v220 = NewGlobalRef(v397);
                                                v397 = sub_46EF4360ED20(env, 83227, v220);
                                            }
                                            F7.e[44] = v397;
                                            if (((int)(NativeSupport.raw(83228, v396))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v222 = NativeSupport.newString(stack);
                                                v396 = v222.intern();
                                                v224 = NewGlobalRef(v396);
                                                v396 = sub_46EF4360ED20(env, 83228, v224);
                                            }
                                            F7.e[45] = v396;
                                            if (((int)(NativeSupport.raw(83229, v395))) != 0) {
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
                                                v395 = v226.intern();
                                                v228 = NewGlobalRef(v395);
                                                v395 = sub_46EF4360ED20(env, 83229, v228);
                                            }
                                            F7.e[46] = v395;
                                            if (((int)(NativeSupport.raw(83231, v394))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v230 = NativeSupport.newString(stack);
                                                v394 = v230.intern();
                                                v232 = NewGlobalRef(v394);
                                                v394 = sub_46EF4360ED20(env, 83231, v232);
                                            }
                                            F7.e[47] = v394;
                                            if (((int)(NativeSupport.raw(83233, v393))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v234 = NativeSupport.newString(stack);
                                                v393 = v234.intern();
                                                v236 = NewGlobalRef(v393);
                                                v393 = sub_46EF4360ED20(env, 83233, v236);
                                            }
                                            F7.e[48] = v393;
                                            if (((int)(NativeSupport.raw(83234, v392))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v238 = NativeSupport.newString(stack);
                                                v392 = v238.intern();
                                                v240 = NewGlobalRef(v392);
                                                v392 = sub_46EF4360ED20(env, 83234, v240);
                                            }
                                            F7.e[49] = v392;
                                            if (((int)(NativeSupport.raw(83235, v391))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v242 = NativeSupport.newString(stack);
                                                v391 = v242.intern();
                                                v244 = NewGlobalRef(v391);
                                                v391 = sub_46EF4360ED20(env, 83235, v244);
                                            }
                                            F7.e[50] = v391;
                                            if (((int)(NativeSupport.raw(83236, v390))) != 0) {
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
                                                v246 = NativeSupport.newString(stack);
                                                v390 = v246.intern();
                                                v248 = NewGlobalRef(v390);
                                                v390 = sub_46EF4360ED20(env, 83236, v248);
                                            }
                                            F7.e[51] = v390;
                                            if (((int)(NativeSupport.raw(83237, v389))) != 0) {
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
                                                v250 = NativeSupport.newString(&0x1000650072001E);
                                                v389 = v250.intern();
                                                v252 = NewGlobalRef(v389);
                                                v389 = sub_46EF4360ED20(env, 83237, v252);
                                            }
                                            F7.e[52] = v389;
                                            if (((int)(NativeSupport.raw(83238, v388))) != 0) {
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
                                                v254 = NativeSupport.newString(&0x630068004F002F);
                                                v388 = v254.intern();
                                                v256 = NewGlobalRef(v388);
                                                v388 = sub_46EF4360ED20(env, 83238, v256);
                                            }
                                            F7.e[53] = v388;
                                            if (((int)(NativeSupport.raw(83239, v387))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v258 = NativeSupport.newString(stack);
                                                v387 = v258.intern();
                                                v260 = NewGlobalRef(v387);
                                                v387 = sub_46EF4360ED20(env, 83239, v260);
                                            }
                                            F7.e[54] = v387;
                                            if (((int)(NativeSupport.raw(83240, v386))) != 0) {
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
                                                v262 = NativeSupport.newString(stack);
                                                v386 = v262.intern();
                                                v264 = NewGlobalRef(v386);
                                                v386 = sub_46EF4360ED20(env, 83240, v264);
                                            }
                                            F7.e[55] = v386;
                                            if (((int)(NativeSupport.raw(83241, v385))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v266 = NativeSupport.newString(stack);
                                                v385 = v266.intern();
                                                v268 = NewGlobalRef(v385);
                                                v385 = sub_46EF4360ED20(env, 83241, v268);
                                            }
                                            F7.e[56] = v385;
                                            if (((int)(NativeSupport.raw(83242, v384))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v270 = NativeSupport.newString(stack);
                                                v384 = v270.intern();
                                                v272 = NewGlobalRef(v384);
                                                v384 = sub_46EF4360ED20(env, 83242, v272);
                                            }
                                            F7.e[57] = v384;
                                            if (((int)(NativeSupport.raw(83243, v383))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v274 = NativeSupport.newString(stack);
                                                v383 = v274.intern();
                                                v276 = NewGlobalRef(v383);
                                                v383 = sub_46EF4360ED20(env, 83243, v276);
                                            }
                                            F7.e[58] = v383;
                                            if (((int)(NativeSupport.raw(83244, v382))) != 0) {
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
                                                v278 = NativeSupport.newString(stack);
                                                v382 = v278.intern();
                                                v280 = NewGlobalRef(v382);
                                                v382 = sub_46EF4360ED20(env, 83244, v280);
                                            }
                                            F7.e[59] = v382;
                                            if (((int)(NativeSupport.raw(83246, v381))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v282 = NativeSupport.newString(stack);
                                                v381 = v282.intern();
                                                v284 = NewGlobalRef(v381);
                                                v381 = sub_46EF4360ED20(env, 83246, v284);
                                            }
                                            F7.e[60] = v381;
                                            if (((int)(NativeSupport.raw(83247, v380))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v286 = NativeSupport.newString(stack);
                                                v380 = v286.intern();
                                                v288 = NewGlobalRef(v380);
                                                v380 = sub_46EF4360ED20(env, 83247, v288);
                                            }
                                            F7.e[61] = v380;
                                            if (((int)(NativeSupport.raw(83249, v379))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v290 = NativeSupport.newString(stack);
                                                v379 = v290.intern();
                                                v292 = NewGlobalRef(v379);
                                                v379 = sub_46EF4360ED20(env, 83249, v292);
                                            }
                                            F7.e[62] = v379;
                                            if (((int)(NativeSupport.raw(83251, v378))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v294 = NativeSupport.newString(stack);
                                                v378 = v294.intern();
                                                v296 = NewGlobalRef(v378);
                                                v378 = sub_46EF4360ED20(env, 83251, v296);
                                            }
                                            F7.e[63] = v378;
                                            if (((int)(NativeSupport.raw(83253, v377))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v298 = NativeSupport.newString(stack);
                                                v377 = v298.intern();
                                                v300 = NewGlobalRef(v377);
                                                v377 = sub_46EF4360ED20(env, 83253, v300);
                                            }
                                            F7.e[64] = v377;
                                            if (((int)(NativeSupport.raw(83254, v376))) != 0) {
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
                                                v302 = NativeSupport.newString(stack);
                                                v376 = v302.intern();
                                                v304 = NewGlobalRef(v376);
                                                v376 = sub_46EF4360ED20(env, 83254, v304);
                                            }
                                            F7.e[65] = v376;
                                            if (((int)(NativeSupport.raw(83255, v375))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v306 = NativeSupport.newString(stack);
                                                v375 = v306.intern();
                                                v308 = NewGlobalRef(v375);
                                                v375 = sub_46EF4360ED20(env, 83255, v308);
                                            }
                                            F7.e[66] = v375;
                                            if (((int)(NativeSupport.raw(83256, v374))) != 0) {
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
                                                v310 = NativeSupport.newString(stack);
                                                v374 = v310.intern();
                                                v312 = NewGlobalRef(v374);
                                                v374 = sub_46EF4360ED20(env, 83256, v312);
                                            }
                                            F7.e[67] = v374;
                                            if (((int)(NativeSupport.raw(83257, v373))) != 0) {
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
                                                v314 = NativeSupport.newString(&0x29006B001A004D);
                                                v373 = v314.intern();
                                                v316 = NewGlobalRef(v373);
                                                v373 = sub_46EF4360ED20(env, 83257, v316);
                                            }
                                            F7.e[68] = v373;
                                            if (((int)(NativeSupport.raw(83258, v372))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v318 = NativeSupport.newString(stack);
                                                v372 = v318.intern();
                                                v320 = NewGlobalRef(v372);
                                                v372 = sub_46EF4360ED20(env, 83258, v320);
                                            }
                                            F7.e[69] = v372;
                                            if (((int)(NativeSupport.raw(83259, v371))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v322 = NativeSupport.newString(stack);
                                                v371 = v322.intern();
                                                v324 = NewGlobalRef(v371);
                                                v371 = sub_46EF4360ED20(env, 83259, v324);
                                            }
                                            F7.e[70] = v371;
                                            if (((int)(NativeSupport.raw(83260, v370))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v326 = NativeSupport.newString(stack);
                                                v370 = v326.intern();
                                                v328 = NewGlobalRef(v370);
                                                v370 = sub_46EF4360ED20(env, 83260, v328);
                                            }
                                            F7.e[71] = v370;
                                            if (((int)(NativeSupport.raw(83261, v369))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v330 = NativeSupport.newString(stack);
                                                v369 = v330.intern();
                                                v332 = NewGlobalRef(v369);
                                                v369 = sub_46EF4360ED20(env, 83261, v332);
                                            }
                                            F7.e[72] = v369;
                                            if (((int)(NativeSupport.raw(83262, v368))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v334 = NativeSupport.newString(stack);
                                                v368 = v334.intern();
                                                v336 = NewGlobalRef(v368);
                                                v368 = sub_46EF4360ED20(env, 83262, v336);
                                            }
                                            F7.e[73] = v368;
                                            if (((int)(NativeSupport.raw(83263, v367))) != 0) {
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
                                                v338 = NativeSupport.newString(stack);
                                                v367 = v338.intern();
                                                v340 = NewGlobalRef(v367);
                                                v367 = sub_46EF4360ED20(env, 83263, v340);
                                            }
                                            F7.e[74] = v367;
                                            if (((int)(NativeSupport.raw(83264, v366))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v342 = NativeSupport.newString(stack);
                                                v366 = v342.intern();
                                                v344 = NewGlobalRef(v366);
                                                v366 = sub_46EF4360ED20(env, 83264, v344);
                                            }
                                            F7.e[75] = v366;
                                            if (((int)(NativeSupport.raw(83265, v365))) != 0) {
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
                                                v346 = NativeSupport.newString(stack);
                                                v365 = v346.intern();
                                                v348 = NewGlobalRef(v365);
                                                v365 = sub_46EF4360ED20(env, 83265, v348);
                                            }
                                            F7.e[76] = v365;
                                            if (((int)(NativeSupport.raw(83269, v364))) != 0) {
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
                                                v350 = NativeSupport.newString(stack);
                                                v364 = v350.intern();
                                                v352 = NewGlobalRef(v364);
                                                v364 = sub_46EF4360ED20(env, 83269, v352);
                                            }
                                            F7.e[77] = v364;
                                            if (((int)(NativeSupport.raw(83270, v363))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v354 = NativeSupport.newString(stack);
                                                v363 = v354.intern();
                                                v356 = NewGlobalRef(v363);
                                                v363 = sub_46EF4360ED20(env, 83270, v356);
                                            }
                                            F7.e[78] = v363;
                                            if (((int)(NativeSupport.raw(83271, v362))) != 0) {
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
                                                v358 = NativeSupport.newString(stack);
                                                v362 = v358.intern();
                                                v360 = NewGlobalRef(v362);
                                                v362 = sub_46EF4360ED20(env, 83271, v360);
                                            }
                                            F7.e[79] = v362;
                                            return;
                                        }
        }
        }
                                // label LABEL_221:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v80 = NativeSupport.newString(stack);
                            v430 = v80.intern();
                            v82 = NewGlobalRef(v430);
                            v430 = sub_46EF4360ED20(env, 83194, v82);
                            if (F7.g != 0) {
                                // goto LABEL_54;
                            }
                        }
                        // goto LABEL_221;
                    }
                }
                // goto LABEL_221;
            }
        }
        // goto LABEL_221;
    }

    // native EA: 0x46ef388e02b0  ((JJ)Ljava/lang/Class;)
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

        v53 = F7.a(arg0);
        v54 = v53;
        if (F7.e == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= F7.e.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((F7.e[0] == 0) || (v15 = F7.e[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((F7.e[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (F7.class == 0) {
            // goto LABEL_41;
        }
        if (F7.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (F7.g == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, F7.class, F7.g);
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
        if (F7.class == 0) {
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
        if (F7.class == 0) {
            // goto LABEL_41;
        }
        if (F7.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, F7.class, F7.e);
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

    // native EA: 0x46ef388e0a90  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef388e0f10  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (F7.class == 0) {
            // goto LABEL_4;
        }
        if (F7.a == 0) {
            // goto LABEL_4;
        }
        v30 = F7.a(arg0);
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
                if (F7.class == 0) {
                    // goto LABEL_4;
                }
                if (F7.b == 0) {
                    // goto LABEL_4;
                }
                v30 = F7.b(v30);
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

    // native EA: 0x46ef388e12f0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (F7.class == 0) {
            // goto LABEL_4;
        }
        if (F7.a == 0) {
            // goto LABEL_4;
        }
        v150 = F7.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (F7.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (F7.e == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= F7.e.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (F7.e[0] != 0) {
            v16 = F7.e[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (F7.g == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (F7.g == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < F7.g.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (F7.g[0] != 0) {
                        v150 = F7.g[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (F7.g[0] != 0) {
                            v150 = F7.g[0].substring(v151);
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
                            if (F7.class == 0) {
                                // goto LABEL_4;
                            }
                            if (F7.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = F7.b(v150);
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
                            if (F7.g[0] != 0) {
                                v150 = F7.g[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (F7.g[0] != 0) {
                                    v150 = F7.g[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (F7.g[0] != 0) {
                                        v150 = F7.g[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = F7.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (F7.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = F7.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (F7.e == 0) {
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
                                                if (F7.e == 0) {
                                                    // goto LABEL_182;
                                                }
                                                F7.e[(int)v151] = v124;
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
                                                        if (F7.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (F7.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = F7.b(v150);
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
                                            if (F7.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = F7.g[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(83230, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 83230, v94);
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
                                                if (((int)(NativeSupport.raw(83232, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 83232, v148);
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
                                            if (F7.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = F7.g[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = F7.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (F7.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (F7.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = F7.b(&0x6E1520FC4021E);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = F7.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (F7.class == 0) {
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
        v108 = F7.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (F7.e[0] == 0) {
            // goto LABEL_182;
        }
        v150 = F7.e[0].getKey();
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

    // native EA: 0x46ef388e3300  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef388e3a80  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (F7.class == 0) {
            // goto LABEL_4;
        }
        if (F7.a == 0) {
            // goto LABEL_4;
        }
        v37 = F7.a(arg0);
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
                if (F7.class == 0) {
                    // goto LABEL_4;
                }
                if (F7.b == 0) {
                    // goto LABEL_4;
                }
                v37 = F7.b(v37);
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

    // native EA: 0x46ef388e3ee0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (F7.class == 0) {
            // goto LABEL_4;
        }
        if (F7.a == 0) {
            // goto LABEL_4;
        }
        v315 = F7.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (F7.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (F7.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= F7.e.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((F7.e[0] == 0) || (v16 = F7.e[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = F7.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (F7.e[0] != 0) {
                v315 = F7.e[0].getKey();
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
        if (F7.class == 0) {
            // goto LABEL_4;
        }
        if (F7.b == 0) {
            // goto LABEL_4;
        }
        v315 = F7.b(v315);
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
                if (F7.class == 0) {
                    // goto LABEL_4;
                }
                if (F7.b == 0) {
                    // goto LABEL_4;
                }
                v315 = F7.b(v315);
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
        if (F7.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (F7.a == 0) {
                // goto LABEL_4;
            }
            v315 = F7.a(&AbstractMap.SimpleImmutableEntry.g[0]);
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
            if (((int)(NativeSupport.raw(83245, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 83245, v105);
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
                v315 = F7.b(&0x6E1520FC4021E);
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
                            if (F7.class == 0) {
                                // goto LABEL_4;
                            }
                            if (F7.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = F7.b(v315);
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
                        if (F7.e == 0) {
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
                        if (F7.e == 0) {
                            // goto LABEL_289;
                        }
                        F7.e[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(83248, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 83248, v172);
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
                        if (((int)(NativeSupport.raw(83250, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 83250, v197);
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
                        if (F7.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = F7.e[0].getName();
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
                        if (F7.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = F7.e[0].getName();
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
                                if (((int)(NativeSupport.raw(83252, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 83252, v223);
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
                        if (F7.class == 0) {
                            // goto LABEL_4;
                        }
                        if (F7.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = F7.b(&0x6E1520FC4021E);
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
            if (F7.class == 0) {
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

    // native EA: 0x46ef388e7400  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 194)) > 0x30) || (, !(_bittest64(&0x1000020000001, (int)(v139 + 62))))) {
            if (((int)v139) != 118) {
                if (F7.class == 0) {
                    // goto LABEL_19;
                }
                if (F7.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (F7.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, F7.class, F7.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (F7.e == 0) {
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
                v139 = NativeSupport.raw(a1, F7.class, F7.e);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (F7.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, F7.class, F7.a, arg4);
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
                                    if (v139 == 216) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 251) {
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
        if (F7.class == 0) {
            // goto LABEL_19;
        }
        if (F7.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, F7.class, F7.c, arg4);
        v20 = env;
        if (F7.e == 0) {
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
        v139 = NativeSupport.raw(a1, F7.class, F7.e);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (F7.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, F7.class, F7.a, arg4);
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
                            case 242:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 223:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 194:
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
        if (((int)(NativeSupport.raw(83266, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 83266, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(83267, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 83267, v111);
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
        if (((int)(NativeSupport.raw(83268, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 83268, v114);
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

    // native EA: 0x46ef388e9250  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = F7.a(arg0);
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

    // native EA: 0x46ef388e9900  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (F7.class == 0) {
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
        if (F7.class == 0) {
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
        if (((int)(NativeSupport.raw(83272, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 83272, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(83273, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 83273, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(83274, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 83274, v79);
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
            super.<init>(v86, F7.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef388eaab0  (()V)
    // lift confidence: low
    private static void _3298779591314d172492125862082d0d() {
            long v22;
            long v26;
            long v27;
            long v31;
            long v33;
            long v39;
            long v41;
            long v42;
            long v44;
            int v46;
            long v56;
            long v62;
            long v70;
            long v73;
            long v76;
            long v79;
            long v85;
            int v86;
            long v87;
            long v89;
            long v91;
            long v93;
            long v95;
            long v97;
            long v99;
            long v101;
            int v102;
            long v108;
            long v109;
            long v111;
            long v115;
            long v116;
            long v117;
            long v119;
            long v123;
            int v129;
            long v143;
            long v149;
            long v157;
            long v160;
            long v163;
            long v166;
            long v172;
            int v173;
            long v174;
            long v176;
            long v178;
            long v180;
            long v182;
            long v184;
            long v186;
            long v188;
            long v194;
            long v197;
            long v199;
            long v206;
            long v211;
            long v220;
            long v222;
            long v228;
            long v230;
            long v235;
            long v236;
            long v240;
            long v246;
            long v249;
            long v251;
            long v258;
            long v263;
            long v272;
            long v274;
            long v280;
            long v282;
            long v287;
            long v288;
            long v292;
            long v298;
            long v301;
            long v303;
            long v310;
            long v315;
            long v324;
            long v326;
            long v332;
            long v334;
            long v339;
            long v340;
            long v344;
            long v350;
            long v353;
            long v355;
            long v362;
            long v367;
            long v376;
            long v378;
            long v384;
            long v386;
            long v391;
            long v392;
            long v396;
            long v402;
            long v405;
            long v407;
            long v414;
            long v419;
            long v428;
            long v430;
            long v436;
            long v438;
            long v443;
            long v444;
            long v448;
            long v454;
            long v457;
            long v459;
            long v466;
            long v471;
            long v480;
            long v482;
            long v488;
            long v490;
            long v495;
            long v496;
            long v500;
            long v516;
            long v519;
            byte v525;
            byte v526;
            byte v527;
            byte v535;
            byte v536;
            byte v537;
            long v541;
            long v542;
            long v543;
            long v544;
            long v545;
            long v546;
            long v562;
            int v563;
            long v565;
            int v566;
            Object[] v567 = new Object[4];
            Object[] v569 = new Object[4];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if ((Object.lookup()) == 0) {
            // goto LABEL_489;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Bk == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (F7.class == 0) {
            // goto LABEL_4;
        }
        if (F7.a == 0) {
            // goto LABEL_4;
        }
        F7.a = odd.Bk(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v541 = F7.a ^ 0xC9C5701EDAB;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (F7.e == 0) {
            // goto LABEL_4;
        }
        F7.e = new Object[(int)80];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (F7.g == 0) {
            // goto LABEL_4;
        }
        F7.g = new String[(int)80];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (F7.a == 0) {
            // goto LABEL_4;
        }
        F7.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(83275, v545))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v39 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v545 = v39.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v41 = NewGlobalRef(v545);
            v22 = sub_46EF4360ED20(env, 83275, v41);
        }
        v26 = Cipher.getInstance(v22);
        if (((int)(NativeSupport.raw(83276, v544))) != 0) {
        } else {
            __rdtsc();
            v42 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v544 = v42.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v44 = NewGlobalRef(v544);
            v27 = sub_46EF4360ED20(env, 83276, v44);
        }
        v31 = new byte[8];
        if (v31 != 0) {
            v33 = HIBYTE(F7.a);
            v516 = (int)(((int)(v33 >>> 32)) >>> 32);
            v546 = (byte)v33;
            v516 = (byte)v33;
            if ((((int)0) >= v31.length) || (((int)0) < 0)) {
                // label LABEL_492:
                // label LABEL_490:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v31, (int)0, 1, v516);
            while (1) {
                v516 = (int)((byte)(((long)(v541 << 8)) >> 56));
                if (v31 == 0) {
                    break;
                }
                if ((((int)1) >= v31.length) || (((int)1) < 0)) {
                    // goto LABEL_492;
                }
                NativeSupport.setByteArrayRegion(v31, (int)1, 1, v516);
                if (0 < 0xFF) {
                    v46 = 0 + 1;
                } else {
                    v565 = Cipher.getInstance(v22);
                    v566 = SecretKeyFactory.getInstance(v27);
                    SecretKeyFactory.getInstance(v27) = v566;
                }
                if (8 == 64) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v31 == 0) {
                        break;
                    }
                    super.<init>(v31);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if ((SecretKeyFactory.getInstance(v27)) == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v56 = new IvParameterSpec();
                    if (v56 == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v56 == 0) {
                        break;
                    }
                    super.<init>(new byte[8]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.init == 0) {
                        // goto LABEL_4;
                    }
                    if (v565 == 0) {
                        break;
                    }
                    v565.init(2, SecretKeyFactory.getInstance(v27).generateSecret(v31), v56);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v62 = new byte[8];
                    if (v62 == 0) {
                        // goto LABEL_4;
                    }
                    if (((int)0) >= v62.length) {
                        // goto LABEL_492;
                    }
                    if (((int)0) < 0) {
                        // goto LABEL_492;
                    }
                    v537 = (int)(SHIBYTE(0x9BD546ECFCE938DE));
                    NativeSupport.setByteArrayRegion(v62, (int)0, 1, v537);
                    if (((int)1) >= v62.length) {
                        // goto LABEL_492;
                    }
                    if (((int)1) < 0) {
                        // goto LABEL_492;
                    }
                    v536 = (int)(SBYTE6(0x9BD546ECFCE938DE));
                    NativeSupport.setByteArrayRegion(v62, (int)1, 1, v536);
                    if (((int)2) >= v62.length) {
                        // goto LABEL_492;
                    }
                    if (((int)2) < 0) {
                        // goto LABEL_492;
                    }
                    v535 = (int)(SBYTE5(0x9BD546ECFCE938DE));
                    NativeSupport.setByteArrayRegion(v62, (int)2, 1, v535);
                    v70 = (int)(0x9BD546ECFCE938DE >>> 32);
                    v70 = SBYTE4(0x9BD546ECFCE938DE);
                    if (((int)3) >= v62.length) {
                        // goto LABEL_492;
                    }
                    if (((int)3) < 0) {
                        // goto LABEL_492;
                    }
                    NativeSupport.setByteArrayRegion(v62, (int)3, 1, v70);
                    v73 = 0x9BD546ECFCE938DE >> 24;
                    v73 = SBYTE3(0x9BD546ECFCE938DE);
                    if (((int)4) >= v62.length) {
                        // goto LABEL_492;
                    }
                    if (((int)4) < 0) {
                        // goto LABEL_492;
                    }
                    NativeSupport.setByteArrayRegion(v62, (int)4, 1, v73);
                    v76 = 0x9BD546ECFCE938DE >> 16;
                    v76 = SBYTE2(0x9BD546ECFCE938DE);
                    if (((int)5) >= v62.length) {
                        // goto LABEL_492;
                    }
                    if (((int)5) < 0) {
                        // goto LABEL_492;
                    }
                    NativeSupport.setByteArrayRegion(v62, (int)5, 1, v76);
                    v79 = 0x9BD546ECFCE938DE >> 8;
                    v79 = SBYTE1(0x9BD546ECFCE938DE);
                    if (((int)6) >= v62.length) {
                        // goto LABEL_492;
                    }
                    if (((int)6) < 0) {
                        // goto LABEL_492;
                    }
                    NativeSupport.setByteArrayRegion(v62, (int)6, 1, v79);
                    if ((((int)7) >= v62.length) || (((int)7) < 0)) {
                        // goto LABEL_492;
                    }
                    NativeSupport.setByteArrayRegion(v62, (int)7, 1, &0x9BD546ECFCE938DE);
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.doFinal == 0) {
                        // goto LABEL_4;
                    }
                    if (v26 == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v85 = v26.doFinal(v62);
                    if ((v26.doFinal(v62)) == 0) {
                        break;
                    }
                    v86 = v26.doFinal(v62).length;
                    if (((int)0) >= v86) {
                        // goto LABEL_492;
                    }
                    if (((int)0) < 0) {
                        // goto LABEL_492;
                    }
                    v87 = GetPrimitiveArrayCritical(v85, 0);
                    ReleasePrimitiveArrayCritical(v85, v87, 2);
                    if (((int)1) >= v85.length) {
                        // goto LABEL_492;
                    }
                    if (((int)1) < 0) {
                        // goto LABEL_492;
                    }
                    v89 = GetPrimitiveArrayCritical(v85, 0);
                    ReleasePrimitiveArrayCritical(v85, v89, 2);
                    if (((int)2) >= v85.length) {
                        // goto LABEL_492;
                    }
                    if (((int)2) < 0) {
                        // goto LABEL_492;
                    }
                    v91 = GetPrimitiveArrayCritical(v85, 0);
                    ReleasePrimitiveArrayCritical(v85, v91, 2);
                    if (((int)3) >= v85.length) {
                        // goto LABEL_492;
                    }
                    if (((int)3) < 0) {
                        // goto LABEL_492;
                    }
                    v93 = GetPrimitiveArrayCritical(v85, 0);
                    ReleasePrimitiveArrayCritical(v85, v93, 2);
                    if (((int)4) >= v85.length) {
                        // goto LABEL_492;
                    }
                    if (((int)4) < 0) {
                        // goto LABEL_492;
                    }
                    v95 = GetPrimitiveArrayCritical(v85, 0);
                    ReleasePrimitiveArrayCritical(v85, v95, 2);
                    if (((int)5) >= v85.length) {
                        // goto LABEL_492;
                    }
                    if (((int)5) < 0) {
                        // goto LABEL_492;
                    }
                    v97 = GetPrimitiveArrayCritical(v85, 0);
                    ReleasePrimitiveArrayCritical(v85, v97, 2);
                    if (((int)6) >= v85.length) {
                        // goto LABEL_492;
                    }
                    if (((int)6) < 0) {
                        // goto LABEL_492;
                    }
                    v99 = GetPrimitiveArrayCritical(v85, 0);
                    ReleasePrimitiveArrayCritical(v85, v99, 2);
                    if ((((int)7) >= v85.length) || (((int)7) < 0)) {
                        // goto LABEL_492;
                    }
                    v101 = GetPrimitiveArrayCritical(v85, 0);
                    ReleasePrimitiveArrayCritical(v85, v101, 2);
                    if (0 == 255) {
                    } else {
                        v102 = 0 + 1;
                    }
                    if (F7.class == 0) {
                        // goto LABEL_4;
                    }
                    if (F7.c == 0) {
                        // goto LABEL_4;
                    }
                    F7.c = 0x9BD546ECFCE938DE;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)(NativeSupport.raw(83278, v543))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v109 = NativeSupport.newString(stack);
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v543 = v109.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v111 = NewGlobalRef(v543);
                        v108 = sub_46EF4360ED20(env, 83278, v111);
                    }
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Cipher.getInstance == 0) {
                        // goto LABEL_4;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v115 = Cipher.getInstance(v108);
                    if (((int)(NativeSupport.raw(83279, v542))) != 0) {
                    } else {
                        __rdtsc();
                        v117 = NativeSupport.newString(&4522052);
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v542 = v117.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v119 = NewGlobalRef(v542);
                        v116 = sub_46EF4360ED20(env, 83279, v119);
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.getInstance == 0) {
                        // goto LABEL_4;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v123 = new byte[8];
                    if (v123 == 0) {
                        // goto LABEL_4;
                    }
                    v516 = __PAIR64__((int)(v33 >>> 32), v546);
                    if ((((int)0) >= v123.length) || (((int)0) < 0)) {
                        // goto LABEL_492;
                    }
                    NativeSupport.setByteArrayRegion(v123, (int)0, 1, v516);
                    while (1) {
                        v516 = (int)((byte)(((long)(v541 << 8)) >> 56));
                        if (v123 == 0) {
                            // goto LABEL_489;
                        }
                        if ((((int)1) >= v123.length) || (((int)1) < 0)) {
                            // goto LABEL_492;
                        }
                        NativeSupport.setByteArrayRegion(v123, (int)1, 1, v516);
                        if (v102 >= 0xFF) {
                            v562 = Cipher.getInstance(v108);
                            v563 = SecretKeyFactory.getInstance(v116);
                            SecretKeyFactory.getInstance(v116) = v563;
                        } else {
                            ++v129;
                        }
                        if (8 == 64) {
                            if (v123 == 0) {
                                // goto LABEL_489;
                            }
                            super.<init>(v123);
                            if ((SecretKeyFactory.getInstance(v116)) == 0) {
                                // goto LABEL_489;
                            }
                            v143 = new IvParameterSpec();
                            if (v143 != 0) {
                                if (v143 == 0) {
                                    // goto LABEL_489;
                                }
                                super.<init>(new byte[8]);
                                if (v562 == 0) {
                                    // goto LABEL_489;
                                }
                                v562.init(2, SecretKeyFactory.getInstance(v116).generateSecret(v123), v143);
                                v149 = new byte[8];
                                if (v149 != 0) {
                                    if (((int)0) >= v149.length) {
                                        // goto LABEL_492;
                                    }
                                    if (((int)0) < 0) {
                                        // goto LABEL_492;
                                    }
                                    v527 = (int)(SHIBYTE(0x5B34B1045A5F3747));
                                    NativeSupport.setByteArrayRegion(v149, (int)0, 1, v527);
                                    if (((int)1) >= v149.length) {
                                        // goto LABEL_492;
                                    }
                                    if (((int)1) < 0) {
                                        // goto LABEL_492;
                                    }
                                    v526 = (int)(SBYTE6(0x5B34B1045A5F3747));
                                    NativeSupport.setByteArrayRegion(v149, (int)1, 1, v526);
                                    if (((int)2) >= v149.length) {
                                        // goto LABEL_492;
                                    }
                                    if (((int)2) < 0) {
                                        // goto LABEL_492;
                                    }
                                    v525 = (int)(SBYTE5(0x5B34B1045A5F3747));
                                    NativeSupport.setByteArrayRegion(v149, (int)2, 1, v525);
                                    v157 = (int)(0x5B34B1045A5F3747 >>> 32);
                                    v157 = SBYTE4(0x5B34B1045A5F3747);
                                    if (((int)3) >= v149.length) {
                                        // goto LABEL_492;
                                    }
                                    if (((int)3) < 0) {
                                        // goto LABEL_492;
                                    }
                                    NativeSupport.setByteArrayRegion(v149, (int)3, 1, v157);
                                    v160 = 0x5B34B1045A5F3747 >> 24;
                                    v160 = SBYTE3(0x5B34B1045A5F3747);
                                    if (((int)4) >= v149.length) {
                                        // goto LABEL_492;
                                    }
                                    if (((int)4) < 0) {
                                        // goto LABEL_492;
                                    }
                                    NativeSupport.setByteArrayRegion(v149, (int)4, 1, v160);
                                    v163 = 0x5B34B1045A5F3747 >> 16;
                                    v163 = SBYTE2(0x5B34B1045A5F3747);
                                    if (((int)5) >= v149.length) {
                                        // goto LABEL_492;
                                    }
                                    if (((int)5) < 0) {
                                        // goto LABEL_492;
                                    }
                                    NativeSupport.setByteArrayRegion(v149, (int)5, 1, v163);
                                    v166 = 0x5B34B1045A5F3747 >> 8;
                                    v166 = SBYTE1(0x5B34B1045A5F3747);
                                    if (((int)6) >= v149.length) {
                                        // goto LABEL_492;
                                    }
                                    if (((int)6) < 0) {
                                        // goto LABEL_492;
                                    }
                                    NativeSupport.setByteArrayRegion(v149, (int)6, 1, v166);
                                    if ((((int)7) >= v149.length) || (((int)7) < 0)) {
                                        // goto LABEL_492;
                                    }
                                    NativeSupport.setByteArrayRegion(v149, (int)7, 1, &0x5B34B1045A5F3747);
                                    if (v115 == 0) {
                                        // goto LABEL_489;
                                    }
                                    v172 = v115.doFinal(v149);
                                    if ((v115.doFinal(v149)) == 0) {
                                        // goto LABEL_489;
                                    }
                                    v173 = v115.doFinal(v149).length;
                                    if (((int)0) >= v173) {
                                        // goto LABEL_492;
                                    }
                                    if (((int)0) < 0) {
                                        // goto LABEL_492;
                                    }
                                    v174 = GetPrimitiveArrayCritical(v172, 0);
                                    ReleasePrimitiveArrayCritical(v172, v174, 2);
                                    if (((int)1) >= v172.length) {
                                        // goto LABEL_492;
                                    }
                                    if (((int)1) < 0) {
                                        // goto LABEL_492;
                                    }
                                    v176 = GetPrimitiveArrayCritical(v172, 0);
                                    ReleasePrimitiveArrayCritical(v172, v176, 2);
                                    if (((int)2) >= v172.length) {
                                        // goto LABEL_492;
                                    }
                                    if (((int)2) < 0) {
                                        // goto LABEL_492;
                                    }
                                    v178 = GetPrimitiveArrayCritical(v172, 0);
                                    ReleasePrimitiveArrayCritical(v172, v178, 2);
                                    if (((int)3) >= v172.length) {
                                        // goto LABEL_492;
                                    }
                                    if (((int)3) < 0) {
                                        // goto LABEL_492;
                                    }
                                    v180 = GetPrimitiveArrayCritical(v172, 0);
                                    ReleasePrimitiveArrayCritical(v172, v180, 2);
                                    if (((int)4) >= v172.length) {
                                        // goto LABEL_492;
                                    }
                                    if (((int)4) < 0) {
                                        // goto LABEL_492;
                                    }
                                    v182 = GetPrimitiveArrayCritical(v172, 0);
                                    ReleasePrimitiveArrayCritical(v172, v182, 2);
                                    if (((int)5) >= v172.length) {
                                        // goto LABEL_492;
                                    }
                                    if (((int)5) < 0) {
                                        // goto LABEL_492;
                                    }
                                    v184 = GetPrimitiveArrayCritical(v172, 0);
                                    ReleasePrimitiveArrayCritical(v172, v184, 2);
                                    if (((int)6) >= v172.length) {
                                        // goto LABEL_492;
                                    }
                                    if (((int)6) < 0) {
                                        // goto LABEL_492;
                                    }
                                    v186 = GetPrimitiveArrayCritical(v172, 0);
                                    ReleasePrimitiveArrayCritical(v172, v186, 2);
                                    if ((((int)7) >= v172.length) || (((int)7) < 0)) {
                                        // goto LABEL_492;
                                    }
                                    v188 = GetPrimitiveArrayCritical(v172, 0);
                                    ReleasePrimitiveArrayCritical(v172, v188, 2);
                                    if ((0 - 255) <= 0xFFFFFEFF) {
                                    }
                                    F7.d = 0x5B34B1045A5F3747;
                                    v194 = new mz();
                                    if (v194 != 0) {
                                        if (v194 == 0) {
                                            // goto LABEL_489;
                                        }
                                        super.<init>(0, 0x4034000000000000, 0);
                                        if (((int)(NativeSupport.raw(83284, v519))) == 0) {
                                            if (Object.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (lookup == 0) {
                                                // goto LABEL_4;
                                            }
                                            v197 = Object.lookup();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            // goto LABEL_4;
                                            if (Class.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v199 = new Class[3];
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v199[0] = MethodHandles.Lookup.class;
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v199[1] = String.class;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v199[2] = MethodType.class;
                                            if (MethodType.methodType == 0) {
                                                // goto LABEL_4;
                                            }
                                            v206 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            // goto LABEL_4;
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.findStatic == 0) {
                                                // goto LABEL_4;
                                            }
                                            v197.findStatic();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            // goto LABEL_4;
                                            if (Class.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v211 = new Class[3];
                                            if (Object.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v211[0] = Object.class;
                                            if (Long.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (Long.TYPE == 0) {
                                                // goto LABEL_4;
                                            }
                                            v211[1] = Long.TYPE;
                                            v211[2] = Long.TYPE;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v220 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (Object.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v222 = new Object[3];
                                            v222[0] = v197;
                                            v222[1] = "\u00d8";
                                            v222[2] = v220;
                                            if (InternalUtil.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                // goto LABEL_4;
                                            }
                                            v519 = InternalUtil.invokeMethodHandle();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (InternalUtil.spreadOf == 0) {
                                                // goto LABEL_4;
                                            }
                                            v519 = InternalUtil.spreadOf();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v228 = NewGlobalRef(v519);
                                            v519 = sub_46EF4360ED20(env, 83284, v228);
                                        }
                                        v230 = new Object[3];
                                        v230[0] = v194;
                                        v235 = Long.valueOf();
                                        v230[1] = v235;
                                        v236 = Long.valueOf();
                                        v230[2] = v236;
                                        v240 = InternalUtil.invokeSpread();
                                        F7.b = v240;
                                        v246 = new mz();
                                        if (v246 != 0) {
                                            if (v246 == 0) {
                                                // goto LABEL_489;
                                            }
                                            super.<init>(0, 0xC034000000000000, 0);
                                            if (((int)(NativeSupport.raw(83289, v519))) == 0) {
                                                if (Object.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (lookup == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v249 = Object.lookup();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (Class.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v251 = new Class[3];
                                                if (MethodHandles.Lookup.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v251[0] = MethodHandles.Lookup.class;
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v251[1] = String.class;
                                                if (MethodType.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v251[2] = MethodType.class;
                                                if (MethodType.methodType == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v258 = MethodType.methodType();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (MethodHandles.Lookup.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.findStatic == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v249.findStatic();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (Class.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v263 = new Class[3];
                                                if (Object.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v263[0] = Object.class;
                                                if (Long.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Long.TYPE == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v263[1] = Long.TYPE;
                                                v263[2] = Long.TYPE;
                                                if (MethodType.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v272 = MethodType.methodType();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (Object.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v274 = new Object[3];
                                                v274[0] = v249;
                                                v274[1] = "\u00d8";
                                                v274[2] = v272;
                                                if (InternalUtil.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v519 = InternalUtil.invokeMethodHandle();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (InternalUtil.spreadOf == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v519 = InternalUtil.spreadOf();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v280 = NewGlobalRef(v519);
                                                v519 = sub_46EF4360ED20(env, 83289, v280);
                                            }
                                            v282 = new Object[3];
                                            v282[0] = v246;
                                            v287 = Long.valueOf();
                                            v282[1] = v287;
                                            v288 = Long.valueOf();
                                            v282[2] = v288;
                                            v292 = InternalUtil.invokeSpread();
                                            F7.F = v292;
                                            v298 = new mz();
                                            if (v298 != 0) {
                                                0xC034000000000000 = 0;
                                                if (v298 == 0) {
                                                    // goto LABEL_489;
                                                }
                                                super.<init>(0x4034000000000000, 0xC034000000000000, 0);
                                                if (((int)(NativeSupport.raw(83292, v519))) == 0) {
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (lookup == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v301 = Object.lookup();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v303 = new Class[3];
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v303[0] = MethodHandles.Lookup.class;
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v303[1] = String.class;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v303[2] = MethodType.class;
                                                    if (MethodType.methodType == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v310 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.findStatic == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v301.findStatic();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v315 = new Class[3];
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v315[0] = Object.class;
                                                    if (Long.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Long.TYPE == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v315[1] = Long.TYPE;
                                                    v315[2] = Long.TYPE;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v324 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v326 = new Object[3];
                                                    v326[0] = v301;
                                                    v326[1] = "\u00d8";
                                                    v326[2] = v324;
                                                    if (InternalUtil.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v519 = InternalUtil.invokeMethodHandle();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.spreadOf == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v519 = InternalUtil.spreadOf();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v332 = NewGlobalRef(v519);
                                                    v519 = sub_46EF4360ED20(env, 83292, v332);
                                                }
                                                v334 = new Object[3];
                                                v334[0] = v298;
                                                v339 = Long.valueOf();
                                                v334[1] = v339;
                                                v340 = Long.valueOf();
                                                v334[2] = v340;
                                                v344 = InternalUtil.invokeSpread();
                                                F7.f = v344;
                                                v350 = new mz();
                                                if (v350 != 0) {
                                                    0xC034000000000000 = 0;
                                                    if (v350 == 0) {
                                                        // goto LABEL_489;
                                                    }
                                                    super.<init>(0xC034000000000000, 0xC034000000000000, 0);
                                                    if (((int)(NativeSupport.raw(83295, v519))) == 0) {
                                                        if (Object.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (lookup == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v353 = Object.lookup();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        // goto LABEL_4;
                                                        if (Class.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v355 = new Class[3];
                                                        if (MethodHandles.Lookup.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v355[0] = MethodHandles.Lookup.class;
                                                        if (String.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v355[1] = String.class;
                                                        if (MethodType.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v355[2] = MethodType.class;
                                                        if (MethodType.methodType == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v362 = MethodType.methodType();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        // goto LABEL_4;
                                                        if (MethodHandles.Lookup.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (self.findStatic == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v353.findStatic();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        // goto LABEL_4;
                                                        if (Class.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v367 = new Class[3];
                                                        if (Object.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v367[0] = Object.class;
                                                        if (Long.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Long.TYPE == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v367[1] = Long.TYPE;
                                                        v367[2] = Long.TYPE;
                                                        if (MethodType.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v376 = MethodType.methodType();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Object.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v378 = new Object[3];
                                                        v378[0] = v353;
                                                        v378[1] = "\u00d8";
                                                        v378[2] = v376;
                                                        if (InternalUtil.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (InternalUtil.invokeMethodHandle == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v519 = InternalUtil.invokeMethodHandle();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (InternalUtil.spreadOf == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v519 = InternalUtil.spreadOf();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v384 = NewGlobalRef(v519);
                                                        v519 = sub_46EF4360ED20(env, 83295, v384);
                                                    }
                                                    v386 = new Object[3];
                                                    v386[0] = v350;
                                                    v391 = Long.valueOf();
                                                    v386[1] = v391;
                                                    v392 = Long.valueOf();
                                                    v386[2] = v392;
                                                    v396 = InternalUtil.invokeSpread();
                                                    F7.C = v396;
                                                    v402 = new mz();
                                                    if (v402 != 0) {
                                                        v541 = 0;
                                                        if (v402 == 0) {
                                                            // goto LABEL_489;
                                                        }
                                                        super.<init>(v541, 0xC034000000000000, 0x4034000000000000);
                                                        if (((int)(NativeSupport.raw(83299, v519))) == 0) {
                                                            if (Object.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (lookup == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v405 = Object.lookup();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            // goto LABEL_4;
                                                            if (Class.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v407 = new Class[3];
                                                            if (MethodHandles.Lookup.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v407[0] = MethodHandles.Lookup.class;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v407[1] = String.class;
                                                            if (MethodType.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v407[2] = MethodType.class;
                                                            if (MethodType.methodType == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v414 = MethodType.methodType();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            // goto LABEL_4;
                                                            if (MethodHandles.Lookup.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.findStatic == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v405.findStatic();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            // goto LABEL_4;
                                                            if (Class.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v419 = new Class[3];
                                                            if (Object.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v419[0] = Object.class;
                                                            if (Long.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (Long.TYPE == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v419[1] = Long.TYPE;
                                                            v419[2] = Long.TYPE;
                                                            if (MethodType.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v428 = MethodType.methodType();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (Object.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v430 = new Object[3];
                                                            v430[0] = v405;
                                                            v430[1] = "\u00d8";
                                                            v430[2] = v428;
                                                            if (InternalUtil.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v519 = InternalUtil.invokeMethodHandle();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (InternalUtil.spreadOf == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v519 = InternalUtil.spreadOf();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v436 = NewGlobalRef(v519);
                                                            v519 = sub_46EF4360ED20(env, 83299, v436);
                                                        }
                                                        v438 = new Object[3];
                                                        v438[0] = v402;
                                                        v443 = Long.valueOf();
                                                        v438[1] = v443;
                                                        v444 = Long.valueOf();
                                                        v438[2] = v444;
                                                        v448 = InternalUtil.invokeSpread();
                                                        F7.M = v448;
                                                        v454 = new mz();
                                                        if (v454 != 0) {
                                                            v541 = 0;
                                                            if (v454 == 0) {
                                                                // goto LABEL_489;
                                                            }
                                                            super.<init>(v541, 0xC034000000000000, 0xC034000000000000);
                                                            if (((int)(NativeSupport.raw(83302, v519))) == 0) {
                                                                if (Object.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (lookup == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v457 = Object.lookup();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                // goto LABEL_4;
                                                                if (Class.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v459 = new Class[3];
                                                                if (MethodHandles.Lookup.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v459[0] = MethodHandles.Lookup.class;
                                                                if (String.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v459[1] = String.class;
                                                                if (MethodType.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v459[2] = MethodType.class;
                                                                if (MethodType.methodType == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v466 = MethodType.methodType();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                // goto LABEL_4;
                                                                if (MethodHandles.Lookup.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.findStatic == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v457.findStatic();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                // goto LABEL_4;
                                                                if (Class.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v471 = new Class[3];
                                                                if (Object.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v471[0] = Object.class;
                                                                if (Long.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (Long.TYPE == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v471[1] = Long.TYPE;
                                                                v471[2] = Long.TYPE;
                                                                if (MethodType.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v480 = MethodType.methodType();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (Object.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v482 = new Object[3];
                                                                v482[0] = v457;
                                                                v482[1] = "\u00d8";
                                                                v482[2] = v480;
                                                                if (InternalUtil.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v519 = InternalUtil.invokeMethodHandle();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (InternalUtil.spreadOf == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v519 = InternalUtil.spreadOf();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v488 = NewGlobalRef(v519);
                                                                v519 = sub_46EF4360ED20(env, 83302, v488);
                                                            }
                                                            v490 = new Object[3];
                                                            v490[0] = v454;
                                                            v495 = Long.valueOf();
                                                            v490[1] = v495;
                                                            v496 = Long.valueOf();
                                                            v490[2] = v496;
                                                            v500 = InternalUtil.invokeSpread();
                                                            F7.w = v500;
                                                        }
                                                    }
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
            }
            // label LABEL_489:
            // goto LABEL_490;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
