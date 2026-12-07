package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/uy  (readable: AutoExp)
// module: Auto Exp
public class uy extends xC {

    private bJ k; // La/bJ;
    private aZ O; // La/aZ;
    private static long a; // J
    private static String b; // Ljava/lang/String;
    private static long[] c; // [J
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map f; // Ljava/util/Map;
    private static Object[] g; // [Ljava/lang/Object;
    private static String[] h; // [Ljava/lang/String;

    public uy() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef41b0a0c0  ((La/Y5;)V)
    // lift confidence: low
    public void H(Y5 arg0) {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v23;
            long v24;
            long v30;
            long v31;
            long v35;
            long v38;
            long v39;
            long v45;
            long v46;
            long v50;
            long v52;
            long v58;
            long v59;
            long v61;
            long v63;
            long v65;
            long v71;
            long v72;
            long v76;
            long v78;
            long v80;
            long v81;
            long v84;
            long v87;
            long v89;
            long v93;
            long v97;
            long v99;
            long v102;
            long v104;
            long v110;
            long v112;
            long v118;
            long v119;
            long v123;
            long v125;
            long v127;
            long v128;
            long v134;
            long v136;
            long v140;
            long v144;
            long v146;
            long v149;
            long v151;
            long v157;
            long v159;
            long v160;
            long v166;
            long v167;
            long v171;
            long v173;
            long v175;
            long v181;
            long v189;
            long v195;
            long v198;
            long v200;
            long v206;
            long v208;
            long v214;
            long v215;
            long v219;
            long v221;
            long v223;
            long v225;
            long v232;
            long v240;
            long v248;
            long v250;
            long v256;
            long v258;
            long v259;
            long v260;
            long v262;
            long v263;
            long v265;
            long v267;
            long v272;
            long v273;
            long v277;
            long v278;
            long v281;
            long v283;
            long v290;
            long v295;
            long v304;
            long v306;
            long v312;
            long v314;
            long v315;
            long v322;
            long v324;
            long v330;
            long v332;
            long v338;
            long v342;
            long v344;
            long v350;
            long v353;
            long v354;
            long v356;
            long v359;
            long v364;
            long v365;
            long v369;
            long v371;
            long v373;
            long v380;
            long v385;
            long v394;
            long v396;
            long v402;
            long v404;
            long v411;
            long v416;
            long v422;
            long v425;
            long v427;
            long v433;
            long v435;
            long v437;
            long v444;
            long v449;
            long v455;
            long v459;
            long v461;
            long v467;
            long v469;
            long v471;
            long v477;
            long v482;
            long v488;
            long v491;
            long v493;
            long v499;
            long v501;
            long v504;
            long v506;
            long v513;
            long v518;
            long v527;
            long v529;
            long v535;
            long v537;
            long v542;
            long v543;
            long v548;
            long v550;
            long v557;
            long v562;
            long v570;
            long v572;
            long v578;
            long v580;
            long v585;
            long v586;
            long v589;
            long v591;
            long v593;
            long v600;
            long v605;
            long v614;
            long v616;
            long v620;
            long v622;
            long v627;
            long v628;
            long v631;
            long v633;
            long v635;
            long v642;
            long v647;
            long v656;
            long v658;
            long v662;
            long v664;
            long v669;
            long v670;
            long v673;
            long v675;
            long v677;
            long v684;
            long v689;
            long v697;
            long v699;
            long v703;
            long v705;
            long v710;
            long v711;
            long v714;
            long v716;
            long v718;
            long v725;
            long v733;
            long v743;
            long v745;
            long v749;
            long v751;
            long v756;
            long v757;
            long v761;
            long v768;
            long v770;
            long v777;
            long v785;
            long v794;
            long v796;
            long v802;
            long v804;
            long v809;
            long v810;
            long v814;
            long v820;
            long v822;
            long v829;
            long v834;
            long v842;
            long v844;
            long v850;
            long v852;
            long v857;
            long v858;
            long v862;
            long v868;
            long v871;
            long v873;
            long v874;
            long v881;
            long v883;
            long v889;
            long v891;
            long v897;
            long v900;
            long v902;
            long v908;
            long v910;
            long v916;
            long v917;
            long v922;
            long v923;
            long v927;
            long v929;
            long v936;
            long v941;
            long v950;
            long v952;
            long v958;
            long v960;
            long v965;
            long v966;
            long v973;
            long v975;
            long v980;
            long v981;
            long v983;
            long v1002;
            long v1003;
            long v1004;
            long v1007;
            long v1008;

        v7 = uy.a ^ 0xEEB6C1756D9;
        if (((int)(NativeSupport.raw(9900, v1002))) == 0) {
            v223 = Object.lookup();
            return;
            v225 = new Class[3];
            v225[0] = MethodHandles.Lookup.class;
            v225[1] = String.class;
            v225[2] = MethodType.class;
            v232 = MethodType.methodType();
            v223.findStatic();
            v240 = new Class[2];
            v240[0] = Long.TYPE;
            v240[1] = Long.TYPE;
            v248 = MethodType.methodType();
            v250 = new Object[3];
            v250[0] = v223;
            v250[1] = "T";
            v250[2] = v248;
            v1002 = InternalUtil.invokeMethodHandle();
            v1002 = InternalUtil.spreadOf();
            v256 = NewGlobalRef(v1002);
            v1002 = sub_46EF4360ED20(a1, 9900, v256);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        v1003 = (int)(v19.booleanValue());
        if (((int)(NativeSupport.raw(9901, v1002))) != 0) {
            // goto LABEL_18;
        }
        if (Object.class == 0) {
            // goto LABEL_221;
        }
        if (lookup == 0) {
            // goto LABEL_221;
        }
        v258 = Object.lookup();
        // goto LABEL_221;
        v314 = env;
        if (Class.class == 0) {
            // goto LABEL_295;
        }
        v315 = NativeSupport.raw(a1, 3, Class.class, 0);
        v314 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_295;
        }
        NativeSupport.raw(a1, v315, 0, MethodHandles.Lookup.class);
        v314 = env;
        if (String.class == 0) {
            // goto LABEL_295;
        }
        NativeSupport.raw(a1, v315, 1, String.class);
        v314 = env;
        if (MethodType.class == 0) {
            // goto LABEL_295;
        }
        NativeSupport.raw(a1, v315, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_221;
        }
        v322 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_221;
        }
        // goto LABEL_221;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_221;
        }
        v324 = env;
        if (self.findStatic == 0) {
            v259 = NativeSupport.raw(a1);
            // goto LABEL_222;
        }
        NativeSupport.raw(a1, aBxes);
        v258.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_221;
        }
        if (Boolean.class == 0) {
            // goto LABEL_221;
        }
        v330 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_306;
        }
        v1007 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v314 = env;
        if (Class.class == 0) {
            // goto LABEL_295;
        }
        v332 = NativeSupport.raw(a1, 3, Class.class, 0);
        v314 = env;
        if (Object.class == 0) {
            // goto LABEL_295;
        }
        NativeSupport.raw(a1, v332, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_221;
        }
        v330 = env;
        if (Long.TYPE == 0) {
            // label LABEL_306:
            v259 = NativeSupport.raw(a1);
            // goto LABEL_222;
        }
        v338 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v332[1] = v338;
        v332[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_221;
        }
        v342 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_221;
        }
        v314 = env;
        if (Object.class == 0) {
            // label LABEL_295:
            v259 = NativeSupport.raw(a1);
            // goto LABEL_222;
        }
        v344 = NativeSupport.raw(a1, 3, Object.class, 0, v332, v322);
        v344[0] = v258;
        v344[1] = "\u00f6";
        v344[2] = v342;
        if (InternalUtil.class == 0) {
            // goto LABEL_221;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_221;
        }
        v1002 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_221;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_221;
        }
        v1002 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_221;
        }
        v350 = NewGlobalRef(v1002);
        v1002 = sub_46EF4360ED20(a1, 9901, v350);
        // label LABEL_18:
        v23 = env;
        if (Object.class == 0) {
            v263 = NativeSupport.raw(a1);
            // goto LABEL_227;
        }
        v24 = NativeSupport.raw(a1, 3, Object.class, 0);
        v24[0] = self;
        if (Long.class == 0) {
            // goto LABEL_225;
        }
        if (Long.class == 0) {
            // goto LABEL_225;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_225;
        }
        v30 = Long.valueOf();
        v24[1] = v30;
        if (NativeSupport.hasException()) {
            // goto LABEL_221;
        }
        v31 = Long.valueOf();
        v24[2] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_221;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_225;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_225;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_225;
        }
        v35 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_221:
            v259 = NativeSupport.exceptionOccurred();
            // label LABEL_222:
            v262 = env;
            if (Pl.class == 0) {
                // goto LABEL_874;
            }
            if ((NativeSupport.raw(a1, v259, Pl.class)) == 0) {
                // goto LABEL_875;
            }
            // goto LABEL_229;
        }
        // label LABEL_225:
        v263 = NativeSupport.exceptionOccurred();
        // label LABEL_227:
        v265 = env;
        if (Pl.class == 0) {
            // goto LABEL_826;
        }
        if ((NativeSupport.raw(a1, v263, Pl.class)) == 0) {
            // goto LABEL_827;
        }
        // label LABEL_229:
        if (((int)(NativeSupport.raw(9902, v1002))) == 0) {
            v281 = Object.lookup();
            return;
            v283 = new Class[3];
            v283[0] = MethodHandles.Lookup.class;
            v283[1] = String.class;
            v283[2] = MethodType.class;
            v290 = MethodType.methodType();
            return;
            v281.findStatic();
            return;
            v295 = new Class[3];
            v295[0] = Object.class;
            v295[1] = Long.TYPE;
            v295[2] = Long.TYPE;
            v304 = MethodType.methodType();
            v306 = new Object[3];
            v306[0] = v281;
            v306[1] = "T";
            v306[2] = v304;
            v1002 = InternalUtil.invokeMethodHandle();
            v1002 = InternalUtil.spreadOf();
            v312 = NewGlobalRef(v1002);
            v1002 = sub_46EF4360ED20(a1, 9902, v312);
        }
        v267 = new Object[3];
        v267[0] = v263;
        v272 = Long.valueOf();
        v267[1] = v272;
        v273 = Long.valueOf();
        v267[2] = v273;
        v277 = InternalUtil.invokeSpread();
        if (v277 == 0) {
            // goto LABEL_298;
        }
        // label LABEL_240:
        v278 = env;
        // label LABEL_828:
        NativeSupport.raw(a1);
        return;
        v1003 = (int)(v35.method());
        if (NativeSupport.hasException()) {
            // goto LABEL_221;
        }
        if (((int)v1003) == 0) {
            return;
        }
        if (((int)(NativeSupport.raw(9903, v1002))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_302;
            }
            if (lookup == 0) {
                // goto LABEL_302;
            }
            v353 = Object.lookup();
            // goto LABEL_302;
            v80 = env;
            if (Class.class == 0) {
                // goto LABEL_432;
            }
            v404 = NativeSupport.raw(a1, 3, Class.class, 0);
            v80 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_432;
            }
            NativeSupport.raw(a1, v404, 0, MethodHandles.Lookup.class);
            v80 = env;
            if (String.class == 0) {
                // goto LABEL_432;
            }
            NativeSupport.raw(a1, v404, 1, String.class);
            v80 = env;
            if (MethodType.class == 0) {
                // goto LABEL_432;
            }
            NativeSupport.raw(a1, v404, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_302;
            }
            v411 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_302;
            }
            // goto LABEL_302;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_302;
            }
            v89 = env;
            if (self.findStatic == 0) {
                // goto LABEL_433;
            }
            v980 = NativeSupport.raw(a1, aBxes);
            v1007 = v353.findStatic();
            // goto LABEL_302;
            v80 = env;
            if (Class.class == 0) {
                // goto LABEL_432;
            }
            v416 = NativeSupport.raw(a1, 2, Class.class, 0, v980, v411, MethodHandles.Lookup.class, v1002);
            if (Long.class == 0) {
                // goto LABEL_302;
            }
            v97 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_434;
            }
            v422 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v416[0] = v422;
            v416[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_302;
            }
            v425 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_302;
            }
            v80 = env;
            if (Object.class == 0) {
                // goto LABEL_432;
            }
            v427 = NativeSupport.raw(a1, 3, Object.class, 0, v416);
            v427[0] = v353;
            v427[1] = "T";
            v427[2] = v425;
            if (InternalUtil.class == 0) {
                // goto LABEL_302;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_302;
            }
            v1002 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_302;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_302;
            }
            v1002 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_302;
            }
            v433 = NewGlobalRef(v1002);
            v1002 = sub_46EF4360ED20(a1, 9903, v433);
        }
        v38 = env;
        if (Object.class == 0) {
            // goto LABEL_308;
        }
        v39 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_307;
        }
        if (Long.class == 0) {
            // goto LABEL_307;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_307;
        }
        v45 = Long.valueOf();
        v39[0] = v45;
        if (NativeSupport.hasException()) {
            // goto LABEL_302;
        }
        v46 = Long.valueOf();
        v39[1] = v46;
        if (NativeSupport.hasException()) {
            // goto LABEL_302;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_307;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_307;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_307;
        }
        v50 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_302;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_302;
        }
        if (((int)(NativeSupport.raw(9904, v1002))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_302;
            }
            if (lookup == 0) {
                // goto LABEL_302;
            }
            v435 = Object.lookup();
            // goto LABEL_302;
            v80 = env;
            if (Class.class == 0) {
                // goto LABEL_432;
            }
            v437 = NativeSupport.raw(a1, 3, Class.class, 0);
            v80 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_432;
            }
            NativeSupport.raw(a1, v437, 0, MethodHandles.Lookup.class);
            v80 = env;
            if (String.class == 0) {
                // goto LABEL_432;
            }
            NativeSupport.raw(a1, v437, 1, String.class);
            v80 = env;
            if (MethodType.class == 0) {
                // goto LABEL_432;
            }
            NativeSupport.raw(a1, v437, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_302;
            }
            v444 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_302;
            }
            // goto LABEL_302;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_302;
            }
            v89 = env;
            if (self.findStatic == 0) {
                // goto LABEL_433;
            }
            v981 = NativeSupport.raw(a1, aBxes);
            v1007 = v435.findStatic();
            // goto LABEL_302;
            v80 = env;
            if (Class.class == 0) {
                // goto LABEL_432;
            }
            v449 = NativeSupport.raw(a1, 3, Class.class, 0, v981, v444, MethodHandles.Lookup.class);
            v80 = env;
            if (Object.class == 0) {
                // goto LABEL_432;
            }
            NativeSupport.raw(a1, v449, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_302;
            }
            v97 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_434;
            }
            v455 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v449[1] = v455;
            v449[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_302;
            }
            v459 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_302;
            }
            v80 = env;
            if (Object.class == 0) {
                // goto LABEL_432;
            }
            v461 = NativeSupport.raw(a1, 3, Object.class, 0, v449);
            v461[0] = v435;
            v461[1] = "\u00f6";
            v461[2] = v459;
            if (InternalUtil.class == 0) {
                // goto LABEL_302;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_302;
            }
            v1002 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_302;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_302;
            }
            v1002 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_302;
            }
            v467 = NewGlobalRef(v1002);
            v1002 = sub_46EF4360ED20(a1, 9904, v467);
        }
        v38 = env;
        if (Object.class == 0) {
            // goto LABEL_308;
        }
        v52 = NativeSupport.raw(a1, 3, Object.class, 0, v39);
        v52[0] = v50;
        if (Long.class == 0) {
            // goto LABEL_307;
        }
        if (Long.class == 0) {
            // goto LABEL_307;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_307;
        }
        v58 = Long.valueOf();
        v52[1] = v58;
        if (NativeSupport.hasException()) {
            // goto LABEL_302;
        }
        v59 = Long.valueOf();
        v52[2] = v59;
        if (NativeSupport.hasException()) {
            // goto LABEL_302;
        }
        // label LABEL_307:
        v356 = NativeSupport.exceptionOccurred();
        // label LABEL_309:
        v265 = env;
        if (Pl.class == 0) {
            // goto LABEL_826;
        }
        if ((NativeSupport.raw(a1, v356, Pl.class)) == 0) {
            // goto LABEL_827;
        }
        // label LABEL_311:
        if (((int)(NativeSupport.raw(9908, v1002))) == 0) {
            v371 = Object.lookup();
            return;
            v373 = new Class[3];
            v373[0] = MethodHandles.Lookup.class;
            v373[1] = String.class;
            v373[2] = MethodType.class;
            v380 = MethodType.methodType();
            return;
            v371.findStatic();
            return;
            v385 = new Class[3];
            v385[0] = Object.class;
            v385[1] = Long.TYPE;
            v385[2] = Long.TYPE;
            v394 = MethodType.methodType();
            v396 = new Object[3];
            v396[0] = v371;
            v396[1] = "T";
            v396[2] = v394;
            v1002 = InternalUtil.invokeMethodHandle();
            v1002 = InternalUtil.spreadOf();
            v402 = NewGlobalRef(v1002);
            v1002 = sub_46EF4360ED20(a1, 9908, v402);
        }
        v359 = new Object[3];
        v359[0] = v356;
        v364 = Long.valueOf();
        v359[1] = v364;
        v365 = Long.valueOf();
        v359[2] = v365;
        v369 = InternalUtil.invokeSpread();
        // label LABEL_320:
        if (v369 == 0) {
            // label LABEL_322:
            // label LABEL_298:
            return;
        }
        // goto LABEL_240;
        v63 = v61.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_302;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_302;
        }
        if (((int)(NativeSupport.raw(9905, v1002))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_302;
            }
            if (lookup == 0) {
                // goto LABEL_302;
            }
            v469 = Object.lookup();
            // goto LABEL_302;
            v80 = env;
            if (Class.class == 0) {
                // goto LABEL_432;
            }
            v471 = NativeSupport.raw(a1, 3, Class.class, 0);
            v80 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_432;
            }
            NativeSupport.raw(a1, v471, 0, MethodHandles.Lookup.class);
            v80 = env;
            if (String.class == 0) {
                // goto LABEL_432;
            }
            NativeSupport.raw(a1, v471, 1, String.class);
            v80 = env;
            if (MethodType.class == 0) {
                // goto LABEL_432;
            }
            NativeSupport.raw(a1, v471, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_302;
            }
            v477 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_302;
            }
            // goto LABEL_302;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_302;
            }
            v89 = env;
            if (self.findStatic == 0) {
                // goto LABEL_433;
            }
            v983 = NativeSupport.raw(a1, aBxes);
            v1007 = v469.findStatic();
            // goto LABEL_302;
            v80 = env;
            if (Class.class == 0) {
                // goto LABEL_432;
            }
            v482 = NativeSupport.raw(a1, 3, Class.class, 0, v983, v477, MethodHandles.Lookup.class);
            v80 = env;
            if (Object.class == 0) {
                // goto LABEL_432;
            }
            NativeSupport.raw(a1, v482, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_302;
            }
            v97 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_434;
            }
            v488 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v482[1] = v488;
            v482[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_302;
            }
            v491 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_302;
            }
            v80 = env;
            if (Object.class == 0) {
                // goto LABEL_432;
            }
            v493 = NativeSupport.raw(a1, 3, Object.class, 0, v482);
            v493[0] = v469;
            v493[1] = "\u00f6";
            v493[2] = v491;
            if (InternalUtil.class == 0) {
                // goto LABEL_302;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_302;
            }
            v1002 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_302;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_302;
            }
            v1002 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_302;
            }
            v499 = NewGlobalRef(v1002);
            v1002 = sub_46EF4360ED20(a1, 9905, v499);
        }
        v38 = env;
        if (Object.class == 0) {
            // label LABEL_308:
            v356 = NativeSupport.raw(a1);
            // goto LABEL_309;
        }
        v65 = NativeSupport.raw(a1, 3, Object.class, 0, v52);
        v65[0] = v63;
        if (Long.class == 0) {
            // goto LABEL_307;
        }
        if (Long.class == 0) {
            // goto LABEL_307;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_307;
        }
        v71 = Long.valueOf();
        v65[1] = v71;
        if (NativeSupport.hasException()) {
            // goto LABEL_302;
        }
        v72 = Long.valueOf();
        v65[2] = v72;
        if (NativeSupport.hasException()) {
            // goto LABEL_302;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_307;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_307;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_307;
        }
        v76 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_302;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_302;
        }
        if (((int)(NativeSupport.raw(9906, v1002))) != 0) {
            // goto LABEL_96;
        }
        if (Object.class == 0) {
            // goto LABEL_302;
        }
        if (lookup == 0) {
            // goto LABEL_302;
        }
        v78 = Object.lookup();
        // goto LABEL_302;
        v80 = env;
        if (Class.class == 0) {
            // goto LABEL_432;
        }
        v81 = NativeSupport.raw(a1, 3, Class.class, 0);
        v80 = env;
        // label LABEL_432:
        v354 = NativeSupport.raw(a1);
        // goto LABEL_303;
        NativeSupport.raw(a1, v81, 2, v84);
        if (methodType == 0) {
            // goto LABEL_302;
        }
        v87 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_302;
        }
        // goto LABEL_302;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_302;
        }
        v89 = env;
        if (self.findStatic == 0) {
            // label LABEL_433:
            v354 = NativeSupport.raw(a1);
            // goto LABEL_303;
        }
        v973 = NativeSupport.raw(a1, aBxes);
        v1007 = v78.findStatic();
        // goto LABEL_302;
        v80 = env;
        if (Class.class == 0) {
            // goto LABEL_432;
        }
        v93 = NativeSupport.raw(a1, 2, Class.class, 0, v973, v87, MethodHandles.Lookup.class);
        if (Long.class == 0) {
            // label LABEL_302:
            v354 = NativeSupport.exceptionOccurred();
            // label LABEL_303:
            v262 = env;
            if (Pl.class == 0) {
                // goto LABEL_874;
            }
            if ((NativeSupport.raw(a1, v354, Pl.class)) == 0) {
                // goto LABEL_875;
            }
            // goto LABEL_311;
        }
        v97 = env;
        if (Long.TYPE == 0) {
            // label LABEL_434:
            v354 = NativeSupport.raw(a1);
            // goto LABEL_303;
        }
        v99 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v93[0] = v99;
        v93[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_302;
        }
        v102 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_302;
        }
        v80 = env;
        if (Object.class == 0) {
            // goto LABEL_432;
        }
        v104 = NativeSupport.raw(a1, 3, Object.class, 0, v93);
        v104[0] = v78;
        v104[1] = "Q";
        v104[2] = v102;
        if (InternalUtil.class == 0) {
            // goto LABEL_302;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_302;
        }
        v1002 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_302;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_302;
        }
        v1002 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_302;
        }
        v110 = NewGlobalRef(v1002);
        v1002 = sub_46EF4360ED20(a1, 9906, v110);
        // label LABEL_96:
        v38 = env;
        if (Object.class == 0) {
            // goto LABEL_308;
        }
        v112 = NativeSupport.raw(a1, 2, Object.class, 0, v65);
        if (Long.class == 0) {
            // goto LABEL_307;
        }
        if (Long.class == 0) {
            // goto LABEL_307;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_307;
        }
        v118 = Long.valueOf();
        v112[0] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_302;
        }
        v119 = Long.valueOf();
        v112[1] = v119;
        if (NativeSupport.hasException()) {
            // goto LABEL_302;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_307;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_307;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_307;
        }
        v123 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_302;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_302;
        }
        if (v76 != v123) {
            return;
        }
        if (((int)(NativeSupport.raw(9910, v1002))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_190;
            }
            if (lookup == 0) {
                // goto LABEL_190;
            }
            v125 = Object.lookup();
            // goto LABEL_190;
            v127 = env;
            if (Class.class == 0) {
                // goto LABEL_437;
            }
            v128 = NativeSupport.raw(a1, 3, Class.class, 0);
            v127 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_437;
            }
            NativeSupport.raw(a1, v128, 0, MethodHandles.Lookup.class);
            v127 = env;
            if (String.class == 0) {
                // goto LABEL_437;
            }
            NativeSupport.raw(a1, v128, 1, String.class);
            v127 = env;
            if (MethodType.class == 0) {
                // goto LABEL_437;
            }
            NativeSupport.raw(a1, v128, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_190;
            }
            v134 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_190;
            }
            // goto LABEL_190;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_190;
            }
            v136 = env;
            if (self.findStatic == 0) {
                // goto LABEL_435;
            }
            v975 = NativeSupport.raw(a1, aBxes);
            v1007 = v125.findStatic();
            // goto LABEL_190;
            v127 = env;
            if (Class.class == 0) {
                // goto LABEL_437;
            }
            v140 = NativeSupport.raw(a1, 2, Class.class, 0, v975, v134, MethodHandles.Lookup.class);
            if (Long.class == 0) {
                // goto LABEL_190;
            }
            v144 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_436;
            }
            v146 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v140[0] = v146;
            v140[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_190;
            }
            v149 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_190;
            }
            v127 = env;
            if (Object.class == 0) {
                // goto LABEL_437;
            }
            v151 = NativeSupport.raw(a1, 3, Object.class, 0, v140);
            v151[0] = v125;
            v151[1] = "Q";
            v151[2] = v149;
            if (InternalUtil.class == 0) {
                // goto LABEL_190;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_190;
            }
            v1002 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_190;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_190;
            }
            v1002 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_190;
            }
            v157 = NewGlobalRef(v1002);
            v1002 = sub_46EF4360ED20(a1, 9910, v157);
        }
        v159 = env;
        if (Object.class == 0) {
            // label LABEL_442:
            v501 = NativeSupport.raw(a1);
            // goto LABEL_444;
        }
        v160 = NativeSupport.raw(a1, 2, Object.class, 0, v112);
        if (Long.class == 0) {
            // goto LABEL_443;
        }
        if (Long.class == 0) {
            // goto LABEL_443;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_443;
        }
        v166 = Long.valueOf();
        v160[0] = v166;
        if (NativeSupport.hasException()) {
            // goto LABEL_190;
        }
        v167 = Long.valueOf();
        v160[1] = v167;
        if (NativeSupport.hasException()) {
            // goto LABEL_190;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_443;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_443;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_443;
        }
        v171 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_190;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_190;
        }
        if (((int)(NativeSupport.raw(9912, v1002))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_190;
            }
            if (lookup == 0) {
                // goto LABEL_190;
            }
            v173 = Object.lookup();
            // goto LABEL_190;
            v127 = env;
            if (Class.class == 0) {
                // goto LABEL_437;
            }
            v175 = NativeSupport.raw(a1, 3, Class.class, 0);
            v127 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_437;
            }
            NativeSupport.raw(a1, v175, 0, MethodHandles.Lookup.class);
            v127 = env;
            if (String.class == 0) {
                // goto LABEL_437;
            }
            NativeSupport.raw(a1, v175, 1, String.class);
            v127 = env;
            if (MethodType.class == 0) {
                // goto LABEL_437;
            }
            NativeSupport.raw(a1, v175, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_190;
            }
            v181 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_190;
            }
            // goto LABEL_190;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_190;
            }
            v136 = env;
            NativeSupport.raw(a1, aBxes);
            v1007 = v173.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_190;
            }
            if (Boolean.class == 0) {
                // goto LABEL_190;
            }
            v144 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_436;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v127 = env;
            v189 = NativeSupport.raw(a1, 3, Class.class, 0);
            v127 = env;
            NativeSupport.raw(a1, v189, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_190;
            }
            v144 = env;
            v195 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v189[1] = v195;
            v189[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_190;
            }
            v198 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_190;
            }
            v127 = env;
            v200 = NativeSupport.raw(a1, 3, Object.class, 0, v189, v181);
            v200[0] = v173;
            v200[1] = "T";
            v200[2] = v198;
            if (InternalUtil.class == 0) {
                // goto LABEL_190;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_190;
            }
            v1002 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_190;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_190;
            }
            v1002 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_190;
            }
            v206 = NewGlobalRef(v1002);
            v1002 = sub_46EF4360ED20(a1, 9912, v206);
            // goto LABEL_177;
            // goto LABEL_437;
            // label LABEL_436:
            v221 = NativeSupport.raw(a1);
            // goto LABEL_438;
            // label LABEL_437:
            v221 = NativeSupport.raw(a1);
            // label LABEL_438:
            v262 = env;
            if ((NativeSupport.raw(a1, v221, Pl.class)) == 0) {
                // goto LABEL_875;
            }
            // goto LABEL_446;
            // goto LABEL_874;
            // label LABEL_435:
            v221 = NativeSupport.raw(a1);
            // goto LABEL_438;
        }
        // label LABEL_177:
        v159 = env;
        if (Object.class == 0) {
            // goto LABEL_442;
        }
        v208 = NativeSupport.raw(a1, 3, Object.class, 0, v160);
        v208[0] = v171;
        if (Long.class == 0) {
            // goto LABEL_443;
        }
        if (Long.class == 0) {
            // goto LABEL_443;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_443;
        }
        v214 = Long.valueOf();
        v208[1] = v214;
        if (NativeSupport.hasException()) {
            // goto LABEL_190;
        }
        v215 = Long.valueOf();
        v208[2] = v215;
        if (NativeSupport.hasException()) {
            // goto LABEL_190;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_443;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_443;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_443;
        }
        v219 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_190:
            v221 = NativeSupport.exceptionOccurred();
            // goto LABEL_438;
        }
        // label LABEL_443:
        v501 = NativeSupport.exceptionOccurred();
        // label LABEL_444:
        v265 = env;
        if ((NativeSupport.raw(a1, v501, Pl.class)) != 0) {
            // label LABEL_446:
            if (((int)(NativeSupport.raw(9913, v1002))) == 0) {
                v504 = Object.lookup();
                return;
                v506 = new Class[3];
                v506[0] = MethodHandles.Lookup.class;
                v506[1] = String.class;
                v506[2] = MethodType.class;
                v513 = MethodType.methodType();
                return;
                v504.findStatic();
                return;
                v518 = new Class[3];
                v518[0] = Object.class;
                v518[1] = Long.TYPE;
                v518[2] = Long.TYPE;
                v527 = MethodType.methodType();
                v529 = new Object[3];
                v529[0] = v504;
                v529[1] = "T";
                v529[2] = v527;
                v1002 = InternalUtil.invokeMethodHandle();
                v1002 = InternalUtil.spreadOf();
                v535 = NewGlobalRef(v1002);
                v1002 = sub_46EF4360ED20(a1, 9913, v535);
            }
            v537 = new Object[3];
            v537[0] = v501;
            v542 = Long.valueOf();
            v537[1] = v542;
            v543 = Long.valueOf();
            v537[2] = v543;
            v369 = InternalUtil.invokeSpread();
            // goto LABEL_320;
        }
        // goto LABEL_827;
        // label LABEL_826:
        NativeSupport.raw(a1);
        // goto LABEL_827;
        v1003 = (int)(v219.method());
        if (NativeSupport.hasException()) {
            // goto LABEL_190;
        }
        if (v1003 != 0) {
            v1004 = v1003;
            // goto LABEL_775;
        }
        if (((int)v1003) == 0) {
            return;
        }
        if (((int)(NativeSupport.raw(9914, v1002))) == 0) {
            v548 = Object.lookup();
            return;
            v550 = new Class[3];
            v550[0] = MethodHandles.Lookup.class;
            v550[1] = String.class;
            v550[2] = MethodType.class;
            v557 = MethodType.methodType();
            return;
            v1007 = v548.findStatic();
            return;
            v562 = new Class[2];
            v562[0] = Long.TYPE;
            v562[1] = Long.TYPE;
            v570 = MethodType.methodType();
            v572 = new Object[3];
            v572[0] = v548;
            v572[1] = "Q";
            v572[2] = v570;
            v1002 = InternalUtil.invokeMethodHandle();
            v1002 = InternalUtil.spreadOf();
            v578 = NewGlobalRef(v1002);
            v1002 = sub_46EF4360ED20(a1, 9914, v578);
        }
        v580 = new Object[2];
        v585 = Long.valueOf();
        v580[0] = v585;
        v586 = Long.valueOf();
        v580[1] = v586;
        v589 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(9915, v1002))) == 0) {
            v591 = Object.lookup();
            return;
            v593 = new Class[3];
            v593[0] = MethodHandles.Lookup.class;
            v593[1] = String.class;
            v593[2] = MethodType.class;
            v600 = MethodType.methodType();
            return;
            v1008 = v591.findStatic();
            return;
            v605 = new Class[3];
            v605[0] = Object.class;
            v605[1] = Long.TYPE;
            v605[2] = Long.TYPE;
            v614 = MethodType.methodType();
            v616 = new Object[3];
            v616[0] = v591;
            v616[1] = "\u00f6";
            v616[2] = v614;
            v1002 = InternalUtil.invokeMethodHandle();
            v1002 = InternalUtil.spreadOf();
            v620 = NewGlobalRef(v1002);
            v1002 = sub_46EF4360ED20(a1, 9915, v620);
        }
        v622 = new Object[3];
        v622[0] = v589;
        v627 = Long.valueOf();
        v622[1] = v627;
        v628 = Long.valueOf();
        v622[2] = v628;
        v631 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(9916, v1002))) == 0) {
            v633 = Object.lookup();
            return;
            v635 = new Class[3];
            v635[0] = MethodHandles.Lookup.class;
            v635[1] = String.class;
            v635[2] = MethodType.class;
            v642 = MethodType.methodType();
            return;
            v1008 = v633.findStatic();
            return;
            v647 = new Class[3];
            v647[0] = Object.class;
            v647[1] = Long.TYPE;
            v647[2] = Long.TYPE;
            v656 = MethodType.methodType();
            v658 = new Object[3];
            v658[0] = v633;
            v658[1] = "\u00f6";
            v658[2] = v656;
            v1002 = InternalUtil.invokeMethodHandle();
            v1002 = InternalUtil.spreadOf();
            v662 = NewGlobalRef(v1002);
            v1002 = sub_46EF4360ED20(a1, 9916, v662);
        }
        v664 = new Object[3];
        v664[0] = v631;
        v669 = Long.valueOf();
        v664[1] = v669;
        v670 = Long.valueOf();
        v664[2] = v670;
        v673 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(9917, v1002))) == 0) {
            v675 = Object.lookup();
            return;
            v677 = new Class[3];
            v677[0] = MethodHandles.Lookup.class;
            v677[1] = String.class;
            v677[2] = MethodType.class;
            v684 = MethodType.methodType();
            return;
            v1008 = v675.findStatic();
            return;
            v689 = new Class[2];
            v689[0] = Long.TYPE;
            v689[1] = Long.TYPE;
            v697 = MethodType.methodType();
            v699 = new Object[3];
            v699[0] = v675;
            v699[1] = "Q";
            v699[2] = v697;
            v1002 = InternalUtil.invokeMethodHandle();
            v1002 = InternalUtil.spreadOf();
            v703 = NewGlobalRef(v1002);
            v1002 = sub_46EF4360ED20(a1, 9917, v703);
        }
        v705 = new Object[2];
        v710 = Long.valueOf();
        v705[0] = v710;
        v711 = Long.valueOf();
        v705[1] = v711;
        v714 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(9918, v1002))) == 0) {
            v716 = Object.lookup();
            return;
            v718 = new Class[3];
            v718[0] = MethodHandles.Lookup.class;
            v718[1] = String.class;
            v718[2] = MethodType.class;
            v725 = MethodType.methodType();
            return;
            v1008 = v716.findStatic();
            v733 = new Class[4];
            v733[0] = Object.class;
            v733[1] = Object.class;
            v733[2] = Long.TYPE;
            v733[3] = Long.TYPE;
            v743 = MethodType.methodType();
            v745 = new Object[3];
            v745[0] = v716;
            v745[1] = "\u00f6";
            v745[2] = v743;
            v1002 = InternalUtil.invokeMethodHandle();
            v1002 = InternalUtil.spreadOf();
            v749 = NewGlobalRef(v1002);
            v1002 = sub_46EF4360ED20(a1, 9918, v749);
        }
        v751 = new Object[4];
        v751[0] = v673;
        v751[1] = v714;
        v756 = Long.valueOf();
        v751[2] = v756;
        v757 = Long.valueOf();
        v751[3] = v757;
        v761 = InternalUtil.invokeSpread();
        v1003 = (int)(v761.booleanValue());
        v1004 = 0;
        if (((int)v1003) != 0) {
            if (((int)(NativeSupport.raw(9920, v1002))) == 0) {
                v768 = Object.lookup();
                return;
                v770 = new Class[3];
                v770[0] = MethodHandles.Lookup.class;
                v770[1] = String.class;
                v770[2] = MethodType.class;
                v777 = MethodType.methodType();
                return;
                v1007 = v768.findStatic();
                v785 = new Class[3];
                v785[0] = Object.class;
                v785[1] = Long.TYPE;
                v785[2] = Long.TYPE;
                v794 = MethodType.methodType();
                v796 = new Object[3];
                v796[0] = v768;
                v796[1] = "\u00f6";
                v796[2] = v794;
                v1002 = InternalUtil.invokeMethodHandle();
                v1002 = InternalUtil.spreadOf();
                v802 = NewGlobalRef(v1002);
                v1002 = sub_46EF4360ED20(a1, 9920, v802);
            }
            v804 = new Object[3];
            v804[0] = self.k;
            v809 = Long.valueOf();
            v804[1] = v809;
            v810 = Long.valueOf();
            v804[2] = v810;
            v814 = InternalUtil.invokeSpread();
            v1004 = v814.intValue();
            v1004 = (int)v1004;
            v1003 = aD.h(self.O);
            return;
            if (((int)(NativeSupport.raw(9922, v1002))) == 0) {
                v820 = Object.lookup();
                return;
                v822 = new Class[3];
                v822[0] = MethodHandles.Lookup.class;
                v822[1] = String.class;
                v822[2] = MethodType.class;
                v829 = MethodType.methodType();
                return;
                v1007 = v820.findStatic();
                return;
                v834 = new Class[2];
                v834[0] = Long.TYPE;
                v834[1] = Long.TYPE;
                v842 = MethodType.methodType();
                v844 = new Object[3];
                v844[0] = v820;
                v844[1] = "T";
                v844[2] = v842;
                v1002 = InternalUtil.invokeMethodHandle();
                v1002 = InternalUtil.spreadOf();
                v850 = NewGlobalRef(v1002);
                v1002 = sub_46EF4360ED20(a1, 9922, v850);
            }
            v852 = new Object[2];
            v857 = Long.valueOf();
            v852[0] = v857;
            v858 = Long.valueOf();
            v852[1] = v858;
            v862 = InternalUtil.invokeSpread();
            if (v862 == 0) {
                // goto LABEL_322;
            }
            v1003 = v862.W(&Lf.A);
            // label LABEL_775:
            if (((int)v1003) == 0) {
                return;
            }
            // goto LABEL_779;
            v868 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_833;
            }
            // label LABEL_779:
            if (((int)(NativeSupport.raw(9923, v1002))) != 0) {
                // goto LABEL_812;
            }
            v871 = Object.lookup();
            v873 = env;
            if (Class.class == 0) {
                // goto LABEL_831;
            }
            v874 = NativeSupport.raw(a1, 3, Class.class, 0);
            v873 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_831;
            }
            NativeSupport.raw(a1, v874, 0, MethodHandles.Lookup.class);
            v873 = env;
            if (String.class == 0) {
                // goto LABEL_831;
            }
            NativeSupport.raw(a1, v874, 1, String.class);
            v873 = env;
            if (MethodType.class == 0) {
                // goto LABEL_831;
            }
            NativeSupport.raw(a1, v874, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_833;
            }
            v881 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_833;
            }
            // goto LABEL_833;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_833;
            }
            v883 = env;
            if (self.findStatic == 0) {
                v923 = NativeSupport.raw(a1);
                // goto LABEL_834;
            }
            NativeSupport.raw(a1, aBxes);
            v871.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_833;
            }
            if (Void.class == 0) {
                // goto LABEL_833;
            }
            v889 = env;
            if (Void.TYPE == 0) {
                // goto LABEL_830;
            }
            NativeSupport.raw(a1, Void.class, Void.TYPE);
            v873 = env;
            if (Class.class == 0) {
                // goto LABEL_831;
            }
            v891 = NativeSupport.raw(a1, 3, Class.class, 0);
            v873 = env;
            if (Object.class == 0) {
                // goto LABEL_831;
            }
            NativeSupport.raw(a1, v891, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_833;
            }
            v889 = env;
            if (Long.TYPE == 0) {
                // label LABEL_830:
                v923 = NativeSupport.raw(a1);
                // goto LABEL_834;
            }
            v897 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v891[1] = v897;
            v891[2] = Long.TYPE;
            v900 = MethodType.methodType();
            v873 = env;
            if (Object.class == 0) {
                // goto LABEL_831;
            }
            v902 = NativeSupport.raw(a1, 3, Object.class, 0, v891, v881);
            v902[0] = v871;
            v902[1] = "\u00f6";
            v902[2] = v900;
            v1002 = InternalUtil.invokeMethodHandle();
            v1002 = InternalUtil.spreadOf();
            v908 = NewGlobalRef(v1002);
            v1002 = sub_46EF4360ED20(a1, 9923, v908);
            // label LABEL_812:
            v873 = env;
            v910 = NativeSupport.raw(a1, 3, Object.class, 0);
            v910[0] = self.O;
            v916 = Long.valueOf();
            v910[1] = v916;
            v917 = Long.valueOf();
            v910[2] = v917;
            InternalUtil.invokeSpread();
            v922 = env;
            if (NativeSupport.hasException()) {
                v923 = NativeSupport.raw(a1);
                // goto LABEL_834;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                return;
            }
            // goto LABEL_833;
            // label LABEL_831:
            v923 = NativeSupport.raw(a1);
            // goto LABEL_834;
            // label LABEL_833:
            v923 = NativeSupport.exceptionOccurred();
            // label LABEL_834:
            v262 = env;
            if ((NativeSupport.raw(a1, v923, Pl.class)) == 0) {
                // label LABEL_875:
                Throw(v923);
                return;
            }
            // goto LABEL_836;
            // label LABEL_874:
            NativeSupport.raw(a1);
            // goto LABEL_875;
            v260 = NativeSupport.raw(a1);
            v265 = env;
            if ((NativeSupport.raw(a1, v260, Pl.class)) != 0) {
                // label LABEL_836:
                if (((int)(NativeSupport.raw(9925, v1002))) == 0) {
                    v927 = Object.lookup();
                    return;
                    v929 = new Class[3];
                    v929[0] = MethodHandles.Lookup.class;
                    v929[1] = String.class;
                    v929[2] = MethodType.class;
                    v936 = MethodType.methodType();
                    return;
                    v927.findStatic();
                    return;
                    v941 = new Class[3];
                    v941[0] = Object.class;
                    v941[1] = Long.TYPE;
                    v941[2] = Long.TYPE;
                    v950 = MethodType.methodType();
                    v952 = new Object[3];
                    v952[0] = v927;
                    v952[1] = "T";
                    v952[2] = v950;
                    v1002 = InternalUtil.invokeMethodHandle();
                    v1002 = InternalUtil.spreadOf();
                    v958 = NewGlobalRef(v1002);
                    v1002 = sub_46EF4360ED20(a1, 9925, v958);
                }
                v960 = new Object[3];
                v960[0] = v260;
                v965 = Long.valueOf();
                v960[1] = v965;
                v966 = Long.valueOf();
                v960[2] = v966;
                v369 = InternalUtil.invokeSpread();
                // goto LABEL_320;
            }
            // label LABEL_827:
            v278 = env;
            // goto LABEL_828;
            // goto LABEL_826;
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef41b157e0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef41b157f0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef41b160e0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x4EE3;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (uy.d == 0) {
            // goto LABEL_206;
        }
        v158 = uy.d.get(v9);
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
        if (uy.c == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= uy.c.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(uy.c, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(uy.c, v40, 2);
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
        if (uy.f == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = uy.f.get(v158);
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
            if (((int)(NativeSupport.raw(9928, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 9928, v119);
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
            if (((int)(NativeSupport.raw(9929, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 9929, v125);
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
                        if (((int)(NativeSupport.raw(9933, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x790075002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 9933, v155);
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
            if (uy.class == 0) {
                // goto LABEL_185;
            }
            if (uy.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (uy.f == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, uy.class, uy.f);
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
        if (uy.d == 0) {
            // goto LABEL_206;
        }
        v158 = uy.d.putIfAbsent(v9);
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

    // native EA: 0x46ef41b183f0  ((IJIIJ)I)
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

    // native EA: 0x46ef41b184f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = uy.a(v73);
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

    // native EA: 0x46ef41b190f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (uy.class == 0) {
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
        if (((int)(NativeSupport.raw(9930, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 9930, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(9931, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 9931, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(9932, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 9932, v86);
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

    // native EA: 0x46ef41b1a360  ((JJ)I)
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
        if (uy.class == 0) {
            // goto LABEL_138;
        }
        if (uy.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (uy.h == 0) {
            // goto LABEL_135;
        }
        if (v6 >= uy.h.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (uy.h[0] != 0) {
            // goto LABEL_7;
        }
        if (uy.class == 0) {
            // goto LABEL_138;
        }
        if (uy.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (uy.g == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= uy.g.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((uy.g[0] != 0) && ((uy.g[0] instanceof String) != 0)) {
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
                    v62 = ((-15) + ((v5 >> 35) & 0x7F)) + ((((-15) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = uy.g[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (uy.g[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = uy.g[0].toCharArray();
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
                        if (uy.class == 0) {
                            break;
                        }
                        if (uy.h == 0) {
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
                        if (uy.h == 0) {
                            // goto LABEL_135;
                        }
                        uy.h[(int)v6] = v50;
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

    // native EA: 0x46ef41b1b220  (()V)
    // lift confidence: low
    private static void a() {
            long v35;
            long v37;
            long v39;
            long v41;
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
            long v75;
            long v77;
            long v78;
            long v80;
            long v81;
            long v83;
            long v85;
            long v87;
            long v89;
            long v91;
            long v93;
            long v95;
            long v97;
            long v99;
            long v101;
            long v103;
            long v105;
            long v107;
            long v109;
            long v111;
            long v120;
            long v122;
            long v131;
            long v133;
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
            long v157;
            long v159;
            long v161;
            long v163;
            long v165;
            long v167;
            long v169;
            long v171;
            long v173;
            long v175;
            long v177;
            long v179;
            long v181;
            long v183;
            long v185;
            long v187;
            long v189;
            long v191;
            long v193;
            long v195;
            long v197;
            long v199;
            long v201;
            long v203;
            long v205;
            long v207;
            long v209;
            long v211;
            long v213;
            long v215;
            long v217;
            long v219;
            long v221;
            long v223;
            long v225;
            long v227;
            long v229;
            long v231;
            long v233;
            long v235;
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
            Object[] v356 = new Object[3];
            Object[] v358 = new Object[4];
            Object[] v360 = new Object[4];
            Object[] v362 = new Object[5];
            Object[] v365 = new Object[5];
            Object[] v368 = new Object[5];
            Object[] v371 = new Object[5];
            Object[] v374 = new Object[6];
            Object[] v386 = new Object[8];
            Object[] v389 = new Object[8];
            Object[] v392 = new Object[8];
            Object[] v395 = new Object[4];
            Object[] v396 = new Object[4];
            Object[] v397 = new Object[4];
            Object[] v398 = new Object[8];
            Object[] v400 = new Object[8];
            Object[] v402 = new Object[8];
            Object[] v404 = new Object[8];
            Object[] v406 = new Object[6];
            Object[] v407 = new Object[6];
            Object[] v408 = new Object[6];
            Object[] v409 = new Object[6];
            Object[] v410 = new Object[6];
            Object[] v411 = new Object[6];
            Object[] v412 = new Object[6];
            Object[] v413 = new Object[6];
            Object[] v414 = new Object[6];
            Object[] v415 = new Object[6];
            Object[] v416 = new Object[15];

        if (((int)(NativeSupport.raw(9934, v284))) != 0) {
            if (uy.g != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x79005B0069001C);
            v284 = v35.intern();
            v37 = NewGlobalRef(v284);
            v284 = sub_46EF4360ED20(env, 9934, v37);
            if (uy.g != 0) {
                // label LABEL_7:
                uy.g[0] = v284;
                uy.g[1] = Double.TYPE;
                if (((int)(NativeSupport.raw(9935, v283))) != 0) {
                    if (uy.h != 0) {
                        // goto LABEL_17;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v39 = NativeSupport.newString(stack);
                    v283 = v39.intern();
                    v41 = NewGlobalRef(v283);
                    v283 = sub_46EF4360ED20(env, 9935, v41);
                    if (uy.h != 0) {
                        // label LABEL_17:
                        uy.h[1] = v283;
                        if (((int)(NativeSupport.raw(9936, v282))) != 0) {
                        } else {
                            __rdtsc();
                            v42 = NativeSupport.newString(&0x4600660033002C);
                            v282 = v42.intern();
                            v44 = NewGlobalRef(v282);
                            v282 = sub_46EF4360ED20(env, 9936, v44);
                        }
                        uy.g[2] = v282;
                        if (((int)(NativeSupport.raw(9937, v281))) != 0) {
                        } else {
                            __rdtsc();
                            v45 = NativeSupport.newString(&0x3E0042001B0013);
                            v281 = v45.intern();
                            v47 = NewGlobalRef(v281);
                            v281 = sub_46EF4360ED20(env, 9937, v47);
                        }
                        uy.g[3] = v281;
                        if (((int)(NativeSupport.raw(9938, v280))) != 0) {
                        } else {
                            __rdtsc();
                            v48 = NativeSupport.newString(&3473427);
                            v280 = v48.intern();
                            v50 = NewGlobalRef(v280);
                            v280 = sub_46EF4360ED20(env, 9938, v50);
                        }
                        uy.g[4] = v280;
                        if (((int)(NativeSupport.raw(9939, v279))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v51 = NativeSupport.newString(stack);
                            v279 = v51.intern();
                            v53 = NewGlobalRef(v279);
                            v279 = sub_46EF4360ED20(env, 9939, v53);
                        }
                        uy.g[5] = v279;
                        if (((int)(NativeSupport.raw(9940, v278))) != 0) {
                        } else {
                            __rdtsc();
                            v54 = NativeSupport.newString(&0x7200360058007E);
                            v278 = v54.intern();
                            v56 = NewGlobalRef(v278);
                            v278 = sub_46EF4360ED20(env, 9940, v56);
                        }
                        uy.g[6] = v278;
                        if (((int)(NativeSupport.raw(9941, v277))) != 0) {
                        } else {
                            __rdtsc();
                            v57 = NativeSupport.newString(&0x6F004F003E0071);
                            v277 = v57.intern();
                            v59 = NewGlobalRef(v277);
                            v277 = sub_46EF4360ED20(env, 9941, v59);
                        }
                        uy.g[7] = v277;
                        if (((int)(NativeSupport.raw(9942, v276))) != 0) {
                        } else {
                            __rdtsc();
                            v60 = NativeSupport.newString(&0x34006100730079);
                            v276 = v60.intern();
                            v62 = NewGlobalRef(v276);
                            v276 = sub_46EF4360ED20(env, 9942, v62);
                        }
                        uy.g[8] = v276;
                        uy.g[9] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(9943, v275))) != 0) {
                            if (uy.h != 0) {
                                // label LABEL_48:
                                uy.h[9] = v275;
                                if (((int)(NativeSupport.raw(9944, v274))) != 0) {
                                } else {
                                    __rdtsc();
                                    v66 = NativeSupport.newString(&0x37001900110037);
                                    v274 = v66.intern();
                                    v68 = NewGlobalRef(v274);
                                    v274 = sub_46EF4360ED20(env, 9944, v68);
                                }
                                uy.g[10] = v274;
                                if (((int)(NativeSupport.raw(9945, v273))) != 0) {
                                } else {
                                    __rdtsc();
                                    v69 = NativeSupport.newString(&0x4C00330064006A);
                                    v273 = v69.intern();
                                    v71 = NewGlobalRef(v273);
                                    v273 = sub_46EF4360ED20(env, 9945, v71);
                                }
                                uy.g[11] = v273;
                                if (((int)(NativeSupport.raw(9946, v272))) != 0) {
                                } else {
                                    __rdtsc();
                                    v72 = NativeSupport.newString(&0x7500240038001C);
                                    v272 = v72.intern();
                                    v74 = NewGlobalRef(v272);
                                    v272 = sub_46EF4360ED20(env, 9946, v74);
                                }
                                uy.g[12] = v272;
                                if (((int)(NativeSupport.raw(9947, v271))) != 0) {
                                } else {
                                    __rdtsc();
                                    v75 = NativeSupport.newString(&0x25002700270076);
                                    v271 = v75.intern();
                                    v77 = NewGlobalRef(v271);
                                    v271 = sub_46EF4360ED20(env, 9947, v77);
                                }
                                uy.g[13] = v271;
                                if (((int)(NativeSupport.raw(9948, v270))) != 0) {
                                } else {
                                    __rdtsc();
                                    v78 = NativeSupport.newString(&0x3E000B0011001B);
                                    v270 = v78.intern();
                                    v80 = NewGlobalRef(v270);
                                    v270 = sub_46EF4360ED20(env, 9948, v80);
                                }
                                uy.g[14] = v270;
                                if (((int)(NativeSupport.raw(9949, v269))) != 0) {
                                } else {
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&0x4200450057004A);
                                    v269 = v81.intern();
                                    v83 = NewGlobalRef(v269);
                                    v269 = sub_46EF4360ED20(env, 9949, v83);
                                }
                                uy.g[15] = v269;
                                if (((int)(NativeSupport.raw(9950, v268))) != 0) {
                                } else {
                                    __rdtsc();
                                    v85 = NativeSupport.newString(&0x3C003500270003);
                                    v268 = v85.intern();
                                    v87 = NewGlobalRef(v268);
                                    v268 = sub_46EF4360ED20(env, 9950, v87);
                                }
                                uy.g[16] = v268;
                                if (((int)(NativeSupport.raw(9951, v267))) != 0) {
                                } else {
                                    __rdtsc();
                                    v89 = NativeSupport.newString(&0x41003D00050035);
                                    v267 = v89.intern();
                                    v91 = NewGlobalRef(v267);
                                    v267 = sub_46EF4360ED20(env, 9951, v91);
                                }
                                uy.g[17] = v267;
                                if (((int)(NativeSupport.raw(9952, v266))) != 0) {
                                } else {
                                    __rdtsc();
                                    v93 = NativeSupport.newString(&0x1C0002000C0017);
                                    v266 = v93.intern();
                                    v95 = NewGlobalRef(v266);
                                    v266 = sub_46EF4360ED20(env, 9952, v95);
                                }
                                uy.g[18] = v266;
                                if (((int)(NativeSupport.raw(9953, v265))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v97 = NativeSupport.newString(&0x300370064000A);
                                    v265 = v97.intern();
                                    v99 = NewGlobalRef(v265);
                                    v265 = sub_46EF4360ED20(env, 9953, v99);
                                }
                                uy.g[19] = v265;
                                if (((int)(NativeSupport.raw(9954, v264))) != 0) {
                                } else {
                                    __rdtsc();
                                    v101 = NativeSupport.newString(&0x6E001800560072);
                                    v264 = v101.intern();
                                    v103 = NewGlobalRef(v264);
                                    v264 = sub_46EF4360ED20(env, 9954, v103);
                                }
                                uy.g[20] = v264;
                                if (((int)(NativeSupport.raw(9955, v263))) != 0) {
                                } else {
                                    __rdtsc();
                                    v105 = NativeSupport.newString(&0x4E004A004F0065);
                                    v263 = v105.intern();
                                    v107 = NewGlobalRef(v263);
                                    v263 = sub_46EF4360ED20(env, 9955, v107);
                                }
                                uy.g[21] = v263;
                                if (((int)(NativeSupport.raw(9956, v262))) != 0) {
                                } else {
                                    __rdtsc();
                                    v109 = NativeSupport.newString(&0x68001A002B001F);
                                    v262 = v109.intern();
                                    v111 = NewGlobalRef(v262);
                                    v262 = sub_46EF4360ED20(env, 9956, v111);
                                }
                                uy.g[22] = v262;
                                uy.g[23] = Integer.TYPE;
                                if (((int)(NativeSupport.raw(9957, v261))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v120 = NativeSupport.newString(stack);
                                    v261 = v120.intern();
                                    v122 = NewGlobalRef(v261);
                                    v261 = sub_46EF4360ED20(env, 9957, v122);
                                }
                                if (uy.h != 0) {
                                    uy.h[23] = v261;
                                    uy.g[24] = Void.TYPE;
                                    if (((int)(NativeSupport.raw(9958, v260))) == 0) {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v131 = NativeSupport.newString(stack);
                                        v260 = v131.intern();
                                        v133 = NewGlobalRef(v260);
                                        v260 = sub_46EF4360ED20(env, 9958, v133);
                                    }
                                    if (uy.h != 0) {
                                        uy.h[24] = v260;
                                        if (((int)(NativeSupport.raw(9959, v259))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v135 = NativeSupport.newString(stack);
                                            v259 = v135.intern();
                                            v137 = NewGlobalRef(v259);
                                            v259 = sub_46EF4360ED20(env, 9959, v137);
                                        }
                                        uy.g[25] = v259;
                                        if (((int)(NativeSupport.raw(9960, v258))) != 0) {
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
                                            v139 = NativeSupport.newString(stack);
                                            v258 = v139.intern();
                                            v141 = NewGlobalRef(v258);
                                            v258 = sub_46EF4360ED20(env, 9960, v141);
                                        }
                                        uy.g[26] = v258;
                                        if (((int)(NativeSupport.raw(9962, v257))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v143 = NativeSupport.newString(stack);
                                            v257 = v143.intern();
                                            v145 = NewGlobalRef(v257);
                                            v257 = sub_46EF4360ED20(env, 9962, v145);
                                        }
                                        uy.g[27] = v257;
                                        if (((int)(NativeSupport.raw(9963, v256))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v147 = NativeSupport.newString(stack);
                                            v256 = v147.intern();
                                            v149 = NewGlobalRef(v256);
                                            v256 = sub_46EF4360ED20(env, 9963, v149);
                                        }
                                        uy.g[28] = v256;
                                        if (((int)(NativeSupport.raw(9965, v255))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v151 = NativeSupport.newString(stack);
                                            v255 = v151.intern();
                                            v153 = NewGlobalRef(v255);
                                            v255 = sub_46EF4360ED20(env, 9965, v153);
                                        }
                                        uy.g[29] = v255;
                                        if (((int)(NativeSupport.raw(9966, v254))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v155 = NativeSupport.newString(stack);
                                            v254 = v155.intern();
                                            v157 = NewGlobalRef(v254);
                                            v254 = sub_46EF4360ED20(env, 9966, v157);
                                        }
                                        uy.g[30] = v254;
                                        if (((int)(NativeSupport.raw(9967, v253))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v159 = NativeSupport.newString(stack);
                                            v253 = v159.intern();
                                            v161 = NewGlobalRef(v253);
                                            v253 = sub_46EF4360ED20(env, 9967, v161);
                                        }
                                        uy.g[31] = v253;
                                        if (((int)(NativeSupport.raw(9968, v252))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v163 = NativeSupport.newString(stack);
                                            v252 = v163.intern();
                                            v165 = NewGlobalRef(v252);
                                            v252 = sub_46EF4360ED20(env, 9968, v165);
                                        }
                                        uy.g[32] = v252;
                                        if (((int)(NativeSupport.raw(9969, v251))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v167 = NativeSupport.newString(stack);
                                            v251 = v167.intern();
                                            v169 = NewGlobalRef(v251);
                                            v251 = sub_46EF4360ED20(env, 9969, v169);
                                        }
                                        uy.g[33] = v251;
                                        if (((int)(NativeSupport.raw(9970, v250))) != 0) {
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
                                            v171 = NativeSupport.newString(stack);
                                            v250 = v171.intern();
                                            v173 = NewGlobalRef(v250);
                                            v250 = sub_46EF4360ED20(env, 9970, v173);
                                        }
                                        uy.g[34] = v250;
                                        if (((int)(NativeSupport.raw(9971, v249))) != 0) {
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
                                            v175 = NativeSupport.newString(stack);
                                            v249 = v175.intern();
                                            v177 = NewGlobalRef(v249);
                                            v249 = sub_46EF4360ED20(env, 9971, v177);
                                        }
                                        uy.g[35] = v249;
                                        if (((int)(NativeSupport.raw(9973, v248))) != 0) {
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
                                            v179 = NativeSupport.newString(stack);
                                            v248 = v179.intern();
                                            v181 = NewGlobalRef(v248);
                                            v248 = sub_46EF4360ED20(env, 9973, v181);
                                        }
                                        uy.g[36] = v248;
                                        if (((int)(NativeSupport.raw(9974, v247))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v183 = NativeSupport.newString(stack);
                                            v247 = v183.intern();
                                            v185 = NewGlobalRef(v247);
                                            v247 = sub_46EF4360ED20(env, 9974, v185);
                                        }
                                        uy.g[37] = v247;
                                        if (((int)(NativeSupport.raw(9976, v246))) != 0) {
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
                                            v187 = NativeSupport.newString(stack);
                                            v246 = v187.intern();
                                            v189 = NewGlobalRef(v246);
                                            v246 = sub_46EF4360ED20(env, 9976, v189);
                                        }
                                        uy.g[38] = v246;
                                        if (((int)(NativeSupport.raw(9978, v245))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v191 = NativeSupport.newString(stack);
                                            v245 = v191.intern();
                                            v193 = NewGlobalRef(v245);
                                            v245 = sub_46EF4360ED20(env, 9978, v193);
                                        }
                                        uy.g[39] = v245;
                                        if (((int)(NativeSupport.raw(9979, v244))) != 0) {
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
                                            v195 = NativeSupport.newString(stack);
                                            v244 = v195.intern();
                                            v197 = NewGlobalRef(v244);
                                            v244 = sub_46EF4360ED20(env, 9979, v197);
                                        }
                                        uy.g[40] = v244;
                                        if (((int)(NativeSupport.raw(9983, v243))) != 0) {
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
                                            v199 = NativeSupport.newString(stack);
                                            v243 = v199.intern();
                                            v201 = NewGlobalRef(v243);
                                            v243 = sub_46EF4360ED20(env, 9983, v201);
                                        }
                                        uy.g[41] = v243;
                                        if (((int)(NativeSupport.raw(9985, v242))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v203 = NativeSupport.newString(stack);
                                            v242 = v203.intern();
                                            v205 = NewGlobalRef(v242);
                                            v242 = sub_46EF4360ED20(env, 9985, v205);
                                        }
                                        uy.g[42] = v242;
                                        if (((int)(NativeSupport.raw(9986, v241))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v207 = NativeSupport.newString(stack);
                                            v241 = v207.intern();
                                            v209 = NewGlobalRef(v241);
                                            v241 = sub_46EF4360ED20(env, 9986, v209);
                                        }
                                        uy.g[43] = v241;
                                        if (((int)(NativeSupport.raw(9987, v240))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v211 = NativeSupport.newString(stack);
                                            v240 = v211.intern();
                                            v213 = NewGlobalRef(v240);
                                            v240 = sub_46EF4360ED20(env, 9987, v213);
                                        }
                                        uy.g[44] = v240;
                                        if (((int)(NativeSupport.raw(9988, v239))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v215 = NativeSupport.newString(stack);
                                            v239 = v215.intern();
                                            v217 = NewGlobalRef(v239);
                                            v239 = sub_46EF4360ED20(env, 9988, v217);
                                        }
                                        uy.g[45] = v239;
                                        if (((int)(NativeSupport.raw(9989, v238))) != 0) {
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
                                            v219 = NativeSupport.newString(&0x690033005B0045);
                                            v238 = v219.intern();
                                            v221 = NewGlobalRef(v238);
                                            v238 = sub_46EF4360ED20(env, 9989, v221);
                                        }
                                        uy.g[46] = v238;
                                        if (((int)(NativeSupport.raw(9990, v237))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v223 = NativeSupport.newString(stack);
                                            v237 = v223.intern();
                                            v225 = NewGlobalRef(v237);
                                            v237 = sub_46EF4360ED20(env, 9990, v225);
                                        }
                                        uy.g[47] = v237;
                                        if (((int)(NativeSupport.raw(9991, v236))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v227 = NativeSupport.newString(stack);
                                            v236 = v227.intern();
                                            v229 = NewGlobalRef(v236);
                                            v236 = sub_46EF4360ED20(env, 9991, v229);
                                        }
                                        uy.g[48] = v236;
                                        if (((int)(NativeSupport.raw(9992, v235))) != 0) {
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
                                            v231 = NativeSupport.newString(stack);
                                            v235 = v231.intern();
                                            v233 = NewGlobalRef(v235);
                                            v235 = sub_46EF4360ED20(env, 9992, v233);
                                        }
                                        uy.g[49] = v235;
                                        return;
                                    }
        }
                                // label LABEL_219:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v63 = NativeSupport.newString(stack);
                            v275 = v63.intern();
                            v65 = NewGlobalRef(v275);
                            v275 = sub_46EF4360ED20(env, 9943, v65);
                            if (uy.h != 0) {
                                // goto LABEL_48;
                            }
                        }
                        // goto LABEL_219;
                    }
                }
                // goto LABEL_219;
            }
        }
        // goto LABEL_219;
    }

    // native EA: 0x46ef41b204e0  ((JJ)Ljava/lang/Class;)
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

        v53 = uy.a(arg0);
        v54 = v53;
        if (uy.g == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= uy.g.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((uy.g[0] == 0) || (v15 = uy.g[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((uy.g[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (uy.class == 0) {
            // goto LABEL_41;
        }
        if (uy.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (uy.h == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, uy.class, uy.h);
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
        if (uy.class == 0) {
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
        if (uy.class == 0) {
            // goto LABEL_41;
        }
        if (uy.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, uy.class, uy.g);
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

    // native EA: 0x46ef41b20cc0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef41b21140  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (uy.class == 0) {
            // goto LABEL_4;
        }
        if (uy.a == 0) {
            // goto LABEL_4;
        }
        v30 = uy.a(arg0);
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
                if (uy.class == 0) {
                    // goto LABEL_4;
                }
                if (uy.b == 0) {
                    // goto LABEL_4;
                }
                v30 = uy.b(v30);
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

    // native EA: 0x46ef41b21520  ((JJ)Ljava/lang/reflect/Field;)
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

        if (uy.class == 0) {
            // goto LABEL_4;
        }
        if (uy.a == 0) {
            // goto LABEL_4;
        }
        v150 = uy.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (uy.g == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (uy.g == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= uy.g.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (uy.g[0] != 0) {
            v16 = uy.g[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (uy.h == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (uy.h == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < uy.h.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (uy.h[0] != 0) {
                        v150 = uy.h[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (uy.h[0] != 0) {
                            v150 = uy.h[0].substring(v151);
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
                            if (uy.class == 0) {
                                // goto LABEL_4;
                            }
                            if (uy.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = uy.b(v150);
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
                            if (uy.h[0] != 0) {
                                v150 = uy.h[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (uy.h[0] != 0) {
                                    v150 = uy.h[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (uy.h[0] != 0) {
                                        v150 = uy.h[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = uy.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (uy.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = uy.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (uy.g == 0) {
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
                                                if (uy.g == 0) {
                                                    // goto LABEL_182;
                                                }
                                                uy.g[(int)v151] = v124;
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
                                                        if (uy.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (uy.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = uy.b(v150);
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
                                            if (uy.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = uy.h[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(9961, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 9961, v94);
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
                                                if (((int)(NativeSupport.raw(9964, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 9964, v148);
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
                                            if (uy.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = uy.h[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = uy.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (uy.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (uy.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = uy.b(&0x652AF07496250);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = uy.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (uy.class == 0) {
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
        v108 = uy.g[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (uy.g[0] == 0) {
            // goto LABEL_182;
        }
        v150 = uy.g[0].getKey();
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

    // native EA: 0x46ef41b23500  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef41b23c80  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (uy.class == 0) {
            // goto LABEL_4;
        }
        if (uy.a == 0) {
            // goto LABEL_4;
        }
        v37 = uy.a(arg0);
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
                if (uy.class == 0) {
                    // goto LABEL_4;
                }
                if (uy.b == 0) {
                    // goto LABEL_4;
                }
                v37 = uy.b(v37);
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

    // native EA: 0x46ef41b240e0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (uy.class == 0) {
            // goto LABEL_4;
        }
        if (uy.a == 0) {
            // goto LABEL_4;
        }
        v315 = uy.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (uy.g == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (uy.g == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= uy.g.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((uy.g[0] == 0) || (v16 = uy.g[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = uy.g[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (uy.g[0] != 0) {
                v315 = uy.g[0].getKey();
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
        if (uy.class == 0) {
            // goto LABEL_4;
        }
        if (uy.b == 0) {
            // goto LABEL_4;
        }
        v315 = uy.b(v315);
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
                if (uy.class == 0) {
                    // goto LABEL_4;
                }
                if (uy.b == 0) {
                    // goto LABEL_4;
                }
                v315 = uy.b(v315);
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
        if (uy.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (uy.a == 0) {
                // goto LABEL_4;
            }
            v315 = uy.a(&AbstractMap.SimpleImmutableEntry.h[0]);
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
            if (((int)(NativeSupport.raw(9972, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 9972, v105);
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
                v315 = uy.b(&0x652AF07496250);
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
                            if (uy.class == 0) {
                                // goto LABEL_4;
                            }
                            if (uy.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = uy.b(v315);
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
                        if (uy.g == 0) {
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
                        if (uy.g == 0) {
                            // goto LABEL_289;
                        }
                        uy.g[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(9975, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 9975, v172);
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
                        if (((int)(NativeSupport.raw(9977, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 9977, v197);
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
                        if (uy.g[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = uy.g[0].getName();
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
                        if (uy.g[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = uy.g[0].getName();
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
                                if (((int)(NativeSupport.raw(9982, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 9982, v223);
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
                        if (uy.class == 0) {
                            // goto LABEL_4;
                        }
                        if (uy.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = uy.b(&0x652AF07496250);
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
            if (uy.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.g == 0) {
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
        if (Class.g == 0) {
            // goto LABEL_289;
        }
        Class.g[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef41b27600  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 199)) > 0xD) || (, !(_bittest(&10241, (int)(v139 + 57))))) {
            if (((int)v139) != 81) {
                if (uy.class == 0) {
                    // goto LABEL_19;
                }
                if (uy.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (uy.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, uy.class, uy.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (uy.g == 0) {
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
                v139 = NativeSupport.raw(a1, uy.class, uy.g);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (uy.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, uy.class, uy.a, arg4);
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
                                    if (v139 == 84) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 246) {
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
        if (uy.class == 0) {
            // goto LABEL_19;
        }
        if (uy.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, uy.class, uy.c, arg4);
        v20 = env;
        if (uy.g == 0) {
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
        v139 = NativeSupport.raw(a1, uy.class, uy.g);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (uy.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, uy.class, uy.a, arg4);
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
                            case 81:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 210:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 212:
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
        if (((int)(NativeSupport.raw(9980, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 9980, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(9981, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 9981, v111);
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
        if (((int)(NativeSupport.raw(9984, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 9984, v114);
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

    // native EA: 0x46ef41b29410  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = uy.a(arg0);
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

    // native EA: 0x46ef41b29a90  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (uy.class == 0) {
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
        if (uy.class == 0) {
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
        if (((int)(NativeSupport.raw(9993, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 9993, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(9994, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 9994, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(9995, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 9995, v79);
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
            super.<init>(v86, uy.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef41b2ac40  (()V)
    // lift confidence: low
    private static void _f009be51e57a1f4120fbea7a8f1c671c() {
            long v23;
            long v24;
            long v29;
            long v33;
            long v35;
            int v39;
            long v42;
            long v44;
            long v45;
            long v47;
            int v49;
            int v52;
            long v59;
            long v64;
            long v65;
            int v76;
            long v77;
            long v79;
            long v80;
            long v82;
            long v90;
            long v95;
            long v96;
            long v98;
            long v103;
            long v104;
            long v106;
            long v110;
            long v114;
            int v115;
            int v116;
            long v122;
            int v125;
            long v133;
            long v138;
            long v140;
            long v141;
            long v143;
            long v154;
            long v155;
            long v157;
            long v161;
            long v163;
            long v165;
            long v167;
            long v169;
            long v171;
            long v173;
            long v175;
            long v177;
            int v178;
            int v186;
            int v191;
            int v193;
            int v195;
            long v197;
            int v198;
            long v200;
            int v201;
            long v203;
            int v204;
            long v206;
            int v207;
            int v209;
            int v213;
            long v214;
            int v215;
            long v216;
            int v217;
            long v218;
            int v219;
            long v220;
            int v221;
            long v222;
            int v223;
            long v224;
            int v225;
            long v226;
            int v227;
            long v228;
            int v233;
            long v240;
            long v245;
            long v247;
            long v249;
            long v250;
            long v252;
            long v255;
            long v257;
            long v259;
            long v261;
            long v263;
            long v265;
            long v267;
            long v269;
            int v273;
            int v277;
            long v286;
            long v293;
            long v294;
            long v295;
            long v296;
            long v312;
            long v313;
            long v314;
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
            int v373;
            int v376;
            Object[] v377 = new Object[2];
            Object[] v379 = new Object[2];
            Object[] v381 = new Object[2];
            Object[] v383 = new Object[2];
            Object[] v384 = new Object[4];
            Object[] v386 = new Object[4];
            Object[] v387 = new Object[6];
            Object[] v388 = new Object[25];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v293 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v293 == 0) {
            // goto LABEL_317;
        }
        v293 = v293.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.OA == 0) {
            // goto LABEL_4;
        }
        v293 = odd.OA(v293);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (uy.class == 0) {
            // goto LABEL_4;
        }
        if (uy.a == 0) {
            // goto LABEL_4;
        }
        uy.a = v293;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v293 = 50;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v293 = new Object[(int)v293];
        if (v293 == 0) {
            // goto LABEL_4;
        }
        if (uy.g == 0) {
            // goto LABEL_4;
        }
        uy.g = v293;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v293 = 50;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v293 = new String[(int)v293];
        if (v293 == 0) {
            // goto LABEL_4;
        }
        if (uy.h == 0) {
            // goto LABEL_4;
        }
        uy.h = v293;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (uy.a == 0) {
            // goto LABEL_4;
        }
        uy.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (uy.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v23 = uy.a ^ 0x6771DA6AF452;
        if (((int)(NativeSupport.raw(9997, v326))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v42 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v326 = v42.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v44 = NewGlobalRef(v326);
            v24 = sub_46EF4360ED20(env, 9997, v44);
        }
        v293 = Cipher.getInstance(v24);
        v294 = (int)(((int)(v293 >>> 32)) >>> 32);
        v294 = 2;
        if (((int)(NativeSupport.raw(10000, v325))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v325 = v45.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v47 = NewGlobalRef(v325);
            v29 = sub_46EF4360ED20(env, 10000, v47);
        }
        v295.m256i_i64[0] = v29;
        v295.m256i_i64[0] = SecretKeyFactory.getInstance(v295);
        v295.m256i_i32[2] = 8;
        v33 = new byte[8];
        v295.m256i_i64[1] = v33;
        if (v33 != 0) {
            v295.m256i_i64[2] = v33;
            v295.m256i_i32[6] = 0;
            v35 = HIBYTE(uy.a);
            v296 = (int)(((int)(v35 >>> 32)) >>> 32);
            v314 = (byte)v35;
            v296 = (byte)v35;
            if ((v295.m256i_i32[6] >= v33.length) || (v295.m256i_i32[6] < 0)) {
                // goto LABEL_305;
            }
            NativeSupport.setByteArrayRegion(v33, v295.m256i_u32[6], 1, v296);
            do {
                v295.m256i_i64[2] = v295.m256i_i64[1];
                v295.m256i_i32[6] = 1;
                v296 = (int)((byte)(((long)(v23 << 8)) >> 56));
                if (v295.m256i_i64[1] == 0) {
                    // goto LABEL_317;
                }
                v52 = v295.m256i_i64[1].length;
                if ((v295.m256i_i32[6] >= v52) || (v295.m256i_i32[6] < 0)) {
                    // goto LABEL_305;
                }
                NativeSupport.setByteArrayRegion(v295.m256i_i64[1], v295.m256i_u32[6], 1, v296);
                if (0 >= 0xFF) {
                    v376 = *v295.m256i_i8;
                    *v295.m256i_i8 = v376;
                } else {
                    v49 = 0 + 1;
                }
                v295.m256i_i32[4] = ++v39;
                v295.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v295.m256i_i64[2] = new DESKeySpec();
            if (v295.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v295.m256i_u64[2]) = *(v295.m256i_u64[1]);
            v295.m256i_i64[1] = v295.m256i_i64[3];
            v295.m256i_i64[2] = v295.m256i_i64[3];
            v295.m256i_i64[3] = v295.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v295.m256i_i64[2] == 0) {
                // goto LABEL_317;
            }
            super.<init>(v295.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v295.m256i_i64[0] == 0) {
                // goto LABEL_317;
            }
            v295.m256i_i64[0] = v295.m256i_i64[0].generateSecret(v295.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v59 = new IvParameterSpec();
            v295.m256i_i64[1] = v59;
            if (v59 == 0) {
                // goto LABEL_4;
            }
            v295.m256i_i64[2] = v59;
            v295.m256i_i32[6] = 8;
            v295.m256i_i64[3] = new byte[8];
            if (v295.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v295.m256i_i64[2] == 0) {
                // goto LABEL_317;
            }
            super.<init>(v295.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v293 == 0) {
                // goto LABEL_317;
            }
            v293.init(v294);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(10002, v324))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                v77 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v324 = v77.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v79 = NewGlobalRef(v324);
                v64 = sub_46EF4360ED20(env, 10002, v79);
            }
            v294 = -1;
            if (((int)(NativeSupport.raw(10004, v323))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v80 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v323 = v80.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v82 = NewGlobalRef(v323);
                v65 = sub_46EF4360ED20(env, 10004, v82);
            }
            v295.m256i_i64[0] = v65;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.getBytes == 0) {
                // goto LABEL_4;
            }
            if (v64 == 0) {
                // goto LABEL_317;
            }
            v294 = v64.getBytes(v295);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v295.m256i_i64[0] = v294;
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.doFinal == 0) {
                // goto LABEL_4;
            }
            if (v293 == 0) {
                // goto LABEL_317;
            }
            v294 = v293.doFinal(v295);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (uy.class == 0) {
                // goto LABEL_4;
            }
            if (uy.a == 0) {
                // goto LABEL_4;
            }
            v294 = uy.a(v294);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            if (v294 == 0) {
                // goto LABEL_317;
            }
            v294 = v294.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v49 == 255) {
            } else {
                v76 = v49 + 1;
            }
            if (uy.class == 0) {
                // goto LABEL_4;
            }
            if (uy.b == 0) {
                // goto LABEL_4;
            }
            uy.b = v294;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (HashMap.class == 0) {
                // goto LABEL_4;
            }
            v90 = new HashMap();
            if (v90 == 0) {
                // goto LABEL_4;
            }
            v295.m256i_i32[0] = 13;
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v90 == 0) {
                // goto LABEL_317;
            }
            super.<init>(v295);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (uy.class == 0) {
                // goto LABEL_4;
            }
            if (uy.f == 0) {
                // goto LABEL_4;
            }
            uy.f = v90;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(10005, v322))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v96 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v322 = v96.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v98 = NewGlobalRef(v322);
                v95 = sub_46EF4360ED20(env, 10005, v98);
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (Cipher.getInstance == 0) {
                // goto LABEL_4;
            }
            v293 = Cipher.getInstance(v95);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v294 = (int)(((int)(v293 >>> 32)) >>> 32);
            v294 = 2;
            if (((int)(NativeSupport.raw(10006, v321))) != 0) {
            } else {
                __rdtsc();
                v104 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v321 = v104.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v106 = NewGlobalRef(v321);
                v103 = sub_46EF4360ED20(env, 10006, v106);
            }
            v295.m256i_i64[0] = v103;
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.getInstance == 0) {
                // goto LABEL_4;
            }
            v295.m256i_i64[0] = SecretKeyFactory.getInstance(v295);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v295.m256i_i32[2] = 8;
            v110 = new byte[8];
            v295.m256i_i64[1] = v110;
            if (v110 == 0) {
                // goto LABEL_4;
            }
            v295.m256i_i64[2] = v110;
            v295.m256i_i32[6] = 0;
            v296 = __PAIR64__((int)(v35 >>> 32), v314);
            if ((v295.m256i_i32[6] >= v110.length) || (v295.m256i_i32[6] < 0)) {
                // label LABEL_305:
                // goto LABEL_318;
            }
            NativeSupport.setByteArrayRegion(v110, v295.m256i_u32[6], 1, v296);
            do {
                v295.m256i_i64[2] = v295.m256i_i64[1];
                v295.m256i_i32[6] = 1;
                v122 = ((long)(v23 << 8)) >> 56;
                v296 = (int)(((int)(v122 >>> 32)) >>> 32);
                v296 = (byte)v122;
                if (v295.m256i_i64[1] == 0) {
                    // goto LABEL_317;
                }
                v125 = v295.m256i_i64[1].length;
                if ((v295.m256i_i32[6] >= v125) || (v295.m256i_i32[6] < 0)) {
                    // goto LABEL_305;
                }
                NativeSupport.setByteArrayRegion(v295.m256i_i64[1], v295.m256i_u32[6], 1, v296);
                if (v76 >= 0xFF) {
                    v373 = *v295.m256i_i8;
                    *v295.m256i_i8 = v373;
                } else {
                    ++v116;
                }
                v295.m256i_i32[4] = ++v115;
                v295.m256i_i32[6] = 8;
                v114 = 8 + 8;
            } while (8 != 56);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v295.m256i_i64[2] = new DESKeySpec();
            if (v295.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v295.m256i_u64[2]) = *(v295.m256i_u64[1]);
            v295.m256i_i64[1] = v295.m256i_i64[3];
            v295.m256i_i64[2] = v295.m256i_i64[3];
            v295.m256i_i64[3] = v295.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v295.m256i_i64[2] == 0) {
                // goto LABEL_317;
            }
            super.<init>(v295.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v295.m256i_i64[0] == 0) {
                // goto LABEL_317;
            }
            v295.m256i_i64[0] = v295.m256i_i64[0].generateSecret(v295.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v133 = new IvParameterSpec();
            v295.m256i_i64[1] = v133;
            if (v133 == 0) {
                // goto LABEL_4;
            }
            v295.m256i_i64[2] = v133;
            v295.m256i_i32[6] = 8;
            v295.m256i_i64[3] = new byte[8];
            if (v295.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v295.m256i_i64[2] == 0) {
                // goto LABEL_317;
            }
            super.<init>(v295.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v293 == 0) {
                // goto LABEL_317;
            }
            v293.init(v294);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v293 = 10;
            v138 = new long[10];
            if (v138 == 0) {
                // goto LABEL_4;
            }
            v293 = 0;
            if (((int)(NativeSupport.raw(10008, v320))) != 0) {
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
                v141 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v320 = v141.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v143 = NewGlobalRef(v320);
                v140 = sub_46EF4360ED20(env, 10008, v143);
            }
            v293 = sub_46EF4360F510(env, v140);
            v294 = 0;
            v295.m256i_i32[0] = 8;
            // label LABEL_178:
            v312 = v293;
            v313 = 8;
            if (v140 == 0) {
                // goto LABEL_317;
            }
            v293 = v140.substring(v294);
            if (((int)(NativeSupport.raw(10010, v319))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v155 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v319 = v155.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v157 = NewGlobalRef(v319);
                v154 = sub_46EF4360ED20(env, 10010, v157);
            }
            if (v293 != 0) {
                v293 = v293.getBytes(v154);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v294 = 0;
                v295.m256i_i64[0] = v293;
                v295.m256i_i32[2] = 0;
                if (v293 != 0) {
                    if ((v295.m256i_i32[2] < v293.length) && (v295.m256i_i32[2] >= 0)) {
                        v161 = GetPrimitiveArrayCritical(v293, 0);
                        v295.m256i_i32[0] = *(v161 + v295.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v293, v161, 2);
                        v295.m256i_i64[0] = ((long)v295.m256i_u32[0]) << 56;
                        v295.m256i_i64[1] = v293;
                        v295.m256i_i32[4] = 1;
                        if ((v295.m256i_i32[4] < v293.length) && (v295.m256i_i32[4] >= 0)) {
                            v163 = GetPrimitiveArrayCritical(v293, 0);
                            v295.m256i_i32[2] = *(v163 + v295.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v293, v163, 2);
                            v295.m256i_i64[2] = 2;
                            v295.m256i_i64[0] = ((long)v295.m256i_u8[8]) << 48;
                            v295.m256i_i64[1] = v293;
                            if ((v295.m256i_i32[4] < v293.length) && (v295.m256i_i32[4] >= 0)) {
                                v165 = GetPrimitiveArrayCritical(v293, 0);
                                v295.m256i_i32[2] = *(v165 + v295.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v293, v165, 2);
                                v295.m256i_i64[2] = 3;
                                v295.m256i_i64[0] = ((long)v295.m256i_u8[8]) << 40;
                                v295.m256i_i64[1] = v293;
                                if ((v295.m256i_i32[4] < v293.length) && (v295.m256i_i32[4] >= 0)) {
                                    v167 = GetPrimitiveArrayCritical(v293, 0);
                                    v295.m256i_i32[2] = *(v167 + v295.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v293, v167, 2);
                                    v295.m256i_i64[2] = 4;
                                    v295.m256i_i64[0] = ((long)v295.m256i_u8[8]) << 32;
                                    v295.m256i_i64[1] = v293;
                                    if ((v295.m256i_i32[4] < v293.length) && (v295.m256i_i32[4] >= 0)) {
                                        v169 = GetPrimitiveArrayCritical(v293, 0);
                                        v295.m256i_i32[2] = *(v169 + v295.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v293, v169, 2);
                                        v295.m256i_i64[2] = 5;
                                        v295.m256i_i64[0] = (int)(v295.m256i_i32[2] << 24);
                                        v295.m256i_i64[1] = v293;
                                        if ((v295.m256i_i32[4] < v293.length) && (v295.m256i_i32[4] >= 0)) {
                                            v171 = GetPrimitiveArrayCritical(v293, 0);
                                            v295.m256i_i32[2] = *(v171 + v295.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v293, v171, 2);
                                            v295.m256i_i64[2] = 6;
                                            v295.m256i_i64[0] = v295.m256i_u8[8] << 16;
                                            v295.m256i_i64[1] = v293;
                                            if ((v295.m256i_i32[4] < v293.length) && (v295.m256i_i32[4] >= 0)) {
                                                v173 = GetPrimitiveArrayCritical(v293, 0);
                                                v295.m256i_i32[2] = *(v173 + v295.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v293, v173, 2);
                                                v295.m256i_i64[2] = 7;
                                                v295.m256i_i64[0] = (int)(v295.m256i_i16[4] << 8);
                                                v295.m256i_i64[1] = v293;
                                                if ((v295.m256i_i32[4] < v293.length) && (v295.m256i_i32[4] >= 0)) {
                                                    v175 = GetPrimitiveArrayCritical(v293, 0);
                                                    v295.m256i_i32[2] = *(v175 + v295.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v293, v175, 2);
                                                    v295.m256i_i64[0] = v295.m256i_u8[8];
                                                    v295.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v295.m256i_u64[1]) = *v295.m256i_i8;
                                                    v295.m256i_i64[0] = v295.m256i_i64[2];
                                                    v295.m256i_i32[2] = 8;
                                                    v177 = new byte[8];
                                                    v295.m256i_i64[1] = v177;
                                                    if (v177 != 0) {
                                                        v178 = 0 + 1;
                                                        while (1) {
                                                            v314 = v313;
                                                            v312 = v312;
                                                            v295.m256i_i64[2] = v177;
                                                            v295.m256i_i32[6] = 0;
                                                            v296 = (int)(SHIBYTE(v295.m256i_i64[1]));
                                                            v191 = jni_558(env);
                                                            if (v295.m256i_i32[6] >= v191) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v177, v295.m256i_u32[6], 1, v296, String.class);
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v295.m256i_i32[6] = 1;
                                                            v296 = (int)(SBYTE6(v295.m256i_i64[1]));
                                                            v193 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[6] >= v193) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v295.m256i_i64[1], v295.m256i_u32[6], 1, v296);
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v295.m256i_i32[6] = 2;
                                                            v296 = (int)(SBYTE5(v295.m256i_i64[1]));
                                                            v195 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[6] >= v195) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v295.m256i_i64[1], v295.m256i_u32[6], 1, v296);
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v295.m256i_i32[6] = 3;
                                                            v197 = (int)(v295.m256i_i64[1] >>> 32);
                                                            v197 = SBYTE4(v295.m256i_i64[1]);
                                                            v198 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[6] >= v198) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v295.m256i_i64[1], v295.m256i_u32[6], 1, v197);
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v295.m256i_i32[6] = 4;
                                                            v200 = v295.m256i_i64[1] >> 24;
                                                            v200 = SBYTE3(v295.m256i_i64[1]);
                                                            v201 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[6] >= v201) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v295.m256i_i64[1], v295.m256i_u32[6], 1, v200);
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v295.m256i_i32[6] = 5;
                                                            v203 = v295.m256i_i64[1] >> 16;
                                                            v203 = SBYTE2(v295.m256i_i64[1]);
                                                            v204 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[6] >= v204) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v295.m256i_i64[1], v295.m256i_u32[6], 1, v203);
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v295.m256i_i32[6] = 6;
                                                            v206 = v295.m256i_i64[1] >> 8;
                                                            v206 = SBYTE1(v295.m256i_i64[1]);
                                                            v207 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[6] >= v207) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v295.m256i_i64[1], v295.m256i_u32[6], 1, v206);
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v295.m256i_i32[6] = 7;
                                                            v296 = (int)(((int)(v295.m256i_i64[1] >>> 32)) >>> 32);
                                                            v296 = (byte)v295.m256i_i64[1];
                                                            v209 = v295.m256i_i64[1].length;
                                                            if ((v295.m256i_i32[6] >= v209) || (v295.m256i_i32[6] < 0)) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v295.m256i_i64[1], v295.m256i_u32[6], 1, v296);
                                                            v295.m256i_i64[1] = v293;
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v295.m256i_i64[1] == 0) {
                                                                // goto LABEL_317;
                                                            }
                                                            v295.m256i_i64[1] = v295.m256i_i64[1].doFinal(v295.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v295.m256i_i32[4] = 0;
                                                            if (v295.m256i_i64[1] == 0) {
                                                                // goto LABEL_317;
                                                            }
                                                            v213 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[4] >= v213) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v214 = GetPrimitiveArrayCritical(v295.m256i_i64[1], 0);
                                                            v295.m256i_i32[2] = *(v214 + v295.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v295.m256i_i64[1], v214, 2);
                                                            v295.m256i_i64[1] = ((long)v295.m256i_u32[2]) << 56;
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v295.m256i_i32[6] = 1;
                                                            v215 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[6] >= v215) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v216 = GetPrimitiveArrayCritical(v295.m256i_i64[1], 0);
                                                            v295.m256i_i32[4] = *(v216 + v295.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v295.m256i_i64[1], v216, 2);
                                                            v295.m256i_i64[3] = 2;
                                                            v295.m256i_i64[1] = ((long)v295.m256i_u8[16]) << 48;
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v217 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[6] >= v217) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v218 = GetPrimitiveArrayCritical(v295.m256i_i64[1], 0);
                                                            v295.m256i_i32[4] = *(v218 + v295.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v295.m256i_i64[1], v218, 2);
                                                            v295.m256i_i64[3] = 3;
                                                            v295.m256i_i64[1] = ((long)v295.m256i_u8[16]) << 40;
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v219 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[6] >= v219) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v220 = GetPrimitiveArrayCritical(v295.m256i_i64[1], 0);
                                                            v295.m256i_i32[4] = *(v220 + v295.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v295.m256i_i64[1], v220, 2);
                                                            v295.m256i_i64[3] = 4;
                                                            v295.m256i_i64[1] = ((long)v295.m256i_u8[16]) << 32;
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v221 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[6] >= v221) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v222 = GetPrimitiveArrayCritical(v295.m256i_i64[1], 0);
                                                            v295.m256i_i32[4] = *(v222 + v295.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v295.m256i_i64[1], v222, 2);
                                                            v295.m256i_i64[3] = 5;
                                                            v295.m256i_i64[1] = (int)(v295.m256i_i32[4] << 24);
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v223 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[6] >= v223) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v224 = GetPrimitiveArrayCritical(v295.m256i_i64[1], 0);
                                                            v295.m256i_i32[4] = *(v224 + v295.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v295.m256i_i64[1], v224, 2);
                                                            v295.m256i_i64[3] = 6;
                                                            v295.m256i_i64[1] = v295.m256i_u8[16] << 16;
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v225 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[6] >= v225) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v226 = GetPrimitiveArrayCritical(v295.m256i_i64[1], 0);
                                                            v295.m256i_i32[4] = *(v226 + v295.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v295.m256i_i64[1], v226, 2);
                                                            v295.m256i_i64[3] = 7;
                                                            v295.m256i_i64[1] = (int)(v295.m256i_i16[8] << 8);
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v227 = v295.m256i_i64[1].length;
                                                            if ((v295.m256i_i32[6] >= v227) || (v295.m256i_i32[6] < 0)) {
                                                                // goto LABEL_305;
                                                            }
                                                            v228 = GetPrimitiveArrayCritical(v295.m256i_i64[1], 0);
                                                            v295.m256i_i32[4] = *(v228 + v295.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v295.m256i_i64[1], v228, 2);
                                                            v295.m256i_i64[3] = 255;
                                                            v295.m256i_i64[1] = v295.m256i_u8[16];
                                                            *(v295.m256i_u64[1]) = *v295.m256i_i8;
                                                            v295.m256i_i64[0] = v295.m256i_i64[2];
                                                            if (0 >= 0xFF) {
                                                            } else {
                                                                v233 = 0 + 1;
                                                            }
                                                            if (v295.m256i_i32[2] != 0) {
                                                                if (v138 == 0) {
                                                                    // goto LABEL_317;
                                                                }
                                                                if ((((int)v294) >= v138.length) || (((int)v294) < 0)) {
                                                                    // goto LABEL_305;
                                                                }
                                                                SetLongArrayRegion(v138, (int)v294, 1, v295.m256i_i64[0], Cipher.class);
                                                                v293 = v314;
                                                                v294 = v312;
                                                                if (((int)v314) < ((int)v312)) {
                                                                    if (v233 == 255) {
                                                                    } else {
                                                                        v273 = v233 + 1;
                                                                    }
                                                                    v294 = v314;
                                                                    v277 = v314 + 8;
                                                                    v295.m256i_i32[0] = v314 + 8;
                                                                    // goto LABEL_178;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(10012, v318))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v245 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v318 = v245.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v247 = NewGlobalRef(v318);
                                                                    v240 = sub_46EF4360ED20(env, 10012, v247);
                                                                }
                                                                v293 = sub_46EF4360F510(env, v240);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v293 == 0) {
                                                                    // goto LABEL_317;
                                                                }
                                                                if ((((int)v240) >= v293.length) || (((int)v240) < 0)) {
                                                                    // goto LABEL_305;
                                                                }
                                                                SetLongArrayRegion(v138, (int)v240, 1, v295.m256i_i64[0], String.class);
                                                                v293 = v314;
                                                                v294 = v312;
                                                                if (((int)v314) >= ((int)v312)) {
                                                                    uy.c = v138;
                                                                    v286 = new ConcurrentHashMap();
                                                                    if (v286 != 0) {
                                                                        if (v286 == 0) {
                                                                            // goto LABEL_317;
                                                                        }
                                                                        super.<init>();
                                                                        uy.d = v286;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v233 == 255) {
                                                                    // goto LABEL_269;
                                                                }
                                                                ++v233;
                                                            }
                                                            // label LABEL_269:
                                                            v313 = 0;
                                                            v312 = v312;
                                                            v294 = v314;
                                                            v186 = v314 + 8;
                                                            v295.m256i_i32[0] = v186;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v140 == 0) {
                                                                // goto LABEL_317;
                                                            }
                                                            v293 = v140.substring(v294);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(10013, v317))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v250 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v317 = v250.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v252 = NewGlobalRef(v317);
                                                                v249 = sub_46EF4360ED20(env, 10013, v252);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v293 == 0) {
                                                                // goto LABEL_317;
                                                            }
                                                            v293 = v293.getBytes(v249);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v294 = v178;
                                                            v295.m256i_i64[0] = v293;
                                                            v295.m256i_i32[2] = 0;
                                                            if (v293 == 0) {
                                                                // goto LABEL_317;
                                                            }
                                                            if (v295.m256i_i32[2] >= v293.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[2] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v255 = GetPrimitiveArrayCritical(v293, 0);
                                                            v295.m256i_i32[0] = *(v255 + v295.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v293, v255, 2);
                                                            v295.m256i_i64[0] = ((long)v295.m256i_u32[0]) << 56;
                                                            v295.m256i_i64[1] = v293;
                                                            v295.m256i_i32[4] = 1;
                                                            if (v295.m256i_i32[4] >= v293.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v257 = GetPrimitiveArrayCritical(v293, 0);
                                                            v295.m256i_i32[2] = *(v257 + v295.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v293, v257, 2);
                                                            v295.m256i_i64[2] = 2;
                                                            v295.m256i_i64[0] = ((long)v295.m256i_u8[8]) << 48;
                                                            v295.m256i_i64[1] = v293;
                                                            if (v295.m256i_i32[4] >= v293.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v259 = GetPrimitiveArrayCritical(v293, 0);
                                                            v295.m256i_i32[2] = *(v259 + v295.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v293, v259, 2);
                                                            v295.m256i_i64[2] = 3;
                                                            v295.m256i_i64[0] = ((long)v295.m256i_u8[8]) << 40;
                                                            v295.m256i_i64[1] = v293;
                                                            if (v295.m256i_i32[4] >= v293.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v261 = GetPrimitiveArrayCritical(v293, 0);
                                                            v295.m256i_i32[2] = *(v261 + v295.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v293, v261, 2);
                                                            v295.m256i_i64[2] = 4;
                                                            v295.m256i_i64[0] = ((long)v295.m256i_u8[8]) << 32;
                                                            v295.m256i_i64[1] = v293;
                                                            if (v295.m256i_i32[4] >= v293.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v263 = GetPrimitiveArrayCritical(v293, 0);
                                                            v295.m256i_i32[2] = *(v263 + v295.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v293, v263, 2);
                                                            v295.m256i_i64[2] = 5;
                                                            v295.m256i_i64[0] = (int)(v295.m256i_i32[2] << 24);
                                                            v295.m256i_i64[1] = v293;
                                                            if (v295.m256i_i32[4] >= v293.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v265 = GetPrimitiveArrayCritical(v293, 0);
                                                            v295.m256i_i32[2] = *(v265 + v295.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v293, v265, 2);
                                                            v295.m256i_i64[2] = 6;
                                                            v295.m256i_i64[0] = v295.m256i_u8[8] << 16;
                                                            v295.m256i_i64[1] = v293;
                                                            if (v295.m256i_i32[4] >= v293.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v267 = GetPrimitiveArrayCritical(v293, 0);
                                                            v295.m256i_i32[2] = *(v267 + v295.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v293, v267, 2);
                                                            v295.m256i_i64[2] = 7;
                                                            v295.m256i_i64[0] = (int)(v295.m256i_i16[4] << 8);
                                                            v295.m256i_i64[1] = v293;
                                                            if ((v295.m256i_i32[4] >= v293.length) || (v295.m256i_i32[4] < 0)) {
                                                                // goto LABEL_305;
                                                            }
                                                            v269 = GetPrimitiveArrayCritical(v293, 0);
                                                            v295.m256i_i32[2] = *(v269 + v295.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v293, v269, 2);
                                                            *v295.m256i_i8 = v295.m256i_u8[8] | ((int)v295.m256i_u64[0]);
                                                            *(v295.m256i_u64[1]) = *v295.m256i_i8;
                                                            v295.m256i_i64[0] = v295.m256i_i64[2];
                                                            v295.m256i_i32[2] = 8;
                                                            v295.m256i_i64[1] = new byte[8];
                                                            v178 = v178 + 1;
                                                            if (v295.m256i_i64[1] == 0) {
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
                    // goto LABEL_305;
                }
            }
            // label LABEL_317:
            // label LABEL_318:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
