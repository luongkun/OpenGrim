package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/jE
public class jE {

    private On d; // La/On;
    private static boolean w; // Z
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map e; // Ljava/util/Map;
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] g; // [Ljava/lang/String;

    public jE() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3b63b640  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean c(Object arg0) {
            long v11;
            long v16;
            long v17;
            long v21;
            long v24;
            long v27;
            long v35;
            long v39;
            long v45;
            long v48;
            long v50;
            long v56;
            long v60;
            long v62;
            long v63;
            long v66;

        v66 = jE.a ^ 0x183125FE2731;
        if (((int)(NativeSupport.raw(33293, v60))) == 0) {
            v24 = Object.lookup();
            v27 = new Class[3];
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = MethodType.class;
            v35 = MethodType.methodType();
            v62 = v24.findStatic();
            return false;
            v39 = new Class[2];
            v45 = GetStaticObjectField(Long.class);
            v39[0] = v45;
            v39[1] = Long.TYPE;
            v48 = MethodType.methodType();
            v50 = new Object[3];
            v50[0] = v24;
            v50[1] = "\u00ed";
            v50[2] = v48;
            v60 = InternalUtil.invokeMethodHandle();
            v60 = InternalUtil.spreadOf();
            v56 = NewGlobalRef(v60);
            v60 = sub_46EF4360ED20(env, 33293, v56);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (self != 0) {
            v63 = self.D(arg0);
        }
    }

    // native EA: 0x46ef3b644590  ((Ljava/lang/Object;La/Priority;)Z)
    // lift confidence: low
    public boolean D(Object arg0, Priority arg1) {
            long v11;
            long v13;
            long v14;
            long v20;
            long v21;
            long v25;
            long v27;
            long v28;
            long v34;
            long v35;
            long v39;
            long v41;
            long v46;
            long v47;
            long v51;
            long v53;
            long v58;
            long v59;
            long v63;
            long v65;
            long v70;
            long v71;
            long v75;
            long v77;
            long v79;
            long v85;
            long v93;
            long v102;
            long v104;
            long v108;
            long v110;
            long v115;
            long v116;
            long v120;
            long v131;
            long v132;
            long v134;
            long v137;
            long v141;
            long v142;
            long v145;
            long v149;
            long v154;
            long v155;
            long v159;
            long v160;
            long v163;
            long v165;
            long v172;
            long v177;
            long v186;
            long v188;
            long v194;
            long v198;
            long v201;
            long v205;
            long v208;
            long v211;
            long v213;
            long v219;
            long v221;
            long v223;
            long v226;
            long v229;
            long v235;
            long v240;
            long v244;
            long v246;
            long v252;
            long v255;
            long v257;
            long v264;
            long v269;
            long v275;
            long v278;
            long v280;
            long v286;
            long v288;
            long v290;
            long v297;
            long v302;
            long v305;
            long v313;
            long v315;
            long v319;
            long v321;
            long v323;
            long v329;
            long v334;
            long v343;
            long v345;
            long v349;
            long v356;
            long v357;
            long v365;
            long v366;
            long v367;
            long v368;
            long v369;
            long v372;

        v11 = jE.a ^ 0x440AC40B49E5;
        if (((int)(NativeSupport.raw(33302, v366))) == 0) {
            // label LABEL_123:
            v132 = NativeSupport.exceptionOccurred();
            // goto LABEL_136;
            v13 = env;
            if (Class.class == 0) {
                // goto LABEL_135;
            }
            v134 = NativeSupport.raw(a1, 3, Class.class, 0);
            v13 = env;
            // label LABEL_135:
            v132 = NativeSupport.raw(a1);
            // label LABEL_136:
            v145 = env;
            if ((NativeSupport.raw(a1, v132, Pl.class)) != 0) {
                // goto LABEL_139;
            }
            // label LABEL_152:
            v160 = env;
            // goto LABEL_153;
            // label LABEL_151:
            NativeSupport.raw(a1);
            // goto LABEL_152;
            NativeSupport.raw(a1, v134, 2, v137);
            if (methodType == 0) {
                // goto LABEL_131;
            }
            v141 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_131;
            }
            if (jE.class == 0) {
                // goto LABEL_131;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_131;
            }
            v198 = env;
            if (self.findStatic == 0) {
                // goto LABEL_227;
            }
            v356 = NativeSupport.raw(a1, aBxes);
            v372 = v131.findStatic();
            // goto LABEL_131;
            v27 = env;
            if (Class.class == 0) {
                // goto LABEL_230;
            }
            v201 = NativeSupport.raw(a1, 2, Class.class, 0, v356, v141);
            if (Long.class == 0) {
                // goto LABEL_131;
            }
            v205 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_231;
            }
            v208 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v201[0] = v208;
            v201[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_131;
            }
            v211 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_131;
            }
            v27 = env;
            if (Object.class == 0) {
                // goto LABEL_230;
            }
            v213 = NativeSupport.raw(a1, 3, Object.class, 0, v201);
            v213[0] = v131;
            v213[1] = "\u00ed";
            v213[2] = v211;
            if (InternalUtil.class == 0) {
                // goto LABEL_131;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_131;
            }
            v366 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_131;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_131;
            }
            v366 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_131;
            }
            v219 = NewGlobalRef(v366);
            v366 = sub_46EF4360ED20(a1, 33302, v219);
        }
        v13 = env;
        v14 = NativeSupport.raw(a1, 2, Object.class, 0);
        v20 = Long.valueOf();
        v14[0] = v20;
        v21 = Long.valueOf();
        v14[1] = v21;
        v25 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(33303, v366))) != 0) {
            // goto LABEL_18;
        }
        // label LABEL_131:
        v142 = NativeSupport.exceptionOccurred();
        // goto LABEL_132;
        v27 = env;
        if (Class.class == 0) {
            // goto LABEL_230;
        }
        v223 = NativeSupport.raw(a1, 3, Class.class, 0);
        v27 = env;
        // label LABEL_230:
        v142 = NativeSupport.raw(a1);
        // goto LABEL_132;
        NativeSupport.raw(a1, v372, 2, v226);
        if (methodType == 0) {
            // goto LABEL_131;
        }
        v229 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_131;
        }
        if (jE.class == 0) {
            // goto LABEL_131;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_131;
        }
        v198 = env;
        v357 = NativeSupport.raw(a1, aBxes);
        v221.findStatic();
        // goto LABEL_131;
        v27 = env;
        if (Class.class == 0) {
            // goto LABEL_230;
        }
        v235 = NativeSupport.raw(a1, 3, Class.class, 0, v357, v229);
        v27 = env;
        if (Object.class == 0) {
            // goto LABEL_230;
        }
        NativeSupport.raw(a1, v235, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_131;
        }
        v205 = env;
        v240 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v235[1] = v240;
        v235[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_131;
        }
        v244 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_131;
        }
        v27 = env;
        v246 = NativeSupport.raw(a1, 3, Object.class, 0, v235);
        v246[0] = v221;
        v246[1] = "\u00e7";
        v246[2] = v244;
        v366 = InternalUtil.invokeMethodHandle();
        v366 = InternalUtil.spreadOf();
        v252 = NewGlobalRef(v366);
        v366 = sub_46EF4360ED20(a1, 33303, v252);
        // label LABEL_18:
        v27 = env;
        v28 = NativeSupport.raw(a1, 3, Object.class, 0, v14);
        v28[0] = v25;
        v34 = Long.valueOf();
        v28[1] = v34;
        v35 = Long.valueOf();
        v28[2] = v35;
        v39 = InternalUtil.invokeSpread();
        if (v39 == 0) {
            return false;
        }
        if (((int)(NativeSupport.raw(33305, v366))) == 0) {
            v255 = Object.lookup();
            return false;
            v257 = new Class[3];
            v257[0] = MethodHandles.Lookup.class;
            v257[1] = String.class;
            v257[2] = MethodType.class;
            v264 = MethodType.methodType();
            return false;
            v255.findStatic();
            return false;
            v269 = new Class[2];
            v275 = GetStaticObjectField(Long.class);
            v269[0] = v275;
            v269[1] = Long.TYPE;
            v278 = MethodType.methodType();
            v280 = new Object[3];
            v280[0] = v255;
            v280[1] = "\u00ed";
            v280[2] = v278;
            v366 = InternalUtil.invokeMethodHandle();
            v366 = InternalUtil.spreadOf();
            v286 = NewGlobalRef(v366);
            v366 = sub_46EF4360ED20(a1, 33305, v286);
        }
        v41 = new Object[2];
        v46 = Long.valueOf();
        v41[0] = v46;
        v47 = Long.valueOf();
        v41[1] = v47;
        v51 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(33306, v366))) == 0) {
            v288 = Object.lookup();
            return false;
            v290 = new Class[3];
            v290[0] = MethodHandles.Lookup.class;
            v290[1] = String.class;
            v290[2] = MethodType.class;
            v297 = MethodType.methodType();
            return false;
            v288.findStatic();
            return false;
            v302 = new Class[3];
            v305 = env;
            NativeSupport.raw(a1, v302, 0, Object.class);
            v302[1] = Long.TYPE;
            v302[2] = Long.TYPE;
            v313 = MethodType.methodType();
            v315 = new Object[3];
            v315[0] = v288;
            v315[1] = "\u00e7";
            v315[2] = v313;
            v366 = InternalUtil.invokeMethodHandle();
            v366 = InternalUtil.spreadOf();
            v319 = NewGlobalRef(v366);
            v366 = sub_46EF4360ED20(a1, 33306, v319);
        }
        v53 = new Object[3];
        v53[0] = v51;
        v58 = Long.valueOf();
        v53[1] = v58;
        v59 = Long.valueOf();
        v53[2] = v59;
        v63 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(33307, v366))) == 0) {
            v321 = Object.lookup();
            return false;
            v323 = new Class[3];
            v323[0] = MethodHandles.Lookup.class;
            v323[1] = String.class;
            v323[2] = MethodType.class;
            v329 = MethodType.methodType();
            return false;
            v372 = v321.findStatic();
            return false;
            v334 = new Class[3];
            v334[0] = Object.class;
            v334[1] = Long.TYPE;
            v334[2] = Long.TYPE;
            v343 = MethodType.methodType();
            v345 = new Object[3];
            v345[0] = v321;
            v345[1] = "\u00e7";
            v345[2] = v343;
            v366 = InternalUtil.invokeMethodHandle();
            v366 = InternalUtil.spreadOf();
            v349 = NewGlobalRef(v366);
            v366 = sub_46EF4360ED20(a1, 33307, v349);
        }
        v65 = new Object[3];
        v65[0] = v63;
        v70 = Long.valueOf();
        v65[1] = v70;
        v71 = Long.valueOf();
        v65[2] = v71;
        v75 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(33308, v366))) == 0) {
            v77 = Object.lookup();
            return false;
            v79 = new Class[3];
            v79[0] = MethodHandles.Lookup.class;
            v79[1] = String.class;
            v79[2] = MethodType.class;
            v85 = MethodType.methodType();
            return false;
            v365 = v77.findStatic();
            v93 = new Class[3];
            v93[0] = Object.class;
            v93[1] = Long.TYPE;
            v93[2] = Long.TYPE;
            v102 = MethodType.methodType();
            v104 = new Object[3];
            v104[0] = v77;
            v104[1] = "\u00e7";
            v104[2] = v102;
            v366 = InternalUtil.invokeMethodHandle();
            v366 = InternalUtil.spreadOf();
            v108 = NewGlobalRef(v366);
            v366 = sub_46EF4360ED20(a1, 33308, v108);
        }
        v110 = new Object[3];
        v110[0] = v75;
        v115 = Long.valueOf();
        v110[1] = v115;
        v116 = Long.valueOf();
        v110[2] = v116;
        v120 = InternalUtil.invokeSpread();
        v369 = v120.intValue();
        v368 = CFG.Q(arg0);
        v369 = 1;
        if (v368 != 0) {
            v368 = v368.w(v369);
            if (v368 != 0) {
                v368 = v368.M();
                if (v368 != 0) {
                    v368 = v368.O(arg1);
                    if (v368 != 0) {
                        v368 = v368.d();
                        v367 = self.W(v368);
                        return false;
                    }
                }
            }
        }
        // label LABEL_229:
        return false;
        // goto LABEL_131;
        // goto LABEL_230;
        // goto LABEL_131;
        // goto LABEL_230;
        // label LABEL_231:
        v142 = NativeSupport.raw(a1);
        // label LABEL_132:
        v145 = env;
        if ((NativeSupport.raw(a1, v142, Pl.class)) != 0) {
            // label LABEL_139:
            if (((int)(NativeSupport.raw(33304, v366))) == 0) {
                v163 = Object.lookup();
                return false;
                v165 = new Class[3];
                v165[0] = MethodHandles.Lookup.class;
                v165[1] = String.class;
                v165[2] = MethodType.class;
                v172 = MethodType.methodType();
                return false;
                v163.findStatic();
                return false;
                v177 = new Class[3];
                v177[0] = Object.class;
                v177[1] = Long.TYPE;
                v177[2] = Long.TYPE;
                v186 = MethodType.methodType();
                v188 = new Object[3];
                v188[0] = v163;
                v188[1] = "\u00d9";
                v188[2] = v186;
                v366 = InternalUtil.invokeMethodHandle();
                v366 = InternalUtil.spreadOf();
                v194 = NewGlobalRef(v366);
                v366 = sub_46EF4360ED20(a1, 33304, v194);
            }
            v149 = new Object[3];
            v149[0] = v142;
            v154 = Long.valueOf();
            v149[1] = v154;
            v155 = Long.valueOf();
            v149[2] = v155;
            v159 = InternalUtil.invokeSpread();
            if (v159 == 0) {
                // goto LABEL_229;
            }
            v160 = env;
            // label LABEL_153:
            NativeSupport.raw(a1);
            return false;
        }
        // goto LABEL_152;
        // goto LABEL_151;
        // label LABEL_227:
        v142 = NativeSupport.raw(a1);
        // goto LABEL_132;
        // goto LABEL_123;
        // goto LABEL_135;
    }

    // native EA: 0x46ef3b63c040  ((La/CFG;)Z)
    // lift confidence: low
    public boolean W(CFG arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v26;
            long v27;
            long v33;
            long v34;
            long v38;
            long v40;
            long v41;
            long v47;
            long v48;
            long v50;
            long v52;
            long v54;
            long v56;
            long v59;
            long v61;
            long v68;
            long v76;
            long v82;
            long v85;
            long v87;
            long v93;
            long v95;
            long v96;
            long v97;
            byte v100;
            long v102;
            long v109;
            long v113;
            long v116;
            long v120;
            long v123;
            long v126;
            long v128;
            long v134;
            long v136;
            long v138;
            long v144;
            long v149;
            long v154;
            long v158;
            long v160;
            long v166;
            long v170;
            long v171;
            long v177;
            long v178;
            long v182;
            long v184;
            long v185;
            long v187;
            long v190;
            long v194;
            long v196;
            long v202;
            long v203;
            long v208;
            long v210;
            long v213;
            long v214;
            long v216;
            long v218;
            long v219;
            long v225;
            long v226;
            long v230;
            long v232;
            long v233;
            byte v235;
            long v236;
            long v238;
            long v239;
            long v242;
            long v246;
            long v248;
            long v254;
            long v255;
            long v260;
            long v262;
            long v265;
            long v266;
            long v268;
            long v270;
            long v273;
            long v274;
            long v280;
            long v281;
            long v285;
            long v287;
            long v288;
            long v290;
            long v293;
            long v297;
            long v299;
            long v304;
            long v305;
            long v310;
            long v312;
            long v315;
            long v316;
            long v320;
            long v321;
            long v327;
            long v328;
            long v332;
            long v334;
            long v335;
            long v337;
            long v340;
            long v344;
            long v346;
            long v352;
            long v353;
            long v358;
            long v360;
            long v363;
            long v364;
            long v368;
            long v369;
            long v375;
            long v376;
            long v380;
            long v382;
            long v383;
            long v385;
            long v392;
            long v394;
            long v400;
            long v401;
            long v406;
            long v408;
            long v411;
            long v412;
            long v415;
            long v420;
            long v421;
            long v425;
            long v426;
            long v429;
            long v431;
            long v438;
            long v443;
            long v452;
            long v454;
            long v460;
            long v464;
            long v466;
            long v468;
            long v470;
            long v476;
            long v480;
            long v486;
            long v490;
            long v496;
            long v500;
            long v506;
            long v510;
            long v516;
            long v520;
            long v521;
            long v526;
            long v527;
            long v531;
            long v535;
            long v539;
            long v543;
            long v545;
            long v546;
            long v553;
            long v555;
            long v561;
            long v564;
            long v569;
            long v571;
            long v573;
            long v579;
            long v581;
            long v585;
            long v589;
            long v593;
            long v595;
            long v607;
            long v608;
            long v612;
            long v614;
            long v621;
            long v623;
            long v631;
            long v636;
            long v638;
            long v640;
            long v646;
            long v647;
            long v655;
            long v657;
            long v658;
            long v661;
            long v665;
            long v667;
            long v673;
            long v674;
            long v679;
            long v681;
            long v684;
            long v686;
            long v692;
            long v693;
            long v697;
            long v699;
            long v706;
            long v711;
            long v720;
            long v722;
            long v728;
            long v730;
            long v736;
            long v737;
            long v741;
            long v743;
            long v747;
            long v748;
            long v750;
            long v752;
            long v754;
            long v756;
            long v758;
            long v761;
            long v768;
            long v769;
            long v770;
            long v773;
            long v774;
            long v775;
            long v777;

        v10 = jE.a ^ 0x13D2D806307B;
        if (((int)(NativeSupport.raw(33294, v774))) == 0) {
            v59 = Object.lookup();
            return false;
            v61 = new Class[3];
            v61[0] = MethodHandles.Lookup.class;
            v61[1] = String.class;
            v61[2] = MethodType.class;
            v68 = MethodType.methodType();
            v59.findStatic();
            v76 = new Class[2];
            v82 = GetStaticObjectField(Long.class);
            v76[0] = v82;
            v76[1] = Long.TYPE;
            v85 = MethodType.methodType();
            v87 = new Object[3];
            v87[0] = v59;
            v87[1] = "\u00d9";
            v87[2] = v85;
            v774 = InternalUtil.invokeMethodHandle();
            v774 = InternalUtil.spreadOf();
            v93 = NewGlobalRef(v774);
            v774 = sub_46EF4360ED20(a1, 33294, v93);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v768 = (int)(v22.booleanValue());
        return false;
        if (((int)(NativeSupport.raw(33295, v774))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_81;
            }
            if (lookup == 0) {
                // goto LABEL_81;
            }
            v95 = Object.lookup();
            // goto LABEL_81;
            v26 = env;
            if (Class.class == 0) {
                // goto LABEL_138;
            }
            v102 = NativeSupport.raw(a1, 3, Class.class, 0);
            v26 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_138;
            }
            NativeSupport.raw(a1, v102, 0, MethodHandles.Lookup.class);
            v26 = env;
            if (String.class == 0) {
                // goto LABEL_138;
            }
            NativeSupport.raw(a1, v102, 1, String.class);
            v26 = env;
            if (MethodType.class == 0) {
                // goto LABEL_138;
            }
            NativeSupport.raw(a1, v102, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_81;
            }
            v109 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            if (jE.class == 0) {
                // goto LABEL_81;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_81;
            }
            v113 = env;
            if (self.findStatic == 0) {
                // label LABEL_228:
                v96 = NativeSupport.raw(a1);
                // goto LABEL_139;
            }
            v747 = NativeSupport.raw(a1, aBxes);
            v777 = v95.findStatic();
            // goto LABEL_81;
            v26 = env;
            if (Class.class == 0) {
                // goto LABEL_138;
            }
            v116 = NativeSupport.raw(a1, 2, Class.class, 0, v747, v109);
            if (Long.class == 0) {
                // label LABEL_81:
                v96 = NativeSupport.exceptionOccurred();
                // goto LABEL_139;
            }
            v120 = env;
            if (Long.TYPE == 0) {
                // label LABEL_409:
                v96 = NativeSupport.raw(a1);
                // label LABEL_139:
                v56 = env;
                if (Pl.class == 0) {
                    // goto LABEL_587;
                }
                if ((NativeSupport.raw(a1, v96, Pl.class)) == 0) {
                    if ((v96 instanceof Pl) == 0) {
                        // goto LABEL_718;
                    }
                    // label LABEL_184:
                    // goto LABEL_185;
                }
                // goto LABEL_141;
            }
            v123 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v116[0] = v123;
            v116[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_81;
            }
            v126 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            v26 = env;
            if (Object.class == 0) {
                // label LABEL_138:
                v96 = NativeSupport.raw(a1);
                // goto LABEL_139;
            }
            v128 = NativeSupport.raw(a1, 3, Object.class, 0, v116);
            v128[0] = v95;
            v128[1] = "\u00ed";
            v128[2] = v126;
            if (InternalUtil.class == 0) {
                // goto LABEL_81;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_81;
            }
            v774 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_81;
            }
            v774 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            v134 = NewGlobalRef(v774);
            v774 = sub_46EF4360ED20(a1, 33295, v134);
        }
        v26 = env;
        if (Object.class == 0) {
            // goto LABEL_138;
        }
        v27 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_82;
        }
        if (Long.class == 0) {
            // goto LABEL_82;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_82;
        }
        v33 = Long.valueOf();
        v27[0] = v33;
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        v34 = Long.valueOf();
        v27[1] = v34;
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_82;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_82;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_82;
        }
        v38 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        if (((int)(NativeSupport.raw(33296, v774))) != 0) {
            // goto LABEL_31;
        }
        if (Object.class == 0) {
            // goto LABEL_81;
        }
        if (lookup == 0) {
            // goto LABEL_81;
        }
        v136 = Object.lookup();
        // goto LABEL_81;
        v26 = env;
        if (Class.class == 0) {
            // goto LABEL_138;
        }
        v138 = NativeSupport.raw(a1, 3, Class.class, 0);
        v26 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_138;
        }
        NativeSupport.raw(a1, v138, 0, MethodHandles.Lookup.class);
        v26 = env;
        if (String.class == 0) {
            // goto LABEL_138;
        }
        NativeSupport.raw(a1, v138, 1, String.class);
        v26 = env;
        if (MethodType.class == 0) {
            // goto LABEL_138;
        }
        NativeSupport.raw(a1, v138, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_81;
        }
        v144 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        // goto LABEL_81;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_81;
        }
        v113 = env;
        if (self.findStatic == 0) {
            // goto LABEL_228;
        }
        v748 = NativeSupport.raw(a1, aBxes);
        v136.findStatic();
        // goto LABEL_81;
        v26 = env;
        if (Class.class == 0) {
            // goto LABEL_138;
        }
        v149 = NativeSupport.raw(a1, 3, Class.class, 0, v748, v144);
        v26 = env;
        if (Object.class == 0) {
            // goto LABEL_138;
        }
        NativeSupport.raw(a1, v149, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_81;
        }
        v120 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_409;
        }
        v154 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v149[1] = v154;
        v149[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_81;
        }
        v158 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        v26 = env;
        if (Object.class == 0) {
            // goto LABEL_138;
        }
        v160 = NativeSupport.raw(a1, 3, Object.class, 0, v149);
        v160[0] = v136;
        v160[1] = "\u00e7";
        v160[2] = v158;
        if (InternalUtil.class == 0) {
            // goto LABEL_81;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_81;
        }
        v774 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_81;
        }
        v774 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        v166 = NewGlobalRef(v774);
        v774 = sub_46EF4360ED20(a1, 33296, v166);
        // label LABEL_31:
        v40 = env;
        if (Object.class == 0) {
            v97 = NativeSupport.raw(a1);
            // label LABEL_83:
            v56 = env;
            if (Pl.class == 0) {
                // goto LABEL_587;
            }
            if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                v100 = v97 instanceof Pl;
                // label LABEL_183:
                if (v100 == 0) {
                    // goto LABEL_718;
                }
                // goto LABEL_184;
            }
            // label LABEL_141:
            if (((int)(NativeSupport.raw(33297, v774))) != 0) {
                // goto LABEL_142;
            }
            // label LABEL_158:
            v185 = NativeSupport.exceptionOccurred();
            // label LABEL_181:
            v216 = env;
            if (Pl.class == 0) {
                // goto LABEL_717;
            }
            v100 = NativeSupport.raw(a1, v185, Pl.class);
            // goto LABEL_183;
            v170 = env;
            if (Class.class == 0) {
                // goto LABEL_180;
            }
            v187 = NativeSupport.raw(a1, 3, Class.class, 0);
            v170 = env;
            // label LABEL_180:
            v185 = NativeSupport.raw(a1);
            // goto LABEL_181;
            NativeSupport.raw(a1, v187, 2, v190);
            if (methodType == 0) {
                // goto LABEL_158;
            }
            v194 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_158;
            }
            // goto LABEL_158;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_158;
            }
            v196 = env;
            if (self.findStatic == 0) {
                v185 = NativeSupport.raw(a1);
                // goto LABEL_181;
            }
            v750 = NativeSupport.raw(a1, aBxes);
            v184.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_158;
            }
            if (Pl.class == 0) {
                // goto LABEL_659;
            }
            v202 = env;
            v203 = NativeSupport.raw(a1, 3, Class.class, 0, v750, v194);
            v202 = env;
            NativeSupport.raw(a1, v203, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_179;
            }
            v208 = env;
            if (Long.TYPE == 0) {
                v214 = NativeSupport.raw(a1);
                // goto LABEL_428;
            }
            v210 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v203[1] = v210;
            v203[2] = Long.TYPE;
            // label LABEL_179:
            // label LABEL_428:
            if ((v214 instanceof Pl) == 0) {
                // goto LABEL_694;
            }
            // label LABEL_185:
            if (((int)(NativeSupport.raw(33298, v774))) != 0) {
                // label LABEL_186:
                v218 = env;
                if (Object.class == 0) {
                    v236 = NativeSupport.raw(a1);
                    // label LABEL_237:
                    v216 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_717;
                    }
                    if ((NativeSupport.raw(a1, v236, Pl.class)) == 0) {
                        // goto LABEL_718;
                    }
                    // goto LABEL_239;
                }
                v219 = NativeSupport.raw(a1, 3, Object.class, 0);
                v219[0] = v214;
                if (Long.class == 0) {
                    // goto LABEL_236;
                }
                if (Long.class == 0) {
                    // goto LABEL_236;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_236;
                }
                v225 = Long.valueOf();
                v219[1] = v225;
                v226 = Long.valueOf();
                v219[2] = v226;
                v230 = InternalUtil.invokeSpread();
                if (v230 != 0) {
                    Throw();
                } else {
                    v270 = env;
                    if (NullPointerException.class == 0) {
                        v236 = NativeSupport.raw(a1);
                        // goto LABEL_237;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_236;
                // goto LABEL_202;
                // label LABEL_236:
                v236 = NativeSupport.exceptionOccurred();
                // goto LABEL_237;
                // label LABEL_202:
                v233 = NativeSupport.exceptionOccurred();
                // label LABEL_203:
                v216 = env;
                if (Pl.class == 0) {
                    // goto LABEL_717;
                }
                v235 = NativeSupport.raw(a1, v233, Pl.class);
                // goto LABEL_205;
            }
            if (Object.class == 0) {
                // goto LABEL_202;
            }
            if (lookup == 0) {
                // goto LABEL_202;
            }
            v232 = Object.lookup();
            // goto LABEL_202;
            v238 = env;
            if (Class.class == 0) {
                // goto LABEL_227;
            }
            v239 = NativeSupport.raw(a1, 3, Class.class, 0);
            v238 = env;
            // label LABEL_227:
            v233 = NativeSupport.raw(a1);
            // goto LABEL_203;
            NativeSupport.raw(a1, v239, 2, v242);
            if (methodType == 0) {
                // goto LABEL_202;
            }
            v246 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_202;
            }
            // goto LABEL_202;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_202;
            }
            v248 = env;
            if (self.findStatic == 0) {
                v233 = NativeSupport.raw(a1);
                // goto LABEL_203;
            }
            v752 = NativeSupport.raw(a1, aBxes);
            v232.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_202;
            }
            if (Pl.class == 0) {
                // goto LABEL_659;
            }
            v254 = env;
            v255 = NativeSupport.raw(a1, 3, Class.class, 0, v752, v246);
            v254 = env;
            NativeSupport.raw(a1, v255, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_226;
            }
            v260 = env;
            if (Long.TYPE == 0) {
                v266 = NativeSupport.raw(a1);
                // goto LABEL_438;
            }
            v262 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v255[1] = v262;
            v255[2] = Long.TYPE;
            // label LABEL_226:
            // label LABEL_438:
            if ((v266 instanceof Pl) == 0) {
                // goto LABEL_694;
            }
            // label LABEL_240:
            if (((int)(NativeSupport.raw(33299, v774))) != 0) {
                // goto LABEL_241;
            }
            // label LABEL_257:
            v288 = NativeSupport.exceptionOccurred();
            // label LABEL_278:
            v216 = env;
            if (Pl.class == 0) {
                // goto LABEL_717;
            }
            if ((NativeSupport.raw(a1, v288, Pl.class)) == 0) {
                // goto LABEL_718;
            }
            // goto LABEL_281;
            v273 = env;
            if (Class.class == 0) {
                // goto LABEL_277;
            }
            v290 = NativeSupport.raw(a1, 3, Class.class, 0);
            v273 = env;
            // label LABEL_277:
            v288 = NativeSupport.raw(a1);
            // goto LABEL_278;
            NativeSupport.raw(a1, v290, 2, v293);
            if (methodType == 0) {
                // goto LABEL_257;
            }
            v297 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_257;
            }
            // goto LABEL_257;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_257;
            }
            v299 = env;
            if (self.findStatic == 0) {
                v288 = NativeSupport.raw(a1);
                // goto LABEL_278;
            }
            v754 = NativeSupport.raw(a1, aBxes);
            v287.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_257;
            }
            if (Pl.class == 0) {
                // goto LABEL_659;
            }
            v304 = env;
            v305 = NativeSupport.raw(a1, 3, Class.class, 0, v754, v297);
            v304 = env;
            NativeSupport.raw(a1, v305, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_276;
            }
            v310 = env;
            if (Long.TYPE == 0) {
                v316 = NativeSupport.raw(a1);
                // goto LABEL_450;
            }
            v312 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v305[1] = v312;
            v305[2] = Long.TYPE;
            // label LABEL_276:
            // label LABEL_450:
            if ((v316 instanceof Pl) == 0) {
                // goto LABEL_694;
            }
            // label LABEL_281:
            if (((int)(NativeSupport.raw(33300, v774))) != 0) {
                // goto LABEL_282;
            }
            // label LABEL_298:
            v335 = NativeSupport.exceptionOccurred();
            // label LABEL_319:
            v216 = env;
            if (Pl.class == 0) {
                // goto LABEL_717;
            }
            if ((NativeSupport.raw(a1, v335, Pl.class)) == 0) {
                // goto LABEL_718;
            }
            // goto LABEL_321;
            v320 = env;
            if (Class.class == 0) {
                // goto LABEL_318;
            }
            v337 = NativeSupport.raw(a1, 3, Class.class, 0);
            v320 = env;
            // label LABEL_318:
            v335 = NativeSupport.raw(a1);
            // goto LABEL_319;
            NativeSupport.raw(a1, v337, 2, v340);
            if (methodType == 0) {
                // goto LABEL_298;
            }
            v344 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_298;
            }
            // goto LABEL_298;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_298;
            }
            v346 = env;
            if (self.findStatic == 0) {
                v335 = NativeSupport.raw(a1);
                // goto LABEL_319;
            }
            v756 = NativeSupport.raw(a1, aBxes);
            v334.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_298;
            }
            v352 = env;
            v353 = NativeSupport.raw(a1, 3, Class.class, 0, v756, v344);
            v352 = env;
            NativeSupport.raw(a1, v353, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_317;
            }
            v358 = env;
            if (Long.TYPE == 0) {
                v364 = NativeSupport.raw(a1);
                // goto LABEL_461;
            }
            v360 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v353[1] = v360;
            v353[2] = Long.TYPE;
            // label LABEL_317:
            // label LABEL_461:
            if ((v364 instanceof Pl) == 0) {
                // goto LABEL_694;
            }
            // label LABEL_322:
            if (((int)(NativeSupport.raw(33364, v774))) != 0) {
                // goto LABEL_323;
            }
            if (Object.class == 0) {
                // goto LABEL_339;
            }
            if (lookup == 0) {
                // goto LABEL_339;
            }
            v382 = Object.lookup();
            // goto LABEL_339;
            v368 = env;
            if (Class.class == 0) {
                // goto LABEL_359;
            }
            v385 = NativeSupport.raw(a1, 3, Class.class, 0);
            v368 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_359;
            }
            NativeSupport.raw(a1, v385, 0, MethodHandles.Lookup.class);
            v368 = env;
            if (String.class == 0) {
                // goto LABEL_359;
            }
            NativeSupport.raw(a1, v385, 1, String.class);
            v368 = env;
            if (MethodType.class == 0) {
                // goto LABEL_359;
            }
            NativeSupport.raw(a1, v385, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_339;
            }
            v392 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_339;
            }
            // goto LABEL_339;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_339;
            }
            v394 = env;
            if (self.findStatic == 0) {
                v383 = NativeSupport.raw(a1);
                // goto LABEL_360;
            }
            v758 = NativeSupport.raw(a1, aBxes);
            v382.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_339;
            }
            v400 = env;
            v401 = NativeSupport.raw(a1, 3, Class.class, 0, v758, v392);
            v400 = env;
            NativeSupport.raw(a1, v401, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_358:
                v412 = NativeSupport.exceptionOccurred();
                // goto LABEL_472;
            }
            v406 = env;
            if (Long.TYPE == 0) {
                v412 = NativeSupport.raw(a1);
                // goto LABEL_472;
            }
            v408 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v401[1] = v408;
            v401[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_358;
            }
            v411 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_358;
            }
            v400 = env;
            v510 = NativeSupport.raw(a1, 3, Object.class, 0, v401);
            v510[0] = v382;
            v510[1] = "\u00d9";
            v510[2] = v411;
            v774 = InternalUtil.invokeMethodHandle();
            v774 = InternalUtil.spreadOf();
            v516 = NewGlobalRef(v774);
            v774 = sub_46EF4360ED20(a1, 33364, v516);
            // label LABEL_323:
            v368 = env;
            v369 = NativeSupport.raw(a1, 3, Object.class, 0);
            v369[0] = v364;
            if (Long.class == 0) {
                // goto LABEL_339;
            }
            if (Long.class == 0) {
                // goto LABEL_339;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_339;
            }
            v375 = Long.valueOf();
            v369[1] = v375;
            if (NativeSupport.hasException()) {
                // goto LABEL_339;
            }
            v376 = Long.valueOf();
            v369[2] = v376;
            if (NativeSupport.hasException()) {
                // goto LABEL_339;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_339;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_339;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_339;
            }
            v380 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_339;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_339;
            }
            if (v380 != 0) {
                Throw();
                // label LABEL_339:
                v383 = NativeSupport.exceptionOccurred();
                // goto LABEL_360;
            }
            v468 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_339;
            v383 = NativeSupport.raw(a1);
            // label LABEL_360:
            v216 = env;
            if ((NativeSupport.raw(a1, v383, Pl.class)) != 0) {
                // label LABEL_362:
                // label LABEL_363:
                if (((int)(NativeSupport.raw(33365, v774))) != 0) {
                    // label LABEL_364:
                    v415 = new Object[3];
                    v415[0] = v383;
                    v420 = Long.valueOf();
                    v415[1] = v420;
                    v421 = Long.valueOf();
                    v415[2] = v421;
                    v425 = InternalUtil.invokeSpread();
                    if (v425 != 0) {
                        v426 = env;
                        // label LABEL_719:
                        NativeSupport.raw(a1);
                        return false;
                    }
                    // label LABEL_578:
                    return false;
                }
                v429 = Object.lookup();
                return false;
                v431 = new Class[3];
                v431[0] = MethodHandles.Lookup.class;
                v431[1] = String.class;
                v431[2] = MethodType.class;
                v438 = MethodType.methodType();
                return false;
                v429.findStatic();
                return false;
                v443 = new Class[3];
                v443[0] = Object.class;
                v443[1] = Long.TYPE;
                v443[2] = Long.TYPE;
                v452 = MethodType.methodType();
                v454 = new Object[3];
                v454[0] = v429;
                v454[1] = "\u00d9";
                v454[2] = v452;
                v774 = InternalUtil.invokeMethodHandle();
                v774 = InternalUtil.spreadOf();
                v460 = NewGlobalRef(v774);
                // label LABEL_403:
                v774 = sub_46EF4360ED20(a1, 33365, v460);
                // goto LABEL_364;
            }
            // label LABEL_718:
            v426 = env;
            // goto LABEL_719;
            // label LABEL_717:
            NativeSupport.raw(a1);
            // goto LABEL_718;
            // label LABEL_359:
            v383 = NativeSupport.raw(a1);
            // goto LABEL_360;
            // goto LABEL_358;
            v412 = NativeSupport.raw(a1);
            // label LABEL_472:
            if ((v412 instanceof Pl) != 0) {
                // goto LABEL_363;
            }
            // label LABEL_694:
            v426 = env;
            // goto LABEL_719;
            // goto LABEL_659;
            v352 = env;
            v500 = NativeSupport.raw(a1, 3, Object.class, 0, v353);
            v500[0] = v334;
            v500[1] = "\u00d9";
            v500[2] = v363;
            v774 = InternalUtil.invokeMethodHandle();
            v774 = InternalUtil.spreadOf();
            v506 = NewGlobalRef(v774);
            v774 = sub_46EF4360ED20(a1, 33300, v506);
            // label LABEL_282:
            v320 = env;
            v321 = NativeSupport.raw(a1, 3, Object.class, 0);
            v321[0] = v412;
            v327 = Long.valueOf();
            v321[1] = v327;
            v328 = Long.valueOf();
            v321[2] = v328;
            v332 = InternalUtil.invokeSpread();
            if (v332 != 0) {
                Throw();
            } else {
                v466 = env;
                if (NullPointerException.class == 0) {
                    v335 = NativeSupport.raw(a1);
                    // goto LABEL_319;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_298;
            // goto LABEL_318;
            // goto LABEL_317;
            v364 = NativeSupport.raw(a1);
            // goto LABEL_461;
            // label LABEL_659:
            NativeSupport.exceptionOccurred();
            // goto LABEL_588;
            v304 = env;
            v490 = NativeSupport.raw(a1, 3, Object.class, 0, v305);
            v490[0] = v287;
            v490[1] = "\u00d9";
            v490[2] = v315;
            v774 = InternalUtil.invokeMethodHandle();
            v774 = InternalUtil.spreadOf();
            v496 = NewGlobalRef(v774);
            v774 = sub_46EF4360ED20(a1, 33299, v496);
            // label LABEL_241:
            v273 = env;
            v274 = NativeSupport.raw(a1, 3, Object.class, 0);
            v274[0] = v332;
            v280 = Long.valueOf();
            v274[1] = v280;
            v281 = Long.valueOf();
            v274[2] = v281;
            v285 = InternalUtil.invokeSpread();
            if (v285 != 0) {
                Throw();
            } else {
                v464 = env;
                if (NullPointerException.class == 0) {
                    v288 = NativeSupport.raw(a1);
                    // goto LABEL_278;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_257;
            // goto LABEL_277;
            // goto LABEL_276;
            v316 = NativeSupport.raw(a1);
            // goto LABEL_450;
            v254 = env;
            v480 = NativeSupport.raw(a1, 3, Object.class, 0, v255);
            v480[0] = v232;
            v480[1] = "\u00d9";
            v480[2] = v265;
            v774 = InternalUtil.invokeMethodHandle();
            v774 = InternalUtil.spreadOf();
            v486 = NewGlobalRef(v774);
            v774 = sub_46EF4360ED20(a1, 33298, v486);
            // goto LABEL_186;
            // goto LABEL_226;
            v266 = NativeSupport.raw(a1);
            // goto LABEL_438;
            v202 = env;
            v470 = NativeSupport.raw(a1, 3, Object.class, 0, v203);
            v470[0] = v184;
            v470[1] = "\u00d9";
            v470[2] = v213;
            v774 = InternalUtil.invokeMethodHandle();
            v774 = InternalUtil.spreadOf();
            v476 = NewGlobalRef(v774);
            v774 = sub_46EF4360ED20(a1, 33297, v476);
            // label LABEL_142:
            v170 = env;
            v171 = NativeSupport.raw(a1, 3, Object.class, 0);
            v171[0] = v285;
            v177 = Long.valueOf();
            v171[1] = v177;
            v178 = Long.valueOf();
            v171[2] = v178;
            v182 = InternalUtil.invokeSpread();
            if (v182 != 0) {
                Throw();
            } else {
                v268 = env;
                if (NullPointerException.class == 0) {
                    v185 = NativeSupport.raw(a1);
                    // goto LABEL_181;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_158;
            // goto LABEL_180;
            // goto LABEL_179;
            v214 = NativeSupport.raw(a1);
            // goto LABEL_428;
        }
        v41 = NativeSupport.raw(a1, 3, Object.class, 0, v27);
        v41[0] = v182;
        if (Long.class == 0) {
            // goto LABEL_82;
        }
        if (Long.class == 0) {
            // goto LABEL_82;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_82;
        }
        v47 = Long.valueOf();
        v41[1] = v47;
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        v48 = Long.valueOf();
        v41[2] = v48;
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        // label LABEL_82:
        v97 = NativeSupport.exceptionOccurred();
        // goto LABEL_83;
        v52 = v50.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        if (v52 == 0) {
            return false;
        }
        if (CFG.class == 0) {
            // goto LABEL_477;
        }
        if (self.ie == 0) {
            // goto LABEL_477;
        }
        if (arg0 == 0) {
            v520 = env;
            if (NullPointerException.class == 0) {
                v521 = NativeSupport.raw(a1);
                // label LABEL_478:
                v56 = env;
                if ((NativeSupport.raw(a1, v521, Pl.class)) == 0) {
                    v235 = v521 instanceof Pl;
                    // label LABEL_205:
                    if (v235 == 0) {
                        // goto LABEL_718;
                    }
                    // label LABEL_239:
                    // goto LABEL_240;
                }
                // goto LABEL_184;
                // goto LABEL_587;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_477:
            v521 = NativeSupport.exceptionOccurred();
            // goto LABEL_478;
        }
        v768 = v521.ie();
        if (NativeSupport.hasException()) {
            v54 = NativeSupport.exceptionOccurred();
            v56 = env;
            if ((NativeSupport.raw(a1, v54, Pl.class)) == 0) {
                if ((v54 instanceof Pl) == 0) {
                    // goto LABEL_718;
                }
                // goto LABEL_239;
            }
            // goto LABEL_184;
            // label LABEL_587:
            NativeSupport.raw(a1);
            // label LABEL_588:
            // goto LABEL_718;
        }
        if ((v768 != 0) || (((int)v768) < 0)) {
            return false;
        }
        v769 = 0;
        if (CFG.class == 0) {
            // goto LABEL_582;
        }
        if (self.ie == 0) {
            // goto LABEL_582;
        }
        if (arg0 == 0) {
            v607 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_582;
            // goto LABEL_617;
        }
        v768 = arg0.ie();
        if (NativeSupport.hasException()) {
            // goto LABEL_582;
        }
        v769 = 31255;
        v770 = Pl.class ^ 0x3ECCC9ECA54DF3CE;
        if (((int)(NativeSupport.raw(33301, v774))) != 0) {
            // goto LABEL_490;
        }
        if (Object.class == 0) {
            // goto LABEL_582;
        }
        if (lookup == 0) {
            // goto LABEL_582;
        }
        v612 = Object.lookup();
        // goto LABEL_582;
        v526 = env;
        if (Class.class == 0) {
            // goto LABEL_618;
        }
        v614 = NativeSupport.raw(a1, 3, Class.class, 0);
        v526 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_618;
        }
        NativeSupport.raw(a1, v614, 0, MethodHandles.Lookup.class);
        v526 = env;
        if (String.class == 0) {
            // goto LABEL_618;
        }
        NativeSupport.raw(a1, v614, 1, String.class);
        v526 = env;
        if (MethodType.class == 0) {
            // goto LABEL_618;
        }
        NativeSupport.raw(a1, v614, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_582;
        }
        v621 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_582;
        }
        // goto LABEL_582;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_582;
        }
        v623 = env;
        if (self.findStatic == 0) {
            v608 = NativeSupport.raw(a1);
            // label LABEL_583:
            v56 = env;
            if ((NativeSupport.raw(a1, v608, Pl.class)) == 0) {
                if ((v608 instanceof Pl) == 0) {
                    // goto LABEL_718;
                }
                // goto LABEL_362;
            }
            // label LABEL_321:
            // goto LABEL_322;
            // goto LABEL_587;
        }
        NativeSupport.raw(a1, "a");
        v777 = v612.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_582;
        }
        if (Integer.class == 0) {
            // goto LABEL_582;
        }
        v607 = env;
        if (Integer.TYPE == 0) {
            // label LABEL_617:
            v608 = NativeSupport.raw(a1);
            // goto LABEL_583;
        }
        NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v526 = env;
        if (Class.class == 0) {
            // goto LABEL_618;
        }
        v631 = NativeSupport.raw(a1, 2, Class.class, 0);
        v631[0] = Integer.TYPE;
        if (Long.class == 0) {
            // label LABEL_582:
            v608 = NativeSupport.exceptionOccurred();
            // goto LABEL_583;
        }
        v607 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_617;
        }
        v636 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v631[1] = v636;
        if (MethodType.class == 0) {
            // goto LABEL_582;
        }
        v638 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_582;
        }
        v526 = env;
        if (Object.class == 0) {
            // goto LABEL_618;
        }
        v640 = NativeSupport.raw(a1, 3, Object.class, 0, v631, v621);
        v640[0] = v612;
        v640[1] = "k";
        v640[2] = v638;
        if (InternalUtil.class == 0) {
            // goto LABEL_582;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_582;
        }
        v774 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_582;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_582;
        }
        v774 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_582;
        }
        v646 = NewGlobalRef(v774);
        v774 = sub_46EF4360ED20(a1, 33301, v646);
        // label LABEL_490:
        v526 = env;
        if (Object.class == 0) {
            // label LABEL_618:
            v608 = NativeSupport.raw(a1);
            // goto LABEL_583;
        }
        v527 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_582;
        }
        if (Integer.class == 0) {
            // goto LABEL_582;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_582;
        }
        v531 = Integer.valueOf();
        v527[0] = v531;
        if (NativeSupport.hasException()) {
            // goto LABEL_582;
        }
        if (Long.class == 0) {
            // goto LABEL_582;
        }
        if (Long.class == 0) {
            // goto LABEL_582;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_582;
        }
        v535 = Long.valueOf();
        v527[1] = v535;
        if (NativeSupport.hasException()) {
            // goto LABEL_582;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_582;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_582;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_582;
        }
        v539 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_582;
        }
        if (Integer.class == 0) {
            // goto LABEL_582;
        }
        if (self.intValue == 0) {
            // goto LABEL_582;
        }
        v769 = v539.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_582;
        }
        if (((int)v608) > ((int)v769)) {
            return false;
        }
        if (arg0 == 0) {
            // goto LABEL_578;
        }
        v768 = arg0.eF();
        v769 = 14159;
        v770 = Pl.class ^ 0x2AD49A3FD3BC3E97;
        if (((int)(NativeSupport.raw(33366, v774))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_625;
            }
            if (lookup == 0) {
                // goto LABEL_625;
            }
            v543 = Object.lookup();
            // goto LABEL_625;
            v545 = env;
            if (Class.class == 0) {
                // goto LABEL_619;
            }
            v546 = NativeSupport.raw(a1, 3, Class.class, 0);
            v545 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_619;
            }
            NativeSupport.raw(a1, v546, 0, MethodHandles.Lookup.class);
            v545 = env;
            if (String.class == 0) {
                // goto LABEL_619;
            }
            NativeSupport.raw(a1, v546, 1, String.class);
            v545 = env;
            if (MethodType.class == 0) {
                // goto LABEL_619;
            }
            NativeSupport.raw(a1, v546, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_625;
            }
            v553 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_625;
            }
            // goto LABEL_625;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_625;
            }
            v555 = env;
            if (self.findStatic == 0) {
                v647 = NativeSupport.raw(a1);
                // goto LABEL_628;
            }
            NativeSupport.raw(a1, "a");
            v775 = v543.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_625;
            }
            if (Integer.class == 0) {
                // goto LABEL_625;
            }
            v561 = env;
            if (Integer.TYPE == 0) {
                // label LABEL_627:
                v647 = NativeSupport.raw(a1);
                // label LABEL_628:
                v216 = env;
                if (Pl.class == 0) {
                    // goto LABEL_717;
                }
                if ((NativeSupport.raw(a1, v647, Pl.class)) == 0) {
                    // goto LABEL_718;
                }
                if (((int)(NativeSupport.raw(33367, v774))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_712;
                    }
                    if (lookup == 0) {
                        // goto LABEL_712;
                    }
                    v655 = Object.lookup();
                    // goto LABEL_712;
                    v657 = env;
                    if (Class.class == 0) {
                        // goto LABEL_709;
                    }
                    v658 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v657 = env;
                    // label LABEL_709:
                    v693 = NativeSupport.raw(a1);
                    // goto LABEL_714;
                    NativeSupport.raw(a1, v658, 2, v661);
                    if (methodType == 0) {
                        // goto LABEL_712;
                    }
                    v665 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_712;
                    }
                    // goto LABEL_712;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_712;
                    }
                    v667 = env;
                    if (self.findStatic == 0) {
                        v693 = NativeSupport.raw(a1);
                        // label LABEL_714:
                        v216 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_717;
                        }
                        if ((NativeSupport.raw(a1, v693, Pl.class)) == 0) {
                            // goto LABEL_718;
                        }
                        // goto LABEL_665;
                    }
                    v761 = NativeSupport.raw(a1, aBxes);
                    v655.findStatic();
                    if (NativeSupport.hasException()) {
                        // label LABEL_712:
                        v693 = NativeSupport.exceptionOccurred();
                        // goto LABEL_714;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_659;
                    }
                    v673 = env;
                    if (Class.class == 0) {
                        // goto LABEL_660;
                    }
                    v674 = NativeSupport.raw(a1, 3, Class.class, 0, v761, v665);
                    v673 = env;
                    if (Object.class == 0) {
                        // goto LABEL_660;
                    }
                    NativeSupport.raw(a1, v674, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_658;
                    }
                    v679 = env;
                    if (Long.TYPE == 0) {
                        v692 = NativeSupport.raw(a1);
                        // goto LABEL_663;
                    }
                    v681 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v674[1] = v681;
                    v674[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_658;
                    }
                    v684 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_658;
                    }
                    v673 = env;
                    if (Object.class == 0) {
                        // label LABEL_660:
                        v692 = NativeSupport.raw(a1);
                        // goto LABEL_663;
                    }
                    v686 = NativeSupport.raw(a1, 3, Object.class, 0, v674);
                    v686[0] = v655;
                    v686[1] = "\u00d9";
                    v686[2] = v684;
                    // label LABEL_658:
                    v692 = NativeSupport.exceptionOccurred();
                    // label LABEL_663:
                    if ((v692 instanceof Pl) == 0) {
                        // goto LABEL_694;
                    }
                    // label LABEL_665:
                    if (((int)(NativeSupport.raw(33368, v774))) != 0) {
                        // goto LABEL_364;
                    }
                    v697 = Object.lookup();
                    return false;
                    v699 = new Class[3];
                    v699[0] = MethodHandles.Lookup.class;
                    v699[1] = String.class;
                    v699[2] = MethodType.class;
                    v706 = MethodType.methodType();
                    return false;
                    v697.findStatic();
                    return false;
                    v711 = new Class[3];
                    v711[0] = Object.class;
                    v711[1] = Long.TYPE;
                    v711[2] = Long.TYPE;
                    v720 = MethodType.methodType();
                    v722 = new Object[3];
                    v722[0] = v697;
                    v722[1] = "\u00d9";
                    v722[2] = v720;
                    v774 = InternalUtil.invokeMethodHandle();
                    v774 = InternalUtil.spreadOf();
                    v460 = NewGlobalRef(v774);
                    // goto LABEL_403;
                    v728 = NewGlobalRef(v774);
                    v774 = sub_46EF4360ED20(a1, 33367, v728);
                }
                v657 = env;
                v730 = NativeSupport.raw(a1, 3, Object.class, 0);
                v730[0] = v692;
                v736 = Long.valueOf();
                v730[1] = v736;
                v737 = Long.valueOf();
                v730[2] = v737;
                v741 = InternalUtil.invokeSpread();
                if (v741 != 0) {
                    Throw();
                } else {
                    v743 = env;
                    if (NullPointerException.class == 0) {
                        v693 = NativeSupport.raw(a1);
                        // goto LABEL_714;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_712;
                // goto LABEL_709;
            }
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v545 = env;
            if (Class.class == 0) {
                // goto LABEL_619;
            }
            v564 = NativeSupport.raw(a1, 2, Class.class, 0);
            v564[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_625;
            }
            v561 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_627;
            }
            v569 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v564[1] = v569;
            if (MethodType.class == 0) {
                // goto LABEL_625;
            }
            v571 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_625;
            }
            v545 = env;
            if (Object.class == 0) {
                // goto LABEL_619;
            }
            v573 = NativeSupport.raw(a1, 3, Object.class, 0, v564, v553);
            v573[0] = v543;
            v573[1] = "k";
            v573[2] = v571;
            if (InternalUtil.class == 0) {
                // goto LABEL_625;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_625;
            }
            v774 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_625;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_625;
            }
            v774 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_625;
            }
            v579 = NewGlobalRef(v774);
            v774 = sub_46EF4360ED20(a1, 33366, v579);
        }
        v545 = env;
        if (Object.class == 0) {
            // goto LABEL_619;
        }
        v581 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_625;
        }
        if (Integer.class == 0) {
            // goto LABEL_625;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_625;
        }
        v585 = Integer.valueOf();
        v581[0] = v585;
        if (NativeSupport.hasException()) {
            // goto LABEL_625;
        }
        if (Long.class == 0) {
            // goto LABEL_625;
        }
        if (Long.class == 0) {
            // goto LABEL_625;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_625;
        }
        v589 = Long.valueOf();
        v581[1] = v589;
        if (NativeSupport.hasException()) {
            // goto LABEL_625;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_625;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_625;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_625;
        }
        v593 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_625;
        }
        if (Integer.class == 0) {
            // goto LABEL_625;
        }
        if (self.intValue == 0) {
            // goto LABEL_625;
        }
        v769 = v593.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_625;
        }
        v770 = 1;
        v595 = new int[1];
        if (v595 == 0) {
            // goto LABEL_625;
        }
        if (CFG.class == 0) {
            // goto LABEL_625;
        }
        if (self.ie == 0) {
            // goto LABEL_625;
        }
        if (arg0 == 0) {
            // goto LABEL_623;
        }
        v773 = arg0.ie();
        if (NativeSupport.hasException()) {
            // label LABEL_625:
            v647 = NativeSupport.exceptionOccurred();
            // goto LABEL_628;
        }
        if ((0 >= v595.length) || (0 < 0)) {
            // label LABEL_623:
            v561 = env;
            NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
            // goto LABEL_625;
            // goto LABEL_627;
        }
        NativeSupport.setIntArrayRegion(v595, 0, 1, v773);
        if (CP1.class == 0) {
            // goto LABEL_625;
        }
        if (CP1.class == 0) {
            // goto LABEL_625;
        }
        v545 = env;
        if (CP1.y == 0) {
            // label LABEL_619:
            v647 = NativeSupport.raw(a1);
            // goto LABEL_628;
        }
        v768 = NativeSupport.raw(a1, CP1.class, CP1.y, v741);
        if (NativeSupport.hasException()) {
            // goto LABEL_625;
        }
        if (v768 != 0) {
            if (self.d != 0) {
                v768 = self.d.j(arg0);
                return false;
            }
            // goto LABEL_578;
        }
    }

    // native EA: 0x46ef3b648720  (()I)
    // lift confidence: high
    public int d() {
        if (self.d != 0) {
            self.d.p();
        }
            return self.d.p();
    }

    // native EA: 0x46ef3b6488e0  (()I)
    // lift confidence: high
    public int j() {
        if (self.d != 0) {
            self.d.h();
        }
            return self.d.h();
    }

    // native EA: 0x46ef3b648aa0  (()I)
    // lift confidence: medium
    public int r() {
            long v11;
            long v16;
            long v17;
            long v21;
            long v25;
            long v27;
            long v34;
            long v42;
            long v45;
            long v54;
            long v56;
            long v62;
            long v66;

        if (((int)(NativeSupport.raw(33309, v66))) == 0) {
            v25 = Object.lookup();
            return 0;
            v27 = new Class[3];
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = MethodType.class;
            v34 = MethodType.methodType();
            return 0;
            v25.findStatic();
            v42 = new Class[3];
            v45 = env;
            NativeSupport.raw(a1, v42, 0, Object.class);
            v42[1] = Long.TYPE;
            v42[2] = Long.TYPE;
            v54 = MethodType.methodType();
            v56 = new Object[3];
            v56[0] = v25;
            v56[1] = "\u00e7";
            v56[2] = v54;
            v66 = InternalUtil.invokeMethodHandle();
            v66 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v66);
            v66 = sub_46EF4360ED20(a1, 33309, v62);
        }
        v11 = new Object[3];
        v11[0] = self.d;
        v16 = Long.valueOf();
        v11[1] = v16;
        v17 = Long.valueOf();
        v11[2] = v17;
        v21 = InternalUtil.invokeSpread();
        v21.intValue();
    }

    // native EA: 0x46ef3b649560  ((La/mZ;)V)
    // lift confidence: high
    public void W(mZ arg0) {
        if (self.d != 0) {
            self.d.X(arg0);
        }
    }

    // native EA: 0x46ef3b649720  ((La/mZ;)V)
    // lift confidence: high
    public void u(mZ arg0) {
        if (self.d != 0) {
            self.d.G(arg0);
        }
    }

    // native EA: 0x46ef3b6498e0  ((Ljava/lang/Object;)Z)
    // lift confidence: high
    public boolean Q(Object arg0) {
            long v12;

        if (self.d != 0) {
            v12 = self.d.v(arg0);
        }
            return (v12 = self.d.v(arg0) != 0);
    }

    // native EA: 0x46ef3b649ac0  ((Ljava/lang/Object;)Z)
    // lift confidence: high
    public boolean N(Object arg0) {
            long v12;

        if (self.d != 0) {
            v12 = self.d.H(arg0);
        }
            return (v12 = self.d.H(arg0) != 0);
    }

    // native EA: 0x46ef3b649ca0  (()Z)
    // lift confidence: high
    public boolean D() {
        if (self.d != 0) {
            self.d.T();
        }
            return (self.d.T() != 0);
    }

    // native EA: 0x46ef3b649e60  (()Z)
    // lift confidence: high
    public boolean d() {
        if (self.d != 0) {
            self.d.g();
        }
            return (self.d.g() != 0);
    }

    // native EA: 0x46ef3b64a020  ((Ljava/lang/Object;)Z)
    // lift confidence: high
    public boolean q(Object arg0) {
            long v12;

        if (self.d != 0) {
            v12 = self.d.Y(arg0);
        }
            return (v12 = self.d.Y(arg0) != 0);
    }

    // native EA: 0x46ef3b64a200  ((Ljava/lang/Object;J)Z)
    // lift confidence: high
    public boolean f(Object arg0, long arg1) {
            long v14;

        if (self.d != 0) {
            v14 = self.d.E(arg0, arg1);
        }
            return (v14 = self.d.E(arg0, arg1) != 0);
    }

    // native EA: 0x46ef3b64a3f0  ((Ljava/lang/Object;)Z)
    // lift confidence: high
    public boolean C(Object arg0) {
            long v12;

        if (self.d != 0) {
            v12 = self.d.e(arg0);
        }
            return (v12 = self.d.e(arg0) != 0);
    }

    // native EA: 0x46ef3b64a5d0  (()V)
    // lift confidence: low
    public void x() {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v25;
            long v26;
            long v32;
            long v33;
            long v37;
            long v39;
            long v40;
            long v46;
            long v47;
            long v51;
            long v53;
            long v54;
            long v60;
            long v61;
            long v65;
            long v67;
            long v72;
            long v73;
            long v77;
            long v79;
            long v84;
            long v85;
            long v89;
            long v91;
            long v93;
            long v100;
            long v108;
            long v117;
            long v119;
            long v123;
            long v125;
            long v130;
            long v131;
            long v135;
            long v141;
            long v143;
            long v150;
            long v158;
            long v164;
            long v167;
            long v169;
            long v175;
            long v178;
            long v179;
            long v180;
            long v182;
            long v185;
            long v187;
            long v188;
            long v194;
            long v195;
            long v196;
            long v198;
            long v199;
            byte v201;
            long v203;
            long v204;
            long v211;
            long v215;
            long v218;
            long v222;
            long v225;
            long v228;
            long v230;
            long v236;
            long v239;
            long v244;
            long v245;
            long v249;
            long v250;
            long v254;
            long v256;
            long v263;
            long v268;
            long v277;
            long v279;
            long v285;
            long v287;
            long v288;
            long v291;
            long v295;
            long v297;
            long v302;
            long v303;
            long v308;
            long v310;
            long v313;
            long v314;
            long v318;
            long v320;
            long v321;
            long v323;
            long v326;
            long v328;
            long v335;
            long v340;
            long v343;
            long v352;
            long v354;
            long v360;
            long v361;
            long v363;
            long v365;
            long v368;
            long v369;
            long v376;
            long v378;
            long v382;
            long v383;
            long v387;
            long v388;
            long v392;
            long v394;
            long v400;
            long v402;
            long v408;
            long v412;
            long v414;
            long v421;
            long v427;
            long v436;
            long v438;
            long v442;
            long v444;
            long v445;
            long v447;
            long v454;
            long v456;
            long v460;
            long v464;
            long v466;
            long v469;
            long v471;
            long v477;
            long v484;
            long v486;
            long v490;
            long v493;
            long v497;
            long v498;
            long v501;

        v7 = jE.a ^ 0x38ED0379E1CB;
        if (((int)(NativeSupport.raw(33310, v497))) == 0) {
            v141 = Object.lookup();
            return;
            v143 = new Class[3];
            v143[0] = MethodHandles.Lookup.class;
            v143[1] = String.class;
            v143[2] = MethodType.class;
            v150 = MethodType.methodType();
            v141.findStatic();
            v158 = new Class[2];
            v164 = GetStaticObjectField(Long.class);
            v158[0] = v164;
            v158[1] = Long.TYPE;
            v167 = MethodType.methodType();
            v169 = new Object[3];
            v169[0] = v141;
            v169[1] = "\u00d9";
            v169[2] = v167;
            v497 = InternalUtil.invokeMethodHandle();
            v497 = InternalUtil.spreadOf();
            v175 = NewGlobalRef(v497);
            v497 = sub_46EF4360ED20(a1, 33310, v175);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        v498 = (int)(v19.booleanValue());
        if (self.d == 0) {
            // goto LABEL_226;
        }
        self.d.W();
        if (((int)(NativeSupport.raw(33311, v497))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_159;
            }
            if (lookup == 0) {
                // goto LABEL_159;
            }
            v178 = Object.lookup();
            // goto LABEL_159;
            v203 = env;
            if (Class.class == 0) {
                // goto LABEL_259;
            }
            v204 = NativeSupport.raw(a1, 3, Class.class, 0);
            v203 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_259;
            }
            NativeSupport.raw(a1, v204, 0, MethodHandles.Lookup.class);
            v203 = env;
            if (String.class == 0) {
                // goto LABEL_259;
            }
            NativeSupport.raw(a1, v204, 1, String.class);
            v203 = env;
            if (MethodType.class == 0) {
                // goto LABEL_259;
            }
            NativeSupport.raw(a1, v204, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_159;
            }
            v211 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_159;
            }
            if (jE.class == 0) {
                // goto LABEL_159;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_159;
            }
            v215 = env;
            if (self.findStatic == 0) {
                v179 = NativeSupport.raw(a1);
                // goto LABEL_160;
            }
            v484 = NativeSupport.raw(a1, aBxes);
            v501 = v178.findStatic();
            // goto LABEL_159;
            v203 = env;
            if (Class.class == 0) {
                // goto LABEL_259;
            }
            v218 = NativeSupport.raw(a1, 2, Class.class, 0, v484, v211, MethodHandles.Lookup.class, v497);
            if (Long.class == 0) {
                // goto LABEL_159;
            }
            v222 = env;
            if (Long.TYPE == 0) {
                v179 = NativeSupport.raw(a1);
                // goto LABEL_160;
            }
            v225 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v218[0] = v225;
            v218[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_159;
            }
            v228 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_159;
            }
            v203 = env;
            if (Object.class == 0) {
                // label LABEL_259:
                v179 = NativeSupport.raw(a1);
                // goto LABEL_160;
            }
            v230 = NativeSupport.raw(a1, 3, Object.class, 0, v218);
            v230[0] = v178;
            v230[1] = "\u00ed";
            v230[2] = v228;
            if (InternalUtil.class == 0) {
                // goto LABEL_159;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_159;
            }
            v497 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_159;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_159;
            }
            v497 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_159;
            }
            v236 = NewGlobalRef(v497);
            v497 = sub_46EF4360ED20(a1, 33311, v236);
        }
        v25 = env;
        if (Object.class == 0) {
            v180 = NativeSupport.raw(a1);
            v185 = env;
            if (Pl.class == 0) {
                // goto LABEL_228;
            }
            if ((NativeSupport.raw(a1, v180, Pl.class)) == 0) {
                // goto LABEL_229;
            }
            // goto LABEL_168;
        }
        v26 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_163;
        }
        if (Long.class == 0) {
            // goto LABEL_163;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_163;
        }
        v32 = Long.valueOf();
        v26[0] = v32;
        v33 = Long.valueOf();
        v26[1] = v33;
        v37 = InternalUtil.invokeSpread();
        if (v498 == 0) {
            // label LABEL_63:
            if (((int)(NativeSupport.raw(33316, v497))) == 0) {
                v326 = Object.lookup();
                return;
                v328 = new Class[3];
                v328[0] = MethodHandles.Lookup.class;
                v328[1] = String.class;
                v328[2] = MethodType.class;
                v335 = MethodType.methodType();
                return;
                v326.findStatic();
                return;
                v340 = new Class[3];
                v343 = env;
                NativeSupport.raw(a1, v340, 0, Object.class);
                v340[1] = Long.TYPE;
                v340[2] = Long.TYPE;
                v352 = MethodType.methodType();
                v354 = new Object[3];
                v354[0] = v326;
                v354[1] = "\u00e7";
                v354[2] = v352;
                v497 = InternalUtil.invokeMethodHandle();
                v497 = InternalUtil.spreadOf();
                v360 = NewGlobalRef(v497);
                v497 = sub_46EF4360ED20(a1, 33316, v360);
            }
            v67 = new Object[3];
            v67[0] = v37;
            v72 = Long.valueOf();
            v67[1] = v72;
            v73 = Long.valueOf();
            v67[2] = v73;
            v77 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(33317, v497))) == 0) {
                v412 = Object.lookup();
                return;
                v414 = new Class[3];
                v414[0] = MethodHandles.Lookup.class;
                v414[1] = String.class;
                v414[2] = MethodType.class;
                v421 = MethodType.methodType();
                return;
                v501 = v412.findStatic();
                return;
                v427 = new Class[3];
                v427[0] = Object.class;
                v427[1] = Long.TYPE;
                v427[2] = Long.TYPE;
                v436 = MethodType.methodType();
                v438 = new Object[3];
                v438[0] = v412;
                v438[1] = "\u00e7";
                v438[2] = v436;
                v497 = InternalUtil.invokeMethodHandle();
                v497 = InternalUtil.spreadOf();
                v442 = NewGlobalRef(v497);
                v497 = sub_46EF4360ED20(a1, 33317, v442);
            }
            v79 = new Object[3];
            v79[0] = v77;
            v84 = Long.valueOf();
            v79[1] = v84;
            v85 = Long.valueOf();
            v79[2] = v85;
            v89 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(33318, v497))) == 0) {
                v91 = Object.lookup();
                return;
                v93 = new Class[3];
                v93[0] = MethodHandles.Lookup.class;
                v93[1] = String.class;
                v93[2] = MethodType.class;
                v100 = MethodType.methodType();
                return;
                v501 = v91.findStatic();
                v108 = new Class[3];
                v108[0] = Object.class;
                v108[1] = Long.TYPE;
                v108[2] = Long.TYPE;
                v117 = MethodType.methodType();
                v119 = new Object[3];
                v119[0] = v91;
                v119[1] = "\u00e7";
                v119[2] = v117;
                v497 = InternalUtil.invokeMethodHandle();
                v497 = InternalUtil.spreadOf();
                v123 = NewGlobalRef(v497);
                v497 = sub_46EF4360ED20(a1, 33318, v123);
            }
            v125 = new Object[3];
            v125[0] = v89;
            v130 = Long.valueOf();
            v125[1] = v130;
            v131 = Long.valueOf();
            v125[2] = v131;
            v135 = InternalUtil.invokeSpread();
            v498 = v135.intValue();
            H5.f(v498);
            return;
        }
        if (((int)(NativeSupport.raw(33312, v497))) != 0) {
            // goto LABEL_39;
        }
        // label LABEL_291:
        v321 = NativeSupport.exceptionOccurred();
        // goto LABEL_292;
        v368 = env;
        if (Class.class == 0) {
            // goto LABEL_363;
        }
        v369 = NativeSupport.raw(a1, 3, Class.class, 0);
        v368 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_363;
        }
        NativeSupport.raw(a1, v369, 0, MethodHandles.Lookup.class);
        v368 = env;
        if (String.class == 0) {
            // goto LABEL_363;
        }
        NativeSupport.raw(a1, v369, 1, String.class);
        v368 = env;
        if (MethodType.class == 0) {
            // goto LABEL_363;
        }
        NativeSupport.raw(a1, v369, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_291;
        }
        v376 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_291;
        }
        // goto LABEL_291;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_291;
        }
        v378 = env;
        if (self.findStatic != 0) {
            v490 = NativeSupport.raw(a1, aBxes);
            v320.findStatic();
            // goto LABEL_291;
            v368 = env;
            // label LABEL_363:
            v321 = NativeSupport.raw(a1);
            // goto LABEL_292;
            NativeSupport.raw(a1, v382, 0, v383);
            if (Long.class == 0) {
                // goto LABEL_291;
            }
            v387 = env;
            v388 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v382[1] = v388;
            v382[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_291;
            }
            v392 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_291;
            }
            v368 = env;
            v394 = NativeSupport.raw(a1, 3, Object.class, 0, v382);
            v394[0] = v320;
            v394[1] = "\u00e7";
            v394[2] = v392;
            v497 = InternalUtil.invokeMethodHandle();
            v497 = InternalUtil.spreadOf();
            v400 = NewGlobalRef(v497);
            v497 = sub_46EF4360ED20(a1, 33312, v400);
            // label LABEL_39:
            v39 = env;
            if (Object.class != 0) {
                v40 = NativeSupport.raw(a1, 3, Object.class, 0, v26);
                v40[0] = v498;
                v46 = Long.valueOf();
                v40[1] = v46;
                v47 = Long.valueOf();
                v40[2] = v47;
                v51 = InternalUtil.invokeSpread();
                if (v51 == 0) {
                    return;
                }
                if (((int)(NativeSupport.raw(33314, v497))) != 0) {
                    // label LABEL_52:
                    v53 = env;
                    v54 = NativeSupport.raw(a1, 2, Object.class, 0, v40);
                    v60 = Long.valueOf();
                    v54[0] = v60;
                    v61 = Long.valueOf();
                    v54[1] = v61;
                    v65 = InternalUtil.invokeSpread();
                    // goto LABEL_63;
                    // goto LABEL_407;
                    // goto LABEL_432;
                }
                // label LABEL_407:
                v445 = NativeSupport.exceptionOccurred();
                // goto LABEL_433;
                v53 = env;
                v447 = NativeSupport.raw(a1, 3, Class.class, 0);
                v53 = env;
                NativeSupport.raw(a1, v447, 0, MethodHandles.Lookup.class);
                v53 = env;
                NativeSupport.raw(a1, v447, 1, String.class);
                v53 = env;
                NativeSupport.raw(a1, v447, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_407;
                }
                v454 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_407;
                }
                // goto LABEL_407;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_407;
                }
                v456 = env;
                if (self.findStatic != 0) {
                    v493 = NativeSupport.raw(a1, aBxes);
                    v501 = v444.findStatic();
                    // goto LABEL_407;
                    v53 = env;
                    if (Class.class == 0) {
                        // goto LABEL_432;
                    }
                    v460 = NativeSupport.raw(a1, 2, Class.class, 0, v493, v454, MethodHandles.Lookup.class);
                    if (Long.class == 0) {
                        // goto LABEL_407;
                    }
                    v464 = env;
                    v466 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v460[0] = v466;
                    v460[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_407;
                    }
                    v469 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_407;
                    }
                    v53 = env;
                    v471 = NativeSupport.raw(a1, 3, Object.class, 0, v460);
                    v471[0] = v444;
                    v471[1] = "\u00ed";
                    v471[2] = v469;
                    v497 = InternalUtil.invokeMethodHandle();
                    v497 = InternalUtil.spreadOf();
                    v477 = NewGlobalRef(v497);
                    v497 = sub_46EF4360ED20(a1, 33314, v477);
                    // goto LABEL_52;
                    // goto LABEL_407;
                    // goto LABEL_432;
                    v445 = NativeSupport.raw(a1);
                } else {
                    v445 = NativeSupport.raw(a1);
                }
                // label LABEL_433:
                v182 = env;
                if ((NativeSupport.raw(a1, v445, Pl.class)) == 0) {
                    // goto LABEL_185;
                }
                // goto LABEL_213;
                // goto LABEL_184;
                // label LABEL_432:
                v445 = NativeSupport.raw(a1);
                // goto LABEL_433;
                // goto LABEL_291;
                v361 = NativeSupport.exceptionOccurred();
            } else {
                v361 = NativeSupport.raw(a1);
            }
            v365 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_335;
            }
            if ((NativeSupport.raw(a1, v361, Pl.class)) == 0) {
                v201 = v361 instanceof Pl;
                // label LABEL_182:
                if (v201 == 0) {
                    // goto LABEL_185;
                }
                // label LABEL_213:
                // goto LABEL_214;
            }
            // label LABEL_168:
            if (((int)(NativeSupport.raw(33313, v497))) != 0) {
                // label LABEL_169:
                v187 = env;
                if (Object.class == 0) {
                    v196 = NativeSupport.raw(a1);
                    // goto LABEL_211;
                }
                v188 = NativeSupport.raw(a1, 3, Object.class, 0);
                v188[0] = v361;
                if (Long.class == 0) {
                    // goto LABEL_175;
                }
                if (Long.class == 0) {
                    // goto LABEL_175;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_175;
                }
                v194 = Long.valueOf();
                v188[1] = v194;
                v195 = Long.valueOf();
                v188[2] = v195;
                if (NativeSupport.hasException()) {
                    // goto LABEL_175;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_175;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_175;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_175;
                }
                v318 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_175;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_175;
                }
                if (v318 != 0) {
                    Throw();
                    // label LABEL_175:
                    v196 = NativeSupport.exceptionOccurred();
                    // goto LABEL_211;
                }
                v363 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_175;
                v196 = NativeSupport.raw(a1);
                // label LABEL_211:
                v185 = env;
                if ((NativeSupport.raw(a1, v196, Pl.class)) != 0) {
                    // goto LABEL_213;
                }
                // label LABEL_229:
                v250 = env;
                // goto LABEL_230;
                // label LABEL_228:
                NativeSupport.raw(a1);
                // goto LABEL_229;
                // goto LABEL_179;
            }
            if (Object.class == 0) {
                // goto LABEL_179;
            }
            if (lookup == 0) {
                // goto LABEL_179;
            }
            v198 = Object.lookup();
            // goto LABEL_179;
            v287 = env;
            if (Class.class == 0) {
                // goto LABEL_279;
            }
            v288 = NativeSupport.raw(a1, 3, Class.class, 0);
            v287 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_279;
            }
            NativeSupport.raw(a1, v288, 0, MethodHandles.Lookup.class);
            v287 = env;
            NativeSupport.raw(a1, v288, 2, v291);
            if (methodType == 0) {
                // goto LABEL_179;
            }
            v295 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_179;
            }
            // goto LABEL_179;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_179;
            }
            v297 = env;
            v486 = NativeSupport.raw(a1, aBxes);
            v198.findStatic();
            v302 = env;
            v303 = NativeSupport.raw(a1, 3, Class.class, 0, v486, v295, MethodHandles.Lookup.class);
            v302 = env;
            NativeSupport.raw(a1, v303, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_278;
            }
            v308 = env;
            if (Long.TYPE == 0) {
                v314 = NativeSupport.raw(a1);
                // goto LABEL_373;
            }
            v310 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v303[1] = v310;
            v303[2] = Long.TYPE;
            // label LABEL_278:
            // label LABEL_373:
            if ((v314 instanceof Pl) == 0) {
                Throw(v314);
                return;
            }
            // label LABEL_214:
            if (((int)(NativeSupport.raw(33315, v497))) == 0) {
                v254 = Object.lookup();
                return;
                v256 = new Class[3];
                v256[0] = MethodHandles.Lookup.class;
                v256[1] = String.class;
                v256[2] = MethodType.class;
                v263 = MethodType.methodType();
                return;
                v254.findStatic();
                return;
                v268 = new Class[3];
                v268[0] = Object.class;
                v268[1] = Long.TYPE;
                v268[2] = Long.TYPE;
                v277 = MethodType.methodType();
                v279 = new Object[3];
                v279[0] = v254;
                v279[1] = "\u00d9";
                v279[2] = v277;
                v497 = InternalUtil.invokeMethodHandle();
                v497 = InternalUtil.spreadOf();
                v285 = NewGlobalRef(v497);
                v497 = sub_46EF4360ED20(a1, 33315, v285);
            }
            v239 = new Object[3];
            v239[0] = v314;
            v244 = Long.valueOf();
            v239[1] = v244;
            v245 = Long.valueOf();
            v239[2] = v245;
            v249 = InternalUtil.invokeSpread();
            if (v249 != 0) {
                v250 = env;
                // label LABEL_230:
                NativeSupport.raw(a1);
                return;
            }
            // label LABEL_226:
            return;
            v302 = env;
            v402 = NativeSupport.raw(a1, 3, Object.class, 0, v303);
            v402[0] = v198;
            v402[1] = "\u00d9";
            v402[2] = v313;
            v497 = InternalUtil.invokeMethodHandle();
            v497 = InternalUtil.spreadOf();
            v408 = NewGlobalRef(v497);
            v497 = sub_46EF4360ED20(a1, 33313, v408);
            // goto LABEL_169;
            // goto LABEL_278;
            v314 = NativeSupport.raw(a1);
            // goto LABEL_373;
            v180 = NativeSupport.exceptionOccurred();
            // label LABEL_335:
            // goto LABEL_185;
            // label LABEL_179:
            v199 = NativeSupport.exceptionOccurred();
            // goto LABEL_180;
            v199 = NativeSupport.raw(a1);
            // label LABEL_180:
            v182 = env;
            v201 = NativeSupport.raw(a1, v199, Pl.class);
            // goto LABEL_182;
            // label LABEL_184:
            NativeSupport.raw(a1);
            // label LABEL_185:
            Throw(v199);
            return;
            // goto LABEL_291;
            // goto LABEL_363;
            v321 = NativeSupport.raw(a1);
        } else {
            v321 = NativeSupport.raw(a1);
        }
        // label LABEL_292:
        v323 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_185;
        }
        if ((NativeSupport.raw(a1, v321, Pl.class)) == 0) {
            if ((v321 instanceof Pl) == 0) {
                // goto LABEL_185;
            }
            // goto LABEL_213;
        }
        // goto LABEL_168;
        // goto LABEL_159;
        // label LABEL_163:
        v180 = NativeSupport.exceptionOccurred();
        v182 = env;
        if (Pl.class == 0) {
            // goto LABEL_184;
        }
        if ((NativeSupport.raw(a1, v180, Pl.class)) == 0) {
            // goto LABEL_185;
        }
        // goto LABEL_168;
        // label LABEL_159:
        v179 = NativeSupport.exceptionOccurred();
        // label LABEL_160:
        v182 = env;
        if (Pl.class == 0) {
            // goto LABEL_184;
        }
        if ((NativeSupport.raw(a1, v179, Pl.class)) == 0) {
            // goto LABEL_185;
        }
        // goto LABEL_168;
    }

    public static void o(boolean arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static boolean O() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public static boolean k() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3b64fb40  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3b64fb50  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x4D38;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (jE.c == 0) {
            // goto LABEL_206;
        }
        v158 = jE.c.get(v9);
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
        if (jE.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= jE.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(jE.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(jE.b, v40, 2);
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
        if (jE.e == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = jE.e.get(v158);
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
            if (((int)(NativeSupport.raw(33319, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 33319, v119);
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
            if (((int)(NativeSupport.raw(33320, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 33320, v125);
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
                        if (((int)(NativeSupport.raw(33321, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x45006A002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 33321, v155);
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
            if (jE.class == 0) {
                // goto LABEL_185;
            }
            if (jE.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (jE.e == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, jE.class, jE.e);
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
        if (jE.c == 0) {
            // goto LABEL_206;
        }
        v158 = jE.c.putIfAbsent(v9);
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

    // native EA: 0x46ef3b651e60  ((IJIIJ)I)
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

    // native EA: 0x46ef3b651f60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = jE.a(v73);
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

    // native EA: 0x46ef3b652b60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (jE.class == 0) {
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
        if (((int)(NativeSupport.raw(33322, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 33322, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(33323, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 33323, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(33324, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 33324, v86);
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

    // native EA: 0x46ef3b653dd0  ((JJ)I)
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
        if (jE.class == 0) {
            // goto LABEL_138;
        }
        if (jE.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (jE.g == 0) {
            // goto LABEL_135;
        }
        if (v6 >= jE.g.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (jE.g[0] != 0) {
            // goto LABEL_7;
        }
        if (jE.class == 0) {
            // goto LABEL_138;
        }
        if (jE.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (jE.f == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= jE.f.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((jE.f[0] != 0) && ((jE.f[0] instanceof String) != 0)) {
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
                    v62 = ((-26) + ((v5 >> 35) & 0x7F)) + ((((-26) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = jE.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (jE.f[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = jE.f[0].toCharArray();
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
                        if (jE.class == 0) {
                            break;
                        }
                        if (jE.g == 0) {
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
                        if (jE.g == 0) {
                            // goto LABEL_135;
                        }
                        jE.g[(int)v6] = v50;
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

    // native EA: 0x46ef3b654c90  (()V)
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
            long v117;
            long v118;
            long v119;
            long v120;
            long v121;
            long v122;
            long v123;
            long v124;
            long v125;
            long v126;
            long v127;
            long v128;
            long v129;
            long v130;
            long v131;
            long v132;
            long v133;
            long v134;
            long v135;
            long v136;
            long v137;
            Object[] v168 = new Object[2];
            Object[] v170 = new Object[3];
            Object[] v172 = new Object[4];
            Object[] v174 = new Object[4];
            Object[] v176 = new Object[5];
            Object[] v179 = new Object[5];
            Object[] v182 = new Object[5];
            Object[] v185 = new Object[4];
            Object[] v186 = new Object[8];
            Object[] v188 = new Object[8];
            Object[] v190 = new Object[6];
            Object[] v191 = new Object[6];
            Object[] v192 = new Object[6];
            Object[] v193 = new Object[6];
            Object[] v194 = new Object[11];

        if (((int)(NativeSupport.raw(33325, v137))) != 0) {
            if (jE.f == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x17005600050048);
            v137 = v38.intern();
            v40 = NewGlobalRef(v137);
            v137 = sub_46EF4360ED20(env, 33325, v40);
            if (jE.f == 0) {
                // goto LABEL_65;
            }
        }
        jE.f[0] = v137;
        jE.f[1] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(33326, v136))) != 0) {
            if (jE.g == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v42 = NativeSupport.newString(stack);
            v136 = v42.intern();
            v44 = NewGlobalRef(v136);
            v136 = sub_46EF4360ED20(env, 33326, v44);
            if (jE.g == 0) {
                // goto LABEL_65;
            }
        }
        jE.g[1] = v136;
        jE.f[2] = Void.TYPE;
        if (((int)(NativeSupport.raw(33327, v135))) != 0) {
            if (jE.g == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v45 = NativeSupport.newString(stack);
            v135 = v45.intern();
            v47 = NewGlobalRef(v135);
            v135 = sub_46EF4360ED20(env, 33327, v47);
            if (jE.g == 0) {
                // goto LABEL_65;
            }
        }
        jE.g[2] = v135;
        if (((int)(NativeSupport.raw(33328, v134))) != 0) {
        } else {
            __rdtsc();
            v48 = NativeSupport.newString(&0x290056003D0044);
            v134 = v48.intern();
            v50 = NewGlobalRef(v134);
            v134 = sub_46EF4360ED20(env, 33328, v50);
        }
        jE.f[3] = v134;
        if (((int)(NativeSupport.raw(33329, v133))) != 0) {
        } else {
            __rdtsc();
            v51 = NativeSupport.newString(&0x1E0024006A006E);
            v133 = v51.intern();
            v53 = NewGlobalRef(v133);
            v133 = sub_46EF4360ED20(env, 33329, v53);
        }
        jE.f[4] = v133;
        if (((int)(NativeSupport.raw(33330, v132))) != 0) {
        } else {
            __rdtsc();
            v54 = NativeSupport.newString(&0x15002C0053005E);
            v132 = v54.intern();
            v56 = NewGlobalRef(v132);
            v132 = sub_46EF4360ED20(env, 33330, v56);
        }
        jE.f[5] = v132;
        if (((int)(NativeSupport.raw(33331, v131))) != 0) {
        } else {
            __rdtsc();
            v57 = NativeSupport.newString(&0x6000A003F000C);
            v131 = v57.intern();
            v59 = NewGlobalRef(v131);
            v131 = sub_46EF4360ED20(env, 33331, v59);
        }
        jE.f[6] = v131;
        if (((int)(NativeSupport.raw(33332, v130))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v130 = v60.intern();
            v62 = NewGlobalRef(v130);
            v130 = sub_46EF4360ED20(env, 33332, v62);
        }
        jE.f[7] = v130;
        if (((int)(NativeSupport.raw(33333, v129))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(&0x250032006B004F);
            v129 = v63.intern();
            v65 = NewGlobalRef(v129);
            v129 = sub_46EF4360ED20(env, 33333, v65);
        }
        jE.f[8] = v129;
        jE.f[9] = Integer.TYPE;
        if (((int)(NativeSupport.raw(33334, v128))) != 0) {
            if (jE.g != 0) {
                // goto LABEL_55;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v66 = NativeSupport.newString(stack);
            v128 = v66.intern();
            v68 = NewGlobalRef(v128);
            v128 = sub_46EF4360ED20(env, 33334, v68);
            if (jE.g != 0) {
                // label LABEL_55:
                jE.g[9] = v128;
                if (((int)(NativeSupport.raw(33335, v127))) != 0) {
                } else {
                    __rdtsc();
                    v69 = NativeSupport.newString(&0x6700540000001F);
                    v127 = v69.intern();
                    v71 = NewGlobalRef(v127);
                    v127 = sub_46EF4360ED20(env, 33335, v71);
                }
                jE.f[10] = v127;
                if (((int)(NativeSupport.raw(33336, v126))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v72 = NativeSupport.newString(stack);
                    v126 = v72.intern();
                    v74 = NewGlobalRef(v126);
                    v126 = sub_46EF4360ED20(env, 33336, v74);
                }
                jE.f[11] = v126;
                if (((int)(NativeSupport.raw(33337, v125))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v76 = NativeSupport.newString(stack);
                    v125 = v76.intern();
                    v78 = NewGlobalRef(v125);
                    v125 = sub_46EF4360ED20(env, 33337, v78);
                }
                jE.f[12] = v125;
                if (((int)(NativeSupport.raw(33338, v124))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v80 = NativeSupport.newString(stack);
                    v124 = v80.intern();
                    v82 = NewGlobalRef(v124);
                    v124 = sub_46EF4360ED20(env, 33338, v82);
                }
                jE.f[13] = v124;
                if (((int)(NativeSupport.raw(33339, v123))) != 0) {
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
                    v84 = NativeSupport.newString(stack);
                    v123 = v84.intern();
                    v86 = NewGlobalRef(v123);
                    v123 = sub_46EF4360ED20(env, 33339, v86);
                }
                jE.f[14] = v123;
                if (((int)(NativeSupport.raw(33340, v122))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v88 = NativeSupport.newString(stack);
                    v122 = v88.intern();
                    v90 = NewGlobalRef(v122);
                    v122 = sub_46EF4360ED20(env, 33340, v90);
                }
                jE.f[15] = v122;
                if (((int)(NativeSupport.raw(33341, v121))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v92 = NativeSupport.newString(stack);
                    v121 = v92.intern();
                    v94 = NewGlobalRef(v121);
                    v121 = sub_46EF4360ED20(env, 33341, v94);
                }
                jE.f[16] = v121;
                if (((int)(NativeSupport.raw(33342, v120))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v96 = NativeSupport.newString(stack);
                    v120 = v96.intern();
                    v98 = NewGlobalRef(v120);
                    v120 = sub_46EF4360ED20(env, 33342, v98);
                }
                jE.f[17] = v120;
                if (((int)(NativeSupport.raw(33343, v119))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v100 = NativeSupport.newString(stack);
                    v119 = v100.intern();
                    v102 = NewGlobalRef(v119);
                    v119 = sub_46EF4360ED20(env, 33343, v102);
                }
                jE.f[18] = v119;
                if (((int)(NativeSupport.raw(33344, v118))) != 0) {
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
                    v104 = NativeSupport.newString(stack);
                    v118 = v104.intern();
                    v106 = NewGlobalRef(v118);
                    v118 = sub_46EF4360ED20(env, 33344, v106);
                }
                jE.f[19] = v118;
                if (((int)(NativeSupport.raw(33345, v117))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(stack);
                    v117 = v108.intern();
                    v110 = NewGlobalRef(v117);
                    v117 = sub_46EF4360ED20(env, 33345, v110);
                }
                jE.f[20] = v117;
                if (((int)(NativeSupport.raw(33346, v116))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v112 = NativeSupport.newString(stack);
                    v116 = v112.intern();
                    v114 = NewGlobalRef(v116);
                    v116 = sub_46EF4360ED20(env, 33346, v114);
                }
                jE.f[21] = v116;
                return;
            }
        }
        // label LABEL_65:
    }

    // native EA: 0x46ef3b657260  ((JJ)Ljava/lang/Class;)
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

        v53 = jE.a(arg0);
        v54 = v53;
        if (jE.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= jE.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((jE.f[0] == 0) || (v15 = jE.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((jE.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (jE.class == 0) {
            // goto LABEL_41;
        }
        if (jE.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (jE.g == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, jE.class, jE.g);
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
        if (jE.class == 0) {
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
        if (jE.class == 0) {
            // goto LABEL_41;
        }
        if (jE.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, jE.class, jE.f);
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

    // native EA: 0x46ef3b657a40  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3b657ec0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (jE.class == 0) {
            // goto LABEL_4;
        }
        if (jE.a == 0) {
            // goto LABEL_4;
        }
        v30 = jE.a(arg0);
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
                if (jE.class == 0) {
                    // goto LABEL_4;
                }
                if (jE.b == 0) {
                    // goto LABEL_4;
                }
                v30 = jE.b(v30);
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

    // native EA: 0x46ef3b6582a0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (jE.class == 0) {
            // goto LABEL_4;
        }
        if (jE.a == 0) {
            // goto LABEL_4;
        }
        v150 = jE.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (jE.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (jE.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= jE.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (jE.f[0] != 0) {
            v16 = jE.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (jE.g == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (jE.g == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < jE.g.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (jE.g[0] != 0) {
                        v150 = jE.g[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (jE.g[0] != 0) {
                            v150 = jE.g[0].substring(v151);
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
                            if (jE.class == 0) {
                                // goto LABEL_4;
                            }
                            if (jE.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = jE.b(v150);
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
                            if (jE.g[0] != 0) {
                                v150 = jE.g[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (jE.g[0] != 0) {
                                    v150 = jE.g[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (jE.g[0] != 0) {
                                        v150 = jE.g[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = jE.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (jE.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = jE.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (jE.f == 0) {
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
                                                if (jE.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                jE.f[(int)v151] = v124;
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
                                                        if (jE.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (jE.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = jE.b(v150);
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
                                            if (jE.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = jE.g[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(33347, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 33347, v94);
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
                                                if (((int)(NativeSupport.raw(33348, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 33348, v148);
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
                                            if (jE.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = jE.g[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = jE.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (jE.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (jE.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = jE.b(&0x2F127F2042C6E);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = jE.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (jE.class == 0) {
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
        v108 = jE.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (jE.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = jE.f[0].getKey();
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

    // native EA: 0x46ef3b65a280  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3b65aa00  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (jE.class == 0) {
            // goto LABEL_4;
        }
        if (jE.a == 0) {
            // goto LABEL_4;
        }
        v37 = jE.a(arg0);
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
                if (jE.class == 0) {
                    // goto LABEL_4;
                }
                if (jE.b == 0) {
                    // goto LABEL_4;
                }
                v37 = jE.b(v37);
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

    // native EA: 0x46ef3b65ae60  ((JJ)Ljava/lang/reflect/Method;)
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

        if (jE.class == 0) {
            // goto LABEL_4;
        }
        if (jE.a == 0) {
            // goto LABEL_4;
        }
        v315 = jE.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (jE.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (jE.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= jE.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((jE.f[0] == 0) || (v16 = jE.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = jE.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (jE.f[0] != 0) {
                v315 = jE.f[0].getKey();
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
        if (jE.class == 0) {
            // goto LABEL_4;
        }
        if (jE.b == 0) {
            // goto LABEL_4;
        }
        v315 = jE.b(v315);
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
                if (jE.class == 0) {
                    // goto LABEL_4;
                }
                if (jE.b == 0) {
                    // goto LABEL_4;
                }
                v315 = jE.b(v315);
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
        if (jE.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (jE.a == 0) {
                // goto LABEL_4;
            }
            v315 = jE.a(&AbstractMap.SimpleImmutableEntry.g[0]);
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
            if (((int)(NativeSupport.raw(33349, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 33349, v105);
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
                v315 = jE.b(&0x2F127F2042C6E);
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
                            if (jE.class == 0) {
                                // goto LABEL_4;
                            }
                            if (jE.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = jE.b(v315);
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
                        if (jE.f == 0) {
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
                        if (jE.f == 0) {
                            // goto LABEL_289;
                        }
                        jE.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(33350, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 33350, v172);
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
                        if (((int)(NativeSupport.raw(33351, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 33351, v197);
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
                        if (jE.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = jE.f[0].getName();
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
                        if (jE.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = jE.f[0].getName();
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
                                if (((int)(NativeSupport.raw(33352, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 33352, v223);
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
                        if (jE.class == 0) {
                            // goto LABEL_4;
                        }
                        if (jE.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = jE.b(&0x2F127F2042C6E);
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
            if (jE.class == 0) {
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

    // native EA: 0x46ef3b65e380  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 207)) > 0x21) || (, !(_bittest64(&0x240000001, (int)(v139 + 49))))) {
            if (((int)v139) != 101) {
                if (jE.class == 0) {
                    // goto LABEL_19;
                }
                if (jE.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (jE.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, jE.class, jE.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (jE.f == 0) {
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
                v139 = NativeSupport.raw(a1, jE.class, jE.f);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (jE.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, jE.class, jE.a, arg4);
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
                                    if (v139 == 217) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 231) {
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
        if (jE.class == 0) {
            // goto LABEL_19;
        }
        if (jE.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, jE.class, jE.c, arg4);
        v20 = env;
        if (jE.f == 0) {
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
        v139 = NativeSupport.raw(a1, jE.class, jE.f);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (jE.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, jE.class, jE.a, arg4);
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
                            case 207:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 237:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 240:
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
        if (((int)(NativeSupport.raw(33353, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 33353, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(33354, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 33354, v111);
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
        if (((int)(NativeSupport.raw(33355, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 33355, v114);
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

    // native EA: 0x46ef3b6601a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = jE.a(arg0);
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

    // native EA: 0x46ef3b660820  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (jE.class == 0) {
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
        if (jE.class == 0) {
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
        if (((int)(NativeSupport.raw(33356, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 33356, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(33357, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 33357, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(33359, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 33359, v79);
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
            super.<init>(v86, jE.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3b6619d0  (()V)
    // lift confidence: low
    private static void _4efa6b8251ed29ff5b5dc0e3d493ecc2() {
            long v14;
            long v25;
            long v31;
            long v35;
            long v40;
            long v41;
            long v45;
            long v50;
            long v54;
            long v56;
            int v59;
            long v63;
            long v65;
            long v68;
            long v73;
            long v80;
            long v90;
            long v93;
            long v95;
            long v101;
            long v102;
            long v104;
            long v105;
            long v107;
            int v108;
            int v111;
            long v118;
            long v123;
            long v125;
            long v126;
            long v128;
            int v130;
            long v133;
            long v134;
            long v136;
            long v140;
            long v142;
            long v144;
            long v146;
            long v148;
            long v150;
            long v152;
            long v154;
            long v156;
            int v160;
            int v162;
            long v164;
            int v165;
            long v167;
            int v168;
            long v170;
            int v171;
            long v173;
            int v174;
            int v176;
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
            long v193;
            int v194;
            long v195;
            int v196;
            int v204;
            int v205;
            long v214;
            long v222;
            long v223;
            long v224;
            long v225;
            long v240;
            long v241;
            long v243;
            long v244;
            long v245;
            long v246;
            int v268;
            Object[] v269 = new Object[2];
            Object[] v271 = new Object[4];
            Object[] v273 = new Object[13];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v222 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v222 == 0) {
            // goto LABEL_227;
        }
        v222 = v222.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.ui == 0) {
            // goto LABEL_4;
        }
        v222 = odd.ui(v222);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (jE.class == 0) {
            // goto LABEL_4;
        }
        if (jE.a == 0) {
            // goto LABEL_4;
        }
        jE.a = v222;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = jE.a ^ 0x75F9255F6ACE;
        v222 = (int)(((jE.a ^ 0x75F9255F6ACE) >> 32) >>> 32);
        v222 = 22;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v222 = new Object[(int)v222];
        if (v222 == 0) {
            // goto LABEL_4;
        }
        if (jE.f == 0) {
            // goto LABEL_4;
        }
        jE.f = v222;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v222 = 22;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v222 = new String[(int)v222];
        if (v222 == 0) {
            // goto LABEL_4;
        }
        if (jE.g == 0) {
            // goto LABEL_4;
        }
        jE.g = v222;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (jE.a == 0) {
            // goto LABEL_4;
        }
        jE.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v222 = 0;
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v25 = new HashMap();
        if (v25 == 0) {
            // goto LABEL_4;
        }
        v224.m256i_i64[0] = v25;
        v224.m256i_i32[2] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v224.m256i_i64[0] == 0) {
            // goto LABEL_227;
        }
        super.<init>(v224.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (jE.class == 0) {
            // goto LABEL_4;
        }
        if (jE.e == 0) {
            // goto LABEL_4;
        }
        jE.e = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v224.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(33358, v241))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v63 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v65 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v68 = env;
            NativeSupport.raw(a1, v65, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v65[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v65[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v73 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v63.findStatic();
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
            v80 = new Class[3];
            if (Boolean.class == 0) {
                // goto LABEL_4;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_4;
            }
            v80[0] = Boolean.TYPE;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v90 = GetStaticObjectField(Long.class);
            v80[1] = v90;
            v80[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v93 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v95 = new Object[3];
            v95[0] = v63;
            v95[1] = "\u00d9";
            v95[2] = v93;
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
            v101 = NewGlobalRef(v241);
            v241 = sub_46EF4360ED20(a1, 33358, v101);
        }
        v31 = new Object[3];
        v35 = Boolean.valueOf();
        v31[0] = v35;
        v40 = Long.valueOf();
        v31[1] = v40;
        v41 = Long.valueOf();
        v31[2] = v41;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(33360, v246))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v102 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v246 = v102.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v104 = NewGlobalRef(v246);
            v45 = sub_46EF4360ED20(a1, 33360, v104);
        }
        v222 = Cipher.getInstance(v45);
        v223 = (int)(((int)(v222 >>> 32)) >>> 32);
        v223 = 2;
        if (((int)(NativeSupport.raw(33361, v245))) != 0) {
        } else {
            __rdtsc();
            v105 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v245 = v105.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v107 = NewGlobalRef(v245);
            v50 = sub_46EF4360ED20(a1, 33361, v107);
        }
        v224.m256i_i64[0] = v50;
        v224.m256i_i64[0] = SecretKeyFactory.getInstance(v224);
        v224.m256i_i32[2] = 8;
        v54 = new byte[8];
        v224.m256i_i64[1] = v54;
        if (v54 != 0) {
            v224.m256i_i64[2] = v54;
            v224.m256i_i32[6] = 0;
            v56 = HIBYTE(jE.a);
            v225 = (int)(((int)(v56 >>> 32)) >>> 32);
            v225 = (byte)v56;
            if ((v224.m256i_i32[6] >= v54.length) || (v224.m256i_i32[6] < 0)) {
                // label LABEL_215:
                // goto LABEL_228;
            }
            NativeSupport.setByteArrayRegion(v54, v224.m256i_u32[6], 1, v225);
            while (1) {
                v224.m256i_i64[2] = v224.m256i_i64[1];
                v224.m256i_i32[6] = 1;
                v225 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v224.m256i_i64[1] == 0) {
                    break;
                }
                v111 = v224.m256i_i64[1].length;
                if ((v224.m256i_i32[6] >= v111) || (v224.m256i_i32[6] < 0)) {
                    // goto LABEL_215;
                }
                NativeSupport.setByteArrayRegion(v224.m256i_i64[1], v224.m256i_u32[6], 1, v225);
                if (0 < 0xFF) {
                    v108 = 0 + 1;
                } else {
                    v268 = *v224.m256i_i8;
                    *v224.m256i_i8 = v268;
                }
                v224.m256i_i32[4] = ++v59;
                v224.m256i_i32[6] = 8;
                if (8 == 64) {
                    v224.m256i_i64[2] = new DESKeySpec();
                    if (v224.m256i_i64[2] != 0) {
                        *(v224.m256i_u64[2]) = *(v224.m256i_u64[1]);
                        v224.m256i_i64[1] = v224.m256i_i64[3];
                        v224.m256i_i64[2] = v224.m256i_i64[3];
                        v224.m256i_i64[3] = v224.m256i_i64[2];
                        if (v224.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v224.m256i_u64[3]);
                        if (v224.m256i_i64[0] == 0) {
                            break;
                        }
                        v224.m256i_i64[0] = v224.m256i_i64[0].generateSecret(v224.m256i_u64[1]);
                        v118 = new IvParameterSpec();
                        v224.m256i_i64[1] = v118;
                        if (v118 != 0) {
                            v224.m256i_i64[2] = v118;
                            v224.m256i_i32[6] = 8;
                            v224.m256i_i64[3] = new byte[8];
                            if (v224.m256i_i64[3] != 0) {
                                if (v224.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v224.m256i_u64[3]);
                                if (v222 == 0) {
                                    break;
                                }
                                v222.init(v223);
                                v222 = 2;
                                v123 = new long[2];
                                if (v123 != 0) {
                                    v222 = 0;
                                    if (((int)(NativeSupport.raw(33362, v244))) != 0) {
                                    } else {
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
                                        v244 = v126.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v128 = NewGlobalRef(v244);
                                        v125 = sub_46EF4360ED20(a1, 33362, v128);
                                    }
                                    v222 = sub_46EF4360F510(a1, v125);
                                    v223 = 0;
                                    v224.m256i_i32[0] = 8;
                                    while (1) {
                                        v240 = 0;
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v125 == 0) {
                                            // goto LABEL_227;
                                        }
                                        v222 = v125.substring(v223);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)(NativeSupport.raw(33363, v243))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v134 = NativeSupport.newString(stack);
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v243 = v134.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v136 = NewGlobalRef(v243);
                                            v133 = sub_46EF4360ED20(a1, 33363, v136);
                                        }
                                        if (self.getBytes == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v222 == 0) {
                                            // goto LABEL_227;
                                        }
                                        v222 = v222.getBytes(v133);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v223 = v240;
                                        v224.m256i_i64[0] = v222;
                                        v224.m256i_i32[2] = 0;
                                        if (v222 == 0) {
                                            // goto LABEL_227;
                                        }
                                        if (v224.m256i_i32[2] >= v222.length) {
                                            // goto LABEL_215;
                                        }
                                        if (v224.m256i_i32[2] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v140 = GetPrimitiveArrayCritical(v222, 0);
                                        v224.m256i_i32[0] = *(v140 + v224.m256i_i32[2]);
                                        ReleasePrimitiveArrayCritical(v222, v140, 2);
                                        v224.m256i_i64[0] = ((long)v224.m256i_u32[0]) << 56;
                                        v224.m256i_i64[1] = v222;
                                        v224.m256i_i32[4] = 1;
                                        if (v224.m256i_i32[4] >= v222.length) {
                                            // goto LABEL_215;
                                        }
                                        if (v224.m256i_i32[4] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v142 = GetPrimitiveArrayCritical(v222, 0);
                                        v224.m256i_i32[2] = *(v142 + v224.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v222, v142, 2);
                                        v224.m256i_i64[2] = 2;
                                        v224.m256i_i64[0] = ((long)v224.m256i_u8[8]) << 48;
                                        v224.m256i_i64[1] = v222;
                                        if (v224.m256i_i32[4] >= v222.length) {
                                            // goto LABEL_215;
                                        }
                                        if (v224.m256i_i32[4] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v144 = GetPrimitiveArrayCritical(v222, 0);
                                        v224.m256i_i32[2] = *(v144 + v224.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v222, v144, 2);
                                        v224.m256i_i64[2] = 3;
                                        v224.m256i_i64[0] = ((long)v224.m256i_u8[8]) << 40;
                                        v224.m256i_i64[1] = v222;
                                        if (v224.m256i_i32[4] >= v222.length) {
                                            // goto LABEL_215;
                                        }
                                        if (v224.m256i_i32[4] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v146 = GetPrimitiveArrayCritical(v222, 0);
                                        v224.m256i_i32[2] = *(v146 + v224.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v222, v146, 2);
                                        v224.m256i_i64[2] = 4;
                                        v224.m256i_i64[0] = ((long)v224.m256i_u8[8]) << 32;
                                        v224.m256i_i64[1] = v222;
                                        if (v224.m256i_i32[4] >= v222.length) {
                                            // goto LABEL_215;
                                        }
                                        if (v224.m256i_i32[4] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v148 = GetPrimitiveArrayCritical(v222, 0);
                                        v224.m256i_i32[2] = *(v148 + v224.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v222, v148, 2);
                                        v224.m256i_i64[2] = 5;
                                        v224.m256i_i64[0] = (int)(v224.m256i_i32[2] << 24);
                                        v224.m256i_i64[1] = v222;
                                        if (v224.m256i_i32[4] >= v222.length) {
                                            // goto LABEL_215;
                                        }
                                        if (v224.m256i_i32[4] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v150 = GetPrimitiveArrayCritical(v222, 0);
                                        v224.m256i_i32[2] = *(v150 + v224.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v222, v150, 2);
                                        v224.m256i_i64[2] = 6;
                                        v224.m256i_i64[0] = v224.m256i_u8[8] << 16;
                                        v224.m256i_i64[1] = v222;
                                        if (v224.m256i_i32[4] >= v222.length) {
                                            // goto LABEL_215;
                                        }
                                        if (v224.m256i_i32[4] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v152 = GetPrimitiveArrayCritical(v222, 0);
                                        v224.m256i_i32[2] = *(v152 + v224.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v222, v152, 2);
                                        v224.m256i_i64[2] = 7;
                                        v224.m256i_i64[0] = (int)(v224.m256i_i16[4] << 8);
                                        v224.m256i_i64[1] = v222;
                                        if ((v224.m256i_i32[4] >= v222.length) || (v224.m256i_i32[4] < 0)) {
                                            // goto LABEL_215;
                                        }
                                        v154 = GetPrimitiveArrayCritical(v222, 0);
                                        v224.m256i_i32[2] = *(v154 + v224.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v222, v154, 2);
                                        v224.m256i_i64[0] = v224.m256i_u8[8];
                                        v224.m256i_i64[1] = 0xFFFFFFFF;
                                        *(v224.m256i_u64[1]) = *v224.m256i_i8;
                                        v224.m256i_i64[0] = v224.m256i_i64[2];
                                        v224.m256i_i32[2] = 8;
                                        v156 = new byte[8];
                                        v224.m256i_i64[1] = v156;
                                        if (v156 == 0) {
                                            // goto LABEL_4;
                                        }
                                        v224.m256i_i64[2] = v156;
                                        v224.m256i_i32[6] = 0;
                                        v225 = (int)(SHIBYTE(v224.m256i_u64[1]));
                                        if (v224.m256i_i32[6] >= v156.length) {
                                            // goto LABEL_215;
                                        }
                                        if (v224.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        NativeSupport.setByteArrayRegion(v156, v224.m256i_u32[6], 1, v225);
                                        v224.m256i_i64[2] = v224.m256i_i64[1];
                                        v224.m256i_i32[6] = 1;
                                        v225 = (int)(SBYTE6(v224.m256i_u64[1]));
                                        v160 = v224.m256i_i64[1].length;
                                        if (v224.m256i_i32[6] >= v160) {
                                            // goto LABEL_215;
                                        }
                                        if (v224.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        NativeSupport.setByteArrayRegion(v224.m256i_i64[1], v224.m256i_u32[6], 1, v225);
                                        v224.m256i_i64[2] = v224.m256i_i64[1];
                                        v224.m256i_i32[6] = 2;
                                        v225 = (int)(SBYTE5(v224.m256i_u64[1]));
                                        v162 = v224.m256i_i64[1].length;
                                        if (v224.m256i_i32[6] >= v162) {
                                            // goto LABEL_215;
                                        }
                                        if (v224.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        NativeSupport.setByteArrayRegion(v224.m256i_i64[1], v224.m256i_u32[6], 1, v225);
                                        v224.m256i_i64[2] = v224.m256i_i64[1];
                                        v224.m256i_i32[6] = 3;
                                        v164 = (int)(v224.m256i_u64[1] >>> 32);
                                        v164 = SBYTE4(v224.m256i_u64[1]);
                                        v165 = v224.m256i_i64[1].length;
                                        if (v224.m256i_i32[6] >= v165) {
                                            // goto LABEL_215;
                                        }
                                        if (v224.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        NativeSupport.setByteArrayRegion(v224.m256i_i64[1], v224.m256i_u32[6], 1, v164);
                                        v224.m256i_i64[2] = v224.m256i_i64[1];
                                        v224.m256i_i32[6] = 4;
                                        v167 = v224.m256i_u64[1] >> 24;
                                        v167 = SBYTE3(v224.m256i_u64[1]);
                                        v168 = v224.m256i_i64[1].length;
                                        if (v224.m256i_i32[6] >= v168) {
                                            // goto LABEL_215;
                                        }
                                        if (v224.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        NativeSupport.setByteArrayRegion(v224.m256i_i64[1], v224.m256i_u32[6], 1, v167);
                                        v224.m256i_i64[2] = v224.m256i_i64[1];
                                        v224.m256i_i32[6] = 5;
                                        v170 = v224.m256i_u64[1] >> 16;
                                        v170 = SBYTE2(v224.m256i_u64[1]);
                                        v171 = v224.m256i_i64[1].length;
                                        if (v224.m256i_i32[6] >= v171) {
                                            // goto LABEL_215;
                                        }
                                        if (v224.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        NativeSupport.setByteArrayRegion(v224.m256i_i64[1], v224.m256i_u32[6], 1, v170);
                                        v224.m256i_i64[2] = v224.m256i_i64[1];
                                        v224.m256i_i32[6] = 6;
                                        v173 = v224.m256i_u64[1] >> 8;
                                        v173 = SBYTE1(v224.m256i_u64[1]);
                                        v174 = v224.m256i_i64[1].length;
                                        if (v224.m256i_i32[6] >= v174) {
                                            // goto LABEL_215;
                                        }
                                        if (v224.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        NativeSupport.setByteArrayRegion(v224.m256i_i64[1], v224.m256i_u32[6], 1, v173);
                                        v224.m256i_i64[2] = v224.m256i_i64[1];
                                        v224.m256i_i32[6] = 7;
                                        v225 = (int)(((int)(v224.m256i_u64[1] >>> 32)) >>> 32);
                                        v225 = (byte)v224.m256i_u64[1];
                                        v176 = v224.m256i_i64[1].length;
                                        if ((v224.m256i_i32[6] >= v176) || (v224.m256i_i32[6] < 0)) {
                                            // goto LABEL_215;
                                        }
                                        NativeSupport.setByteArrayRegion(v224.m256i_i64[1], v224.m256i_u32[6], 1, v225);
                                        v224.m256i_i64[1] = v222;
                                        v224.m256i_i64[2] = v224.m256i_i64[1];
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v224.m256i_i64[1] == 0) {
                                            // goto LABEL_227;
                                        }
                                        v224.m256i_i64[1] = v224.m256i_i64[1].doFinal(v224.m256i_u64[2]);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v224.m256i_i32[4] = 0;
                                        if (v224.m256i_i64[1] == 0) {
                                            // goto LABEL_227;
                                        }
                                        v180 = v224.m256i_i64[1].length;
                                        if (v224.m256i_i32[4] >= v180) {
                                            // goto LABEL_215;
                                        }
                                        if (v224.m256i_i32[4] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v181 = GetPrimitiveArrayCritical(v224.m256i_i64[1], 0);
                                        v224.m256i_i32[2] = *(v181 + v224.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v224.m256i_i64[1], v181, 2);
                                        v224.m256i_i64[1] = ((long)v224.m256i_u32[2]) << 56;
                                        v224.m256i_i64[2] = v224.m256i_i64[1];
                                        v224.m256i_i32[6] = 1;
                                        v182 = v224.m256i_i64[1].length;
                                        if (v224.m256i_i32[6] >= v182) {
                                            // goto LABEL_215;
                                        }
                                        if (v224.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v183 = GetPrimitiveArrayCritical(v224.m256i_i64[1], 0);
                                        v224.m256i_i32[4] = *(v183 + v224.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v224.m256i_i64[1], v183, 2);
                                        v224.m256i_i64[3] = 2;
                                        v224.m256i_i64[1] = ((long)v224.m256i_u8[16]) << 48;
                                        v224.m256i_i64[2] = v224.m256i_i64[1];
                                        v184 = v224.m256i_i64[1].length;
                                        if (v224.m256i_i32[6] >= v184) {
                                            // goto LABEL_215;
                                        }
                                        if (v224.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v185 = GetPrimitiveArrayCritical(v224.m256i_i64[1], 0);
                                        v224.m256i_i32[4] = *(v185 + v224.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v224.m256i_i64[1], v185, 2);
                                        v224.m256i_i64[3] = 3;
                                        v224.m256i_i64[1] = ((long)v224.m256i_u8[16]) << 40;
                                        v224.m256i_i64[2] = v224.m256i_i64[1];
                                        v186 = v224.m256i_i64[1].length;
                                        if (v224.m256i_i32[6] >= v186) {
                                            // goto LABEL_215;
                                        }
                                        if (v224.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v187 = GetPrimitiveArrayCritical(v224.m256i_i64[1], 0);
                                        v224.m256i_i32[4] = *(v187 + v224.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v224.m256i_i64[1], v187, 2);
                                        v224.m256i_i64[3] = 4;
                                        v224.m256i_i64[1] = ((long)v224.m256i_u8[16]) << 32;
                                        v224.m256i_i64[2] = v224.m256i_i64[1];
                                        v188 = v224.m256i_i64[1].length;
                                        if (v224.m256i_i32[6] >= v188) {
                                            // goto LABEL_215;
                                        }
                                        if (v224.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v189 = GetPrimitiveArrayCritical(v224.m256i_i64[1], 0);
                                        v224.m256i_i32[4] = *(v189 + v224.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v224.m256i_i64[1], v189, 2);
                                        v224.m256i_i64[3] = 5;
                                        v224.m256i_i64[1] = (int)(v224.m256i_i32[4] << 24);
                                        v224.m256i_i64[2] = v224.m256i_i64[1];
                                        v190 = v224.m256i_i64[1].length;
                                        if (v224.m256i_i32[6] >= v190) {
                                            // goto LABEL_215;
                                        }
                                        if (v224.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v191 = GetPrimitiveArrayCritical(v224.m256i_i64[1], 0);
                                        v224.m256i_i32[4] = *(v191 + v224.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v224.m256i_i64[1], v191, 2);
                                        v224.m256i_i64[3] = 6;
                                        v224.m256i_i64[1] = v224.m256i_u8[16] << 16;
                                        v224.m256i_i64[2] = v224.m256i_i64[1];
                                        v192 = v224.m256i_i64[1].length;
                                        if (v224.m256i_i32[6] >= v192) {
                                            // goto LABEL_215;
                                        }
                                        if (v224.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v193 = GetPrimitiveArrayCritical(v224.m256i_i64[1], 0);
                                        v224.m256i_i32[4] = *(v193 + v224.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v224.m256i_i64[1], v193, 2);
                                        v224.m256i_i64[3] = 7;
                                        v224.m256i_i64[1] = (int)(v224.m256i_i16[8] << 8);
                                        v224.m256i_i64[2] = v224.m256i_i64[1];
                                        v194 = v224.m256i_i64[1].length;
                                        if ((v224.m256i_i32[6] >= v194) || (v224.m256i_i32[6] < 0)) {
                                            // goto LABEL_215;
                                        }
                                        v195 = GetPrimitiveArrayCritical(v224.m256i_i64[1], 0);
                                        v224.m256i_i32[4] = *(v195 + v224.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v224.m256i_i64[1], v195, 2);
                                        v224.m256i_i64[3] = 255;
                                        v224.m256i_i64[1] = v224.m256i_u8[16];
                                        *(v224.m256i_u64[1]) = *v224.m256i_i8;
                                        v224.m256i_i64[0] = v224.m256i_i64[2];
                                        v196 = 0 + 1;
                                        if ((0 + 1) < 0x100) {
        }
                                        if (v123 == 0) {
                                            // goto LABEL_227;
                                        }
                                        if ((((int)v223) >= v123.length) || (((int)v223) < 0)) {
                                            // goto LABEL_215;
                                        }
                                        SetLongArrayRegion(v123, (int)v223, 1, v224.m256i_i64[0]);
                                        v222 = 8;
                                        v223 = v222;
                                        if (8 >= v222) {
                                            jE.b = v123;
                                            v214 = new ConcurrentHashMap();
                                            if (v214 != 0) {
                                                if (v214 == 0) {
                                                    // goto LABEL_227;
                                                }
                                                super.<init>();
                                                jE.c = v214;
                                            }
                                            // goto LABEL_4;
                                        }
                                        if (0 == 255) {
                                        } else {
                                            v204 = 0 + 1;
                                        }
                                        v223 = 8;
                                        v205 = 8 + 8;
                                        v224.m256i_i32[0] = 8 + 8;
                                        v130 = v240 + 1;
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
            // label LABEL_227:
            // label LABEL_228:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
