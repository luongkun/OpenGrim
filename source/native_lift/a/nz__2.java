package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/nz
public class nz {

    private static int p; // I
     HO t; // La/HO;
     HO k; // La/HO;
     LA e; // La/LA;
     Lu I; // La/Lu;
     HO F; // La/HO;
     HO D; // La/HO;
     L2 G; // La/L2;
     LA T; // La/LA;
     L2 S; // La/L2;
     LA B; // La/LA;
    private StringBuilder f; // Ljava/lang/StringBuilder;
    private String Z; // Ljava/lang/String;
    private String c; // Ljava/lang/String;
    private long q; // J
    private String g; // Ljava/lang/String;
    private _N K; // La/_N;
    private yR E; // La/yR;
    private boolean u; // Z
    private static boolean Q; // Z
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map h; // Ljava/util/Map;
    private static long i; // J
    private static Object[] j; // [Ljava/lang/Object;
    private static String[] l; // [Ljava/lang/String;

    public nz(Uj arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3d60b520  ((La/Bt;Ljava/lang/CharSequence;)V)
    // lift confidence: medium
    public void C(Bt arg0, CharSequence arg1) {
            long v15;
            long v21;
            long v22;
            long v30;
            long v36;
            long v37;
            long v44;
            long v50;
            long v56;
            long v59;
            long v68;
            long v70;
            long v76;
            long v79;
            long v81;
            long v87;
            long v95;
            long v103;
            long v106;
            long v108;
            long v114;
            long v120;
            long v122;
            long v123;

        if (((int)(NativeSupport.raw(26496, v120))) == 0) {
            v123 = Object.lookup();
            return;
            v44 = new Class[3];
            v44[0] = MethodHandles.Lookup.class;
            v44[1] = String.class;
            v44[2] = MethodType.class;
            v50 = MethodType.methodType();
            return;
            v122 = v123.findStatic();
            v56 = new Class[4];
            v56[0] = Object.class;
            v59 = env;
            NativeSupport.raw(a1, v56, 1, Object.class);
            v56[2] = Long.TYPE;
            v56[3] = Long.TYPE;
            v68 = MethodType.methodType();
            v70 = new Object[3];
            v70[0] = v123;
            v70[1] = "P";
            v70[2] = v68;
            v120 = InternalUtil.invokeMethodHandle();
            v120 = InternalUtil.spreadOf();
            v76 = NewGlobalRef(v120);
            v120 = sub_46EF4360ED20(a1, 26496, v76);
        }
        v15 = new Object[4];
        v15[0] = self.S;
        v15[1] = arg0;
        v21 = Long.valueOf();
        v15[2] = v21;
        v22 = Long.valueOf();
        v15[3] = v22;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(26498, v120))) == 0) {
            v79 = Object.lookup();
            return;
            v81 = new Class[3];
            v81[0] = MethodHandles.Lookup.class;
            v81[1] = String.class;
            v81[2] = MethodType.class;
            v87 = MethodType.methodType();
            return;
            v79.findStatic();
            v95 = new Class[4];
            v95[0] = Object.class;
            v95[1] = Object.class;
            v103 = GetStaticObjectField(Long.class);
            v95[2] = v103;
            v95[3] = Long.TYPE;
            v106 = MethodType.methodType();
            v108 = new Object[3];
            v108[0] = v79;
            v108[1] = "P";
            v108[2] = v106;
            v120 = InternalUtil.invokeMethodHandle();
            v120 = InternalUtil.spreadOf();
            v114 = NewGlobalRef(v120);
            v120 = sub_46EF4360ED20(a1, 26498, v114);
        }
        v30 = new Object[4];
        v30[0] = self.B;
        v30[1] = arg1;
        v36 = Long.valueOf();
        v30[2] = v36;
        v37 = Long.valueOf();
        v30[3] = v37;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3d60c9b0  ((Z)V)
    // lift confidence: low
    public void c(boolean arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v26;
            long v30;
            long v35;
            long v36;
            long v41;
            long v43;
            long v47;
            long v51;
            long v55;
            long v58;
            long v60;
            long v63;
            long v68;
            long v75;
            long v81;
            long v84;
            long v86;
            long v92;
            long v95;
            long v97;
            long v100;
            long v105;
            long v114;
            long v117;
            long v129;
            long v131;
            long v137;
            long v138;
            long v140;
            long v141;
            long v143;
            long v146;
            long v151;
            long v152;
            long v156;
            long v158;
            long v160;
            long v167;
            long v172;
            long v181;
            long v183;
            long v189;
            long v191;
            long v195;
            long v199;
            long v204;
            long v208;
            long v213;
            long v214;
            long v219;
            long v221;
            long v223;
            long v230;
            long v239;
            long v246;
            long v248;
            long v254;
            long v256;
            long v258;
            long v265;
            long v273;
            long v284;
            long v287;
            long v289;
            long v295;
            long v297;
            long v299;
            long v306;
            long v315;
            long v322;
            long v324;
            long v330;
            long v332;
            long v334;
            long v336;
            long v338;
            long v345;
            long v353;
            long v363;
            long v365;
            long v371;
            long v373;
            long v378;
            long v379;
            long v386;
            long v388;
            long v390;
            long v393;
            long v394;
            long v396;
            long v399;
            long v400;
            long v402;
            long v410;
            long v412;
            long v419;
            long v427;
            long v440;
            long v442;
            long v448;
            long v450;
            long v454;
            long v459;
            long v460;
            long v465;
            long v467;
            long v474;
            long v482;
            long v491;
            long v493;
            long v497;
            long v499;
            long v504;
            long v505;
            long v521;
            long v522;
            long v523;
            long v524;
            long v525;
            long v528;
            long v530;
            long v531;
            long v532;
            long v533;

        v10 = nz.a ^ 0x1DCD86BA48CC;
        if (((int)(NativeSupport.raw(26497, v521))) == 0) {
            v58 = Object.lookup();
            return;
            v60 = new Class[3];
            v63 = env;
            NativeSupport.raw(a1, v60, 0, MethodHandles.Lookup.class);
            v60[1] = String.class;
            v60[2] = MethodType.class;
            v68 = MethodType.methodType();
            v58.findStatic();
            v75 = new Class[2];
            v81 = GetStaticObjectField(Long.class);
            v75[0] = v81;
            v75[1] = Long.TYPE;
            v84 = MethodType.methodType();
            v86 = new Object[3];
            v86[0] = v58;
            v86[1] = "\u00aa";
            v86[2] = v84;
            v521 = InternalUtil.invokeMethodHandle();
            v521 = InternalUtil.spreadOf();
            v92 = NewGlobalRef(v521);
            v521 = sub_46EF4360ED20(a1, 26497, v92);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v523 = (int)(v22.booleanValue());
        if (self == 0) {
        }
        v525 = arg0;
        if (((int)(NativeSupport.raw(26499, v521))) == 0) {
            v95 = Object.lookup();
            return;
            v97 = new Class[3];
            v100 = env;
            NativeSupport.raw(a1, v97, 0, MethodHandles.Lookup.class);
            v97[1] = String.class;
            v97[2] = MethodType.class;
            v105 = MethodType.methodType();
            v95.findStatic();
            v114 = new Class[4];
            v117 = env;
            NativeSupport.raw(a1, v114, 0, Object.class);
            v114[1] = Boolean.TYPE;
            v114[2] = Long.TYPE;
            v114[3] = Long.TYPE;
            v129 = MethodType.methodType();
            v131 = new Object[3];
            v131[0] = v95;
            v131[1] = "P";
            v131[2] = v129;
            v521 = InternalUtil.invokeMethodHandle();
            v521 = InternalUtil.spreadOf();
            v137 = NewGlobalRef(v521);
            v521 = sub_46EF4360ED20(a1, 26499, v137);
        }
        v26 = new Object[4];
        v26[0] = self.k;
        v30 = Boolean.valueOf();
        v26[1] = v30;
        v35 = Long.valueOf();
        v26[2] = v35;
        v36 = Long.valueOf();
        v26[3] = v36;
        InternalUtil.invokeSpread();
        if (self == 0) {
            v140 = env;
            if (NullPointerException.class == 0) {
                v138 = NativeSupport.raw(a1);
                // label LABEL_122:
                v143 = env;
                if ((NativeSupport.raw(a1, v138, Pl.class)) != 0) {
                    // goto LABEL_124;
                }
                // label LABEL_137:
                Throw(v138);
                return;
                // label LABEL_136:
                NativeSupport.raw(a1);
                // goto LABEL_137;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_118:
                v141 = NativeSupport.exceptionOccurred();
                v143 = env;
                if ((NativeSupport.raw(a1, v141, Pl.class)) == 0) {
                    // goto LABEL_137;
                }
                // label LABEL_124:
                if (((int)(NativeSupport.raw(26500, v521))) == 0) {
                    v158 = Object.lookup();
                    return;
                    v160 = new Class[3];
                    v160[0] = MethodHandles.Lookup.class;
                    v160[1] = String.class;
                    v160[2] = MethodType.class;
                    v167 = MethodType.methodType();
                    return;
                    v158.findStatic();
                    return;
                    v172 = new Class[3];
                    v172[0] = Object.class;
                    v172[1] = Long.TYPE;
                    v172[2] = Long.TYPE;
                    v181 = MethodType.methodType();
                    v183 = new Object[3];
                    v183[0] = v158;
                    v183[1] = "\u00aa";
                    v183[2] = v181;
                    v521 = InternalUtil.invokeMethodHandle();
                    v521 = InternalUtil.spreadOf();
                    v189 = NewGlobalRef(v521);
                    v521 = sub_46EF4360ED20(a1, 26500, v189);
                }
                v146 = new Object[3];
                v146[0] = v141;
                v151 = Long.valueOf();
                v146[1] = v151;
                v152 = Long.valueOf();
                v146[2] = v152;
                v156 = InternalUtil.invokeSpread();
                if (v156 != 0) {
                    Throw();
                    return;
                }
                // goto LABEL_345;
                // goto LABEL_136;
            }
        }
        v138 = NativeSupport.exceptionOccurred();
        // goto LABEL_122;
        v523 = NativeSupport.getField(v156, v41);
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        v524 = arg0;
        if (v523 != 0) {
            if (arg0 != 0) {
                v524 = 4162;
                v525 = nz.a ^ 0x587ED24C0852DCCE;
                if (((int)(NativeSupport.raw(26502, v521))) == 0) {
                    v221 = Object.lookup();
                    return;
                    v223 = new Class[3];
                    v223[0] = MethodHandles.Lookup.class;
                    v223[1] = String.class;
                    v223[2] = MethodType.class;
                    v230 = MethodType.methodType();
                    return;
                    v221.findStatic();
                    v239 = new Class[2];
                    v239[0] = Integer.TYPE;
                    v239[1] = Long.TYPE;
                    v246 = MethodType.methodType();
                    v248 = new Object[3];
                    v248[0] = v221;
                    v248[1] = "a";
                    v248[2] = v246;
                    v521 = InternalUtil.invokeMethodHandle();
                    v521 = InternalUtil.spreadOf();
                    v254 = NewGlobalRef(v521);
                    v521 = sub_46EF4360ED20(a1, 26502, v254);
                }
                v43 = new Object[2];
                v47 = Integer.valueOf();
                v43[0] = v47;
                v51 = Long.valueOf();
                v43[1] = v51;
                v55 = InternalUtil.invokeSpread();
            } else {
                v524 = 26658;
                v525 = nz.a ^ 0x6847F4926CC724A6;
                if (((int)(NativeSupport.raw(26503, v521))) == 0) {
                    v297 = Object.lookup();
                    return;
                    v299 = new Class[3];
                    v299[0] = MethodHandles.Lookup.class;
                    v299[1] = String.class;
                    v299[2] = MethodType.class;
                    v306 = MethodType.methodType();
                    return;
                    v297.findStatic();
                    v315 = new Class[2];
                    v315[0] = Integer.TYPE;
                    v315[1] = Long.TYPE;
                    v322 = MethodType.methodType();
                    v324 = new Object[3];
                    v324[0] = v297;
                    v324[1] = "a";
                    v324[2] = v322;
                    v521 = InternalUtil.invokeMethodHandle();
                    v521 = InternalUtil.spreadOf();
                    v330 = NewGlobalRef(v521);
                    v521 = sub_46EF4360ED20(a1, 26503, v330);
                }
                v191 = new Object[2];
                v195 = Integer.valueOf();
                v191[0] = v195;
                v199 = Long.valueOf();
                v191[1] = v199;
                v55 = InternalUtil.invokeSpread();
            }
            v524 = v55.intValue();
        }
        if (((int)(NativeSupport.raw(26504, v521))) == 0) {
            v256 = Object.lookup();
            return;
            v258 = new Class[3];
            v258[0] = MethodHandles.Lookup.class;
            v258[1] = String.class;
            v258[2] = MethodType.class;
            v265 = MethodType.methodType();
            return;
            v256.findStatic();
            v273 = new Class[4];
            v273[0] = Object.class;
            v273[1] = Integer.TYPE;
            v284 = GetStaticObjectField(Long.class);
            v273[2] = v284;
            v273[3] = Long.TYPE;
            v287 = MethodType.methodType();
            v289 = new Object[3];
            v289[0] = v256;
            v289[1] = "P";
            v289[2] = v287;
            v521 = InternalUtil.invokeMethodHandle();
            v521 = InternalUtil.spreadOf();
            v295 = NewGlobalRef(v521);
            v521 = sub_46EF4360ED20(a1, 26504, v295);
        }
        v204 = new Object[4];
        v204[0] = v523;
        v208 = Integer.valueOf();
        v204[1] = v208;
        v213 = Long.valueOf();
        v204[2] = v213;
        v214 = Long.valueOf();
        v204[3] = v214;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(26505, v533))) != 0) {
        } else {
            v332 = NativeSupport.newString(0);
            v533 = v332.intern();
            v334 = NewGlobalRef(v533);
            v219 = sub_46EF4360ED20(a1, 26505, v334);
        }
        if (((int)(NativeSupport.raw(26506, v521))) == 0) {
            v336 = Object.lookup();
            return;
            v338 = new Class[3];
            v338[0] = MethodHandles.Lookup.class;
            v338[1] = String.class;
            v338[2] = MethodType.class;
            v345 = MethodType.methodType();
            return;
            v522 = v336.findStatic();
            v353 = new Class[4];
            v353[0] = Object.class;
            v353[1] = Object.class;
            v353[2] = Long.TYPE;
            v353[3] = Long.TYPE;
            v363 = MethodType.methodType();
            v365 = new Object[3];
            v365[0] = v336;
            v365[1] = "P";
            v365[2] = v363;
            v521 = InternalUtil.invokeMethodHandle();
            v521 = InternalUtil.spreadOf();
            v371 = NewGlobalRef(v521);
            v521 = sub_46EF4360ED20(a1, 26506, v371);
        }
        v373 = new Object[4];
        v373[0] = self.e;
        v373[1] = v219;
        v378 = Long.valueOf();
        v373[2] = v378;
        v379 = Long.valueOf();
        v373[3] = v379;
        InternalUtil.invokeSpread();
        v524 = 0;
        if (self.f != 0) {
            self.f.setLength(v524);
            if (((int)(NativeSupport.raw(26507, v532))) != 0) {
            } else {
                v388 = NativeSupport.newString(0);
                v532 = v388.intern();
                v390 = NewGlobalRef(v532);
                v386 = sub_46EF4360ED20(a1, 26507, v390);
            }
            self.Z = v386;
            if (((int)(NativeSupport.raw(26508, v531))) != 0) {
            } else {
                v394 = NativeSupport.newString(0);
                v531 = v394.intern();
                v396 = NewGlobalRef(v531);
                v393 = sub_46EF4360ED20(a1, 26508, v396);
            }
            self.c = v393;
            if (((int)(NativeSupport.raw(26509, v530))) != 0) {
            } else {
                v400 = NativeSupport.newString(0);
                v530 = v400.intern();
                v402 = NewGlobalRef(v530);
                v399 = sub_46EF4360ED20(a1, 26509, v402);
            }
            self.g = v399;
            self.K = 0;
            v524 = 1;
            if (((int)(NativeSupport.raw(26511, v521))) == 0) {
                v410 = Object.lookup();
                return;
                v412 = new Class[3];
                v412[0] = MethodHandles.Lookup.class;
                v412[1] = String.class;
                v412[2] = MethodType.class;
                v419 = MethodType.methodType();
                return;
                v522 = v410.findStatic();
                v427 = new Class[4];
                v427[0] = Object.class;
                v427[1] = Boolean.TYPE;
                v427[2] = Long.TYPE;
                v427[3] = Long.TYPE;
                v440 = MethodType.methodType();
                v442 = new Object[3];
                v442[0] = v410;
                v442[1] = "P";
                v442[2] = v440;
                v521 = InternalUtil.invokeMethodHandle();
                v521 = InternalUtil.spreadOf();
                v448 = NewGlobalRef(v521);
                v521 = sub_46EF4360ED20(a1, 26511, v448);
            }
            v450 = new Object[4];
            v450[0] = self.t;
            v454 = Boolean.valueOf();
            v450[1] = v454;
            v459 = Long.valueOf();
            v450[2] = v459;
            v460 = Long.valueOf();
            v450[3] = v460;
            InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(26513, v521))) == 0) {
                v465 = Object.lookup();
                return;
                v467 = new Class[3];
                v467[0] = MethodHandles.Lookup.class;
                v467[1] = String.class;
                v467[2] = MethodType.class;
                v474 = MethodType.methodType();
                return;
                v528 = v465.findStatic();
                v482 = new Class[3];
                v482[0] = Object.class;
                v482[1] = Long.TYPE;
                v482[2] = Long.TYPE;
                v491 = MethodType.methodType();
                v493 = new Object[3];
                v493[0] = v465;
                v493[1] = "P";
                v493[2] = v491;
                v521 = InternalUtil.invokeMethodHandle();
                v521 = InternalUtil.spreadOf();
                v497 = NewGlobalRef(v521);
                v521 = sub_46EF4360ED20(a1, 26513, v497);
            }
            v499 = new Object[3];
            v499[0] = self;
            v504 = Long.valueOf();
            v499[1] = v504;
            v505 = Long.valueOf();
            v499[2] = v505;
            InternalUtil.invokeSpread();
            return;
        }
        // label LABEL_345:
    }

    // native EA: 0x46ef3d612bf0  (()V)
    // lift confidence: high
    public void I() {
            long v11;
            long v15;
            long v20;
            long v21;
            long v27;
            long v29;
            long v36;
            long v44;
            long v55;
            long v58;
            long v60;
            long v66;
            Object[] v69 = new Object[10];

        if (((int)(NativeSupport.raw(26501, stack))) == 0) {
            v27 = Object.lookup();
            return;
            v29 = new Class[3];
            v29[0] = MethodHandles.Lookup.class;
            v29[1] = String.class;
            v29[2] = MethodType.class;
            v36 = MethodType.methodType();
            return;
            v27.findStatic();
            v44 = new Class[4];
            v44[0] = Object.class;
            v44[1] = Boolean.TYPE;
            v55 = GetStaticObjectField(Long.class);
            v44[2] = v55;
            v44[3] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v27;
            v60[1] = "P";
            v60[2] = v58;
            v66 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v11 = new Object[4];
        v11[0] = self.t;
        v15 = Boolean.valueOf();
        v11[1] = v15;
        v20 = Long.valueOf();
        v11[2] = v20;
        v21 = Long.valueOf();
        v11[3] = v21;
        InternalUtil.invokeSpread();
    }

    public void p() {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef3d613730  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void N(Object[] arg0) {
            byte v8;
            long v19;
            long v21;
            long v26;
            long v27;
            long v31;
            long v34;
            long v39;
            long v40;
            long v44;
            long v47;
            long v49;
            long v50;
            long v56;
            long v57;
            long v61;
            boolean v63;
            boolean v64;
            long v74;
            long v76;
            long v83;
            long v91;
            long v97;
            long v100;
            long v102;
            long v108;
            long v110;
            long v112;
            long v119;
            long v125;
            long v131;
            long v134;
            long v136;
            long v140;
            long v141;
            long v143;
            long v144;
            long v145;
            long v147;
            long v149;
            long v151;
            long v152;
            long v158;
            long v159;
            long v163;
            long v165;
            long v166;
            long v168;
            long v170;
            long v171;
            long v177;
            long v181;
            long v186;
            long v188;
            long v193;
            long v197;
            long v199;
            long v205;
            long v207;
            long v214;
            long v216;
            long v221;
            long v222;
            long v227;
            long v229;
            long v232;
            long v234;
            long v240;
            long v243;
            long v248;
            long v249;
            long v253;
            long v255;
            long v257;
            long v264;
            long v269;
            long v278;
            long v280;
            long v286;
            long v288;
            long v292;
            long v294;
            long v301;
            long v310;
            long v317;
            long v319;
            long v325;
            long v327;
            long v331;
            long v335;
            long v338;
            long v347;
            long v359;
            long v374;
            long v379;
            long v382;
            long v390;
            long v396;
            long v409;
            long v414;
            long v418;
            long v420;
            long v424;
            long v429;
            long v430;
            long v434;
            long v437;
            long v441;
            long v450;
            long v451;
            long v452;
            long v453;
            long v454;
            long v457;
            long v458;
            long v460;
            long v461;
            long v462;

        v453 = 0;
        if (arg0 == 0) {
            // goto LABEL_66;
        }
        if (arg0.length <= 0) {
            // goto LABEL_66;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_66:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_383;
        }
        v452 = arg0[0].longValue();
        v453 = 1;
        if (arg0 == 0) {
            // goto LABEL_383;
        }
        if ((((int)v453) >= arg0.length) || ((v453 & 0x80000000) != 0)) {
            // goto LABEL_384;
        }
        v452 = arg0[v453];
        if ((v452 instanceof String) == 0) {
            // goto LABEL_384;
        }
        v19 = nz.a ^ v452;
        v454 = 48;
        v462 = v19 ^ 0x562162BCDF8A;
        v458 = ((int)v19) ^ 0xDF8A;
        v453 = ((int)v19) ^ 0xDF8A;
        if (((int)(NativeSupport.raw(26510, v450))) == 0) {
            v74 = Object.lookup();
            return;
            v76 = new Class[3];
            v76[0] = MethodHandles.Lookup.class;
            v76[1] = String.class;
            v76[2] = MethodType.class;
            v83 = MethodType.methodType();
            v74.findStatic();
            v91 = new Class[2];
            v97 = GetStaticObjectField(Long.class);
            v91[0] = v97;
            v91[1] = Long.TYPE;
            v100 = MethodType.methodType();
            v102 = new Object[3];
            v102[0] = v74;
            v102[1] = "\u00aa";
            v102[2] = v100;
            v450 = InternalUtil.invokeMethodHandle();
            v450 = InternalUtil.spreadOf();
            v108 = NewGlobalRef(v450);
            v450 = sub_46EF4360ED20(a1, 26510, v108);
        }
        v21 = new Object[2];
        v26 = Long.valueOf();
        v21[0] = v26;
        v27 = Long.valueOf();
        v21[1] = v27;
        v31 = InternalUtil.invokeSpread();
        v451 = (int)(v31.booleanValue());
        if (((int)(NativeSupport.raw(26512, v450))) == 0) {
            v110 = Object.lookup();
            return;
            v112 = new Class[3];
            v112[0] = MethodHandles.Lookup.class;
            v112[1] = String.class;
            v112[2] = MethodType.class;
            v119 = MethodType.methodType();
            v457 = v110.findStatic();
            return;
            v125 = new Class[2];
            v131 = GetStaticObjectField(Long.class);
            v125[0] = v131;
            v125[1] = Long.TYPE;
            v134 = MethodType.methodType();
            v136 = new Object[3];
            v136[0] = v110;
            v136[1] = "\u00aa";
            v136[2] = v134;
            v450 = InternalUtil.invokeMethodHandle();
            v450 = InternalUtil.spreadOf();
            v140 = NewGlobalRef(v450);
            v450 = sub_46EF4360ED20(a1, 26512, v140);
        }
        v34 = new Object[2];
        v39 = Long.valueOf();
        v34[0] = v39;
        v40 = Long.valueOf();
        v34[1] = v40;
        v44 = InternalUtil.invokeSpread();
        if (self == 0) {
            v143 = env;
            if (NullPointerException.class == 0) {
                v141 = NativeSupport.raw(a1);
                // goto LABEL_133;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
        }
        // label LABEL_123:
        v141 = NativeSupport.exceptionOccurred();
        // label LABEL_133:
        v149 = env;
        if (Pl.class == 0) {
            // goto LABEL_223;
        }
        if ((NativeSupport.raw(a1, v141, Pl.class)) == 0) {
            // goto LABEL_131;
        }
        // goto LABEL_135;
        v451 = NativeSupport.getField(self, v47);
        if (NativeSupport.hasException()) {
            // label LABEL_126:
            v144 = NativeSupport.exceptionOccurred();
            // label LABEL_127:
            v147 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_131;
            }
            if ((NativeSupport.raw(a1, v144, Pl.class)) == 0) {
                // goto LABEL_131;
            }
            // label LABEL_135:
            if (((int)(NativeSupport.raw(26516, v450))) != 0) {
                // goto LABEL_136;
            }
            if (Object.class == 0) {
                // goto LABEL_152;
            }
            if (lookup == 0) {
                // goto LABEL_152;
            }
            v165 = Object.lookup();
            // goto LABEL_152;
            v151 = env;
            if (Class.class == 0) {
                // goto LABEL_207;
            }
            v207 = NativeSupport.raw(a1, 3, Class.class, 0);
            v151 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_207;
            }
            NativeSupport.raw(a1, v207, 0, MethodHandles.Lookup.class);
            v151 = env;
            if (String.class == 0) {
                // goto LABEL_207;
            }
            NativeSupport.raw(a1, v207, 1, String.class);
            v151 = env;
            if (MethodType.class == 0) {
                // goto LABEL_207;
            }
            NativeSupport.raw(a1, v207, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_152;
            }
            v214 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_152;
            }
            // goto LABEL_152;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_152;
            }
            v216 = env;
            if (self.findStatic == 0) {
                v166 = NativeSupport.raw(a1);
                // goto LABEL_208;
            }
            v441 = NativeSupport.raw(a1, aBxes);
            v165.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_152;
            }
            v221 = env;
            v222 = NativeSupport.raw(a1, 3, Class.class, 0, v441, v214);
            v221 = env;
            NativeSupport.raw(a1, v222, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_206;
            }
            v227 = env;
            if (Long.TYPE == 0) {
                v240 = NativeSupport.raw(a1);
                // goto LABEL_260;
            }
            v229 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v222[1] = v229;
            v222[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_206;
            }
            v232 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_206;
            }
            v221 = env;
            v234 = NativeSupport.raw(a1, 3, Object.class, 0, v222);
            v234[0] = v165;
            v234[1] = "\u00aa";
            v234[2] = v232;
            v450 = InternalUtil.invokeMethodHandle();
            v450 = InternalUtil.spreadOf();
            v437 = NewGlobalRef(v450);
            v450 = sub_46EF4360ED20(a1, 26516, v437);
            // label LABEL_136:
            v151 = env;
            v152 = NativeSupport.raw(a1, 3, Object.class, 0);
            v152[0] = v144;
            if (Long.class == 0) {
                // goto LABEL_152;
            }
            if (Long.class == 0) {
                // goto LABEL_152;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_152;
            }
            v158 = Long.valueOf();
            v152[1] = v158;
            if (NativeSupport.hasException()) {
                // goto LABEL_152;
            }
            v159 = Long.valueOf();
            v152[2] = v159;
            if (NativeSupport.hasException()) {
                // goto LABEL_152;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_152;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_152;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_152;
            }
            v163 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_152;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_152;
            }
            if (v163 != 0) {
                Throw();
                // label LABEL_152:
                v166 = NativeSupport.exceptionOccurred();
                // goto LABEL_208;
            }
            v288 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_152;
            v166 = NativeSupport.raw(a1);
            // label LABEL_208:
            v149 = env;
            if ((NativeSupport.raw(a1, v166, Pl.class)) == 0) {
                // goto LABEL_131;
            }
            // label LABEL_211:
            if (((int)(NativeSupport.raw(26518, v450))) == 0) {
                v255 = Object.lookup();
                return;
                v257 = new Class[3];
                v257[0] = MethodHandles.Lookup.class;
                v257[1] = String.class;
                v257[2] = MethodType.class;
                v264 = MethodType.methodType();
                return;
                v255.findStatic();
                return;
                v269 = new Class[3];
                v269[0] = Object.class;
                v269[1] = Long.TYPE;
                v269[2] = Long.TYPE;
                v278 = MethodType.methodType();
                v280 = new Object[3];
                v280[0] = v255;
                v280[1] = "\u00aa";
                v280[2] = v278;
                v450 = InternalUtil.invokeMethodHandle();
                v450 = InternalUtil.spreadOf();
                v286 = NewGlobalRef(v450);
                v450 = sub_46EF4360ED20(a1, 26518, v286);
            }
            v243 = new Object[3];
            v243[0] = v166;
            v248 = Long.valueOf();
            v243[1] = v248;
            v249 = Long.valueOf();
            v243[2] = v249;
            v253 = InternalUtil.invokeSpread();
            if (v253 != 0) {
                Throw();
                return;
            }
            // goto LABEL_383;
            // label LABEL_223:
            NativeSupport.raw(a1);
            // goto LABEL_131;
            // label LABEL_207:
            v166 = NativeSupport.raw(a1);
            // goto LABEL_208;
            // label LABEL_206:
            v240 = NativeSupport.exceptionOccurred();
            // label LABEL_260:
            if ((v240 instanceof Pl) == 0) {
                Throw(v240);
                return;
            }
            // goto LABEL_211;
            v240 = NativeSupport.raw(a1);
            // goto LABEL_260;
            v145 = NativeSupport.exceptionOccurred();
            // label LABEL_131:
            Throw(v145);
            return;
        }
        if (((int)(NativeSupport.raw(26514, v450))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_126;
            }
            if (lookup == 0) {
                // goto LABEL_126;
            }
            v168 = Object.lookup();
            // goto LABEL_126;
            v170 = env;
            v171 = NativeSupport.raw(a1, 3, Class.class, 0);
            v170 = env;
            NativeSupport.raw(a1, v171, 0, MethodHandles.Lookup.class);
            v170 = env;
            NativeSupport.raw(a1, v171, 1, String.class);
            v170 = env;
            NativeSupport.raw(a1, v171, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_126;
            }
            v177 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            if (nz.class == 0) {
                // goto LABEL_126;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_126;
            }
            v181 = env;
            if (self.findStatic == 0) {
                v144 = NativeSupport.raw(a1);
                // goto LABEL_127;
            }
            NativeSupport.raw(a1, aBxes);
            v168.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            if (Boolean.class == 0) {
                // goto LABEL_126;
            }
            v186 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_387;
            }
            v460 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v170 = env;
            if (Class.class == 0) {
                // goto LABEL_254;
            }
            v188 = NativeSupport.raw(a1, 3, Class.class, 0);
            v170 = env;
            if (Object.class == 0) {
                // goto LABEL_254;
            }
            NativeSupport.raw(a1, v188, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_126;
            }
            v186 = env;
            if (Long.TYPE == 0) {
                // label LABEL_387:
                v144 = NativeSupport.raw(a1);
                // goto LABEL_127;
            }
            v193 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v188[1] = v193;
            v188[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_126;
            }
            v197 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            v170 = env;
            v199 = NativeSupport.raw(a1, 3, Object.class, 0, v188, v177);
            v199[0] = v168;
            v199[1] = "P";
            v199[2] = v197;
            if (InternalUtil.class == 0) {
                // goto LABEL_126;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_126;
            }
            v450 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_126;
            }
            v450 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            v205 = NewGlobalRef(v450);
            v450 = sub_46EF4360ED20(a1, 26514, v205);
            // goto LABEL_44;
            // label LABEL_254:
            v144 = NativeSupport.raw(a1);
            // goto LABEL_127;
        }
        // label LABEL_44:
        v49 = env;
        if (Object.class == 0) {
            v141 = NativeSupport.raw(a1);
            // goto LABEL_133;
        }
        v50 = NativeSupport.raw(a1, 3, Object.class, 0);
        v50[0] = v240;
        if (Long.class == 0) {
            // goto LABEL_123;
        }
        if (Long.class == 0) {
            // goto LABEL_123;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_123;
        }
        v56 = Long.valueOf();
        v50[1] = v56;
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        v57 = Long.valueOf();
        v50[2] = v57;
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_123;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_123;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_123;
        }
        v61 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        if (Boolean.class == 0) {
            // goto LABEL_123;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_123;
        }
        v451 = (int)(v61.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        v63 = (v451 != 0) && (v44 == 0);
        v64 = ((int)v451) == 0;
        if (v64) {
            if (v63) {
                return;
            }
            v453 = 25137;
            v454 = v19 ^ 0x2220B7551C47D30F;
            if (((int)(NativeSupport.raw(26520, v450))) == 0) {
                v292 = Object.lookup();
                return;
                v294 = new Class[3];
                v294[0] = MethodHandles.Lookup.class;
                v294[1] = String.class;
                v294[2] = MethodType.class;
                v301 = MethodType.methodType();
                return;
                v457 = v292.findStatic();
                v310 = new Class[2];
                v310[0] = Integer.TYPE;
                v310[1] = Long.TYPE;
                v317 = MethodType.methodType();
                v319 = new Object[3];
                v319[0] = v292;
                v319[1] = "a";
                v319[2] = v317;
                v450 = InternalUtil.invokeMethodHandle();
                v450 = InternalUtil.spreadOf();
                v325 = NewGlobalRef(v450);
                v450 = sub_46EF4360ED20(a1, 26520, v325);
            }
            v327 = new Object[2];
            v331 = Integer.valueOf();
            v327[0] = v331;
            v335 = Long.valueOf();
            v327[1] = v335;
            v338 = InternalUtil.invokeSpread();
            v453 = v338.intValue();
            if (v44 != 0) {
                v451 = v44.J(v452);
                v453 = HIWORD(v19);
                v454 = v462 >> 16;
                if (((int)(NativeSupport.raw(26522, v450))) == 0) {
                    v462 = Object.lookup();
                    v347 = new Class[1];
                    v347[0] = Object.class;
                    v458 = MethodType.methodType();
                    v359 = new Class[5];
                    v359[0] = Character.TYPE;
                    v359[1] = Integer.TYPE;
                    v359[2] = String.class;
                    v359[3] = Integer.TYPE;
                    v359[4] = _N.class;
                    v374 = MethodType.methodType();
                    v460 = MethodHandleNatives.linkMethodHandleConstant();
                    v379 = new Class[1];
                    v379[0] = _N.class;
                    v461 = MethodType.methodType();
                    return;
                    v382 = new Class[6];
                    v382[0] = MethodHandles.Lookup.class;
                    v382[1] = String.class;
                    v382[2] = MethodType.class;
                    v382[3] = MethodType.class;
                    v382[4] = MethodHandle.class;
                    v382[5] = MethodType.class;
                    v390 = MethodType.methodType();
                    return;
                    v462.findStatic();
                    return;
                    v396 = new Class[5];
                    v396[0] = nz.class;
                    v396[1] = Character.TYPE;
                    v396[2] = Integer.TYPE;
                    v396[3] = String.class;
                    v396[4] = Integer.TYPE;
                    v409 = MethodType.methodType();
                    v414 = new Object[6];
                    v414[0] = v462;
                    v414[1] = "accept";
                    v414[2] = v409;
                    v414[3] = v458;
                    v414[4] = v460;
                    v414[5] = v461;
                    v450 = InternalUtil.invokeMethodHandle();
                    v450 = InternalUtil.spreadOf();
                    v418 = NewGlobalRef(v450);
                    v450 = sub_46EF4360ED20(a1, 26522, v418);
                }
                v420 = new Object[5];
                v420[0] = self;
                v424 = Character.valueOf();
                v420[1] = v424;
                v429 = Integer.valueOf();
                v420[2] = v429;
                v420[3] = v452;
                v430 = Integer.valueOf();
                v420[4] = v430;
                v434 = InternalUtil.invokeSpread();
                if (v451 != 0) {
                    // goto LABEL_62;
                }
            }
            // label LABEL_383:
            // label LABEL_384:
            return;
        }
        if (!v63) {
            if (v451 != 0) {
                // label LABEL_62:
                v451 = v451.H(v452);
                return;
            }
        }
    }

    // native EA: 0x46ef3d6186d0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void B(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallObjectMethodA x2, CallStaticVoidMethodA x2, ExceptionCheck x1310, ExceptionClear x1525, ExceptionOccurred x1502, GetArrayLength x59, GetObjectArrayElement x1, GetObjectField x2, GetStaticLongField x1, GetStaticObjectField x384, IsInstanceOf x1427, NewGlobalRef x129, NewIntArray x2, NewObjectArray x522, NewStringUTF x260, PopLocalFrame x1, SetIntArrayRegion x58, SetObjectArrayElement x1352, Thr
        return;
    }

    // native EA: 0x46ef3d6933b0  ((JLjava/lang/String;Ljava/lang/Boolean;)V)
    // lift confidence: low
    private void lambda$submit$1(long arg0, String arg1, Boolean arg2) {
        // assembly fallback; JNI calls observed: CallStaticVoidMethodA x1, ExceptionCheck x475, GetArrayLength x23, GetStaticLongField x1, GetStaticObjectField x135, NewGlobalRef x47, NewIntArray x2, NewObjectArray x188, NewStringUTF x94, SetBooleanField x1, SetIntArrayRegion x23, SetObjectArrayElement x486, ThrowNew x26
        return;
    }

    // native EA: 0x46ef3d6afc90  ((ISLjava/lang/String;ILjava/lang/Boolean;)V)
    // lift confidence: low
    private void lambda$submit$0(int arg0, short arg1, String arg2, int arg3, Boolean arg4) {
        // assembly fallback; JNI calls observed: CallStaticVoidMethodA x2, ExceptionCheck x1022, ExceptionClear x2425, ExceptionOccurred x2416, GetArrayLength x53, GetStaticLongField x1, GetStaticObjectField x297, IsInstanceOf x2390, NewGlobalRef x102, NewIntArray x3, NewObjectArray x407, NewStringUTF x204, SetBooleanField x1, SetIntArrayRegion x53, SetObjectArrayElement x1039, Throw x4, ThrowNew x36
        return;
    }

    // native EA: 0x46ef3d726e20  ((CILjava/lang/String;ILa/_N;)V)
    // lift confidence: low
    private void lambda$request$0(char arg0, int arg1, String arg2, int arg3, _N arg4) {
            long v12;
            long v19;
            long v20;
            long v23;
            long v25;
            long v30;
            long v31;
            long v35;
            long v36;
            long v39;
            long v41;
            long v48;
            long v53;
            long v62;
            long v64;
            long v70;
            long v77;
            long v78;
            long v79;
            Object[] v80 = new Object[9];

        v79 = 48;
        v77 = (arg3 | (((long)arg0) << 48)) | (((long)arg1) << 16);
        v12 = v77 ^ nz.a;
        if (self == 0) {
            v19 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_83;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_26;
            }
        }
        if (nz.class == 0) {
            // goto LABEL_26;
        }
        if (self.Z == 0) {
            // goto LABEL_26;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_26;
        }
        if (String.class == 0) {
            // goto LABEL_26;
        }
        if (self.trim == 0) {
            // goto LABEL_26;
        }
        if (self.Z == 0) {
            // goto LABEL_73;
        }
        v78 = self.Z.trim();
        if (NativeSupport.hasException()) {
            // goto LABEL_26;
        }
        if (self.equals == 0) {
            // goto LABEL_26;
        }
        if (arg2 != 0) {
            v77 = arg2.equals(v78);
            if (NativeSupport.hasException()) {
                // goto LABEL_26;
            }
            if (((int)v77) == 0) {
                return;
            }
            if (self == 0) {
                v19 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_83;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_26;
                }
            }
            if (nz.class == 0) {
                // goto LABEL_26;
            }
            if (self.K == 0) {
                // goto LABEL_26;
            }
            self.K = arg4;
            if (NativeSupport.hasException()) {
                // goto LABEL_26;
            }
            // label LABEL_21:
            self.g = arg2;
            return;
            // goto LABEL_26;
            v19 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_21;
            // label LABEL_26:
            v20 = NativeSupport.exceptionOccurred();
            // goto LABEL_27;
        } else {
            // label LABEL_73:
            v19 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_26;
        }
        // label LABEL_83:
        v20 = NativeSupport.raw(a1);
        // label LABEL_27:
        v23 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v20, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(26793, stack))) == 0) {
                    v39 = Object.lookup();
                    return;
                    v41 = new Class[3];
                    v41[0] = MethodHandles.Lookup.class;
                    v41[1] = String.class;
                    v41[2] = MethodType.class;
                    v48 = MethodType.methodType();
                    return;
                    v39.findStatic();
                    return;
                    v53 = new Class[3];
                    v53[0] = Object.class;
                    v53[1] = Long.TYPE;
                    v53[2] = Long.TYPE;
                    v62 = MethodType.methodType();
                    v64 = new Object[3];
                    v64[0] = v39;
                    v64[1] = "\u00aa";
                    v64[2] = v62;
                    v70 = NewGlobalRef(InternalUtil.spreadOf());
                }
                v25 = new Object[3];
                v25[0] = v20;
                v30 = Long.valueOf();
                v25[1] = v30;
                v31 = Long.valueOf();
                v25[2] = v31;
                v35 = InternalUtil.invokeSpread();
                if (v35 == 0) {
                    return;
                }
                v36 = env;
                // label LABEL_43:
                NativeSupport.raw(a1);
                return;
            }
        } else {
            NativeSupport.raw(a1);
        }
        v36 = env;
        // goto LABEL_43;
    }

    public static void O(boolean arg0) {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef3d727c40  (()Z)
    // lift confidence: high
    public static boolean b() {
            return (nz.Q != 0);
    }

    public static boolean T() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3d727ce0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3d727cf0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x3A70;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (nz.d == 0) {
            // goto LABEL_206;
        }
        v158 = nz.d.get(v9);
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
        if (nz.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= nz.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(nz.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(nz.b, v40, 2);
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
        if (nz.h == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = nz.h.get(v158);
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
            if (((int)(NativeSupport.raw(26794, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 26794, v119);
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
            if (((int)(NativeSupport.raw(26795, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 26795, v125);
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
                        if (((int)(NativeSupport.raw(26798, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x7A006E002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 26798, v155);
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
            if (nz.class == 0) {
                // goto LABEL_185;
            }
            if (nz.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (nz.h == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, nz.class, nz.h);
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
        if (nz.d == 0) {
            // goto LABEL_206;
        }
        v158 = nz.d.putIfAbsent(v9);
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

    // native EA: 0x46ef3d729fd0  ((IJIIJ)I)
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

    // native EA: 0x46ef3d72a0d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = nz.a(v73);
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

    // native EA: 0x46ef3d72acd0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (nz.class == 0) {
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
        if (((int)(NativeSupport.raw(26801, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 26801, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(26802, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 26802, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(26803, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 26803, v86);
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

    // native EA: 0x46ef3d72bf40  ((JJ)I)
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
        if (nz.class == 0) {
            // goto LABEL_138;
        }
        if (nz.l == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (nz.l == 0) {
            // goto LABEL_135;
        }
        if (v6 >= nz.l.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (nz.l[0] != 0) {
            // goto LABEL_7;
        }
        if (nz.class == 0) {
            // goto LABEL_138;
        }
        if (nz.j == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (nz.j == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= nz.j.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((nz.j[0] != 0) && ((nz.j[0] instanceof String) != 0)) {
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
                        v26 = nz.j[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (nz.j[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = nz.j[0].toCharArray();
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
                        if (nz.class == 0) {
                            break;
                        }
                        if (nz.l == 0) {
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
                        if (nz.l == 0) {
                            // goto LABEL_135;
                        }
                        nz.l[(int)v6] = v50;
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

    // native EA: 0x46ef3d72ce00  (()V)
    // lift confidence: low
    private static void a() {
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
            long v80;
            long v82;
            long v84;
            long v86;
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
            long v280;
            long v281;
            long v282;
            long v283;
            long v284;
            long v285;
            long v286;
            long v287;
            Object[] v291 = new Object[53];
            Object[] v306 = new Object[3];
            Object[] v308 = new Object[4];
            Object[] v310 = new Object[4];
            Object[] v312 = new Object[5];
            Object[] v314 = new Object[8];
            Object[] v317 = new Object[8];
            Object[] v320 = new Object[8];
            Object[] v333 = new Object[8];
            Object[] v336 = new Object[8];
            Object[] v339 = new Object[8];
            Object[] v352 = new Object[8];
            Object[] v355 = new Object[8];
            Object[] v368 = new Object[8];
            Object[] v371 = new Object[8];
            Object[] v374 = new Object[4];
            Object[] v375 = new Object[4];
            Object[] v376 = new Object[8];
            Object[] v378 = new Object[8];
            Object[] v380 = new Object[8];
            Object[] v382 = new Object[8];
            Object[] v384 = new Object[6];
            Object[] v385 = new Object[6];
            Object[] v386 = new Object[6];
            Object[] v387 = new Object[6];
            Object[] v388 = new Object[6];
            Object[] v389 = new Object[6];
            Object[] v390 = new Object[6];
            Object[] v391 = new Object[6];
            Object[] v392 = new Object[6];
            Object[] v393 = new Object[6];
            Object[] v394 = new Object[9];

        if (((int)(NativeSupport.raw(26806, v287))) != 0) {
            if (nz.j != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v39 = NativeSupport.newString(&0x4C005D0010005C);
            v287 = v39.intern();
            v41 = NewGlobalRef(v287);
            v287 = sub_46EF4360ED20(env, 26806, v41);
            if (nz.j != 0) {
                // label LABEL_7:
                nz.j[0] = v287;
                if (((int)(NativeSupport.raw(26807, v286))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v43 = NativeSupport.newString(stack);
                    v286 = v43.intern();
                    v45 = NewGlobalRef(v286);
                    v286 = sub_46EF4360ED20(env, 26807, v45);
                }
                nz.j[1] = v286;
                if (((int)(NativeSupport.raw(26808, v285))) != 0) {
                } else {
                    __rdtsc();
                    v46 = NativeSupport.newString(&0x7E0027004A001D);
                    v285 = v46.intern();
                    v48 = NewGlobalRef(v285);
                    v285 = sub_46EF4360ED20(env, 26808, v48);
                }
                nz.j[2] = v285;
                nz.j[3] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(26809, v284))) != 0) {
                    if (nz.l != 0) {
                        // goto LABEL_23;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v49 = NativeSupport.newString(stack);
                    v284 = v49.intern();
                    v51 = NewGlobalRef(v284);
                    v284 = sub_46EF4360ED20(env, 26809, v51);
                    if (nz.l != 0) {
                        // label LABEL_23:
                        nz.l[3] = v284;
                        if (((int)(NativeSupport.raw(26811, v283))) != 0) {
                        } else {
                            __rdtsc();
                            v52 = NativeSupport.newString(&0x7F00410043003C);
                            v283 = v52.intern();
                            v54 = NewGlobalRef(v283);
                            v283 = sub_46EF4360ED20(env, 26811, v54);
                        }
                        nz.j[4] = v283;
                        if (((int)(NativeSupport.raw(26812, v282))) != 0) {
                        } else {
                            __rdtsc();
                            v55 = NativeSupport.newString(&0x3D007E004E000E);
                            v282 = v55.intern();
                            v57 = NewGlobalRef(v282);
                            v282 = sub_46EF4360ED20(env, 26812, v57);
                        }
                        nz.j[5] = v282;
                        nz.j[6] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(26813, v281))) != 0) {
                            if (nz.l != 0) {
                                // label LABEL_39:
                                nz.l[6] = v281;
                                if (((int)(NativeSupport.raw(26814, v280))) != 0) {
                                } else {
                                    __rdtsc();
                                    v61 = NativeSupport.newString(&0x42001A0071002D);
                                    v280 = v61.intern();
                                    v63 = NewGlobalRef(v280);
                                    v280 = sub_46EF4360ED20(env, 26814, v63);
                                }
                                nz.j[7] = v280;
                                if (((int)(NativeSupport.raw(26815, v279))) != 0) {
                                } else {
                                    __rdtsc();
                                    v64 = NativeSupport.newString(&0x4000650033001C);
                                    v279 = v64.intern();
                                    v66 = NewGlobalRef(v279);
                                    v279 = sub_46EF4360ED20(env, 26815, v66);
                                }
                                nz.j[8] = v279;
                                if (((int)(NativeSupport.raw(26816, v278))) != 0) {
                                } else {
                                    __rdtsc();
                                    v67 = NativeSupport.newString(&0x24001D00290024);
                                    v278 = v67.intern();
                                    v69 = NewGlobalRef(v278);
                                    v278 = sub_46EF4360ED20(env, 26816, v69);
                                }
                                nz.j[9] = v278;
                                if (((int)(NativeSupport.raw(26818, v277))) != 0) {
                                } else {
                                    __rdtsc();
                                    v70 = NativeSupport.newString(&0x4C0044003D0050);
                                    v277 = v70.intern();
                                    v72 = NewGlobalRef(v277);
                                    v277 = sub_46EF4360ED20(env, 26818, v72);
                                }
                                nz.j[10] = v277;
                                nz.j[11] = Void.TYPE;
                                if (((int)(NativeSupport.raw(26819, v276))) != 0) {
                                    if (nz.l != 0) {
                                        // goto LABEL_61;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v73 = NativeSupport.newString(stack);
                                    v276 = v73.intern();
                                    v75 = NewGlobalRef(v276);
                                    v276 = sub_46EF4360ED20(env, 26819, v75);
                                    if (nz.l != 0) {
                                        // label LABEL_61:
                                        nz.l[11] = v276;
                                        if (((int)(NativeSupport.raw(26820, v275))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v76 = NativeSupport.newString(stack);
                                            v275 = v76.intern();
                                            v78 = NewGlobalRef(v275);
                                            v275 = sub_46EF4360ED20(env, 26820, v78);
                                        }
                                        nz.j[12] = v275;
                                        if (((int)(NativeSupport.raw(26821, v274))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v80 = NativeSupport.newString(&0x63004E00090043);
                                            v274 = v80.intern();
                                            v82 = NewGlobalRef(v274);
                                            v274 = sub_46EF4360ED20(env, 26821, v82);
                                        }
                                        nz.j[13] = v274;
                                        if (((int)(NativeSupport.raw(26823, v273))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v84 = NativeSupport.newString(stack);
                                            v273 = v84.intern();
                                            v86 = NewGlobalRef(v273);
                                            v273 = sub_46EF4360ED20(env, 26823, v86);
                                        }
                                        nz.j[14] = v273;
                                        if (((int)(NativeSupport.raw(26824, v272))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v88 = NativeSupport.newString(stack);
                                            v272 = v88.intern();
                                            v90 = NewGlobalRef(v272);
                                            v272 = sub_46EF4360ED20(env, 26824, v90);
                                        }
                                        nz.j[15] = v272;
                                        if (((int)(NativeSupport.raw(26825, v271))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v92 = NativeSupport.newString(&0x50006D0062004E);
                                            v271 = v92.intern();
                                            v94 = NewGlobalRef(v271);
                                            v271 = sub_46EF4360ED20(env, 26825, v94);
                                        }
                                        nz.j[16] = v271;
                                        if (((int)(NativeSupport.raw(26826, v270))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v96 = NativeSupport.newString(&5636133);
                                            v270 = v96.intern();
                                            v98 = NewGlobalRef(v270);
                                            v270 = sub_46EF4360ED20(env, 26826, v98);
                                        }
                                        nz.j[17] = v270;
                                        if (((int)(NativeSupport.raw(26827, v269))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v100 = NativeSupport.newString(&0x36001F006C0029);
                                            v269 = v100.intern();
                                            v102 = NewGlobalRef(v269);
                                            v269 = sub_46EF4360ED20(env, 26827, v102);
                                        }
                                        nz.j[18] = v269;
                                        if (((int)(NativeSupport.raw(26828, v268))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v104 = NativeSupport.newString(&3407951);
                                            v268 = v104.intern();
                                            v106 = NewGlobalRef(v268);
                                            v268 = sub_46EF4360ED20(env, 26828, v106);
                                        }
                                        nz.j[19] = v268;
                                        if (((int)(NativeSupport.raw(26829, v267))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v108 = NativeSupport.newString(&7340133);
                                            v267 = v108.intern();
                                            v110 = NewGlobalRef(v267);
                                            v267 = sub_46EF4360ED20(env, 26829, v110);
                                        }
                                        nz.j[20] = v267;
                                        if (((int)(NativeSupport.raw(26830, v266))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v112 = NativeSupport.newString(&0x17000800740050);
                                            v266 = v112.intern();
                                            v114 = NewGlobalRef(v266);
                                            v266 = sub_46EF4360ED20(env, 26830, v114);
                                        }
                                        nz.j[21] = v266;
                                        if (((int)(NativeSupport.raw(26831, v265))) != 0) {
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
                                            v116 = NativeSupport.newString(stack);
                                            v265 = v116.intern();
                                            v118 = NewGlobalRef(v265);
                                            v265 = sub_46EF4360ED20(env, 26831, v118);
                                        }
                                        nz.j[22] = v265;
                                        if (((int)(NativeSupport.raw(26832, v264))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v120 = NativeSupport.newString(&0x6A007D004B0078);
                                            v264 = v120.intern();
                                            v122 = NewGlobalRef(v264);
                                            v264 = sub_46EF4360ED20(env, 26832, v122);
                                        }
                                        nz.j[23] = v264;
                                        if (((int)(NativeSupport.raw(26833, v263))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v124 = NativeSupport.newString(&0xB0071004F000F);
                                            v263 = v124.intern();
                                            v126 = NewGlobalRef(v263);
                                            v263 = sub_46EF4360ED20(env, 26833, v126);
                                        }
                                        nz.j[24] = v263;
                                        if (((int)(NativeSupport.raw(26834, v262))) != 0) {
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
                                            v262 = v128.intern();
                                            v130 = NewGlobalRef(v262);
                                            v262 = sub_46EF4360ED20(env, 26834, v130);
                                        }
                                        nz.j[25] = v262;
                                        if (((int)(NativeSupport.raw(26836, v261))) != 0) {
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
                                            v132 = NativeSupport.newString(stack);
                                            v261 = v132.intern();
                                            v134 = NewGlobalRef(v261);
                                            v261 = sub_46EF4360ED20(env, 26836, v134);
                                        }
                                        nz.j[26] = v261;
                                        if (((int)(NativeSupport.raw(26837, v260))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v136 = NativeSupport.newString(stack);
                                            v260 = v136.intern();
                                            v138 = NewGlobalRef(v260);
                                            v260 = sub_46EF4360ED20(env, 26837, v138);
                                        }
                                        nz.j[27] = v260;
                                        if (((int)(NativeSupport.raw(26839, v259))) != 0) {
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
                                            v140 = NativeSupport.newString(stack);
                                            v259 = v140.intern();
                                            v142 = NewGlobalRef(v259);
                                            v259 = sub_46EF4360ED20(env, 26839, v142);
                                        }
                                        nz.j[28] = v259;
                                        if (((int)(NativeSupport.raw(26840, v258))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v144 = NativeSupport.newString(stack);
                                            v258 = v144.intern();
                                            v146 = NewGlobalRef(v258);
                                            v258 = sub_46EF4360ED20(env, 26840, v146);
                                        }
                                        nz.j[29] = v258;
                                        if (((int)(NativeSupport.raw(26841, v257))) != 0) {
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
                                            v148 = NativeSupport.newString(stack);
                                            v257 = v148.intern();
                                            v150 = NewGlobalRef(v257);
                                            v257 = sub_46EF4360ED20(env, 26841, v150);
                                        }
                                        nz.j[30] = v257;
                                        if (((int)(NativeSupport.raw(26843, v256))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v152 = NativeSupport.newString(stack);
                                            v256 = v152.intern();
                                            v154 = NewGlobalRef(v256);
                                            v256 = sub_46EF4360ED20(env, 26843, v154);
                                        }
                                        nz.j[31] = v256;
                                        if (((int)(NativeSupport.raw(26844, v255))) != 0) {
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
                                            v156 = NativeSupport.newString(&0x19004E00120046);
                                            v255 = v156.intern();
                                            v158 = NewGlobalRef(v255);
                                            v255 = sub_46EF4360ED20(env, 26844, v158);
                                        }
                                        nz.j[32] = v255;
                                        if (((int)(NativeSupport.raw(26846, v254))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v160 = NativeSupport.newString(stack);
                                            v254 = v160.intern();
                                            v162 = NewGlobalRef(v254);
                                            v254 = sub_46EF4360ED20(env, 26846, v162);
                                        }
                                        nz.j[33] = v254;
                                        if (((int)(NativeSupport.raw(26847, v253))) != 0) {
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
                                            v253 = v164.intern();
                                            v166 = NewGlobalRef(v253);
                                            v253 = sub_46EF4360ED20(env, 26847, v166);
                                        }
                                        nz.j[34] = v253;
                                        if (((int)(NativeSupport.raw(26848, v252))) != 0) {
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
                                            v252 = v168.intern();
                                            v170 = NewGlobalRef(v252);
                                            v252 = sub_46EF4360ED20(env, 26848, v170);
                                        }
                                        nz.j[35] = v252;
                                        if (((int)(NativeSupport.raw(26850, v251))) != 0) {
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
                                            v172 = NativeSupport.newString(stack);
                                            v251 = v172.intern();
                                            v174 = NewGlobalRef(v251);
                                            v251 = sub_46EF4360ED20(env, 26850, v174);
                                        }
                                        nz.j[36] = v251;
                                        if (((int)(NativeSupport.raw(26851, v250))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v176 = NativeSupport.newString(stack);
                                            v250 = v176.intern();
                                            v178 = NewGlobalRef(v250);
                                            v250 = sub_46EF4360ED20(env, 26851, v178);
                                        }
                                        nz.j[37] = v250;
                                        if (((int)(NativeSupport.raw(26853, v249))) != 0) {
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
                                            v180 = NativeSupport.newString(&0x70000300660052);
                                            v249 = v180.intern();
                                            v182 = NewGlobalRef(v249);
                                            v249 = sub_46EF4360ED20(env, 26853, v182);
                                        }
                                        nz.j[38] = v249;
                                        if (((int)(NativeSupport.raw(26854, v248))) != 0) {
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
                                            v184 = NativeSupport.newString(stack);
                                            v248 = v184.intern();
                                            v186 = NewGlobalRef(v248);
                                            v248 = sub_46EF4360ED20(env, 26854, v186);
                                        }
                                        nz.j[39] = v248;
                                        if (((int)(NativeSupport.raw(26856, v247))) != 0) {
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
                                            v188 = NativeSupport.newString(stack);
                                            v247 = v188.intern();
                                            v190 = NewGlobalRef(v247);
                                            v247 = sub_46EF4360ED20(env, 26856, v190);
                                        }
                                        nz.j[40] = v247;
                                        if (((int)(NativeSupport.raw(26885, v246))) != 0) {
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
                                            v246 = v192.intern();
                                            v194 = NewGlobalRef(v246);
                                            v246 = sub_46EF4360ED20(env, 26885, v194);
                                        }
                                        nz.j[41] = v246;
                                        if (((int)(NativeSupport.raw(26887, v245))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v196 = NativeSupport.newString(stack);
                                            v245 = v196.intern();
                                            v198 = NewGlobalRef(v245);
                                            v245 = sub_46EF4360ED20(env, 26887, v198);
                                        }
                                        nz.j[42] = v245;
                                        if (((int)(NativeSupport.raw(26890, v244))) != 0) {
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
                                            v244 = v200.intern();
                                            v202 = NewGlobalRef(v244);
                                            v244 = sub_46EF4360ED20(env, 26890, v202);
                                        }
                                        nz.j[43] = v244;
                                        if (((int)(NativeSupport.raw(26891, v243))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v204 = NativeSupport.newString(stack);
                                            v243 = v204.intern();
                                            v206 = NewGlobalRef(v243);
                                            v243 = sub_46EF4360ED20(env, 26891, v206);
                                        }
                                        nz.j[44] = v243;
                                        if (((int)(NativeSupport.raw(26892, v242))) != 0) {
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
                                            v208 = NativeSupport.newString(&0x32005C003D0037);
                                            v242 = v208.intern();
                                            v210 = NewGlobalRef(v242);
                                            v242 = sub_46EF4360ED20(env, 26892, v210);
                                        }
                                        nz.j[45] = v242;
                                        if (((int)(NativeSupport.raw(26894, v241))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v212 = NativeSupport.newString(stack);
                                            v241 = v212.intern();
                                            v214 = NewGlobalRef(v241);
                                            v241 = sub_46EF4360ED20(env, 26894, v214);
                                        }
                                        nz.j[46] = v241;
                                        if (((int)(NativeSupport.raw(26896, v240))) != 0) {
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
                                            v216 = NativeSupport.newString(stack);
                                            v240 = v216.intern();
                                            v218 = NewGlobalRef(v240);
                                            v240 = sub_46EF4360ED20(env, 26896, v218);
                                        }
                                        nz.j[47] = v240;
                                        if (((int)(NativeSupport.raw(26897, v239))) != 0) {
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
                                            v220 = NativeSupport.newString(stack);
                                            v239 = v220.intern();
                                            v222 = NewGlobalRef(v239);
                                            v239 = sub_46EF4360ED20(env, 26897, v222);
                                        }
                                        nz.j[48] = v239;
                                        if (((int)(NativeSupport.raw(26899, v238))) != 0) {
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
                                            v224 = NativeSupport.newString(stack);
                                            v238 = v224.intern();
                                            v226 = NewGlobalRef(v238);
                                            v238 = sub_46EF4360ED20(env, 26899, v226);
                                        }
                                        nz.j[49] = v238;
                                        if (((int)(NativeSupport.raw(26900, v237))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v228 = NativeSupport.newString(stack);
                                            v237 = v228.intern();
                                            v230 = NewGlobalRef(v237);
                                            v237 = sub_46EF4360ED20(env, 26900, v230);
                                        }
                                        nz.j[50] = v237;
                                        if (((int)(NativeSupport.raw(26902, v236))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v232 = NativeSupport.newString(stack);
                                            v236 = v232.intern();
                                            v234 = NewGlobalRef(v236);
                                            v236 = sub_46EF4360ED20(env, 26902, v234);
                                        }
                                        nz.j[51] = v236;
                                        return;
                                    }
                                }
                                // label LABEL_119:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v58 = NativeSupport.newString(stack);
                            v281 = v58.intern();
                            v60 = NewGlobalRef(v281);
                            v281 = sub_46EF4360ED20(env, 26813, v60);
                            if (nz.l != 0) {
                                // goto LABEL_39;
                            }
                        }
                        // goto LABEL_119;
                    }
                }
                // goto LABEL_119;
            }
        }
        // goto LABEL_119;
    }

    // native EA: 0x46ef3d732520  ((JJ)Ljava/lang/Class;)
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

        v53 = nz.a(arg0);
        v54 = v53;
        if (nz.j == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= nz.j.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((nz.j[0] == 0) || (v15 = nz.j[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((nz.j[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (nz.class == 0) {
            // goto LABEL_41;
        }
        if (nz.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (nz.l == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, nz.class, nz.l);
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
        if (nz.class == 0) {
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
        if (nz.class == 0) {
            // goto LABEL_41;
        }
        if (nz.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, nz.class, nz.j);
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

    // native EA: 0x46ef3d732d00  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3d733180  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (nz.class == 0) {
            // goto LABEL_4;
        }
        if (nz.a == 0) {
            // goto LABEL_4;
        }
        v30 = nz.a(arg0);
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
                if (nz.class == 0) {
                    // goto LABEL_4;
                }
                if (nz.b == 0) {
                    // goto LABEL_4;
                }
                v30 = nz.b(v30);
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

    // native EA: 0x46ef3d733560  ((JJ)Ljava/lang/reflect/Field;)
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

        if (nz.class == 0) {
            // goto LABEL_4;
        }
        if (nz.a == 0) {
            // goto LABEL_4;
        }
        v150 = nz.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (nz.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (nz.j == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= nz.j.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (nz.j[0] != 0) {
            v16 = nz.j[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (nz.l == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (nz.l == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < nz.l.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (nz.l[0] != 0) {
                        v150 = nz.l[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (nz.l[0] != 0) {
                            v150 = nz.l[0].substring(v151);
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
                            if (nz.class == 0) {
                                // goto LABEL_4;
                            }
                            if (nz.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = nz.b(v150);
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
                            if (nz.l[0] != 0) {
                                v150 = nz.l[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (nz.l[0] != 0) {
                                    v150 = nz.l[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (nz.l[0] != 0) {
                                        v150 = nz.l[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = nz.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (nz.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = nz.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (nz.j == 0) {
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
                                                if (nz.j == 0) {
                                                    // goto LABEL_182;
                                                }
                                                nz.j[(int)v151] = v124;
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
                                                        if (nz.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (nz.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = nz.b(v150);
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
                                            if (nz.l[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = nz.l[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(26906, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 26906, v94);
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
                                                if (((int)(NativeSupport.raw(26910, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 26910, v148);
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
                                            if (nz.l[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = nz.l[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = nz.l[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (nz.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (nz.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = nz.b(&0x6715480E4613);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = nz.l[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (nz.class == 0) {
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
        v108 = nz.j[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (nz.j[0] == 0) {
            // goto LABEL_182;
        }
        v150 = nz.j[0].getKey();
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

    // native EA: 0x46ef3d735540  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3d735cc0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (nz.class == 0) {
            // goto LABEL_4;
        }
        if (nz.a == 0) {
            // goto LABEL_4;
        }
        v37 = nz.a(arg0);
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
                if (nz.class == 0) {
                    // goto LABEL_4;
                }
                if (nz.b == 0) {
                    // goto LABEL_4;
                }
                v37 = nz.b(v37);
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

    // native EA: 0x46ef3d736120  ((JJ)Ljava/lang/reflect/Method;)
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

        if (nz.class == 0) {
            // goto LABEL_4;
        }
        if (nz.a == 0) {
            // goto LABEL_4;
        }
        v315 = nz.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (nz.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (nz.j == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= nz.j.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((nz.j[0] == 0) || (v16 = nz.j[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = nz.j[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (nz.j[0] != 0) {
                v315 = nz.j[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.l == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.l == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.l.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.l[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.l[0].substring(v316);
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
        if (nz.class == 0) {
            // goto LABEL_4;
        }
        if (nz.b == 0) {
            // goto LABEL_4;
        }
        v315 = nz.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.l[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.l[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.l[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.l[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.l[0].substring(v316);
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
                if (nz.class == 0) {
                    // goto LABEL_4;
                }
                if (nz.b == 0) {
                    // goto LABEL_4;
                }
                v315 = nz.b(v315);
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
        if (nz.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (nz.a == 0) {
                // goto LABEL_4;
            }
            v315 = nz.a(&AbstractMap.SimpleImmutableEntry.l[0]);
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
            if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.l[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(26924, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 26924, v105);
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
            if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.l[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = nz.b(&0x6715480E4613);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.l[0].getInterfaces();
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
                            if (nz.class == 0) {
                                // goto LABEL_4;
                            }
                            if (nz.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = nz.b(v315);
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
                        if (nz.j == 0) {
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
                        if (nz.j == 0) {
                            // goto LABEL_289;
                        }
                        nz.j[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(26928, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 26928, v172);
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
                        if (((int)(NativeSupport.raw(26930, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 26930, v197);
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
                        if (nz.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = nz.j[0].getName();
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
                        if (nz.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = nz.j[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.l[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.l[0][0];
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
                                if (((int)(NativeSupport.raw(26933, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 26933, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.l[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.l[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.l[0].toString();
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
                        if (nz.class == 0) {
                            // goto LABEL_4;
                        }
                        if (nz.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = nz.b(&0x6715480E4613);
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
            if (nz.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.j == 0) {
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
        if (Class.j == 0) {
            // goto LABEL_289;
        }
        Class.j[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3d739640  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 230) {
            if ((((int)v138) != 67) && (((int)v138) != 102)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 248) || (((int)v138) == 231)) {
            // label LABEL_11:
            if (nz.class == 0) {
                // goto LABEL_22;
            }
            if (nz.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (nz.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, nz.class, nz.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (nz.j == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, nz.class, nz.j);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (nz.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, nz.class, nz.a, arg4);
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
                        case 248:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 231:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 67:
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
        if (nz.class == 0) {
            // goto LABEL_22;
        }
        if (nz.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, nz.class, nz.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (nz.j == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, nz.class, nz.j);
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
        if (nz.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, nz.class, nz.a, arg4);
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
                                if (v138 == 170) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 80) {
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
        if (((int)(NativeSupport.raw(26949, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 26949, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(26950, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 26950, v110);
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
        if (((int)(NativeSupport.raw(26951, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 26951, v113);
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

    // native EA: 0x46ef3d73b460  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = nz.a(arg0);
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

    // native EA: 0x46ef3d73bae0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (nz.class == 0) {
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
        if (nz.class == 0) {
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
        if (((int)(NativeSupport.raw(26952, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 26952, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(26953, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 26953, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(26954, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 26954, v79);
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
            super.<init>(v86, nz.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3d73cc90  (()V)
    // lift confidence: low
    private static void _66d5e76758db6a994c1eb931ee662474() {
            long v14;
            long v25;
            long v31;
            long v35;
            long v40;
            long v41;
            long v45;
            long v49;
            long v50;
            long v54;
            long v57;
            long v62;
            long v64;
            long v67;
            long v72;
            long v79;
            long v89;
            long v92;
            long v94;
            long v100;
            long v101;
            long v103;
            long v104;
            long v106;
            int v107;
            long v110;
            long v118;
            long v123;
            long v124;
            long v126;
            int v127;
            long v134;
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
            long v156;
            long v157;
            int v158;
            long v159;
            int v166;
            int v171;
            long v177;
            long v180;
            long v183;
            long v186;
            long v192;
            int v193;
            long v194;
            long v196;
            long v198;
            long v200;
            long v202;
            long v204;
            long v206;
            long v208;
            int v209;
            long v214;
            int v215;
            int v219;
            int v220;
            long v221;
            long v223;
            long v225;
            long v226;
            long v228;
            long v231;
            long v233;
            long v235;
            long v237;
            long v239;
            long v241;
            long v243;
            long v245;
            long v246;
            int v248;
            long v254;
            long v260;
            long v262;
            long v268;
            long v278;
            long v285;
            long v287;
            long v293;
            long v295;
            long v299;
            long v303;
            long v307;
            long v312;
            long v313;
            long v315;
            long v319;
            long v320;
            long v321;
            long v323;
            long v327;
            long v330;
            int v331;
            int v332;
            long v349;
            long v355;
            long v363;
            long v366;
            long v369;
            long v372;
            long v378;
            int v379;
            long v380;
            long v382;
            long v384;
            long v386;
            long v388;
            long v390;
            long v392;
            long v394;
            long v406;
            long v409;
            long v410;
            byte v418;
            byte v419;
            byte v420;
            long v433;
            long v434;
            long v435;
            long v436;
            long v439;
            long v440;
            long v441;
            long v442;
            long v443;
            long v444;
            long v445;
            long v446;
            long v447;
            long v460;
            long v461;
            long v476;
            int v477;
            long v489;
            int v490;
            Object[] v491 = new Object[2];
            Object[] v493 = new Object[2];
            Object[] v495 = new Object[4];
            Object[] v497 = new Object[4];
            Object[] v499 = new Object[4];
            Object[] v501 = new Object[149];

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
            // goto LABEL_410;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.OI == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (nz.class == 0) {
            // goto LABEL_4;
        }
        if (nz.a == 0) {
            // goto LABEL_4;
        }
        nz.a = odd.OI(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = nz.a ^ 0x4637DB84F1B4;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (nz.j == 0) {
            // goto LABEL_4;
        }
        nz.j = new Object[(int)52];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (nz.l == 0) {
            // goto LABEL_4;
        }
        nz.l = new String[(int)52];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (nz.a == 0) {
            // goto LABEL_4;
        }
        nz.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v25 = new HashMap();
        if (v25 == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v25 == 0) {
            // goto LABEL_410;
        }
        super.<init>(13);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (nz.class == 0) {
            // goto LABEL_4;
        }
        if (nz.h == 0) {
            // goto LABEL_4;
        }
        nz.h = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(26955, v433))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v62 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v64 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v67 = env;
            NativeSupport.raw(a1, v64, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v64[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v64[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v72 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v62.findStatic();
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
            v79 = new Class[3];
            if (Boolean.class == 0) {
                // goto LABEL_4;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_4;
            }
            v79[0] = Boolean.TYPE;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v89 = GetStaticObjectField(Long.class);
            v79[1] = v89;
            v79[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v92 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v94 = new Object[3];
            v94[0] = v62;
            v94[1] = "\u00aa";
            v94[2] = v92;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v433 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v433 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v100 = NewGlobalRef(v433);
            v433 = sub_46EF4360ED20(a1, 26955, v100);
        }
        v31 = new Object[3];
        v35 = Boolean.valueOf();
        v31[0] = v35;
        v40 = Long.valueOf();
        v31[1] = v40;
        v41 = Long.valueOf();
        v31[2] = v41;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(26956, v447))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v101 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v447 = v101.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v103 = NewGlobalRef(v447);
            v45 = sub_46EF4360ED20(a1, 26956, v103);
        }
        v49 = Cipher.getInstance(v45);
        if (((int)(NativeSupport.raw(26957, v446))) != 0) {
        } else {
            __rdtsc();
            v104 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v446 = v104.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v106 = NewGlobalRef(v446);
            v50 = sub_46EF4360ED20(a1, 26957, v106);
        }
        v54 = new byte[8];
        if (v54 != 0) {
            v434 = HIBYTE(nz.a);
            v439 = SHIBYTE(nz.a);
            v406 = (int)(SHIBYTE(nz.a));
            if ((((int)0) >= v54.length) || (((int)0) < 0)) {
                // label LABEL_413:
                // label LABEL_411:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v54, (int)0, 1, v406);
            while (1) {
                v110 = ((long)(v14 << 8)) >> 56;
                v406 = (int)(((int)(v110 >>> 32)) >>> 32);
                v406 = (byte)v110;
                if (v54 == 0) {
                    break;
                }
                if ((((int)1) >= v54.length) || (((int)1) < 0)) {
                    // goto LABEL_413;
                }
                NativeSupport.setByteArrayRegion(v54, (int)1, 1, v406);
                if (0 < 0xFF) {
                    v107 = 0 + 1;
                } else {
                    v489 = Cipher.getInstance(v45);
                    v490 = SecretKeyFactory.getInstance(v50);
                    SecretKeyFactory.getInstance(v50) = v490;
                }
                v57 = 8 + 8;
                if (8 == 56) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v54 == 0) {
                        break;
                    }
                    super.<init>(v54);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if ((SecretKeyFactory.getInstance(v50)) == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v118 = new IvParameterSpec();
                    if (v118 == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v118 == 0) {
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
                    if (v489 == 0) {
                        break;
                    }
                    v489.init(2, SecretKeyFactory.getInstance(v50).generateSecret(v54), v118);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v409 = new long[72];
                    // goto LABEL_4;
                    if (((int)(NativeSupport.raw(26958, v445))) != 0) {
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
                        v124 = NativeSupport.newString(stack);
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v445 = v124.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v126 = NewGlobalRef(v445);
                        v123 = sub_46EF4360ED20(a1, 26958, v126);
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v127 = sub_46EF4360F510(a1, v123);
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    // label LABEL_137:
                    v409 = v127;
                    v435 = 0;
                    v410 = 8;
                    if (self.substring == 0) {
                        // goto LABEL_4;
                    }
                    if (v123 == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)(NativeSupport.raw(26987, v444))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v135 = NativeSupport.newString(stack);
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v444 = v135.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v137 = NewGlobalRef(v444);
                        v134 = sub_46EF4360ED20(a1, 26987, v137);
                    }
                    if (self.getBytes == 0) {
                        // goto LABEL_4;
                    }
                    if ((v123.substring(0, 8)) != 0) {
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v139 = v123.substring(0, 8).getBytes(v134);
                        if (v139 != 0) {
                            if ((((int)0) < v139.length) && (((int)0) >= 0)) {
                                v141 = GetPrimitiveArrayCritical(v139, 0);
                                ReleasePrimitiveArrayCritical(v139, v141, 2);
                                if ((((int)1) < v139.length) && (((int)1) >= 0)) {
                                    v143 = GetPrimitiveArrayCritical(v139, 0);
                                    ReleasePrimitiveArrayCritical(v139, v143, 2);
                                    if ((((int)2) < v139.length) && (((int)2) >= 0)) {
                                        v145 = GetPrimitiveArrayCritical(v139, 0);
                                        ReleasePrimitiveArrayCritical(v139, v145, 2);
                                        if ((((int)3) < v139.length) && (((int)3) >= 0)) {
                                            v147 = GetPrimitiveArrayCritical(v139, 0);
                                            ReleasePrimitiveArrayCritical(v139, v147, 2);
                                            if ((((int)4) < v139.length) && (((int)4) >= 0)) {
                                                v149 = GetPrimitiveArrayCritical(v139, 0);
                                                ReleasePrimitiveArrayCritical(v139, v149, 2);
                                                if ((((int)5) < v139.length) && (((int)5) >= 0)) {
                                                    v151 = GetPrimitiveArrayCritical(v139, 0);
                                                    ReleasePrimitiveArrayCritical(v139, v151, 2);
                                                    if ((((int)6) < v139.length) && (((int)6) >= 0)) {
                                                        v153 = GetPrimitiveArrayCritical(v139, 0);
                                                        ReleasePrimitiveArrayCritical(v139, v153, 2);
                                                        if ((((int)7) < v139.length) && (((int)7) >= 0)) {
                                                            v155 = GetPrimitiveArrayCritical(v139, 0);
                                                            ReleasePrimitiveArrayCritical(v139, v155, 2);
                                                            v156 = LOBYTE(*(v155 + ((int)7)));
                                                            v157 = new byte[8];
                                                            if (v157 == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v158 = 0 + 1;
                                                            while (1) {
                                                                v435 = v409;
                                                                v410 = v435;
                                                                v406 = (int)(SHIBYTE(v156));
                                                                v171 = jni_558(a1);
                                                                if (((int)0) >= v171) {
                                                                    break;
                                                                }
                                                                if (((int)0) < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v157, (int)0, 1, v406);
                                                                v406 = (int)(SBYTE6(v156));
                                                                if (((int)1) >= v157.length) {
                                                                    break;
                                                                }
                                                                if (((int)1) < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v157, (int)1, 1, v406);
                                                                v406 = (int)(SBYTE5(v156));
                                                                if (((int)2) >= v157.length) {
                                                                    break;
                                                                }
                                                                if (((int)2) < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v157, (int)2, 1, v406);
                                                                v177 = (int)(v156 >>> 32);
                                                                v177 = SBYTE4(v156);
                                                                if (((int)3) >= v157.length) {
                                                                    break;
                                                                }
                                                                if (((int)3) < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v157, (int)3, 1, v177);
                                                                v180 = v156 >> 24;
                                                                v180 = SBYTE3(v156);
                                                                if (((int)4) >= v157.length) {
                                                                    break;
                                                                }
                                                                if (((int)4) < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v157, (int)4, 1, v180);
                                                                v183 = v156 >> 16;
                                                                v183 = SBYTE2(v156);
                                                                if (((int)5) >= v157.length) {
                                                                    break;
                                                                }
                                                                if (((int)5) < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v157, (int)5, 1, v183);
                                                                v186 = v156 >> 8;
                                                                v186 = SBYTE1(v156);
                                                                if (((int)6) >= v157.length) {
                                                                    break;
                                                                }
                                                                if (((int)6) < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v157, (int)6, 1, v186);
                                                                v406 = (int)(((int)(v156 >>> 32)) >>> 32);
                                                                v406 = (byte)v156;
                                                                if ((((int)7) >= v157.length) || (((int)7) < 0)) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v157, (int)7, 1, v406);
                                                                if (Cipher.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.doFinal == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v49 == 0) {
                                                                    // goto LABEL_410;
                                                                }
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v192 = v49.doFinal(v157);
                                                                if ((v49.doFinal(v157)) == 0) {
                                                                    // goto LABEL_410;
                                                                }
                                                                v193 = v49.doFinal(v157).length;
                                                                if (((int)0) >= v193) {
                                                                    break;
                                                                }
                                                                if (((int)0) < 0) {
                                                                    break;
                                                                }
                                                                v194 = GetPrimitiveArrayCritical(v192, 0);
                                                                ReleasePrimitiveArrayCritical(v192, v194, 2);
                                                                if (((int)1) >= v192.length) {
                                                                    break;
                                                                }
                                                                if (((int)1) < 0) {
                                                                    break;
                                                                }
                                                                v196 = GetPrimitiveArrayCritical(v192, 0);
                                                                ReleasePrimitiveArrayCritical(v192, v196, 2);
                                                                if (((int)2) >= v192.length) {
                                                                    break;
                                                                }
                                                                if (((int)2) < 0) {
                                                                    break;
                                                                }
                                                                v198 = GetPrimitiveArrayCritical(v192, 0);
                                                                ReleasePrimitiveArrayCritical(v192, v198, 2);
                                                                if (((int)3) >= v192.length) {
                                                                    break;
                                                                }
                                                                if (((int)3) < 0) {
                                                                    break;
                                                                }
                                                                v200 = GetPrimitiveArrayCritical(v192, 0);
                                                                ReleasePrimitiveArrayCritical(v192, v200, 2);
                                                                if (((int)4) >= v192.length) {
                                                                    break;
                                                                }
                                                                if (((int)4) < 0) {
                                                                    break;
                                                                }
                                                                v202 = GetPrimitiveArrayCritical(v192, 0);
                                                                ReleasePrimitiveArrayCritical(v192, v202, 2);
                                                                if (((int)5) >= v192.length) {
                                                                    break;
                                                                }
                                                                if (((int)5) < 0) {
                                                                    break;
                                                                }
                                                                v204 = GetPrimitiveArrayCritical(v192, 0);
                                                                ReleasePrimitiveArrayCritical(v192, v204, 2);
                                                                if (((int)6) >= v192.length) {
                                                                    break;
                                                                }
                                                                if (((int)6) < 0) {
                                                                    break;
                                                                }
                                                                v206 = GetPrimitiveArrayCritical(v192, 0);
                                                                ReleasePrimitiveArrayCritical(v192, v206, 2);
                                                                if ((((int)7) >= v192.length) || (((int)7) < 0)) {
                                                                    break;
                                                                }
                                                                v208 = GetPrimitiveArrayCritical(v192, 0);
                                                                ReleasePrimitiveArrayCritical(v192, v208, 2);
                                                                if (((int)v410) >= 0xFF) {
                                                                } else {
                                                                    v209 = v410 + 1;
                                                                }
                                                                v410 = v209;
                                                                if (((int)(LOBYTE(*(v155 + ((int)7))))) != 0) {
                                                                    if (v409 == 0) {
                                                                        // goto LABEL_410;
                                                                    }
                                                                    if ((((int)0) >= v409.length) || (((int)0) < 0)) {
                                                                        // goto LABEL_413;
                                                                    }
                                                                    v461 = LOBYTE(*(v155 + ((int)7)));
                                                                    SetLongArrayRegion(v409, (int)0, 1, v461);
                                                                    if (v410 < ((int)v435)) {
                                                                        if (((int)v410) == 255) {
                                                                        } else {
                                                                            v107 = v410 + 1;
                                                                        }
                                                                        v248 = v410 + 8;
                                                                        // goto LABEL_137;
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)(NativeSupport.raw(26990, v443))) != 0) {
                                                                    } else {
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        v221 = NativeSupport.newString(stack);
                                                                        if (String.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (self.intern == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v443 = v221.intern();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v223 = NewGlobalRef(v443);
                                                                        v214 = sub_46EF4360ED20(a1, 26990, v223);
                                                                    }
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v219 = sub_46EF4360F510(a1, v214);
                                                                } else {
                                                                    if ((sub_46EF4360F510(a1, v214)) == 0) {
                                                                        // goto LABEL_410;
                                                                    }
                                                                    v215 = sub_46EF4360F510(a1, v214).length;
                                                                    if ((((int)v214) >= v215) || (((int)v214) < 0)) {
                                                                        // goto LABEL_413;
                                                                    }
                                                                    v460 = v410 + 8;
                                                                    SetLongArrayRegion(v409, (int)v214, 1, v460);
                                                                    if (v410 >= ((int)v435)) {
                                                                        if (nz.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (nz.b == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        nz.b = v49;
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (ConcurrentHashMap.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v254 = new ConcurrentHashMap();
                                                                        if (v254 == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (self. >= init>) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (v254 == 0) {
                                                                            // goto LABEL_410;
                                                                        }
                                                                        super.<init>();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (nz.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (nz.d == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        nz.d = v254;
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (((int)(NativeSupport.raw(27007, v433))) == 0) {
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (lookup == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v260 = Object.lookup();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            // goto LABEL_4;
                                                                            if (Class.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v262 = new Class[3];
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v262[0] = MethodHandles.Lookup.class;
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v262[1] = String.class;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v262[2] = MethodType.class;
                                                                            if (MethodType.methodType == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v268 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.findStatic == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v260.findStatic();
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
                                                                            v278 = new Class[2];
                                                                            v278[0] = Integer.TYPE;
                                                                            if (Long.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Long.TYPE == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v278[1] = Long.TYPE;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v285 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v287 = new Object[3];
                                                                            v287[0] = v260;
                                                                            v287[1] = "a";
                                                                            v287[2] = v285;
                                                                            if (InternalUtil.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v433 = InternalUtil.invokeMethodHandle();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.spreadOf == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v433 = InternalUtil.spreadOf();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v293 = NewGlobalRef(v433);
                                                                            v433 = sub_46EF4360ED20(a1, 27007, v293);
                                                                        }
                                                                        if (Object.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v295 = new Object[2];
                                                                        if (Integer.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (Integer.valueOf == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v299 = Integer.valueOf();
                                                                        v295[0] = v299;
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (Long.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (Long.valueOf == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v303 = Long.valueOf();
                                                                        v295[1] = v303;
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (InternalUtil.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (InternalUtil.invokeSpread == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v307 = InternalUtil.invokeSpread();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (Integer.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (self.intValue == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (nz.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (nz.p == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        nz.p = (int)(v307.intValue());
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (((int)(NativeSupport.raw(27011, v441))) != 0) {
                                                                        } else {
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            v313 = NativeSupport.newString(stack);
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.intern == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v441 = v313.intern();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v315 = NewGlobalRef(v441);
                                                                            v312 = sub_46EF4360ED20(a1, 27011, v315);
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
                                                                        v319 = Cipher.getInstance(v312);
                                                                        if (((int)(NativeSupport.raw(27013, v440))) != 0) {
                                                                        } else {
                                                                            __rdtsc();
                                                                            v321 = NativeSupport.newString(&4522052);
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.intern == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v440 = v321.intern();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v323 = NewGlobalRef(v440);
                                                                            v320 = sub_46EF4360ED20(a1, 27013, v323);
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
                                                                        v327 = new byte[8];
                                                                        if (v327 == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v406 = __PAIR64__((int)(v434 >>> 32), v439);
                                                                        if ((((int)0) >= v327.length) || (((int)0) < 0)) {
                                                                            // goto LABEL_413;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v327, (int)0, 1, v406);
                                                                        while (1) {
                                                                            v410 = 1;
                                                                            v406 = (int)((byte)(((long)(v14 << 8)) >> 56));
                                                                            if (v327 == 0) {
                                                                                // goto LABEL_410;
                                                                            }
                                                                            if ((((int)1) >= v327.length) || (((int)1) < 0)) {
                                                                                // goto LABEL_413;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v327, (int)1, 1, v406);
                                                                            if (v410 >= 0xFF) {
                                                                                v476 = Cipher.getInstance(v312);
                                                                                v477 = SecretKeyFactory.getInstance(v320);
                                                                                SecretKeyFactory.getInstance(v320) = v477;
                                                                            } else {
                                                                                ++v332;
                                                                            }
                                                                            v331 = v410 + 1;
                                                                            v330 = 8 + 8;
                                                                            v435 = 0;
                                                                            if (v330 == 64) {
                                                                                if (DESKeySpec.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (self. >= init>) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (v327 == 0) {
                                                                                    // goto LABEL_410;
                                                                                }
                                                                                super.<init>(v327);
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (SecretKeyFactory.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.generateSecret == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if ((SecretKeyFactory.getInstance(v320)) == 0) {
                                                                                    // goto LABEL_410;
                                                                                }
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (IvParameterSpec.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v349 = new IvParameterSpec();
                                                                                if (v349 == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (IvParameterSpec.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self. >= init>) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (v349 == 0) {
                                                                                    // goto LABEL_410;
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
                                                                                if (v476 == 0) {
                                                                                    // goto LABEL_410;
                                                                                }
                                                                                v476.init(2, SecretKeyFactory.getInstance(v320).generateSecret(v327), v349);
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v355 = new byte[8];
                                                                                if (v355 == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (((int)0) >= v355.length) {
                                                                                    // goto LABEL_413;
                                                                                }
                                                                                if (((int)0) < 0) {
                                                                                    // goto LABEL_413;
                                                                                }
                                                                                v420 = (int)(SHIBYTE(0x344019348372BCC4));
                                                                                NativeSupport.setByteArrayRegion(v355, (int)0, 1, v420);
                                                                                if (((int)1) >= v355.length) {
                                                                                    // goto LABEL_413;
                                                                                }
                                                                                if (((int)1) < 0) {
                                                                                    // goto LABEL_413;
                                                                                }
                                                                                v419 = (int)(SBYTE6(0x344019348372BCC4));
                                                                                NativeSupport.setByteArrayRegion(v355, (int)1, 1, v419);
                                                                                if (((int)2) >= v355.length) {
                                                                                    // goto LABEL_413;
                                                                                }
                                                                                if (((int)2) < 0) {
                                                                                    // goto LABEL_413;
                                                                                }
                                                                                v418 = (int)(SBYTE5(0x344019348372BCC4));
                                                                                NativeSupport.setByteArrayRegion(v355, (int)2, 1, v418);
                                                                                v363 = (int)(0x344019348372BCC4 >>> 32);
                                                                                v363 = SBYTE4(0x344019348372BCC4);
                                                                                if (((int)3) >= v355.length) {
                                                                                    // goto LABEL_413;
                                                                                }
                                                                                if (((int)3) < 0) {
                                                                                    // goto LABEL_413;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v355, (int)3, 1, v363);
                                                                                v366 = 0x344019348372BCC4 >> 24;
                                                                                v366 = SBYTE3(0x344019348372BCC4);
                                                                                if (((int)4) >= v355.length) {
                                                                                    // goto LABEL_413;
                                                                                }
                                                                                if (((int)4) < 0) {
                                                                                    // goto LABEL_413;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v355, (int)4, 1, v366);
                                                                                v369 = 0x344019348372BCC4 >> 16;
                                                                                v369 = SBYTE2(0x344019348372BCC4);
                                                                                if (((int)5) >= v355.length) {
                                                                                    // goto LABEL_413;
                                                                                }
                                                                                if (((int)5) < 0) {
                                                                                    // goto LABEL_413;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v355, (int)5, 1, v369);
                                                                                v372 = 0x344019348372BCC4 >> 8;
                                                                                v372 = SBYTE1(0x344019348372BCC4);
                                                                                if (((int)6) >= v355.length) {
                                                                                    // goto LABEL_413;
                                                                                }
                                                                                if (((int)6) < 0) {
                                                                                    // goto LABEL_413;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v355, (int)6, 1, v372);
                                                                                if ((((int)7) >= v355.length) || (((int)7) < 0)) {
                                                                                    // goto LABEL_413;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v355, (int)7, 1, &0x344019348372BCC4);
                                                                                if (Cipher.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.doFinal == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (v319 == 0) {
                                                                                    // goto LABEL_410;
                                                                                }
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v378 = v319.doFinal(v355);
                                                                                if ((v319.doFinal(v355)) == 0) {
                                                                                    // goto LABEL_410;
                                                                                }
                                                                                v379 = v319.doFinal(v355).length;
                                                                                if ((((int)0) < v379) && (((int)0) >= 0)) {
                                                                                    v380 = GetPrimitiveArrayCritical(v378, 0);
                                                                                    ReleasePrimitiveArrayCritical(v378, v380, 2);
                                                                                    if ((((int)1) < v378.length) && (((int)1) >= 0)) {
                                                                                        v382 = GetPrimitiveArrayCritical(v378, 0);
                                                                                        ReleasePrimitiveArrayCritical(v378, v382, 2);
                                                                                        if ((((int)2) < v378.length) && (((int)2) >= 0)) {
                                                                                            v384 = GetPrimitiveArrayCritical(v378, 0);
                                                                                            ReleasePrimitiveArrayCritical(v378, v384, 2);
                                                                                            if ((((int)3) < v378.length) && (((int)3) >= 0)) {
                                                                                                v386 = GetPrimitiveArrayCritical(v378, 0);
                                                                                                ReleasePrimitiveArrayCritical(v378, v386, 2);
                                                                                                if ((((int)4) < v378.length) && (((int)4) >= 0)) {
                                                                                                    v388 = GetPrimitiveArrayCritical(v378, 0);
                                                                                                    ReleasePrimitiveArrayCritical(v378, v388, 2);
                                                                                                    if ((((int)5) < v378.length) && (((int)5) >= 0)) {
                                                                                                        v390 = GetPrimitiveArrayCritical(v378, 0);
                                                                                                        ReleasePrimitiveArrayCritical(v378, v390, 2);
                                                                                                        if ((((int)6) < v378.length) && (((int)6) >= 0)) {
                                                                                                            v392 = GetPrimitiveArrayCritical(v378, 0);
                                                                                                            ReleasePrimitiveArrayCritical(v378, v392, 2);
                                                                                                            if ((((int)7) < v378.length) && (((int)7) >= 0)) {
                                                                                                                v394 = GetPrimitiveArrayCritical(v378, 0);
                                                                                                                ReleasePrimitiveArrayCritical(v378, v394, 2);
                                                                                                                if (((int)(v435 - 255)) <= 0xFFFFFEFF) {
                                                                                                                }
                                                                                                                nz.i = 0x344019348372BCC4;
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                // goto LABEL_413;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (((int)v49) == 255) {
                                                                    } else {
                                                                        v220 = v49 + 1;
                                                                    }
                                                                }
                                                                v436 = v220;
                                                                v409 = v435;
                                                                v166 = v410 + 8;
                                                                if (String.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.substring == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v49 == 0) {
                                                                    // goto LABEL_410;
                                                                }
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(26991, v442))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v226 = NativeSupport.newString(stack);
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v442 = v226.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v228 = NewGlobalRef(v442);
                                                                    v225 = sub_46EF4360ED20(a1, 26991, v228);
                                                                }
                                                                if (self.getBytes == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if ((v49.substring(v410, v166)) == 0) {
                                                                    // goto LABEL_410;
                                                                }
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v139 = v49.substring(v410, v166).getBytes(v225);
                                                                if (v139 == 0) {
                                                                    // goto LABEL_410;
                                                                }
                                                                if (((int)0) >= v139.length) {
                                                                    // goto LABEL_413;
                                                                }
                                                                if (((int)0) < 0) {
                                                                    // goto LABEL_413;
                                                                }
                                                                v231 = GetPrimitiveArrayCritical(v139, 0);
                                                                ReleasePrimitiveArrayCritical(v139, v231, 2);
                                                                if (((int)1) >= v139.length) {
                                                                    // goto LABEL_413;
                                                                }
                                                                if (((int)1) < 0) {
                                                                    // goto LABEL_413;
                                                                }
                                                                v233 = GetPrimitiveArrayCritical(v139, 0);
                                                                ReleasePrimitiveArrayCritical(v139, v233, 2);
                                                                if (((int)2) >= v139.length) {
                                                                    // goto LABEL_413;
                                                                }
                                                                if (((int)2) < 0) {
                                                                    // goto LABEL_413;
                                                                }
                                                                v235 = GetPrimitiveArrayCritical(v139, 0);
                                                                ReleasePrimitiveArrayCritical(v139, v235, 2);
                                                                if (((int)3) >= v139.length) {
                                                                    // goto LABEL_413;
                                                                }
                                                                if (((int)3) < 0) {
                                                                    // goto LABEL_413;
                                                                }
                                                                v237 = GetPrimitiveArrayCritical(v139, 0);
                                                                ReleasePrimitiveArrayCritical(v139, v237, 2);
                                                                if (((int)4) >= v139.length) {
                                                                    // goto LABEL_413;
                                                                }
                                                                if (((int)4) < 0) {
                                                                    // goto LABEL_413;
                                                                }
                                                                v239 = GetPrimitiveArrayCritical(v139, 0);
                                                                ReleasePrimitiveArrayCritical(v139, v239, 2);
                                                                if (((int)5) >= v139.length) {
                                                                    // goto LABEL_413;
                                                                }
                                                                if (((int)5) < 0) {
                                                                    // goto LABEL_413;
                                                                }
                                                                v241 = GetPrimitiveArrayCritical(v139, 0);
                                                                ReleasePrimitiveArrayCritical(v139, v241, 2);
                                                                if (((int)6) >= v139.length) {
                                                                    // goto LABEL_413;
                                                                }
                                                                if (((int)6) < 0) {
                                                                    // goto LABEL_413;
                                                                }
                                                                v243 = GetPrimitiveArrayCritical(v139, 0);
                                                                ReleasePrimitiveArrayCritical(v139, v243, 2);
                                                                if ((((int)7) >= v139.length) || (((int)7) < 0)) {
                                                                    // goto LABEL_413;
                                                                }
                                                                v245 = GetPrimitiveArrayCritical(v139, 0);
                                                                ReleasePrimitiveArrayCritical(v139, v245, 2);
        // [invalid target] (int)((LOWORD(*(v243 + ((int)6)))) << 8) = (LOBYTE(*(v245 + ((int)7)))) | ((int)((int)((LOWORD(*(v243 + ((int)6)))) << 8)));
                                                                v246 = (int)((LOWORD(*(v243 + ((int)6)))) << 8);
                                                                v159 = new byte[8];
                                                                v158 = v158 + 1;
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
                            // goto LABEL_413;
                        }
                    }
                    break;
                }
            }
            // label LABEL_410:
            // goto LABEL_411;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
