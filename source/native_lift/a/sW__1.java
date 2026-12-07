package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/sW
public class sW implements FE {

    private static int w; // I
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long[] e; // [J
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map g; // Ljava/util/Map;
    private static long h; // J
    private static Object[] i; // [Ljava/lang/Object;
    private static String[] j; // [Ljava/lang/String;

    public sW() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef401e4280  ((La/sG;)Z)
    // lift confidence: low
    public boolean y(sG arg0) {
            long v9;
            long v14;
            long v15;
            long v16;
            long v19;
            long v21;
            long v26;
            long v27;
            long v31;
            long v32;
            long v35;
            long v37;
            long v44;
            long v49;
            long v58;
            long v60;
            long v66;
            long v73;
            Object[] v77 = new Object[5];
            Object[] v78 = new Object[9];

        v9 = sW.a ^ 0x2623E08B880E;
        if (Object.class == 0) {
            // goto LABEL_11;
        }
        // goto LABEL_11;
        if (Long.class == 0) {
            // goto LABEL_11;
        }
        if (Long.class == 0) {
            // goto LABEL_11;
        }
        v14 = env;
        if (Long.valueOf == 0) {
            // label LABEL_65:
            v16 = NativeSupport.raw(a1);
            // goto LABEL_12;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_11;
        }
        v15 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        v9[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_11;
        }
        arg0[0] = /*value unresolved*/ null;
        v14 = env;
        return false;
        // goto LABEL_11;
        // goto LABEL_65;
        // label LABEL_11:
        v16 = NativeSupport.exceptionOccurred();
        // goto LABEL_12;
        v73 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_11;
        v16 = NativeSupport.raw(a1);
        // label LABEL_12:
        v19 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_27;
        }
        if ((NativeSupport.raw(a1, v16, Pl.class)) == 0) {
            // label LABEL_27:
            v32 = env;
            // goto LABEL_28;
        }
        if (((int)(NativeSupport.raw(20096, stack))) == 0) {
            v35 = Object.lookup();
            return false;
            v37 = new Class[3];
            v37[0] = MethodHandles.Lookup.class;
            v37[1] = String.class;
            v37[2] = MethodType.class;
            v44 = MethodType.methodType();
            return false;
            v35.findStatic();
            return false;
            v49 = new Class[3];
            v49[0] = Object.class;
            v49[1] = Long.TYPE;
            v49[2] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v35;
            v60[1] = "f";
            v60[2] = v58;
            v66 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v21 = new Object[3];
        v21[0] = v16;
        v26 = Long.valueOf();
        v21[1] = v26;
        v27 = Long.valueOf();
        v21[2] = v27;
        v31 = InternalUtil.invokeSpread();
        if (v31 != 0) {
            v32 = env;
            // label LABEL_28:
            NativeSupport.raw(a1);
            return false;
        }
    }

