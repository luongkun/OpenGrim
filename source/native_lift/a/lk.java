package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/lk
public class lk extends Enum {

    public static lk U; // La/lk;
    public static lk t; // La/lk;
    public static lk K; // La/lk;
    public static lk L; // La/lk;
    public static lk h; // La/lk;
    public static lk M; // La/lk;
    private static lk[] c; // [La/lk;
    private static long a; // J
    private static long b; // J
    private static Object[] d; // [Ljava/lang/Object;
    private static String[] e; // [Ljava/lang/String;

    // native EA: 0x46ef3bda9270  (()[La/lk;)
    // lift confidence: medium
    public static lk[] values() {
            long v7;

        if (lk.c == 0) {
            // label LABEL_12:
            return null;
        }
        v7 = lk.c.clone();
        // goto LABEL_12;
    }

    // native EA: 0x46ef3bda9430  ((Ljava/lang/String;)La/lk;)
    // lift confidence: high
    public static lk valueOf(String arg0) {
        if ((lk.class != 0) && ((Enum.valueOf(lk.class, arg0) instanceof lk) == 0)) {
        }
            return null;
    }

    public lk(String arg0, int arg1) {
        // non-native constructor; body in original jar
    }

     boolean d(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public CNH b(i9 arg0, i9 arg1) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    public static lk L(i9 arg0, i9 arg1) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3bda9580  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean O(Object[] arg0) {
            byte v12;
            long v15;
            long v21;
            long v26;
            long v27;
            long v28;
            long v32;
            long v34;
            long v39;
            long v40;
            long v44;
            long v47;
            long v52;
            long v53;
            long v57;
            long v59;
            long v64;
            long v65;
            long v71;
            long v77;
            long v81;
            long v88;
            long v90;
            long v91;
            long v94;
            long v96;
            long v101;
            long v102;
            long v107;
            long v113;
            long v120;
            long v129;
            long v131;
            long v135;
            long v138;
            long v143;
            long v144;
            long v149;
            long v155;
            long v162;
            long v172;
            long v174;
            long v178;
            long v182;
            long v183;
            long v188;
            long v189;
            long v195;
            long v196;
            long v202;
            long v206;
            long v210;
            long v214;
            long v216;
            long v219;
            long v221;
            long v227;
            long v229;
            long v230;
            long v236;
            long v237;
            long v238;
            long v240;
            long v242;
            long v245;
            long v251;
            long v254;
            long v260;
            long v263;
            long v265;
            long v266;
            long v271;
            long v273;
            long v275;
            long v278;
            long v283;
            long v289;
            long v295;
            long v298;
            long v300;
            long v301;
            long v304;
            long v307;
            long v310;
            long v315;
            long v318;
            long v321;
            long v329;
            long v331;
            long v335;
            long v338;
            long v341;
            long v346;
            long v349;
            long v351;
            long v359;
            long v361;
            long v365;
            long v367;
            long v371;
            long v373;
            long v376;
            byte v377;
            long v379;
            long v381;
            long v383;
            long v384;
            long v387;
            long v391;
            long v393;
            long v399;
            long v400;
            long v405;
            long v407;
            long v410;
            long v412;
            long v413;
            long v418;
            long v419;
            byte v421;
            long v422;
            long v424;
            long v430;
            long v431;
            long v435;
            long v437;
            long v440;
            long v441;
            long v447;
            long v449;
            long v453;
            long v457;
            long v459;
            long v462;
            long v464;
            long v465;
            long v470;
            long v472;
            long v473;
            long v479;
            long v480;
            long v485;
            long v488;
            long v490;
            long v496;
            long v501;
            long v507;
            long v510;
            long v512;
            long v518;
            long v521;
            long v527;
            long v528;
            long v534;
            long v536;
            long v542;
            long v547;
            long v552;
            long v555;
            long v557;
            long v563;
            long v565;
            long v571;
            long v572;
            long v577;
            long v579;
            long v581;
            long v587;
            long v595;
            long v602;
            long v605;
            long v607;
            long v614;
            long v617;
            long v618;
            long v622;
            long v628;
            long v629;
            long v633;
            long v635;
            long v637;
            long v640;
            long v642;
            long v643;
            long v650;
            long v652;
            long v658;
            long v659;
            long v664;
            long v666;
            long v669;
            long v671;
            long v672;
            long v677;
            long v680;
            long v682;
            long v689;
            long v694;
            long v703;
            long v705;
            long v706;
            long v711;
            long v713;
            long v718;
            long v719;
            long v723;
            byte v725;
            long v726;
            long v728;
            long v730;
            long v736;
            long v737;
            long v741;
            long v743;
            long v745;
            long v748;
            long v750;
            long v757;
            long v762;
            long v771;
            long v773;
            long v774;
            long v779;
            long v781;
            long v786;
            long v787;
            long v791;
            long v804;
            long v812;
            long v814;
            long v817;
            long v819;
            long v821;
            long v827;
            long v828;
            long v829;
            long v830;
            long v831;

        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_709;
        }
        if ((arg0[1] instanceof CNM) == 0) {
            // label LABEL_202:
            // goto LABEL_709;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v12 = arg0[0] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_202;
        }
        if (arg0[0] == 0) {
            // goto LABEL_708;
        }
        v15 = arg0[0].longValue();
        if (((int)(NativeSupport.raw(31122, v827))) == 0) {
            v240 = Object.lookup();
            return false;
            v242 = new Class[3];
            v245 = env;
            NativeSupport.raw(a1, v242, 0, MethodHandles.Lookup.class);
            v242[1] = String.class;
            v242[2] = MethodType.class;
            v251 = MethodType.methodType();
            v831 = v240.findStatic();
            return false;
            v254 = new Class[2];
            v260 = GetStaticObjectField(Long.class);
            v254[0] = v260;
            v254[1] = Long.TYPE;
            v263 = MethodType.methodType();
            v265 = new Object[3];
            v265[0] = v240;
            v266 = &aWd[2];
            v265[1] = v266;
            v265[2] = v263;
            v827 = InternalUtil.invokeMethodHandle();
            v827 = InternalUtil.spreadOf();
            v271 = NewGlobalRef(v827);
            v827 = sub_46EF4360ED20(a1, 31122, v271);
        }
        v21 = new Object[2];
        v26 = Long.valueOf();
        v21[0] = v26;
        v27 = v15 ^ lk.a;
        v28 = Long.valueOf();
        v21[1] = v28;
        v32 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(31123, v827))) == 0) {
            v273 = Object.lookup();
            return false;
            v275 = new Class[3];
            v278 = env;
            NativeSupport.raw(a1, v275, 0, MethodHandles.Lookup.class);
            v275[1] = String.class;
            v275[2] = MethodType.class;
            v283 = MethodType.methodType();
            v828 = v273.findStatic();
            return false;
            v289 = new Class[2];
            v295 = GetStaticObjectField(Long.class);
            v289[0] = v295;
            v289[1] = Long.TYPE;
            v298 = MethodType.methodType();
            v300 = new Object[3];
            v300[0] = v273;
            v301 = &aWd[2];
            v300[1] = v301;
            v300[2] = v298;
            v827 = InternalUtil.invokeMethodHandle();
            v827 = InternalUtil.spreadOf();
            v304 = NewGlobalRef(v827);
            v827 = sub_46EF4360ED20(a1, 31123, v304);
        }
        v34 = new Object[2];
        v39 = Long.valueOf();
        v34[0] = v39;
        v40 = Long.valueOf();
        v34[1] = v40;
        v44 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(31124, v827))) == 0) {
            v831 = Object.lookup();
            v307 = new Class[3];
            v310 = env;
            NativeSupport.raw(a1, v307, 0, MethodHandles.Lookup.class);
            v307[1] = String.class;
            v307[2] = MethodType.class;
            v315 = MethodType.methodType();
            v829 = v831.findStatic();
            v318 = new Class[3];
            v321 = env;
            NativeSupport.raw(a1, v318, 0, Object.class);
            v318[1] = Long.TYPE;
            v318[2] = Long.TYPE;
            v329 = MethodType.methodType();
            v331 = new Object[3];
            v331[0] = v831;
            v331[1] = "\u00c9";
            v331[2] = v329;
            v827 = InternalUtil.invokeMethodHandle();
            v827 = InternalUtil.spreadOf();
            v335 = NewGlobalRef(v827);
            v827 = sub_46EF4360ED20(a1, 31124, v335);
        }
        v47 = new Object[3];
        v47[0] = v44;
        v52 = Long.valueOf();
        v47[1] = v52;
        v53 = Long.valueOf();
        v47[2] = v53;
        v57 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(31126, v827))) == 0) {
            v831 = Object.lookup();
            v338 = new Class[3];
            v341 = env;
            NativeSupport.raw(a1, v338, 0, MethodHandles.Lookup.class);
            v338[1] = String.class;
            v338[2] = MethodType.class;
            v346 = MethodType.methodType();
            v829 = v831.findStatic();
            v349 = new Class[4];
            v349[0] = Object.class;
            v351 = env;
            NativeSupport.raw(a1, v349, 1, Object.class);
            v349[2] = Long.TYPE;
            v349[3] = Long.TYPE;
            v359 = MethodType.methodType();
            v361 = new Object[3];
            v361[0] = v831;
            v361[1] = "\u00c9";
            v361[2] = v359;
            v827 = InternalUtil.invokeMethodHandle();
            v827 = InternalUtil.spreadOf();
            v365 = NewGlobalRef(v827);
            v827 = sub_46EF4360ED20(a1, 31126, v365);
        }
        v59 = new Object[4];
        v59[0] = v57;
        v59[1] = arg0[1];
        v64 = Long.valueOf();
        v59[2] = v64;
        v65 = Long.valueOf();
        v59[3] = v65;
        v831 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(31127, v827))) == 0) {
            v828 = Object.lookup();
            v71 = new Class[3];
            v71[0] = MethodHandles.Lookup.class;
            v71[1] = String.class;
            v71[2] = MethodType.class;
            v77 = MethodType.methodType();
            v828 = v828.findStatic();
            v81 = new Class[2];
            v81[0] = Long.TYPE;
            v81[1] = Long.TYPE;
            v88 = MethodType.methodType();
            v90 = new Object[3];
            v90[0] = v828;
            v91 = &aWd[2];
            v90[1] = v91;
            v90[2] = v88;
            v827 = InternalUtil.invokeMethodHandle();
            v827 = InternalUtil.spreadOf();
            v94 = NewGlobalRef(v827);
            v827 = sub_46EF4360ED20(a1, 31127, v94);
        }
        v96 = new Object[2];
        v101 = Long.valueOf();
        v96[0] = v101;
        v102 = Long.valueOf();
        v96[1] = v102;
        v829 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(31128, v827))) == 0) {
            v830 = Object.lookup();
            return false;
            v107 = new Class[3];
            v107[0] = MethodHandles.Lookup.class;
            v107[1] = String.class;
            v107[2] = MethodType.class;
            v113 = MethodType.methodType();
            v830 = v830.findStatic();
            v120 = new Class[3];
            v120[0] = Object.class;
            v120[1] = Long.TYPE;
            v120[2] = Long.TYPE;
            v129 = MethodType.methodType();
            v131 = new Object[3];
            v131[0] = v830;
            v131[1] = "\u00c9";
            v131[2] = v129;
            v827 = InternalUtil.invokeMethodHandle();
            v827 = InternalUtil.spreadOf();
            v135 = NewGlobalRef(v827);
            v827 = sub_46EF4360ED20(a1, 31128, v135);
        }
        v138 = new Object[3];
        v138[0] = v829;
        v143 = Long.valueOf();
        v138[1] = v143;
        v144 = Long.valueOf();
        v138[2] = v144;
        v829 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(31130, v827))) == 0) {
            v830 = Object.lookup();
            return false;
            v149 = new Class[3];
            v149[0] = MethodHandles.Lookup.class;
            v149[1] = String.class;
            v149[2] = MethodType.class;
            v155 = MethodType.methodType();
            v830 = v830.findStatic();
            v162 = new Class[4];
            v162[0] = Object.class;
            v162[1] = Object.class;
            v162[2] = Long.TYPE;
            v162[3] = Long.TYPE;
            v172 = MethodType.methodType();
            v174 = new Object[3];
            v174[0] = v830;
            v174[1] = "\u00c9";
            v174[2] = v172;
            v827 = InternalUtil.invokeMethodHandle();
            v827 = InternalUtil.spreadOf();
            v178 = NewGlobalRef(v827);
            v827 = sub_46EF4360ED20(a1, 31130, v178);
        }
        v182 = new Object[4];
        v182[0] = v829;
        v183 = env;
        NativeSupport.raw(a1, v182, 1, v831);
        v188 = Long.valueOf();
        v182[2] = v188;
        v189 = Long.valueOf();
        v182[3] = v189;
        v828 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(31131, v827))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_200;
            }
            if (lookup == 0) {
                // goto LABEL_200;
            }
            v829 = Object.lookup();
            // goto LABEL_200;
            v195 = env;
            if (Class.class == 0) {
                // goto LABEL_313;
            }
            v196 = NativeSupport.raw(a1, 3, Class.class, 0);
            v195 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_313;
            }
            NativeSupport.raw(a1, v196, 0, MethodHandles.Lookup.class);
            v195 = env;
            if (String.class == 0) {
                // goto LABEL_313;
            }
            NativeSupport.raw(a1, v196, 1, String.class);
            v195 = env;
            if (MethodType.class == 0) {
                // goto LABEL_313;
            }
            NativeSupport.raw(a1, v196, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_200;
            }
            v202 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_200;
            }
            if (lk.class == 0) {
                // goto LABEL_200;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_200;
            }
            v206 = env;
            if (self.findStatic == 0) {
                v238 = NativeSupport.raw(a1);
                // goto LABEL_326;
            }
            v804 = NativeSupport.raw(a1, "a");
            v829 = v829.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_200;
            }
            if (CNH.class == 0) {
                // goto LABEL_200;
            }
            v195 = env;
            if (Class.class == 0) {
                // goto LABEL_313;
            }
            v210 = NativeSupport.raw(a1, 2, Class.class, 0, v804, v202, MethodHandles.Lookup.class);
            if (Long.class == 0) {
                // label LABEL_200:
                v238 = NativeSupport.exceptionOccurred();
                // goto LABEL_326;
            }
            v214 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_325;
            }
            v216 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v210[0] = v216;
            v210[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_200;
            }
            v219 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_200;
            }
            v195 = env;
            if (Object.class == 0) {
                // label LABEL_313:
                v238 = NativeSupport.raw(a1);
                // goto LABEL_326;
            }
            v221 = NativeSupport.raw(a1, 3, Object.class, 0, v210);
            v221[0] = v829;
            v221[1] = "\u00c7";
            v221[2] = v219;
            if (InternalUtil.class == 0) {
                // goto LABEL_200;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_200;
            }
            v827 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_200;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_200;
            }
            v827 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_200;
            }
            v227 = NewGlobalRef(v827);
            v827 = sub_46EF4360ED20(a1, 31131, v227);
        }
        v229 = env;
        if (Object.class != 0) {
            v230 = NativeSupport.raw(a1, 2, Object.class, 0, v182);
            v236 = Long.valueOf();
            v230[0] = v236;
            if (NativeSupport.hasException()) {
                // goto LABEL_200;
            }
            v237 = Long.valueOf();
            v230[1] = v237;
            if (NativeSupport.hasException()) {
                // goto LABEL_200;
            }
            v371 = InternalUtil.invokeSpread();
            v373 = env;
            if (NativeSupport.hasException()) {
                v238 = NativeSupport.raw(a1);
                // goto LABEL_326;
            }
            v377 = NativeSupport.raw(a1);
            v214 = env;
            if (v377 != 0) {
                // label LABEL_325:
                v238 = NativeSupport.raw(a1);
                // label LABEL_326:
                v379 = env;
                if (MatchException.class != 0) {
                    if ((NativeSupport.raw(a1, v238, MatchException.class)) != 0) {
                        // goto LABEL_328;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                // label LABEL_541:
                Throw(v238);
                return false;
            }
            if ((((NativeSupport.raw(a1, v831, v371)) != 0) || (((v32 == 0) && (v27 >= 0)) && (v828 == 0))) || (v828 == arg0[1])) {
                return false;
            }
            if (((int)(NativeSupport.raw(31138, v827))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_532;
                }
                if (lookup == 0) {
                    // goto LABEL_532;
                }
                v828 = Object.lookup();
                // goto LABEL_532;
                v440 = env;
                if (Class.class == 0) {
                    // goto LABEL_533;
                }
                v441 = NativeSupport.raw(a1, 3, Class.class, 0);
                v440 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_533;
                }
                NativeSupport.raw(a1, v441, 0, MethodHandles.Lookup.class);
                v440 = env;
                if (String.class == 0) {
                    // goto LABEL_533;
                }
                NativeSupport.raw(a1, v441, 1, String.class);
                v440 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_533;
                }
                NativeSupport.raw(a1, v441, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_532;
                }
                v447 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_532;
                }
                // goto LABEL_532;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_532;
                }
                v449 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_539;
                }
                v814 = NativeSupport.raw(a1, "a");
                v828 = v828.findStatic();
                // goto LABEL_532;
                v440 = env;
                if (Class.class == 0) {
                    // goto LABEL_533;
                }
                v453 = NativeSupport.raw(a1, 2, Class.class, 0, v814, v447, MethodHandles.Lookup.class);
                if (Long.class == 0) {
                    // goto LABEL_532;
                }
                v457 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_538;
                }
                v459 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v453[0] = v459;
                v453[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_532;
                }
                v462 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_532;
                }
                v440 = env;
                if (Object.class == 0) {
                    // goto LABEL_533;
                }
                v464 = NativeSupport.raw(a1, 3, Object.class, 0, v453);
                v464[0] = v828;
                v465 = &aWd[2];
                v464[1] = v465;
                v464[2] = v462;
                if (InternalUtil.class == 0) {
                    // goto LABEL_532;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_532;
                }
                v827 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_532;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_532;
                }
                v827 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_532;
                }
                v470 = NewGlobalRef(v827);
                v827 = sub_46EF4360ED20(a1, 31138, v470);
            }
            v472 = env;
            if (Object.class == 0) {
                // goto LABEL_591;
            }
            v473 = NativeSupport.raw(a1, 2, Object.class, 0, v230);
            if (Long.class == 0) {
                // goto LABEL_559;
            }
            if (Long.class == 0) {
                // goto LABEL_559;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_559;
            }
            v479 = Long.valueOf();
            v473[0] = v479;
            if (NativeSupport.hasException()) {
                // goto LABEL_532;
            }
            v480 = Long.valueOf();
            v473[1] = v480;
            if (NativeSupport.hasException()) {
                // goto LABEL_532;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_559;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_559;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_559;
            }
            v828 = InternalUtil.invokeSpread();
            v485 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_497;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_532;
            }
            if (((int)(NativeSupport.raw(31141, v827))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_532;
                }
                if (lookup == 0) {
                    // goto LABEL_532;
                }
                v488 = Object.lookup();
                // goto LABEL_532;
                v440 = env;
                if (Class.class == 0) {
                    // goto LABEL_533;
                }
                v490 = NativeSupport.raw(a1, 3, Class.class, 0);
                v440 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_533;
                }
                NativeSupport.raw(a1, v490, 0, MethodHandles.Lookup.class);
                v440 = env;
                if (String.class == 0) {
                    // goto LABEL_533;
                }
                NativeSupport.raw(a1, v490, 1, String.class);
                v440 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_533;
                }
                NativeSupport.raw(a1, v490, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_532;
                }
                v496 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_532;
                }
                // goto LABEL_532;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_532;
                }
                v449 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_539;
                }
                v817 = NativeSupport.raw(a1, "a");
                v829 = v488.findStatic();
                // goto LABEL_532;
                v440 = env;
                if (Class.class == 0) {
                    // goto LABEL_533;
                }
                v501 = NativeSupport.raw(a1, 3, Class.class, 0, v817, v496, MethodHandles.Lookup.class);
                v440 = env;
                if (Object.class == 0) {
                    // goto LABEL_533;
                }
                NativeSupport.raw(a1, v501, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_532;
                }
                v457 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_538;
                }
                v507 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v501[1] = v507;
                v501[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_532;
                }
                v510 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_532;
                }
                v440 = env;
                if (Object.class == 0) {
                    // goto LABEL_533;
                }
                v512 = NativeSupport.raw(a1, 3, Object.class, 0, v501);
                v512[0] = v488;
                v512[1] = "\u00c9";
                v512[2] = v510;
                if (InternalUtil.class == 0) {
                    // goto LABEL_532;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_532;
                }
                v827 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_532;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_532;
                }
                v827 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_532;
                }
                v518 = NewGlobalRef(v827);
                v827 = sub_46EF4360ED20(a1, 31141, v518);
            }
            v472 = env;
            if (Object.class == 0) {
                // goto LABEL_591;
            }
            v521 = NativeSupport.raw(a1, 3, Object.class, 0, v473);
            v521[0] = v828;
            if (Long.class == 0) {
                // goto LABEL_559;
            }
            if (Long.class == 0) {
                // goto LABEL_559;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_559;
            }
            v527 = Long.valueOf();
            v521[1] = v527;
            if (NativeSupport.hasException()) {
                // goto LABEL_532;
            }
            v528 = Long.valueOf();
            v521[2] = v528;
            if (NativeSupport.hasException()) {
                // goto LABEL_532;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_559;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_559;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_559;
            }
            v828 = InternalUtil.invokeSpread();
            v485 = env;
            if (NativeSupport.hasException()) {
                // label LABEL_497:
                v577 = NativeSupport.raw(a1);
                // goto LABEL_534;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_532;
            }
            if (((int)(NativeSupport.raw(31143, v827))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_532;
                }
                if (lookup == 0) {
                    // goto LABEL_532;
                }
                v534 = Object.lookup();
                // goto LABEL_532;
                v440 = env;
                if (Class.class == 0) {
                    // goto LABEL_533;
                }
                v536 = NativeSupport.raw(a1, 3, Class.class, 0);
                v440 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_533;
                }
                NativeSupport.raw(a1, v536, 0, MethodHandles.Lookup.class);
                v440 = env;
                if (String.class == 0) {
                    // goto LABEL_533;
                }
                NativeSupport.raw(a1, v536, 1, String.class);
                v440 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_533;
                }
                NativeSupport.raw(a1, v536, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_532;
                }
                v542 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_532;
                }
                // goto LABEL_532;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_532;
                }
                v449 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_539;
                }
                v819 = NativeSupport.raw(a1, "a");
                v829 = v534.findStatic();
                // goto LABEL_532;
                v440 = env;
                if (Class.class == 0) {
                    // goto LABEL_533;
                }
                v547 = NativeSupport.raw(a1, 2, Class.class, 0, v819, v542, MethodHandles.Lookup.class);
                if (Long.class == 0) {
                    // goto LABEL_532;
                }
                v457 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_538;
                }
                v552 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v547[0] = v552;
                v547[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_532;
                }
                v555 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_532;
                }
                v440 = env;
                if (Object.class == 0) {
                    // goto LABEL_533;
                }
                v557 = NativeSupport.raw(a1, 3, Object.class, 0, v547);
                v557[0] = v534;
                v557[1] = "\u00c7";
                v557[2] = v555;
                if (InternalUtil.class == 0) {
                    // goto LABEL_532;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_532;
                }
                v827 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_532;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_532;
                }
                v827 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_532;
                }
                v563 = NewGlobalRef(v827);
                v827 = sub_46EF4360ED20(a1, 31143, v563);
            }
            v472 = env;
            if (Object.class == 0) {
                // goto LABEL_591;
            }
            v565 = NativeSupport.raw(a1, 2, Object.class, 0, v521);
            if (Long.class == 0) {
                // goto LABEL_559;
            }
            if (Long.class == 0) {
                // goto LABEL_559;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_559;
            }
            v571 = Long.valueOf();
            v565[0] = v571;
            if (NativeSupport.hasException()) {
                // goto LABEL_532;
            }
            v572 = Long.valueOf();
            v565[1] = v572;
            if (NativeSupport.hasException()) {
                // goto LABEL_532;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_559;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_559;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_559;
            }
            v829 = InternalUtil.invokeSpread();
            v485 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_497;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_532;
            }
            if (((int)(NativeSupport.raw(31145, v827))) != 0) {
                // goto LABEL_546;
            }
            // label LABEL_559:
            v635 = NativeSupport.exceptionOccurred();
            // goto LABEL_560;
            v579 = Object.class.method();
            // goto LABEL_532;
            v440 = env;
            if (Class.class == 0) {
                // goto LABEL_533;
            }
            v581 = NativeSupport.raw(a1, 3, Class.class, 0);
            v440 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_533;
            }
            NativeSupport.raw(a1, v581, 0, MethodHandles.Lookup.class);
            v440 = env;
            if (String.class == 0) {
                // goto LABEL_533;
            }
            NativeSupport.raw(a1, v581, 1, String.class);
            v440 = env;
            if (MethodType.class == 0) {
                // goto LABEL_533;
            }
            NativeSupport.raw(a1, v581, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_532;
            }
            v587 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_532;
            }
            // goto LABEL_532;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_532;
            }
            v449 = env;
            NativeSupport.raw(a1, "a");
            v830 = v579.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_532;
            }
            if (Boolean.class == 0) {
                // goto LABEL_532;
            }
            v457 = env;
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v440 = env;
            v595 = NativeSupport.raw(a1, 5, Class.class, 0);
            v440 = env;
            NativeSupport.raw(a1, v595, 0, Object.class);
            v595[1] = Object.class;
            v595[2] = Object.class;
            v457 = env;
            v602 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v595[3] = v602;
            v595[4] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_532;
            }
            v605 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_532;
            }
            v440 = env;
            v607 = NativeSupport.raw(a1, 3, Object.class, 0, v595, v587);
            v607[0] = v579;
            v607[1] = "\u00c9";
            v607[2] = v605;
            if (InternalUtil.class == 0) {
                // goto LABEL_532;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_532;
            }
            v827 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_532;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_532;
            }
            v827 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_532;
            }
            v618 = NewGlobalRef(v827);
            v827 = sub_46EF4360ED20(a1, 31145, v618);
            // label LABEL_546:
            v472 = env;
            v622 = NativeSupport.raw(a1, 5, Object.class, 0, v565);
            v622[0] = v828;
            v622[1] = v831;
            v622[2] = v829;
            v628 = Long.valueOf();
            v622[3] = v628;
            v629 = Long.valueOf();
            v622[4] = v629;
            v633 = InternalUtil.invokeSpread();
            v633.booleanValue();
            return false;
            // goto LABEL_559;
            // label LABEL_591:
            v635 = NativeSupport.raw(a1);
            // label LABEL_560:
            v637 = env;
            if (MatchException.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_714;
            }
            if ((NativeSupport.raw(a1, v635, MatchException.class)) == 0) {
                v725 = v635 instanceof MatchException;
                // goto LABEL_667;
            }
            // label LABEL_562:
            if (((int)(NativeSupport.raw(31146, v827))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_663;
                }
                if (lookup == 0) {
                    // goto LABEL_663;
                }
                v640 = Object.lookup();
                // goto LABEL_663;
                v642 = env;
                if (Class.class == 0) {
                    // goto LABEL_657;
                }
                v643 = NativeSupport.raw(a1, 3, Class.class, 0);
                v642 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_657;
                }
                NativeSupport.raw(a1, v643, 0, MethodHandles.Lookup.class);
                v642 = env;
                if (String.class == 0) {
                    // goto LABEL_657;
                }
                NativeSupport.raw(a1, v643, 1, String.class);
                v642 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_657;
                }
                NativeSupport.raw(a1, v643, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_663;
                }
                v650 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_663;
                }
                // goto LABEL_663;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_663;
                }
                v652 = env;
                if (self.findStatic == 0) {
                    v726 = NativeSupport.raw(a1);
                    // label LABEL_665:
                    v376 = env;
                    if (MatchException.class == 0) {
                        // goto LABEL_713;
                    }
                    v725 = NativeSupport.raw(a1, v726, MatchException.class);
                    // goto LABEL_667;
                }
                v821 = NativeSupport.raw(a1, "a");
                v828 = v640.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_663:
                    v726 = NativeSupport.exceptionOccurred();
                    // goto LABEL_665;
                }
                if (MatchException.class == 0) {
                    // label LABEL_641:
                    v723 = NativeSupport.exceptionOccurred();
                    // goto LABEL_707;
                }
                v658 = env;
                if (Class.class == 0) {
                    // goto LABEL_643;
                }
                v659 = NativeSupport.raw(a1, 3, Class.class, 0, v821, v650, MethodHandles.Lookup.class);
                v658 = env;
                if (Object.class == 0) {
                    // goto LABEL_643;
                }
                NativeSupport.raw(a1, v659, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_590;
                }
                v664 = env;
                if (Long.TYPE == 0) {
                    v677 = NativeSupport.raw(a1);
                    // goto LABEL_644;
                }
                v666 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v659[1] = v666;
                v659[2] = Long.TYPE;
                // label LABEL_590:
                // label LABEL_644:
                v725 = v677 instanceof MatchException;
                // label LABEL_667:
                if (v725 == 0) {
                    // goto LABEL_714;
                }
                // label LABEL_668:
                if (((int)(NativeSupport.raw(31149, v827))) == 0) {
                    v748 = Object.lookup();
                    return false;
                    v750 = new Class[3];
                    v750[0] = MethodHandles.Lookup.class;
                    v750[1] = String.class;
                    v750[2] = MethodType.class;
                    v757 = MethodType.methodType();
                    return false;
                    v828 = v748.findStatic();
                    return false;
                    v762 = new Class[3];
                    v762[0] = Object.class;
                    v762[1] = Long.TYPE;
                    v762[2] = Long.TYPE;
                    v771 = MethodType.methodType();
                    v773 = new Object[3];
                    v773[0] = v748;
                    v774 = &aWd[2];
                    v773[1] = v774;
                    v773[2] = v771;
                    v827 = InternalUtil.invokeMethodHandle();
                    v827 = InternalUtil.spreadOf();
                    v779 = NewGlobalRef(v827);
                    v827 = sub_46EF4360ED20(a1, 31149, v779);
                }
                v781 = new Object[3];
                v781[0] = v677;
                v786 = Long.valueOf();
                v781[1] = v786;
                v787 = Long.valueOf();
                v781[2] = v787;
                v723 = InternalUtil.invokeSpread();
                if (v723 != 0) {
                    // label LABEL_707:
                    v791 = env;
                    // label LABEL_715:
                    NativeSupport.raw(a1, v723);
                    return false;
                }
                // goto LABEL_708;
                v658 = env;
                if (Object.class == 0) {
                    // label LABEL_643:
                    v677 = NativeSupport.raw(a1);
                    // goto LABEL_644;
                }
                v671 = NativeSupport.raw(a1, 3, Object.class, 0, v659);
                v671[0] = v640;
                v672 = &aWd[2];
                v671[1] = v672;
                v671[2] = v669;
                if (InternalUtil.class == 0) {
                    // goto LABEL_590;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_590;
                }
                v827 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_590;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_590;
                }
                v827 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_590;
                }
                v728 = NewGlobalRef(v827);
                v827 = sub_46EF4360ED20(a1, 31146, v728);
            }
            v642 = env;
            v730 = NativeSupport.raw(a1, 3, Object.class, 0);
            v730[0] = v677;
            v736 = Long.valueOf();
            v730[1] = v736;
            v737 = Long.valueOf();
            v730[2] = v737;
            v741 = InternalUtil.invokeSpread();
            v743 = env;
            if (NativeSupport.hasException()) {
                v726 = NativeSupport.raw(a1);
                // goto LABEL_665;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v741 != 0) {
                    Throw(v741);
                } else {
                    v745 = env;
                    if (NullPointerException.class == 0) {
                        v726 = NativeSupport.raw(a1);
                        // goto LABEL_665;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // goto LABEL_663;
            // label LABEL_657:
            v726 = NativeSupport.raw(a1);
            // goto LABEL_665;
            // goto LABEL_533;
            // goto LABEL_538;
            // label LABEL_532:
            v577 = NativeSupport.exceptionOccurred();
            // goto LABEL_534;
            // label LABEL_533:
            v577 = NativeSupport.raw(a1);
            // goto LABEL_534;
            // label LABEL_538:
            v577 = NativeSupport.raw(a1);
            // goto LABEL_534;
            // label LABEL_539:
            v577 = NativeSupport.raw(a1);
            // label LABEL_534:
            v614 = env;
            if (MatchException.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_541;
            }
            if ((NativeSupport.raw(a1, v577, MatchException.class)) == 0) {
                if ((v577 instanceof MatchException) == 0) {
                    // goto LABEL_541;
                }
                // goto LABEL_668;
            }
            // goto LABEL_562;
            v367 = NativeSupport.exceptionOccurred();
        } else {
            v367 = NativeSupport.raw(a1);
        }
        v376 = env;
        if (MatchException.class == 0) {
            // label LABEL_713:
            NativeSupport.raw(a1);
            // goto LABEL_714;
        }
        if ((NativeSupport.raw(a1, v367, MatchException.class)) == 0) {
            // goto LABEL_714;
        }
        // label LABEL_328:
        if (((int)(NativeSupport.raw(31133, v827))) != 0) {
            // goto LABEL_365;
        }
        if (Object.class == 0) {
            // goto LABEL_544;
        }
        if (lookup == 0) {
            // goto LABEL_544;
        }
        v381 = Object.lookup();
        // goto LABEL_544;
        v383 = env;
        if (Class.class == 0) {
            // goto LABEL_498;
        }
        v384 = NativeSupport.raw(a1, 3, Class.class, 0);
        v383 = env;
        // label LABEL_498:
        v419 = NativeSupport.raw(a1);
        // goto LABEL_593;
        NativeSupport.raw(a1, v384, 2, v387);
        if (methodType == 0) {
            // goto LABEL_544;
        }
        v391 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_544;
        }
        // goto LABEL_544;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_544;
        }
        v393 = env;
        if (self.findStatic == 0) {
            v419 = NativeSupport.raw(a1);
            // goto LABEL_593;
        }
        v812 = NativeSupport.raw(a1, "a");
        v828 = v381.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_544;
        }
        if (MatchException.class == 0) {
            // goto LABEL_641;
        }
        v399 = env;
        if (Class.class == 0) {
            // goto LABEL_362;
        }
        v400 = NativeSupport.raw(a1, 3, Class.class, 0, v812, v391, MethodHandles.Lookup.class);
        v399 = env;
        if (Object.class == 0) {
            // goto LABEL_362;
        }
        NativeSupport.raw(a1, v400, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_356;
        }
        v405 = env;
        if (Long.TYPE == 0) {
            v418 = NativeSupport.raw(a1);
            // goto LABEL_363;
        }
        v407 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v400[1] = v407;
        v400[2] = Long.TYPE;
        // label LABEL_356:
        // label LABEL_363:
        v421 = v418 instanceof MatchException;
        // goto LABEL_595;
        v399 = env;
        if (Object.class == 0) {
            // label LABEL_362:
            v418 = NativeSupport.raw(a1);
            // goto LABEL_363;
        }
        v412 = NativeSupport.raw(a1, 3, Object.class, 0, v400);
        v412[0] = v381;
        v413 = &aWd[2];
        v412[1] = v413;
        v412[2] = v410;
        if (InternalUtil.class == 0) {
            // goto LABEL_356;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_356;
        }
        v827 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_356;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_356;
        }
        v827 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_356;
        }
        v422 = NewGlobalRef(v827);
        v827 = sub_46EF4360ED20(a1, 31133, v422);
        // label LABEL_365:
        v383 = env;
        if (Object.class == 0) {
            // goto LABEL_498;
        }
        v424 = NativeSupport.raw(a1, 3, Object.class, 0);
        v424[0] = v367;
        if (Long.class == 0) {
            // goto LABEL_544;
        }
        if (Long.class == 0) {
            // goto LABEL_544;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_544;
        }
        v430 = Long.valueOf();
        v424[1] = v430;
        if (NativeSupport.hasException()) {
            // goto LABEL_544;
        }
        v431 = Long.valueOf();
        v424[2] = v431;
        if (NativeSupport.hasException()) {
            // goto LABEL_544;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_544;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_544;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_544;
        }
        v435 = InternalUtil.invokeSpread();
        v437 = env;
        if (NativeSupport.hasException()) {
            v419 = NativeSupport.raw(a1);
            // goto LABEL_593;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_544;
        }
        if (v435 != 0) {
            Throw(v435);
            // label LABEL_544:
            v419 = NativeSupport.exceptionOccurred();
            // goto LABEL_593;
        }
        v617 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_544;
        v419 = NativeSupport.raw(a1);
        // label LABEL_593:
        v376 = env;
        if (MatchException.class == 0) {
            // goto LABEL_713;
        }
        v421 = NativeSupport.raw(a1, v419, MatchException.class);
        // label LABEL_595:
        if (v421 == 0) {
            // label LABEL_714:
            v791 = env;
            // goto LABEL_715;
        }
        if (((int)(NativeSupport.raw(31137, v827))) == 0) {
            v680 = Object.lookup();
            return false;
            v682 = new Class[3];
            v682[0] = MethodHandles.Lookup.class;
            v682[1] = String.class;
            v682[2] = MethodType.class;
            v689 = MethodType.methodType();
            return false;
            v828 = v680.findStatic();
            return false;
            v694 = new Class[3];
            v694[0] = Object.class;
            v694[1] = Long.TYPE;
            v694[2] = Long.TYPE;
            v703 = MethodType.methodType();
            v705 = new Object[3];
            v705[0] = v680;
            v706 = &aWd[2];
            v705[1] = v706;
            v705[2] = v703;
            v827 = InternalUtil.invokeMethodHandle();
            v827 = InternalUtil.spreadOf();
            v711 = NewGlobalRef(v827);
            v827 = sub_46EF4360ED20(a1, 31137, v711);
        }
        v713 = new Object[3];
        v713[0] = v419;
        v718 = Long.valueOf();
        v713[1] = v718;
        v719 = Long.valueOf();
        v713[2] = v719;
        v723 = InternalUtil.invokeSpread();
        if (v723 == 0) {
            // label LABEL_710:
            return false;
        }
        // goto LABEL_707;
    }

    // native EA: 0x46ef3bdb2560  ((La/i9;La/i9;)Z)
    // lift confidence: low
    public static boolean j(i9 arg0, i9 arg1) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v25;
            long v30;
            long v31;
            long v35;
            long v37;
            long v53;
            long v54;
            long v64;
            long v69;
            long v70;
            int v80;
            long v82;
            long v84;
            long v91;
            long v96;
            long v102;
            long v105;
            long v107;
            long v108;
            long v113;
            long v115;
            long v116;
            long v122;
            long v123;
            long v125;
            long v127;
            long v129;
            long v135;
            long v136;
            long v140;
            long v143;
            long v145;
            long v151;
            long v156;
            long v159;
            long v167;
            long v169;
            long v175;
            long v177;
            long v178;
            long v179;
            long v181;
            long v183;
            long v187;
            long v188;
            long v194;
            long v195;
            long v199;
            long v201;
            long v202;
            byte v203;
            long v205;
            long v206;
            long v212;
            long v214;
            long v218;
            long v223;
            long v224;
            long v228;
            long v230;
            long v236;
            long v238;
            long v241;
            long v245;
            long v247;
            long v253;
            long v254;
            long v259;
            long v261;
            long v264;
            long v265;
            long v267;
            long v269;
            long v274;
            long v275;
            long v279;
            long v281;
            long v283;
            long v290;
            long v295;
            long v304;
            long v306;
            long v307;
            long v312;
            long v320;
            long v322;
            long v328;
            long v336;
            long v344;
            long v347;
            long v349;
            long v355;
            long v357;
            long v361;
            long v364;
            long v369;
            long v370;
            long v374;
            long v376;
            long v378;
            long v385;
            long v390;
            long v399;
            long v401;
            long v402;
            long v407;
            long v409;
            long v410;
            long v414;
            long v415;
            long v421;
            long v422;
            long v426;
            long v428;
            long v429;
            byte v430;
            long v432;
            long v433;
            long v438;
            long v442;
            long v449;
            long v451;
            long v457;
            long v458;
            long v463;
            long v465;
            long v468;
            long v469;
            long v472;
            long v473;
            long v479;
            long v480;
            long v484;
            long v486;
            long v487;
            long v489;
            long v496;
            long v498;
            long v503;
            long v504;
            long v509;
            long v511;
            long v514;
            long v515;
            long v518;
            long v520;
            long v527;
            long v532;
            long v541;
            long v543;
            long v544;
            long v550;
            long v552;
            long v554;
            long v555;
            long v560;
            long v563;
            long v564;
            long v569;
            long v576;
            long v578;
            long v582;
            long v584;
            long v589;
            Object[] v590 = new Object[7];
            long v591;
            long v593;
            long v594;

        if (lk.class == 0) {
            // goto LABEL_4;
        }
        if (lk.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v10 = lk.a ^ 0x21F7864E0850;
        if (((int)(NativeSupport.raw(31125, v589))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v82 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v84 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v84[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v84[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v84[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v91 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v594 = v82.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v96 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v102 = GetStaticObjectField(Long.class);
            v96[0] = v102;
            v96[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v105 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v107 = new Object[3];
            v107[0] = v82;
            v108 = &aWd[2];
            v107[1] = v108;
            v107[2] = v105;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v589 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v589 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v113 = NewGlobalRef(v589);
            v589 = sub_46EF4360ED20(a1, 31125, v113);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v12 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v17 = Long.valueOf();
        v12[0] = v17;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v18 = Long.valueOf();
        v12[1] = v18;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v22 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (v22 != 0) {
            // goto LABEL_18;
        }
        if (((int)(NativeSupport.raw(31129, v589))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_177;
            }
            if (lookup == 0) {
                // goto LABEL_177;
            }
            v177 = Object.lookup();
            // goto LABEL_177;
            v205 = env;
            if (Class.class == 0) {
                // goto LABEL_327;
            }
            v206 = NativeSupport.raw(a1, 3, Class.class, 0);
            v205 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_327;
            }
            NativeSupport.raw(a1, v206, 0, MethodHandles.Lookup.class);
            v205 = env;
            if (String.class == 0) {
                // goto LABEL_327;
            }
            NativeSupport.raw(a1, v206, 1, String.class);
            v205 = env;
            if (MethodType.class == 0) {
                // goto LABEL_327;
            }
            NativeSupport.raw(a1, v206, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_177;
            }
            v212 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_177;
            }
            // goto LABEL_177;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_177;
            }
            v214 = env;
            if (self.findStatic == 0) {
                // goto LABEL_328;
            }
            v576 = NativeSupport.raw(a1, "a");
            v177.findStatic();
            // goto LABEL_177;
            v205 = env;
            if (Class.class == 0) {
                // goto LABEL_327;
            }
            v218 = NativeSupport.raw(a1, 3, Class.class, 0, v576, v212, MethodHandles.Lookup.class, v589);
            v205 = env;
            if (Object.class == 0) {
                // goto LABEL_327;
            }
            NativeSupport.raw(a1, v218, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_177;
            }
            v223 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_333;
            }
            v224 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v218[1] = v224;
            v218[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_177;
            }
            v228 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_177;
            }
            v205 = env;
            if (Object.class == 0) {
                // goto LABEL_327;
            }
            v230 = NativeSupport.raw(a1, 3, Object.class, 0, v218);
            v230[0] = v177;
            v230[1] = "\u00c9";
            v230[2] = v228;
            if (InternalUtil.class == 0) {
                // goto LABEL_177;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_177;
            }
            v589 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_177;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_177;
            }
            v589 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_177;
            }
            v236 = NewGlobalRef(v589);
            v589 = sub_46EF4360ED20(a1, 31129, v236);
        }
        v115 = env;
        if (Object.class == 0) {
            // label LABEL_183:
            v183 = NativeSupport.raw(a1);
            // label LABEL_184:
            v181 = env;
            if ((NativeSupport.raw(a1, v183, MatchException.class)) == 0) {
                v203 = v183 instanceof MatchException;
                // label LABEL_252:
                if (v203 != 0) {
                    // label LABEL_253:
                    // label LABEL_254:
                    if (((int)(NativeSupport.raw(31135, v589))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        if (lookup == 0) {
                            // goto LABEL_4;
                        }
                        v281 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v283 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_4;
                        }
                        v283[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        v283[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v283[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_4;
                        }
                        v290 = MethodType.methodType();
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
                        v281.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v295 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v295[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_4;
                        }
                        v295[1] = Long.TYPE;
                        v295[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v304 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v306 = new Object[3];
                        v306[0] = v281;
                        v307 = &aWd[2];
                        v306[1] = v307;
                        v306[2] = v304;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_4;
                        }
                        v589 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_4;
                        }
                        v589 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v312 = NewGlobalRef(v589);
                        // label LABEL_294:
                        v589 = sub_46EF4360ED20(a1, 31135, v312);
                    }
                    // label LABEL_255:
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v269 = new Object[3];
                    v269[0] = v183;
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_4;
                    }
                    v274 = Long.valueOf();
                    v269[1] = v274;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v275 = Long.valueOf();
                    v269[2] = v275;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_4;
                    }
                    v279 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (v279 != 0) {
                        // label LABEL_265:
                        Throw();
                        // goto LABEL_4;
                    }
                    // goto LABEL_295;
                }
                // label LABEL_526:
                Throw(v183);
                // goto LABEL_4;
            }
            // goto LABEL_186;
            // label LABEL_408:
            NativeSupport.raw(a1);
            // goto LABEL_409;
        }
        v116 = NativeSupport.raw(a1, 3, Object.class, 0, v12);
        v116[0] = 0x9F0158B02A191D92;
        if (Long.class == 0) {
            // goto LABEL_182;
        }
        if (Long.class == 0) {
            // goto LABEL_182;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_182;
        }
        v122 = Long.valueOf();
        v116[1] = v122;
        if (NativeSupport.hasException()) {
            // goto LABEL_177;
        }
        v123 = Long.valueOf();
        v116[2] = v123;
        if (NativeSupport.hasException()) {
            // goto LABEL_177;
        }
        // label LABEL_182:
        v183 = NativeSupport.exceptionOccurred();
        // goto LABEL_184;
        v127 = v125.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_177;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_177;
        }
        if (((int)(NativeSupport.raw(31132, v589))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_177;
            }
            if (lookup == 0) {
                // goto LABEL_177;
            }
            v320 = Object.lookup();
            // goto LABEL_177;
            v205 = env;
            if (Class.class == 0) {
                // goto LABEL_327;
            }
            v322 = NativeSupport.raw(a1, 3, Class.class, 0);
            v205 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_327;
            }
            NativeSupport.raw(a1, v322, 0, MethodHandles.Lookup.class);
            v205 = env;
            if (String.class == 0) {
                // goto LABEL_327;
            }
            NativeSupport.raw(a1, v322, 1, String.class);
            v205 = env;
            if (MethodType.class == 0) {
                // goto LABEL_327;
            }
            NativeSupport.raw(a1, v322, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_177;
            }
            v328 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_177;
            }
            // goto LABEL_177;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_177;
            }
            v214 = env;
            NativeSupport.raw(a1, "a");
            v320.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_177;
            }
            if (Boolean.class == 0) {
                // goto LABEL_177;
            }
            v223 = env;
            v593 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v205 = env;
            v336 = NativeSupport.raw(a1, 4, Class.class, 0);
            v205 = env;
            NativeSupport.raw(a1, v336, 0, Object.class);
            v336[1] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_177;
            }
            v223 = env;
            v344 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v336[2] = v344;
            v336[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_177;
            }
            v347 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_177;
            }
            v205 = env;
            v349 = NativeSupport.raw(a1, 3, Object.class, 0, v336, v328);
            v349[0] = v320;
            v349[1] = "\u00c9";
            v349[2] = v347;
            if (InternalUtil.class == 0) {
                // goto LABEL_177;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_177;
            }
            v589 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_177;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_177;
            }
            v589 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_177;
            }
            v355 = NewGlobalRef(v589);
            v589 = sub_46EF4360ED20(a1, 31132, v355);
            // goto LABEL_131;
            // goto LABEL_327;
            // goto LABEL_333;
            // label LABEL_327:
            v178 = NativeSupport.raw(a1);
            // goto LABEL_178;
            // label LABEL_333:
            v178 = NativeSupport.raw(a1);
            // label LABEL_178:
            v181 = env;
            if ((NativeSupport.raw(a1, v178, MatchException.class)) == 0) {
                if ((v178 instanceof MatchException) == 0) {
                    // goto LABEL_526;
                }
                // goto LABEL_253;
            }
            // label LABEL_186:
            if (((int)(NativeSupport.raw(31134, v589))) != 0) {
                // goto LABEL_187;
            }
            // label LABEL_203:
            v202 = NativeSupport.exceptionOccurred();
            // label LABEL_250:
            v267 = env;
            if (MatchException.class == 0) {
                // label LABEL_525:
                NativeSupport.raw(a1);
                // goto LABEL_526;
            }
            v203 = NativeSupport.raw(a1, v202, MatchException.class);
            // goto LABEL_252;
            v187 = env;
            if (Class.class == 0) {
                // goto LABEL_249;
            }
            v238 = NativeSupport.raw(a1, 3, Class.class, 0);
            v187 = env;
            // label LABEL_249:
            v202 = NativeSupport.raw(a1);
            // goto LABEL_250;
            NativeSupport.raw(a1, v238, 2, v241);
            if (methodType == 0) {
                // goto LABEL_203;
            }
            v245 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_203;
            }
            // goto LABEL_203;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_203;
            }
            v247 = env;
            if (self.findStatic == 0) {
                v202 = NativeSupport.raw(a1);
                // goto LABEL_250;
            }
            v578 = NativeSupport.raw(a1, "a");
            v201.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_203;
            }
            v253 = env;
            v254 = NativeSupport.raw(a1, 3, Class.class, 0, v578, v245, MethodHandles.Lookup.class);
            v253 = env;
            NativeSupport.raw(a1, v254, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_248;
            }
            v259 = env;
            if (Long.TYPE == 0) {
                v265 = NativeSupport.raw(a1);
                // goto LABEL_425;
            }
            v261 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v254[1] = v261;
            v254[2] = Long.TYPE;
            // label LABEL_248:
            // label LABEL_425:
            if ((v265 instanceof MatchException) == 0) {
                // label LABEL_559:
                Throw(v265);
                // goto LABEL_4;
            }
            // goto LABEL_254;
            v253 = env;
            v432 = NativeSupport.raw(a1, 3, Object.class, 0, v254);
            v432[0] = v201;
            v433 = &aWd[2];
            v432[1] = v433;
            v432[2] = v264;
            v589 = InternalUtil.invokeMethodHandle();
            v589 = InternalUtil.spreadOf();
            v438 = NewGlobalRef(v589);
            v589 = sub_46EF4360ED20(a1, 31134, v438);
            // label LABEL_187:
            v187 = env;
            v188 = NativeSupport.raw(a1, 3, Object.class, 0);
            v188[0] = v265;
            v194 = Long.valueOf();
            v188[1] = v194;
            v195 = Long.valueOf();
            v188[2] = v195;
            v199 = InternalUtil.invokeSpread();
            if (v199 != 0) {
                Throw();
            } else {
                v357 = env;
                if (NullPointerException.class == 0) {
                    v202 = NativeSupport.raw(a1);
                    // goto LABEL_250;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_203;
            // goto LABEL_249;
            // goto LABEL_248;
            v265 = NativeSupport.raw(a1);
            // goto LABEL_425;
            // label LABEL_491:
            v179 = NativeSupport.exceptionOccurred();
            // label LABEL_409:
            // goto LABEL_526;
            // goto LABEL_408;
            // label LABEL_328:
            v178 = NativeSupport.raw(a1);
            // goto LABEL_178;
        }
        // label LABEL_131:
        v115 = env;
        if (Object.class == 0) {
            // goto LABEL_183;
        }
        v129 = NativeSupport.raw(a1, 4, Object.class, 0, v116);
        v129[0] = v199;
        v129[1] = 0x9F0158B02A191D92;
        if (Long.class == 0) {
            // goto LABEL_182;
        }
        if (Long.class == 0) {
            // goto LABEL_182;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_182;
        }
        v135 = Long.valueOf();
        v129[2] = v135;
        if (NativeSupport.hasException()) {
            // goto LABEL_177;
        }
        v136 = Long.valueOf();
        v129[3] = v136;
        if (NativeSupport.hasException()) {
            // goto LABEL_177;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_182;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_182;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_182;
        }
        v140 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_177:
            v178 = NativeSupport.exceptionOccurred();
            // goto LABEL_178;
        }
        if (Boolean.class == 0) {
            // goto LABEL_182;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_182;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_177;
        }
        if (((int)((int)(v140.booleanValue()))) == 0) {
            // label LABEL_427:
            if (0 != 0) {
                // label LABEL_384:
                PopLocalFrame(0);
            }
            return false;
        }
        // label LABEL_18:
        if (((int)(NativeSupport.raw(31136, v589))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v143 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v145 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v145[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v145[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v145[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v151 = MethodType.methodType();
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
            v143.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v156 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v159 = env;
            NativeSupport.raw(a1, v156, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v156[1] = Long.TYPE;
            v156[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v167 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v169 = new Object[3];
            v169[0] = v143;
            v169[1] = "\u00c9";
            v169[2] = v167;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v589 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v589 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v175 = NewGlobalRef(v589);
            v589 = sub_46EF4360ED20(a1, 31136, v175);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v25 = new Object[3];
        v25[0] = arg1;
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v30 = Long.valueOf();
        v25[1] = v30;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v31 = Long.valueOf();
        v25[2] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v35 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (List.class == 0) {
            // goto LABEL_4;
        }
        if (self.iterator == 0) {
            // goto LABEL_4;
        }
        if (v35 == 0) {
            // label LABEL_295:
            // label LABEL_296:
            // goto LABEL_297;
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v37 = v35.iterator();
        if (Iterator.class == 0) {
            // goto LABEL_4;
        }
        v594 = lk.a ^ 0x2AC4C6C4833E;
        v593 = lk.a ^ 0x36D0D27E75B9;
        while (1) {
            if (self.hasNext == 0) {
                // goto LABEL_4;
            }
            if ((v35.iterator()) == 0) {
                // goto LABEL_295;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)((int)(v35.iterator().hasNext()))) == 0) {
                // goto LABEL_383;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            if (v37 == 0) {
                // goto LABEL_295;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (R7.class == 0) {
                // goto LABEL_4;
            }
            if ((v37.next() instanceof R7) == 0) {
                // goto LABEL_296;
            }
            v591 = v37.next();
            if (v22 != 0) {
                break;
            }
            if (Object.class == 0) {
                // goto LABEL_334;
            }
            // goto LABEL_391;
            if (Long.class == 0) {
                // goto LABEL_391;
            }
            if (Long.class == 0) {
                // goto LABEL_391;
            }
            v69 = env;
            if (Long.valueOf == 0) {
                // goto LABEL_416;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_334;
            }
            v70 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+5);
            v593[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_334;
            }
            if (v591 == 0) {
                // goto LABEL_389;
            }
            v591[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_334;
            }
            if (arg1 == 0) {
                // goto LABEL_389;
            }
            arg1[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // label LABEL_334:
                v179 = NativeSupport.exceptionOccurred();
                v181 = env;
                if (MatchException.class == 0) {
                    // goto LABEL_408;
                }
                if ((NativeSupport.raw(a1, v179, MatchException.class)) == 0) {
                    if ((v179 instanceof MatchException) == 0) {
                        // goto LABEL_526;
                    }
                    // goto LABEL_453;
                }
                // label LABEL_394:
                if (((int)(NativeSupport.raw(31139, v589))) != 0) {
                    // label LABEL_395:
                    v414 = env;
                    v415 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v415[0] = v179;
                    v421 = Long.valueOf();
                    v415[1] = v421;
                    v422 = Long.valueOf();
                    v415[2] = v422;
                    v426 = InternalUtil.invokeSpread();
                    if (v426 != 0) {
                        Throw();
                        // goto LABEL_413;
                    }
                    v550 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_413;
                    v429 = NativeSupport.raw(a1);
                    // label LABEL_450:
                    v267 = env;
                    if (MatchException.class == 0) {
                        // goto LABEL_525;
                    }
                    v430 = NativeSupport.raw(a1, v429, MatchException.class);
                    // label LABEL_452:
                    if (v430 == 0) {
                        // goto LABEL_526;
                    }
                    // label LABEL_453:
                    // label LABEL_454:
                    if (((int)(NativeSupport.raw(31140, v589))) != 0) {
                        // label LABEL_455:
                        v472 = env;
                        v473 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v473[0] = v429;
                        v479 = Long.valueOf();
                        v473[1] = v479;
                        v480 = Long.valueOf();
                        v473[2] = v480;
                        v484 = InternalUtil.invokeSpread();
                        if (v484 != 0) {
                            Throw();
                            // goto LABEL_471;
                        }
                        v552 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_471;
                        v487 = NativeSupport.raw(a1);
                        // label LABEL_493:
                        v267 = env;
                        if (MatchException.class == 0) {
                            // goto LABEL_525;
                        }
                        if ((NativeSupport.raw(a1, v487, MatchException.class)) == 0) {
                            // goto LABEL_526;
                        }
                        // label LABEL_496:
                        if (((int)(NativeSupport.raw(31142, v589))) != 0) {
                            // goto LABEL_255;
                        }
                        v518 = Object.lookup();
                        v520 = new Class[3];
                        v520[0] = MethodHandles.Lookup.class;
                        v520[1] = String.class;
                        v520[2] = MethodType.class;
                        v527 = MethodType.methodType();
                        v518.findStatic();
                        v532 = new Class[3];
                        v532[0] = Object.class;
                        v532[1] = Long.TYPE;
                        v532[2] = Long.TYPE;
                        v541 = MethodType.methodType();
                        v543 = new Object[3];
                        v543[0] = v518;
                        v544 = &aWd[2];
                        v543[1] = v544;
                        v543[2] = v541;
                        v589 = InternalUtil.invokeMethodHandle();
                        v589 = InternalUtil.spreadOf();
                        v312 = NewGlobalRef(v589);
                        // goto LABEL_294;
                        // goto LABEL_4;
                        // label LABEL_471:
                        v487 = NativeSupport.exceptionOccurred();
                        // goto LABEL_493;
                        // label LABEL_492:
                        v487 = NativeSupport.raw(a1);
                        // goto LABEL_493;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_471;
                    }
                    if (lookup == 0) {
                        // goto LABEL_471;
                    }
                    v486 = Object.lookup();
                    // goto LABEL_471;
                    v472 = env;
                    if (Class.class == 0) {
                        // goto LABEL_492;
                    }
                    v489 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v472 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_492;
                    }
                    NativeSupport.raw(a1, v489, 0, MethodHandles.Lookup.class);
                    v472 = env;
                    if (String.class == 0) {
                        // goto LABEL_492;
                    }
                    NativeSupport.raw(a1, v489, 1, String.class);
                    v472 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_492;
                    }
                    NativeSupport.raw(a1, v489, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_471;
                    }
                    v496 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_471;
                    }
                    // goto LABEL_471;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_471;
                    }
                    v498 = env;
                    if (self.findStatic == 0) {
                        v487 = NativeSupport.raw(a1);
                        // goto LABEL_493;
                    }
                    v584 = NativeSupport.raw(a1, "a");
                    v486.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_471;
                    }
                    if (MatchException.class == 0) {
                        // goto LABEL_491;
                    }
                    v503 = env;
                    v504 = NativeSupport.raw(a1, 3, Class.class, 0, v584, v496, MethodHandles.Lookup.class);
                    v503 = env;
                    NativeSupport.raw(a1, v504, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_490;
                    }
                    v509 = env;
                    if (Long.TYPE == 0) {
                        v515 = NativeSupport.raw(a1);
                        // goto LABEL_557;
                    }
                    v511 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v504[1] = v511;
                    v504[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_490;
                    }
                    v514 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_490;
                    }
                    v503 = env;
                    v563 = NativeSupport.raw(a1, 3, Object.class, 0, v504);
                    v563[0] = v486;
                    v564 = &aWd[2];
                    v563[1] = v564;
                    v563[2] = v514;
                    v589 = InternalUtil.invokeMethodHandle();
                    v589 = InternalUtil.spreadOf();
                    v569 = NewGlobalRef(v589);
                    v589 = sub_46EF4360ED20(a1, 31140, v569);
                    // goto LABEL_455;
                    // label LABEL_490:
                    v515 = NativeSupport.exceptionOccurred();
                    // label LABEL_557:
                    if ((v515 instanceof MatchException) == 0) {
                        // goto LABEL_559;
                    }
                    // goto LABEL_496;
                    v515 = NativeSupport.raw(a1);
                    // goto LABEL_557;
                    // label LABEL_413:
                    v429 = NativeSupport.exceptionOccurred();
                    // goto LABEL_450;
                    // label LABEL_449:
                    v429 = NativeSupport.raw(a1);
                    // goto LABEL_450;
                }
                if (Object.class == 0) {
                    // goto LABEL_413;
                }
                if (lookup == 0) {
                    // goto LABEL_413;
                }
                v428 = Object.lookup();
                // goto LABEL_413;
                v414 = env;
                if (Class.class == 0) {
                    // goto LABEL_449;
                }
                v442 = NativeSupport.raw(a1, 3, Class.class, 0);
                v414 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_449;
                }
                NativeSupport.raw(a1, v442, 0, MethodHandles.Lookup.class);
                v414 = env;
                if (String.class == 0) {
                    // goto LABEL_449;
                }
                NativeSupport.raw(a1, v442, 1, String.class);
                v414 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_449;
                }
                NativeSupport.raw(a1, v442, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_413;
                }
                v449 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_413;
                }
                // goto LABEL_413;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_413;
                }
                v451 = env;
                if (self.findStatic == 0) {
                    v429 = NativeSupport.raw(a1);
                    // goto LABEL_450;
                }
                v582 = NativeSupport.raw(a1, "a");
                v428.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_413;
                }
                if (MatchException.class == 0) {
                    // goto LABEL_491;
                }
                v457 = env;
                v458 = NativeSupport.raw(a1, 3, Class.class, 0, v582, v449, MethodHandles.Lookup.class);
                v457 = env;
                NativeSupport.raw(a1, v458, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_448;
                }
                v463 = env;
                if (Long.TYPE == 0) {
                    v469 = NativeSupport.raw(a1);
                    // goto LABEL_547;
                }
                v465 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v458[1] = v465;
                v458[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_448;
                }
                v468 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_448;
                }
                v457 = env;
                v554 = NativeSupport.raw(a1, 3, Object.class, 0, v458);
                v554[0] = v428;
                v555 = &aWd[2];
                v554[1] = v555;
                v554[2] = v468;
                v589 = InternalUtil.invokeMethodHandle();
                v589 = InternalUtil.spreadOf();
                v560 = NewGlobalRef(v589);
                v589 = sub_46EF4360ED20(a1, 31139, v560);
                // goto LABEL_395;
                // label LABEL_448:
                v469 = NativeSupport.exceptionOccurred();
                // label LABEL_547:
                if ((v469 instanceof MatchException) == 0) {
                    // goto LABEL_559;
                }
                // goto LABEL_454;
                v469 = NativeSupport.raw(a1);
                // goto LABEL_547;
            }
            if (v469 == 0) {
                // label LABEL_389:
                v409 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_391:
                    v410 = NativeSupport.exceptionOccurred();
                } else {
                    v410 = NativeSupport.raw(a1);
                }
                // label LABEL_392:
                v181 = env;
                if (MatchException.class == 0) {
                    // goto LABEL_408;
                }
                if ((NativeSupport.raw(a1, v410, MatchException.class)) != 0) {
                    // goto LABEL_394;
                }
                v430 = v410 instanceof MatchException;
                // goto LABEL_452;
            }
            v469[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_334;
            }
            if (lk.class == 0) {
                // goto LABEL_391;
            }
            if (lk.class == 0) {
                // goto LABEL_391;
            }
            v69 = env;
            if (lk.A == 0) {
                // label LABEL_416:
                v410 = NativeSupport.raw(a1);
                // goto LABEL_392;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_391;
            }
            if (((int)(NativeSupport.raw(a1, lk.class, lk.A, stack))) == 0) {
                break;
            }
            if (0 >= 0xFF) {
                // goto LABEL_89;
            }
            // label LABEL_86:
            v80 = 0 + 1;
            // label LABEL_90:
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Object.class == 0) {
            // goto LABEL_340;
        }
        // goto LABEL_340;
        if (MatchException.class == 0) {
            // goto LABEL_338;
        }
        MatchException.class[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_340;
        }
        if (Long.class == 0) {
            // goto LABEL_340;
        }
        if (Long.class == 0) {
            // goto LABEL_340;
        }
        v53 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_387;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_340;
        }
        v54 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+4);
        v594[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_340;
        }
        if (arg1 == 0) {
            // goto LABEL_338;
        }
        arg1[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_340;
        }
        if (v37 != 0) {
            v37[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_340;
            }
            if (lk.class == 0) {
                // goto LABEL_340;
            }
            if (lk.class == 0) {
                // goto LABEL_340;
            }
            v53 = env;
            if (lk.C == 0) {
                // label LABEL_387:
                v361 = NativeSupport.raw(a1);
                // goto LABEL_341;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_340;
            }
            v64 = env;
            if (lk.M == 0) {
                // goto LABEL_385;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_340;
            }
            if (NativeSupport.raw(a1, lk.class, lk.C, stack) == NativeSupport.raw(a1, lk.class, lk.M)) {
                // goto LABEL_427;
            }
            if (0 != 0) {
                // label LABEL_383:
                if (0 == 0) {
                    return false;
                }
                // goto LABEL_384;
            }
            if (0 >= 0xFF) {
                // label LABEL_89:
                // goto LABEL_90;
            }
            // goto LABEL_86;
        }
        // label LABEL_338:
        v64 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_340:
            v361 = NativeSupport.exceptionOccurred();
        } else {
            // label LABEL_385:
            v361 = NativeSupport.raw(a1);
        }
        // label LABEL_341:
        v267 = env;
        if (MatchException.class == 0) {
            // goto LABEL_525;
        }
        if ((NativeSupport.raw(a1, v361, MatchException.class)) == 0) {
            // goto LABEL_526;
        }
        if (((int)(NativeSupport.raw(31144, v589))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v376 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v378 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v378[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v378[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v378[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v385 = MethodType.methodType();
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
            v376.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v390 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v390[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v390[1] = Long.TYPE;
            v390[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v399 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v401 = new Object[3];
            v401[0] = v376;
            v402 = &aWd[2];
            v401[1] = v402;
            v401[2] = v399;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v589 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v589 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v407 = NewGlobalRef(v589);
            v589 = sub_46EF4360ED20(a1, 31144, v407);
        }
        v364 = new Object[3];
        v364[0] = v361;
        v369 = Long.valueOf();
        v364[1] = v369;
        v370 = Long.valueOf();
        v364[2] = v370;
        v374 = InternalUtil.invokeSpread();
        if (v374 != 0) {
            // goto LABEL_265;
        }
        // label LABEL_297:
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3bdb9060  ((La/i9;La/i9;)I)
    // lift confidence: low
    public static int c(i9 arg0, i9 arg1) {
        // assembly fallback; JNI calls observed: CallStaticBooleanMethodA x1, CallStaticObjectMethodA x3, ExceptionCheck x189, ExceptionClear x25, ExceptionOccurred x54, GetStaticLongField x1, GetStaticObjectField x39, IsInstanceOf x24, IsSameObject x1, NewGlobalRef x18, NewObjectArray x73, NewStringUTF x36, PopLocalFrame x2, SetObjectArrayElement x218, Throw x9, ThrowNew x9
        // no recoverable value in 0-byte assembly body; defaulted
        return 0;
    }

    // native EA: 0x46ef3bdc4640  (([Ljava/lang/Object;)La/lk;)
    // lift confidence: low
    private static lk w(Object[] arg0) {
            byte v10;
            long v23;
            long v25;
            long v30;
            long v31;
            long v35;
            long v40;
            long v45;
            long v46;
            long v50;
            int v52;
            long v56;
            long v58;
            int v59;
            long v70;
            long v81;
            long v83;
            long v85;
            long v91;
            long v92;
            long v104;
            long v106;
            long v109;
            long v115;
            long v118;
            long v124;
            long v127;
            long v129;
            long v130;
            long v135;
            long v137;
            long v139;
            long v142;
            long v147;
            long v151;
            long v160;
            long v162;
            long v168;
            long v169;
            long v170;
            long v174;
            long v175;
            long v176;
            long v178;
            long v180;
            long v183;
            long v186;
            long v187;
            long v193;
            long v194;
            long v198;
            byte v201;
            long v203;
            long v204;
            long v206;
            long v207;
            long v211;
            long v212;
            long v218;
            long v219;
            long v223;
            byte v224;
            long v226;
            long v228;
            long v235;
            long v237;
            long v243;
            long v244;
            long v249;
            long v251;
            long v254;
            long v256;
            long v257;
            long v262;
            byte v263;
            long v265;
            long v267;
            long v270;
            long v274;
            long v276;
            long v282;
            long v283;
            long v288;
            long v290;
            long v293;
            long v295;
            long v296;
            long v301;
            long v303;
            long v305;
            long v306;
            long v312;
            long v313;
            long v317;
            long v319;
            long v320;
            long v323;
            long v324;
            long v330;
            long v331;
            long v335;
            long v337;
            long v340;
            long v343;
            long v344;
            long v347;
            long v351;
            long v353;
            long v359;
            long v360;
            long v365;
            long v367;
            long v370;
            long v372;
            long v373;
            long v378;
            long v380;
            long v381;
            long v384;
            long v388;
            long v390;
            long v396;
            long v397;
            long v402;
            long v404;
            long v407;
            long v409;
            long v410;
            long v415;
            long v416;
            long v418;
            long v420;
            long v423;
            long v428;
            long v429;
            long v433;
            long v435;
            long v437;
            long v444;
            long v449;
            long v458;
            long v460;
            long v461;
            long v466;
            long v469;
            long v471;
            long v473;
            long v475;
            long v478;
            long v479;
            long v485;
            long v486;
            long v490;
            long v492;
            long v493;
            long v496;
            long v497;
            long v503;
            long v504;
            long v508;
            long v510;
            long v512;
            long v519;
            long v521;
            long v527;
            long v528;
            long v533;
            long v535;
            long v538;
            long v540;
            long v541;
            long v546;
            long v548;
            long v550;
            long v551;
            long v554;
            long v558;
            long v560;
            long v566;
            long v567;
            long v572;
            long v574;
            long v577;
            long v579;
            long v580;
            long v585;
            long v587;
            long v589;
            long v591;
            long v596;
            long v601;
            long v602;
            long v606;
            long v608;
            long v610;
            long v617;
            long v622;
            long v631;
            long v633;
            long v634;
            long v639;
            long v640;
            long v642;
            long v645;
            long v647;
            long v649;
            long v651;
            long v654;
            long v656;
            long v660;
            Object[] v661 = new Object[7];
            long v662;
            long v666;
            long v667;
            long v668;
            long v675;

        if (arg0 == 0) {
            // goto LABEL_620;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_621;
        }
        if (Long.class == 0) {
            // goto LABEL_623;
        }
        v10 = arg0[2] instanceof Long;
        if (v10 == 0) {
            // label LABEL_126:
            // goto LABEL_621;
        }
        if (Long.class == 0) {
            // goto LABEL_623;
        }
        if (self.longValue == 0) {
            // goto LABEL_623;
        }
        if (arg0[2] == 0) {
            // goto LABEL_620;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_623;
        }
        if (arg0 == 0) {
            // goto LABEL_620;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_3;
        }
        if (i9.class == 0) {
            // goto LABEL_623;
        }
        if ((arg0[1] instanceof i9) == 0) {
            // label LABEL_127:
            // goto LABEL_126;
        }
        if (arg0 == 0) {
            // label LABEL_620:
            // label LABEL_621:
            if (NullPointerException.class == 0) {
                // goto LABEL_623;
            }
            // goto LABEL_622;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        if (i9.class == 0) {
            // goto LABEL_623;
        }
        if ((arg0[0] instanceof i9) == 0) {
            // goto LABEL_127;
        }
        if (lk.class == 0) {
            // goto LABEL_623;
        }
        if (lk.a == 0) {
            // goto LABEL_623;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_623;
        }
        v23 = lk.a ^ (*(arg0 + 1));
        if (((int)(NativeSupport.raw(31153, v660))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_623;
            }
            if (lookup == 0) {
                // goto LABEL_623;
            }
            v104 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_623;
            }
            // goto LABEL_623;
            if (Class.class == 0) {
                // goto LABEL_623;
            }
            v106 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_623;
            }
            v109 = env;
            NativeSupport.raw(a1, v106, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_623;
            }
            v106[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_623;
            }
            v106[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_623;
            }
            v115 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_623;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_623;
            }
            if (self.findStatic == 0) {
                // goto LABEL_623;
            }
            v662 = v104.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_623;
            }
            // goto LABEL_623;
            if (Class.class == 0) {
                // goto LABEL_623;
            }
            v118 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_623;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_623;
            }
            v124 = GetStaticObjectField(Long.class);
            v118[0] = v124;
            v118[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_623;
            }
            v127 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_623;
            }
            if (Object.class == 0) {
                // goto LABEL_623;
            }
            v129 = new Object[3];
            v129[0] = v104;
            v130 = &aWd[2];
            v129[1] = v130;
            v129[2] = v127;
            if (InternalUtil.class == 0) {
                // goto LABEL_623;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_623;
            }
            v660 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_623;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_623;
            }
            v660 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_623;
            }
            v135 = NewGlobalRef(v660);
            v660 = sub_46EF4360ED20(a1, 31153, v135);
        }
        if (Object.class == 0) {
            // goto LABEL_623;
        }
        v25 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_623;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_623;
        }
        v30 = Long.valueOf();
        v25[0] = v30;
        if (NativeSupport.hasException()) {
            // goto LABEL_623;
        }
        v31 = Long.valueOf();
        v25[1] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_623;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_623;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_623;
        }
        v35 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_623;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_623;
        }
        if (lk.class == 0) {
            // goto LABEL_623;
        }
        if (lk.U == 0) {
            // goto LABEL_623;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_623;
        }
        if (((int)(NativeSupport.raw(31154, v660))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_623;
            }
            if (lookup == 0) {
                // goto LABEL_623;
            }
            v137 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_623;
            }
            // goto LABEL_623;
            if (Class.class == 0) {
                // goto LABEL_623;
            }
            v139 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_623;
            }
            v142 = env;
            NativeSupport.raw(a1, v139, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_623;
            }
            v139[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_623;
            }
            v139[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_623;
            }
            v147 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_623;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_623;
            }
            if (self.findStatic == 0) {
                // goto LABEL_623;
            }
            v668 = v137.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_623;
            }
            // goto LABEL_623;
            if (Class.class == 0) {
                // goto LABEL_623;
            }
            v151 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_623;
            }
            v151[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_623;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_623;
            }
            v151[1] = Long.TYPE;
            v151[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_623;
            }
            v160 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_623;
            }
            if (Object.class == 0) {
                // goto LABEL_623;
            }
            v162 = new Object[3];
            v162[0] = v137;
            v162[1] = "\u00c9";
            v162[2] = v160;
            if (InternalUtil.class == 0) {
                // goto LABEL_623;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_623;
            }
            v660 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_623;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_623;
            }
            v660 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_623;
            }
            v168 = NewGlobalRef(v660);
            v660 = sub_46EF4360ED20(a1, 31154, v168);
        }
        if (Object.class == 0) {
            // goto LABEL_623;
        }
        v40 = new Object[3];
        v40[0] = *(arg0 + 1);
        if (Long.class == 0) {
            // goto LABEL_623;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_623;
        }
        v45 = Long.valueOf();
        v40[1] = v45;
        if (NativeSupport.hasException()) {
            // goto LABEL_623;
        }
        v46 = Long.valueOf();
        v40[2] = v46;
        if (NativeSupport.hasException()) {
            // goto LABEL_623;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_623;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_623;
        }
        v50 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_623;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_623;
        }
        if (List.class == 0) {
            // goto LABEL_623;
        }
        if (self.iterator == 0) {
            // goto LABEL_623;
        }
        if (v50 == 0) {
            // goto LABEL_620;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_623;
        }
        if (Iterator.class == 0) {
            // goto LABEL_623;
        }
        v668 = v23 ^ 0x704227243E4F;
        v675 = v23 ^ 0x6C56339EC8C8;
        if (v23 <= 0x38461F54B7F459F) {
            v52 = -(v23 != 0x38461F54B7F459F);
        }
        v667 = v52;
        v58 = *(arg0 + 1);
        while (1) {
            if (self.hasNext == 0) {
                // goto LABEL_623;
            }
            if ((v50.iterator()) == 0) {
                // goto LABEL_620;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_623;
            }
            if (((int)((int)(v50.iterator().hasNext()))) == 0) {
                if (v23 >= 0x38461F54B7F45A0) {
                    if (0 < 0xFF) {
                        ++v59;
                        // goto LABEL_121;
                    }
                    // goto LABEL_120;
                }
                if (0 == 0) {
                    return null;
                }
                v176 = env;
                // label LABEL_191:
                NativeSupport.raw(a1, lk.U);
                return null;
            }
            if (self.next == 0) {
                // goto LABEL_623;
            }
            if (arg0 == 0) {
                // goto LABEL_620;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_623;
            }
            if (R7.class == 0) {
                // goto LABEL_623;
            }
            if ((arg0.next() instanceof R7) == 0) {
                // goto LABEL_127;
            }
            v666 = arg0.next();
            if (v23 >= 2) {
                break;
            }
            // label LABEL_73:
            if (v58 == 0) {
                // goto LABEL_620;
            }
            v58[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_623;
            }
            if (arg0[0] == 0) {
                // goto LABEL_620;
            }
            arg0[0][0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_623;
            }
            if (lk.class == 0) {
                // goto LABEL_623;
            }
            if (lk.C == 0) {
                // goto LABEL_623;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_623;
            }
            v56 = lk.C(arg0[0]);
            if (v35 != 0) {
                // goto LABEL_187;
            }
            if (lk.class == 0) {
                v178 = NativeSupport.exceptionOccurred();
                v180 = env;
                if (MatchException.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_548;
                }
                if ((NativeSupport.raw(a1, v178, MatchException.class)) == 0) {
                    if ((v178 instanceof MatchException) == 0) {
                        // goto LABEL_548;
                    }
                    // label LABEL_311:
                    // goto LABEL_312;
                }
                // goto LABEL_199;
            }
            if (lk.class == 0) {
                // goto LABEL_182;
            }
            v81 = env;
            if (lk.M == 0) {
                v170 = NativeSupport.raw(a1);
                // label LABEL_197:
                v183 = env;
                if (MatchException.class == 0) {
                    // goto LABEL_242;
                }
                if ((NativeSupport.raw(a1, v170, MatchException.class)) == 0) {
                    v263 = v170 instanceof MatchException;
                    // label LABEL_310:
                    if (v263 == 0) {
                        // goto LABEL_548;
                    }
                    // goto LABEL_311;
                }
                // label LABEL_199:
                if (((int)(NativeSupport.raw(31164, v660))) != 0) {
                    // goto LABEL_200;
                }
                // label LABEL_222:
                v204 = NativeSupport.exceptionOccurred();
                // label LABEL_308:
                v303 = env;
                if (MatchException.class == 0) {
                    // goto LABEL_602;
                }
                v263 = NativeSupport.raw(a1, v204, MatchException.class);
                // goto LABEL_310;
                v186 = env;
                if (Class.class == 0) {
                    // goto LABEL_307;
                }
                v267 = NativeSupport.raw(a1, 3, Class.class, 0);
                v186 = env;
                // label LABEL_307:
                v204 = NativeSupport.raw(a1);
                // goto LABEL_308;
                NativeSupport.raw(a1, v267, 2, v270);
                if (methodType == 0) {
                    // goto LABEL_222;
                }
                v274 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_222;
                }
                // goto LABEL_222;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_222;
                }
                v276 = env;
                if (self.findStatic == 0) {
                    v204 = NativeSupport.raw(a1);
                    // goto LABEL_308;
                }
                v647 = NativeSupport.raw(a1, "a");
                v203.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_222;
                }
                if (MatchException.class == 0) {
                    // goto LABEL_577;
                }
                v282 = env;
                v283 = NativeSupport.raw(a1, 3, Class.class, 0, v647, v274, MethodHandles.Lookup.class);
                v282 = env;
                NativeSupport.raw(a1, v283, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_306;
                }
                v288 = env;
                if (Long.TYPE == 0) {
                    v301 = NativeSupport.raw(a1);
                    // goto LABEL_470;
                }
                v290 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v283[1] = v290;
                v283[2] = Long.TYPE;
                // label LABEL_306:
                // label LABEL_470:
                if ((v301 instanceof MatchException) == 0) {
                    // goto LABEL_660;
                }
                // label LABEL_312:
                if (((int)(NativeSupport.raw(31166, v660))) != 0) {
                    // goto LABEL_313;
                }
                if (Object.class == 0) {
                    // goto LABEL_329;
                }
                if (lookup == 0) {
                    // goto LABEL_329;
                }
                v319 = Object.lookup();
                // goto LABEL_329;
                v380 = env;
                if (Class.class == 0) {
                    // goto LABEL_411;
                }
                v381 = NativeSupport.raw(a1, 3, Class.class, 0);
                v380 = env;
                // label LABEL_411:
                v320 = NativeSupport.raw(a1);
                // goto LABEL_330;
                NativeSupport.raw(a1, v381, 2, v384);
                if (methodType == 0) {
                    // goto LABEL_329;
                }
                v388 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_329;
                }
                // goto LABEL_329;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_329;
                }
                v390 = env;
                if (self.findStatic == 0) {
                    v320 = NativeSupport.raw(a1);
                    // goto LABEL_330;
                }
                v651 = NativeSupport.raw(a1, "a");
                v319.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_329:
                    v320 = NativeSupport.exceptionOccurred();
                    // label LABEL_330:
                    v303 = env;
                    if (MatchException.class == 0) {
                        // goto LABEL_602;
                    }
                    if ((NativeSupport.raw(a1, v320, MatchException.class)) == 0) {
                        // goto LABEL_548;
                    }
                    // label LABEL_332:
                    // label LABEL_333:
                    if (((int)(NativeSupport.raw(31169, v660))) != 0) {
                        // goto LABEL_334;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_477;
                    }
                    if (lookup == 0) {
                        // goto LABEL_477;
                    }
                    v337 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_350;
                    }
                    // goto LABEL_477;
                    v343 = env;
                    if (Class.class == 0) {
                        // goto LABEL_408;
                    }
                    v344 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v343 = env;
                    // label LABEL_408:
                    v416 = NativeSupport.raw(a1);
                    // label LABEL_478:
                    v303 = env;
                    if (MatchException.class == 0) {
                        // goto LABEL_602;
                    }
                    if ((NativeSupport.raw(a1, v416, MatchException.class)) == 0) {
                        // goto LABEL_548;
                    }
                    // goto LABEL_480;
                    NativeSupport.raw(a1, v344, 2, v347);
                    if (methodType == 0) {
                        // goto LABEL_477;
                    }
                    v351 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_350;
                    }
                    // label LABEL_477:
                    v416 = NativeSupport.exceptionOccurred();
                    // goto LABEL_478;
                    v353 = env;
                    if (self.findStatic == 0) {
                        v416 = NativeSupport.raw(a1);
                        // goto LABEL_478;
                    }
                    v649 = NativeSupport.raw(a1, "a");
                    v337.findStatic();
                    if (NativeSupport.hasException()) {
                        // label LABEL_350:
                        v178 = NativeSupport.exceptionOccurred();
                        v303 = env;
                        if (MatchException.class == 0) {
                            // goto LABEL_602;
                        }
                        v201 = NativeSupport.raw(a1, v178, MatchException.class);
                        // goto LABEL_217;
                    }
                    if (MatchException.class == 0) {
                        // goto LABEL_577;
                    }
                    v359 = env;
                    v360 = NativeSupport.raw(a1, 3, Class.class, 0, v649, v351, v347);
                    v359 = env;
                    NativeSupport.raw(a1, v360, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_382;
                    }
                    v365 = env;
                    if (Long.TYPE == 0) {
                        v378 = NativeSupport.raw(a1);
                        // goto LABEL_580;
                    }
                    v367 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v360[1] = v367;
                    v360[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_382;
                    }
                    v370 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_382;
                    }
                    v359 = env;
                    v372 = NativeSupport.raw(a1, 3, Object.class, 0, v360);
                    v372[0] = v337;
                    v373 = &aWd[2];
                    v372[1] = v373;
                    v372[2] = v370;
                    v660 = InternalUtil.invokeMethodHandle();
                    v660 = InternalUtil.spreadOf();
                    v587 = NewGlobalRef(v660);
                    v660 = sub_46EF4360ED20(a1, 31169, v587);
                    // label LABEL_334:
                    v323 = env;
                    if (Object.class == 0) {
                        v178 = NativeSupport.raw(a1);
                        v340 = env;
                        if (MatchException.class == 0) {
                            // goto LABEL_547;
                        }
                        if ((NativeSupport.raw(a1, v178, MatchException.class)) == 0) {
                            // goto LABEL_548;
                        }
                        // goto LABEL_480;
                    }
                    v324 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v324[0] = v320;
                    v330 = Long.valueOf();
                    v324[1] = v330;
                    v331 = Long.valueOf();
                    v324[2] = v331;
                    v335 = InternalUtil.invokeSpread();
                    if (v335 != 0) {
                        Throw();
                    } else {
                        v475 = env;
                        if (NullPointerException.class == 0) {
                            v416 = NativeSupport.raw(a1);
                            // goto LABEL_478;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_477;
                    // label LABEL_382:
                    v378 = NativeSupport.exceptionOccurred();
                    // label LABEL_580:
                    if ((v378 instanceof MatchException) == 0) {
                        // goto LABEL_660;
                    }
                    // label LABEL_481:
                    if (((int)(NativeSupport.raw(31171, v660))) != 0) {
                        // label LABEL_482:
                        v478 = env;
                        v479 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v479[0] = v378;
                        v485 = Long.valueOf();
                        v479[1] = v485;
                        v486 = Long.valueOf();
                        v479[2] = v486;
                        v490 = InternalUtil.invokeSpread();
                        if (v490 != 0) {
                            Throw();
                        } else {
                            v591 = env;
                            if (NullPointerException.class == 0) {
                                v493 = NativeSupport.raw(a1);
                                // goto LABEL_499;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_498;
                        v178 = NativeSupport.raw(a1);
                        v340 = env;
                        if ((NativeSupport.raw(a1, v178, MatchException.class)) == 0) {
                            // goto LABEL_548;
                        }
                        // label LABEL_501:
                        // goto LABEL_502;
                        // label LABEL_547:
                        NativeSupport.raw(a1);
                        // goto LABEL_548;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_498;
                    }
                    if (lookup == 0) {
                        // goto LABEL_498;
                    }
                    v492 = Object.lookup();
                    // goto LABEL_498;
                    v550 = env;
                    if (Class.class == 0) {
                        // goto LABEL_576;
                    }
                    v551 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v550 = env;
                    // label LABEL_576:
                    v493 = NativeSupport.raw(a1);
                    // goto LABEL_499;
                    NativeSupport.raw(a1, v551, 2, v554);
                    if (methodType == 0) {
                        // goto LABEL_498;
                    }
                    v558 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_498;
                    }
                    // goto LABEL_498;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_498;
                    }
                    v560 = env;
                    if (self.findStatic == 0) {
                        v493 = NativeSupport.raw(a1);
                        // goto LABEL_499;
                    }
                    v656 = NativeSupport.raw(a1, "a");
                    v662 = v492.findStatic();
                    if (NativeSupport.hasException()) {
                        // label LABEL_498:
                        v493 = NativeSupport.exceptionOccurred();
                        // label LABEL_499:
                        v303 = env;
                        if (MatchException.class == 0) {
                            // goto LABEL_602;
                        }
                        if ((NativeSupport.raw(a1, v493, MatchException.class)) == 0) {
                            // goto LABEL_548;
                        }
                        // goto LABEL_501;
                    }
                    v566 = env;
                    v567 = NativeSupport.raw(a1, 3, Class.class, 0, v656, v558, MethodHandles.Lookup.class);
                    v566 = env;
                    NativeSupport.raw(a1, v567, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_574;
                    }
                    v572 = env;
                    if (Long.TYPE == 0) {
                        v585 = NativeSupport.raw(a1);
                        // goto LABEL_658;
                    }
                    v574 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v567[1] = v574;
                    v567[2] = Long.TYPE;
                    // label LABEL_574:
                    // label LABEL_658:
                    if ((v585 instanceof MatchException) == 0) {
                        // goto LABEL_660;
                    }
                    // label LABEL_502:
                    if (((int)(NativeSupport.raw(31173, v660))) != 0) {
                        // goto LABEL_503;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_598;
                    }
                    if (lookup == 0) {
                        // goto LABEL_598;
                    }
                    v510 = Object.lookup();
                    // goto LABEL_598;
                    v496 = env;
                    if (Class.class == 0) {
                        // goto LABEL_549;
                    }
                    v512 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v496 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_549;
                    }
                    NativeSupport.raw(a1, v512, 0, MethodHandles.Lookup.class);
                    v496 = env;
                    if (String.class == 0) {
                        // goto LABEL_549;
                    }
                    NativeSupport.raw(a1, v512, 1, String.class);
                    v496 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_549;
                    }
                    NativeSupport.raw(a1, v512, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_598;
                    }
                    v519 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_598;
                    }
                    // goto LABEL_598;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_598;
                    }
                    v521 = env;
                    if (self.findStatic == 0) {
                        v548 = NativeSupport.raw(a1);
                        // goto LABEL_599;
                    }
                    v654 = NativeSupport.raw(a1, "a");
                    v510.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_598;
                    }
                    v527 = env;
                    v528 = NativeSupport.raw(a1, 3, Class.class, 0, v654, v519, MethodHandles.Lookup.class);
                    v527 = env;
                    NativeSupport.raw(a1, v528, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_543;
                    }
                    v533 = env;
                    if (Long.TYPE == 0) {
                        v546 = NativeSupport.raw(a1);
                        // label LABEL_607:
                        if ((v546 instanceof MatchException) != 0) {
                            // label LABEL_609:
                            if (((int)(NativeSupport.raw(31177, v660))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_623;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_623;
                                }
                                v608 = Object.lookup();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_623;
                                }
                                // goto LABEL_623;
                                if (Class.class == 0) {
                                    // goto LABEL_623;
                                }
                                v610 = new Class[3];
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_623;
                                }
                                v610[0] = MethodHandles.Lookup.class;
                                if (String.class == 0) {
                                    // goto LABEL_623;
                                }
                                v610[1] = String.class;
                                if (MethodType.class == 0) {
                                    // goto LABEL_623;
                                }
                                v610[2] = MethodType.class;
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_623;
                                }
                                v617 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_623;
                                }
                                // goto LABEL_623;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_623;
                                }
                                if (self.findStatic == 0) {
                                    // goto LABEL_623;
                                }
                                v608.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_623;
                                }
                                // goto LABEL_623;
                                if (Class.class == 0) {
                                    // goto LABEL_623;
                                }
                                v622 = new Class[3];
                                if (Object.class == 0) {
                                    // goto LABEL_623;
                                }
                                v622[0] = Object.class;
                                if (Long.class == 0) {
                                    // goto LABEL_623;
                                }
                                if (Long.TYPE == 0) {
                                    // goto LABEL_623;
                                }
                                v622[1] = Long.TYPE;
                                v622[2] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_623;
                                }
                                v631 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_623;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_623;
                                }
                                v633 = new Object[3];
                                v633[0] = v608;
                                v634 = &aWd[2];
                                v633[1] = v634;
                                v633[2] = v631;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_623;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_623;
                                }
                                v660 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_623;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_623;
                                }
                                v660 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_623;
                                }
                                v639 = NewGlobalRef(v660);
                                v660 = sub_46EF4360ED20(a1, 31177, v639);
                            }
                            if (Object.class == 0) {
                                // goto LABEL_623;
                            }
                            v596 = new Object[3];
                            v596[0] = v546;
                            if (Long.class == 0) {
                                // goto LABEL_623;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_623;
                            }
                            v601 = Long.valueOf();
                            v596[1] = v601;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_623;
                            }
                            v602 = Long.valueOf();
                            v596[2] = v602;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_623;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_623;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_623;
                            }
                            v606 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_623;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_623;
                            }
                            if (v606 != 0) {
                                // goto LABEL_433;
                            }
                            // goto LABEL_620;
                        }
                        // label LABEL_660:
                        Throw(v546);
                        // goto LABEL_623;
                    }
                    v535 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v528[1] = v535;
                    v528[2] = Long.TYPE;
                    // label LABEL_543:
                    // goto LABEL_607;
                    v527 = env;
                    v540 = NativeSupport.raw(a1, 3, Object.class, 0, v528);
                    v540[0] = v510;
                    v541 = &aWd[2];
                    v540[1] = v541;
                    v540[2] = v538;
                    v660 = InternalUtil.invokeMethodHandle();
                    v660 = InternalUtil.spreadOf();
                    v640 = NewGlobalRef(v660);
                    v660 = sub_46EF4360ED20(a1, 31173, v640);
                    // label LABEL_503:
                    v496 = env;
                    v497 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v497[0] = v606;
                    v503 = Long.valueOf();
                    v497[1] = v503;
                    v504 = Long.valueOf();
                    v497[2] = v504;
                    v508 = InternalUtil.invokeSpread();
                    if (v508 != 0) {
                        Throw();
                    } else {
                        v174 = env;
                        if (NullPointerException.class == 0) {
                            // goto LABEL_604;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // label LABEL_598:
                    v548 = NativeSupport.exceptionOccurred();
                    // goto LABEL_599;
                    // label LABEL_549:
                    v548 = NativeSupport.raw(a1);
                    // label LABEL_599:
                    v303 = env;
                    if (MatchException.class == 0) {
                        // goto LABEL_602;
                    }
                    if ((NativeSupport.raw(a1, v548, MatchException.class)) == 0) {
                        // goto LABEL_548;
                    }
                    // goto LABEL_609;
                    // goto LABEL_543;
                    v546 = NativeSupport.raw(a1);
                    // goto LABEL_607;
                    // goto LABEL_577;
                    v566 = env;
                    v579 = NativeSupport.raw(a1, 3, Object.class, 0, v567);
                    v579[0] = v492;
                    v580 = &aWd[2];
                    v579[1] = v580;
                    v579[2] = v577;
                    v660 = InternalUtil.invokeMethodHandle();
                    v660 = InternalUtil.spreadOf();
                    v642 = NewGlobalRef(v660);
                    v660 = sub_46EF4360ED20(a1, 31171, v642);
                    // goto LABEL_482;
                    // goto LABEL_574;
                    v585 = NativeSupport.raw(a1);
                    // goto LABEL_658;
                    // label LABEL_577:
                    v178 = NativeSupport.exceptionOccurred();
                    // goto LABEL_243;
                    v378 = NativeSupport.raw(a1);
                    // goto LABEL_580;
                }
                if (MatchException.class == 0) {
                    // goto LABEL_577;
                }
                v396 = env;
                v397 = NativeSupport.raw(a1, 3, Class.class, 0, v651, v388, InternalUtil.class);
                v396 = env;
                NativeSupport.raw(a1, v397, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_407;
                }
                v402 = env;
                if (Long.TYPE == 0) {
                    v415 = NativeSupport.raw(a1);
                    // goto LABEL_585;
                }
                v404 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v397[1] = v404;
                v397[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_407;
                }
                v407 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_407;
                }
                v396 = env;
                v409 = NativeSupport.raw(a1, 3, Object.class, 0, v397);
                v409[0] = v319;
                v410 = &aWd[2];
                v409[1] = v410;
                v409[2] = v407;
                v660 = InternalUtil.invokeMethodHandle();
                v660 = InternalUtil.spreadOf();
                v589 = NewGlobalRef(v660);
                v660 = sub_46EF4360ED20(a1, 31166, v589);
                // label LABEL_313:
                v305 = env;
                if (Object.class == 0) {
                    v178 = NativeSupport.raw(a1);
                    v340 = env;
                    if (MatchException.class == 0) {
                        // goto LABEL_547;
                    }
                    if ((NativeSupport.raw(a1, v178, MatchException.class)) == 0) {
                        // goto LABEL_548;
                    }
                    // goto LABEL_332;
                }
                v306 = NativeSupport.raw(a1, 3, Object.class, 0);
                v306[0] = v548;
                v312 = Long.valueOf();
                v306[1] = v312;
                v313 = Long.valueOf();
                v306[2] = v313;
                v317 = InternalUtil.invokeSpread();
                if (v317 != 0) {
                    Throw();
                } else {
                    v473 = env;
                    if (NullPointerException.class == 0) {
                        v320 = NativeSupport.raw(a1);
                        // goto LABEL_330;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_329;
                // label LABEL_407:
                v415 = NativeSupport.exceptionOccurred();
                // label LABEL_585:
                if ((v415 instanceof MatchException) == 0) {
                    // goto LABEL_660;
                }
                // goto LABEL_333;
                v415 = NativeSupport.raw(a1);
                // goto LABEL_585;
                v282 = env;
                v295 = NativeSupport.raw(a1, 3, Object.class, 0, v283);
                v295[0] = v203;
                v296 = &aWd[2];
                v295[1] = v296;
                v295[2] = v293;
                v660 = InternalUtil.invokeMethodHandle();
                v660 = InternalUtil.spreadOf();
                v471 = NewGlobalRef(v660);
                v660 = sub_46EF4360ED20(a1, 31164, v471);
                // label LABEL_200:
                v186 = env;
                v187 = NativeSupport.raw(a1, 3, Object.class, 0);
                v187[0] = v415;
                v193 = Long.valueOf();
                v187[1] = v193;
                v194 = Long.valueOf();
                v187[2] = v194;
                v198 = InternalUtil.invokeSpread();
                if (v198 != 0) {
                    Throw();
                } else {
                    v418 = env;
                    if (NullPointerException.class == 0) {
                        v204 = NativeSupport.raw(a1);
                        // goto LABEL_308;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_222;
                // goto LABEL_307;
                // goto LABEL_306;
                v301 = NativeSupport.raw(a1);
                // goto LABEL_470;
            }
            if (NativeSupport.hasException()) {
                // label LABEL_182:
                v170 = NativeSupport.exceptionOccurred();
                // goto LABEL_197;
            }
            if (v198 == NativeSupport.raw(a1, lk.class, lk.M)) {
                // goto LABEL_183;
            }
            v198 = (long)v662;
            // label LABEL_181:
            v169 = NativeSupport.exceptionOccurred();
            // goto LABEL_214;
            v85 = env;
            if (InternalUtil.U == 0) {
                v169 = NativeSupport.raw(a1);
                // label LABEL_214:
                v183 = env;
                if ((NativeSupport.raw(a1, v169, MatchException.class)) == 0) {
                    v201 = v169 instanceof MatchException;
                    // label LABEL_217:
                    if (v201 == 0) {
                        // goto LABEL_548;
                    }
                    // label LABEL_480:
                    // goto LABEL_481;
                }
                // goto LABEL_332;
                // label LABEL_242:
                NativeSupport.raw(a1);
                // label LABEL_243:
                // goto LABEL_548;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_181;
            }
            if (v169 != NativeSupport.raw(a1, v83, InternalUtil.U)) {
                if (v662 != v56) {
                    // label LABEL_183:
                    v174 = env;
                    // label LABEL_187:
                    v175 = NativeSupport.raw(a1, lk.class, lk.M);
                    if (0 == 0) {
                        return null;
                    }
                    v176 = env;
                    // goto LABEL_191;
                    // goto LABEL_598;
                    // label LABEL_604:
                    v548 = NativeSupport.raw(a1);
                    // goto LABEL_599;
                    // goto LABEL_598;
                }
            }
            if (0 >= 0xFF) {
                // goto LABEL_120;
            }
            ++v59;
            // label LABEL_94:
            // label LABEL_121:
            if (Iterator.class == 0) {
                // goto LABEL_623;
            }
        }
        if (0 != 0) {
            // label LABEL_65:
            if (Object.class == 0) {
                // goto LABEL_623;
            }
            // goto LABEL_623;
            if (v666 == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_623;
                }
                // goto LABEL_622;
            }
            v666[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_623;
            }
            if (Long.class == 0) {
                // goto LABEL_623;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_623;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_623;
            }
            v70 = Long.valueOf(v668);
            v668[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_623;
            }
            // goto LABEL_73;
        }
        if (Object.class == 0) {
            // goto LABEL_225;
        }
        // goto LABEL_225;
        if (Long.class == 0) {
            // goto LABEL_225;
        }
        if (Long.class == 0) {
            // goto LABEL_225;
        }
        v91 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_276;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_225;
        }
        v92 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+5);
        v675[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_225;
        }
        if (v666 == 0) {
            // goto LABEL_223;
        }
        v666[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_225;
        }
        if (v56 == 0) {
            // goto LABEL_223;
        }
        v56[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_225;
        }
        arg0[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_225;
        }
        if (lk.class == 0) {
            // goto LABEL_225;
        }
        if (lk.class == 0) {
            // goto LABEL_225;
        }
        v91 = env;
        if (lk.A == 0) {
            // label LABEL_276:
            v207 = NativeSupport.raw(a1);
            // goto LABEL_226;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_225;
        }
        if (((int)(NativeSupport.raw(a1, lk.class, lk.A, stack))) != 0) {
            if (0 < 0xFF) {
                ++v59;
                // goto LABEL_94;
            }
            // label LABEL_120:
            // goto LABEL_121;
        }
        // goto LABEL_65;
        // label LABEL_223:
        v206 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_225:
            v207 = NativeSupport.exceptionOccurred();
        } else {
            v207 = NativeSupport.raw(a1);
        }
        // label LABEL_226:
        v183 = env;
        if (MatchException.class == 0) {
            // goto LABEL_242;
        }
        if ((NativeSupport.raw(a1, v207, MatchException.class)) == 0) {
            v224 = v207 instanceof MatchException;
            // goto LABEL_420;
        }
        if (((int)(NativeSupport.raw(31157, v660))) != 0) {
            // goto LABEL_229;
        }
        if (Object.class == 0) {
            // goto LABEL_417;
        }
        if (lookup == 0) {
            // goto LABEL_417;
        }
        v226 = Object.lookup();
        // goto LABEL_417;
        v211 = env;
        if (Class.class == 0) {
            // goto LABEL_280;
        }
        v228 = NativeSupport.raw(a1, 3, Class.class, 0);
        v211 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_280;
        }
        NativeSupport.raw(a1, v228, 0, MethodHandles.Lookup.class);
        v211 = env;
        if (String.class == 0) {
            // goto LABEL_280;
        }
        NativeSupport.raw(a1, v228, 1, String.class);
        v211 = env;
        if (MethodType.class == 0) {
            // goto LABEL_280;
        }
        NativeSupport.raw(a1, v228, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_417;
        }
        v235 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_417;
        }
        // goto LABEL_417;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_417;
        }
        v237 = env;
        if (self.findStatic == 0) {
            v265 = NativeSupport.raw(a1);
            // goto LABEL_418;
        }
        v645 = NativeSupport.raw(a1, "a");
        v226.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_417;
        }
        if (MatchException.class == 0) {
            // goto LABEL_577;
        }
        v243 = env;
        if (Class.class == 0) {
            // goto LABEL_409;
        }
        v244 = NativeSupport.raw(a1, 3, Class.class, 0, v645, v235, MethodHandles.Lookup.class);
        v243 = env;
        if (Object.class == 0) {
            // goto LABEL_409;
        }
        NativeSupport.raw(a1, v244, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_272;
        }
        v249 = env;
        if (Long.TYPE != 0) {
            v251 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v244[1] = v251;
            v244[2] = Long.TYPE;
            if ((MethodType.class == 0) || (, v254 = MethodType.methodType(), NativeSupport.hasException())) {
                // label LABEL_272:
            } else {
                v243 = env;
                v256 = NativeSupport.raw(a1, 3, Object.class, 0, v244);
                v256[0] = v226;
                v257 = &aWd[2];
                v256[1] = v257;
                v256[2] = v254;
                if (InternalUtil.class == 0) {
                    // goto LABEL_272;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_272;
                }
                v660 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_272;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_272;
                }
                v660 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_272;
                }
                v469 = NewGlobalRef(v660);
                v660 = sub_46EF4360ED20(a1, 31157, v469);
                // label LABEL_229:
                v211 = env;
                v212 = NativeSupport.raw(a1, 3, Object.class, 0);
                v212[0] = v207;
                v218 = Long.valueOf();
                v212[1] = v218;
                v219 = Long.valueOf();
                v212[2] = v219;
                v223 = InternalUtil.invokeSpread();
                if (v223 != 0) {
                    Throw();
                    // goto LABEL_417;
                }
                v420 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_417;
                v265 = NativeSupport.raw(a1);
                // label LABEL_418:
                v303 = env;
                v224 = NativeSupport.raw(a1, v265, MatchException.class);
                // label LABEL_420:
                if (v224 != 0) {
                    // goto LABEL_422;
                }
                // label LABEL_548:
                Throw(v265);
                // goto LABEL_623;
                // label LABEL_602:
                NativeSupport.raw(a1);
                // goto LABEL_548;
                // label LABEL_417:
                v265 = NativeSupport.exceptionOccurred();
                // goto LABEL_418;
                // label LABEL_280:
                v265 = NativeSupport.raw(a1);
                // goto LABEL_418;
                // label LABEL_409:
                v262 = NativeSupport.raw(a1);
            }
        } else {
            v262 = NativeSupport.raw(a1);
        }
        if ((v262 instanceof MatchException) == 0) {
            // goto LABEL_660;
        }
        // label LABEL_422:
        if (((int)(NativeSupport.raw(31160, v660))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_623;
            }
            if (lookup == 0) {
                // goto LABEL_623;
            }
            v435 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_623;
            }
            // goto LABEL_623;
            if (Class.class == 0) {
                // goto LABEL_623;
            }
            v437 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_623;
            }
            v437[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_623;
            }
            v437[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_623;
            }
            v437[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_623;
            }
            v444 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_623;
            }
            // goto LABEL_623;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_623;
            }
            if (self.findStatic == 0) {
                // goto LABEL_623;
            }
            v435.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_623;
            }
            // goto LABEL_623;
            if (Class.class == 0) {
                // goto LABEL_623;
            }
            v449 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_623;
            }
            v449[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_623;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_623;
            }
            v449[1] = Long.TYPE;
            v449[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_623;
            }
            v458 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_623;
            }
            if (Object.class == 0) {
                // goto LABEL_623;
            }
            v460 = new Object[3];
            v460[0] = v435;
            v461 = &aWd[2];
            v460[1] = v461;
            v460[2] = v458;
            if (InternalUtil.class == 0) {
                // goto LABEL_623;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_623;
            }
            v660 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_623;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_623;
            }
            v660 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_623;
            }
            v466 = NewGlobalRef(v660);
            v660 = sub_46EF4360ED20(a1, 31160, v466);
        }
        v423 = new Object[3];
        v423[0] = v262;
        v428 = Long.valueOf();
        v423[1] = v428;
        v429 = Long.valueOf();
        v423[2] = v429;
        v433 = InternalUtil.invokeSpread();
        if (v433 != 0) {
            // label LABEL_433:
            Throw();
            // goto LABEL_623;
        }
        if (NullPointerException.class == 0) {
            // goto LABEL_623;
        }
        // label LABEL_622:
        // label LABEL_623:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3bdcbc30  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean A(Object[] arg0) {
            byte v10;
            long v25;
            long v27;
            long v32;
            long v33;
            long v37;
            long v40;
            long v41;
            long v47;
            long v48;
            long v52;
            long v55;
            long v57;
            long v64;
            long v68;
            long v76;
            long v78;
            long v79;
            long v84;
            long v86;
            long v87;
            long v89;
            long v92;
            long v95;
            long v97;
            long v103;
            long v105;
            long v108;
            long v113;
            long v117;
            long v119;
            long v125;
            long v128;
            long v130;
            long v131;
            long v137;
            long v138;
            long v142;
            long v144;
            long v145;
            long v147;
            long v150;
            long v154;
            long v156;
            long v162;
            long v163;
            long v168;
            long v170;
            long v173;
            long v174;
            long v175;
            long v178;
            long v179;
            long v185;
            long v186;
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
            long v214;
            long v215;
            long v218;
            long v222;
            long v224;
            long v230;
            long v231;
            long v236;
            long v238;
            long v241;
            long v242;
            long v244;
            long v251;
            long v253;
            long v259;
            long v260;
            long v265;
            long v267;
            long v270;
            long v271;
            long v275;
            long v276;
            long v282;
            long v283;
            long v287;
            long v289;
            long v290;
            long v292;
            long v299;
            long v301;
            long v307;
            long v308;
            long v313;
            long v315;
            long v318;
            long v319;
            long v322;
            long v327;
            long v328;
            long v332;
            long v333;
            long v337;
            long v339;
            long v346;
            long v351;
            long v360;
            long v362;
            long v363;
            long v368;
            long v373;
            long v375;
            long v376;
            long v378;
            long v381;
            long v383;
            long v385;
            long v387;
            long v389;
            long v390;
            long v395;
            long v399;
            long v400;
            long v405;
            long v408;
            long v409;
            long v413;
            long v415;
            long v416;
            long v422;
            long v424;
            long v430;
            long v432;
            long v433;
            long v438;
            long v441;
            long v443;
            long v444;
            long v449;
            long v451;
            long v453;
            long v455;
            long v459;
            long v462;
            long v464;
            long v465;
            long v472;
            long v474;
            long v477;
            long v483;
            long v485;
            long v488;
            long v490;
            long v496;
            long v498;
            long v504;
            long v505;
            long v509;
            long v511;
            long v513;
            long v520;
            long v524;
            long v531;
            long v534;
            long v536;
            long v542;
            long v544;
            long v550;
            long v551;
            long v555;
            long v557;
            long v559;
            long v560;
            long v565;
            long v569;
            long v572;
            long v574;
            long v575;
            long v580;
            long v589;
            long v591;
            long v593;
            long v595;
            long v598;
            long v600;
            Object[] v604 = new Object[6];
            long v605;
            long v607;
            long v608;
            long v609;

        if (arg0 == 0) {
            // goto LABEL_295;
        }
        if (arg0.length <= 3) {
            // label LABEL_3:
            // goto LABEL_296;
        }
        v10 = arg0[3] instanceof Long;
        if (v10 == 0) {
            // label LABEL_55:
            // goto LABEL_296;
        }
        if (arg0[3] == 0) {
            // goto LABEL_295;
        }
        if (arg0 == 0) {
            // goto LABEL_295;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof i9) == 0) {
            // label LABEL_56:
            // goto LABEL_55;
        }
        if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[2] instanceof R7) == 0) {
            // goto LABEL_56;
        }
        if (arg0 == 0) {
            // goto LABEL_295;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[1] instanceof i9) == 0) {
            // goto LABEL_56;
        }
        v25 = lk.a ^ (*(arg0 + 1));
        if (((int)(NativeSupport.raw(31175, v605))) == 0) {
            v55 = Object.lookup();
            return false;
            v57 = new Class[3];
            v57[0] = MethodHandles.Lookup.class;
            v57[1] = String.class;
            v57[2] = MethodType.class;
            v64 = MethodType.methodType();
            v608 = v55.findStatic();
            return false;
            v68 = new Class[2];
            v68[0] = Long.TYPE;
            v68[1] = Long.TYPE;
            v76 = MethodType.methodType();
            v78 = new Object[3];
            v78[0] = v55;
            v79 = &aWd[2];
            v78[1] = v79;
            v78[2] = v76;
            v605 = InternalUtil.invokeMethodHandle();
            v605 = InternalUtil.spreadOf();
            v84 = NewGlobalRef(v605);
            v605 = sub_46EF4360ED20(a1, 31175, v84);
        }
        v27 = new Object[2];
        v32 = Long.valueOf();
        v27[0] = v32;
        v33 = Long.valueOf();
        v27[1] = v33;
        v37 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(31176, v605))) != 0) {
            // label LABEL_39:
            v40 = env;
            v41 = NativeSupport.raw(a1, 4, Object.class, 0, v27);
            v41[0] = *(arg0 + 1);
            v41[1] = *(arg0 + 1);
            v47 = Long.valueOf();
            v41[2] = v47;
            v48 = Long.valueOf();
            v41[3] = v48;
            v52 = InternalUtil.invokeSpread();
            if ((v37 != 0) || (((int)((int)(v52.booleanValue()))) == 0)) {
                return false;
            }
            v373 = env;
            if (Long.valueOf == 0) {
                // goto LABEL_518;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_340;
            }
            v375 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+4);
        // [invalid target] v25 ^ 0x2EC82988DBFF[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_340;
            }
            v408 = *(arg0 + 1);
            v409 = *(arg0 + 1);
            if ((*(arg0 + 1)) != 0) {
                v409[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_340;
                }
                if (arg0[1] != 0) {
                    arg0[1][0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_340;
                    }
                    if (((int)(NativeSupport.raw(31179, v605))) != 0) {
                        // label LABEL_420:
                        v373 = env;
                        v451 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v451[0] = arg0[1];
                        v453 = Long.valueOf();
                        v451[1] = v453;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_340;
                        }
                        v455 = Long.valueOf();
                        v451[2] = v455;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_340;
                        }
                        v459 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_340;
                        }
                        if (((int)((int)(v459.booleanValue()))) != 0) {
                            return false;
                        }
                        if (((int)(NativeSupport.raw(31185, v605))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_556;
                            }
                            if (lookup == 0) {
                                // goto LABEL_556;
                            }
                            v462 = Object.lookup();
                            // goto LABEL_556;
                            v464 = env;
                            if (Class.class == 0) {
                                // goto LABEL_538;
                            }
                            v465 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v464 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_538;
                            }
                            NativeSupport.raw(a1, v465, 0, MethodHandles.Lookup.class);
                            v464 = env;
                            if (String.class == 0) {
                                // goto LABEL_538;
                            }
                            NativeSupport.raw(a1, v465, 1, String.class);
                            v464 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_538;
                            }
                            NativeSupport.raw(a1, v465, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_556;
                            }
                            v472 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_556;
                            }
                            // goto LABEL_556;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_556;
                            }
                            v474 = env;
                            if (self.findStatic == 0) {
                                // goto LABEL_553;
                            }
                            v598 = NativeSupport.raw(a1, "a");
                            v607 = v462.findStatic();
                            // goto LABEL_556;
                            v464 = env;
                            if (Class.class == 0) {
                                // goto LABEL_538;
                            }
                            v477 = NativeSupport.raw(a1, 4, Class.class, 0, v598, v472);
                            v464 = env;
                            if (Object.class == 0) {
                                // goto LABEL_538;
                            }
                            NativeSupport.raw(a1, v477, 0, Object.class);
                            v477[1] = Object.class;
                            if (Long.class == 0) {
                                // goto LABEL_556;
                            }
                            v483 = env;
                            if (Long.TYPE == 0) {
                                // goto LABEL_563;
                            }
                            v485 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v477[2] = v485;
                            v477[3] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_556;
                            }
                            v488 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_556;
                            }
                            v464 = env;
                            if (Object.class == 0) {
                                // label LABEL_538:
                                v572 = NativeSupport.raw(a1);
                                // goto LABEL_557;
                            }
                            v490 = NativeSupport.raw(a1, 3, Object.class, 0, v477);
                            v490[0] = v462;
                            v490[1] = "\u00c9";
                            v490[2] = v488;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_556;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_556;
                            }
                            v605 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_556;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_556;
                            }
                            v605 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_556;
                            }
                            v496 = NewGlobalRef(v605);
                            v605 = sub_46EF4360ED20(a1, 31185, v496);
                        }
                        v464 = env;
                        if (Object.class == 0) {
                            // goto LABEL_538;
                        }
                        v498 = NativeSupport.raw(a1, 4, Object.class, 0);
                        v498[0] = *(arg0 + 1);
                        v498[1] = *(arg0 + 1);
                        if (Long.class == 0) {
                            // goto LABEL_556;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_556;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_556;
                        }
                        v504 = Long.valueOf();
                        v498[2] = v504;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_556;
                        }
                        v505 = Long.valueOf();
                        v498[3] = v505;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_556;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_556;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_556;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_556;
                        }
                        v509 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_556;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_556;
                        }
                        if (((int)(NativeSupport.raw(31188, v605))) != 0) {
                            // label LABEL_502:
                            v464 = env;
                            v544 = NativeSupport.raw(a1, 4, Object.class, 0, v498);
                            v544[0] = arg0[1];
                            v544[1] = *(arg0 + 1);
                            if (Long.class == 0) {
                                // goto LABEL_556;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_556;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_556;
                            }
                            v550 = Long.valueOf();
                            v544[2] = v550;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_556;
                            }
                            v551 = Long.valueOf();
                            v544[3] = v551;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_556;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_556;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_556;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_556;
                            }
                            v555 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_556;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_556;
                            }
                            if (Comparable.class == 0) {
                                // goto LABEL_556;
                            }
                            if (self.equals == 0) {
                                // goto LABEL_556;
                            }
                            if (v509 != 0) {
                                return false;
                                // goto LABEL_556;
                            }
                            v483 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_556;
                            // label LABEL_563:
                            v572 = NativeSupport.raw(a1);
                            // label LABEL_557:
                            v378 = env;
                            if ((NativeSupport.raw(a1, v572, MatchException.class)) == 0) {
                                if ((v572 instanceof MatchException) == 0) {
                                    // goto LABEL_300;
                                }
                                // goto LABEL_282;
                            }
                            // goto LABEL_241;
                            // goto LABEL_561;
                            // goto LABEL_538;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_556;
                        }
                        if (lookup == 0) {
                            // goto LABEL_556;
                        }
                        v511 = Object.lookup();
                        // goto LABEL_556;
                        v464 = env;
                        if (Class.class == 0) {
                            // goto LABEL_538;
                        }
                        v513 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v464 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_538;
                        }
                        NativeSupport.raw(a1, v513, 0, MethodHandles.Lookup.class);
                        v464 = env;
                        if (String.class == 0) {
                            // goto LABEL_538;
                        }
                        NativeSupport.raw(a1, v513, 1, String.class);
                        v464 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_538;
                        }
                        NativeSupport.raw(a1, v513, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_556;
                        }
                        v520 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_556;
                        }
                        // goto LABEL_556;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_556;
                        }
                        v474 = env;
                        v600 = NativeSupport.raw(a1, "a");
                        v511.findStatic();
                        // goto LABEL_556;
                        v464 = env;
                        if (Class.class == 0) {
                            // goto LABEL_538;
                        }
                        v524 = NativeSupport.raw(a1, 4, Class.class, 0, v600, v520);
                        v464 = env;
                        if (Object.class == 0) {
                            // goto LABEL_538;
                        }
                        NativeSupport.raw(a1, v524, 0, Object.class);
                        v524[1] = Object.class;
                        v483 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_563;
                        }
                        v531 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v524[2] = v531;
                        v524[3] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_556;
                        }
                        v534 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_556;
                        }
                        v464 = env;
                        if (Object.class == 0) {
                            // goto LABEL_538;
                        }
                        v536 = NativeSupport.raw(a1, 3, Object.class, 0, v524);
                        v536[0] = v511;
                        v536[1] = "\u00c9";
                        v536[2] = v534;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_556;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_556;
                        }
                        v605 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_556;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_556;
                        }
                        v605 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_556;
                        }
                        v542 = NewGlobalRef(v605);
                        v605 = sub_46EF4360ED20(a1, 31188, v542);
                        // goto LABEL_502;
                        // label LABEL_556:
                        v572 = NativeSupport.exceptionOccurred();
                        // goto LABEL_557;
                        // label LABEL_553:
                        v572 = NativeSupport.raw(a1);
                        // goto LABEL_557;
                        // label LABEL_340:
                        v376 = NativeSupport.exceptionOccurred();
                        // goto LABEL_341;
                        // goto LABEL_532;
                        // label LABEL_518:
                        v557 = NativeSupport.raw(a1);
                        // goto LABEL_533;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_340;
                    }
                    if (lookup == 0) {
                        // goto LABEL_340;
                    }
                    v413 = Object.lookup();
                    // goto LABEL_340;
                    v415 = env;
                    if (Class.class == 0) {
                        // goto LABEL_537;
                    }
                    v416 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v415 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_537;
                    }
                    NativeSupport.raw(a1, v416, 0, MethodHandles.Lookup.class);
                    v415 = env;
                    if (String.class == 0) {
                        // goto LABEL_537;
                    }
                    NativeSupport.raw(a1, v416, 1, String.class);
                    v415 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_537;
                    }
                    NativeSupport.raw(a1, v416, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_340;
                    }
                    v422 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_340;
                    }
                    // goto LABEL_340;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_340;
                    }
                    v424 = env;
                    if (self.findStatic != 0) {
                        NativeSupport.raw(a1, "a");
                        v607 = v413.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_340;
                        }
                        if (Boolean.class == 0) {
                            // goto LABEL_340;
                        }
                        v430 = env;
                        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                        v415 = env;
                        // label LABEL_537:
                        v376 = NativeSupport.raw(a1);
                        // goto LABEL_341;
                        NativeSupport.raw(a1, v432, 0, v433);
                        if (Long.class == 0) {
                            // goto LABEL_340;
                        }
                        v430 = env;
                        v438 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v432[1] = v438;
                        v432[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_340;
                        }
                        v441 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_340;
                        }
                        v415 = env;
                        v443 = NativeSupport.raw(a1, 3, Object.class, 0, v432, v422);
                        v443[0] = v413;
                        v444 = &aWd[2];
                        v443[1] = v444;
                        v443[2] = v441;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_340;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_340;
                        }
                        v605 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_340;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_340;
                        }
                        v605 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_340;
                        }
                        v449 = NewGlobalRef(v605);
                        v605 = sub_46EF4360ED20(a1, 31179, v449);
                        // goto LABEL_420;
                        // goto LABEL_537;
                        v376 = NativeSupport.raw(a1);
                    } else {
                        v376 = NativeSupport.raw(a1);
                    }
                    // label LABEL_341:
                    v378 = env;
                    if ((NativeSupport.raw(a1, v376, MatchException.class)) == 0) {
                        if ((v376 instanceof MatchException) == 0) {
                            // goto LABEL_300;
                        }
                        // goto LABEL_177;
                    }
                    // goto LABEL_156;
                    // label LABEL_561:
                    NativeSupport.raw(a1);
                    // goto LABEL_562;
                }
            }
            v569 = env;
            if (NullPointerException.class == 0) {
                v557 = NativeSupport.raw(a1);
                // label LABEL_533:
                v378 = env;
                if ((NativeSupport.raw(a1, v557, MatchException.class)) == 0) {
                    if ((v557 instanceof MatchException) == 0) {
                        // goto LABEL_300;
                    }
                    // label LABEL_177:
                    // goto LABEL_178;
                }
                // goto LABEL_156;
                // goto LABEL_561;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_532:
            v557 = NativeSupport.exceptionOccurred();
            // goto LABEL_533;
            // goto LABEL_86;
            // goto LABEL_113;
        }
        // label LABEL_86:
        v87 = NativeSupport.exceptionOccurred();
        // goto LABEL_114;
        v40 = env;
        if (Class.class == 0) {
            // goto LABEL_113;
        }
        v89 = NativeSupport.raw(a1, 3, Class.class, 0);
        v40 = env;
        // label LABEL_113:
        v87 = NativeSupport.raw(a1);
        // goto LABEL_114;
        NativeSupport.raw(a1, v89, 2, v92);
        if (methodType == 0) {
            // goto LABEL_86;
        }
        v95 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_86;
        }
        // goto LABEL_86;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_86;
        }
        v97 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, "a");
            v608 = v86.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_86;
            }
            if (Boolean.class == 0) {
                // goto LABEL_86;
            }
            v103 = env;
            v609 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v40 = env;
            if (Class.class == 0) {
                // goto LABEL_113;
            }
            v105 = NativeSupport.raw(a1, 4, Class.class, 0);
            v40 = env;
            if (Object.class == 0) {
                // goto LABEL_113;
            }
            NativeSupport.raw(a1, v105, 0, Object.class);
            v108 = env;
            NativeSupport.raw(a1, v105, 1, Object.class);
            if (Long.class == 0) {
                // goto LABEL_86;
            }
            v103 = env;
            v113 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v105[2] = v113;
            v105[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_86;
            }
            v117 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_86;
            }
            v40 = env;
            v119 = NativeSupport.raw(a1, 3, Object.class, 0, v105, v95);
            v119[0] = v86;
            v119[1] = "\u00c9";
            v119[2] = v117;
            v605 = InternalUtil.invokeMethodHandle();
            v605 = InternalUtil.spreadOf();
            v125 = NewGlobalRef(v605);
            v605 = sub_46EF4360ED20(a1, 31176, v125);
            // goto LABEL_39;
            // goto LABEL_86;
            // goto LABEL_113;
            v87 = NativeSupport.raw(a1);
        } else {
            v87 = NativeSupport.raw(a1);
        }
        // label LABEL_114:
        v128 = env;
        if (MatchException.class == 0) {
            // goto LABEL_299;
        }
        if ((NativeSupport.raw(a1, v87, MatchException.class)) == 0) {
            // goto LABEL_300;
        }
        if (((int)(NativeSupport.raw(31178, v605))) != 0) {
            // label LABEL_117:
            v130 = env;
            v131 = NativeSupport.raw(a1, 3, Object.class, 0);
            v131[0] = v87;
            v137 = Long.valueOf();
            v131[1] = v137;
            v138 = Long.valueOf();
            v131[2] = v138;
            v142 = InternalUtil.invokeSpread();
            if (v142 != 0) {
                Throw();
            } else {
                v381 = env;
                if (NullPointerException.class == 0) {
                    v145 = NativeSupport.raw(a1);
                    // goto LABEL_154;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_133;
            // goto LABEL_153;
        }
        // label LABEL_133:
        v145 = NativeSupport.exceptionOccurred();
        // label LABEL_154:
        v128 = env;
        if (MatchException.class == 0) {
            // goto LABEL_299;
        }
        if ((NativeSupport.raw(a1, v145, MatchException.class)) == 0) {
            // goto LABEL_300;
        }
        // label LABEL_156:
        // goto LABEL_157;
        v130 = env;
        if (Class.class == 0) {
            // goto LABEL_153;
        }
        v147 = NativeSupport.raw(a1, 3, Class.class, 0);
        v130 = env;
        // label LABEL_153:
        v145 = NativeSupport.raw(a1);
        // goto LABEL_154;
        NativeSupport.raw(a1, v147, 2, v150);
        if (methodType == 0) {
            // goto LABEL_133;
        }
        v154 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_133;
        }
        // goto LABEL_133;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_133;
        }
        v156 = env;
        if (self.findStatic == 0) {
            v145 = NativeSupport.raw(a1);
            // goto LABEL_154;
        }
        v589 = NativeSupport.raw(a1, "a");
        v144.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_133;
        }
        if (MatchException.class == 0) {
            // goto LABEL_349;
        }
        v162 = env;
        if (Class.class == 0) {
            // goto LABEL_370;
        }
        v163 = NativeSupport.raw(a1, 3, Class.class, 0, v589, v154);
        v162 = env;
        if (Object.class == 0) {
            // goto LABEL_370;
        }
        NativeSupport.raw(a1, v163, 0, Object.class);
        v168 = env;
        if (Long.TYPE == 0) {
            v174 = NativeSupport.raw(a1);
            // goto LABEL_371;
        }
        v170 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v163[1] = v170;
        v163[2] = Long.TYPE;
        v173 = Object.methodType();
        v162 = env;
        v389 = NativeSupport.raw(a1, 3, Object.class, 0, v163);
        v389[0] = v144;
        v390 = &aWd[2];
        v389[1] = v390;
        v389[2] = v173;
        v605 = InternalUtil.invokeMethodHandle();
        v605 = InternalUtil.spreadOf();
        v395 = NewGlobalRef(v605);
        v605 = sub_46EF4360ED20(a1, 31178, v395);
        // goto LABEL_117;
        // goto LABEL_152;
        // label LABEL_370:
        v174 = NativeSupport.raw(a1);
        // goto LABEL_371;
        // label LABEL_152:
        v174 = NativeSupport.exceptionOccurred();
        // label LABEL_371:
        if ((v174 instanceof MatchException) == 0) {
            // goto LABEL_550;
        }
        // label LABEL_157:
        if (((int)(NativeSupport.raw(31182, v605))) != 0) {
            // goto LABEL_158;
        }
        if (Object.class == 0) {
            // goto LABEL_174;
        }
        if (lookup == 0) {
            // goto LABEL_174;
        }
        v192 = Object.lookup();
        // goto LABEL_174;
        v214 = env;
        if (Class.class == 0) {
            // goto LABEL_218;
        }
        v215 = NativeSupport.raw(a1, 3, Class.class, 0);
        v214 = env;
        // label LABEL_218:
        v193 = NativeSupport.raw(a1);
        // goto LABEL_175;
        NativeSupport.raw(a1, v215, 2, v218);
        if (methodType == 0) {
            // goto LABEL_174;
        }
        v222 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_174;
        }
        // goto LABEL_174;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_174;
        }
        v224 = env;
        if (self.findStatic == 0) {
            v193 = NativeSupport.raw(a1);
            // goto LABEL_175;
        }
        v591 = NativeSupport.raw(a1, "a");
        v192.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_174:
            v193 = NativeSupport.exceptionOccurred();
            // label LABEL_175:
            v128 = env;
            if (MatchException.class == 0) {
                // goto LABEL_299;
            }
            if ((NativeSupport.raw(a1, v193, MatchException.class)) == 0) {
                // goto LABEL_300;
            }
            // goto LABEL_177;
        }
        if (MatchException.class == 0) {
            // goto LABEL_349;
        }
        v230 = env;
        if (Class.class == 0) {
            // goto LABEL_382;
        }
        v231 = NativeSupport.raw(a1, 3, Class.class, 0, v591, v222);
        v230 = env;
        if (Object.class == 0) {
            // goto LABEL_382;
        }
        NativeSupport.raw(a1, v231, 0, Object.class);
        v236 = env;
        if (Long.TYPE == 0) {
            v242 = NativeSupport.raw(a1);
            // goto LABEL_383;
        }
        v238 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v231[1] = v238;
        v231[2] = Long.TYPE;
        v241 = Object.methodType();
        v230 = env;
        v399 = NativeSupport.raw(a1, 3, Object.class, 0, v231);
        v399[0] = v192;
        v400 = &aWd[2];
        v399[1] = v400;
        v399[2] = v241;
        v605 = InternalUtil.invokeMethodHandle();
        v605 = InternalUtil.spreadOf();
        v405 = NewGlobalRef(v605);
        v605 = sub_46EF4360ED20(a1, 31182, v405);
        // label LABEL_158:
        v178 = env;
        if (Object.class == 0) {
            v175 = NativeSupport.raw(a1);
            v128 = env;
            if (MatchException.class == 0) {
                // goto LABEL_299;
            }
            if ((NativeSupport.raw(a1, v175, MatchException.class)) == 0) {
                // goto LABEL_300;
            }
            // goto LABEL_177;
        }
        v179 = NativeSupport.raw(a1, 3, Object.class, 0);
        v179[0] = v174;
        v185 = Long.valueOf();
        v179[1] = v185;
        v186 = Long.valueOf();
        v179[2] = v186;
        v190 = InternalUtil.invokeSpread();
        if (v190 != 0) {
            Throw();
        } else {
            v383 = env;
            if (NullPointerException.class == 0) {
                v193 = NativeSupport.raw(a1);
                // goto LABEL_175;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_174;
        // goto LABEL_217;
        // label LABEL_382:
        v242 = NativeSupport.raw(a1);
        // goto LABEL_383;
        // label LABEL_217:
        v242 = NativeSupport.exceptionOccurred();
        // label LABEL_383:
        if ((v242 instanceof MatchException) == 0) {
            // goto LABEL_550;
        }
        // label LABEL_178:
        if (((int)(NativeSupport.raw(31184, v605))) != 0) {
            // goto LABEL_179;
        }
        if (Object.class == 0) {
            // goto LABEL_195;
        }
        if (lookup == 0) {
            // goto LABEL_195;
        }
        v210 = Object.lookup();
        // goto LABEL_195;
        v196 = env;
        if (Class.class == 0) {
            // goto LABEL_238;
        }
        v244 = NativeSupport.raw(a1, 3, Class.class, 0);
        v196 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_238;
        }
        NativeSupport.raw(a1, v244, 0, MethodHandles.Lookup.class);
        v196 = env;
        if (String.class == 0) {
            // goto LABEL_238;
        }
        NativeSupport.raw(a1, v244, 1, String.class);
        v196 = env;
        if (MethodType.class == 0) {
            // goto LABEL_238;
        }
        NativeSupport.raw(a1, v244, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_195;
        }
        v251 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_195;
        }
        // goto LABEL_195;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_195;
        }
        v253 = env;
        if (self.findStatic == 0) {
            v211 = NativeSupport.raw(a1);
            // goto LABEL_239;
        }
        v593 = NativeSupport.raw(a1, "a");
        v210.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_195;
        }
        if (MatchException.class == 0) {
            // label LABEL_349:
            NativeSupport.exceptionOccurred();
            // label LABEL_562:
            // goto LABEL_300;
        }
        v259 = env;
        if (Class.class == 0) {
            // goto LABEL_526;
        }
        v260 = NativeSupport.raw(a1, 3, Class.class, 0, v593, v251);
        v259 = env;
        if (Object.class == 0) {
            // goto LABEL_526;
        }
        NativeSupport.raw(a1, v260, 0, Object.class);
        v265 = env;
        if (Long.TYPE == 0) {
            v271 = NativeSupport.raw(a1);
            // goto LABEL_527;
        }
        v267 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v260[1] = v267;
        v260[2] = Long.TYPE;
        v270 = MethodType.methodType();
        v259 = env;
        v559 = NativeSupport.raw(a1, 3, Object.class, 0, v260);
        v559[0] = v210;
        v560 = &aWd[2];
        v559[1] = v560;
        v559[2] = v270;
        v605 = InternalUtil.invokeMethodHandle();
        v605 = InternalUtil.spreadOf();
        v565 = NewGlobalRef(v605);
        v605 = sub_46EF4360ED20(a1, 31184, v565);
        // label LABEL_179:
        v196 = env;
        v197 = NativeSupport.raw(a1, 3, Object.class, 0);
        v197[0] = v242;
        if (Long.class == 0) {
            // goto LABEL_195;
        }
        if (Long.class == 0) {
            // goto LABEL_195;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_195;
        }
        v203 = Long.valueOf();
        v197[1] = v203;
        if (NativeSupport.hasException()) {
            // goto LABEL_195;
        }
        v204 = Long.valueOf();
        v197[2] = v204;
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
        v208 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_195;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_195;
        }
        if (v208 != 0) {
            Throw();
            // label LABEL_195:
            v211 = NativeSupport.exceptionOccurred();
            // goto LABEL_239;
        }
        v385 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_195;
        v211 = NativeSupport.raw(a1);
        // label LABEL_239:
        v128 = env;
        if ((NativeSupport.raw(a1, v211, MatchException.class)) != 0) {
            // label LABEL_241:
            // goto LABEL_242;
        }
        // label LABEL_300:
        v333 = env;
        // goto LABEL_301;
        // label LABEL_299:
        NativeSupport.raw(a1);
        // goto LABEL_300;
        // label LABEL_238:
        v211 = NativeSupport.raw(a1);
        // goto LABEL_239;
        // goto LABEL_237;
        // label LABEL_526:
        v271 = NativeSupport.raw(a1);
        // goto LABEL_527;
        // label LABEL_237:
        v271 = NativeSupport.exceptionOccurred();
        // label LABEL_527:
        if ((v271 instanceof MatchException) == 0) {
            // goto LABEL_550;
        }
        // label LABEL_242:
        if (((int)(NativeSupport.raw(31190, v605))) != 0) {
            // goto LABEL_243;
        }
        if (Object.class == 0) {
            // goto LABEL_259;
        }
        if (lookup == 0) {
            // goto LABEL_259;
        }
        v289 = Object.lookup();
        // goto LABEL_259;
        v275 = env;
        if (Class.class == 0) {
            // goto LABEL_279;
        }
        v292 = NativeSupport.raw(a1, 3, Class.class, 0);
        v275 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_279;
        }
        NativeSupport.raw(a1, v292, 0, MethodHandles.Lookup.class);
        v275 = env;
        if (String.class == 0) {
            // goto LABEL_279;
        }
        NativeSupport.raw(a1, v292, 1, String.class);
        v275 = env;
        if (MethodType.class == 0) {
            // goto LABEL_279;
        }
        NativeSupport.raw(a1, v292, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_259;
        }
        v299 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_259;
        }
        // goto LABEL_259;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_259;
        }
        v301 = env;
        if (self.findStatic == 0) {
            v290 = NativeSupport.raw(a1);
            // goto LABEL_280;
        }
        v595 = NativeSupport.raw(a1, "a");
        v289.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_259;
        }
        if (MatchException.class == 0) {
            // goto LABEL_349;
        }
        v307 = env;
        if (Class.class == 0) {
            // goto LABEL_547;
        }
        v308 = NativeSupport.raw(a1, 3, Class.class, 0, v595, v299);
        v307 = env;
        if (Object.class == 0) {
            // goto LABEL_547;
        }
        NativeSupport.raw(a1, v308, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_278:
            v319 = NativeSupport.exceptionOccurred();
            // goto LABEL_548;
        }
        v313 = env;
        if (Long.TYPE == 0) {
            v319 = NativeSupport.raw(a1);
            // goto LABEL_548;
        }
        v315 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v308[1] = v315;
        v308[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_278;
        }
        v318 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_278;
        }
        v307 = env;
        if (Object.class == 0) {
            // label LABEL_547:
            v319 = NativeSupport.raw(a1);
            // label LABEL_548:
            if ((v319 instanceof MatchException) != 0) {
                // goto LABEL_283;
            }
            // label LABEL_550:
            v333 = env;
            // goto LABEL_301;
        }
        v574 = NativeSupport.raw(a1, 3, Object.class, 0, v308);
        v574[0] = v289;
        v575 = &aWd[2];
        v574[1] = v575;
        v574[2] = v318;
        if (InternalUtil.class == 0) {
            // goto LABEL_278;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_278;
        }
        v605 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_278;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_278;
        }
        v605 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_278;
        }
        v580 = NewGlobalRef(v605);
        v605 = sub_46EF4360ED20(a1, 31190, v580);
        // label LABEL_243:
        v275 = env;
        if (Object.class == 0) {
            // label LABEL_279:
            v290 = NativeSupport.raw(a1);
            // goto LABEL_280;
        }
        v276 = NativeSupport.raw(a1, 3, Object.class, 0);
        v276[0] = v319;
        if (Long.class == 0) {
            // goto LABEL_259;
        }
        if (Long.class == 0) {
            // goto LABEL_259;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_259;
        }
        v282 = Long.valueOf();
        v276[1] = v282;
        if (NativeSupport.hasException()) {
            // goto LABEL_259;
        }
        v283 = Long.valueOf();
        v276[2] = v283;
        if (NativeSupport.hasException()) {
            // goto LABEL_259;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_259;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_259;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_259;
        }
        v287 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_259;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_259;
        }
        if (v287 != 0) {
            Throw();
            // label LABEL_259:
            v290 = NativeSupport.exceptionOccurred();
            // goto LABEL_280;
        }
        v387 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_259;
        v290 = NativeSupport.raw(a1);
        // label LABEL_280:
        v128 = env;
        if (MatchException.class == 0) {
            // goto LABEL_299;
        }
        if ((NativeSupport.raw(a1, v290, MatchException.class)) == 0) {
            // goto LABEL_300;
        }
        // label LABEL_282:
        // label LABEL_283:
        if (((int)(NativeSupport.raw(31192, v605))) == 0) {
            v337 = Object.lookup();
            return false;
            v339 = new Class[3];
            v339[0] = MethodHandles.Lookup.class;
            v339[1] = String.class;
            v339[2] = MethodType.class;
            v346 = MethodType.methodType();
            return false;
            v337.findStatic();
            return false;
            v351 = new Class[3];
            v351[0] = Object.class;
            v351[1] = Long.TYPE;
            v351[2] = Long.TYPE;
            v360 = MethodType.methodType();
            v362 = new Object[3];
            v362[0] = v337;
            v363 = &aWd[2];
            v362[1] = v363;
            v362[2] = v360;
            v605 = InternalUtil.invokeMethodHandle();
            v605 = InternalUtil.spreadOf();
            v368 = NewGlobalRef(v605);
            v605 = sub_46EF4360ED20(a1, 31192, v368);
        }
        v322 = new Object[3];
        v322[0] = v290;
        v327 = Long.valueOf();
        v322[1] = v327;
        v328 = Long.valueOf();
        v322[2] = v328;
        v332 = InternalUtil.invokeSpread();
        if (v332 != 0) {
            v333 = env;
            // label LABEL_301:
            NativeSupport.raw(a1);
            return false;
        }
        // goto LABEL_295;
    }

    // native EA: 0x46ef3bdd25a0  (([Ljava/lang/Object;)La/lk;)
    // lift confidence: low
    private static lk C(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallStaticObjectMethodA x1, ExceptionCheck x191, ExceptionClear x31, ExceptionOccurred x70, GetArrayLength x4, GetObjectArrayElement x4, GetStaticLongField x1, GetStaticObjectField x45, IsInstanceOf x40, IsSameObject x2, NewGlobalRef x19, NewObjectArray x78, NewStringUTF x38, SetObjectArrayElement x223, Throw x7, ThrowNew x9
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef3bdde620  (([Ljava/lang/Object;)[La/lk;)
    // lift confidence: medium
    private static lk[] i(Object[] arg0) {
            byte v7;
            long v17;
            Object[] v43 = new Object[4];

        if (arg0 == 0) {
            // label LABEL_34:
            // goto LABEL_37;
        }
        if (arg0.length <= 0) {
        } else {
            v7 = arg0[0] instanceof Long;
            if (v7 != 0) {
                if (arg0[0] != 0) {
                    arg0[0].longValue();
                    if (lk.b < 0) {
                        sub_46EF43746ED0(stack, lk.b);
                        if (v43[3] >= 0x10) {
                        }
                        NativeSupport.raw(stack);
                    } else {
                        v17 = new lk[(int)lk.b];
                        if (v17 != 0) {
                            v17[0] = lk.U;
                            v17[1] = lk.t;
                            v17[2] = lk.K;
                            v17[3] = lk.L;
                            v17[4] = lk.h;
                            v17[5] = lk.M;
                        }
                    }
                    return null;
                }
                // goto LABEL_34;
            }
        }
        // label LABEL_37:
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3bddecc0  ((Ljava/lang/MatchException;)Ljava/lang/MatchException;)
    // lift confidence: high
    private static MatchException a(MatchException arg0) {
        return arg0;
    }

    // native EA: 0x46ef3bddecd0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3bddf460  ((JJ)I)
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
        if (lk.class == 0) {
            // goto LABEL_138;
        }
        if (lk.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (lk.e == 0) {
            // goto LABEL_135;
        }
        if (v6 >= lk.e.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (lk.e[0] != 0) {
            // goto LABEL_7;
        }
        if (lk.class == 0) {
            // goto LABEL_138;
        }
        if (lk.d == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (lk.d == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= lk.d.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((lk.d[0] != 0) && ((lk.d[0] instanceof String) != 0)) {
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
                    v62 = ((-28) + ((v5 >> 35) & 0x7F)) + ((((-28) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = lk.d[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (lk.d[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = lk.d[0].toCharArray();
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
                        if (lk.class == 0) {
                            break;
                        }
                        if (lk.e == 0) {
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
                        if (lk.e == 0) {
                            // goto LABEL_135;
                        }
                        lk.e[(int)v6] = v50;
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

    // native EA: 0x46ef3bde0320  (()V)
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
            Object[] v397 = new Object[3];
            Object[] v400 = new Object[4];
            Object[] v403 = new Object[4];
            Object[] v406 = new Object[4];
            Object[] v409 = new Object[4];
            Object[] v412 = new Object[4];
            Object[] v415 = new Object[3];
            Object[] v417 = new Object[4];
            Object[] v419 = new Object[4];
            Object[] v421 = new Object[5];
            Object[] v424 = new Object[5];
            Object[] v427 = new Object[5];
            Object[] v430 = new Object[5];
            Object[] v433 = new Object[5];
            Object[] v436 = new Object[5];
            Object[] v439 = new Object[5];
            Object[] v442 = new Object[5];
            Object[] v445 = new Object[5];
            Object[] v448 = new Object[5];
            Object[] v451 = new Object[5];
            Object[] v460 = new Object[8];
            Object[] v463 = new Object[8];
            Object[] v466 = new Object[8];
            Object[] v469 = new Object[8];
            Object[] v472 = new Object[8];
            Object[] v475 = new Object[8];
            Object[] v478 = new Object[8];
            Object[] v481 = new Object[8];
            Object[] v484 = new Object[4];
            Object[] v485 = new Object[8];
            Object[] v487 = new Object[6];
            Object[] v488 = new Object[8];
            Object[] v490 = new Object[8];
            Object[] v492 = new Object[8];
            Object[] v494 = new Object[8];
            Object[] v496 = new Object[6];
            Object[] v497 = new Object[6];
            Object[] v498 = new Object[11];
            Object[] v500 = new Object[12];
            Object[] v501 = new Object[15];

        if (((int)(NativeSupport.raw(31205, v317))) != 0) {
            if (lk.d != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x7F0076007A004C);
            v317 = v35.intern();
            v37 = NewGlobalRef(v317);
            v317 = sub_46EF4360ED20(env, 31205, v37);
            if (lk.d != 0) {
                // label LABEL_7:
                lk.d[0] = v317;
                if (((int)(NativeSupport.raw(31206, v316))) != 0) {
                } else {
                    __rdtsc();
                    v39 = NativeSupport.newString(&0x7D007600110030);
                    v316 = v39.intern();
                    v41 = NewGlobalRef(v316);
                    v316 = sub_46EF4360ED20(env, 31206, v41);
                }
                lk.d[1] = v316;
                if (((int)(NativeSupport.raw(31207, v315))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v42 = NativeSupport.newString(&0x280002002A0046);
                    v315 = v42.intern();
                    v44 = NewGlobalRef(v315);
                    v315 = sub_46EF4360ED20(env, 31207, v44);
                }
                lk.d[2] = v315;
                if (((int)(NativeSupport.raw(31208, v314))) != 0) {
                } else {
                    __rdtsc();
                    v45 = NativeSupport.newString(&0x3A007400390019);
                    v314 = v45.intern();
                    v47 = NewGlobalRef(v314);
                    v314 = sub_46EF4360ED20(env, 31208, v47);
                }
                lk.d[3] = v314;
                if (((int)(NativeSupport.raw(31209, v313))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v48 = NativeSupport.newString(&0x33007A007A003A);
                    v313 = v48.intern();
                    v50 = NewGlobalRef(v313);
                    v313 = sub_46EF4360ED20(env, 31209, v50);
                }
                lk.d[4] = v313;
                if (((int)(NativeSupport.raw(31210, v312))) != 0) {
                } else {
                    __rdtsc();
                    v51 = NativeSupport.newString(&0xD007E0028007C);
                    v312 = v51.intern();
                    v53 = NewGlobalRef(v312);
                    v312 = sub_46EF4360ED20(env, 31210, v53);
                }
                lk.d[5] = v312;
                lk.d[6] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(31211, v311))) != 0) {
                    if (lk.e != 0) {
                        // goto LABEL_32;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v54 = NativeSupport.newString(stack);
                    v311 = v54.intern();
                    v56 = NewGlobalRef(v311);
                    v311 = sub_46EF4360ED20(env, 31211, v56);
                    if (lk.e != 0) {
                        // label LABEL_32:
                        lk.e[6] = v311;
                        if (((int)(NativeSupport.raw(31212, v310))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v57 = NativeSupport.newString(&0x16001C002A002D);
                            v310 = v57.intern();
                            v59 = NewGlobalRef(v310);
                            v310 = sub_46EF4360ED20(env, 31212, v59);
                        }
                        lk.d[7] = v310;
                        lk.d[8] = Float.TYPE;
                        if (((int)(NativeSupport.raw(31213, v309))) != 0) {
                            if (lk.e != 0) {
                                // label LABEL_45:
                                lk.e[8] = v309;
                                if (((int)(NativeSupport.raw(31214, v308))) != 0) {
                                } else {
                                    __rdtsc();
                                    v63 = NativeSupport.newString(&0x26001D00720043);
                                    v308 = v63.intern();
                                    v65 = NewGlobalRef(v308);
                                    v308 = sub_46EF4360ED20(env, 31214, v65);
                                }
                                lk.d[9] = v308;
                                if (((int)(NativeSupport.raw(31215, v307))) != 0) {
                                } else {
                                    __rdtsc();
                                    v66 = NativeSupport.newString(&0x16006700050034);
                                    v307 = v66.intern();
                                    v68 = NewGlobalRef(v307);
                                    v307 = sub_46EF4360ED20(env, 31215, v68);
                                }
                                lk.d[10] = v307;
                                if (((int)(NativeSupport.raw(31216, v306))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v69 = NativeSupport.newString(stack);
                                    v306 = v69.intern();
                                    v71 = NewGlobalRef(v306);
                                    v306 = sub_46EF4360ED20(env, 31216, v71);
                                }
                                lk.d[11] = v306;
                                if (((int)(NativeSupport.raw(31217, v305))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v72 = NativeSupport.newString(stack);
                                    v305 = v72.intern();
                                    v74 = NewGlobalRef(v305);
                                    v305 = sub_46EF4360ED20(env, 31217, v74);
                                }
                                lk.d[12] = v305;
                                if (((int)(NativeSupport.raw(31218, v304))) != 0) {
                                } else {
                                    __rdtsc();
                                    v75 = NativeSupport.newString(&0x2000620013000A);
                                    v304 = v75.intern();
                                    v77 = NewGlobalRef(v304);
                                    v304 = sub_46EF4360ED20(env, 31218, v77);
                                }
                                lk.d[13] = v304;
                                if (((int)(NativeSupport.raw(31219, v303))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v78 = NativeSupport.newString(stack);
                                    v303 = v78.intern();
                                    v80 = NewGlobalRef(v303);
                                    v303 = sub_46EF4360ED20(env, 31219, v80);
                                }
                                lk.d[14] = v303;
                                if (((int)(NativeSupport.raw(31220, v302))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v81 = NativeSupport.newString(stack);
                                    v302 = v81.intern();
                                    v83 = NewGlobalRef(v302);
                                    v302 = sub_46EF4360ED20(env, 31220, v83);
                                }
                                lk.d[15] = v302;
                                if (((int)(NativeSupport.raw(31221, v301))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v85 = NativeSupport.newString(stack);
                                    v301 = v85.intern();
                                    v87 = NewGlobalRef(v301);
                                    v301 = sub_46EF4360ED20(env, 31221, v87);
                                }
                                lk.d[16] = v301;
                                if (((int)(NativeSupport.raw(31222, v300))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v89 = NativeSupport.newString(stack);
                                    v300 = v89.intern();
                                    v91 = NewGlobalRef(v300);
                                    v300 = sub_46EF4360ED20(env, 31222, v91);
                                }
                                lk.d[17] = v300;
                                lk.d[18] = Integer.TYPE;
                                if (((int)(NativeSupport.raw(31223, v299))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v100 = NativeSupport.newString(stack);
                                    v299 = v100.intern();
                                    v102 = NewGlobalRef(v299);
                                    v299 = sub_46EF4360ED20(env, 31223, v102);
                                }
                                if (lk.e != 0) {
                                    lk.e[18] = v299;
                                    if (((int)(NativeSupport.raw(31224, v298))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v104 = NativeSupport.newString(&0x51005000110035);
                                        v298 = v104.intern();
                                        v106 = NewGlobalRef(v298);
                                        v298 = sub_46EF4360ED20(env, 31224, v106);
                                    }
                                    lk.d[19] = v298;
                                    if (((int)(NativeSupport.raw(31225, v297))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v108 = NativeSupport.newString(stack);
                                        v297 = v108.intern();
                                        v110 = NewGlobalRef(v297);
                                        v297 = sub_46EF4360ED20(env, 31225, v110);
                                    }
                                    lk.d[20] = v297;
                                    if (((int)(NativeSupport.raw(31227, v296))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        v112 = NativeSupport.newString(&0x2A006C00280055);
                                        v296 = v112.intern();
                                        v114 = NewGlobalRef(v296);
                                        v296 = sub_46EF4360ED20(env, 31227, v114);
                                    }
                                    lk.d[21] = v296;
                                    if (((int)(NativeSupport.raw(31229, v295))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v116 = NativeSupport.newString(&0x31007800470018);
                                        v295 = v116.intern();
                                        v118 = NewGlobalRef(v295);
                                        v295 = sub_46EF4360ED20(env, 31229, v118);
                                    }
                                    lk.d[22] = v295;
                                    if (((int)(NativeSupport.raw(31230, v294))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v120 = NativeSupport.newString(&0x23002B005F007B);
                                        v294 = v120.intern();
                                        v122 = NewGlobalRef(v294);
                                        v294 = sub_46EF4360ED20(env, 31230, v122);
                                    }
                                    lk.d[23] = v294;
                                    if (((int)(NativeSupport.raw(31231, v293))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v124 = NativeSupport.newString(&0x73002B0079003A);
                                        v293 = v124.intern();
                                        v126 = NewGlobalRef(v293);
                                        v293 = sub_46EF4360ED20(env, 31231, v126);
                                    }
                                    lk.d[24] = v293;
                                    if (((int)(NativeSupport.raw(31232, v292))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v128 = NativeSupport.newString(&0x1000470044001B);
                                        v292 = v128.intern();
                                        v130 = NewGlobalRef(v292);
                                        v292 = sub_46EF4360ED20(env, 31232, v130);
                                    }
                                    lk.d[25] = v292;
                                    if (((int)(NativeSupport.raw(31233, v291))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v132 = NativeSupport.newString(&0x5A00040052000C);
                                        v291 = v132.intern();
                                        v134 = NewGlobalRef(v291);
                                        v291 = sub_46EF4360ED20(env, 31233, v134);
                                    }
                                    lk.d[26] = v291;
                                    if (((int)(NativeSupport.raw(31234, v290))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v136 = NativeSupport.newString(stack);
                                        v290 = v136.intern();
                                        v138 = NewGlobalRef(v290);
                                        v290 = sub_46EF4360ED20(env, 31234, v138);
                                    }
                                    lk.d[27] = v290;
                                    if (((int)(NativeSupport.raw(31235, v289))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v140 = NativeSupport.newString(stack);
                                        v289 = v140.intern();
                                        v142 = NewGlobalRef(v289);
                                        v289 = sub_46EF4360ED20(env, 31235, v142);
                                    }
                                    lk.d[28] = v289;
                                    if (((int)(NativeSupport.raw(31236, v288))) != 0) {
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
                                        v144 = NativeSupport.newString(stack);
                                        v288 = v144.intern();
                                        v146 = NewGlobalRef(v288);
                                        v288 = sub_46EF4360ED20(env, 31236, v146);
                                    }
                                    lk.d[29] = v288;
                                    if (((int)(NativeSupport.raw(31237, v287))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v148 = NativeSupport.newString(stack);
                                        v287 = v148.intern();
                                        v150 = NewGlobalRef(v287);
                                        v287 = sub_46EF4360ED20(env, 31237, v150);
                                    }
                                    lk.d[30] = v287;
                                    if (((int)(NativeSupport.raw(31238, v286))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v152 = NativeSupport.newString(stack);
                                        v286 = v152.intern();
                                        v154 = NewGlobalRef(v286);
                                        v286 = sub_46EF4360ED20(env, 31238, v154);
                                    }
                                    lk.d[31] = v286;
                                    if (((int)(NativeSupport.raw(31239, v285))) != 0) {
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
                                        v285 = v156.intern();
                                        v158 = NewGlobalRef(v285);
                                        v285 = sub_46EF4360ED20(env, 31239, v158);
                                    }
                                    lk.d[32] = v285;
                                    if (((int)(NativeSupport.raw(31240, v284))) != 0) {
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
                                        v284 = v160.intern();
                                        v162 = NewGlobalRef(v284);
                                        v284 = sub_46EF4360ED20(env, 31240, v162);
                                    }
                                    lk.d[33] = v284;
                                    if (((int)(NativeSupport.raw(31241, v283))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v164 = NativeSupport.newString(stack);
                                        v283 = v164.intern();
                                        v166 = NewGlobalRef(v283);
                                        v283 = sub_46EF4360ED20(env, 31241, v166);
                                    }
                                    lk.d[34] = v283;
                                    if (((int)(NativeSupport.raw(31242, v282))) != 0) {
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
                                        v282 = v168.intern();
                                        v170 = NewGlobalRef(v282);
                                        v282 = sub_46EF4360ED20(env, 31242, v170);
                                    }
                                    lk.d[35] = v282;
                                    if (((int)(NativeSupport.raw(31243, v281))) != 0) {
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
                                        v281 = v172.intern();
                                        v174 = NewGlobalRef(v281);
                                        v281 = sub_46EF4360ED20(env, 31243, v174);
                                    }
                                    lk.d[36] = v281;
                                    if (((int)(NativeSupport.raw(31245, v280))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v176 = NativeSupport.newString(stack);
                                        v280 = v176.intern();
                                        v178 = NewGlobalRef(v280);
                                        v280 = sub_46EF4360ED20(env, 31245, v178);
                                    }
                                    lk.d[37] = v280;
                                    if (((int)(NativeSupport.raw(31248, v279))) != 0) {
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
                                        v180 = NativeSupport.newString(stack);
                                        v279 = v180.intern();
                                        v182 = NewGlobalRef(v279);
                                        v279 = sub_46EF4360ED20(env, 31248, v182);
                                    }
                                    lk.d[38] = v279;
                                    if (((int)(NativeSupport.raw(31249, v278))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v184 = NativeSupport.newString(stack);
                                        v278 = v184.intern();
                                        v186 = NewGlobalRef(v278);
                                        v278 = sub_46EF4360ED20(env, 31249, v186);
                                    }
                                    lk.d[39] = v278;
                                    if (((int)(NativeSupport.raw(31250, v277))) != 0) {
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
                                        v277 = v188.intern();
                                        v190 = NewGlobalRef(v277);
                                        v277 = sub_46EF4360ED20(env, 31250, v190);
                                    }
                                    lk.d[40] = v277;
                                    if (((int)(NativeSupport.raw(31251, v276))) != 0) {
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
                                        v276 = v192.intern();
                                        v194 = NewGlobalRef(v276);
                                        v276 = sub_46EF4360ED20(env, 31251, v194);
                                    }
                                    lk.d[41] = v276;
                                    if (((int)(NativeSupport.raw(31252, v275))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v196 = NativeSupport.newString(stack);
                                        v275 = v196.intern();
                                        v198 = NewGlobalRef(v275);
                                        v275 = sub_46EF4360ED20(env, 31252, v198);
                                    }
                                    lk.d[42] = v275;
                                    if (((int)(NativeSupport.raw(31256, v274))) != 0) {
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
                                        v200 = NativeSupport.newString(stack);
                                        v274 = v200.intern();
                                        v202 = NewGlobalRef(v274);
                                        v274 = sub_46EF4360ED20(env, 31256, v202);
                                    }
                                    lk.d[43] = v274;
                                    if (((int)(NativeSupport.raw(31257, v273))) != 0) {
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
                                        v273 = v204.intern();
                                        v206 = NewGlobalRef(v273);
                                        v273 = sub_46EF4360ED20(env, 31257, v206);
                                    }
                                    lk.d[44] = v273;
                                    if (((int)(NativeSupport.raw(31258, v272))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v208 = NativeSupport.newString(stack);
                                        v272 = v208.intern();
                                        v210 = NewGlobalRef(v272);
                                        v272 = sub_46EF4360ED20(env, 31258, v210);
                                    }
                                    lk.d[45] = v272;
                                    if (((int)(NativeSupport.raw(31259, v271))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v212 = NativeSupport.newString(&0x550011003C0056);
                                        v271 = v212.intern();
                                        v214 = NewGlobalRef(v271);
                                        v271 = sub_46EF4360ED20(env, 31259, v214);
                                    }
                                    lk.d[46] = v271;
                                    if (((int)(NativeSupport.raw(31260, v270))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v216 = NativeSupport.newString(stack);
                                        v270 = v216.intern();
                                        v218 = NewGlobalRef(v270);
                                        v270 = sub_46EF4360ED20(env, 31260, v218);
                                    }
                                    lk.d[47] = v270;
                                    if (((int)(NativeSupport.raw(31261, v269))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v220 = NativeSupport.newString(stack);
                                        v269 = v220.intern();
                                        v222 = NewGlobalRef(v269);
                                        v269 = sub_46EF4360ED20(env, 31261, v222);
                                    }
                                    lk.d[48] = v269;
                                    if (((int)(NativeSupport.raw(31262, v268))) != 0) {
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
                                        v268 = v224.intern();
                                        v226 = NewGlobalRef(v268);
                                        v268 = sub_46EF4360ED20(env, 31262, v226);
                                    }
                                    lk.d[49] = v268;
                                    if (((int)(NativeSupport.raw(31263, v267))) != 0) {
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
                                        v228 = NativeSupport.newString(stack);
                                        v267 = v228.intern();
                                        v230 = NewGlobalRef(v267);
                                        v267 = sub_46EF4360ED20(env, 31263, v230);
                                    }
                                    lk.d[50] = v267;
                                    if (((int)(NativeSupport.raw(31264, v266))) != 0) {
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
                                        v266 = v232.intern();
                                        v234 = NewGlobalRef(v266);
                                        v266 = sub_46EF4360ED20(env, 31264, v234);
                                    }
                                    lk.d[51] = v266;
                                    if (((int)(NativeSupport.raw(31266, v265))) != 0) {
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
                                        v236 = NativeSupport.newString(stack);
                                        v265 = v236.intern();
                                        v238 = NewGlobalRef(v265);
                                        v265 = sub_46EF4360ED20(env, 31266, v238);
                                    }
                                    lk.d[52] = v265;
                                    if (((int)(NativeSupport.raw(31268, v264))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v240 = NativeSupport.newString(stack);
                                        v264 = v240.intern();
                                        v242 = NewGlobalRef(v264);
                                        v264 = sub_46EF4360ED20(env, 31268, v242);
                                    }
                                    lk.d[53] = v264;
                                    if (((int)(NativeSupport.raw(31270, v263))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v244 = NativeSupport.newString(stack);
                                        v263 = v244.intern();
                                        v246 = NewGlobalRef(v263);
                                        v263 = sub_46EF4360ED20(env, 31270, v246);
                                    }
                                    lk.d[54] = v263;
                                    if (((int)(NativeSupport.raw(31271, v262))) != 0) {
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
                                        v248 = NativeSupport.newString(stack);
                                        v262 = v248.intern();
                                        v250 = NewGlobalRef(v262);
                                        v262 = sub_46EF4360ED20(env, 31271, v250);
                                    }
                                    lk.d[55] = v262;
                                    if (((int)(NativeSupport.raw(31273, v261))) != 0) {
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
                                        v261 = v252.intern();
                                        v254 = NewGlobalRef(v261);
                                        v261 = sub_46EF4360ED20(env, 31273, v254);
                                    }
                                    lk.d[56] = v261;
                                    if (((int)(NativeSupport.raw(31275, v260))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v256 = NativeSupport.newString(stack);
                                        v260 = v256.intern();
                                        v258 = NewGlobalRef(v260);
                                        v260 = sub_46EF4360ED20(env, 31275, v258);
                                    }
                                    lk.d[57] = v260;
                                    return;
                                }
                                // label LABEL_168:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v60 = NativeSupport.newString(stack);
                            v309 = v60.intern();
                            v62 = NewGlobalRef(v309);
                            v309 = sub_46EF4360ED20(env, 31213, v62);
                            if (lk.e != 0) {
                                // goto LABEL_45;
                            }
                        }
                        // goto LABEL_168;
                    }
                }
                // goto LABEL_168;
            }
        }
        // goto LABEL_168;
    }

    private static Class b(long arg0, long arg1) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3bde64b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    private static Field b(Class arg0, String arg1, Class arg2) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3bde6930  ((JJ)Ljava/lang/reflect/Field;)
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

        if (lk.class == 0) {
            // goto LABEL_4;
        }
        if (lk.a == 0) {
            // goto LABEL_4;
        }
        v150 = lk.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (lk.d == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (lk.d == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= lk.d.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (lk.d[0] != 0) {
            v16 = lk.d[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (lk.e == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (lk.e == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < lk.e.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (lk.e[0] != 0) {
                        v150 = lk.e[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (lk.e[0] != 0) {
                            v150 = lk.e[0].substring(v151);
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
                            if (lk.class == 0) {
                                // goto LABEL_4;
                            }
                            if (lk.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = lk.b(v150);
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
                            if (lk.e[0] != 0) {
                                v150 = lk.e[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (lk.e[0] != 0) {
                                    v150 = lk.e[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (lk.e[0] != 0) {
                                        v150 = lk.e[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = lk.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (lk.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = lk.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (lk.d == 0) {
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
                                                if (lk.d == 0) {
                                                    // goto LABEL_182;
                                                }
                                                lk.d[(int)v151] = v124;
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
                                                        if (lk.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (lk.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = lk.b(v150);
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
                                            if (lk.e[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = lk.e[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(31226, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 31226, v94);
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
                                                if (((int)(NativeSupport.raw(31228, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 31228, v148);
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
                                            if (lk.e[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = lk.e[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = lk.e[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (lk.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (lk.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = lk.b(&0x70DD53FE8486A);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = lk.e[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (lk.class == 0) {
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
        v108 = lk.d[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (lk.d[0] == 0) {
            // goto LABEL_182;
        }
        v150 = lk.d[0].getKey();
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

    // native EA: 0x46ef3bde8940  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    private static Method d(long arg0, long arg1) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3bde90c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 199)) > 0x34) || (, !(_bittest64(&0x10000000000041, (int)(v139 + 57))))) {
            if (((int)v139) != 165) {
                if (lk.class == 0) {
                    // goto LABEL_19;
                }
                if (lk.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (lk.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, lk.class, lk.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (lk.d == 0) {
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
                v139 = NativeSupport.raw(a1, lk.class, lk.d);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (lk.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, lk.class, lk.a, arg4);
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
                                    if (v139 == 36) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 201) {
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
        if (lk.class == 0) {
            // goto LABEL_19;
        }
        if (lk.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, lk.class, lk.c, arg4);
        v20 = env;
        if (lk.d == 0) {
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
        v139 = NativeSupport.raw(a1, lk.class, lk.d);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (lk.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, lk.class, lk.a, arg4);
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
                            case 199:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 205:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 251:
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
        if (((int)(NativeSupport.raw(31244, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 31244, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(31246, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 31246, v111);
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
        if (((int)(NativeSupport.raw(31247, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 31247, v114);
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

    // native EA: 0x46ef3bdeaee0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = lk.a(arg0);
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

    // native EA: 0x46ef3bdeb560  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (lk.class == 0) {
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
        if (lk.class == 0) {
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
        if (((int)(NativeSupport.raw(31253, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 31253, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(31254, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 31254, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(31255, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 31255, v79);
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
            super.<init>(v86, lk.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3bdec710  (()V)
    // lift confidence: low
    private static void _48de278ccca8532b541a8232ee7709bf() {
            long v14;
            long v15;
            long v24;
            long v28;
            long v29;
            long v33;
            long v35;
            long v41;
            long v43;
            long v44;
            long v46;
            int v47;
            long v57;
            long v64;
            long v66;
            int v67;
            int v71;
            int v73;
            int v74;
            int v78;
            long v79;
            long v88;
            long v89;
            long v90;
            long v92;
            long v94;
            long v96;
            long v101;
            long v102;
            int v103;
            long v106;
            int v107;
            int v109;
            int v113;
            int v114;
            int v115;
            long v116;
            long v118;
            int v121;
            long v122;
            int v125;
            int v127;
            int v128;
            long v129;
            long v131;
            long v132;
            long v133;
            long v135;
            long v139;
            long v140;
            long v141;
            long v143;
            long v147;
            long v150;
            int v151;
            int v152;
            long v159;
            long v169;
            long v175;
            long v183;
            long v186;
            long v189;
            long v192;
            long v198;
            int v199;
            long v200;
            long v202;
            long v204;
            long v206;
            long v208;
            long v210;
            long v212;
            long v214;
            long v220;
            long v228;
            long v232;
            long v236;
            long v240;
            long v244;
            long v252;
            long v264;
            long v267;
            byte v274;
            byte v275;
            byte v276;
            long v281;
            long v282;
            long v287;
            long v289;
            long v290;
            long v291;
            long v292;
            long v293;
            long v294;
            long v295;
            long v326;
            int v327;
            long v329;
            int v330;
            Object[] v331 = new Object[2];
            Object[] v333 = new Object[4];
            Object[] v335 = new Object[4];
            Object[] v343 = new Object[10];
            Object[] v346 = new Object[13];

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
            // goto LABEL_298;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Wk == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (lk.class == 0) {
            // goto LABEL_4;
        }
        if (lk.a == 0) {
            // goto LABEL_4;
        }
        lk.a = odd.Wk(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = lk.a ^ 0x56B5399B33AD;
        v15 = lk.a ^ 0x60AFC0925730;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (lk.d == 0) {
            // goto LABEL_4;
        }
        lk.d = new Object[(int)58];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (lk.e == 0) {
            // goto LABEL_4;
        }
        lk.e = new String[(int)58];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (lk.a == 0) {
            // goto LABEL_4;
        }
        lk.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(31265, v295))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v41 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v295 = v41.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v43 = NewGlobalRef(v295);
            v24 = sub_46EF4360ED20(env, 31265, v43);
        }
        v28 = Cipher.getInstance(v24);
        if (((int)(NativeSupport.raw(31267, v294))) != 0) {
        } else {
            __rdtsc();
            v44 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v294 = v44.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v46 = NewGlobalRef(v294);
            v29 = sub_46EF4360ED20(env, 31267, v46);
        }
        v33 = new byte[8];
        if (v33 != 0) {
            v35 = HIBYTE(lk.a);
            v264 = (int)(((int)(v35 >>> 32)) >>> 32);
            v287 = (byte)v35;
            v264 = (byte)v35;
            if ((((int)0) >= v33.length) || (((int)0) < 0)) {
                // label LABEL_301:
                // label LABEL_299:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v33, (int)0, 1, v264);
            while (1) {
                v264 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v33 == 0) {
                    break;
                }
                if ((((int)1) >= v33.length) || (((int)1) < 0)) {
                    // goto LABEL_301;
                }
                NativeSupport.setByteArrayRegion(v33, (int)1, 1, v264);
                if (0 < 0xFF) {
                    v47 = 0 + 1;
                } else {
                    v329 = Cipher.getInstance(v24);
                    v330 = SecretKeyFactory.getInstance(v29);
                    SecretKeyFactory.getInstance(v29) = v330;
                }
                if (8 == 64) {
                    if (v33 == 0) {
                        break;
                    }
                    super.<init>(v33);
                    if ((SecretKeyFactory.getInstance(v29)) == 0) {
                        break;
                    }
                    v57 = new IvParameterSpec();
                    if (v57 != 0) {
                        if (v57 == 0) {
                            break;
                        }
                        super.<init>(new byte[8]);
                        if (v329 == 0) {
                            break;
                        }
                        v329.init(2, SecretKeyFactory.getInstance(v29).generateSecret(v33), v57);
                        v64 = new String[(int)6];
                        if (v64 != 0) {
                            if (((int)(NativeSupport.raw(31269, v293))) != 0) {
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
                                v129 = NativeSupport.newString(stack);
                                if (self.intern == 0) {
                                    // goto LABEL_4;
                                }
                                v293 = v129.intern();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v131 = NewGlobalRef(v293);
                                v66 = sub_46EF4360ED20(env, 31269, v131);
                            }
                            v67 = sub_46EF4360F510(env, v66);
                            // label LABEL_83:
                            v267 = 0;
                            v78 = (-1) + 1;
                            v79 = (int)(((int)(((-1) + 1) >>> 32)) >>> 32);
                            v79 = (8 + (-1)) + 1;
                            if (v66 == 0) {
                                break;
                            }
                            while (1) {
                                v282 = v67;
                                v88 = v66.substring((-1) + 1, v79);
                                if (((int)(NativeSupport.raw(31274, v291))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v90 = NativeSupport.newString(stack);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v291 = v90.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v92 = NewGlobalRef(v291);
                                    v89 = sub_46EF4360ED20(env, 31274, v92);
                                }
                                if (String.class == 0) {
                                    break;
                                }
                                if (self.getBytes == 0) {
                                    break;
                                }
                                if (v88 == 0) {
                                    // goto LABEL_298;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v94 = v88.getBytes(v89);
                                if (Cipher.class == 0) {
                                    break;
                                }
                                if (self.doFinal == 0) {
                                    break;
                                }
                                if (v28 == 0) {
                                    // goto LABEL_298;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v96 = v28.doFinal(v94);
                                if (lk.class == 0) {
                                    break;
                                }
                                if (lk.a == 0) {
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
                                if ((lk.a(v28.doFinal(v94))) == 0) {
                                    // goto LABEL_298;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v102 = lk.a(v28.doFinal(v94)).intern();
                                if (v267 >= 0xFF) {
                                    v101 = -1;
                                } else {
                                    v103 = v267 + 1;
                                }
                                if (((int)v101) != 0) {
                                    if (v64 == 0) {
                                        // goto LABEL_298;
                                    }
                                    v64[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if ((v78 + 8) < ((int)v282)) {
                                        v125 = v78 + 8;
                                        if (v66 == 0) {
                                            // goto LABEL_298;
                                        }
                                        v127 = 0 + 1;
                                        v128 = v66.charAt(v78 + 8);
                                        v71 = v103 + 1;
                                        v73 = v66.charAt(v78 + 8);
                                        v74 = 0 + 1;
                                        if (v103 == 255) {
                                        }
                                        // goto LABEL_83;
                                        // goto LABEL_4;
                                    }
                                    if (((int)(NativeSupport.raw(31272, v292))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v116 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v292 = v116.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v118 = NewGlobalRef(v292);
                                        v106 = sub_46EF4360ED20(env, 31272, v118);
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v114 = sub_46EF4360F510(env, v106);
                                } else {
                                    if (v64 == 0) {
                                        // goto LABEL_298;
                                    }
                                    v64[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if ((v78 + 8) >= ((int)v282)) {
                                        if (((int)(NativeSupport.raw(31276, v290))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v133 = NativeSupport.newString(stack);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v290 = v133.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v135 = NewGlobalRef(v290);
                                            v132 = sub_46EF4360ED20(env, 31276, v135);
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
                                        v139 = Cipher.getInstance(v132);
                                        if (((int)(NativeSupport.raw(31277, v289))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v141 = NativeSupport.newString(&4522052);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v289 = v141.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v143 = NewGlobalRef(v289);
                                            v140 = sub_46EF4360ED20(env, 31277, v143);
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
                                        v147 = new byte[8];
                                        if (v147 == 0) {
                                            // goto LABEL_4;
                                        }
                                        v264 = __PAIR64__((int)(v35 >>> 32), v287);
                                        if ((((int)0) >= v147.length) || (((int)0) < 0)) {
                                            // goto LABEL_301;
                                        }
                                        NativeSupport.setByteArrayRegion(v147, (int)0, 1, v264);
                                        while (1) {
                                            v282 = 1;
                                            v159 = ((long)(v14 << 8)) >> 56;
                                            v264 = (int)(((int)(v159 >>> 32)) >>> 32);
                                            v264 = (byte)v159;
                                            if (v147 == 0) {
                                                // goto LABEL_298;
                                            }
                                            if ((((int)1) >= v147.length) || (((int)1) < 0)) {
                                                // goto LABEL_301;
                                            }
                                            NativeSupport.setByteArrayRegion(v147, (int)1, 1, v264);
                                            if (v103 >= 0xFF) {
                                                v326 = Cipher.getInstance(v132);
                                                v327 = SecretKeyFactory.getInstance(v140);
                                                SecretKeyFactory.getInstance(v140) = v327;
                                            } else {
                                                ++v152;
                                            }
                                            v151 = v282 + 1;
                                            v150 = 8 + 8;
                                            v281 = 0;
                                            if (v150 == 64) {
                                                if (DESKeySpec.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v147 == 0) {
                                                    // goto LABEL_298;
                                                }
                                                super.<init>(v147);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (SecretKeyFactory.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.generateSecret == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if ((SecretKeyFactory.getInstance(v140)) == 0) {
                                                    // goto LABEL_298;
                                                }
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (IvParameterSpec.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v169 = new IvParameterSpec();
                                                if (v169 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (IvParameterSpec.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v169 == 0) {
                                                    // goto LABEL_298;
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
                                                if (v326 == 0) {
                                                    // goto LABEL_298;
                                                }
                                                v326.init(2, SecretKeyFactory.getInstance(v140).generateSecret(v147), v169);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v175 = new byte[8];
                                                if (v175 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (((int)0) >= v175.length) {
                                                    // goto LABEL_301;
                                                }
                                                if (((int)0) < 0) {
                                                    // goto LABEL_301;
                                                }
                                                v276 = (int)(SHIBYTE(0xA30531936C498859));
                                                NativeSupport.setByteArrayRegion(v175, (int)0, 1, v276, Cipher.class);
                                                if (((int)1) >= v175.length) {
                                                    // goto LABEL_301;
                                                }
                                                if (((int)1) < 0) {
                                                    // goto LABEL_301;
                                                }
                                                v275 = (int)(SBYTE6(0xA30531936C498859));
                                                NativeSupport.setByteArrayRegion(v175, (int)1, 1, v275);
                                                if (((int)2) >= v175.length) {
                                                    // goto LABEL_301;
                                                }
                                                if (((int)2) < 0) {
                                                    // goto LABEL_301;
                                                }
                                                v274 = (int)(SBYTE5(0xA30531936C498859));
                                                NativeSupport.setByteArrayRegion(v175, (int)2, 1, v274);
                                                v183 = (int)(0xA30531936C498859 >>> 32);
                                                v183 = SBYTE4(0xA30531936C498859);
                                                if (((int)3) >= v175.length) {
                                                    // goto LABEL_301;
                                                }
                                                if (((int)3) < 0) {
                                                    // goto LABEL_301;
                                                }
                                                NativeSupport.setByteArrayRegion(v175, (int)3, 1, v183);
                                                v186 = 0xA30531936C498859 >> 24;
                                                v186 = SBYTE3(0xA30531936C498859);
                                                if (((int)4) >= v175.length) {
                                                    // goto LABEL_301;
                                                }
                                                if (((int)4) < 0) {
                                                    // goto LABEL_301;
                                                }
                                                NativeSupport.setByteArrayRegion(v175, (int)4, 1, v186);
                                                v189 = 0xA30531936C498859 >> 16;
                                                v189 = SBYTE2(0xA30531936C498859);
                                                if (((int)5) >= v175.length) {
                                                    // goto LABEL_301;
                                                }
                                                if (((int)5) < 0) {
                                                    // goto LABEL_301;
                                                }
                                                NativeSupport.setByteArrayRegion(v175, (int)5, 1, v189);
                                                v192 = 0xA30531936C498859 >> 8;
                                                v192 = SBYTE1(0xA30531936C498859);
                                                if (((int)6) >= v175.length) {
                                                    // goto LABEL_301;
                                                }
                                                if (((int)6) < 0) {
                                                    // goto LABEL_301;
                                                }
                                                NativeSupport.setByteArrayRegion(v175, (int)6, 1, v192);
                                                if ((((int)7) >= v175.length) || (((int)7) < 0)) {
                                                    // goto LABEL_301;
                                                }
                                                NativeSupport.setByteArrayRegion(v175, (int)7, 1, &0xA30531936C498859);
                                                if (Cipher.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.doFinal == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (v139 == 0) {
                                                    // goto LABEL_298;
                                                }
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v198 = v139.doFinal(v175);
                                                if ((v139.doFinal(v175)) == 0) {
                                                    // goto LABEL_298;
                                                }
                                                v199 = v139.doFinal(v175).length;
                                                if ((((int)0) < v199) && (((int)0) >= 0)) {
                                                    v200 = GetPrimitiveArrayCritical(v198, 0);
                                                    ReleasePrimitiveArrayCritical(v198, v200, 2);
                                                    if ((((int)1) < v198.length) && (((int)1) >= 0)) {
                                                        v202 = GetPrimitiveArrayCritical(v198, 0);
                                                        ReleasePrimitiveArrayCritical(v198, v202, 2);
                                                        if ((((int)2) < v198.length) && (((int)2) >= 0)) {
                                                            v204 = GetPrimitiveArrayCritical(v198, 0);
                                                            ReleasePrimitiveArrayCritical(v198, v204, 2);
                                                            if ((((int)3) < v198.length) && (((int)3) >= 0)) {
                                                                v206 = GetPrimitiveArrayCritical(v198, 0);
                                                                ReleasePrimitiveArrayCritical(v198, v206, 2);
                                                                if ((((int)4) < v198.length) && (((int)4) >= 0)) {
                                                                    v208 = GetPrimitiveArrayCritical(v198, 0);
                                                                    ReleasePrimitiveArrayCritical(v198, v208, 2);
                                                                    if ((((int)5) < v198.length) && (((int)5) >= 0)) {
                                                                        v210 = GetPrimitiveArrayCritical(v198, 0);
                                                                        ReleasePrimitiveArrayCritical(v198, v210, 2);
                                                                        if ((((int)6) < v198.length) && (((int)6) >= 0)) {
                                                                            v212 = GetPrimitiveArrayCritical(v198, 0);
                                                                            ReleasePrimitiveArrayCritical(v198, v212, 2);
                                                                            if ((((int)7) < v198.length) && (((int)7) >= 0)) {
                                                                                v214 = GetPrimitiveArrayCritical(v198, 0);
                                                                                ReleasePrimitiveArrayCritical(v198, v214, 2);
                                                                                if (((int)(v281 - 255)) > 0xFFFFFEFF) {
        }
                                                                                if (lk.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lk.b == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                lk.b = 0xA30531936C498859;
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lk.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v220 = new lk();
                                                                                if (v220 == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (v64 == 0) {
                                                                                    // goto LABEL_298;
                                                                                }
                                                                                if ((((int)5) < v64.length) && (((int)5) >= 0)) {
                                                                                    if (v220 == 0) {
                                                                                        // goto LABEL_298;
                                                                                    }
                                                                                    super.<init>(v64[5], 0);
                                                                                    lk.U = v220;
                                                                                    v228 = new lk();
                                                                                    if (v228 != 0) {
                                                                                        if ((((int)1) >= v64.length) || (((int)1) < 0)) {
                                                                                            // goto LABEL_301;
                                                                                        }
                                                                                        if (v228 == 0) {
                                                                                            // goto LABEL_298;
                                                                                        }
                                                                                        super.<init>(v64[1], 1);
                                                                                        lk.t = v228;
                                                                                        v232 = new lk();
                                                                                        if (v232 != 0) {
                                                                                            if ((((int)4) >= v64.length) || (((int)4) < 0)) {
                                                                                                // goto LABEL_301;
                                                                                            }
                                                                                            if (v232 == 0) {
                                                                                                // goto LABEL_298;
                                                                                            }
                                                                                            super.<init>(v64[4], 2);
                                                                                            lk.K = v232;
                                                                                            v236 = new lk();
                                                                                            if (v236 != 0) {
                                                                                                if ((((int)2) >= v64.length) || (((int)2) < 0)) {
                                                                                                    // goto LABEL_301;
                                                                                                }
                                                                                                if (v236 == 0) {
                                                                                                    // goto LABEL_298;
                                                                                                }
                                                                                                super.<init>(v64[2], 3);
                                                                                                lk.L = v236;
                                                                                                v240 = new lk();
                                                                                                if (v240 != 0) {
                                                                                                    if ((((int)0) >= v64.length) || (((int)0) < 0)) {
                                                                                                        // goto LABEL_301;
                                                                                                    }
                                                                                                    if (v240 == 0) {
                                                                                                        // goto LABEL_298;
                                                                                                    }
                                                                                                    super.<init>(v64[0], 4);
                                                                                                    lk.h = v240;
                                                                                                    v244 = new lk();
                                                                                                    if (v244 != 0) {
                                                                                                        if ((((int)3) >= v64.length) || (((int)3) < 0)) {
                                                                                                            // goto LABEL_301;
                                                                                                        }
                                                                                                        if (v244 == 0) {
                                                                                                            // goto LABEL_298;
                                                                                                        }
                                                                                                        super.<init>(v64[3], 5);
                                                                                                        lk.M = v244;
                                                                                                        v252 = Long.valueOf(v15);
                                                                                                        v15[0] = /*value unresolved*/ null;
                                                                                                        lk.c = lk.i(v15);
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
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                // goto LABEL_301;
                                            }
                                        }
                                    }
                                    v107 = lk.i(v15);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.charAt == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (v281 == 0) {
                                        // goto LABEL_298;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v109 = v281.charAt(v78 + 8);
                                    if (v103 == 255) {
                                    } else {
                                        v115 = v103 + 1;
                                        v113 = v281.charAt(v78 + 8);
                                    }
                                }
                                v267 = v115;
                                v121 = v107 + 1;
                                v122 = (int)(((int)((v107 + 1) >>> 32)) >>> 32);
                                v122 = (v113 + v107) + 1;
                                if (v281 == 0) {
                                    // goto LABEL_298;
                                }
                                v74 = 0 + 1;
                                continue;
                                // goto LABEL_4;
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_298:
            // goto LABEL_299;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