    public Nh x(String arg0, sG arg1) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef401e5140  (([Ljava/lang/Object;)I)
    // lift confidence: low
    private static int A(Object[] arg0) {
            byte v7;
            int v10;
            byte v17;
            byte v21;
            long v26;
            long v31;
            long v32;
            long v36;
            int v38;
            int v40;
            long v43;
            long v46;
            long v51;
            long v58;
            long v61;
            long v70;
            long v72;
            long v78;
            long v80;
            long v85;
            long v86;
            long v90;
            int v92;
            int v94;
            long v96;
            long v98;
            long v104;
            long v111;
            long v114;
            long v123;
            long v125;
            long v131;
            long v133;
            long v138;
            long v139;
            long v141;
            long v143;
            long v146;
            long v151;
            long v160;
            long v169;
            long v171;
            long v177;
            long v181;
            int v183;
            int v185;
            long v187;
            long v189;
            long v195;
            long v203;
            long v212;
            long v214;
            long v220;
            long v222;
            long v227;
            long v228;
            long v231;
            long v234;
            long v236;
            long v242;
            long v250;
            long v259;
            long v261;
            long v265;
            long v267;
            long v272;
            long v273;
            long v277;
            int v279;
            int v280;
            int v282;
            long v284;
            long v286;
            long v292;
            long v299;
            long v308;
            long v310;
            long v316;
            long v318;
            long v323;
            long v324;
            long v327;
            long v330;
            long v332;
            long v338;
            long v346;
            long v355;
            long v357;
            long v361;
            long v363;
            long v369;
            long v370;
            long v374;
            long v386;
            long v387;
            long v388;
            long v389;
            long v390;
            long v391;
            long v392;

        if (arg0.length <= 0) {
            // goto LABEL_10;
        }
        v7 = arg0[0] instanceof Integer;
        if (v7 == 0) {
            // goto LABEL_42;
        }
        if (arg0[0] == 0) {
            // goto LABEL_46;
        }
        v10 = arg0[0].intValue();
        if (arg0.length <= 1) {
            // label LABEL_10:
            // goto LABEL_43;
        }
        v17 = arg0[1] instanceof Long;
        if (v17 == 0) {
            // goto LABEL_42;
        }
        if (arg0[1] == 0) {
            // label LABEL_46:
            // label LABEL_43:
            // label LABEL_44:
            return 0;
            return 0;
        }
        arg0[1].longValue();
        if (arg0.length <= 2) {
            // goto LABEL_10;
        }
        v21 = arg0[2] instanceof wq;
        if (v21 == 0) {
            // label LABEL_42:
            // goto LABEL_43;
        }
        if (((int)(NativeSupport.raw(20095, v386))) == 0) {
            v388 = Object.lookup();
            return 0;
            v43 = new Class[3];
            v46 = env;
            NativeSupport.raw(a1, v43, 0, MethodHandles.Lookup.class);
            v43[1] = String.class;
            v43[2] = MethodType.class;
            v51 = MethodType.methodType();
            v388.findStatic();
            v58 = new Class[3];
            v61 = env;
            NativeSupport.raw(a1, v58, 0, Object.class);
            v58[1] = Long.TYPE;
            v58[2] = Long.TYPE;
            v70 = MethodType.methodType();
            v72 = new Object[3];
            v72[0] = v388;
            v72[1] = "q";
            v72[2] = v70;
            v386 = InternalUtil.invokeMethodHandle();
            v386 = InternalUtil.spreadOf();
            v78 = NewGlobalRef(v386);
            v386 = sub_46EF4360ED20(a1, 20095, v78);
        }
        v26 = new Object[3];
        v26[0] = arg0[2];
        v31 = Long.valueOf();
        v26[1] = v31;
        v32 = Long.valueOf();
        v26[2] = v32;
        v36 = InternalUtil.invokeSpread();
        v38 = v36.intValue();
        v388 = v10;
        if (v38 == (-1)) {
        } else {
            if (v38 == 0) {
            }
            v40 = ((int)v388) % v38;
        }
        v392 = v40;
        if (((int)(NativeSupport.raw(20098, v386))) == 0) {
            v96 = Object.lookup();
            return 0;
            v98 = new Class[3];
            v98[0] = MethodHandles.Lookup.class;
            v98[1] = String.class;
            v98[2] = MethodType.class;
            v104 = MethodType.methodType();
            return 0;
            v390 = v96.findStatic();
            v111 = new Class[3];
            v114 = env;
            NativeSupport.raw(a1, v111, 0, Object.class);
            v111[1] = Long.TYPE;
            v111[2] = Long.TYPE;
            v123 = MethodType.methodType();
            v125 = new Object[3];
            v125[0] = v96;
            v125[1] = "q";
            v125[2] = v123;
            v386 = InternalUtil.invokeMethodHandle();
            v386 = InternalUtil.spreadOf();
            v131 = NewGlobalRef(v386);
            v386 = sub_46EF4360ED20(a1, 20098, v131);
        }
        v80 = new Object[3];
        v80[0] = arg0[2];
        v85 = Long.valueOf();
        v80[1] = v85;
        v86 = Long.valueOf();
        v80[2] = v86;
        v90 = InternalUtil.invokeSpread();
        v92 = v90.intValue();
        if (v92 == (-1)) {
            v94 = -v10;
        } else {
            if (v92 == 0) {
            }
            v94 = ((int)v388) / v92;
        }
        if (((int)(NativeSupport.raw(20101, v386))) == 0) {
            v141 = Object.lookup();
            return 0;
            v143 = new Class[3];
            v146 = env;
            NativeSupport.raw(a1, v143, 0, MethodHandles.Lookup.class);
            v143[1] = String.class;
            v143[2] = MethodType.class;
            v151 = MethodType.methodType();
            v390 = v141.findStatic();
            v160 = new Class[3];
            v160[0] = Object.class;
            v160[1] = Long.TYPE;
            v160[2] = Long.TYPE;
            v169 = MethodType.methodType();
            v171 = new Object[3];
            v171[0] = v141;
            v171[1] = "q";
            v171[2] = v169;
            v386 = InternalUtil.invokeMethodHandle();
            v386 = InternalUtil.spreadOf();
            v177 = NewGlobalRef(v386);
            v386 = sub_46EF4360ED20(a1, 20101, v177);
        }
        v133 = new Object[3];
        v133[0] = arg0[2];
        v138 = Long.valueOf();
        v133[1] = v138;
        v139 = Long.valueOf();
        v133[2] = v139;
        v181 = InternalUtil.invokeSpread();
        v183 = v181.intValue();
        if (v183 == (-1)) {
        } else {
            if (v183 == 0) {
            }
            v185 = v94 % v183;
        }
        v390 = v185;
        if (((int)(NativeSupport.raw(20102, v386))) == 0) {
            v187 = Object.lookup();
            return 0;
            v189 = new Class[3];
            v189[0] = MethodHandles.Lookup.class;
            v189[1] = String.class;
            v189[2] = MethodType.class;
            v195 = MethodType.methodType();
            return 0;
            v387 = v187.findStatic();
            v203 = new Class[3];
            v203[0] = Object.class;
            v203[1] = Long.TYPE;
            v203[2] = Long.TYPE;
            v212 = MethodType.methodType();
            v214 = new Object[3];
            v214[0] = v187;
            v214[1] = "q";
            v214[2] = v212;
            v386 = InternalUtil.invokeMethodHandle();
            v386 = InternalUtil.spreadOf();
            v220 = NewGlobalRef(v386);
            v386 = sub_46EF4360ED20(a1, 20102, v220);
        }
        v222 = new Object[3];
        v222[0] = arg0[2];
        v227 = Long.valueOf();
        v222[1] = v227;
        v228 = Long.valueOf();
        v222[2] = v228;
        v231 = InternalUtil.invokeSpread();
        v389 = v231.intValue();
        if (((int)(NativeSupport.raw(20104, v386))) == 0) {
            v234 = Object.lookup();
            return 0;
            v236 = new Class[3];
            v236[0] = MethodHandles.Lookup.class;
            v236[1] = String.class;
            v236[2] = MethodType.class;
            v242 = MethodType.methodType();
            return 0;
            v391 = v234.findStatic();
            v250 = new Class[3];
            v250[0] = Object.class;
            v250[1] = Long.TYPE;
            v250[2] = Long.TYPE;
            v259 = MethodType.methodType();
            v261 = new Object[3];
            v261[0] = v234;
            v261[1] = "q";
            v261[2] = v259;
            v386 = InternalUtil.invokeMethodHandle();
            v386 = InternalUtil.spreadOf();
            v265 = NewGlobalRef(v386);
            v386 = sub_46EF4360ED20(a1, 20104, v265);
        }
        v267 = new Object[3];
        v267[0] = arg0[2];
        v272 = Long.valueOf();
        v267[1] = v272;
        v273 = Long.valueOf();
        v267[2] = v273;
        v277 = InternalUtil.invokeSpread();
        v279 = v277.intValue();
        v280 = v389 * v279;
        if (v280 == (-1)) {
            v282 = -v10;
        } else {
            if (v280 == 0) {
            }
            v282 = ((int)v388) / v280;
        }
        v387 = v282;
        if (((int)(NativeSupport.raw(20107, v386))) == 0) {
            v284 = Object.lookup();
            return 0;
            v286 = new Class[3];
            v286[0] = MethodHandles.Lookup.class;
            v286[1] = String.class;
            v286[2] = MethodType.class;
            v292 = MethodType.methodType();
            return 0;
            v388 = v284.findStatic();
            v299 = new Class[3];
            v299[0] = Object.class;
            v299[1] = Long.TYPE;
            v299[2] = Long.TYPE;
            v308 = MethodType.methodType();
            v310 = new Object[3];
            v310[0] = v284;
            v310[1] = "q";
            v310[2] = v308;
            v386 = InternalUtil.invokeMethodHandle();
            v386 = InternalUtil.spreadOf();
            v316 = NewGlobalRef(v386);
            v386 = sub_46EF4360ED20(a1, 20107, v316);
        }
        v318 = new Object[3];
        v318[0] = arg0[2];
        v323 = Long.valueOf();
        v318[1] = v323;
        v324 = Long.valueOf();
        v318[2] = v324;
        v327 = InternalUtil.invokeSpread();
        v389 = v327.intValue();
        if (((int)(NativeSupport.raw(20110, v386))) == 0) {
            v330 = Object.lookup();
            return 0;
            v332 = new Class[3];
            v332[0] = MethodHandles.Lookup.class;
            v332[1] = String.class;
            v332[2] = MethodType.class;
            v338 = MethodType.methodType();
            return 0;
            v391 = v330.findStatic();
            v346 = new Class[3];
            v346[0] = Object.class;
            v346[1] = Long.TYPE;
            v346[2] = Long.TYPE;
            v355 = MethodType.methodType();
            v357 = new Object[3];
            v357[0] = v330;
            v357[1] = "q";
            v357[2] = v355;
            v386 = InternalUtil.invokeMethodHandle();
            v386 = InternalUtil.spreadOf();
            v361 = NewGlobalRef(v386);
            v386 = sub_46EF4360ED20(a1, 20110, v361);
        }
        v363 = new Object[3];
        v363[0] = arg0[2];
        v369 = Long.valueOf();
        v363[1] = v369;
        v370 = Long.valueOf();
        v363[2] = v370;
        v374 = InternalUtil.invokeSpread();
        v374.intValue();
    }

    // native EA: 0x46ef401e97e0  (([Ljava/lang/Object;)[La/i9;)
    // lift confidence: low
    private static i9[] D(Object[] arg0) {
            byte v7;
            long v16;
            long v18;
            long v23;
            long v24;
            long v28;
            long v30;
            long v35;
            long v36;
            long v40;
            int v45;
            long v51;
            long v53;
            long v59;
            long v68;
            long v79;
            long v81;
            long v87;
            long v89;
            long v93;
            long v98;
            long v99;
            long v103;
            int v105;
            long v113;
            long v115;
            long v118;
            long v124;
            long v127;
            long v133;
            long v136;
            long v138;
            long v144;
            long v146;
            long v148;
            long v151;
            long v156;
            long v162;
            long v165;
            long v172;
            long v174;
            long v178;
            long v186;
            long v190;
            long v193;
            long v198;
            long v199;
            long v203;
            int v206;
            int v213;
            long v220;
            long v222;
            long v229;
            long v238;
            long v249;
            long v251;
            long v257;
            long v259;
            long v263;
            long v268;
            long v269;
            long v273;
            int v277;
            long v281;
            int v286;
            long v300;
            long v302;
            long v308;
            long v313;
            long v322;
            long v324;
            long v330;
            long v331;
            long v333;
            long v335;
            long v340;
            long v341;
            long v345;
            long v347;
            long v349;
            long v356;
            long v361;
            long v370;
            long v372;
            long v378;
            long v379;
            long v381;
            long v385;
            long v387;
            long v394;
            long v399;
            long v408;
            long v410;
            long v416;
            long v418;
            long v423;
            long v424;
            long v428;
            long v429;
            Object[] v439 = new Object[4];
            long v453;
            long v454;
            long v462;
            long v463;
            long v464;
            long v468;
            long v469;
            long v470;
            long v471;
            long v472;
            long v473;
            long v474;
            long v475;

        v472.m256i_i32[0] = 0;
        if (arg0 == 0) {
            // goto LABEL_407;
        }
        if (arg0.length <= 0) {
            // label LABEL_106:
            // goto LABEL_408;
        }
        if (Long.class == 0) {
            // goto LABEL_410;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_108:
            // goto LABEL_408;
        }
        if (Long.class == 0) {
            // goto LABEL_410;
        }
        if (self.longValue == 0) {
            // goto LABEL_410;
        }
        if (arg0[0] == 0) {
            // goto LABEL_407;
        }
        v471 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_410;
        }
        v472.m256i_i32[0] = 1;
        if (arg0 == 0) {
            // label LABEL_407:
            // label LABEL_408:
            // goto LABEL_410;
        }
        if (v472.m256i_i32[0] >= arg0.length) {
            // goto LABEL_106;
        }
        v471 = arg0[length];
        if (sG.class == 0) {
            // goto LABEL_410;
        }
        if ((v471 instanceof sG) == 0) {
            // label LABEL_281:
            // goto LABEL_108;
        }
        if (sW.class == 0) {
            // goto LABEL_410;
        }
        if (sW.a == 0) {
            // goto LABEL_410;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_410;
        }
        v16 = sW.a ^ v471;
        v472.m256i_i64[0] = 0x6D4655394E79;
        if (((int)(NativeSupport.raw(20105, v475))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_410;
            }
            if (lookup == 0) {
                // goto LABEL_410;
            }
            v113 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_410;
            }
            // goto LABEL_410;
            if (Class.class == 0) {
                // goto LABEL_410;
            }
            v115 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_410;
            }
            v118 = env;
            NativeSupport.raw(a1, v115, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_410;
            }
            v115[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_410;
            }
            v115[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_410;
            }
            v124 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_410;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_410;
            }
            if (self.findStatic == 0) {
                // goto LABEL_410;
            }
            v474 = v113.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_410;
            }
            // goto LABEL_410;
            if (Class.class == 0) {
                // goto LABEL_410;
            }
            v127 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_410;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_410;
            }
            v133 = GetStaticObjectField(Long.class);
            v127[0] = v133;
            v127[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_410;
            }
            v136 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_410;
            }
            if (Object.class == 0) {
                // goto LABEL_410;
            }
            v138 = new Object[3];
            v138[0] = v113;
            v138[1] = "f";
            v138[2] = v136;
            if (InternalUtil.class == 0) {
                // goto LABEL_410;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_410;
            }
            v475 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_410;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_410;
            }
            v475 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_410;
            }
            v144 = NewGlobalRef(v475);
            v475 = sub_46EF4360ED20(a1, 20105, v144);
        }
        if (Object.class == 0) {
            // goto LABEL_410;
        }
        v18 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_410;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_410;
        }
        v23 = Long.valueOf();
        v18[0] = v23;
        if (NativeSupport.hasException()) {
            // goto LABEL_410;
        }
        v24 = Long.valueOf();
        v18[1] = v24;
        if (NativeSupport.hasException()) {
            // goto LABEL_410;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_410;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_410;
        }
        v28 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_410;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_410;
        }
        v472.m256i_i64[0] = 0x68A6F372D40DE4BE;
        v472.m256i_i64[1] = v16;
        if (((int)(NativeSupport.raw(20108, v475))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_410;
            }
            if (lookup == 0) {
                // goto LABEL_410;
            }
            v146 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_410;
            }
            // goto LABEL_410;
            if (Class.class == 0) {
                // goto LABEL_410;
            }
            v148 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_410;
            }
            v151 = env;
            NativeSupport.raw(a1, v148, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_410;
            }
            v148[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_410;
            }
            v148[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_410;
            }
            v156 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_410;
            }
            if (sW.class == 0) {
                // goto LABEL_410;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_410;
            }
            if (self.findStatic == 0) {
                // goto LABEL_410;
            }
            v146.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_410;
            }
            // goto LABEL_410;
            if (Class.class == 0) {
                // goto LABEL_410;
            }
            v162 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_410;
            }
            v165 = env;
            NativeSupport.raw(a1, v162, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_410;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_410;
            }
            v162[1] = Long.TYPE;
            v162[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_410;
            }
            v172 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_410;
            }
            if (Object.class == 0) {
                // goto LABEL_410;
            }
            v174 = new Object[3];
            v174[0] = v146;
            v174[1] = "q";
            v174[2] = v172;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_410;
            }
            v475 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_410;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_410;
            }
            v475 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_410;
            }
            v178 = NewGlobalRef(v475);
            v475 = sub_46EF4360ED20(a1, 20108, v178);
        }
        if (Object.class == 0) {
            // goto LABEL_410;
        }
        v30 = new Object[3];
        v30[0] = v471;
        if (Long.class == 0) {
            // goto LABEL_410;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_410;
        }
        v35 = Long.valueOf();
        v30[1] = v35;
        if (NativeSupport.hasException()) {
            // goto LABEL_410;
        }
        v36 = Long.valueOf();
        v30[2] = v36;
        if (NativeSupport.hasException()) {
            // goto LABEL_410;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_410;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_410;
        }
        v40 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_410;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_410;
        }
        if (Set.class == 0) {
            // goto LABEL_410;
        }
        if (self.iterator == 0) {
            // goto LABEL_410;
        }
        if (v40 == 0) {
            // goto LABEL_407;
        }
        v471 = v40.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_410;
        }
        if (Iterator.class == 0) {
            // goto LABEL_410;
        }
        v453 = v16 ^ 0x6D4655394E79;
        while (1) {
            v469 = 0;
            if (self.hasNext == 0) {
                // goto LABEL_410;
            }
            if (v471 == 0) {
                // goto LABEL_407;
            }
            v470 = (int)(v471.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_410;
            }
            if (((int)v470) == 0) {
                // label LABEL_168:
                if (v16 <= 0) {
                    // goto LABEL_177;
                }
                v470 = -1;
                if (v28 == 0) {
                    // goto LABEL_179;
                }
                if ((-1) >= 0) {
                    // goto LABEL_177;
                }
                v470 = 0;
                v186 = new i9[(int)v470];
                if (v186 != 0) {
                    if (0 != 0) {
                        // label LABEL_174:
                        PopLocalFrame(v186);
                    }
                    return null;
                }
                v331 = NativeSupport.exceptionOccurred();
                v333 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v331, Pl.class)) != 0) {
                        v472.m256i_i64[0] = v16;
                        if (((int)(NativeSupport.raw(20116, v475))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_410;
                            }
                            if (lookup == 0) {
                                // goto LABEL_410;
                            }
                            v347 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_410;
                            }
                            // goto LABEL_410;
                            if (Class.class == 0) {
                                // goto LABEL_410;
                            }
                            v349 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_410;
                            }
                            v349[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_410;
                            }
                            v349[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_410;
                            }
                            v349[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_410;
                            }
                            v356 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_410;
                            }
                            // goto LABEL_410;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_410;
                            }
                            if (self.findStatic == 0) {
                                // goto LABEL_410;
                            }
                            v468 = v347.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_410;
                            }
                            // goto LABEL_410;
                            if (Class.class == 0) {
                                // goto LABEL_410;
                            }
                            v361 = new Class[3];
                            if (Object.class == 0) {
                                // goto LABEL_410;
                            }
                            v361[0] = Object.class;
                            if (Long.class == 0) {
                                // goto LABEL_410;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_410;
                            }
                            v361[1] = Long.TYPE;
                            v361[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_410;
                            }
                            v370 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_410;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_410;
                            }
                            v372 = new Object[3];
                            v372[0] = v347;
                            v372[1] = "f";
                            v372[2] = v370;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_410;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_410;
                            }
                            v475 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_410;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_410;
                            }
                            v475 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_410;
                            }
                            v378 = NewGlobalRef(v475);
                            v475 = sub_46EF4360ED20(a1, 20116, v378);
                        }
                        if (Object.class == 0) {
                            // goto LABEL_410;
                        }
                        v335 = new Object[3];
                        v335[0] = v331;
                        if (Long.class == 0) {
                            // goto LABEL_410;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_410;
                        }
                        v340 = Long.valueOf();
                        v335[1] = v340;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_410;
                        }
                        v341 = Long.valueOf();
                        v335[2] = v341;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_410;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_410;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_410;
                        }
                        v345 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_410;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_410;
                        }
                        if (v345 != 0) {
                            // goto LABEL_406;
                        }
                        // goto LABEL_328;
                    }
                } else {
                    // label LABEL_413:
                    NativeSupport.raw(a1);
                }
                // label LABEL_414:
                v429 = env;
                // goto LABEL_415;
            }
            if (self.next == 0) {
                // goto LABEL_410;
            }
            if (v471 == 0) {
                // goto LABEL_165;
            }
            v470 = v471.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_410;
            }
            if (String.class == 0) {
                // goto LABEL_410;
            }
            if ((v470 instanceof String) == 0) {
                // label LABEL_165:
                // label LABEL_166:
                if (0 == 0) {
                    return null;
                }
                // goto LABEL_411;
                // label LABEL_410:
                if (0 == 0) {
                    return null;
                }
                // goto LABEL_411;
            }
            if (v468 >= 0xE36CF9BF2A9BA59E) {
                break;
            }
            if (v28 == 0) {
                // goto LABEL_168;
            }
            // label LABEL_101:
            if (((int)v469) >= 0xFF) {
            } else {
                v105 = v469 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_410;
            }
        }
        if (v28 != 0) {
            v470 = -1;
            v472.m256i_i64[0] = v470;
            v472.m256i_i32[2] = -1;
            v472.m256i_i64[2] = 0x68AB34B57A1B9396;
            v472.m256i_i64[3] = v468;
            if (((int)(NativeSupport.raw(20111, v475))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_410;
                }
                if (lookup == 0) {
                    // goto LABEL_410;
                }
                v51 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_410;
                }
                // goto LABEL_410;
                if (Class.class == 0) {
                    // goto LABEL_410;
                }
                v53 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_410;
                }
                v53[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_410;
                }
                v53[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_410;
                }
                v53[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_410;
                }
                v59 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_410;
                }
                // goto LABEL_410;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_410;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_410;
                }
                v462 = v51.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_410;
                }
                if (Integer.class == 0) {
                    // goto LABEL_410;
                }
                if (Integer.TYPE == 0) {
                    // goto LABEL_410;
                }
                if (Class.class == 0) {
                    // goto LABEL_410;
                }
                v68 = new Class[5];
                if (Object.class == 0) {
                    // goto LABEL_410;
                }
                v68[0] = Object.class;
                v68[1] = Object.class;
                v68[2] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_410;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_410;
                }
                v68[3] = Long.TYPE;
                v68[4] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_410;
                }
                v79 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_410;
                }
                if (Object.class == 0) {
                    // goto LABEL_410;
                }
                v81 = new Object[3];
                v81[0] = v51;
                v81[1] = "q";
                v81[2] = v79;
                if (InternalUtil.class == 0) {
                    // goto LABEL_410;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_410;
                }
                v475 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_410;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_410;
                }
                v475 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_410;
                }
                v87 = NewGlobalRef(v475);
                v475 = sub_46EF4360ED20(a1, 20111, v87);
            }
            if (Object.class == 0) {
                // goto LABEL_410;
            }
            v89 = new Object[5];
            v89[0] = v471;
            v89[1] = v472.m256i_i64[0];
            if (Integer.class == 0) {
                // goto LABEL_410;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_410;
            }
            v93 = Integer.valueOf();
            v89[2] = v93;
            if (NativeSupport.hasException()) {
                // goto LABEL_410;
            }
            if (Long.class == 0) {
                // goto LABEL_410;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_410;
            }
            v98 = Long.valueOf();
            v89[3] = v98;
            if (NativeSupport.hasException()) {
                // goto LABEL_410;
            }
            v99 = Long.valueOf();
            v89[4] = v99;
            if (NativeSupport.hasException()) {
                // goto LABEL_410;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_410;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_410;
            }
            v103 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_410;
            }
            if (Integer.class == 0) {
                // goto LABEL_410;
            }
            if (self.intValue == 0) {
                // goto LABEL_410;
            }
            v471 = v103.intValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_410;
            }
            v470 = NativeSupport.raw(a1, (int)v470, (int)v471);
            if (NativeSupport.hasException()) {
                // goto LABEL_410;
            }
            // goto LABEL_101;
        }
        // label LABEL_177:
        v471 = 1;
        v470 = ++v45;
        // label LABEL_179:
        if (v470 < 0) {
            if (NegativeArraySizeException.class == 0) {
                // goto LABEL_410;
            }
            sub_46EF43746ED0(stack, (int)v470);
            if (v439[3] >= 0x10) {
            }
            NativeSupport.raw(stack);
            if (0 == 0) {
                return null;
            }
            // goto LABEL_411;
        }
        if (i9.class == 0) {
            // goto LABEL_410;
        }
        v190 = new i9[(int)v470];
        if (v190 == 0) {
            // goto LABEL_410;
        }
        v472.m256i_i64[0] = v468;
        if (((int)(NativeSupport.raw(20118, v475))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_410;
            }
            if (lookup == 0) {
                // goto LABEL_410;
            }
            v300 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_410;
            }
            // goto LABEL_410;
            if (Class.class == 0) {
                // goto LABEL_410;
            }
            v302 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_410;
            }
            v302[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_410;
            }
            v302[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_410;
            }
            v302[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_410;
            }
            v308 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_410;
            }
            // goto LABEL_410;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_410;
            }
            if (self.findStatic == 0) {
                // goto LABEL_410;
            }
            v464 = v300.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_410;
            }
            // goto LABEL_410;
            if (Class.class == 0) {
                // goto LABEL_410;
            }
            v313 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_410;
            }
            v313[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_410;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_410;
            }
            v313[1] = Long.TYPE;
            v313[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_410;
            }
            v322 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_410;
            }
            if (Object.class == 0) {
                // goto LABEL_410;
            }
            v324 = new Object[3];
            v324[0] = v300;
            v324[1] = "q";
            v324[2] = v322;
            if (InternalUtil.class == 0) {
                // goto LABEL_410;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_410;
            }
            v475 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_410;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_410;
            }
            v475 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_410;
            }
            v330 = NewGlobalRef(v475);
            v475 = sub_46EF4360ED20(a1, 20118, v330);
        }
        if (Object.class == 0) {
            // goto LABEL_410;
        }
        v193 = new Object[3];
        v193[0] = v471;
        if (Long.class == 0) {
            // goto LABEL_410;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_410;
        }
        v198 = Long.valueOf();
        v193[1] = v198;
        if (NativeSupport.hasException()) {
            // goto LABEL_410;
        }
        v199 = Long.valueOf();
        v193[2] = v199;
        if (NativeSupport.hasException()) {
            // goto LABEL_410;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_410;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_410;
        }
        v203 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_410;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_410;
        }
        if (Set.class == 0) {
            // goto LABEL_410;
        }
        if (self.iterator == 0) {
            // goto LABEL_410;
        }
        if (v203 == 0) {
            // goto LABEL_407;
        }
        v470 = v203.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_410;
        }
        if (Iterator.class == 0) {
            // goto LABEL_410;
        }
        v206 = -(v468 != 0);
        if (v468 > 0) {
        }
        while (2) {
            if (self.hasNext == 0) {
                // goto LABEL_410;
            }
            if (v470 == 0) {
                // goto LABEL_407;
            }
            v470 = (int)(v470.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_410;
            }
            if (((int)v470) != 0) {
                if (self.next == 0) {
                    // goto LABEL_410;
                }
                if (v470 != 0) {
                    v470 = v470.next();
                    // goto LABEL_207;
                    // goto LABEL_410;
                }
                // label LABEL_328:
                // goto LABEL_166;
                // goto LABEL_410;
            }
            // label LABEL_274:
            v472.m256i_i64[0] = 0;
            v471 = __PAIR64__((int)(v468 >>> 32), 1);
            if (v468 > 0) {
                if (0 != 0) {
                    // goto LABEL_174;
                }
                return null;
            }
            if (((int)(v469 + 1)) >= 0x100) {
            } else {
                ++v213;
            }
            // label LABEL_207:
            v463 = 0;
            if (String.class == 0) {
                // goto LABEL_410;
            }
            if ((v190 instanceof String) == 0) {
                // goto LABEL_281;
            }
            v472.m256i_i64[0] = v190;
            v472.m256i_i32[2] = -1;
            v472.m256i_i64[2] = 0x68AB34B57A1B9396;
            v472.m256i_i64[3] = v468;
            if (((int)(NativeSupport.raw(20120, v475))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_410;
                }
                if (lookup == 0) {
                    // goto LABEL_410;
                }
                v220 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_410;
                }
                // goto LABEL_410;
                if (Class.class == 0) {
                    // goto LABEL_410;
                }
                v222 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_410;
                }
                v222[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_410;
                }
                v222[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_410;
                }
                v222[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_410;
                }
                v229 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_410;
                }
                // goto LABEL_410;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_410;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_410;
                }
                v454 = v220.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_410;
                }
                if (Integer.class == 0) {
                    // goto LABEL_410;
                }
                if (Integer.TYPE == 0) {
                    // goto LABEL_410;
                }
                if (Class.class == 0) {
                    // goto LABEL_410;
                }
                v238 = new Class[5];
                if (Object.class == 0) {
                    // goto LABEL_410;
                }
                v238[0] = Object.class;
                v238[1] = Object.class;
                v238[2] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_410;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_410;
                }
                v238[3] = Long.TYPE;
                v238[4] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_410;
                }
                v249 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_410;
                }
                if (Object.class == 0) {
                    // goto LABEL_410;
                }
                v251 = new Object[3];
                v251[0] = v220;
                v251[1] = "q";
                v251[2] = v249;
                if (InternalUtil.class == 0) {
                    // goto LABEL_410;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_410;
                }
                v475 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_410;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_410;
                }
                v475 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_410;
                }
                v257 = NewGlobalRef(v475);
                v475 = sub_46EF4360ED20(a1, 20120, v257);
            }
            if (Object.class == 0) {
                // goto LABEL_410;
            }
            v259 = new Object[5];
            v259[0] = v471;
            v259[1] = v472.m256i_i64[0];
            if (Integer.class == 0) {
                // goto LABEL_410;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_410;
            }
            v263 = Integer.valueOf();
            v259[2] = v263;
            if (NativeSupport.hasException()) {
                // goto LABEL_410;
            }
            if (Long.class == 0) {
                // goto LABEL_410;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_410;
            }
            v268 = Long.valueOf();
            v259[3] = v268;
            if (NativeSupport.hasException()) {
                // goto LABEL_410;
            }
            v269 = Long.valueOf();
            v259[4] = v269;
            if (NativeSupport.hasException()) {
                // goto LABEL_410;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_410;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_410;
            }
            v273 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_410;
            }
            if (Integer.class == 0) {
                // goto LABEL_410;
            }
            if (self.intValue == 0) {
                // goto LABEL_410;
            }
            v471 = v273.intValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_410;
            }
            if ((1 >= v468) || (v471 < 0)) {
                // label LABEL_270:
                if (0 != 0) {
                    v286 = v463 + 1;
                    if (((int)(v463 + 1)) >= 0x100) {
        }
                    continue;
                    // goto LABEL_410;
                }
                // goto LABEL_274;
            }
            break;
        }
        v471 = v471;
        v472.m256i_i64[0] = v453;
        v472.m256i_i64[1] = v190;
        v472.m256i_i32[4] = 2;
        if (Object.class == 0) {
            // goto LABEL_361;
        }
        v472.m256i_i64[2] = new Object[v472.m256i_u32[4]];
        if (v472.m256i_i64[2] == 0) {
            // goto LABEL_361;
        }
        *(v472.m256i_u64[2]) = *(v472.m256i_u64[1]);
        v277 = *(v472.m256i_u64[2]);
        v472.m256i_i64[1] = v472.m256i_i64[3];
        v472.m256i_i64[2] = v472.m256i_i64[3];
        v473 = 1;
        v472.m256i_i64[3] = v473;
        if (v472.m256i_i64[1] == 0) {
            // goto LABEL_359;
        }
        *((v277) + 1)[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_361;
        }
        *(v472.m256i_u64[1]) = *v472.m256i_i8;
        v472.m256i_i64[0] = v472.m256i_i64[2];
        *(v472.m256i_u64[2]) = *(v472.m256i_u64[1]);
        v472.m256i_i64[1] = v472.m256i_i64[3];
        if (Long.class == 0) {
            // goto LABEL_361;
        }
        if (Long.class == 0) {
            // goto LABEL_361;
        }
        v281 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_358;
        }
        v472.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v472.m256i_u64[2]);
        if (NativeSupport.hasException()) {
            // goto LABEL_361;
        }
        v472.m256i_i32[6] = 0;
        v472.m256i_i64[2] = v472.m256i_i64[3];
        v472.m256i_i64[3] = v472.m256i_i64[2];
        v472.m256i_i64[1][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_361;
        }
        if (sW.class == 0) {
            // goto LABEL_361;
        }
        if (sW.class == 0) {
            // goto LABEL_361;
        }
        v281 = env;
        if (sW.V == 0) {
            // label LABEL_358:
            v379 = NativeSupport.raw(a1);
            // goto LABEL_365;
        }
        v472.m256i_i64[0] = NativeSupport.raw(a1, sW.class, sW.V, v472);
        if (NativeSupport.hasException()) {
            // goto LABEL_361;
        }
        if (v190 != 0) {
            v190[(int)v471] = v472.m256i_i64[0];
            if (NativeSupport.hasException()) {
                // goto LABEL_361;
            }
            // goto LABEL_270;
        }
        // label LABEL_359:
        v381 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_361:
        v379 = NativeSupport.exceptionOccurred();
        // goto LABEL_365;
        v379 = NativeSupport.raw(a1);
        // label LABEL_365:
        v333 = env;
        if (Pl.class == 0) {
            // goto LABEL_413;
        }
        if ((NativeSupport.raw(a1, v379, Pl.class)) == 0) {
            // goto LABEL_414;
        }
        v472.m256i_i64[0] = v468;
        if (((int)(NativeSupport.raw(20122, v475))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_410;
            }
            if (lookup == 0) {
                // goto LABEL_410;
            }
            v385 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_410;
            }
            // goto LABEL_410;
            if (Class.class == 0) {
                // goto LABEL_410;
            }
            v387 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_410;
            }
            v387[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_410;
            }
            v387[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_410;
            }
            v387[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_410;
            }
            v394 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_410;
            }
            // goto LABEL_410;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_410;
            }
            if (self.findStatic == 0) {
                // goto LABEL_410;
            }
            v468 = v385.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_410;
            }
            // goto LABEL_410;
            if (Class.class == 0) {
                // goto LABEL_410;
            }
            v399 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_410;
            }
            v399[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_410;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_410;
            }
            v399[1] = Long.TYPE;
            v399[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_410;
            }
            v408 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_410;
            }
            if (Object.class == 0) {
                // goto LABEL_410;
            }
            v410 = new Object[3];
            v410[0] = v385;
            v410[1] = "f";
            v410[2] = v408;
            if (InternalUtil.class == 0) {
                // goto LABEL_410;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_410;
            }
            v475 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_410;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_410;
            }
            v475 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_410;
            }
            v416 = NewGlobalRef(v475);
            v475 = sub_46EF4360ED20(a1, 20122, v416);
        }
        if (Object.class == 0) {
            // goto LABEL_410;
        }
        v418 = new Object[3];
        v418[0] = v379;
        if (Long.class == 0) {
            // goto LABEL_410;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_410;
        }
        v423 = Long.valueOf();
        v418[1] = v423;
        if (NativeSupport.hasException()) {
            // goto LABEL_410;
        }
        v424 = Long.valueOf();
        v418[2] = v424;
        if (NativeSupport.hasException()) {
            // goto LABEL_410;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_410;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_410;
        }
        v428 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_410;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_410;
        }
        if (v428 == 0) {
            // goto LABEL_407;
        }
        // label LABEL_406:
        v429 = env;
        // label LABEL_415:
        NativeSupport.raw(a1);
        if (0 != 0) {
            // label LABEL_411:
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef401eec50  (([Ljava/lang/Object;)La/i9;)
    // lift confidence: low
    private static i9 V(Object[] arg0) {
            byte v7;
            long v14;
            long v19;
            long v20;
            long v24;
            long v27;
            long v32;
            long v33;
            long v37;
            long v43;
            long v45;
            long v48;
            long v54;
            long v57;
            long v63;
            long v66;
            long v68;
            long v74;
            long v76;
            long v78;
            long v81;
            long v86;
            long v92;
            long v95;
            long v103;
            long v105;
            long v109;
            long v114;
            long v120;
            long v121;
            long v126;
            long v128;
            long v134;
            long v139;
            long v142;
            long v148;
            long v152;
            long v154;
            long v160;
            long v169;
            long v170;
            long v171;

        if (arg0 == 0) {
            // goto LABEL_34;
        }
        if (arg0.length <= 0) {
            // label LABEL_33:
            // goto LABEL_35;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_39:
            // label LABEL_35:
            return null;
        }
        if (arg0[0] == 0) {
            // label LABEL_34:
            // goto LABEL_35;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(20103, v169))) == 0) {
            v43 = Object.lookup();
            return null;
            v45 = new Class[3];
            v48 = env;
            NativeSupport.raw(a1, v45, 0, MethodHandles.Lookup.class);
            v45[1] = String.class;
            v45[2] = MethodType.class;
            v54 = MethodType.methodType();
            v170 = v43.findStatic();
            return null;
            v57 = new Class[2];
            v63 = GetStaticObjectField(Long.class);
            v57[0] = v63;
            v57[1] = Long.TYPE;
            v66 = MethodType.methodType();
            v68 = new Object[3];
            v68[0] = v43;
            v68[1] = "f";
            v68[2] = v66;
            v169 = InternalUtil.invokeMethodHandle();
            v169 = InternalUtil.spreadOf();
            v74 = NewGlobalRef(v169);
            v169 = sub_46EF4360ED20(a1, 20103, v74);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(20106, v169))) == 0) {
            v76 = Object.lookup();
            return null;
            v78 = new Class[3];
            v81 = env;
            NativeSupport.raw(a1, v78, 0, MethodHandles.Lookup.class);
            v78[1] = String.class;
            v78[2] = MethodType.class;
            v86 = MethodType.methodType();
            v76.findStatic();
            return null;
            v92 = new Class[3];
            v95 = env;
            NativeSupport.raw(a1, v92, 0, Object.class);
            v92[1] = Long.TYPE;
            v92[2] = Long.TYPE;
            v103 = MethodType.methodType();
            v105 = new Object[3];
            v105[0] = v76;
            v105[1] = "q";
            v105[2] = v103;
            v169 = InternalUtil.invokeMethodHandle();
            v169 = InternalUtil.spreadOf();
            v109 = NewGlobalRef(v169);
            v169 = sub_46EF4360ED20(a1, 20106, v109);
        }
        v27 = new Object[3];
        v27[0] = v24;
        v32 = Long.valueOf();
        v27[1] = v32;
        v33 = Long.valueOf();
        v27[2] = v33;
        v37 = InternalUtil.invokeSpread();
        if (arg0.length <= 1) {
            // goto LABEL_33;
        }
        if ((arg0[1] instanceof String) == 0) {
            // goto LABEL_39;
        }
        if (((int)(NativeSupport.raw(20109, v169))) == 0) {
            v126 = Object.lookup();
            return null;
            v128 = new Class[3];
            v128[0] = MethodHandles.Lookup.class;
            v128[1] = String.class;
            v128[2] = MethodType.class;
            v134 = MethodType.methodType();
            return null;
            v171 = v126.findStatic();
            return null;
            v139 = new Class[4];
            v139[0] = Object.class;
            v142 = env;
            NativeSupport.raw(a1, v139, 1, Object.class);
            v148 = GetStaticObjectField(Long.class);
            v139[2] = v148;
            v139[3] = Long.TYPE;
            v152 = MethodType.methodType();
            v154 = new Object[3];
            v154[0] = v126;
            v154[1] = "q";
            v154[2] = v152;
            v169 = InternalUtil.invokeMethodHandle();
            v169 = InternalUtil.spreadOf();
            v160 = NewGlobalRef(v169);
            v169 = sub_46EF4360ED20(a1, 20109, v160);
        }
        v114 = new Object[4];
        v114[0] = v37;
        v114[1] = arg0[1];
        v120 = Long.valueOf();
        v114[2] = v120;
        v121 = Long.valueOf();
        v114[3] = v121;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef401f0820  (([Ljava/lang/Object;)La/sG;)
    // lift confidence: low
    private static sG Q(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallObjectMethodA x1, CallVoidMethodA x1, ExceptionCheck x288, ExceptionClear x28, ExceptionOccurred x63, GetArrayLength x2, GetObjectArrayElement x2, GetStaticLongField x1, GetStaticObjectField x63, IsInstanceOf x29, NewGlobalRef x28, NewObjectArray x115, NewStringUTF x57, SetObjectArrayElement x341, Throw x5, ThrowNew x4
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef40201a40  ((JLjava/util/Map;[B)V)
    // lift confidence: high
    private static void lambda$blocks$0(long arg0, Map arg1, byte[] arg2) {
            long v13;
            long v17;
            long v21;
            long v25;
            long v28;
            long v30;
            long v37;
            long v42;
            long v52;
            long v54;
            long v60;
            Object[] v64 = new Object[2];
            long v65;
            long v66;
            long v67;
            long v68;

        v66 = (int)(((int)(arg0 >>> 32)) >>> 32);
        v66 = 23319;
        v68 = arg0 ^ sW.a;
        v67 = (arg0 ^ sW.a) ^ 0x142E83753D1F1567;
        if (((int)(NativeSupport.raw(20112, stack))) == 0) {
            v28 = Object.lookup();
            return;
            v30 = new Class[3];
            v30[0] = MethodHandles.Lookup.class;
            v30[1] = String.class;
            v30[2] = MethodType.class;
            v37 = MethodType.methodType();
            return;
            v42 = new Class[2];
            v42[0] = Integer.TYPE;
            v42[1] = Long.TYPE;
            v52 = MethodType.methodType();
            v54 = new Object[3];
            v54[0] = v28;
            v54[1] = "g";
            v54[2] = v52;
            v60 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v13 = new Object[2];
        v17 = Integer.valueOf();
        v13[0] = v17;
        v21 = Long.valueOf();
        v13[1] = v21;
        v25 = InternalUtil.invokeSpread();
        if (arg1 != 0) {
            v65 = arg1.put(v25);
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef40202490  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef402024a0  (([B)Ljava/lang/String;)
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
            sub_46EF43749FB0(&0, stack, (stack) - (stack));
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

    // native EA: 0x46ef40202c30  ((IJ)Ljava/lang/String;)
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
            long v133;
            long v136;
            long v139;
            long v140;
            long v141;
            long v142;
            Object[] v156 = new Object[2];
            Object[] v158 = new Object[13];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x3A76;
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
        if (sW.class == 0) {
            // goto LABEL_186;
        }
        if (sW.c == 0) {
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
        if (sW.c == 0) {
            // goto LABEL_183;
        }
        v129 = sW.c.get(v9);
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
        if (sW.class == 0) {
            // goto LABEL_23;
        }
        if (sW.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (sW.d == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, sW.class, sW.d);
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
        if (((int)(NativeSupport.raw(20123, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 20123, v84);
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
        if (((int)(NativeSupport.raw(20125, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 20125, v108);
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
            v133 = 8;
            v133 = new byte[8];
            if (v133 == 0) {
                // goto LABEL_23;
            }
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
                super.<init>(v133, IvParameterSpec.class);
                if (NativeSupport.hasException()) {
                    // goto LABEL_23;
                }
                if (v129 != 0) {
                    v129[(int)v130] = v77;
                    v41 = env;
                    v129 = NativeSupport.raw(a1, sW.class, sW.d);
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
                                v133 = 8;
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
                                    v133 = 2;
                                    if ((((int)v133) >= v129.length) || (((int)v133) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    v132 = v129[v133];
                                    if (IvParameterSpec.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    v98 = v132 instanceof IvParameterSpec;
                                    if (v98 == 0) {
                                        // goto LABEL_190;
                                    }
                                    if (v129 == 0) {
                                        break;
                                    }
                                    v129.init(v130);
                                    v130 = v6;
                                    if (sW.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= sW.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(20130, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 20130, v112);
                                    }
                                    if (sW.b[0] == 0) {
                                        break;
                                    }
                                    v129 = sW.b[0].getBytes(v106);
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
                                    v129 = sW.a(v129);
                                    if (sW.c == 0) {
                                        break;
                                    }
                                    v129 = sW.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(20127, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x570073002F0061);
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
                v30 = sub_46EF4360ED20(a1, 20127, v58);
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

    // native EA: 0x46ef40204930  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef40204a00  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = sW.a(v67);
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

    // native EA: 0x46ef40205540  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
            Object[] v108 = new Object[9];

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_62:
            return null;
        }
        super.<init>(arg2);
        if (sW.class == 0) {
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
        if (sW.class == 0) {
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
        if (((int)(NativeSupport.raw(20129, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 20129, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(20131, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 20131, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(20132, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 20132, v82);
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
            super.<init>(v89, sW.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef402066f0  ((IJ)I)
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
            Object[] v190 = new Object[4];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0xEE8;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (sW.f == 0) {
            // goto LABEL_206;
        }
        v158 = sW.f.get(v9);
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
        if (sW.e == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= sW.e.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(sW.e, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(sW.e, v40, 2);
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
        if (sW.g == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = sW.g.get(v158);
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
            if (((int)(NativeSupport.raw(20136, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 20136, v119);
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
            if (((int)(NativeSupport.raw(20138, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 20138, v125);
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
                        if (((int)(NativeSupport.raw(20144, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x570073002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 20144, v155);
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
            if (sW.class == 0) {
                // goto LABEL_185;
            }
            if (sW.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (sW.g == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, sW.class, sW.g);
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
        if (sW.f == 0) {
            // goto LABEL_206;
        }
        v158 = sW.f.putIfAbsent(v9);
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

    // native EA: 0x46ef402089d0  ((IJIIJ)I)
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

    // native EA: 0x46ef40208aa0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = sW.b(v73);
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

    // native EA: 0x46ef402096a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (sW.class == 0) {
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
        if (((int)(NativeSupport.raw(20139, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 20139, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(20141, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 20141, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(20142, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 20142, v86);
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

    // native EA: 0x46ef4020a910  ((JJ)I)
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
        if (sW.class == 0) {
            // goto LABEL_138;
        }
        if (sW.j == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (sW.j == 0) {
            // goto LABEL_135;
        }
        if (v6 >= sW.j.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (sW.j[0] != 0) {
            // goto LABEL_7;
        }
        if (sW.class == 0) {
            // goto LABEL_138;
        }
        if (sW.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (sW.i == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= sW.i.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((sW.i[0] != 0) && ((sW.i[0] instanceof String) != 0)) {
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
                    v62 = ((-23) + ((v5 >> 35) & 0x7F)) + ((((-23) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = sW.i[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (sW.i[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = sW.i[0].toCharArray();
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
                        if (sW.class == 0) {
                            break;
                        }
                        if (sW.j == 0) {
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
                        if (sW.j == 0) {
                            // goto LABEL_135;
                        }
                        sW.j[(int)v6] = v50;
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

    // native EA: 0x46ef4020b7d0  (()V)
    // lift confidence: low
    private static void a() {
            long v39;
            long v41;
            long v43;
            long v45;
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
            long v169;
            long v170;
            long v171;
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
            Object[] v250 = new Object[3];
            Object[] v253 = new Object[3];
            Object[] v255 = new Object[3];
            Object[] v257 = new Object[4];
            Object[] v259 = new Object[4];
            Object[] v261 = new Object[4];
            Object[] v263 = new Object[5];
            Object[] v265 = new Object[8];
            Object[] v268 = new Object[8];
            Object[] v271 = new Object[8];
            Object[] v274 = new Object[4];
            Object[] v275 = new Object[4];
            Object[] v276 = new Object[8];
            Object[] v278 = new Object[8];
            Object[] v280 = new Object[8];
            Object[] v282 = new Object[8];
            Object[] v284 = new Object[6];
            Object[] v285 = new Object[6];
            Object[] v286 = new Object[6];
            Object[] v287 = new Object[6];
            Object[] v288 = new Object[6];
            Object[] v289 = new Object[6];
            Object[] v290 = new Object[6];
            Object[] v291 = new Object[11];
            Object[] v293 = new Object[11];

        if (((int)(NativeSupport.raw(20148, v202))) != 0) {
            if (sW.i != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v43 = NativeSupport.newString(&0x720075001C006C);
            v202 = v43.intern();
            v45 = NewGlobalRef(v202);
            v202 = sub_46EF4360ED20(env, 20148, v45);
            if (sW.i != 0) {
                // label LABEL_7:
                sW.i[0] = v202;
                if (((int)(NativeSupport.raw(20149, v201))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v47 = NativeSupport.newString(stack);
                    v201 = v47.intern();
                    v49 = NewGlobalRef(v201);
                    v201 = sub_46EF4360ED20(env, 20149, v49);
                }
                sW.i[1] = v201;
                if (((int)(NativeSupport.raw(20150, v200))) != 0) {
                } else {
                    __rdtsc();
                    v50 = NativeSupport.newString(&0x7B0075002B0070);
                    v200 = v50.intern();
                    v52 = NewGlobalRef(v200);
                    v200 = sub_46EF4360ED20(env, 20150, v52);
                }
                sW.i[2] = v200;
                if (((int)(NativeSupport.raw(20151, v199))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v53 = NativeSupport.newString(stack);
                    v199 = v53.intern();
                    v55 = NewGlobalRef(v199);
                    v199 = sub_46EF4360ED20(env, 20151, v55);
                }
                sW.i[3] = v199;
                if (((int)(NativeSupport.raw(20152, v198))) != 0) {
                } else {
                    __rdtsc();
                    v56 = NativeSupport.newString(&0x2B0047003B006F);
                    v198 = v56.intern();
                    v58 = NewGlobalRef(v198);
                    v198 = sub_46EF4360ED20(env, 20152, v58);
                }
                sW.i[4] = v198;
                if (((int)(NativeSupport.raw(20153, v197))) != 0) {
                } else {
                    __rdtsc();
                    v59 = NativeSupport.newString(&0x3900640020);
                    v197 = v59.intern();
                    v61 = NewGlobalRef(v197);
                    v197 = sub_46EF4360ED20(env, 20153, v61);
                }
                sW.i[5] = v197;
                sW.i[6] = Integer.TYPE;
                if (((int)(NativeSupport.raw(20155, v196))) != 0) {
                    if (sW.j != 0) {
                        // goto LABEL_32;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v62 = NativeSupport.newString(stack);
                    v196 = v62.intern();
                    v64 = NewGlobalRef(v196);
                    v196 = sub_46EF4360ED20(env, 20155, v64);
                    if (sW.j != 0) {
                        // label LABEL_32:
                        sW.j[6] = v196;
                        if (((int)(NativeSupport.raw(20156, v195))) != 0) {
                        } else {
                            __rdtsc();
                            v65 = NativeSupport.newString(&0x6E001A00460055);
                            v195 = v65.intern();
                            v67 = NewGlobalRef(v195);
                            v195 = sub_46EF4360ED20(env, 20156, v67);
                        }
                        sW.i[7] = v195;
                        if (((int)(NativeSupport.raw(20157, v194))) != 0) {
                        } else {
                            __rdtsc();
                            v68 = NativeSupport.newString(&0x34002100510064);
                            v194 = v68.intern();
                            v70 = NewGlobalRef(v194);
                            v194 = sub_46EF4360ED20(env, 20157, v70);
                        }
                        sW.i[8] = v194;
                        sW.i[9] = Short.TYPE;
                        if (((int)(NativeSupport.raw(20158, v193))) != 0) {
                            if (sW.j != 0) {
                                // label LABEL_48:
                                sW.j[9] = v193;
                                if (((int)(NativeSupport.raw(20160, v192))) != 0) {
                                } else {
                                    __rdtsc();
                                    v74 = NativeSupport.newString(&0x79000500520041);
                                    v192 = v74.intern();
                                    v76 = NewGlobalRef(v192);
                                    v192 = sub_46EF4360ED20(env, 20160, v76);
                                }
                                sW.i[10] = v192;
                                if (((int)(NativeSupport.raw(20161, v191))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v77 = NativeSupport.newString(&0x16001D00340058);
                                    v191 = v77.intern();
                                    v79 = NewGlobalRef(v191);
                                    v191 = sub_46EF4360ED20(env, 20161, v79);
                                }
                                sW.i[11] = v191;
                                sW.i[12] = Boolean.TYPE;
                                if (((int)(NativeSupport.raw(20162, v190))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v39 = NativeSupport.newString(stack);
                                    v190 = v39.intern();
                                    v41 = NewGlobalRef(v190);
                                    v190 = sub_46EF4360ED20(env, 20162, v41);
                                }
                                if (sW.j != 0) {
                                    sW.j[12] = v190;
                                    if (((int)(NativeSupport.raw(20164, v189))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        v80 = NativeSupport.newString(&0x7F002700100051);
                                        v189 = v80.intern();
                                        v82 = NewGlobalRef(v189);
                                        v189 = sub_46EF4360ED20(env, 20164, v82);
                                    }
                                    sW.i[13] = v189;
                                    if (((int)(NativeSupport.raw(20166, v188))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v84 = NativeSupport.newString(&0x12001000450017);
                                        v188 = v84.intern();
                                        v86 = NewGlobalRef(v188);
                                        v188 = sub_46EF4360ED20(env, 20166, v86);
                                    }
                                    sW.i[14] = v188;
                                    if (((int)(NativeSupport.raw(20167, v187))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v88 = NativeSupport.newString(stack);
                                        v187 = v88.intern();
                                        v90 = NewGlobalRef(v187);
                                        v187 = sub_46EF4360ED20(env, 20167, v90);
                                    }
                                    sW.i[15] = v187;
                                    if (((int)(NativeSupport.raw(20169, v186))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v92 = NativeSupport.newString(stack);
                                        v186 = v92.intern();
                                        v94 = NewGlobalRef(v186);
                                        v186 = sub_46EF4360ED20(env, 20169, v94);
                                    }
                                    sW.i[16] = v186;
                                    if (((int)(NativeSupport.raw(20171, v185))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v96 = NativeSupport.newString(stack);
                                        v185 = v96.intern();
                                        v98 = NewGlobalRef(v185);
                                        v185 = sub_46EF4360ED20(env, 20171, v98);
                                    }
                                    sW.i[17] = v185;
                                    if (((int)(NativeSupport.raw(20173, v184))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v100 = NativeSupport.newString(stack);
                                        v184 = v100.intern();
                                        v102 = NewGlobalRef(v184);
                                        v184 = sub_46EF4360ED20(env, 20173, v102);
                                    }
                                    sW.i[18] = v184;
                                    if (((int)(NativeSupport.raw(20176, v183))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v104 = NativeSupport.newString(stack);
                                        v183 = v104.intern();
                                        v106 = NewGlobalRef(v183);
                                        v183 = sub_46EF4360ED20(env, 20176, v106);
                                    }
                                    sW.i[19] = v183;
                                    if (((int)(NativeSupport.raw(20178, v182))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v108 = NativeSupport.newString(stack);
                                        v182 = v108.intern();
                                        v110 = NewGlobalRef(v182);
                                        v182 = sub_46EF4360ED20(env, 20178, v110);
                                    }
                                    sW.i[20] = v182;
                                    if (((int)(NativeSupport.raw(20179, v181))) != 0) {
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
                                        v112 = NativeSupport.newString(stack);
                                        v181 = v112.intern();
                                        v114 = NewGlobalRef(v181);
                                        v181 = sub_46EF4360ED20(env, 20179, v114);
                                    }
                                    sW.i[21] = v181;
                                    if (((int)(NativeSupport.raw(20182, v180))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v116 = NativeSupport.newString(stack);
                                        v180 = v116.intern();
                                        v118 = NewGlobalRef(v180);
                                        v180 = sub_46EF4360ED20(env, 20182, v118);
                                    }
                                    sW.i[22] = v180;
                                    if (((int)(NativeSupport.raw(20184, v179))) != 0) {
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
                                        v120 = NativeSupport.newString(stack);
                                        v179 = v120.intern();
                                        v122 = NewGlobalRef(v179);
                                        v179 = sub_46EF4360ED20(env, 20184, v122);
                                    }
                                    sW.i[23] = v179;
                                    if (((int)(NativeSupport.raw(20185, v178))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v124 = NativeSupport.newString(stack);
                                        v178 = v124.intern();
                                        v126 = NewGlobalRef(v178);
                                        v178 = sub_46EF4360ED20(env, 20185, v126);
                                    }
                                    sW.i[24] = v178;
                                    if (((int)(NativeSupport.raw(20186, v177))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v128 = NativeSupport.newString(stack);
                                        v177 = v128.intern();
                                        v130 = NewGlobalRef(v177);
                                        v177 = sub_46EF4360ED20(env, 20186, v130);
                                    }
                                    sW.i[25] = v177;
                                    if (((int)(NativeSupport.raw(20187, v176))) != 0) {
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
                                        v176 = v132.intern();
                                        v134 = NewGlobalRef(v176);
                                        v176 = sub_46EF4360ED20(env, 20187, v134);
                                    }
                                    sW.i[26] = v176;
                                    if (((int)(NativeSupport.raw(20188, v175))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v136 = NativeSupport.newString(stack);
                                        v175 = v136.intern();
                                        v138 = NewGlobalRef(v175);
                                        v175 = sub_46EF4360ED20(env, 20188, v138);
                                    }
                                    sW.i[27] = v175;
                                    if (((int)(NativeSupport.raw(20189, v174))) != 0) {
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
                                        v174 = v140.intern();
                                        v142 = NewGlobalRef(v174);
                                        v174 = sub_46EF4360ED20(env, 20189, v142);
                                    }
                                    sW.i[28] = v174;
                                    if (((int)(NativeSupport.raw(20190, v173))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v144 = NativeSupport.newString(stack);
                                        v173 = v144.intern();
                                        v146 = NewGlobalRef(v173);
                                        v173 = sub_46EF4360ED20(env, 20190, v146);
                                    }
                                    sW.i[29] = v173;
                                    if (((int)(NativeSupport.raw(20192, v172))) != 0) {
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
                                        v172 = v148.intern();
                                        v150 = NewGlobalRef(v172);
                                        v172 = sub_46EF4360ED20(env, 20192, v150);
                                    }
                                    sW.i[30] = v172;
                                    if (((int)(NativeSupport.raw(20193, v171))) != 0) {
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
                                        v152 = NativeSupport.newString(stack);
                                        v171 = v152.intern();
                                        v154 = NewGlobalRef(v171);
                                        v171 = sub_46EF4360ED20(env, 20193, v154);
                                    }
                                    sW.i[31] = v171;
                                    if (((int)(NativeSupport.raw(20195, v170))) != 0) {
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
                                        v156 = NativeSupport.newString(stack);
                                        v170 = v156.intern();
                                        v158 = NewGlobalRef(v170);
                                        v170 = sub_46EF4360ED20(env, 20195, v158);
                                    }
                                    sW.i[32] = v170;
                                    if (((int)(NativeSupport.raw(20197, v169))) != 0) {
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
                                        v160 = NativeSupport.newString(stack);
                                        v169 = v160.intern();
                                        v162 = NewGlobalRef(v169);
                                        v169 = sub_46EF4360ED20(env, 20197, v162);
                                    }
                                    sW.i[33] = v169;
                                    if (((int)(NativeSupport.raw(20199, v168))) != 0) {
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
                                        v168 = v164.intern();
                                        v166 = NewGlobalRef(v168);
                                        v168 = sub_46EF4360ED20(env, 20199, v166);
                                    }
                                    sW.i[34] = v168;
                                    return;
                                }
                                // label LABEL_126:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v71 = NativeSupport.newString(stack);
                            v193 = v71.intern();
                            v73 = NewGlobalRef(v193);
                            v193 = sub_46EF4360ED20(env, 20158, v73);
                            if (sW.j != 0) {
                                // goto LABEL_48;
                            }
                        }
                        // goto LABEL_126;
                    }
                }
                // goto LABEL_126;
            }
        }
        // goto LABEL_126;
    }

    // native EA: 0x46ef4020f420  ((JJ)Ljava/lang/Class;)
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

        v53 = sW.a(arg0);
        v54 = v53;
        if (sW.i == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= sW.i.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((sW.i[0] == 0) || (v15 = sW.i[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((sW.i[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (sW.class == 0) {
            // goto LABEL_41;
        }
        if (sW.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (sW.j == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, sW.class, sW.j);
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
        if (sW.class == 0) {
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
        if (sW.class == 0) {
            // goto LABEL_41;
        }
        if (sW.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, sW.class, sW.i);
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

    // native EA: 0x46ef4020fc00  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef40210080  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (sW.class == 0) {
            // goto LABEL_4;
        }
        if (sW.a == 0) {
            // goto LABEL_4;
        }
        v30 = sW.a(arg0);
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
                if (sW.class == 0) {
                    // goto LABEL_4;
                }
                if (sW.b == 0) {
                    // goto LABEL_4;
                }
                v30 = sW.b(v30);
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

    // native EA: 0x46ef40210460  ((JJ)Ljava/lang/reflect/Field;)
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

        if (sW.class == 0) {
            // goto LABEL_4;
        }
        if (sW.a == 0) {
            // goto LABEL_4;
        }
        v150 = sW.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (sW.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (sW.i == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= sW.i.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (sW.i[0] != 0) {
            v16 = sW.i[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (sW.j == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (sW.j == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < sW.j.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (sW.j[0] != 0) {
                        v150 = sW.j[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (sW.j[0] != 0) {
                            v150 = sW.j[0].substring(v151);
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
                            if (sW.class == 0) {
                                // goto LABEL_4;
                            }
                            if (sW.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = sW.b(v150);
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
                            if (sW.j[0] != 0) {
                                v150 = sW.j[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (sW.j[0] != 0) {
                                    v150 = sW.j[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (sW.j[0] != 0) {
                                        v150 = sW.j[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = sW.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (sW.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = sW.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (sW.i == 0) {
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
                                                if (sW.i == 0) {
                                                    // goto LABEL_182;
                                                }
                                                sW.i[(int)v151] = v124;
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
                                                        if (sW.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (sW.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = sW.b(v150);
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
                                            if (sW.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = sW.j[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(20181, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 20181, v94);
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
                                                if (((int)(NativeSupport.raw(20183, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 20183, v148);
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
                                            if (sW.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = sW.j[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = sW.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (sW.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (sW.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = sW.b(&0x453B98561F9F3);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = sW.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (sW.class == 0) {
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
        v108 = sW.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (sW.i[0] == 0) {
            // goto LABEL_182;
        }
        v150 = sW.i[0].getKey();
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

    // native EA: 0x46ef40212440  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef40212bc0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (sW.class == 0) {
            // goto LABEL_4;
        }
        if (sW.a == 0) {
            // goto LABEL_4;
        }
        v37 = sW.a(arg0);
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
                if (sW.class == 0) {
                    // goto LABEL_4;
                }
                if (sW.b == 0) {
                    // goto LABEL_4;
                }
                v37 = sW.b(v37);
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

    // native EA: 0x46ef40213020  ((JJ)Ljava/lang/reflect/Method;)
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

        if (sW.class == 0) {
            // goto LABEL_4;
        }
        if (sW.a == 0) {
            // goto LABEL_4;
        }
        v315 = sW.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (sW.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (sW.i == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= sW.i.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((sW.i[0] == 0) || (v16 = sW.i[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = sW.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (sW.i[0] != 0) {
                v315 = sW.i[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.j == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.j.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].substring(v316);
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
        if (sW.class == 0) {
            // goto LABEL_4;
        }
        if (sW.b == 0) {
            // goto LABEL_4;
        }
        v315 = sW.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.j[0].substring(v316);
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
                if (sW.class == 0) {
                    // goto LABEL_4;
                }
                if (sW.b == 0) {
                    // goto LABEL_4;
                }
                v315 = sW.b(v315);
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
        if (sW.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (sW.a == 0) {
                // goto LABEL_4;
            }
            v315 = sW.a(&AbstractMap.SimpleImmutableEntry.j[0]);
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
            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.j[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(20191, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 20191, v105);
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
            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.j[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = sW.b(&0x453B98561F9F3);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.j[0].getInterfaces();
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
                            if (sW.class == 0) {
                                // goto LABEL_4;
                            }
                            if (sW.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = sW.b(v315);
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
                        if (sW.i == 0) {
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
                        if (sW.i == 0) {
                            // goto LABEL_289;
                        }
                        sW.i[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(20194, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 20194, v172);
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
                        if (((int)(NativeSupport.raw(20196, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 20196, v197);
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
                        if (sW.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = sW.i[0].getName();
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
                        if (sW.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = sW.i[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.j[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.j[0][0];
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
                                if (((int)(NativeSupport.raw(20198, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 20198, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.j[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.j[0].toString();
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
                        if (sW.class == 0) {
                            // goto LABEL_4;
                        }
                        if (sW.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = sW.b(&0x453B98561F9F3);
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
            if (sW.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.i == 0) {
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
        if (Class.i == 0) {
            // goto LABEL_289;
        }
        Class.i[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef40216540  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 77)) > 0x1D) || (, !(_bittest(&536871937, (int)(v139 - 77))))) {
            if (((int)v139) != 217) {
                if (sW.class == 0) {
                    // goto LABEL_19;
                }
                if (sW.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (sW.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, sW.class, sW.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (sW.i == 0) {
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
                v139 = NativeSupport.raw(a1, sW.class, sW.i);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (sW.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, sW.class, sW.a, arg4);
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
                                    if (v139 == 102) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 113) {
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
        if (sW.class == 0) {
            // goto LABEL_19;
        }
        if (sW.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, sW.class, sW.c, arg4);
        v20 = env;
        if (sW.i == 0) {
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
        v139 = NativeSupport.raw(a1, sW.class, sW.i);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (sW.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, sW.class, sW.a, arg4);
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
                            case 'M':
                                // [stmt char_literal] 'M'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 'j':
                                // [stmt char_literal] 'j'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 'W':
                                // [stmt char_literal] 'W'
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
        if (((int)(NativeSupport.raw(20200, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 20200, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(20201, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 20201, v111);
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
        if (((int)(NativeSupport.raw(20202, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 20202, v114);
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

    // native EA: 0x46ef40218350  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = sW.a(arg0);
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

    // native EA: 0x46ef402189d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (sW.class == 0) {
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
        if (sW.class == 0) {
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
        if (((int)(NativeSupport.raw(20203, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 20203, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(20204, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 20204, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(20205, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 20205, v79);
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
            super.<init>(v86, sW.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef40219b80  (()V)
    // lift confidence: low
    private static void _a92a247520c3f482923c60402f6a684c() {
            long v22;
            long v29;
            long v30;
            long v34;
            long v35;
            long v39;
            long v47;
            long v49;
            long v50;
            long v52;
            int v54;
            long v63;
            long v70;
            long v72;
            long v73;
            long v75;
            int v76;
            int v80;
            int v82;
            int v83;
            int v87;
            long v88;
            int v92;
            long v98;
            long v99;
            long v100;
            long v102;
            long v104;
            long v106;
            long v111;
            long v112;
            int v113;
            long v117;
            int v118;
            int v121;
            int v124;
            int v125;
            long v126;
            long v128;
            int v130;
            long v131;
            int v134;
            int v136;
            int v137;
            long v144;
            long v151;
            long v156;
            long v157;
            long v159;
            long v163;
            long v164;
            long v165;
            long v167;
            long v171;
            long v175;
            int v176;
            long v183;
            int v188;
            long v196;
            long v201;
            long v203;
            long v204;
            long v206;
            int v207;
            int v216;
            long v221;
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
            long v243;
            long v244;
            int v253;
            long v263;
            long v266;
            long v269;
            long v272;
            long v278;
            int v279;
            long v280;
            long v282;
            long v284;
            long v286;
            long v288;
            long v290;
            long v292;
            long v294;
            int v295;
            long v305;
            int v306;
            int v312;
            int v313;
            long v314;
            long v316;
            long v318;
            long v319;
            long v321;
            long v324;
            long v326;
            long v328;
            long v330;
            long v332;
            long v334;
            long v336;
            long v338;
            long v339;
            int v346;
            long v354;
            long v360;
            long v362;
            long v368;
            long v376;
            long v383;
            long v385;
            long v391;
            long v393;
            long v397;
            long v401;
            long v405;
            long v410;
            long v411;
            long v413;
            long v417;
            long v418;
            long v419;
            long v421;
            long v425;
            long v429;
            int v438;
            int v448;
            long v458;
            long v464;
            long v472;
            long v475;
            long v478;
            long v481;
            long v487;
            int v488;
            long v489;
            long v491;
            long v493;
            long v495;
            long v497;
            long v499;
            long v501;
            long v503;
            long v515;
            long v518;
            long v519;
            long v521;
            long v523;
            long v524;
            long v525;
            byte v531;
            byte v532;
            byte v533;
            Object[] v548 = new Object[3];
            long v549;
            long v550;
            long v551;
            long v552;
            long v553;
            long v554;
            long v555;
            long v556;
            long v557;
            long v558;
            long v559;
            long v560;
            long v561;
            long v562;
            long v563;
            long v564;
            long v565;
            long v566;
            long v598;
            long v599;
            long v623;
            int v624;
            long v648;
            int v649;
            long v651;
            int v652;
            Object[] v653 = new Object[2];
            Object[] v655 = new Object[2];
            Object[] v657 = new Object[2];
            Object[] v659 = new Object[4];
            Object[] v661 = new Object[4];
            Object[] v663 = new Object[4];
            Object[] v664 = new Object[8];
            Object[] v666 = new Object[6];
            Object[] v667 = new Object[12];
            Object[] v668 = new Object[12];
            Object[] v669 = new Object[29];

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
            // goto LABEL_508;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Qk == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (sW.class == 0) {
            // goto LABEL_4;
        }
        if (sW.a == 0) {
            // goto LABEL_4;
        }
        sW.a = odd.Qk(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (sW.i == 0) {
            // goto LABEL_4;
        }
        sW.i = new Object[(int)35];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (sW.j == 0) {
            // goto LABEL_4;
        }
        sW.j = new String[(int)35];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (sW.a == 0) {
            // goto LABEL_4;
        }
        sW.a();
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
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_508;
        }
        super.<init>(13);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (sW.class == 0) {
            // goto LABEL_4;
        }
        if (sW.d == 0) {
            // goto LABEL_4;
        }
        sW.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (sW.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v29 = sW.a ^ 0x78CB634BE24E;
        if (((int)(NativeSupport.raw(20221, v566))) != 0) {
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
            v566 = v47.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v49 = NewGlobalRef(v566);
            v30 = sub_46EF4360ED20(env, 20221, v49);
        }
        v34 = Cipher.getInstance(v30);
        if (((int)(NativeSupport.raw(20222, v565))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v565 = v50.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v52 = NewGlobalRef(v565);
            v35 = sub_46EF4360ED20(env, 20222, v52);
        }
        v39 = new byte[8];
        if (v39 != 0) {
            v551 = HIBYTE(sW.a);
            v550 = SHIBYTE(sW.a);
            v515 = (int)(SHIBYTE(sW.a));
            if ((((int)0) >= v39.length) || (((int)0) < 0)) {
                // label LABEL_511:
                // label LABEL_509:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v39, (int)0, 1, v515);
            while (1) {
                v515 = (int)((byte)(((long)(v29 << 8)) >> 56));
                if (v39 == 0) {
                    break;
                }
                if ((((int)1) >= v39.length) || (((int)1) < 0)) {
                    // goto LABEL_511;
                }
                NativeSupport.setByteArrayRegion(v39, (int)1, 1, v515);
                if (0 >= 0xFF) {
                    v651 = Cipher.getInstance(v30);
                    v652 = SecretKeyFactory.getInstance(v35);
                    SecretKeyFactory.getInstance(v35) = v652;
                } else {
                    v54 = 0 + 1;
                }
                if (8 == 64) {
                    if (v39 == 0) {
                        break;
                    }
                    super.<init>(v39);
                    if ((SecretKeyFactory.getInstance(v35)) == 0) {
                        break;
                    }
                    v63 = new IvParameterSpec();
                    if (v63 != 0) {
                        if (v63 == 0) {
                            break;
                        }
                        super.<init>(new byte[8]);
                        if (v651 == 0) {
                            break;
                        }
                        v651.init(2, SecretKeyFactory.getInstance(v35).generateSecret(v39), v63);
                        v70 = new String[(int)8];
                        if (v70 != 0) {
                            if (((int)(NativeSupport.raw(20223, v564))) != 0) {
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
                                v73 = NativeSupport.newString(stack);
                                if (self.intern == 0) {
                                    // goto LABEL_4;
                                }
                                v564 = v73.intern();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v75 = NewGlobalRef(v564);
                                v72 = sub_46EF4360ED20(env, 20223, v75);
                            }
                            v76 = sub_46EF4360F510(env, v72);
                            // label LABEL_95:
                            v518 = v54;
                            v87 = (-1) + 1;
                            v88 = (int)(((int)(((-1) + 1) >>> 32)) >>> 32);
                            v88 = (24 + (-1)) + 1;
                            if (v72 == 0) {
                                break;
                            }
                            while (1) {
                                v519 = v518;
                                v524 = 0;
                                v521 = v76;
                                v525 = 24;
                                v98 = v72.substring((-1) + 1, v88);
                                if (((int)(NativeSupport.raw(20230, v562))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v100 = NativeSupport.newString(stack);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v562 = v100.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v102 = NewGlobalRef(v562);
                                    v99 = sub_46EF4360ED20(env, 20230, v102);
                                }
                                if (String.class == 0) {
                                    break;
                                }
                                if (self.getBytes == 0) {
                                    break;
                                }
                                if (v98 == 0) {
                                    // goto LABEL_508;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v104 = v98.getBytes(v99);
                                if (Cipher.class == 0) {
                                    break;
                                }
                                if (self.doFinal == 0) {
                                    break;
                                }
                                if (v34 == 0) {
                                    // goto LABEL_508;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v106 = v34.doFinal(v104);
                                if (sW.class == 0) {
                                    break;
                                }
                                if (sW.a == 0) {
                                    break;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                if (String.class == 0) {
                                    break;
                                }
                                if (self.intern == 0) {
                                    break;
                                }
                                if ((sW.a(v34.doFinal(v104))) == 0) {
                                    // goto LABEL_508;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v112 = sW.a(v34.doFinal(v104)).intern();
                                if (((int)v519) >= 0xFF) {
                                    v111 = -1;
                                } else {
                                    v113 = v519 + 1;
                                }
                                if (((int)v111) != 0) {
                                    if (v70 == 0) {
                                        // goto LABEL_508;
                                    }
                                    v70[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if ((v87 + ((int)v525)) < ((int)v521)) {
                                        v134 = v87 + v525;
                                        if (v72 == 0) {
                                            // goto LABEL_508;
                                        }
                                        v136 = v524 + 1;
                                        v137 = v72.charAt(v87 + v525);
                                        v80 = v113 + 1;
                                        v82 = v72.charAt(v87 + v525);
                                        v83 = v524 + 1;
                                        if (v113 == 255) {
                                        }
                                        // goto LABEL_95;
                                        // goto LABEL_4;
                                    }
                                    if (((int)(NativeSupport.raw(20228, v563))) != 0) {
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
                                        v126 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v563 = v126.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v128 = NewGlobalRef(v563);
                                        v117 = sub_46EF4360ED20(env, 20228, v128);
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v124 = sub_46EF4360F510(env, v117);
                                } else {
                                    if (v70 == 0) {
                                        // goto LABEL_508;
                                    }
                                    v70[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v118 = v87 + v525;
                                    if ((v87 + ((int)v525)) >= ((int)v521)) {
                                        if (sW.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (sW.b == 0) {
                                            // goto LABEL_4;
                                        }
                                        sW.b = v70;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (ConcurrentHashMap.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v144 = new ConcurrentHashMap();
                                        if (v144 == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self. >= init>) {
                                            // goto LABEL_4;
                                        }
                                        if (v144 == 0) {
                                            // goto LABEL_508;
                                        }
                                        super.<init>();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (sW.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (sW.c == 0) {
                                            // goto LABEL_4;
                                        }
                                        sW.c = v144;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (HashMap.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v151 = new HashMap();
                                        if (v151 == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self. >= init>) {
                                            // goto LABEL_4;
                                        }
                                        if (v151 == 0) {
                                            // goto LABEL_508;
                                        }
                                        super.<init>(13);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (sW.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (sW.g == 0) {
                                            // goto LABEL_4;
                                        }
                                        sW.g = v151;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)(NativeSupport.raw(20232, v561))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v157 = NativeSupport.newString(stack);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v561 = v157.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v159 = NewGlobalRef(v561);
                                            v156 = sub_46EF4360ED20(env, 20232, v159);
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
                                        v163 = Cipher.getInstance(v156);
                                        if (((int)(NativeSupport.raw(20234, v560))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v165 = NativeSupport.newString(&4522052);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v560 = v165.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v167 = NewGlobalRef(v560);
                                            v164 = sub_46EF4360ED20(env, 20234, v167);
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
                                        v171 = new byte[8];
                                        if (v171 == 0) {
                                            // goto LABEL_4;
                                        }
                                        v515 = __PAIR64__((int)(v551 >>> 32), v550);
                                        if ((((int)0) >= v171.length) || (((int)0) < 0)) {
                                            // goto LABEL_511;
                                        }
                                        NativeSupport.setByteArrayRegion(v171, (int)0, 1, v515);
                                        while (1) {
                                            v521 = 1;
                                            v183 = ((long)(v29 << 8)) >> 56;
                                            v515 = (int)(((int)(v183 >>> 32)) >>> 32);
                                            v515 = (byte)v183;
                                            if (v171 == 0) {
                                                // goto LABEL_508;
                                            }
                                            if ((((int)1) >= v171.length) || (((int)1) < 0)) {
                                                // goto LABEL_511;
                                            }
                                            NativeSupport.setByteArrayRegion(v171, (int)1, 1, v515);
                                            if (v113 >= 0xFF) {
                                                v648 = Cipher.getInstance(v156);
                                                v649 = SecretKeyFactory.getInstance(v164);
                                                SecretKeyFactory.getInstance(v164) = v649;
                                            } else {
                                                v188 = v113 + 1;
                                            }
                                            v176 = v521 + 1;
                                            v175 = 8 + 8;
                                            v523 = v188;
                                            if (v175 == 64) {
                                                if (DESKeySpec.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v171 == 0) {
                                                    // goto LABEL_508;
                                                }
                                                super.<init>(v171);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (SecretKeyFactory.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.generateSecret == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if ((SecretKeyFactory.getInstance(v164)) == 0) {
                                                    // goto LABEL_508;
                                                }
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (IvParameterSpec.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v196 = new IvParameterSpec();
                                                if (v196 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (IvParameterSpec.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v196 == 0) {
                                                    // goto LABEL_508;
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
                                                if (v648 == 0) {
                                                    // goto LABEL_508;
                                                }
                                                v648.init(2, SecretKeyFactory.getInstance(v164).generateSecret(v171), v196);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v201 = new long[8];
                                                if (v201 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (((int)(NativeSupport.raw(20236, v559))) != 0) {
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
                                                    v204 = NativeSupport.newString(stack);
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.intern == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v559 = v204.intern();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v206 = NewGlobalRef(v559);
                                                    v203 = sub_46EF4360ED20(env, 20236, v206);
                                                }
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v207 = sub_46EF4360F510(env, v203);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                // label LABEL_235:
                                                v518 = v207;
                                                v521 = 8;
                                                if (self.substring == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (v203 == 0) {
                                                    // goto LABEL_508;
                                                }
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (((int)(NativeSupport.raw(20239, v558))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v222 = NativeSupport.newString(stack);
                                                    if (self.intern == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v558 = v222.intern();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v224 = NewGlobalRef(v558);
                                                    v221 = sub_46EF4360ED20(env, 20239, v224);
                                                }
                                                if (self.getBytes == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if ((v203.substring(0, 8)) != 0) {
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v226 = v203.substring(0, 8).getBytes(v221);
                                                    if (v226 != 0) {
                                                        if ((((int)0) < v226.length) && (((int)0) >= 0)) {
                                                            v228 = GetPrimitiveArrayCritical(v226, 0);
                                                            ReleasePrimitiveArrayCritical(v226, v228, 2);
                                                            if ((((int)1) < v226.length) && (((int)1) >= 0)) {
                                                                v230 = GetPrimitiveArrayCritical(v226, 0);
                                                                ReleasePrimitiveArrayCritical(v226, v230, 2);
                                                                if ((((int)2) < v226.length) && (((int)2) >= 0)) {
                                                                    v232 = GetPrimitiveArrayCritical(v226, 0);
                                                                    ReleasePrimitiveArrayCritical(v226, v232, 2);
                                                                    if ((((int)3) < v226.length) && (((int)3) >= 0)) {
                                                                        v234 = GetPrimitiveArrayCritical(v226, 0);
                                                                        ReleasePrimitiveArrayCritical(v226, v234, 2);
                                                                        if ((((int)4) < v226.length) && (((int)4) >= 0)) {
                                                                            v236 = GetPrimitiveArrayCritical(v226, 0);
                                                                            ReleasePrimitiveArrayCritical(v226, v236, 2);
                                                                            if ((((int)5) < v226.length) && (((int)5) >= 0)) {
                                                                                v238 = GetPrimitiveArrayCritical(v226, 0);
                                                                                ReleasePrimitiveArrayCritical(v226, v238, 2);
                                                                                if ((((int)6) < v226.length) && (((int)6) >= 0)) {
                                                                                    v240 = GetPrimitiveArrayCritical(v226, 0);
                                                                                    ReleasePrimitiveArrayCritical(v226, v240, 2);
                                                                                    if ((((int)7) < v226.length) && (((int)7) >= 0)) {
                                                                                        v242 = GetPrimitiveArrayCritical(v226, 0);
                                                                                        ReleasePrimitiveArrayCritical(v226, v242, 2);
                                                                                        v243 = LOBYTE(*(v242 + ((int)7)));
                                                                                        v244 = new byte[8];
                                                                                        if (v244 == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v525 = 0 + 1;
                                                                                        while (1) {
                                                                                            v549 = v521;
                                                                                            v552 = v525;
                                                                                            v515 = (int)(SHIBYTE(v243));
                                                                                            if (((int)0) >= v244.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)0) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            NativeSupport.setByteArrayRegion(v244, (int)0, 1, v515);
                                                                                            v515 = (int)(SBYTE6(v243));
                                                                                            if (((int)1) >= v244.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)1) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            NativeSupport.setByteArrayRegion(v244, (int)1, 1, v515);
                                                                                            v515 = (int)(SBYTE5(v243));
                                                                                            if (((int)2) >= v244.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)2) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            NativeSupport.setByteArrayRegion(v244, (int)2, 1, v515);
                                                                                            v263 = (int)(v243 >>> 32);
                                                                                            v263 = SBYTE4(v243);
                                                                                            if (((int)3) >= v244.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)3) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            NativeSupport.setByteArrayRegion(v244, (int)3, 1, v263);
                                                                                            v266 = v243 >> 24;
                                                                                            v266 = SBYTE3(v243);
                                                                                            if (((int)4) >= v244.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)4) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            NativeSupport.setByteArrayRegion(v244, (int)4, 1, v266);
                                                                                            v269 = v243 >> 16;
                                                                                            v269 = SBYTE2(v243);
                                                                                            if (((int)5) >= v244.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)5) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            NativeSupport.setByteArrayRegion(v244, (int)5, 1, v269);
                                                                                            v272 = v243 >> 8;
                                                                                            v272 = SBYTE1(v243);
                                                                                            if (((int)6) >= v244.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)6) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            NativeSupport.setByteArrayRegion(v244, (int)6, 1, v272);
                                                                                            v515 = (int)(((int)(v243 >>> 32)) >>> 32);
                                                                                            v515 = (byte)v243;
                                                                                            if ((((int)7) >= v244.length) || (((int)7) < 0)) {
                                                                                                break;
                                                                                            }
                                                                                            NativeSupport.setByteArrayRegion(v244, (int)7, 1, v515);
                                                                                            if (Cipher.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (self.doFinal == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (v163 == 0) {
                                                                                                // goto LABEL_508;
                                                                                            }
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v278 = v163.doFinal(v244);
                                                                                            if ((v163.doFinal(v244)) == 0) {
                                                                                                // goto LABEL_508;
                                                                                            }
                                                                                            v279 = v163.doFinal(v244).length;
                                                                                            if (((int)0) >= v279) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)0) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            v280 = GetPrimitiveArrayCritical(v278, 0);
                                                                                            ReleasePrimitiveArrayCritical(v278, v280, 2);
                                                                                            if (((int)1) >= v278.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)1) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            v282 = GetPrimitiveArrayCritical(v278, 0);
                                                                                            ReleasePrimitiveArrayCritical(v278, v282, 2);
                                                                                            if (((int)2) >= v278.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)2) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            v284 = GetPrimitiveArrayCritical(v278, 0);
                                                                                            ReleasePrimitiveArrayCritical(v278, v284, 2);
                                                                                            if (((int)3) >= v278.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)3) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            v286 = GetPrimitiveArrayCritical(v278, 0);
                                                                                            ReleasePrimitiveArrayCritical(v278, v286, 2);
                                                                                            if (((int)4) >= v278.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)4) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            v288 = GetPrimitiveArrayCritical(v278, 0);
                                                                                            ReleasePrimitiveArrayCritical(v278, v288, 2);
                                                                                            if (((int)5) >= v278.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)5) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            v290 = GetPrimitiveArrayCritical(v278, 0);
                                                                                            ReleasePrimitiveArrayCritical(v278, v290, 2);
                                                                                            if (((int)6) >= v278.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)6) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            v292 = GetPrimitiveArrayCritical(v278, 0);
                                                                                            ReleasePrimitiveArrayCritical(v278, v292, 2);
                                                                                            if ((((int)7) >= v278.length) || (((int)7) < 0)) {
                                                                                                break;
                                                                                            }
                                                                                            v294 = GetPrimitiveArrayCritical(v278, 0);
                                                                                            ReleasePrimitiveArrayCritical(v278, v294, 2);
                                                                                            if (v523 >= 0xFF) {
                                                                                            } else {
                                                                                                v295 = v523 + 1;
                                                                                            }
                                                                                            v524 = v295;
                                                                                            if (((int)(LOBYTE(*(v242 + ((int)7))))) != 0) {
                                                                                                if (v201 == 0) {
                                                                                                    // goto LABEL_508;
                                                                                                }
                                                                                                if ((((int)0) >= v201.length) || (((int)0) < 0)) {
                                                                                                    // goto LABEL_511;
                                                                                                }
                                                                                                v599 = LOBYTE(*(v242 + ((int)7)));
                                                                                                SetLongArrayRegion(v201, (int)0, 1, v599);
                                                                                                if (((int)v549) < ((int)v518)) {
                                                                                                    if (((int)v524) == 255) {
                                                                                                    } else {
                                                                                                        v346 = v524 + 1;
                                                                                                    }
                                                                                                    v216 = v549 + 8;
                                                                                                    // goto LABEL_235;
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (((int)(NativeSupport.raw(20242, v557))) != 0) {
                                                                                                } else {
                                                                                                    __rdtsc();
                                                                                                    __rdtsc();
                                                                                                    __rdtsc();
                                                                                                    __rdtsc();
                                                                                                    v314 = NativeSupport.newString(stack);
                                                                                                    if (String.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (self.intern == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v557 = v314.intern();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v316 = NewGlobalRef(v557);
                                                                                                    v305 = sub_46EF4360ED20(env, 20242, v316);
                                                                                                }
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v312 = sub_46EF4360F510(env, v305);
                                                                                            } else {
                                                                                                if ((sub_46EF4360F510(env, v305)) == 0) {
                                                                                                    // goto LABEL_508;
                                                                                                }
                                                                                                v306 = sub_46EF4360F510(env, v305).length;
                                                                                                if ((((int)v305) >= v306) || (((int)v305) < 0)) {
                                                                                                    // goto LABEL_511;
                                                                                                }
                                                                                                v598 = v549 + 8;
                                                                                                SetLongArrayRegion(v201, (int)v305, 1, v598);
                                                                                                if (((int)v549) >= ((int)v518)) {
                                                                                                    if (sW.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (sW.e == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    sW.e = v201;
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (ConcurrentHashMap.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v354 = new ConcurrentHashMap();
                                                                                                    if (v354 == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (self. >= init>) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (v354 == 0) {
                                                                                                        // goto LABEL_508;
                                                                                                    }
                                                                                                    super.<init>();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (sW.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (sW.f == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    sW.f = v354;
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (((int)(NativeSupport.raw(20247, v553))) == 0) {
                                                                                                        if (Object.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (lookup == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v360 = Object.lookup();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        // goto LABEL_4;
                                                                                                        if (Class.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v362 = new Class[3];
                                                                                                        if (MethodHandles.Lookup.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v362[0] = MethodHandles.Lookup.class;
                                                                                                        if (String.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v362[1] = String.class;
                                                                                                        if (MethodType.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v362[2] = MethodType.class;
                                                                                                        if (MethodType.methodType == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v368 = MethodType.methodType();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (MethodHandles.Lookup.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (self.findStatic == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v360.findStatic();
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
                                                                                                        v376 = new Class[2];
                                                                                                        v376[0] = Integer.TYPE;
                                                                                                        if (Long.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (Long.TYPE == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v376[1] = Long.TYPE;
                                                                                                        if (MethodType.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v383 = MethodType.methodType();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (Object.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v385 = new Object[3];
                                                                                                        v385[0] = v360;
                                                                                                        v385[1] = "i";
                                                                                                        v385[2] = v383;
                                                                                                        if (InternalUtil.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v553 = InternalUtil.invokeMethodHandle();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (InternalUtil.spreadOf == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v553 = InternalUtil.spreadOf();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v391 = NewGlobalRef(v553);
                                                                                                        v553 = sub_46EF4360ED20(env, 20247, v391);
                                                                                                    }
                                                                                                    if (Object.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v393 = new Object[2];
                                                                                                    if (Integer.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (Integer.valueOf == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v397 = Integer.valueOf();
                                                                                                    v393[0] = v397;
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (Long.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (Long.valueOf == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v401 = Long.valueOf();
                                                                                                    v393[1] = v401;
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (InternalUtil.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (InternalUtil.invokeSpread == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v405 = InternalUtil.invokeSpread();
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
                                                                                                    if (sW.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (sW.w == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    sW.w = (int)(v405.intValue());
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (((int)(NativeSupport.raw(20248, v555))) != 0) {
                                                                                                    } else {
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        v411 = NativeSupport.newString(stack);
                                                                                                        if (String.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (self.intern == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v555 = v411.intern();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v413 = NewGlobalRef(v555);
                                                                                                        v410 = sub_46EF4360ED20(env, 20248, v413);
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
                                                                                                    v417 = Cipher.getInstance(v410);
                                                                                                    if (((int)(NativeSupport.raw(20249, v554))) != 0) {
                                                                                                    } else {
                                                                                                        __rdtsc();
                                                                                                        v419 = NativeSupport.newString(&4522052);
                                                                                                        if (String.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (self.intern == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v554 = v419.intern();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v421 = NewGlobalRef(v554);
                                                                                                        v418 = sub_46EF4360ED20(env, 20249, v421);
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
                                                                                                    v425 = new byte[8];
                                                                                                    if (v425 == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v515 = __PAIR64__((int)(v551 >>> 32), v550);
                                                                                                    if ((((int)0) >= v425.length) || (((int)0) < 0)) {
                                                                                                        // goto LABEL_511;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v425, (int)0, 1, v515);
                                                                                                    v551 = v524;
                                                                                                    while (1) {
                                                                                                        v515 = (int)((byte)(((long)(v29 << 8)) >> 56));
                                                                                                        if (v425 == 0) {
                                                                                                            // goto LABEL_508;
                                                                                                        }
                                                                                                        if ((((int)1) >= v425.length) || (((int)1) < 0)) {
                                                                                                            // goto LABEL_511;
                                                                                                        }
                                                                                                        NativeSupport.setByteArrayRegion(v425, (int)1, 1, v515);
                                                                                                        if (v551 >= 0xFF) {
                                                                                                            v623 = Cipher.getInstance(v410);
                                                                                                            v624 = SecretKeyFactory.getInstance(v418);
                                                                                                            SecretKeyFactory.getInstance(v418) = v624;
                                                                                                        } else {
                                                                                                            v448 = v551 + 1;
                                                                                                        }
                                                                                                        v438 = ((int)1) + 1;
                                                                                                        v429 = 8 + 8;
                                                                                                        v549 = v448;
                                                                                                        v551 = v448;
                                                                                                        if (v429 == 64) {
                                                                                                            if (DESKeySpec.class == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            // goto LABEL_4;
                                                                                                            if (self. >= init>) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (v425 == 0) {
                                                                                                                // goto LABEL_508;
                                                                                                            }
                                                                                                            super.<init>(v425);
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (SecretKeyFactory.class == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (self.generateSecret == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if ((SecretKeyFactory.getInstance(v418)) == 0) {
                                                                                                                // goto LABEL_508;
                                                                                                            }
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (IvParameterSpec.class == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v458 = new IvParameterSpec();
                                                                                                            if (v458 == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            // goto LABEL_4;
                                                                                                            if (IvParameterSpec.class == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (self. >= init>) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (v458 == 0) {
                                                                                                                // goto LABEL_508;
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
                                                                                                            if (v623 == 0) {
                                                                                                                // goto LABEL_508;
                                                                                                            }
                                                                                                            v623.init(2, SecretKeyFactory.getInstance(v418).generateSecret(v425), v458);
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v464 = new byte[8];
                                                                                                            if (v464 == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (((int)0) >= v464.length) {
                                                                                                                // goto LABEL_511;
                                                                                                            }
                                                                                                            if (((int)0) < 0) {
                                                                                                                // goto LABEL_511;
                                                                                                            }
                                                                                                            v533 = (int)(SHIBYTE(0xF584989BCA7660AD));
                                                                                                            NativeSupport.setByteArrayRegion(v464, (int)0, 1, v533);
                                                                                                            if (((int)1) >= v464.length) {
                                                                                                                // goto LABEL_511;
                                                                                                            }
                                                                                                            if (((int)1) < 0) {
                                                                                                                // goto LABEL_511;
                                                                                                            }
                                                                                                            v532 = (int)(SBYTE6(0xF584989BCA7660AD));
                                                                                                            NativeSupport.setByteArrayRegion(v464, (int)1, 1, v532);
                                                                                                            if (((int)2) >= v464.length) {
                                                                                                                // goto LABEL_511;
                                                                                                            }
                                                                                                            if (((int)2) < 0) {
                                                                                                                // goto LABEL_511;
                                                                                                            }
                                                                                                            v531 = (int)(SBYTE5(0xF584989BCA7660AD));
                                                                                                            NativeSupport.setByteArrayRegion(v464, (int)2, 1, v531);
                                                                                                            v472 = (int)(0xF584989BCA7660AD >>> 32);
                                                                                                            v472 = SBYTE4(0xF584989BCA7660AD);
                                                                                                            if (((int)3) >= v464.length) {
                                                                                                                // goto LABEL_511;
                                                                                                            }
                                                                                                            if (((int)3) < 0) {
                                                                                                                // goto LABEL_511;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v464, (int)3, 1, v472);
                                                                                                            v475 = 0xF584989BCA7660AD >> 24;
                                                                                                            v475 = SBYTE3(0xF584989BCA7660AD);
                                                                                                            if (((int)4) >= v464.length) {
                                                                                                                // goto LABEL_511;
                                                                                                            }
                                                                                                            if (((int)4) < 0) {
                                                                                                                // goto LABEL_511;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v464, (int)4, 1, v475);
                                                                                                            v478 = 0xF584989BCA7660AD >> 16;
                                                                                                            v478 = SBYTE2(0xF584989BCA7660AD);
                                                                                                            if (((int)5) >= v464.length) {
                                                                                                                // goto LABEL_511;
                                                                                                            }
                                                                                                            if (((int)5) < 0) {
                                                                                                                // goto LABEL_511;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v464, (int)5, 1, v478);
                                                                                                            v481 = 0xF584989BCA7660AD >> 8;
                                                                                                            v481 = SBYTE1(0xF584989BCA7660AD);
                                                                                                            if (((int)6) >= v464.length) {
                                                                                                                // goto LABEL_511;
                                                                                                            }
                                                                                                            if (((int)6) < 0) {
                                                                                                                // goto LABEL_511;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v464, (int)6, 1, v481);
                                                                                                            if ((((int)7) >= v464.length) || (((int)7) < 0)) {
                                                                                                                // goto LABEL_511;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v464, (int)7, 1, &0xF584989BCA7660AD);
                                                                                                            if (Cipher.class == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (self.doFinal == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (v417 == 0) {
                                                                                                                // goto LABEL_508;
                                                                                                            }
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v487 = v417.doFinal(v464);
                                                                                                            if ((v417.doFinal(v464)) == 0) {
                                                                                                                // goto LABEL_508;
                                                                                                            }
                                                                                                            v488 = v417.doFinal(v464).length;
                                                                                                            if ((((int)0) < v488) && (((int)0) >= 0)) {
                                                                                                                v489 = GetPrimitiveArrayCritical(v487, 0);
                                                                                                                ReleasePrimitiveArrayCritical(v487, v489, 2);
                                                                                                                if ((((int)1) < v487.length) && (((int)1) >= 0)) {
                                                                                                                    v491 = GetPrimitiveArrayCritical(v487, 0);
                                                                                                                    ReleasePrimitiveArrayCritical(v487, v491, 2);
                                                                                                                    if ((((int)2) < v487.length) && (((int)2) >= 0)) {
                                                                                                                        v493 = GetPrimitiveArrayCritical(v487, 0);
                                                                                                                        ReleasePrimitiveArrayCritical(v487, v493, 2);
                                                                                                                        if ((((int)3) < v487.length) && (((int)3) >= 0)) {
                                                                                                                            v495 = GetPrimitiveArrayCritical(v487, 0);
                                                                                                                            ReleasePrimitiveArrayCritical(v487, v495, 2);
                                                                                                                            if ((((int)4) < v487.length) && (((int)4) >= 0)) {
                                                                                                                                v497 = GetPrimitiveArrayCritical(v487, 0);
                                                                                                                                ReleasePrimitiveArrayCritical(v487, v497, 2);
                                                                                                                                if ((((int)5) < v487.length) && (((int)5) >= 0)) {
                                                                                                                                    v499 = GetPrimitiveArrayCritical(v487, 0);
                                                                                                                                    ReleasePrimitiveArrayCritical(v487, v499, 2);
                                                                                                                                    if ((((int)6) < v487.length) && (((int)6) >= 0)) {
                                                                                                                                        v501 = GetPrimitiveArrayCritical(v487, 0);
                                                                                                                                        ReleasePrimitiveArrayCritical(v487, v501, 2);
                                                                                                                                        if ((((int)7) < v487.length) && (((int)7) >= 0)) {
                                                                                                                                            v503 = GetPrimitiveArrayCritical(v487, 0);
                                                                                                                                            ReleasePrimitiveArrayCritical(v487, v503, 2);
                                                                                                                                            if (((int)(v549 - 255)) <= 0xFFFFFEFF) {
                                                                                                                                                qmemcpy(stack, stack, 24);
                                                                                                                                            }
                                                                                                                                            sW.h = 0xF584989BCA7660AD;
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                            // goto LABEL_511;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                if (((int)v163) == 255) {
                                                                                                } else {
                                                                                                    v313 = v163 + 1;
                                                                                                }
                                                                                            }
                                                                                            v524 = v313;
                                                                                            v518 = v34;
                                                                                            if (String.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (self.substring == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (v163 == 0) {
                                                                                                // goto LABEL_508;
                                                                                            }
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (((int)(NativeSupport.raw(20244, v556))) != 0) {
                                                                                            } else {
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                v319 = NativeSupport.newString(stack);
                                                                                                if (self.intern == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v556 = v319.intern();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v321 = NewGlobalRef(v556);
                                                                                                v318 = sub_46EF4360ED20(env, 20244, v321);
                                                                                            }
                                                                                            if (self.getBytes == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if ((v163.substring(v549, v549 + 8)) == 0) {
                                                                                                // goto LABEL_508;
                                                                                            }
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v226 = v163.substring(v549, v549 + 8).getBytes(v318);
                                                                                            if (v226 == 0) {
                                                                                                // goto LABEL_508;
                                                                                            }
                                                                                            if (((int)0) >= v226.length) {
                                                                                                // goto LABEL_511;
                                                                                            }
                                                                                            if (((int)0) < 0) {
                                                                                                // goto LABEL_511;
                                                                                            }
                                                                                            v324 = GetPrimitiveArrayCritical(v226, 0);
                                                                                            ReleasePrimitiveArrayCritical(v226, v324, 2);
                                                                                            if (((int)1) >= v226.length) {
                                                                                                // goto LABEL_511;
                                                                                            }
                                                                                            if (((int)1) < 0) {
                                                                                                // goto LABEL_511;
                                                                                            }
                                                                                            v326 = GetPrimitiveArrayCritical(v226, 0);
                                                                                            ReleasePrimitiveArrayCritical(v226, v326, 2);
                                                                                            if (((int)2) >= v226.length) {
                                                                                                // goto LABEL_511;
                                                                                            }
                                                                                            if (((int)2) < 0) {
                                                                                                // goto LABEL_511;
                                                                                            }
                                                                                            v328 = GetPrimitiveArrayCritical(v226, 0);
                                                                                            ReleasePrimitiveArrayCritical(v226, v328, 2);
                                                                                            if (((int)3) >= v226.length) {
                                                                                                // goto LABEL_511;
                                                                                            }
                                                                                            if (((int)3) < 0) {
                                                                                                // goto LABEL_511;
                                                                                            }
                                                                                            v330 = GetPrimitiveArrayCritical(v226, 0);
                                                                                            ReleasePrimitiveArrayCritical(v226, v330, 2);
                                                                                            if (((int)4) >= v226.length) {
                                                                                                // goto LABEL_511;
                                                                                            }
                                                                                            if (((int)4) < 0) {
                                                                                                // goto LABEL_511;
                                                                                            }
                                                                                            v332 = GetPrimitiveArrayCritical(v226, 0);
                                                                                            ReleasePrimitiveArrayCritical(v226, v332, 2);
                                                                                            if (((int)5) >= v226.length) {
                                                                                                // goto LABEL_511;
                                                                                            }
                                                                                            if (((int)5) < 0) {
                                                                                                // goto LABEL_511;
                                                                                            }
                                                                                            v334 = GetPrimitiveArrayCritical(v226, 0);
                                                                                            ReleasePrimitiveArrayCritical(v226, v334, 2);
                                                                                            if (((int)6) >= v226.length) {
                                                                                                // goto LABEL_511;
                                                                                            }
                                                                                            if (((int)6) < 0) {
                                                                                                // goto LABEL_511;
                                                                                            }
                                                                                            v336 = GetPrimitiveArrayCritical(v226, 0);
                                                                                            ReleasePrimitiveArrayCritical(v226, v336, 2);
                                                                                            if ((((int)7) >= v226.length) || (((int)7) < 0)) {
                                                                                                // goto LABEL_511;
                                                                                            }
                                                                                            v338 = GetPrimitiveArrayCritical(v226, 0);
                                                                                            ReleasePrimitiveArrayCritical(v226, v338, 2);
        // [invalid target] (int)((LOWORD(*(v336 + ((int)6)))) << 8) = (LOBYTE(*(v338 + ((int)7)))) | ((int)((int)((LOWORD(*(v336 + ((int)6)))) << 8)));
                                                                                            v339 = (int)((LOWORD(*(v336 + ((int)6)))) << 8);
                                                                                            v525 = v552 + 1;
                                                                                            v253 = v549 + 8;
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
                                                        // goto LABEL_511;
                                                    }
                                                }
                                                // goto LABEL_508;
                                            }
                                        }
                                    }
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.charAt == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (v163 == 0) {
                                        // goto LABEL_508;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v121 = v163.charAt(v118);
                                    if (v188 == 255) {
                                    } else {
                                        v125 = v188 + 1;
                                    }
                                }
                                v130 = v226 + 1;
                                v131 = (int)(((int)(v130 >>> 32)) >>> 32);
                                v131 = v121 + v130;
                                if (v163 == 0) {
                                    // goto LABEL_508;
                                }
                                v92 = v524 + 1;
                                continue;
                                // goto LABEL_4;
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_508:
            // goto LABEL_509;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
