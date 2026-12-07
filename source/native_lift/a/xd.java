package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/xd  (readable: AutoJumpReset)
// module: Auto Jump Reset
public class xd extends xC {

    private bN v; // La/bN;
    private AQ j; // La/AQ;
    private AQ f; // La/AQ;
    private AQ D; // La/AQ;
    private boolean q; // Z
    private dp g; // La/dp;
    private static long a; // J
    private static String b; // Ljava/lang/String;
    private static long[] c; // [J
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map h; // Ljava/util/Map;
    private static Object[] k; // [Ljava/lang/Object;
    private static String[] l; // [Ljava/lang/String;

    public xd() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef4276aad0  (()V)
    // lift confidence: medium
    public void W() {
            long v11;
            long v13;
            long v17;
            long v21;
            long v25;
            long v29;
            long v34;
            long v35;
            long v39;
            long v43;
            long v48;
            long v49;
            long v55;
            long v57;
            long v64;
            long v73;
            long v80;
            long v82;
            long v83;
            long v88;
            long v91;
            long v93;
            long v100;
            long v105;
            long v111;
            long v114;
            long v116;
            long v122;
            long v125;
            long v127;
            long v134;
            long v142;
            long v151;
            long v153;
            long v159;
            long v165;
            long v167;
            long v168;
            long v169;
            long v170;

        if (self == 0) {
            // goto LABEL_55;
        }
        super.W();
        v11 = xd.a ^ 0x54B9FCA19A37;
        v167 = 3483;
        v169 = xd.a ^ 0x54B9FCA19A37;
        v168 = xd.a ^ 0x5F6F08C7B96A4EF9;
        if (((int)(NativeSupport.raw(4550, v165))) == 0) {
            v55 = Object.lookup();
            return;
            v57 = new Class[3];
            v57[0] = MethodHandles.Lookup.class;
            v57[1] = String.class;
            v57[2] = MethodType.class;
            v64 = MethodType.methodType();
            return;
            v55.findStatic();
            v73 = new Class[2];
            v73[0] = Integer.TYPE;
            v73[1] = Long.TYPE;
            v80 = MethodType.methodType();
            v82 = new Object[3];
            v82[0] = v55;
            v83 = &aBxes[3];
            v82[1] = v83;
            v82[2] = v80;
            v165 = InternalUtil.invokeMethodHandle();
            v165 = InternalUtil.spreadOf();
            v88 = NewGlobalRef(v165);
            v165 = sub_46EF4360ED20(env, 4550, v88);
        }
        v13 = new Object[2];
        v17 = Integer.valueOf();
        v13[0] = v17;
        v21 = Long.valueOf();
        v13[1] = v21;
        v25 = InternalUtil.invokeSpread();
        v167 = v25.intValue();
        self.q = (int)v167;
        if (((int)(NativeSupport.raw(4552, v165))) == 0) {
            v91 = Object.lookup();
            return;
            v93 = new Class[3];
            v93[0] = MethodHandles.Lookup.class;
            v93[1] = String.class;
            v93[2] = MethodType.class;
            v100 = MethodType.methodType();
            return;
            v170 = v91.findStatic();
            return;
            v105 = new Class[2];
            v111 = GetStaticObjectField(Long.class);
            v105[0] = v111;
            v105[1] = Long.TYPE;
            v114 = MethodType.methodType();
            v116 = new Object[3];
            v116[0] = v91;
            v116[1] = "\u00c7";
            v116[2] = v114;
            v165 = InternalUtil.invokeMethodHandle();
            v165 = InternalUtil.spreadOf();
            v122 = NewGlobalRef(v165);
            v165 = sub_46EF4360ED20(env, 4552, v122);
        }
        v29 = new Object[2];
        v34 = Long.valueOf();
        v29[0] = v34;
        v35 = Long.valueOf();
        v29[1] = v35;
        v39 = InternalUtil.invokeSpread();
        if (v39 != 0) {
            v39.O(self);
            if (((int)(NativeSupport.raw(4554, v165))) == 0) {
                v125 = Object.lookup();
                return;
                v127 = new Class[3];
                v127[0] = MethodHandles.Lookup.class;
                v127[1] = String.class;
                v127[2] = MethodType.class;
                v134 = MethodType.methodType();
                return;
                v125.findStatic();
                v142 = new Class[3];
                v142[0] = Object.class;
                v142[1] = Long.TYPE;
                v142[2] = Long.TYPE;
                v151 = MethodType.methodType();
                v153 = new Object[3];
                v153[0] = v125;
                v153[1] = "\u00ce";
                v153[2] = v151;
                v165 = InternalUtil.invokeMethodHandle();
                v165 = InternalUtil.spreadOf();
                v159 = NewGlobalRef(v165);
                v165 = sub_46EF4360ED20(env, 4554, v159);
            }
            v43 = new Object[3];
            v43[0] = self.g;
            v48 = Long.valueOf();
            v43[1] = v48;
            v49 = Long.valueOf();
            v43[2] = v49;
            InternalUtil.invokeSpread();
            return;
        }
        // label LABEL_55:
    }

    // native EA: 0x46ef4276c990  ((La/Jx;)V)
    // lift confidence: low
    public void t(Jx arg0) {
        // assembly fallback; JNI calls observed: GetStaticLongField, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, NewObjectArray, SetObjectArrayElement, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck
        return;
    }

    // native EA: 0x46ef42780250  ((La/YE;)V)
    // lift confidence: low
    public void j(YE arg0) {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v22;
            long v24;
            long v25;
            long v31;
            long v32;
            long v34;
            long v36;
            long v38;
            long v44;
            long v45;
            long v49;
            long v51;
            long v52;
            long v58;
            long v59;
            long v63;
            long v69;
            long v75;
            long v77;
            long v78;
            long v85;
            long v87;
            long v91;
            long v95;
            long v97;
            long v100;
            long v102;
            long v108;
            long v110;
            long v116;
            long v117;
            long v121;
            long v123;
            long v125;
            long v132;
            long v137;
            long v142;
            long v145;
            long v147;
            long v153;
            long v155;
            long v161;
            long v162;
            long v166;
            long v168;
            long v170;
            long v173;
            long v177;
            long v182;
            long v187;
            long v190;
            long v192;
            long v198;
            long v200;
            long v206;
            long v207;
            long v211;
            long v214;
            long v218;
            long v222;
            long v226;
            long v230;
            long v232;
            long v239;
            long v247;
            long v255;
            long v257;
            long v263;
            long v265;
            long v266;
            long v272;
            long v273;
            long v275;
            long v277;
            long v280;
            long v281;
            long v283;
            long v284;
            long v286;
            long v287;
            long v289;
            long v291;
            long v293;
            long v295;
            long v296;
            long v302;
            long v303;
            long v307;
            long v309;
            long v310;
            long v312;
            long v315;
            long v316;
            long v322;
            long v323;
            long v327;
            long v329;
            long v330;
            byte v331;
            long v333;
            long v334;
            long v341;
            long v343;
            long v349;
            long v351;
            long v352;
            long v357;
            long v361;
            long v363;
            long v369;
            long v371;
            long v372;
            long v378;
            long v379;
            long v381;
            long v383;
            long v385;
            long v391;
            long v392;
            long v396;
            long v398;
            long v399;
            long v405;
            long v406;
            long v410;
            long v413;
            long v416;
            long v420;
            long v422;
            long v428;
            long v429;
            long v434;
            long v436;
            long v439;
            long v440;
            long v443;
            long v444;
            long v446;
            long v450;
            long v451;
            long v455;
            long v457;
            long v458;
            long v460;
            long v463;
            long v465;
            long v472;
            long v477;
            long v486;
            long v488;
            long v494;
            long v498;
            long v499;
            long v502;
            long v505;
            long v509;
            long v511;
            long v517;
            long v518;
            long v523;
            long v525;
            long v528;
            long v529;
            long v532;
            long v537;
            long v538;
            long v542;
            long v544;
            long v546;
            long v553;
            long v558;
            long v567;
            long v569;
            long v576;
            long v578;
            long v585;
            long v594;
            long v601;
            long v603;
            long v604;
            long v609;
            long v611;
            long v612;
            long v616;
            long v623;
            long v625;
            long v631;
            long v632;
            long v637;
            long v639;
            long v642;
            long v643;
            long v644;
            long v647;
            long v649;
            long v656;
            long v661;
            long v670;
            long v672;
            long v678;
            long v682;
            long v683;
            long v690;
            long v692;
            long v696;
            long v700;
            long v703;
            long v706;
            long v708;
            long v714;
            long v716;
            long v717;
            long v724;
            long v726;
            long v730;
            long v734;
            long v737;
            long v740;
            long v742;
            long v748;
            long v751;
            long v753;
            long v755;
            long v757;
            long v759;
            long v766;
            long v771;
            long v776;
            long v780;
            long v782;
            long v788;
            long v790;
            long v792;
            long v799;
            long v804;
            long v809;
            long v813;
            long v815;
            long v821;
            long v824;
            long v830;
            long v834;
            long v840;
            long v843;
            long v849;
            long v852;
            long v853;
            long v856;
            long v857;
            long v863;
            long v864;
            long v868;
            long v870;
            long v871;
            long v874;
            long v875;
            long v879;
            long v880;
            long v887;
            long v889;
            long v896;
            long v898;
            long v899;
            long v904;
            long v907;
            long v909;
            long v915;
            long v917;
            long v918;
            long v925;
            long v927;
            long v934;
            long v936;
            long v942;
            long v945;
            long v947;
            long v953;
            long v955;
            long v962;
            long v964;
            long v970;
            long v971;
            long v976;
            long v978;
            long v981;
            long v983;
            long v989;
            long v990;
            long v991;
            long v995;
            long v997;
            long v1004;
            long v1009;
            long v1018;
            long v1020;
            long v1026;
            long v1028;
            long v1033;
            long v1034;
            long v1038;
            long v1040;
            long v1043;
            long v1048;
            long v1049;
            long v1053;
            long v1055;
            long v1057;
            long v1064;
            long v1069;
            long v1078;
            long v1080;
            long v1086;
            long v1088;
            long v1091;
            long v1093;
            long v1095;
            long v1099;
            long v1102;
            long v1105;
            long v1108;
            long v1109;
            long v1110;
            long v1112;
            long v1114;
            long v1124;
            long v1125;
            long v1129;

        v1125.m256i_i64[0] = xd.a;
        v7 = v1125.m256i_i64[0] ^ 0x2C9F70727F81;
        v1125.m256i_i64[2] = 0x59C40D0DB928;
        v1125.m256i_i64[0] = 0x7055AF53BEB0296;
        v1125.m256i_i64[1] = v7;
        if (((int)(NativeSupport.raw(4609, v1124))) == 0) {
            v230 = Object.lookup();
            return;
            v232 = new Class[3];
            v232[0] = MethodHandles.Lookup.class;
            v232[1] = String.class;
            v232[2] = MethodType.class;
            v239 = MethodType.methodType();
            v230.findStatic();
            v247 = new Class[2];
            v247[0] = Long.TYPE;
            v247[1] = Long.TYPE;
            v255 = MethodType.methodType();
            v257 = new Object[3];
            v257[0] = v230;
            v257[1] = "\u00c7";
            v257[2] = v255;
            v1124 = InternalUtil.invokeMethodHandle();
            v1124 = InternalUtil.spreadOf();
            v263 = NewGlobalRef(v1124);
            v1124 = sub_46EF4360ED20(a1, 4609, v263);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        v1125.m256i_i32[0] = v19.intValue();
        v1125.m256i_i64[0] = self;
        v1125.m256i_i32[2] = v1125.m256i_i32[0];
        if (v1125.m256i_i32[0] == 0) {
            v1125.m256i_i64[1] = 0x70498D13DCAF32F;
            v1125.m256i_i64[2] = v7;
            if (((int)(NativeSupport.raw(4610, v1124))) != 0) {
                // goto LABEL_243;
            }
            if (Object.class == 0) {
                // goto LABEL_267;
            }
            if (lookup == 0) {
                // goto LABEL_267;
            }
            v286 = Object.lookup();
            // goto LABEL_267;
            v333 = env;
            if (Class.class == 0) {
                // goto LABEL_460;
            }
            v334 = NativeSupport.raw(a1, 3, Class.class, 0);
            v333 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_460;
            }
            NativeSupport.raw(a1, v334, 0, MethodHandles.Lookup.class);
            v333 = env;
            if (String.class == 0) {
                // goto LABEL_460;
            }
            NativeSupport.raw(a1, v334, 1, String.class);
            v333 = env;
            if (MethodType.class == 0) {
                // goto LABEL_460;
            }
            NativeSupport.raw(a1, v334, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_267;
            }
            v341 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_267;
            }
            // goto LABEL_267;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_267;
            }
            v343 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, aBxes);
                v286.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_267;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_267;
                }
                v349 = env;
                v1129 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v333 = env;
                // label LABEL_460:
                v287 = NativeSupport.raw(a1);
                // goto LABEL_268;
                NativeSupport.raw(a1, v351, 0, v352);
                if (Long.class == 0) {
                    // goto LABEL_267;
                }
                v349 = env;
                v357 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v351[1] = v357;
                v351[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_267;
                }
                v361 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_267;
                }
                v333 = env;
                v363 = NativeSupport.raw(a1, 3, Object.class, 0, v351, v341);
                v363[0] = v286;
                v363[1] = "\u00ce";
                v363[2] = v361;
                if (InternalUtil.class == 0) {
                    // goto LABEL_267;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_267;
                }
                v1124 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_267;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_267;
                }
                v1124 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_267;
                }
                v369 = NewGlobalRef(v1124);
                v1124 = sub_46EF4360ED20(a1, 4610, v369);
                // label LABEL_243:
                v265 = env;
                if (Object.class == 0) {
                    v291 = NativeSupport.raw(a1);
                    // label LABEL_295:
                    v312 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_629;
                    }
                    if ((NativeSupport.raw(a1, v291, Pl.class)) == 0) {
                        v331 = v291 instanceof Pl;
                        // label LABEL_490:
                        if (v331 == 0) {
                            // goto LABEL_923;
                        }
                        // label LABEL_491:
                        v1125.m256i_i64[0] = v291;
                        // label LABEL_492:
                        v1125.m256i_i64[1] = 0x70CCC85CD3958E0;
                        v1125.m256i_i64[2] = v7;
                        if (((int)(NativeSupport.raw(4618, v1124))) != 0) {
                            // goto LABEL_493;
                        }
                        v544 = Object.lookup();
                        return;
                        v546 = new Class[3];
                        v546[0] = MethodHandles.Lookup.class;
                        v546[1] = String.class;
                        v546[2] = MethodType.class;
                        v553 = MethodType.methodType();
                        return;
                        v544.findStatic();
                        return;
                        v558 = new Class[3];
                        v558[0] = Object.class;
                        v558[1] = Long.TYPE;
                        v558[2] = Long.TYPE;
                        v567 = MethodType.methodType();
                        v569 = new Object[3];
                        v569[0] = v544;
                        v569[1] = "\u00c7";
                        v569[2] = v567;
                        v1124 = InternalUtil.invokeMethodHandle();
                        v1124 = InternalUtil.spreadOf();
                        v494 = NewGlobalRef(v1124);
                        // goto LABEL_532;
                    }
                    // label LABEL_297:
                    v1125.m256i_i64[0] = v291;
                    v1125.m256i_i64[1] = 0x70CCC85CD3958E0;
                    v1125.m256i_i64[2] = v7;
                    if (((int)(NativeSupport.raw(4613, v1124))) != 0) {
                        // goto LABEL_298;
                    }
                    // label LABEL_314:
                    v330 = NativeSupport.exceptionOccurred();
                    // label LABEL_488:
                    v293 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_984;
                    }
                    v331 = NativeSupport.raw(a1, v330, Pl.class);
                    // goto LABEL_490;
                    v315 = env;
                    if (Class.class == 0) {
                        // goto LABEL_487;
                    }
                    v502 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v315 = env;
                    // label LABEL_487:
                    v330 = NativeSupport.raw(a1);
                    // goto LABEL_488;
                    NativeSupport.raw(a1, v502, 2, v505);
                    if (methodType == 0) {
                        // goto LABEL_314;
                    }
                    v509 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_314;
                    }
                    // goto LABEL_314;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_314;
                    }
                    v511 = env;
                    if (self.findStatic == 0) {
                        v330 = NativeSupport.raw(a1);
                        // goto LABEL_488;
                    }
                    v1102 = NativeSupport.raw(a1, aBxes);
                    v329.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_314;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_909;
                    }
                    v517 = env;
                    v518 = NativeSupport.raw(a1, 3, Class.class, 0, v1102, v509, MethodHandles.Lookup.class);
                    v517 = env;
                    NativeSupport.raw(a1, v518, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_486;
                    }
                    v523 = env;
                    if (Long.TYPE == 0) {
                        v529 = NativeSupport.raw(a1);
                        // goto LABEL_779;
                    }
                    v525 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v518[1] = v525;
                    v518[2] = Long.TYPE;
                    // label LABEL_486:
                    // label LABEL_779:
                    if ((v529 instanceof Pl) == 0) {
                        // goto LABEL_1021;
                    }
                    v1125.m256i_i64[0] = v529;
                    // goto LABEL_492;
                    v517 = env;
                    v834 = NativeSupport.raw(a1, 3, Object.class, 0, v518);
                    v834[0] = v329;
                    v834[1] = "\u00c7";
                    v834[2] = v528;
                    v1124 = InternalUtil.invokeMethodHandle();
                    v1124 = InternalUtil.spreadOf();
                    v840 = NewGlobalRef(v1124);
                    v1124 = sub_46EF4360ED20(a1, 4613, v840);
                    // label LABEL_298:
                    v315 = env;
                    v316 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v316[0] = v1125.m256i_i64[0];
                    v322 = Long.valueOf();
                    v316[1] = v322;
                    v323 = Long.valueOf();
                    v316[2] = v323;
                    v327 = InternalUtil.invokeSpread();
                    v1125.m256i_i64[0] = v327;
                    if (v1125.m256i_i64[0] != 0) {
                        Throw();
                    } else {
                        v753 = env;
                        if (NullPointerException.class == 0) {
                            v330 = NativeSupport.raw(a1);
                            // goto LABEL_488;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_314;
                    // goto LABEL_487;
                    // goto LABEL_486;
                    v529 = NativeSupport.raw(a1);
                    // goto LABEL_779;
                }
                v266 = NativeSupport.raw(a1, 3, Object.class, 0);
                v266[0] = v1125.m256i_i64[0];
                if (Long.class == 0) {
                    // goto LABEL_272;
                }
                if (Long.class == 0) {
                    // goto LABEL_272;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_272;
                }
                v272 = Long.valueOf();
                v266[1] = v272;
                if (NativeSupport.hasException()) {
                    // goto LABEL_267;
                }
                v273 = Long.valueOf();
                v266[2] = v273;
                if (NativeSupport.hasException()) {
                    // goto LABEL_267;
                }
                // label LABEL_272:
                v291 = NativeSupport.exceptionOccurred();
                // goto LABEL_295;
                v277 = v275.method();
                v1125.m256i_i32[0] = (int)(v277.booleanValue());
                if (v1125.m256i_i32[0] == 0) {
                    return;
                }
                v1125.m256i_i64[0] = self;
                // goto LABEL_19;
                // goto LABEL_258;
                // goto LABEL_267;
                // goto LABEL_272;
                // label LABEL_267:
                v287 = NativeSupport.exceptionOccurred();
                // goto LABEL_268;
                // goto LABEL_460;
                v287 = NativeSupport.raw(a1);
            } else {
                v287 = NativeSupport.raw(a1);
            }
            // label LABEL_268:
            v289 = env;
            if (Pl.class == 0) {
                // goto LABEL_569;
            }
            if ((NativeSupport.raw(a1, v287, Pl.class)) == 0) {
                if ((v287 instanceof Pl) == 0) {
                    // goto LABEL_923;
                }
                // goto LABEL_491;
            }
            // goto LABEL_297;
        }
        if (self == 0) {
            // label LABEL_258:
            v280 = env;
            if (NullPointerException.class == 0) {
                v284 = NativeSupport.raw(a1);
                // goto LABEL_274;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_260;
            }
        }
        // label LABEL_19:
        v284 = NativeSupport.exceptionOccurred();
        // label LABEL_274:
        v293 = env;
        if (Pl.class == 0) {
            // goto LABEL_984;
        }
        if ((NativeSupport.raw(a1, v284, Pl.class)) == 0) {
            // goto LABEL_923;
        }
        // label LABEL_276:
        v1125.m256i_i64[0] = v284;
        v1125.m256i_i64[1] = 0x70CCC85CD3958E0;
        v1125.m256i_i64[2] = v7;
        if (((int)(NativeSupport.raw(4621, v1124))) != 0) {
            // goto LABEL_277;
        }
        // label LABEL_293:
        v310 = NativeSupport.exceptionOccurred();
        // label LABEL_402:
        v293 = env;
        if (Pl.class == 0) {
            // goto LABEL_984;
        }
        if ((NativeSupport.raw(a1, v310, Pl.class)) == 0) {
            // goto LABEL_923;
        }
        // label LABEL_404:
        v1125.m256i_i64[0] = v310;
        // goto LABEL_405;
        v295 = env;
        if (Class.class == 0) {
            // goto LABEL_401;
        }
        v413 = NativeSupport.raw(a1, 3, Class.class, 0);
        v295 = env;
        // label LABEL_401:
        v310 = NativeSupport.raw(a1);
        // goto LABEL_402;
        NativeSupport.raw(a1, v413, 2, v416);
        if (methodType == 0) {
            // goto LABEL_293;
        }
        v420 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_293;
        }
        // goto LABEL_293;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_293;
        }
        v422 = env;
        if (self.findStatic == 0) {
            v310 = NativeSupport.raw(a1);
            // goto LABEL_402;
        }
        v1099 = NativeSupport.raw(a1, aBxes);
        v309.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_293;
        }
        if (Pl.class == 0) {
            // goto LABEL_909;
        }
        v428 = env;
        v429 = NativeSupport.raw(a1, 3, Class.class, 0, v1099, v420, MethodHandles.Lookup.class, v1124);
        v428 = env;
        NativeSupport.raw(a1, v429, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_400;
        }
        v434 = env;
        if (Long.TYPE == 0) {
            v440 = NativeSupport.raw(a1);
            // goto LABEL_769;
        }
        v436 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v429[1] = v436;
        v429[2] = Long.TYPE;
        // label LABEL_400:
        // label LABEL_769:
        if ((v440 instanceof Pl) == 0) {
            // goto LABEL_1021;
        }
        v1125.m256i_i64[0] = v440;
        // label LABEL_405:
        v1125.m256i_i64[1] = 0x70CCC85CD3958E0;
        v1125.m256i_i64[2] = v7;
        if (((int)(NativeSupport.raw(4631, v1124))) != 0) {
            // label LABEL_406:
            v443 = env;
            if (Object.class == 0) {
                v460 = NativeSupport.raw(a1);
                // goto LABEL_428;
            }
            v444 = NativeSupport.raw(a1, 3, Object.class, 0);
            v444[0] = v1125.m256i_i64[0];
            // label LABEL_426:
            v460 = NativeSupport.exceptionOccurred();
            // label LABEL_428:
            v293 = env;
            if (Pl.class == 0) {
                // goto LABEL_984;
            }
            if ((NativeSupport.raw(a1, v460, Pl.class)) == 0) {
                // goto LABEL_923;
            }
            v1125.m256i_i64[0] = v460;
            // goto LABEL_431;
            v450 = v446.method();
            v444[1] = v450;
            v451 = Long.class.method();
            v444[2] = v451;
            v455 = InternalUtil.invokeSpread();
            v1125.m256i_i64[0] = v455;
            if (v1125.m256i_i64[0] != 0) {
                Throw();
            } else {
                v755 = env;
                if (NullPointerException.class == 0) {
                    v458 = NativeSupport.raw(a1);
                    // goto LABEL_423;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_422;
            // goto LABEL_426;
            // label LABEL_422:
            v458 = NativeSupport.exceptionOccurred();
            // label LABEL_423:
            v293 = env;
            if (Pl.class == 0) {
                // goto LABEL_984;
            }
            if ((NativeSupport.raw(a1, v458, Pl.class)) == 0) {
                // goto LABEL_923;
            }
            // goto LABEL_425;
        }
        if (Object.class == 0) {
            // goto LABEL_422;
        }
        if (lookup == 0) {
            // goto LABEL_422;
        }
        v457 = Object.lookup();
        // goto LABEL_422;
        v398 = env;
        if (Class.class == 0) {
            // goto LABEL_623;
        }
        v616 = NativeSupport.raw(a1, 3, Class.class, 0);
        v398 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_623;
        }
        NativeSupport.raw(a1, v616, 0, MethodHandles.Lookup.class);
        v398 = env;
        if (String.class == 0) {
            // goto LABEL_623;
        }
        NativeSupport.raw(a1, v616, 1, String.class);
        v398 = env;
        if (MethodType.class == 0) {
            // goto LABEL_623;
        }
        NativeSupport.raw(a1, v616, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_422;
        }
        v623 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_422;
        }
        // goto LABEL_422;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_422;
        }
        v625 = env;
        if (self.findStatic == 0) {
            v458 = NativeSupport.raw(a1);
            // goto LABEL_423;
        }
        v1105 = NativeSupport.raw(a1, aBxes);
        v457.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_422;
        }
        v631 = env;
        v632 = NativeSupport.raw(a1, 3, Class.class, 0, v1105, v623, MethodHandles.Lookup.class);
        v631 = env;
        NativeSupport.raw(a1, v632, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_588;
        }
        v637 = env;
        if (Long.TYPE == 0) {
            v643 = NativeSupport.raw(a1);
            // goto LABEL_790;
        }
        v639 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v632[1] = v639;
        v632[2] = Long.TYPE;
        // label LABEL_588:
        // label LABEL_790:
        if ((v643 instanceof Pl) == 0) {
            // goto LABEL_1021;
        }
        v1125.m256i_i64[0] = v643;
        // goto LABEL_431;
        v631 = env;
        v843 = NativeSupport.raw(a1, 3, Object.class, 0, v632);
        v843[0] = v457;
        v843[1] = "\u00c7";
        v843[2] = v642;
        v1124 = InternalUtil.invokeMethodHandle();
        v1124 = InternalUtil.spreadOf();
        v849 = NewGlobalRef(v1124);
        v1124 = sub_46EF4360ED20(a1, 4631, v849);
        // goto LABEL_406;
        // goto LABEL_588;
        v643 = NativeSupport.raw(a1);
        // goto LABEL_790;
        // label LABEL_909:
        v281 = NativeSupport.exceptionOccurred();
        // goto LABEL_630;
        v428 = env;
        v824 = NativeSupport.raw(a1, 3, Object.class, 0, v429);
        v824[0] = v309;
        v824[1] = "\u00c7";
        v824[2] = v439;
        v1124 = InternalUtil.invokeMethodHandle();
        v1124 = InternalUtil.spreadOf();
        v830 = NewGlobalRef(v1124);
        v1124 = sub_46EF4360ED20(a1, 4621, v830);
        // label LABEL_277:
        v295 = env;
        v296 = NativeSupport.raw(a1, 3, Object.class, 0);
        v296[0] = v1125.m256i_i64[0];
        v302 = Long.valueOf();
        v296[1] = v302;
        v303 = Long.valueOf();
        v296[2] = v303;
        v307 = InternalUtil.invokeSpread();
        v1125.m256i_i64[0] = v307;
        if (v1125.m256i_i64[0] != 0) {
            Throw();
        } else {
            v751 = env;
            if (NullPointerException.class == 0) {
                v310 = NativeSupport.raw(a1);
                // goto LABEL_402;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_293;
        // goto LABEL_401;
        // goto LABEL_400;
        v440 = NativeSupport.raw(a1);
        // goto LABEL_769;
        v1125.m256i_i32[0] = NativeSupport.getField(v1125.m256i_i64[0], v22);
        if (NativeSupport.hasException()) {
            // label LABEL_260:
            v281 = NativeSupport.exceptionOccurred();
            v283 = env;
            if (Pl.class == 0) {
                // goto LABEL_922;
            }
            if ((NativeSupport.raw(a1, v281, Pl.class)) == 0) {
                // goto LABEL_923;
            }
            // goto LABEL_276;
        }
        if (v1125.m256i_i32[0] != 0) {
            // goto LABEL_23;
        }
        if (v1125.m256i_i32[0] == 0) {
            return;
        }
        v1125.m256i_i64[0] = 0x70CA97C0BAFC022;
        v1125.m256i_i64[1] = v7;
        if (((int)(NativeSupport.raw(4624, v1124))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_564;
            }
            if (lookup == 0) {
                // goto LABEL_564;
            }
            v611 = Object.lookup();
            // goto LABEL_564;
            v716 = env;
            if (Class.class == 0) {
                // goto LABEL_753;
            }
            v717 = NativeSupport.raw(a1, 3, Class.class, 0);
            v716 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_753;
            }
            NativeSupport.raw(a1, v717, 0, MethodHandles.Lookup.class);
            v716 = env;
            if (String.class == 0) {
                // goto LABEL_753;
            }
            NativeSupport.raw(a1, v717, 1, String.class);
            v716 = env;
            if (MethodType.class == 0) {
                // goto LABEL_753;
            }
            NativeSupport.raw(a1, v717, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_564;
            }
            v724 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_564;
            }
            // goto LABEL_564;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_564;
            }
            v726 = env;
            if (self.findStatic == 0) {
                // goto LABEL_754;
            }
            v1109 = NativeSupport.raw(a1, aBxes);
            v1129 = v611.findStatic();
            // goto LABEL_564;
            v716 = env;
            if (Class.class == 0) {
                // goto LABEL_753;
            }
            v730 = NativeSupport.raw(a1, 2, Class.class, 0, v1109, v724, MethodHandles.Lookup.class, v1124);
            if (Long.class == 0) {
                // goto LABEL_564;
            }
            v734 = env;
            if (Long.TYPE == 0) {
                // label LABEL_793:
                v612 = NativeSupport.raw(a1);
                // label LABEL_565:
                v289 = env;
                if ((NativeSupport.raw(a1, v612, Pl.class)) == 0) {
                    if ((v612 instanceof Pl) == 0) {
                        // goto LABEL_923;
                    }
                    // goto LABEL_425;
                }
                // goto LABEL_404;
                // label LABEL_569:
                NativeSupport.raw(a1);
                // goto LABEL_923;
            }
            v737 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v730[0] = v737;
            v730[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_564;
            }
            v740 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_564;
            }
            v716 = env;
            if (Object.class == 0) {
                // label LABEL_753:
                v612 = NativeSupport.raw(a1);
                // goto LABEL_565;
            }
            v742 = NativeSupport.raw(a1, 3, Object.class, 0, v730);
            v742[0] = v611;
            v742[1] = "n";
            v742[2] = v740;
            if (InternalUtil.class == 0) {
                // goto LABEL_564;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_564;
            }
            v1124 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_564;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_564;
            }
            v1124 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_564;
            }
            v748 = NewGlobalRef(v1124);
            v1124 = sub_46EF4360ED20(a1, 4624, v748);
        }
        v371 = env;
        if (Object.class == 0) {
            // label LABEL_624:
            v678 = NativeSupport.raw(a1);
            // label LABEL_625:
            v312 = env;
            if ((NativeSupport.raw(a1, v678, Pl.class)) == 0) {
                if ((v678 instanceof Pl) == 0) {
                    // goto LABEL_923;
                }
                // label LABEL_425:
                v1125.m256i_i64[0] = v678;
                // label LABEL_431:
                v1125.m256i_i64[1] = 0x70CCC85CD3958E0;
                v1125.m256i_i64[2] = v7;
                if (((int)(NativeSupport.raw(4637, v1124))) != 0) {
                    // goto LABEL_493;
                }
                v463 = Object.lookup();
                return;
                v465 = new Class[3];
                v465[0] = MethodHandles.Lookup.class;
                v465[1] = String.class;
                v465[2] = MethodType.class;
                v472 = MethodType.methodType();
                return;
                v463.findStatic();
                return;
                v477 = new Class[3];
                v477[0] = Object.class;
                v477[1] = Long.TYPE;
                v477[2] = Long.TYPE;
                v486 = MethodType.methodType();
                v488 = new Object[3];
                v488[0] = v463;
                v488[1] = "\u00c7";
                v488[2] = v486;
                v1124 = InternalUtil.invokeMethodHandle();
                v1124 = InternalUtil.spreadOf();
                v494 = NewGlobalRef(v1124);
                // goto LABEL_532;
            }
            // goto LABEL_404;
            // label LABEL_629:
            NativeSupport.raw(a1);
            // label LABEL_630:
            // goto LABEL_923;
        }
        v372 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_622;
        }
        if (Long.class == 0) {
            // goto LABEL_622;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_622;
        }
        v378 = Long.valueOf();
        v372[0] = v378;
        if (NativeSupport.hasException()) {
            // goto LABEL_564;
        }
        v379 = Long.valueOf();
        v372[1] = v379;
        if (NativeSupport.hasException()) {
            // goto LABEL_564;
        }
        // label LABEL_622:
        v678 = NativeSupport.exceptionOccurred();
        // goto LABEL_625;
        v383 = v381.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_564;
        }
        v1125.m256i_i64[0] = v383;
        if (NativeSupport.hasException()) {
            // goto LABEL_564;
        }
        v1125.m256i_i64[1] = 0x7061B422E5C0AC7;
        v1125.m256i_i64[2] = v7;
        if (((int)(NativeSupport.raw(4627, v1124))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_564;
            }
            if (lookup == 0) {
                // goto LABEL_564;
            }
            v790 = Object.lookup();
            // goto LABEL_564;
            v716 = env;
            if (Class.class == 0) {
                // goto LABEL_753;
            }
            v792 = NativeSupport.raw(a1, 3, Class.class, 0);
            v716 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_753;
            }
            NativeSupport.raw(a1, v792, 0, MethodHandles.Lookup.class);
            v716 = env;
            if (String.class == 0) {
                // goto LABEL_753;
            }
            NativeSupport.raw(a1, v792, 1, String.class);
            v716 = env;
            if (MethodType.class == 0) {
                // goto LABEL_753;
            }
            NativeSupport.raw(a1, v792, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_564;
            }
            v799 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_564;
            }
            // goto LABEL_564;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_564;
            }
            v726 = env;
            v1112 = NativeSupport.raw(a1, aBxes);
            v790.findStatic();
            // goto LABEL_564;
            v716 = env;
            v804 = NativeSupport.raw(a1, 3, Class.class, 0, v1112, v799, MethodHandles.Lookup.class);
            v716 = env;
            NativeSupport.raw(a1, v804, 0, Object.class);
            v734 = env;
            v809 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v804[1] = v809;
            v804[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_564;
            }
            v813 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_564;
            }
            v716 = env;
            v815 = NativeSupport.raw(a1, 3, Object.class, 0, v804);
            v815[0] = v790;
            v815[1] = "\u00ce";
            v815[2] = v813;
            if (InternalUtil.class == 0) {
                // goto LABEL_564;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_564;
            }
            v1124 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_564;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_564;
            }
            v1124 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_564;
            }
            v821 = NewGlobalRef(v1124);
            v1124 = sub_46EF4360ED20(a1, 4627, v821);
            // goto LABEL_356;
            // goto LABEL_753;
            // goto LABEL_793;
            // label LABEL_564:
            v612 = NativeSupport.exceptionOccurred();
            // goto LABEL_565;
            // goto LABEL_753;
            // label LABEL_754:
            v612 = NativeSupport.raw(a1);
            // goto LABEL_565;
        }
        // label LABEL_356:
        v371 = env;
        if (Object.class == 0) {
            // goto LABEL_624;
        }
        v385 = NativeSupport.raw(a1, 3, Object.class, 0, v372);
        v385[0] = v1125.m256i_i64[0];
        if (Long.class == 0) {
            // goto LABEL_622;
        }
        if (Long.class == 0) {
            // goto LABEL_622;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_622;
        }
        v391 = Long.valueOf();
        v385[1] = v391;
        if (NativeSupport.hasException()) {
            // goto LABEL_564;
        }
        v392 = Long.valueOf();
        v385[2] = v392;
        if (NativeSupport.hasException()) {
            // goto LABEL_564;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_622;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_622;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_622;
        }
        v396 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_564;
        }
        v1125.m256i_i64[0] = v396;
        if (NativeSupport.hasException()) {
            // goto LABEL_564;
        }
        v1125.m256i_i64[1] = 0x705F8288A9500E9;
        v1125.m256i_i64[2] = v7;
        if (((int)(NativeSupport.raw(4635, v1124))) != 0) {
            // goto LABEL_368;
        }
        if (Object.class == 0) {
            // goto LABEL_817;
        }
        if (lookup == 0) {
            // goto LABEL_817;
        }
        v870 = Object.lookup();
        // goto LABEL_817;
        v917 = env;
        if (Class.class == 0) {
            // goto LABEL_911;
        }
        v918 = NativeSupport.raw(a1, 3, Class.class, 0);
        v917 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_911;
        }
        NativeSupport.raw(a1, v918, 0, MethodHandles.Lookup.class);
        v917 = env;
        if (String.class == 0) {
            // goto LABEL_911;
        }
        NativeSupport.raw(a1, v918, 1, String.class);
        v917 = env;
        if (MethodType.class == 0) {
            // goto LABEL_911;
        }
        NativeSupport.raw(a1, v918, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_817;
        }
        v925 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_817;
        }
        // goto LABEL_817;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_817;
        }
        v927 = env;
        if (self.findStatic == 0) {
            v871 = NativeSupport.raw(a1);
            // goto LABEL_818;
        }
        NativeSupport.raw(a1, aBxes);
        v1129 = v870.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_817;
        }
        if (Boolean.class == 0) {
            // goto LABEL_817;
        }
        v934 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_915;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v917 = env;
        if (Class.class == 0) {
            // goto LABEL_911;
        }
        v936 = NativeSupport.raw(a1, 3, Class.class, 0);
        v917 = env;
        if (Object.class == 0) {
            // goto LABEL_911;
        }
        NativeSupport.raw(a1, v936, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_817;
        }
        v934 = env;
        if (Long.TYPE == 0) {
            // label LABEL_915:
            v871 = NativeSupport.raw(a1);
            // goto LABEL_818;
        }
        v942 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v936[1] = v942;
        v936[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_817;
        }
        v945 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_817;
        }
        v917 = env;
        if (Object.class == 0) {
            // label LABEL_911:
            v871 = NativeSupport.raw(a1);
            // goto LABEL_818;
        }
        v947 = NativeSupport.raw(a1, 3, Object.class, 0, v936, v925);
        v947[0] = v870;
        v947[1] = "\u00ce";
        v947[2] = v945;
        if (InternalUtil.class == 0) {
            // goto LABEL_817;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_817;
        }
        v1124 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_817;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_817;
        }
        v1124 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_817;
        }
        v953 = NewGlobalRef(v1124);
        v1124 = sub_46EF4360ED20(a1, 4635, v953);
        // label LABEL_368:
        v398 = env;
        if (Object.class == 0) {
            // label LABEL_623:
            v458 = NativeSupport.raw(a1);
            // goto LABEL_423;
        }
        v399 = NativeSupport.raw(a1, 3, Object.class, 0, v385);
        v399[0] = v1125.m256i_i64[0];
        if (Long.class == 0) {
            // goto LABEL_422;
        }
        if (Long.class == 0) {
            // goto LABEL_422;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_422;
        }
        v405 = Long.valueOf();
        v399[1] = v405;
        if (NativeSupport.hasException()) {
            // goto LABEL_817;
        }
        v406 = Long.valueOf();
        v399[2] = v406;
        if (NativeSupport.hasException()) {
            // goto LABEL_817;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_422;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_422;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_422;
        }
        v410 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_817:
            v871 = NativeSupport.exceptionOccurred();
            // label LABEL_818:
            v283 = env;
            if (Pl.class == 0) {
                // goto LABEL_922;
            }
            if ((NativeSupport.raw(a1, v871, Pl.class)) == 0) {
                // goto LABEL_923;
            }
            // goto LABEL_425;
        }
        if (Boolean.class == 0) {
            // goto LABEL_422;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_422;
        }
        v1125.m256i_i32[0] = (int)(v410.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_817;
        }
        // label LABEL_23:
        if (v1125.m256i_i32[0] == 0) {
            // goto LABEL_197;
        }
        v1125.m256i_i64[0] = 0x70CA97C0BAFC022;
        v1125.m256i_i64[1] = v7;
        if (((int)(NativeSupport.raw(4639, v1124))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_464;
            }
            if (lookup == 0) {
                // goto LABEL_464;
            }
            v498 = Object.lookup();
            // goto LABEL_464;
            v682 = env;
            if (Class.class == 0) {
                // goto LABEL_723;
            }
            v683 = NativeSupport.raw(a1, 3, Class.class, 0);
            v682 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_723;
            }
            NativeSupport.raw(a1, v683, 0, MethodHandles.Lookup.class);
            v682 = env;
            if (String.class == 0) {
                // goto LABEL_723;
            }
            NativeSupport.raw(a1, v683, 1, String.class);
            v682 = env;
            if (MethodType.class == 0) {
                // goto LABEL_723;
            }
            NativeSupport.raw(a1, v683, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_464;
            }
            v690 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_464;
            }
            // goto LABEL_464;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_464;
            }
            v692 = env;
            if (self.findStatic == 0) {
                // goto LABEL_724;
            }
            v1108 = NativeSupport.raw(a1, aBxes);
            v1129 = v498.findStatic();
            // goto LABEL_464;
            v682 = env;
            if (Class.class == 0) {
                // goto LABEL_723;
            }
            v696 = NativeSupport.raw(a1, 2, Class.class, 0, v1108, v690, MethodHandles.Lookup.class);
            if (Long.class == 0) {
                // goto LABEL_464;
            }
            v700 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_781;
            }
            v703 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v696[0] = v703;
            v696[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_464;
            }
            v706 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_464;
            }
            v682 = env;
            if (Object.class == 0) {
                // goto LABEL_723;
            }
            v708 = NativeSupport.raw(a1, 3, Object.class, 0, v696);
            v708[0] = v498;
            v708[1] = "n";
            v708[2] = v706;
            if (InternalUtil.class == 0) {
                // goto LABEL_464;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_464;
            }
            v1124 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_464;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_464;
            }
            v1124 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_464;
            }
            v714 = NewGlobalRef(v1124);
            v1124 = sub_46EF4360ED20(a1, 4639, v714);
        }
        v24 = env;
        if (Object.class == 0) {
            // label LABEL_590:
            v644 = NativeSupport.raw(a1);
            // goto LABEL_591;
        }
        v25 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_589;
        }
        if (Long.class == 0) {
            // goto LABEL_589;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_589;
        }
        v31 = Long.valueOf();
        v25[0] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_464;
        }
        v32 = Long.valueOf();
        v25[1] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_464;
        }
        // label LABEL_589:
        v644 = NativeSupport.exceptionOccurred();
        // label LABEL_591:
        v293 = env;
        if (Pl.class == 0) {
            // goto LABEL_984;
        }
        if ((NativeSupport.raw(a1, v644, Pl.class)) == 0) {
            // goto LABEL_923;
        }
        // goto LABEL_593;
        v36 = v34.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_464;
        }
        v1125.m256i_i64[0] = v36;
        if (NativeSupport.hasException()) {
            // goto LABEL_464;
        }
        v1125.m256i_i64[1] = 0x7061B422E5C0AC7;
        v1125.m256i_i64[2] = v7;
        if (((int)(NativeSupport.raw(4641, v1124))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_464;
            }
            if (lookup == 0) {
                // goto LABEL_464;
            }
            v757 = Object.lookup();
            // goto LABEL_464;
            v682 = env;
            if (Class.class == 0) {
                // goto LABEL_723;
            }
            v759 = NativeSupport.raw(a1, 3, Class.class, 0);
            v682 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_723;
            }
            NativeSupport.raw(a1, v759, 0, MethodHandles.Lookup.class);
            v682 = env;
            if (String.class == 0) {
                // goto LABEL_723;
            }
            NativeSupport.raw(a1, v759, 1, String.class);
            v682 = env;
            if (MethodType.class == 0) {
                // goto LABEL_723;
            }
            NativeSupport.raw(a1, v759, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_464;
            }
            v766 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_464;
            }
            // goto LABEL_464;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_464;
            }
            v692 = env;
            v1110 = NativeSupport.raw(a1, aBxes);
            v757.findStatic();
            // goto LABEL_464;
            v682 = env;
            if (Class.class == 0) {
                // goto LABEL_723;
            }
            v771 = NativeSupport.raw(a1, 3, Class.class, 0, v1110, v766, MethodHandles.Lookup.class);
            v682 = env;
            if (Object.class == 0) {
                // goto LABEL_723;
            }
            NativeSupport.raw(a1, v771, 0, Object.class);
            v700 = env;
            v776 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v771[1] = v776;
            v771[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_464;
            }
            v780 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_464;
            }
            v682 = env;
            v782 = NativeSupport.raw(a1, 3, Object.class, 0, v771);
            v782[0] = v757;
            v782[1] = "\u00ce";
            v782[2] = v780;
            if (InternalUtil.class == 0) {
                // goto LABEL_464;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_464;
            }
            v1124 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_464;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_464;
            }
            v1124 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_464;
            }
            v788 = NewGlobalRef(v1124);
            v1124 = sub_46EF4360ED20(a1, 4641, v788);
            // goto LABEL_37;
            // label LABEL_723:
            v499 = NativeSupport.raw(a1);
            // goto LABEL_465;
            // label LABEL_781:
            v499 = NativeSupport.raw(a1);
            // goto LABEL_465;
            // label LABEL_464:
            v499 = NativeSupport.exceptionOccurred();
            // label LABEL_465:
            v283 = env;
            if (Pl.class == 0) {
                // goto LABEL_922;
            }
            if ((NativeSupport.raw(a1, v499, Pl.class)) == 0) {
                // goto LABEL_923;
            }
            // label LABEL_593:
            v1125.m256i_i64[0] = v499;
            v1125.m256i_i64[1] = 0x70CCC85CD3958E0;
            v1125.m256i_i64[2] = v7;
            if (((int)(NativeSupport.raw(4645, v1124))) != 0) {
                // label LABEL_493:
                v532 = new Object[3];
                v532[0] = v1125.m256i_i64[0];
                v537 = Long.valueOf();
                v532[1] = v537;
                v538 = Long.valueOf();
                v532[2] = v538;
                v542 = InternalUtil.invokeSpread();
                v1125.m256i_i64[0] = v542;
                if (v1125.m256i_i64[0] != 0) {
                    // goto LABEL_964;
                }
                // goto LABEL_1024;
            }
            v647 = Object.lookup();
            return;
            v649 = new Class[3];
            v649[0] = MethodHandles.Lookup.class;
            v649[1] = String.class;
            v649[2] = MethodType.class;
            v656 = MethodType.methodType();
            return;
            v647.findStatic();
            return;
            v661 = new Class[3];
            v661[0] = Object.class;
            v661[1] = Long.TYPE;
            v661[2] = Long.TYPE;
            v670 = MethodType.methodType();
            v672 = new Object[3];
            v672[0] = v647;
            v672[1] = "\u00c7";
            v672[2] = v670;
            v1124 = InternalUtil.invokeMethodHandle();
            v1124 = InternalUtil.spreadOf();
            v494 = NewGlobalRef(v1124);
            // label LABEL_532:
            v1124 = sub_46EF4360ED20(a1, 4645, v494);
            // goto LABEL_493;
            // label LABEL_724:
            v499 = NativeSupport.raw(a1);
            // goto LABEL_465;
        }
        // label LABEL_37:
        v24 = env;
        if (Object.class == 0) {
            // goto LABEL_590;
        }
        v38 = NativeSupport.raw(a1, 3, Object.class, 0, v25);
        v38[0] = v1125.m256i_i64[0];
        if (Long.class == 0) {
            // goto LABEL_589;
        }
        if (Long.class == 0) {
            // goto LABEL_589;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_589;
        }
        v44 = Long.valueOf();
        v38[1] = v44;
        if (NativeSupport.hasException()) {
            // goto LABEL_464;
        }
        v45 = Long.valueOf();
        v38[2] = v45;
        if (NativeSupport.hasException()) {
            // goto LABEL_464;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_589;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_589;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_589;
        }
        v49 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_464;
        }
        v1125.m256i_i64[0] = v49;
        if (NativeSupport.hasException()) {
            // goto LABEL_464;
        }
        v1125.m256i_i64[1] = 0x700433292CFE78C;
        v1125.m256i_i64[2] = v7;
        if (((int)(NativeSupport.raw(4647, v1124))) != 0) {
            // goto LABEL_49;
        }
        if (Object.class == 0) {
            // goto LABEL_797;
        }
        if (lookup == 0) {
            // goto LABEL_797;
        }
        v852 = Object.lookup();
        // goto LABEL_797;
        v879 = env;
        if (Class.class == 0) {
            // goto LABEL_883;
        }
        v880 = NativeSupport.raw(a1, 3, Class.class, 0);
        v879 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_883;
        }
        NativeSupport.raw(a1, v880, 0, MethodHandles.Lookup.class);
        v879 = env;
        if (String.class == 0) {
            // goto LABEL_883;
        }
        NativeSupport.raw(a1, v880, 1, String.class);
        v879 = env;
        if (MethodType.class == 0) {
            // goto LABEL_883;
        }
        NativeSupport.raw(a1, v880, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_797;
        }
        v887 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_797;
        }
        // goto LABEL_797;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_797;
        }
        v889 = env;
        if (self.findStatic == 0) {
            v853 = NativeSupport.raw(a1);
            // goto LABEL_798;
        }
        NativeSupport.raw(a1, aBxes);
        v1129 = v852.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_797;
        }
        if (Boolean.class == 0) {
            // goto LABEL_797;
        }
        v896 = env;
        if (Boolean.TYPE == 0) {
            // label LABEL_1015:
            v853 = NativeSupport.raw(a1);
            // label LABEL_798:
            v283 = env;
            if (Pl.class == 0) {
                // goto LABEL_922;
            }
            if ((NativeSupport.raw(a1, v853, Pl.class)) != 0) {
                // goto LABEL_800;
            }
            // label LABEL_923:
            Throw(v853);
            return;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v879 = env;
        // label LABEL_883:
        v853 = NativeSupport.raw(a1);
        // goto LABEL_798;
        NativeSupport.raw(a1, v898, 0, v899);
        if (Long.class == 0) {
            // label LABEL_797:
            v853 = NativeSupport.exceptionOccurred();
            // goto LABEL_798;
        }
        v896 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_1015;
        }
        v904 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v898[1] = v904;
        v898[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_797;
        }
        v907 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_797;
        }
        v879 = env;
        if (Object.class == 0) {
            // goto LABEL_883;
        }
        v909 = NativeSupport.raw(a1, 3, Object.class, 0, v898, v887);
        v909[0] = v852;
        v909[1] = "\u00ce";
        v909[2] = v907;
        if (InternalUtil.class == 0) {
            // goto LABEL_797;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_797;
        }
        v1124 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_797;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_797;
        }
        v1124 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_797;
        }
        v915 = NewGlobalRef(v1124);
        v1124 = sub_46EF4360ED20(a1, 4647, v915);
        // label LABEL_49:
        v51 = env;
        if (Object.class == 0) {
            v281 = NativeSupport.raw(a1);
            v293 = env;
            if (Pl.class == 0) {
                // goto LABEL_984;
            }
            if ((NativeSupport.raw(a1, v281, Pl.class)) == 0) {
                // goto LABEL_923;
            }
            // label LABEL_800:
            v1125.m256i_i64[0] = v281;
            v1125.m256i_i64[1] = 0x70CCC85CD3958E0;
            v1125.m256i_i64[2] = v7;
            if (((int)(NativeSupport.raw(4650, v1124))) != 0) {
                // goto LABEL_801;
            }
            if (Object.class == 0) {
                // goto LABEL_967;
            }
            if (lookup == 0) {
                // goto LABEL_967;
            }
            v874 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_824;
            }
            // goto LABEL_967;
            v856 = env;
            if (Class.class == 0) {
                // goto LABEL_910;
            }
            v955 = NativeSupport.raw(a1, 3, Class.class, 0);
            v856 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_910;
            }
            NativeSupport.raw(a1, v955, 0, MethodHandles.Lookup.class);
            v856 = env;
            if (String.class == 0) {
                // goto LABEL_910;
            }
            NativeSupport.raw(a1, v955, 1, String.class);
            v856 = env;
            if (MethodType.class == 0) {
                // goto LABEL_910;
            }
            NativeSupport.raw(a1, v955, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_967;
            }
            v962 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_824;
            }
            // goto LABEL_967;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_967;
            }
            v964 = env;
            if (self.findStatic == 0) {
                v990 = NativeSupport.raw(a1);
                // goto LABEL_968;
            }
            v1114 = NativeSupport.raw(a1, aBxes);
            v874.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_824;
            }
            v970 = env;
            v971 = NativeSupport.raw(a1, 3, Class.class, 0, v1114, v962, MethodHandles.Lookup.class);
            v970 = env;
            NativeSupport.raw(a1, v971, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_908;
            }
            v976 = env;
            if (Long.TYPE == 0) {
                v989 = NativeSupport.raw(a1);
                // label LABEL_1019:
                if ((v989 instanceof Pl) != 0) {
                    v1125.m256i_i64[0] = v989;
                    // goto LABEL_971;
                }
                // label LABEL_1021:
                Throw(v989);
                return;
            }
            v978 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v971[1] = v978;
            v971[2] = Long.TYPE;
            // label LABEL_908:
            // goto LABEL_1019;
            v970 = env;
            v983 = NativeSupport.raw(a1, 3, Object.class, 0, v971);
            v983[0] = v874;
            v983[1] = "\u00c7";
            v983[2] = v981;
            v1124 = InternalUtil.invokeMethodHandle();
            v1124 = InternalUtil.spreadOf();
            v1088 = NewGlobalRef(v1124);
            v1124 = sub_46EF4360ED20(a1, 4650, v1088);
            // label LABEL_801:
            v856 = env;
            v857 = NativeSupport.raw(a1, 3, Object.class, 0);
            v857[0] = v1125.m256i_i64[0];
            if (Long.class == 0) {
                // goto LABEL_967;
            }
            if (Long.class == 0) {
                // goto LABEL_967;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_967;
            }
            v863 = Long.valueOf();
            v857[1] = v863;
            if (NativeSupport.hasException()) {
                // goto LABEL_967;
            }
            v864 = Long.valueOf();
            v857[2] = v864;
            if (NativeSupport.hasException()) {
                // goto LABEL_967;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_967;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_967;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_967;
            }
            v868 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_967;
            }
            v1125.m256i_i64[0] = v868;
            if (NativeSupport.hasException()) {
                // goto LABEL_967;
            }
            if (v1125.m256i_i64[0] != 0) {
                Throw();
                // label LABEL_967:
                v990 = NativeSupport.exceptionOccurred();
                // goto LABEL_968;
            }
            v1040 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_967;
            v990 = NativeSupport.raw(a1);
            // label LABEL_968:
            v293 = env;
            if ((NativeSupport.raw(a1, v990, Pl.class)) == 0) {
                // goto LABEL_923;
            }
            // label LABEL_970:
            v1125.m256i_i64[0] = v990;
            // label LABEL_971:
            v1125.m256i_i64[1] = 0x70CCC85CD3958E0;
            v1125.m256i_i64[2] = v7;
            if (((int)(NativeSupport.raw(4656, v1124))) == 0) {
                v1055 = Object.lookup();
                return;
                v1057 = new Class[3];
                v1057[0] = MethodHandles.Lookup.class;
                v1057[1] = String.class;
                v1057[2] = MethodType.class;
                v1064 = MethodType.methodType();
                return;
                v1055.findStatic();
                return;
                v1069 = new Class[3];
                v1069[0] = Object.class;
                v1069[1] = Long.TYPE;
                v1069[2] = Long.TYPE;
                v1078 = MethodType.methodType();
                v1080 = new Object[3];
                v1080[0] = v1055;
                v1080[1] = "\u00c7";
                v1080[2] = v1078;
                v1124 = InternalUtil.invokeMethodHandle();
                v1124 = InternalUtil.spreadOf();
                v1086 = NewGlobalRef(v1124);
                v1124 = sub_46EF4360ED20(a1, 4656, v1086);
            }
            v1043 = new Object[3];
            v1043[0] = v1125.m256i_i64[0];
            v1048 = Long.valueOf();
            v1043[1] = v1048;
            v1049 = Long.valueOf();
            v1043[2] = v1049;
            v1053 = InternalUtil.invokeSpread();
            v1125.m256i_i64[0] = v1053;
            if (v1125.m256i_i64[0] != 0) {
                // goto LABEL_964;
            }
            // goto LABEL_1024;
            // label LABEL_984:
            NativeSupport.raw(a1);
            // goto LABEL_923;
            // label LABEL_910:
            v990 = NativeSupport.raw(a1);
            // goto LABEL_968;
            // goto LABEL_908;
            v989 = NativeSupport.raw(a1);
            // goto LABEL_1019;
            // goto LABEL_909;
        }
        v52 = NativeSupport.raw(a1, 3, Object.class, 0, v38);
        v52[0] = v1125.m256i_i64[0];
        if (Long.class == 0) {
            // goto LABEL_797;
        }
        if (Long.class == 0) {
            // goto LABEL_797;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_797;
        }
        v58 = Long.valueOf();
        v52[1] = v58;
        if (NativeSupport.hasException()) {
            // goto LABEL_797;
        }
        v59 = Long.valueOf();
        v52[2] = v59;
        if (NativeSupport.hasException()) {
            // goto LABEL_797;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_797;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_797;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_797;
        }
        v63 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_797;
        }
        if (Boolean.class == 0) {
            // goto LABEL_797;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_797;
        }
        v1125.m256i_i32[0] = (int)(v63.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_797;
        }
        if (v1125.m256i_i32[0] != 0) {
            // goto LABEL_75;
        }
        if (v1125.m256i_i32[0] == 0) {
            // goto LABEL_197;
        }
        v1125.m256i_i64[0] = v1125.m256i_i64[0] ^ 0x755B7D7FC6A9;
        v1125.m256i_i32[2] = 1;
        if (Object.class == 0) {
            // goto LABEL_824;
        }
        v1125.m256i_i64[1] = new Object[v1125.m256i_u32[2]];
        if (v1125.m256i_i64[1] == 0) {
            // goto LABEL_824;
        }
        *(v1125.m256i_u64[1]) = *v1125.m256i_i8;
        v1125.m256i_i64[0] = v1125.m256i_i64[2];
        *(v1125.m256i_u64[2]) = *(v1125.m256i_u64[1]);
        v1125.m256i_i64[1] = v1125.m256i_i64[3];
        if (Long.class == 0) {
            // goto LABEL_824;
        }
        if (Long.class == 0) {
            // goto LABEL_824;
        }
        v69 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_916;
        }
        v1125.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v1125.m256i_u64[2]);
        if (NativeSupport.hasException()) {
            // goto LABEL_824;
        }
        v1125.m256i_i32[6] = 0;
        v1125.m256i_i64[2] = v1125.m256i_i64[3];
        v1125.m256i_i64[3] = v1125.m256i_i64[2];
        v1125.m256i_i64[1][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_824;
        }
        if (xd.class == 0) {
            // goto LABEL_824;
        }
        if (xd.class == 0) {
            // goto LABEL_824;
        }
        v69 = env;
        if (xd.o == 0) {
            // label LABEL_916:
            v875 = NativeSupport.raw(a1);
            // label LABEL_825:
            v283 = env;
            if ((NativeSupport.raw(a1, v875, Pl.class)) == 0) {
                // goto LABEL_923;
            }
            // goto LABEL_970;
            // label LABEL_922:
            NativeSupport.raw(a1);
            // goto LABEL_923;
        }
        v1125.m256i_i32[0] = NativeSupport.raw(a1, xd.class, xd.o, v1125);
        if (NativeSupport.hasException()) {
            // label LABEL_824:
            v875 = NativeSupport.exceptionOccurred();
            // goto LABEL_825;
        }
        // label LABEL_75:
        if (v1125.m256i_i32[0] != 0) {
            v1125.m256i_i64[0] = 0x7013641C7112957;
            v1125.m256i_i64[1] = v7;
            if (((int)(NativeSupport.raw(4660, v1124))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_919;
                }
                if (lookup == 0) {
                    // goto LABEL_919;
                }
                v75 = Object.lookup();
                // goto LABEL_919;
                v77 = env;
                if (Class.class == 0) {
                    // goto LABEL_912;
                }
                v78 = NativeSupport.raw(a1, 3, Class.class, 0);
                v77 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_912;
                }
                NativeSupport.raw(a1, v78, 0, MethodHandles.Lookup.class);
                v77 = env;
                if (String.class == 0) {
                    // goto LABEL_912;
                }
                NativeSupport.raw(a1, v78, 1, String.class);
                v77 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_912;
                }
                NativeSupport.raw(a1, v78, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_919;
                }
                v85 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_919;
                }
                // goto LABEL_919;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_919;
                }
                v87 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_914;
                }
                v1091 = NativeSupport.raw(a1, aBxes);
                v1129 = v75.findStatic();
                // goto LABEL_919;
                v77 = env;
                if (Class.class == 0) {
                    // goto LABEL_912;
                }
                v91 = NativeSupport.raw(a1, 2, Class.class, 0, v1091, v85, MethodHandles.Lookup.class);
                if (Long.class == 0) {
                    // goto LABEL_919;
                }
                v95 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_920;
                }
                v97 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v91[0] = v97;
                v91[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_919;
                }
                v100 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_919;
                }
                v77 = env;
                if (Object.class == 0) {
                    // goto LABEL_912;
                }
                v102 = NativeSupport.raw(a1, 3, Object.class, 0, v91);
                v102[0] = v75;
                v102[1] = "\u00c7";
                v102[2] = v100;
                if (InternalUtil.class == 0) {
                    // goto LABEL_919;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_919;
                }
                v1124 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_919;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_919;
                }
                v1124 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_919;
                }
                v108 = NewGlobalRef(v1124);
                v1124 = sub_46EF4360ED20(a1, 4660, v108);
            }
            v77 = env;
            if (Object.class == 0) {
                // goto LABEL_912;
            }
            v110 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_919;
            }
            if (Long.class == 0) {
                // goto LABEL_919;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_919;
            }
            v116 = Long.valueOf();
            v110[0] = v116;
            if (NativeSupport.hasException()) {
                // goto LABEL_919;
            }
            v117 = Long.valueOf();
            v110[1] = v117;
            if (NativeSupport.hasException()) {
                // goto LABEL_919;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_919;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_919;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_919;
            }
            v121 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_919;
            }
            v1125.m256i_i64[0] = v121;
            if (NativeSupport.hasException()) {
                // goto LABEL_919;
            }
            v1125.m256i_i64[1] = self;
            v1125.m256i_i64[2] = 0x7001C066FFCEE84;
            v1125.m256i_i64[3] = v7;
            if (((int)(NativeSupport.raw(4662, v1124))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_919;
                }
                if (lookup == 0) {
                    // goto LABEL_919;
                }
                v123 = Object.lookup();
                // goto LABEL_919;
                v77 = env;
                if (Class.class == 0) {
                    // goto LABEL_912;
                }
                v125 = NativeSupport.raw(a1, 3, Class.class, 0);
                v77 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_912;
                }
                NativeSupport.raw(a1, v125, 0, MethodHandles.Lookup.class);
                v77 = env;
                if (String.class == 0) {
                    // goto LABEL_912;
                }
                NativeSupport.raw(a1, v125, 1, String.class);
                v77 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_912;
                }
                NativeSupport.raw(a1, v125, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_919;
                }
                v132 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_919;
                }
                // goto LABEL_919;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_919;
                }
                v87 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_914;
                }
                v1093 = NativeSupport.raw(a1, aBxes);
                v1129 = v123.findStatic();
                // goto LABEL_919;
                v77 = env;
                if (Class.class == 0) {
                    // goto LABEL_912;
                }
                v137 = NativeSupport.raw(a1, 2, Class.class, 0, v1093, v132, MethodHandles.Lookup.class);
                if (Long.class == 0) {
                    // goto LABEL_919;
                }
                v95 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_920;
                }
                v142 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v137[0] = v142;
                v137[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_919;
                }
                v145 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_919;
                }
                v77 = env;
                if (Object.class == 0) {
                    // goto LABEL_912;
                }
                v147 = NativeSupport.raw(a1, 3, Object.class, 0, v137);
                v147[0] = v123;
                v147[1] = "n";
                v147[2] = v145;
                if (InternalUtil.class == 0) {
                    // goto LABEL_919;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_919;
                }
                v1124 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_919;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_919;
                }
                v1124 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_919;
                }
                v153 = NewGlobalRef(v1124);
                v1124 = sub_46EF4360ED20(a1, 4662, v153);
            }
            v77 = env;
            if (Object.class == 0) {
                // goto LABEL_912;
            }
            v155 = NativeSupport.raw(a1, 2, Object.class, 0, v110);
            if (Long.class == 0) {
                // goto LABEL_919;
            }
            if (Long.class == 0) {
                // goto LABEL_919;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_919;
            }
            v161 = Long.valueOf();
            v155[0] = v161;
            if (NativeSupport.hasException()) {
                // goto LABEL_919;
            }
            v162 = Long.valueOf();
            v155[1] = v162;
            if (NativeSupport.hasException()) {
                // goto LABEL_919;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_919;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_919;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_919;
            }
            v166 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_919;
            }
            v1125.m256i_i64[2] = v166;
            if (NativeSupport.hasException()) {
                // goto LABEL_919;
            }
            v1125.m256i_i32[6] = 1;
            if (((int)(NativeSupport.raw(4665, v1124))) != 0) {
                // goto LABEL_182;
            }
            if (Object.class == 0) {
                // goto LABEL_919;
            }
            if (lookup == 0) {
                // goto LABEL_919;
            }
            v168 = Object.lookup();
            // goto LABEL_919;
            v77 = env;
            if (Class.class == 0) {
                // goto LABEL_912;
            }
            v170 = NativeSupport.raw(a1, 3, Class.class, 0);
            v77 = env;
            // label LABEL_912:
            v991 = NativeSupport.raw(a1);
            // label LABEL_921:
            v283 = env;
            if (Pl.class == 0) {
                // goto LABEL_922;
            }
            if ((NativeSupport.raw(a1, v991, Pl.class)) == 0) {
                // goto LABEL_923;
            }
            v1125.m256i_i64[0] = v991;
            v1125.m256i_i64[1] = 0x70CCC85CD3958E0;
            v1125.m256i_i64[2] = v7;
            if (((int)(NativeSupport.raw(4669, v1124))) == 0) {
                v995 = Object.lookup();
                return;
                v997 = new Class[3];
                v997[0] = MethodHandles.Lookup.class;
                v997[1] = String.class;
                v997[2] = MethodType.class;
                v1004 = MethodType.methodType();
                return;
                v995.findStatic();
                return;
                v1009 = new Class[3];
                v1009[0] = Object.class;
                v1009[1] = Long.TYPE;
                v1009[2] = Long.TYPE;
                v1018 = MethodType.methodType();
                v1020 = new Object[3];
                v1020[0] = v995;
                v1020[1] = "\u00c7";
                v1020[2] = v1018;
                v1124 = InternalUtil.invokeMethodHandle();
                v1124 = InternalUtil.spreadOf();
                v1026 = NewGlobalRef(v1124);
                v1124 = sub_46EF4360ED20(a1, 4669, v1026);
            }
            v1028 = new Object[3];
            v1028[0] = v1125.m256i_i64[0];
            v1033 = Long.valueOf();
            v1028[1] = v1033;
            v1034 = Long.valueOf();
            v1028[2] = v1034;
            v1038 = InternalUtil.invokeSpread();
            v1125.m256i_i64[0] = v1038;
            if (v1125.m256i_i64[0] != 0) {
                // label LABEL_964:
                Throw();
                return;
            }
            // label LABEL_1024:
            return;
            NativeSupport.raw(a1, v170, 2, v173);
            if (methodType == 0) {
                // goto LABEL_919;
            }
            v177 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_919;
            }
            // goto LABEL_919;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_919;
            }
            v87 = env;
            v1095 = NativeSupport.raw(a1, aBxes);
            v1129 = v168.findStatic();
            // goto LABEL_919;
            v77 = env;
            if (Class.class == 0) {
                // goto LABEL_912;
            }
            v182 = NativeSupport.raw(a1, 2, Class.class, 0, v1095, v177, MethodHandles.Lookup.class);
            v95 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_920;
            }
            v187 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v182[0] = v187;
            v182[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_919;
            }
            v190 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_919;
            }
            v77 = env;
            v192 = NativeSupport.raw(a1, 3, Object.class, 0, v182);
            v192[0] = v168;
            v192[1] = "n";
            v192[2] = v190;
            if (InternalUtil.class == 0) {
                // goto LABEL_919;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_919;
            }
            v1124 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_919;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_919;
            }
            v1124 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_919;
            }
            v198 = NewGlobalRef(v1124);
            v1124 = sub_46EF4360ED20(a1, 4665, v198);
            // label LABEL_182:
            v77 = env;
            v200 = NativeSupport.raw(a1, 2, Object.class, 0, v155);
            if (Long.class == 0) {
                // goto LABEL_919;
            }
            if (Long.class == 0) {
                // goto LABEL_919;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_919;
            }
            v206 = Long.valueOf();
            v200[0] = v206;
            if (NativeSupport.hasException()) {
                // goto LABEL_919;
            }
            v207 = Long.valueOf();
            v200[1] = v207;
            if (NativeSupport.hasException()) {
                // goto LABEL_919;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_919;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_919;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_919;
            }
            v211 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_919;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_919;
            }
            if (ex.class == 0) {
                // goto LABEL_919;
            }
            if (self.Z == 0) {
                // goto LABEL_919;
            }
            if (v1125.m256i_i64[0] != 0) {
                v1125.m256i_i64[0].Z(v1125.m256i_u64[1]);
                // goto LABEL_197;
                // goto LABEL_919;
            }
            v95 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_919;
            // label LABEL_920:
            v991 = NativeSupport.raw(a1);
            // goto LABEL_921;
            // goto LABEL_912;
            // goto LABEL_912;
            // label LABEL_919:
            v991 = NativeSupport.exceptionOccurred();
            // goto LABEL_921;
            // label LABEL_914:
            v991 = NativeSupport.raw(a1);
            // goto LABEL_921;
        }
        // label LABEL_197:
        v1125.m256i_i64[0] = self;
        v1125.m256i_i32[2] = 3483;
        v1125.m256i_i64[3] = v7;
        v1125.m256i_i64[2] = v1125.m256i_i64[0] ^ 0x5F6F08C7B96A4EF9;
        if (((int)(NativeSupport.raw(4671, v1124))) == 0) {
            v576 = Object.lookup();
            return;
            v578 = new Class[3];
            v578[0] = MethodHandles.Lookup.class;
            v578[1] = String.class;
            v578[2] = MethodType.class;
            v585 = MethodType.methodType();
            return;
            v576.findStatic();
            v594 = new Class[2];
            v594[0] = Integer.TYPE;
            v594[1] = Long.TYPE;
            v601 = MethodType.methodType();
            v603 = new Object[3];
            v603[0] = v576;
            v604 = &aBxes[3];
            v603[1] = v604;
            v603[2] = v601;
            v1124 = InternalUtil.invokeMethodHandle();
            v1124 = InternalUtil.spreadOf();
            v609 = NewGlobalRef(v1124);
            v1124 = sub_46EF4360ED20(a1, 4671, v609);
        }
        v214 = new Object[2];
        v218 = Integer.valueOf();
        v214[0] = v218;
        v222 = Long.valueOf();
        v214[1] = v222;
        v226 = InternalUtil.invokeSpread();
        v1125.m256i_i32[2] = v226.intValue();
        v1125.m256i_i64[0].q = v1125.m256i_u8[8];
    }

    // native EA: 0x46ef4278c980  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean i(Object[] arg0) {
            byte v7;
            long v10;
            long v16;
            long v21;
            long v22;
            long v23;
            long v27;
            int v29;
            long v31;
            long v36;
            long v37;
            long v41;
            long v44;
            long v49;
            long v50;
            long v54;
            long v57;
            long v62;
            long v63;
            long v68;
            long v69;
            long v75;
            long v76;
            long v81;
            long v84;
            long v86;
            long v87;
            long v93;
            long v95;
            long v99;
            long v104;
            long v106;
            long v109;
            long v111;
            long v117;
            long v120;
            long v122;
            long v126;
            long v127;
            long v132;
            long v137;
            long v139;
            long v146;
            long v154;
            long v160;
            long v163;
            long v165;
            long v171;
            long v173;
            long v175;
            long v181;
            long v186;
            long v192;
            long v195;
            long v197;
            long v201;
            long v204;
            long v207;
            long v212;
            long v215;
            long v218;
            long v226;
            long v228;
            long v232;
            long v235;
            long v238;
            long v243;
            long v246;
            long v249;
            long v257;
            long v259;
            long v263;
            long v266;
            long v272;
            long v279;
            long v284;
            long v287;
            long v289;
            long v295;
            long v296;
            long v299;
            long v301;
            long v303;
            long v309;
            long v317;
            long v323;
            long v326;
            long v328;
            long v334;
            long v337;
            long v343;
            long v344;
            long v348;
            int v350;
            long v352;
            long v354;
            long v356;
            long v357;
            long v360;
            long v364;
            long v366;
            long v372;
            long v373;
            long v378;
            long v380;
            long v383;
            long v385;
            long v391;
            long v393;
            long v395;
            long v396;
            long v402;
            long v404;
            long v408;
            long v413;
            long v415;
            long v418;
            long v420;
            long v426;
            long v429;
            long v435;
            long v436;
            long v440;
            long v442;
            long v443;
            long v444;
            long v445;
            byte v447;
            long v448;
            long v450;
            long v455;
            long v456;
            long v460;
            long v462;
            long v466;
            long v468;
            long v475;
            long v479;
            long v488;
            long v490;
            long v496;
            long v498;
            long v503;
            long v504;
            long v508;
            long v510;
            long v514;
            long v516;
            long v523;
            long v527;
            long v536;
            long v538;
            long v544;
            long v546;
            long v551;
            long v552;
            long v556;
            long v563;
            long v571;
            long v574;
            long v576;
            long v582;
            long v583;
            long v584;
            long v585;

        if (arg0 == 0) {
            // goto LABEL_493;
        }
        if (arg0.length <= 0) {
            // goto LABEL_494;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // goto LABEL_494;
        }
        if (arg0[0] == 0) {
            // label LABEL_493:
            // label LABEL_494:
            // goto LABEL_495;
        }
        v10 = arg0[0].longValue();
        if (((int)(NativeSupport.raw(4612, v582))) == 0) {
            v137 = Object.lookup();
            return false;
            v139 = new Class[3];
            v139[0] = MethodHandles.Lookup.class;
            v139[1] = String.class;
            v139[2] = MethodType.class;
            v146 = MethodType.methodType();
            v137.findStatic();
            v154 = new Class[2];
            v160 = GetStaticObjectField(Long.class);
            v154[0] = v160;
            v154[1] = Long.TYPE;
            v163 = MethodType.methodType();
            v165 = new Object[3];
            v165[0] = v137;
            v165[1] = "\u00c7";
            v165[2] = v163;
            v582 = InternalUtil.invokeMethodHandle();
            v582 = InternalUtil.spreadOf();
            v171 = NewGlobalRef(v582);
            v582 = sub_46EF4360ED20(a1, 4612, v171);
        }
        v16 = new Object[2];
        v21 = Long.valueOf();
        v16[0] = v21;
        v22 = v10 ^ xd.a;
        v23 = Long.valueOf();
        v16[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v29 = v27.intValue();
        if (((int)(NativeSupport.raw(4614, v582))) == 0) {
            v173 = Object.lookup();
            return false;
            v175 = new Class[3];
            v175[0] = MethodHandles.Lookup.class;
            v175[1] = String.class;
            v175[2] = MethodType.class;
            v181 = MethodType.methodType();
            return false;
            v583 = v173.findStatic();
            return false;
            v186 = new Class[2];
            v192 = GetStaticObjectField(Long.class);
            v186[0] = v192;
            v186[1] = Long.TYPE;
            v195 = MethodType.methodType();
            v197 = new Object[3];
            v197[0] = v173;
            v197[1] = "n";
            v197[2] = v195;
            v582 = InternalUtil.invokeMethodHandle();
            v582 = InternalUtil.spreadOf();
            v201 = NewGlobalRef(v582);
            v582 = sub_46EF4360ED20(a1, 4614, v201);
        }
        v31 = new Object[2];
        v36 = Long.valueOf();
        v31[0] = v36;
        v37 = Long.valueOf();
        v31[1] = v37;
        v41 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(4615, v582))) == 0) {
            v585 = Object.lookup();
            return false;
            v204 = new Class[3];
            v207 = env;
            NativeSupport.raw(a1, v204, 0, MethodHandles.Lookup.class);
            v204[1] = String.class;
            v204[2] = MethodType.class;
            v212 = MethodType.methodType();
            return false;
            v584 = v585.findStatic();
            return false;
            v215 = new Class[3];
            v218 = env;
            NativeSupport.raw(a1, v215, 0, Object.class);
            v215[1] = Long.TYPE;
            v215[2] = Long.TYPE;
            v226 = MethodType.methodType();
            v228 = new Object[3];
            v228[0] = v585;
            v228[1] = "\u00ce";
            v228[2] = v226;
            v582 = InternalUtil.invokeMethodHandle();
            v582 = InternalUtil.spreadOf();
            v232 = NewGlobalRef(v582);
            v582 = sub_46EF4360ED20(a1, 4615, v232);
        }
        v44 = new Object[3];
        v44[0] = v41;
        v49 = Long.valueOf();
        v44[1] = v49;
        v50 = Long.valueOf();
        v44[2] = v50;
        v54 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(4617, v582))) == 0) {
            v585 = Object.lookup();
            v235 = new Class[3];
            v238 = env;
            NativeSupport.raw(a1, v235, 0, MethodHandles.Lookup.class);
            v235[1] = String.class;
            v235[2] = MethodType.class;
            v243 = MethodType.methodType();
            v584 = v585.findStatic();
            v246 = new Class[3];
            v249 = env;
            NativeSupport.raw(a1, v246, 0, Object.class);
            v246[1] = Long.TYPE;
            v246[2] = Long.TYPE;
            v257 = MethodType.methodType();
            v259 = new Object[3];
            v259[0] = v585;
            v259[1] = "\u00ce";
            v259[2] = v257;
            v582 = InternalUtil.invokeMethodHandle();
            v582 = InternalUtil.spreadOf();
            v263 = NewGlobalRef(v582);
            v582 = sub_46EF4360ED20(a1, 4617, v263);
        }
        v57 = new Object[3];
        v57[0] = v54;
        v62 = Long.valueOf();
        v57[1] = v62;
        v63 = Long.valueOf();
        v57[2] = v63;
        v585 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(4619, v582))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_291;
            }
            if (lookup == 0) {
                // goto LABEL_291;
            }
            v583 = Object.lookup();
            // goto LABEL_291;
            v86 = env;
            if (Class.class == 0) {
                // goto LABEL_294;
            }
            v266 = NativeSupport.raw(a1, 3, Class.class, 0);
            v86 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_294;
            }
            NativeSupport.raw(a1, v266, 0, MethodHandles.Lookup.class);
            v86 = env;
            if (String.class == 0) {
                // goto LABEL_294;
            }
            NativeSupport.raw(a1, v266, 1, String.class);
            v86 = env;
            if (MethodType.class == 0) {
                // goto LABEL_294;
            }
            NativeSupport.raw(a1, v266, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_291;
            }
            v272 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_291;
            }
            if (xd.class == 0) {
                // goto LABEL_291;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_291;
            }
            v95 = env;
            if (self.findStatic == 0) {
                // goto LABEL_292;
            }
            v571 = NativeSupport.raw(a1, aBxes);
            v583 = v583.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_291;
            }
            if (mx.class == 0) {
                // goto LABEL_291;
            }
            v86 = env;
            if (Class.class == 0) {
                // goto LABEL_294;
            }
            v279 = NativeSupport.raw(a1, 2, Class.class, 0, v571, v272);
            if (Long.class == 0) {
                // goto LABEL_291;
            }
            v104 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_293;
            }
            v284 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v279[0] = v284;
            v279[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_291;
            }
            v287 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_291;
            }
            v86 = env;
            if (Object.class == 0) {
                // goto LABEL_294;
            }
            v289 = NativeSupport.raw(a1, 3, Object.class, 0, v279);
            v289[0] = v583;
            v289[1] = "n";
            v289[2] = v287;
            if (InternalUtil.class == 0) {
                // goto LABEL_291;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_291;
            }
            v582 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_291;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_291;
            }
            v582 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_291;
            }
            v295 = NewGlobalRef(v582);
            v582 = sub_46EF4360ED20(a1, 4619, v295);
        }
        v68 = env;
        if (Object.class == 0) {
            // label LABEL_242:
            v296 = NativeSupport.raw(a1);
            // label LABEL_244:
            v299 = env;
            if (Pl.class == 0) {
                // goto LABEL_497;
            }
            if ((NativeSupport.raw(a1, v296, Pl.class)) == 0) {
                // goto LABEL_498;
            }
            // label LABEL_297:
            if (((int)(NativeSupport.raw(4629, v582))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_446;
                }
                if (lookup == 0) {
                    // goto LABEL_446;
                }
                v354 = Object.lookup();
                // goto LABEL_446;
                v356 = env;
                if (Class.class == 0) {
                    // goto LABEL_394;
                }
                v357 = NativeSupport.raw(a1, 3, Class.class, 0);
                v356 = env;
                // label LABEL_394:
                v444 = NativeSupport.raw(a1);
                // goto LABEL_450;
                NativeSupport.raw(a1, v357, 2, v360);
                if (methodType == 0) {
                    // goto LABEL_446;
                }
                v364 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_446;
                }
                // goto LABEL_446;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_446;
                }
                v366 = env;
                if (self.findStatic == 0) {
                    v444 = NativeSupport.raw(a1);
                    // goto LABEL_450;
                }
                v574 = NativeSupport.raw(a1, aBxes);
                v583 = v354.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_446;
                }
                if (Pl.class == 0) {
                    v445 = NativeSupport.exceptionOccurred();
                    // label LABEL_492:
                    v556 = env;
                    // label LABEL_499:
                    NativeSupport.raw(a1, v445);
                    return false;
                }
                v372 = env;
                if (Class.class == 0) {
                    // goto LABEL_373;
                }
                v373 = NativeSupport.raw(a1, 3, Class.class, 0, v574, v364);
                v372 = env;
                if (Object.class == 0) {
                    // goto LABEL_373;
                }
                NativeSupport.raw(a1, v373, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_325;
                }
                v378 = env;
                if (Long.TYPE == 0) {
                    v391 = NativeSupport.raw(a1);
                    // goto LABEL_374;
                }
                v380 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v373[1] = v380;
                v373[2] = Long.TYPE;
                // label LABEL_325:
                // label LABEL_374:
                v447 = v391 instanceof Pl;
                // goto LABEL_452;
                v372 = env;
                if (Object.class == 0) {
                    // label LABEL_373:
                    v391 = NativeSupport.raw(a1);
                    // goto LABEL_374;
                }
                v385 = NativeSupport.raw(a1, 3, Object.class, 0, v373);
                v385[0] = v354;
                v385[1] = "\u00c7";
                v385[2] = v383;
                if (InternalUtil.class == 0) {
                    // goto LABEL_325;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_325;
                }
                v582 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_325;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_325;
                }
                v582 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_325;
                }
                v448 = NewGlobalRef(v582);
                v582 = sub_46EF4360ED20(a1, 4629, v448);
            }
            v356 = env;
            v450 = NativeSupport.raw(a1, 3, Object.class, 0);
            v450[0] = v296;
            v455 = Long.valueOf();
            v450[1] = v455;
            v456 = Long.valueOf();
            v450[2] = v456;
            v460 = InternalUtil.invokeSpread();
            v462 = env;
            if (NativeSupport.hasException()) {
                v444 = NativeSupport.raw(a1);
                // goto LABEL_450;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v460 != 0) {
                    Throw(v460);
                } else {
                    v510 = env;
                    if (NullPointerException.class == 0) {
                        v444 = NativeSupport.raw(a1);
                        // label LABEL_450:
                        v299 = env;
                        v447 = NativeSupport.raw(a1, v444, Pl.class);
                        // label LABEL_452:
                        if (v447 != 0) {
                            if (((int)(NativeSupport.raw(4632, v582))) == 0) {
                                v514 = Object.lookup();
                                return false;
                                v516 = new Class[3];
                                v516[0] = MethodHandles.Lookup.class;
                                v516[1] = String.class;
                                v516[2] = MethodType.class;
                                v523 = MethodType.methodType();
                                return false;
                                v583 = v514.findStatic();
                                return false;
                                v527 = new Class[3];
                                v527[0] = Object.class;
                                v527[1] = Long.TYPE;
                                v527[2] = Long.TYPE;
                                v536 = MethodType.methodType();
                                v538 = new Object[3];
                                v538[0] = v514;
                                v538[1] = "\u00c7";
                                v538[2] = v536;
                                v582 = InternalUtil.invokeMethodHandle();
                                v582 = InternalUtil.spreadOf();
                                v544 = NewGlobalRef(v582);
                                v582 = sub_46EF4360ED20(a1, 4632, v544);
                            }
                            v546 = new Object[3];
                            v546[0] = v444;
                            v551 = Long.valueOf();
                            v546[1] = v551;
                            v552 = Long.valueOf();
                            v546[2] = v552;
                            v445 = InternalUtil.invokeSpread();
                            if (v445 != 0) {
                                // goto LABEL_492;
                            }
                            // goto LABEL_493;
                            return false;
                        }
                        // label LABEL_498:
                        v556 = env;
                        // goto LABEL_499;
                        // label LABEL_497:
                        NativeSupport.raw(a1);
                        // goto LABEL_498;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_446:
            v444 = NativeSupport.exceptionOccurred();
            // goto LABEL_450;
            // goto LABEL_394;
        }
        v69 = NativeSupport.raw(a1, 2, Object.class, 0, v57);
        if (Long.class == 0) {
            // goto LABEL_243;
        }
        if (Long.class == 0) {
            // goto LABEL_243;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_243;
        }
        v75 = Long.valueOf();
        v69[0] = v75;
        if (NativeSupport.hasException()) {
            // goto LABEL_291;
        }
        v76 = Long.valueOf();
        v69[1] = v76;
        if (NativeSupport.hasException()) {
            // goto LABEL_291;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_243;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_243;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_243;
        }
        v583 = InternalUtil.invokeSpread();
        v81 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_105:
            v132 = NativeSupport.raw(a1);
            // goto LABEL_295;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_291;
        }
        if (((int)(NativeSupport.raw(4623, v582))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_291;
            }
            if (lookup == 0) {
                // goto LABEL_291;
            }
            v84 = Object.lookup();
            // goto LABEL_291;
            v86 = env;
            if (Class.class == 0) {
                // goto LABEL_294;
            }
            v87 = NativeSupport.raw(a1, 3, Class.class, 0);
            v86 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_294;
            }
            NativeSupport.raw(a1, v87, 0, MethodHandles.Lookup.class);
            v86 = env;
            if (String.class == 0) {
                // goto LABEL_294;
            }
            NativeSupport.raw(a1, v87, 1, String.class);
            v86 = env;
            if (MethodType.class == 0) {
                // goto LABEL_294;
            }
            NativeSupport.raw(a1, v87, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_291;
            }
            v93 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_291;
            }
            // goto LABEL_291;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_291;
            }
            v95 = env;
            if (self.findStatic == 0) {
                // goto LABEL_292;
            }
            v563 = NativeSupport.raw(a1, aBxes);
            v584 = v84.findStatic();
            // goto LABEL_291;
            v86 = env;
            if (Class.class == 0) {
                // goto LABEL_294;
            }
            v99 = NativeSupport.raw(a1, 3, Class.class, 0, v563, v93);
            v86 = env;
            if (Object.class == 0) {
                // goto LABEL_294;
            }
            NativeSupport.raw(a1, v99, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_291;
            }
            v104 = env;
            v106 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v99[1] = v106;
            v99[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_291;
            }
            v109 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_291;
            }
            v86 = env;
            if (Object.class == 0) {
                // goto LABEL_294;
            }
            v111 = NativeSupport.raw(a1, 3, Object.class, 0, v99);
            v111[0] = v84;
            v111[1] = "\u00ce";
            v111[2] = v109;
            if (InternalUtil.class == 0) {
                // goto LABEL_291;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_291;
            }
            v582 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_291;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_291;
            }
            v582 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_291;
            }
            v117 = NewGlobalRef(v582);
            v582 = sub_46EF4360ED20(a1, 4623, v117);
            // goto LABEL_95;
            // label LABEL_293:
            v132 = NativeSupport.raw(a1);
            // goto LABEL_295;
        }
        // label LABEL_95:
        v68 = env;
        if (Object.class == 0) {
            // goto LABEL_242;
        }
        v120 = NativeSupport.raw(a1, 3, Object.class, 0, v69);
        v120[0] = v583;
        // label LABEL_243:
        v296 = NativeSupport.exceptionOccurred();
        // goto LABEL_244;
        v126 = v122.method();
        v120[1] = v126;
        if (NativeSupport.hasException()) {
            // goto LABEL_291;
        }
        v127 = InternalUtil.class.method();
        v120[2] = v127;
        if (NativeSupport.hasException()) {
            // goto LABEL_291;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_291;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_291;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_291;
        }
        v583 = InternalUtil.invokeSpread();
        v81 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_291;
        }
        if (((int)(NativeSupport.raw(4626, v582))) != 0) {
            // goto LABEL_278;
        }
        if (Object.class == 0) {
            // goto LABEL_291;
        }
        if (lookup == 0) {
            // goto LABEL_291;
        }
        v301 = Object.lookup();
        // goto LABEL_291;
        v86 = env;
        if (Class.class == 0) {
            // goto LABEL_294;
        }
        v303 = NativeSupport.raw(a1, 3, Class.class, 0);
        v86 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_294;
        }
        NativeSupport.raw(a1, v303, 0, MethodHandles.Lookup.class);
        v86 = env;
        if (String.class == 0) {
            // goto LABEL_294;
        }
        NativeSupport.raw(a1, v303, 1, String.class);
        v86 = env;
        if (MethodType.class == 0) {
            // goto LABEL_294;
        }
        NativeSupport.raw(a1, v303, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_291;
        }
        v309 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_291;
        }
        // goto LABEL_291;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_291;
        }
        v95 = env;
        if (self.findStatic == 0) {
            // label LABEL_292:
            v132 = NativeSupport.raw(a1);
            // goto LABEL_295;
        }
        NativeSupport.raw(a1, aBxes);
        v584 = v301.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_291;
        }
        if (Integer.class == 0) {
            // goto LABEL_291;
        }
        v104 = env;
        if (Integer.TYPE == 0) {
            // goto LABEL_293;
        }
        NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v86 = env;
        if (Class.class == 0) {
            // goto LABEL_294;
        }
        v317 = NativeSupport.raw(a1, 3, Class.class, 0);
        v86 = env;
        if (Object.class == 0) {
            // goto LABEL_294;
        }
        NativeSupport.raw(a1, v317, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_291:
            v132 = NativeSupport.exceptionOccurred();
            // goto LABEL_295;
        }
        v104 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_293;
        }
        v323 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v317[1] = v323;
        v317[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_291;
        }
        v326 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_291;
        }
        v86 = env;
        if (Object.class == 0) {
            // goto LABEL_294;
        }
        v328 = NativeSupport.raw(a1, 3, Object.class, 0, v317, v309);
        v328[0] = v301;
        v328[1] = "\u00ce";
        v328[2] = v326;
        if (InternalUtil.class == 0) {
            // goto LABEL_291;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_291;
        }
        v582 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_291;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_291;
        }
        v582 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_291;
        }
        v334 = NewGlobalRef(v582);
        v582 = sub_46EF4360ED20(a1, 4626, v334);
        // label LABEL_278:
        v86 = env;
        if (Object.class == 0) {
            // label LABEL_294:
            v132 = NativeSupport.raw(a1);
            // label LABEL_295:
            v352 = env;
            if ((NativeSupport.raw(a1, v132, Pl.class)) != 0) {
                // goto LABEL_297;
            }
            // label LABEL_442:
            Throw(v132);
            return false;
            // label LABEL_441:
            NativeSupport.raw(a1);
            // goto LABEL_442;
        }
        v337 = NativeSupport.raw(a1, 3, Object.class, 0, v120);
        v337[0] = v583;
        if (Long.class == 0) {
            // goto LABEL_291;
        }
        if (Long.class == 0) {
            // goto LABEL_291;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_291;
        }
        v343 = Long.valueOf();
        v337[1] = v343;
        if (NativeSupport.hasException()) {
            // goto LABEL_291;
        }
        v344 = Long.valueOf();
        v337[2] = v344;
        if (NativeSupport.hasException()) {
            // goto LABEL_291;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_291;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_291;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_291;
        }
        v348 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_291;
        }
        if (Integer.class == 0) {
            // goto LABEL_291;
        }
        if (self.intValue == 0) {
            // goto LABEL_291;
        }
        v350 = v348.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_291;
        }
        if ((v350 <= 0) || (((v29 == 0) && (v22 <= 0x7FC7B361B1B2AEC2)) && (v444 == 0))) {
            return false;
        }
        if (((int)(NativeSupport.raw(4634, v582))) != 0) {
            // label LABEL_359:
            v395 = env;
            v429 = NativeSupport.raw(a1, 3, Object.class, 0);
            v429[0] = v444;
            v435 = Long.valueOf();
            v429[1] = v435;
            v436 = Long.valueOf();
            v429[2] = v436;
            v440 = InternalUtil.invokeSpread();
            v442 = env;
            if (NativeSupport.hasException()) {
                v443 = NativeSupport.raw(a1);
                // goto LABEL_399;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v440 != 0) {
                    v440 instanceof CEs;
                }
                return false;
            }
            // goto LABEL_398;
            // label LABEL_389:
            v443 = NativeSupport.raw(a1);
            // goto LABEL_399;
        }
        v393 = Object.lookup();
        v395 = env;
        if (Class.class == 0) {
            // goto LABEL_389;
        }
        v396 = NativeSupport.raw(a1, 3, Class.class, 0);
        v395 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_389;
        }
        NativeSupport.raw(a1, v396, 0, MethodHandles.Lookup.class);
        v395 = env;
        if (String.class == 0) {
            // goto LABEL_389;
        }
        NativeSupport.raw(a1, v396, 1, String.class);
        v395 = env;
        if (MethodType.class == 0) {
            // goto LABEL_389;
        }
        NativeSupport.raw(a1, v396, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_398;
        }
        v402 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_398;
        }
        // goto LABEL_398;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_398;
        }
        v404 = env;
        if (self.findStatic == 0) {
            v443 = NativeSupport.raw(a1);
            // goto LABEL_399;
        }
        v576 = NativeSupport.raw(a1, aBxes);
        v583 = v393.findStatic();
        // goto LABEL_398;
        v395 = env;
        if (Class.class == 0) {
            // goto LABEL_389;
        }
        v408 = NativeSupport.raw(a1, 3, Class.class, 0, v576, v402);
        v395 = env;
        if (Object.class == 0) {
            // goto LABEL_389;
        }
        NativeSupport.raw(a1, v408, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_398;
        }
        v413 = env;
        if (Long.TYPE == 0) {
            v443 = NativeSupport.raw(a1);
            // goto LABEL_399;
        }
        v415 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v408[1] = v415;
        v408[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_398;
        }
        v418 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_398;
        }
        v395 = env;
        if (Object.class == 0) {
            // goto LABEL_389;
        }
        v420 = NativeSupport.raw(a1, 3, Object.class, 0, v408);
        v420[0] = v393;
        v420[1] = "\u00ce";
        v420[2] = v418;
        v582 = InternalUtil.invokeMethodHandle();
        v582 = InternalUtil.spreadOf();
        v426 = NewGlobalRef(v582);
        v582 = sub_46EF4360ED20(a1, 4634, v426);
        // goto LABEL_359;
        // label LABEL_398:
        v443 = NativeSupport.exceptionOccurred();
        // label LABEL_399:
        v352 = env;
        if (Pl.class == 0) {
            // goto LABEL_441;
        }
        if ((NativeSupport.raw(a1, v443, Pl.class)) == 0) {
            // goto LABEL_442;
        }
        if (((int)(NativeSupport.raw(4636, v582))) == 0) {
            v466 = Object.lookup();
            return false;
            v468 = new Class[3];
            v468[0] = MethodHandles.Lookup.class;
            v468[1] = String.class;
            v468[2] = MethodType.class;
            v475 = MethodType.methodType();
            return false;
            v583 = v466.findStatic();
            return false;
            v479 = new Class[3];
            v479[0] = Object.class;
            v479[1] = Long.TYPE;
            v479[2] = Long.TYPE;
            v488 = MethodType.methodType();
            v490 = new Object[3];
            v490[0] = v466;
            v490[1] = "\u00c7";
            v490[2] = v488;
            v582 = InternalUtil.invokeMethodHandle();
            v582 = InternalUtil.spreadOf();
            v496 = NewGlobalRef(v582);
            v582 = sub_46EF4360ED20(a1, 4636, v496);
        }
        v498 = new Object[3];
        v498[0] = v443;
        v503 = Long.valueOf();
        v498[1] = v503;
        v504 = Long.valueOf();
        v498[2] = v504;
        v508 = InternalUtil.invokeSpread();
        if (v508 != 0) {
            Throw(v508);
            return false;
        }
        // label LABEL_495:
    }

    // native EA: 0x46ef42792d70  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean o(Object[] arg0) {
            long v5;
            byte v7;
            double v14;
            long v16;
            long v21;
            long v22;
            long v26;
            long v29;
            long v34;
            long v35;
            long v40;
            long v42;
            long v49;
            long v57;
            long v65;
            long v67;
            long v73;
            long v75;
            long v77;
            long v84;
            long v89;
            long v95;
            long v98;
            long v100;
            long v104;
            long v108;
            int v110;
            long v112;
            long v117;
            long v118;
            long v122;
            long v124;
            long v129;
            long v130;
            long v134;
            long v136;
            long v138;
            long v144;
            long v152;
            long v161;
            long v163;
            long v167;
            long v169;
            long v174;
            long v175;
            long v179;
            double v181;
            long v184;
            long v189;
            long v190;
            long v194;
            double v196;
            long v201;
            long v203;
            long v210;
            long v215;
            long v221;
            long v224;
            long v226;
            long v232;
            long v234;
            long v236;
            long v243;
            long v251;
            long v260;
            long v262;
            long v268;
            long v270;
            long v272;
            long v279;
            long v285;
            long v294;
            long v296;
            long v300;
            long v303;
            long v308;
            long v309;
            long v310;
            long v312;
            long v314;
            long v316;
            long v323;
            long v328;
            long v337;
            long v339;
            long v343;
            long v345;
            long v350;
            long v351;
            long v352;
            long v354;
            long v356;
            long v358;
            long v365;
            long v370;
            long v379;
            long v381;
            long v385;
            long v387;
            long v392;
            long v393;
            long v397;
            long v399;
            long v401;
            long v402;
            long v409;
            long v411;
            long v417;
            long v419;
            long v425;
            long v428;
            long v430;
            long v436;
            long v438;
            long v444;
            long v445;
            long v449;
            long v452;
            long v454;
            long v457;
            long v461;
            long v469;
            long v475;
            long v478;
            long v480;
            long v486;
            long v488;
            long v494;
            long v495;
            long v499;
            long v501;
            long v503;
            long v505;
            long v512;
            long v517;
            long v525;
            long v527;
            long v533;
            long v536;
            long v538;
            long v540;
            long v547;
            long v552;
            long v561;
            long v563;
            long v569;
            long v571;
            long v576;
            long v577;
            long v581;
            long v582;
            long v602;
            long v603;
            double v604;
            double v605;
            double v606;
            long v609;
            long v610;

        v606 = 0;
        if (arg0 == 0.0) {
            // goto LABEL_503;
        }
        if (arg0.length <= 0) {
            // goto LABEL_504;
        }
        v5 = COERCE_DOUBLE(arg0[0]);
        v7 = v5 instanceof Long;
        if (v7 == 0) {
            // goto LABEL_504;
        }
        if (v5 == 0.0) {
            // label LABEL_503:
            // label LABEL_504:
            // goto LABEL_505;
        }
        v605 = COERCE_DOUBLE(v5.longValue());
        v604 = COERCE_DOUBLE(xd.a);
        v14 = v604 ^ v605;
        v604 = -2.3342686810760443e32;
        if (((int)(NativeSupport.raw(4640, v602))) == 0) {
            v40 = Object.lookup();
            return false;
            v42 = new Class[3];
            v42[0] = MethodHandles.Lookup.class;
            v42[1] = String.class;
            v42[2] = MethodType.class;
            v49 = MethodType.methodType();
            v40.findStatic();
            v57 = new Class[2];
            v57[0] = Long.TYPE;
            v57[1] = Long.TYPE;
            v65 = MethodType.methodType();
            v67 = new Object[3];
            v67[0] = v40;
            v67[1] = "\u00c7";
            v67[2] = v65;
            v602 = InternalUtil.invokeMethodHandle();
            v602 = InternalUtil.spreadOf();
            v73 = NewGlobalRef(v602);
            v602 = sub_46EF4360ED20(a1, 4640, v73);
        }
        v16 = new Object[2];
        v21 = Long.valueOf();
        v16[0] = v21;
        v22 = Long.valueOf();
        v16[1] = v22;
        v26 = InternalUtil.invokeSpread();
        v604 = v26.intValue();
        v605 = -2.1582091303823494e32;
        if (((int)(NativeSupport.raw(4643, v602))) == 0) {
            v75 = Object.lookup();
            return false;
            v77 = new Class[3];
            v77[0] = MethodHandles.Lookup.class;
            v77[1] = String.class;
            v77[2] = MethodType.class;
            v84 = MethodType.methodType();
            return false;
            v610 = v75.findStatic();
            return false;
            v89 = new Class[2];
            v95 = GetStaticObjectField(Long.class);
            v89[0] = v95;
            v89[1] = Long.TYPE;
            v98 = MethodType.methodType();
            v100 = new Object[3];
            v100[0] = v75;
            v100[1] = "\u00c7";
            v100[2] = v98;
            v602 = InternalUtil.invokeMethodHandle();
            v602 = InternalUtil.spreadOf();
            v104 = NewGlobalRef(v602);
            v602 = sub_46EF4360ED20(a1, 4643, v104);
        }
        v29 = new Object[2];
        v34 = Long.valueOf();
        v29[0] = v34;
        v35 = Long.valueOf();
        v29[1] = v35;
        v108 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        if (v108 == 0.0) {
            // label LABEL_505:
            return false;
        }
        v605 = COERCE_DOUBLE(v108.I());
        v110 = (int)v604;
        v610 = v110;
        if ((v110 != 0) || (v605 != 0.0)) {
            v605 = -1.6853854082265773e32;
            if (((int)(NativeSupport.raw(4648, v602))) == 0) {
                v234 = Object.lookup();
                return false;
                v236 = new Class[3];
                v236[0] = MethodHandles.Lookup.class;
                v236[1] = String.class;
                v236[2] = MethodType.class;
                v243 = MethodType.methodType();
                return false;
                v234.findStatic();
                v603 = COERCE_DOUBLE(Float.TYPE);
                v251 = new Class[3];
                v251[0] = Object.class;
                v251[1] = Long.TYPE;
                v251[2] = Long.TYPE;
                v260 = MethodType.methodType();
                v262 = new Object[3];
                v262[0] = v234;
                v262[1] = "\u00ce";
                v262[2] = v260;
                v602 = InternalUtil.invokeMethodHandle();
                v602 = InternalUtil.spreadOf();
                v268 = NewGlobalRef(v602);
                v602 = sub_46EF4360ED20(a1, 4648, v268);
            }
            v184 = new Object[3];
            v184[0] = COERCE_DOUBLE(v605);
            v189 = Long.valueOf();
            v184[1] = v189;
            v190 = Long.valueOf();
            v184[2] = v190;
            v194 = InternalUtil.invokeSpread();
            v196 = v194.floatValue();
            v604 = (int)v196;
            // label LABEL_171:
            v604 = Math.toRadians(v604);
            v604 = -3.140228284746468e32;
            if (((int)(NativeSupport.raw(4657, v602))) == 0) {
                v503 = Object.lookup();
                return false;
                v505 = new Class[3];
                v505[0] = MethodHandles.Lookup.class;
                v505[1] = String.class;
                v505[2] = MethodType.class;
                v512 = MethodType.methodType();
                return false;
                v603 = COERCE_DOUBLE(v503.findStatic());
                return false;
                v517 = new Class[2];
                v517[0] = Long.TYPE;
                v517[1] = Long.TYPE;
                v525 = MethodType.methodType();
                v527 = new Object[3];
                v527[0] = v503;
                v527[1] = "n";
                v527[2] = v525;
                v602 = InternalUtil.invokeMethodHandle();
                v602 = InternalUtil.spreadOf();
                v533 = NewGlobalRef(v602);
                v602 = sub_46EF4360ED20(a1, 4657, v533);
            }
            v303 = new Object[2];
            v308 = Long.valueOf();
            v303[0] = v308;
            v309 = Long.valueOf();
            v303[1] = v309;
            v310 = COERCE_DOUBLE(InternalUtil.class);
            if (v310 == 0.0) {
                return false;
            }
            v312 = COERCE_DOUBLE(Object.invokeSpread());
            v605 = -2.0556533218218923e32;
            if (((int)(NativeSupport.raw(4659, v602))) == 0) {
                v314 = Object.lookup();
                return false;
                v316 = new Class[3];
                v316[0] = MethodHandles.Lookup.class;
                v316[1] = String.class;
                v316[2] = MethodType.class;
                v323 = MethodType.methodType();
                return false;
                v609 = v314.findStatic();
                return false;
                v328 = new Class[3];
                v328[0] = Object.class;
                v328[1] = Long.TYPE;
                v328[2] = Long.TYPE;
                v337 = MethodType.methodType();
                v339 = new Object[3];
                v339[0] = v314;
                v339[1] = "\u00ce";
                v339[2] = v337;
                v602 = Object.invokeMethodHandle();
                v602 = Object.spreadOf();
                v343 = NewGlobalRef(v602);
                v602 = sub_46EF4360ED20(a1, 4659, v343);
            }
            v345 = new Object[3];
            v345[0] = COERCE_DOUBLE(v312);
            v350 = Long.valueOf();
            v345[1] = v350;
            v351 = Long.valueOf();
            v345[2] = v351;
            v352 = COERCE_DOUBLE(InternalUtil.class);
            if (v352 == 0.0) {
                return false;
            }
            v354 = COERCE_DOUBLE(Object.invokeSpread());
            v605 = -1.9889715212195793e32;
            if (((int)(NativeSupport.raw(4661, v602))) == 0) {
                v356 = Object.lookup();
                return false;
                v358 = new Class[3];
                v358[0] = MethodHandles.Lookup.class;
                v358[1] = String.class;
                v358[2] = MethodType.class;
                v365 = MethodType.methodType();
                return false;
                v609 = v356.findStatic();
                return false;
                v370 = new Class[3];
                v370[0] = Object.class;
                v370[1] = Long.TYPE;
                v370[2] = Long.TYPE;
                v379 = MethodType.methodType();
                v381 = new Object[3];
                v381[0] = v356;
                v381[1] = "\u00ce";
                v381[2] = v379;
                v602 = Object.invokeMethodHandle();
                v602 = Object.spreadOf();
                v385 = NewGlobalRef(v602);
                v602 = sub_46EF4360ED20(a1, 4661, v385);
            }
            v387 = new Object[3];
            v387[0] = COERCE_DOUBLE(v354);
            v392 = Long.valueOf();
            v387[1] = v392;
            v393 = Long.valueOf();
            v387[2] = v393;
            v397 = COERCE_DOUBLE(InternalUtil.invokeSpread());
            v352 = v397;
            v604 = double(a1);
            if (NativeSupport.hasException()) {
                // goto LABEL_430;
            }
            v604 = -v604;
            v606 = -1.889871910473378e32;
            if (((int)(NativeSupport.raw(4663, v602))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_430;
                }
                if (lookup == 0) {
                    // goto LABEL_430;
                }
                v399 = Object.lookup();
                // goto LABEL_430;
                v401 = env;
                if (Class.class == 0) {
                    // goto LABEL_431;
                }
                v402 = NativeSupport.raw(a1, 3, Class.class, 0);
                v401 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_431;
                }
                NativeSupport.raw(a1, v402, 0, MethodHandles.Lookup.class);
                v401 = env;
                if (String.class == 0) {
                    // goto LABEL_431;
                }
                NativeSupport.raw(a1, v402, 1, String.class);
                v401 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_431;
                }
                NativeSupport.raw(a1, v402, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_430;
                }
                v409 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_430;
                }
                // goto LABEL_430;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_430;
                }
                v411 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_460;
                }
                NativeSupport.raw(a1, aBxes);
                v609 = v399.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_430;
                }
                if (Double.class == 0) {
                    // goto LABEL_430;
                }
                v417 = env;
                if (Double.TYPE == 0) {
                    // goto LABEL_459;
                }
                NativeSupport.raw(a1, Double.class, Double.TYPE);
                v401 = env;
                if (Class.class == 0) {
                    // goto LABEL_431;
                }
                v419 = NativeSupport.raw(a1, 3, Class.class, 0);
                v401 = env;
                if (Object.class == 0) {
                    // goto LABEL_431;
                }
                NativeSupport.raw(a1, v419, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_430;
                }
                v417 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_459:
                    v501 = COERCE_DOUBLE(NativeSupport.raw(a1));
                    // goto LABEL_461;
                }
                v425 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v419[1] = v425;
                v419[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_430;
                }
                v428 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_430;
                }
                v401 = env;
                if (Object.class == 0) {
                    // goto LABEL_431;
                }
                v430 = NativeSupport.raw(a1, 3, Object.class, 0, v419, v409);
                v430[0] = v399;
                v430[1] = "\u00ce";
                v430[2] = v428;
                if (InternalUtil.class == 0) {
                    // goto LABEL_430;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_430;
                }
                v602 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_430;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_430;
                }
                v602 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_430;
                }
                v436 = NewGlobalRef(v602);
                v602 = sub_46EF4360ED20(a1, 4663, v436);
            }
            v401 = env;
            if (Object.class == 0) {
                // goto LABEL_431;
            }
            v438 = NativeSupport.raw(a1, 3, Object.class, 0, v387);
            v438[0] = COERCE_DOUBLE(v352);
            if (Long.class == 0) {
                // goto LABEL_430;
            }
            if (Long.class == 0) {
                // goto LABEL_430;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_430;
            }
            v444 = Long.valueOf();
            v438[1] = v444;
            if (NativeSupport.hasException()) {
                // goto LABEL_430;
            }
            v445 = Long.valueOf();
            v438[2] = v445;
            if (NativeSupport.hasException()) {
                // goto LABEL_430;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_430;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_430;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_430;
            }
            v449 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_430;
            }
            if (Double.class == 0) {
                // goto LABEL_430;
            }
            if (self.doubleValue == 0) {
                // goto LABEL_430;
            }
            v605 = v449.doubleValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_430;
            }
            v604 = v604 * v605;
            v605 = double(a1);
            if (NativeSupport.hasException()) {
                // goto LABEL_430;
            }
            if (((int)(NativeSupport.raw(4668, v602))) != 0) {
                // goto LABEL_417;
            }
            // label LABEL_430:
            v501 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            // goto LABEL_461;
            v401 = env;
            if (Class.class == 0) {
                // goto LABEL_431;
            }
            v454 = NativeSupport.raw(a1, 3, Class.class, 0);
            v401 = env;
            // label LABEL_431:
            v501 = COERCE_DOUBLE(NativeSupport.raw(a1));
            // goto LABEL_461;
            NativeSupport.raw(a1, v454, 2, v457);
            if (methodType == 0) {
                // goto LABEL_430;
            }
            v461 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_430;
            }
            // goto LABEL_430;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_430;
            }
            v411 = env;
            NativeSupport.raw(a1, aBxes);
            v352 = COERCE_DOUBLE(v452.findStatic());
            if (NativeSupport.hasException()) {
                // goto LABEL_430;
            }
            if (Double.class == 0) {
                // goto LABEL_430;
            }
            v417 = env;
            NativeSupport.raw(a1, Double.class, Double.TYPE);
            v401 = env;
            if (Class.class == 0) {
                // goto LABEL_431;
            }
            v469 = NativeSupport.raw(a1, 3, Class.class, 0);
            v401 = env;
            if (Object.class == 0) {
                // goto LABEL_431;
            }
            NativeSupport.raw(a1, v469, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_430;
            }
            v417 = env;
            v475 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v469[1] = v475;
            v469[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_430;
            }
            v478 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_430;
            }
            v401 = env;
            v480 = NativeSupport.raw(a1, 3, Object.class, 0, v469, v461);
            v480[0] = v452;
            v480[1] = "\u00ce";
            v480[2] = v478;
            v602 = InternalUtil.invokeMethodHandle();
            v602 = InternalUtil.spreadOf();
            v486 = NewGlobalRef(v602);
            v602 = sub_46EF4360ED20(a1, 4668, v486);
            // label LABEL_417:
            v401 = env;
            v488 = NativeSupport.raw(a1, 3, Object.class, 0);
            v488[0] = COERCE_DOUBLE(v352);
            v494 = Long.valueOf();
            v488[1] = v494;
            v495 = Long.valueOf();
            v488[2] = v495;
            v499 = InternalUtil.invokeSpread();
            v606 = v499.doubleValue();
            return false;
            // goto LABEL_430;
            // goto LABEL_431;
            // goto LABEL_430;
            // goto LABEL_431;
            // goto LABEL_459;
            // label LABEL_460:
            v501 = COERCE_DOUBLE(NativeSupport.raw(a1));
            // label LABEL_461:
            v536 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, COERCE_DOUBLE(v501), Pl.class)) != 0) {
                    v605 = -3.1005774185823912e32;
                    if (((int)(NativeSupport.raw(4672, v602))) == 0) {
                        v538 = Object.lookup();
                        return false;
                        v540 = new Class[3];
                        v540[0] = MethodHandles.Lookup.class;
                        v540[1] = String.class;
                        v540[2] = MethodType.class;
                        v547 = MethodType.methodType();
                        return false;
                        v538.findStatic();
                        return false;
                        v552 = new Class[3];
                        v552[0] = Object.class;
                        v552[1] = Long.TYPE;
                        v552[2] = Long.TYPE;
                        v561 = MethodType.methodType();
                        v563 = new Object[3];
                        v563[0] = v538;
                        v563[1] = "\u00c7";
                        v563[2] = v561;
                        v602 = InternalUtil.invokeMethodHandle();
                        v602 = InternalUtil.spreadOf();
                        v569 = NewGlobalRef(v602);
                        v602 = sub_46EF4360ED20(a1, 4672, v569);
                    }
                    v571 = new Object[3];
                    v571[0] = COERCE_DOUBLE(v501);
                    v576 = Long.valueOf();
                    v571[1] = v576;
                    v577 = Long.valueOf();
                    v571[2] = v577;
                    v581 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                    if (v581 != 0.0) {
                        v582 = env;
                        // label LABEL_509:
                        NativeSupport.raw(a1);
                        return false;
                    }
                    // goto LABEL_503;
                }
            } else {
                NativeSupport.raw(a1);
            }
            v582 = env;
            // goto LABEL_509;
        } else {
            v604 = -3.140228284746468e32;
            if (((int)(NativeSupport.raw(4651, v602))) == 0) {
                v201 = Object.lookup();
                return false;
                v203 = new Class[3];
                v203[0] = MethodHandles.Lookup.class;
                v203[1] = String.class;
                v203[2] = MethodType.class;
                v210 = MethodType.methodType();
                return false;
                v201.findStatic();
                return false;
                v215 = new Class[2];
                v221 = GetStaticObjectField(Long.class);
                v215[0] = v221;
                v215[1] = Long.TYPE;
                v224 = MethodType.methodType();
                v226 = new Object[3];
                v226[0] = v201;
                v226[1] = "n";
                v226[2] = v224;
                v602 = InternalUtil.invokeMethodHandle();
                v602 = InternalUtil.spreadOf();
                v232 = NewGlobalRef(v602);
                v602 = sub_46EF4360ED20(a1, 4651, v232);
            }
            v112 = new Object[2];
            v117 = Long.valueOf();
            v112[0] = v117;
            v118 = Long.valueOf();
            v112[1] = v118;
            v122 = COERCE_DOUBLE(InternalUtil.invokeSpread());
            v605 = -2.0556533218218923e32;
            if (((int)(NativeSupport.raw(4653, v602))) == 0) {
                v270 = Object.lookup();
                return false;
                v272 = new Class[3];
                v272[0] = MethodHandles.Lookup.class;
                v272[1] = String.class;
                v272[2] = MethodType.class;
                v279 = MethodType.methodType();
                return false;
                v352 = COERCE_DOUBLE(v270.findStatic());
                return false;
                v285 = new Class[3];
                v285[0] = Object.class;
                v285[1] = Long.TYPE;
                v285[2] = Long.TYPE;
                v294 = MethodType.methodType();
                v296 = new Object[3];
                v296[0] = v270;
                v296[1] = "\u00ce";
                v296[2] = v294;
                v602 = InternalUtil.invokeMethodHandle();
                v602 = InternalUtil.spreadOf();
                v300 = NewGlobalRef(v602);
                v602 = sub_46EF4360ED20(a1, 4653, v300);
            }
            v124 = new Object[3];
            v124[0] = COERCE_DOUBLE(v122);
            v129 = Long.valueOf();
            v124[1] = v129;
            v130 = Long.valueOf();
            v124[2] = v130;
            v134 = COERCE_DOUBLE(InternalUtil.invokeSpread());
            v605 = -1.909904349316534e32;
            if (((int)(NativeSupport.raw(4654, v602))) == 0) {
                v136 = Object.lookup();
                return false;
                v138 = new Class[3];
                v138[0] = MethodHandles.Lookup.class;
                v138[1] = String.class;
                v138[2] = MethodType.class;
                v144 = MethodType.methodType();
                return false;
                v352 = COERCE_DOUBLE(v136.findStatic());
                v152 = new Class[3];
                v152[0] = Object.class;
                v152[1] = Long.TYPE;
                v152[2] = Long.TYPE;
                v161 = MethodType.methodType();
                v163 = new Object[3];
                v163[0] = v136;
                v163[1] = "\u00ce";
                v163[2] = v161;
                v602 = InternalUtil.invokeMethodHandle();
                v602 = InternalUtil.spreadOf();
                v167 = NewGlobalRef(v602);
                v602 = sub_46EF4360ED20(a1, 4654, v167);
            }
            v169 = new Object[3];
            v169[0] = COERCE_DOUBLE(v134);
            v174 = Long.valueOf();
            v169[1] = v174;
            v175 = Long.valueOf();
            v169[2] = v175;
            v179 = InternalUtil.invokeSpread();
            v181 = v179.floatValue();
            v604 = (int)v181;
            // goto LABEL_171;
        }
    }

    // native EA: 0x46ef42799ab0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean S(Object[] arg0) {
            byte v7;
            long v10;
            long v16;
            long v21;
            long v22;
            long v23;
            long v27;
            int v29;
            long v31;
            long v36;
            long v37;
            long v41;
            long v44;
            long v49;
            long v50;
            long v54;
            boolean v57;
            long v62;
            long v64;
            long v71;
            long v79;
            long v85;
            long v88;
            long v90;
            long v96;
            long v98;
            long v100;
            long v106;
            long v111;
            long v117;
            long v120;
            long v122;
            long v126;
            long v128;
            long v130;
            long v133;
            long v138;
            long v144;
            long v147;
            long v155;
            long v157;
            long v161;
            long v164;
            long v183;
            long v184;
            long v190;
            long v191;
            long v195;
            long v197;
            long v198;
            long v200;
            long v204;
            long v211;
            long v213;
            long v217;
            long v221;
            long v223;
            long v226;
            long v228;
            long v234;
            long v237;
            long v243;
            long v244;
            long v246;
            long v248;
            long v255;
            long v261;
            long v270;
            long v272;
            long v278;
            long v386;
            long v427;
            long v443;
            long v452;
            long v453;
            long v454;

        if (arg0 == 0) {
            // goto LABEL_313;
        }
        if (arg0.length <= 0) {
            // goto LABEL_314;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // goto LABEL_314;
        }
        if (arg0[0] == 0) {
            // label LABEL_313:
            // label LABEL_314:
            // goto LABEL_315;
        }
        v10 = arg0[0].longValue();
        if (((int)(NativeSupport.raw(4664, v452))) == 0) {
            v62 = Object.lookup();
            return false;
            v64 = new Class[3];
            v64[0] = MethodHandles.Lookup.class;
            v64[1] = String.class;
            v64[2] = MethodType.class;
            v71 = MethodType.methodType();
            v62.findStatic();
            v79 = new Class[2];
            v85 = GetStaticObjectField(Long.class);
            v79[0] = v85;
            v79[1] = Long.TYPE;
            v88 = MethodType.methodType();
            v90 = new Object[3];
            v90[0] = v62;
            v90[1] = "\u00c7";
            v90[2] = v88;
            v452 = InternalUtil.invokeMethodHandle();
            v452 = InternalUtil.spreadOf();
            v96 = NewGlobalRef(v452);
            v452 = sub_46EF4360ED20(a1, 4664, v96);
        }
        v16 = new Object[2];
        v21 = Long.valueOf();
        v16[0] = v21;
        v22 = v10 ^ xd.a;
        v23 = Long.valueOf();
        v16[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v29 = v27.intValue();
        if (((int)(NativeSupport.raw(4666, v452))) == 0) {
            v98 = Object.lookup();
            return false;
            v100 = new Class[3];
            v100[0] = MethodHandles.Lookup.class;
            v100[1] = String.class;
            v100[2] = MethodType.class;
            v106 = MethodType.methodType();
            return false;
            v454 = v98.findStatic();
            return false;
            v111 = new Class[2];
            v117 = GetStaticObjectField(Long.class);
            v111[0] = v117;
            v111[1] = Long.TYPE;
            v120 = MethodType.methodType();
            v122 = new Object[3];
            v122[0] = v98;
            v122[1] = "n";
            v122[2] = v120;
            v452 = InternalUtil.invokeMethodHandle();
            v452 = InternalUtil.spreadOf();
            v126 = NewGlobalRef(v452);
            v452 = sub_46EF4360ED20(a1, 4666, v126);
        }
        v31 = new Object[2];
        v36 = Long.valueOf();
        v31[0] = v36;
        v37 = Long.valueOf();
        v31[1] = v37;
        v41 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(4667, v452))) == 0) {
            v128 = Object.lookup();
            return false;
            v130 = new Class[3];
            v133 = env;
            NativeSupport.raw(a1, v130, 0, MethodHandles.Lookup.class);
            v130[1] = String.class;
            v130[2] = MethodType.class;
            v138 = MethodType.methodType();
            v128.findStatic();
            return false;
            v144 = new Class[3];
            v147 = env;
            NativeSupport.raw(a1, v144, 0, Object.class);
            v144[1] = Long.TYPE;
            v144[2] = Long.TYPE;
            v155 = MethodType.methodType();
            v157 = new Object[3];
            v157[0] = v128;
            v157[1] = "\u00ce";
            v157[2] = v155;
            v452 = InternalUtil.invokeMethodHandle();
            v452 = InternalUtil.spreadOf();
            v161 = NewGlobalRef(v452);
            v452 = sub_46EF4360ED20(a1, 4667, v161);
        }
        v44 = new Object[3];
        v44[0] = v41;
        v49 = Long.valueOf();
        v44[1] = v49;
        v50 = Long.valueOf();
        v44[2] = v50;
        v54 = InternalUtil.invokeSpread();
        v57 = (v54 != 0) && ((v54 instanceof CEs) != 0);
        if (((v29 == 0) || v57) || ((v22 <= 0x65B06A3B6E6B1629) && (v54 == 0))) {
            return false;
        }
        if (((int)(NativeSupport.raw(4675, v452))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_163;
            }
            if (lookup == 0) {
                // goto LABEL_163;
            }
            v200 = Object.lookup();
            // goto LABEL_163;
            v183 = env;
            if (Class.class == 0) {
                // goto LABEL_192;
            }
            v204 = NativeSupport.raw(a1, 3, Class.class, 0);
            v183 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_192;
            }
            NativeSupport.raw(a1, v204, 0, MethodHandles.Lookup.class);
            v183 = env;
            if (String.class == 0) {
                // goto LABEL_192;
            }
            NativeSupport.raw(a1, v204, 1, String.class);
            v183 = env;
            if (MethodType.class == 0) {
                // goto LABEL_192;
            }
            NativeSupport.raw(a1, v204, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_163;
            }
            v211 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_163;
            }
            // goto LABEL_163;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_163;
            }
            v213 = env;
            if (self.findStatic == 0) {
                v198 = NativeSupport.raw(a1);
                // goto LABEL_193;
            }
            v443 = NativeSupport.raw(a1, aBxes);
            v453 = v200.findStatic();
            // goto LABEL_163;
            v183 = env;
            if (Class.class == 0) {
                // goto LABEL_192;
            }
            v217 = NativeSupport.raw(a1, 2, Class.class, 0, v443, v211);
            if (Long.class == 0) {
                // label LABEL_163:
                v198 = NativeSupport.exceptionOccurred();
                // goto LABEL_193;
            }
            v221 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_389;
            }
            v223 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v217[0] = v223;
            v217[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_163;
            }
            v226 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_163;
            }
            v183 = env;
            if (Object.class == 0) {
                // label LABEL_192:
                v198 = NativeSupport.raw(a1);
                // goto LABEL_193;
            }
            v228 = NativeSupport.raw(a1, 3, Object.class, 0, v217);
            v228[0] = v200;
            v228[1] = "\u00c7";
            v228[2] = v226;
            if (InternalUtil.class == 0) {
                // goto LABEL_163;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_163;
            }
            v452 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_163;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_163;
            }
            v452 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_163;
            }
            v234 = NewGlobalRef(v452);
            v452 = sub_46EF4360ED20(a1, 4675, v234);
        }
        v183 = env;
        if (Object.class == 0) {
            // goto LABEL_192;
        }
        v184 = NativeSupport.raw(a1, 2, Object.class, 0, v44);
        if (Long.class == 0) {
            // goto LABEL_163;
        }
        if (Long.class == 0) {
            // goto LABEL_163;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_163;
        }
        v190 = Long.valueOf();
        v184[0] = v190;
        if (NativeSupport.hasException()) {
            // goto LABEL_163;
        }
        v191 = Long.valueOf();
        v184[1] = v191;
        if (NativeSupport.hasException()) {
            // goto LABEL_163;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_163;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_163;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_163;
        }
        v195 = InternalUtil.invokeSpread();
        v197 = env;
        if (NativeSupport.hasException()) {
            v198 = NativeSupport.raw(a1);
            // goto LABEL_193;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_163;
        }
        if (dh.class == 0) {
            // goto LABEL_163;
        }
        if (self.N == 0) {
            // goto LABEL_163;
        }
        if (v195 != 0) {
            v427 = v195.N();
            v221 = env;
            NativeSupport.raw(a1, v54, v427);
            return false;
            // goto LABEL_389;
        }
        v221 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_163;
        // label LABEL_389:
        v198 = NativeSupport.raw(a1);
        // label LABEL_193:
        v164 = env;
        if (Pl.class == 0) {
            // goto LABEL_316;
        }
        if ((NativeSupport.raw(a1, v198, Pl.class)) == 0) {
            // goto LABEL_317;
        }
        if (((int)(NativeSupport.raw(4676, v452))) == 0) {
            v246 = Object.lookup();
            return false;
            v248 = new Class[3];
            v248[0] = MethodHandles.Lookup.class;
            v248[1] = String.class;
            v248[2] = MethodType.class;
            v255 = MethodType.methodType();
            return false;
            v453 = v246.findStatic();
            return false;
            v261 = new Class[3];
            v261[0] = Object.class;
            v261[1] = Long.TYPE;
            v261[2] = Long.TYPE;
            v270 = MethodType.methodType();
            v272 = new Object[3];
            v272[0] = v246;
            v272[1] = "\u00c7";
            v272[2] = v270;
            v452 = InternalUtil.invokeMethodHandle();
            v452 = InternalUtil.spreadOf();
            v278 = NewGlobalRef(v452);
            v452 = sub_46EF4360ED20(a1, 4676, v278);
        }
        v237 = new Object[3];
        v237[0] = v198;
        v243 = Long.valueOf();
        v237[1] = v243;
        v244 = Long.valueOf();
        v237[2] = v244;
        v386 = InternalUtil.invokeSpread();
        if (v386 == 0) {
            // label LABEL_315:
            return false;
        }
        // goto LABEL_376;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef4279e530  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef4279e540  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef4279ecd0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x3BFA;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (xd.d == 0) {
            // goto LABEL_206;
        }
        v158 = xd.d.get(v9);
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
        if (xd.c == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= xd.c.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(xd.c, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(xd.c, v40, 2);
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
        if (xd.h == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = xd.h.get(v158);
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
            if (((int)(NativeSupport.raw(4677, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 4677, v119);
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
            if (((int)(NativeSupport.raw(4678, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 4678, v125);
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
                        if (((int)(NativeSupport.raw(4682, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x640078002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 4682, v155);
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
            if (xd.class == 0) {
                // goto LABEL_185;
            }
            if (xd.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (xd.h == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, xd.class, xd.h);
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
        if (xd.d == 0) {
            // goto LABEL_206;
        }
        v158 = xd.d.putIfAbsent(v9);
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

    // native EA: 0x46ef427a0fb0  ((IJIIJ)I)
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

    // native EA: 0x46ef427a1080  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = xd.a(v73);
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

    // native EA: 0x46ef427a1c80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (xd.class == 0) {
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
        if (((int)(NativeSupport.raw(4679, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 4679, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(4680, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 4680, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(4681, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 4681, v86);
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

    // native EA: 0x46ef427a2ef0  ((JJ)I)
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
        if (xd.class == 0) {
            // goto LABEL_138;
        }
        if (xd.l == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (xd.l == 0) {
            // goto LABEL_135;
        }
        if (v6 >= xd.l.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (xd.l[0] != 0) {
            // goto LABEL_7;
        }
        if (xd.class == 0) {
            // goto LABEL_138;
        }
        if (xd.k == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (xd.k == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= xd.k.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((xd.k[0] != 0) && ((xd.k[0] instanceof String) != 0)) {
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
                    v62 = ((-50) + ((v5 >> 35) & 0x7F)) + ((((-50) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = xd.k[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (xd.k[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = xd.k[0].toCharArray();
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
                        if (xd.class == 0) {
                            break;
                        }
                        if (xd.l == 0) {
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
                        if (xd.l == 0) {
                            // goto LABEL_135;
                        }
                        xd.l[(int)v6] = v50;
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

    // native EA: 0x46ef427a3db0  (()V)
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
            long v135;
            long v137;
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
            long v338;
            long v339;
            long v340;
            long v341;
            long v342;
            long v343;
            long v344;
            long v345;
            long v346;
            long v347;
            long v348;
            long v349;
            long v350;
            long v351;
            long v352;
            long v353;
            long v354;
            long v355;
            long v356;
            long v357;
            long v358;
            long v359;
            long v360;
            long v361;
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
            Object[] v467 = new Object[3];
            Object[] v470 = new Object[2];
            Object[] v472 = new Object[3];
            Object[] v474 = new Object[4];
            Object[] v476 = new Object[4];
            Object[] v478 = new Object[5];
            Object[] v510 = new Object[8];
            Object[] v543 = new Object[8];
            Object[] v546 = new Object[8];
            Object[] v549 = new Object[4];
            Object[] v550 = new Object[4];
            Object[] v551 = new Object[4];
            Object[] v552 = new Object[6];
            Object[] v554 = new Object[6];
            Object[] v555 = new Object[6];
            Object[] v556 = new Object[6];
            Object[] v557 = new Object[6];
            Object[] v558 = new Object[6];
            Object[] v559 = new Object[6];
            Object[] v560 = new Object[6];
            Object[] v561 = new Object[6];
            Object[] v562 = new Object[6];
            Object[] v563 = new Object[6];
            Object[] v564 = new Object[6];
            Object[] v565 = new Object[6];
            Object[] v566 = new Object[6];
            Object[] v567 = new Object[6];
            Object[] v568 = new Object[6];
            Object[] v569 = new Object[6];
            Object[] v570 = new Object[6];
            Object[] v571 = new Object[6];
            Object[] v572 = new Object[6];
            Object[] v573 = new Object[6];
            Object[] v574 = new Object[6];
            Object[] v575 = new Object[6];
            Object[] v576 = new Object[6];
            Object[] v577 = new Object[6];
            Object[] v578 = new Object[6];
            Object[] v579 = new Object[11];

        if (((int)(NativeSupport.raw(4683, v376))) != 0) {
            if (xd.k != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x73001F00220033);
            v376 = v35.intern();
            v37 = NewGlobalRef(v376);
            v376 = sub_46EF4360ED20(env, 4683, v37);
            if (xd.k != 0) {
                // label LABEL_7:
                xd.k[0] = v376;
                if (((int)(NativeSupport.raw(4684, v375))) != 0) {
                } else {
                    __rdtsc();
                    v39 = NativeSupport.newString(&0x6C00240018006B);
                    v375 = v39.intern();
                    v41 = NewGlobalRef(v375);
                    v375 = sub_46EF4360ED20(env, 4684, v41);
                }
                xd.k[1] = v375;
                if (((int)(NativeSupport.raw(4685, v374))) != 0) {
                } else {
                    __rdtsc();
                    v42 = NativeSupport.newString(&0x3A006B005F0031);
                    v374 = v42.intern();
                    v44 = NewGlobalRef(v374);
                    v374 = sub_46EF4360ED20(env, 4685, v44);
                }
                xd.k[2] = v374;
                if (((int)(NativeSupport.raw(4686, v373))) != 0) {
                } else {
                    __rdtsc();
                    v45 = NativeSupport.newString(&0x30003300490036);
                    v373 = v45.intern();
                    v47 = NewGlobalRef(v373);
                    v373 = sub_46EF4360ED20(env, 4686, v47);
                }
                xd.k[3] = v373;
                if (((int)(NativeSupport.raw(4687, v372))) != 0) {
                } else {
                    __rdtsc();
                    v48 = NativeSupport.newString(&0x470030002C0021);
                    v372 = v48.intern();
                    v50 = NewGlobalRef(v372);
                    v372 = sub_46EF4360ED20(env, 4687, v50);
                }
                xd.k[4] = v372;
                if (((int)(NativeSupport.raw(4688, v371))) != 0) {
                } else {
                    __rdtsc();
                    v51 = NativeSupport.newString(&0x50005F00760064);
                    v371 = v51.intern();
                    v53 = NewGlobalRef(v371);
                    v371 = sub_46EF4360ED20(env, 4688, v53);
                }
                xd.k[5] = v371;
                xd.k[6] = Integer.TYPE;
                if (((int)(NativeSupport.raw(4689, v370))) != 0) {
                    if (xd.l != 0) {
                        // goto LABEL_32;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v54 = NativeSupport.newString(stack);
                    v370 = v54.intern();
                    v56 = NewGlobalRef(v370);
                    v370 = sub_46EF4360ED20(env, 4689, v56);
                    if (xd.l != 0) {
                        // label LABEL_32:
                        xd.l[6] = v370;
                        xd.k[7] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(4690, v369))) != 0) {
                            if (xd.l != 0) {
                                // label LABEL_42:
                                xd.l[7] = v369;
                                if (((int)(NativeSupport.raw(4691, v368))) != 0) {
                                } else {
                                    __rdtsc();
                                    v60 = NativeSupport.newString(&0x4F002C0050);
                                    v368 = v60.intern();
                                    v62 = NewGlobalRef(v368);
                                    v368 = sub_46EF4360ED20(env, 4691, v62);
                                }
                                xd.k[8] = v368;
                                if (((int)(NativeSupport.raw(4692, v367))) != 0) {
                                } else {
                                    __rdtsc();
                                    v63 = NativeSupport.newString(&0x27005C000B001E);
                                    v367 = v63.intern();
                                    v65 = NewGlobalRef(v367);
                                    v367 = sub_46EF4360ED20(env, 4692, v65);
                                }
                                xd.k[9] = v367;
                                if (((int)(NativeSupport.raw(4693, v366))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v66 = NativeSupport.newString(stack);
                                    v366 = v66.intern();
                                    v68 = NewGlobalRef(v366);
                                    v366 = sub_46EF4360ED20(env, 4693, v68);
                                }
                                xd.k[10] = v366;
                                if (((int)(NativeSupport.raw(4694, v365))) != 0) {
                                } else {
                                    __rdtsc();
                                    v69 = NativeSupport.newString(&0x7C003B007B0067);
                                    v365 = v69.intern();
                                    v71 = NewGlobalRef(v365);
                                    v365 = sub_46EF4360ED20(env, 4694, v71);
                                }
                                xd.k[11] = v365;
                                if (((int)(NativeSupport.raw(4695, v364))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v72 = NativeSupport.newString(&0x6600020055002F);
                                    v364 = v72.intern();
                                    v74 = NewGlobalRef(v364);
                                    v364 = sub_46EF4360ED20(env, 4695, v74);
                                }
                                xd.k[12] = v364;
                                if (((int)(NativeSupport.raw(4696, v363))) != 0) {
                                } else {
                                    __rdtsc();
                                    v75 = NativeSupport.newString(&0x3E001100350029);
                                    v363 = v75.intern();
                                    v77 = NewGlobalRef(v363);
                                    v363 = sub_46EF4360ED20(env, 4696, v77);
                                }
                                xd.k[13] = v363;
                                if (((int)(NativeSupport.raw(4697, v362))) != 0) {
                                } else {
                                    __rdtsc();
                                    v78 = NativeSupport.newString(&0x5006F000A000B);
                                    v362 = v78.intern();
                                    v80 = NewGlobalRef(v362);
                                    v362 = sub_46EF4360ED20(env, 4697, v80);
                                }
                                xd.k[14] = v362;
                                if (((int)(NativeSupport.raw(4698, v361))) != 0) {
                                } else {
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&0x2C00010052002F);
                                    v361 = v81.intern();
                                    v83 = NewGlobalRef(v361);
                                    v361 = sub_46EF4360ED20(env, 4698, v83);
                                }
                                xd.k[15] = v361;
                                xd.k[16] = Double.TYPE;
                                if (((int)(NativeSupport.raw(4699, v360))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v92 = NativeSupport.newString(stack);
                                    v360 = v92.intern();
                                    v94 = NewGlobalRef(v360);
                                    v360 = sub_46EF4360ED20(env, 4699, v94);
                                }
                                if (xd.l != 0) {
                                    xd.l[16] = v360;
                                    if (((int)(NativeSupport.raw(4701, v359))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v96 = NativeSupport.newString(&0x6E000000420040);
                                        v359 = v96.intern();
                                        v98 = NewGlobalRef(v359);
                                        v359 = sub_46EF4360ED20(env, 4701, v98);
                                    }
                                    xd.k[17] = v359;
                                    if (((int)(NativeSupport.raw(4702, v358))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v100 = NativeSupport.newString(stack);
                                        v358 = v100.intern();
                                        v102 = NewGlobalRef(v358);
                                        v358 = sub_46EF4360ED20(env, 4702, v102);
                                    }
                                    xd.k[18] = v358;
                                    if (((int)(NativeSupport.raw(4703, v357))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v104 = NativeSupport.newString(&0x26002A001E003F);
                                        v357 = v104.intern();
                                        v106 = NewGlobalRef(v357);
                                        v357 = sub_46EF4360ED20(env, 4703, v106);
                                    }
                                    xd.k[19] = v357;
                                    if (((int)(NativeSupport.raw(4705, v356))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v108 = NativeSupport.newString(stack);
                                        v356 = v108.intern();
                                        v110 = NewGlobalRef(v356);
                                        v356 = sub_46EF4360ED20(env, 4705, v110);
                                    }
                                    xd.k[20] = v356;
                                    if (((int)(NativeSupport.raw(4706, v355))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v112 = NativeSupport.newString(&0x6C006900710033);
                                        v355 = v112.intern();
                                        v114 = NewGlobalRef(v355);
                                        v355 = sub_46EF4360ED20(env, 4706, v114);
                                    }
                                    xd.k[21] = v355;
                                    if (((int)(NativeSupport.raw(4707, v354))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v116 = NativeSupport.newString(&1048698);
                                        v354 = v116.intern();
                                        v118 = NewGlobalRef(v354);
                                        v354 = sub_46EF4360ED20(env, 4707, v118);
                                    }
                                    xd.k[22] = v354;
                                    if (((int)(NativeSupport.raw(4708, v353))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v120 = NativeSupport.newString(&0x5C003D00450073);
                                        v353 = v120.intern();
                                        v122 = NewGlobalRef(v353);
                                        v353 = sub_46EF4360ED20(env, 4708, v122);
                                    }
                                    xd.k[23] = v353;
                                    if (((int)(NativeSupport.raw(4709, v352))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v124 = NativeSupport.newString(&0x63004C0025006C);
                                        v352 = v124.intern();
                                        v126 = NewGlobalRef(v352);
                                        v352 = sub_46EF4360ED20(env, 4709, v126);
                                    }
                                    xd.k[24] = v352;
                                    xd.k[25] = Void.TYPE;
                                    if (((int)(NativeSupport.raw(4710, v351))) == 0) {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v135 = NativeSupport.newString(stack);
                                        v351 = v135.intern();
                                        v137 = NewGlobalRef(v351);
                                        v351 = sub_46EF4360ED20(env, 4710, v137);
                                    }
                                    if (xd.l != 0) {
                                        xd.l[25] = v351;
                                        xd.k[26] = Float.TYPE;
                                        if (((int)(NativeSupport.raw(4712, v350))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v146 = NativeSupport.newString(stack);
                                            v350 = v146.intern();
                                            v148 = NewGlobalRef(v350);
                                            v350 = sub_46EF4360ED20(env, 4712, v148);
                                        }
                                        if (xd.l != 0) {
                                            xd.l[26] = v350;
                                            if (((int)(NativeSupport.raw(4713, v349))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v150 = NativeSupport.newString(&0x2F004E00380070);
                                                v349 = v150.intern();
                                                v152 = NewGlobalRef(v349);
                                                v349 = sub_46EF4360ED20(env, 4713, v152);
                                            }
                                            xd.k[27] = v349;
                                            if (((int)(NativeSupport.raw(4714, v348))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v154 = NativeSupport.newString(&0x2400300037001A);
                                                v348 = v154.intern();
                                                v156 = NewGlobalRef(v348);
                                                v348 = sub_46EF4360ED20(env, 4714, v156);
                                            }
                                            xd.k[28] = v348;
                                            if (((int)(NativeSupport.raw(4716, v347))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v158 = NativeSupport.newString(&0x690034002B);
                                                v347 = v158.intern();
                                                v160 = NewGlobalRef(v347);
                                                v347 = sub_46EF4360ED20(env, 4716, v160);
                                            }
                                            xd.k[29] = v347;
                                            if (((int)(NativeSupport.raw(4717, v346))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v162 = NativeSupport.newString(stack);
                                                v346 = v162.intern();
                                                v164 = NewGlobalRef(v346);
                                                v346 = sub_46EF4360ED20(env, 4717, v164);
                                            }
                                            xd.k[30] = v346;
                                            if (((int)(NativeSupport.raw(4719, v345))) != 0) {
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
                                                v345 = v166.intern();
                                                v168 = NewGlobalRef(v345);
                                                v345 = sub_46EF4360ED20(env, 4719, v168);
                                            }
                                            xd.k[31] = v345;
                                            if (((int)(NativeSupport.raw(4720, v344))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v170 = NativeSupport.newString(stack);
                                                v344 = v170.intern();
                                                v172 = NewGlobalRef(v344);
                                                v344 = sub_46EF4360ED20(env, 4720, v172);
                                            }
                                            xd.k[32] = v344;
                                            if (((int)(NativeSupport.raw(4722, v343))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v174 = NativeSupport.newString(stack);
                                                v343 = v174.intern();
                                                v176 = NewGlobalRef(v343);
                                                v343 = sub_46EF4360ED20(env, 4722, v176);
                                            }
                                            xd.k[33] = v343;
                                            if (((int)(NativeSupport.raw(4723, v342))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v178 = NativeSupport.newString(stack);
                                                v342 = v178.intern();
                                                v180 = NewGlobalRef(v342);
                                                v342 = sub_46EF4360ED20(env, 4723, v180);
                                            }
                                            xd.k[34] = v342;
                                            if (((int)(NativeSupport.raw(4724, v341))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v182 = NativeSupport.newString(stack);
                                                v341 = v182.intern();
                                                v184 = NewGlobalRef(v341);
                                                v341 = sub_46EF4360ED20(env, 4724, v184);
                                            }
                                            xd.k[35] = v341;
                                            if (((int)(NativeSupport.raw(4725, v340))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v186 = NativeSupport.newString(stack);
                                                v340 = v186.intern();
                                                v188 = NewGlobalRef(v340);
                                                v340 = sub_46EF4360ED20(env, 4725, v188);
                                            }
                                            xd.k[36] = v340;
                                            if (((int)(NativeSupport.raw(4726, v339))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v190 = NativeSupport.newString(stack);
                                                v339 = v190.intern();
                                                v192 = NewGlobalRef(v339);
                                                v339 = sub_46EF4360ED20(env, 4726, v192);
                                            }
                                            xd.k[37] = v339;
                                            if (((int)(NativeSupport.raw(4727, v338))) != 0) {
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
                                                v338 = v194.intern();
                                                v196 = NewGlobalRef(v338);
                                                v338 = sub_46EF4360ED20(env, 4727, v196);
                                            }
                                            xd.k[38] = v338;
                                            if (((int)(NativeSupport.raw(4728, v337))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v198 = NativeSupport.newString(stack);
                                                v337 = v198.intern();
                                                v200 = NewGlobalRef(v337);
                                                v337 = sub_46EF4360ED20(env, 4728, v200);
                                            }
                                            xd.k[39] = v337;
                                            if (((int)(NativeSupport.raw(4735, v336))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v202 = NativeSupport.newString(stack);
                                                v336 = v202.intern();
                                                v204 = NewGlobalRef(v336);
                                                v336 = sub_46EF4360ED20(env, 4735, v204);
                                            }
                                            xd.k[40] = v336;
                                            if (((int)(NativeSupport.raw(4737, v335))) != 0) {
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
                                                v206 = NativeSupport.newString(&0x7E0067005C005B);
                                                v335 = v206.intern();
                                                v208 = NewGlobalRef(v335);
                                                v335 = sub_46EF4360ED20(env, 4737, v208);
                                            }
                                            xd.k[41] = v335;
                                            if (((int)(NativeSupport.raw(4739, v334))) != 0) {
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
                                                v210 = NativeSupport.newString(&0x300250027006C);
                                                v334 = v210.intern();
                                                v212 = NewGlobalRef(v334);
                                                v334 = sub_46EF4360ED20(env, 4739, v212);
                                            }
                                            xd.k[42] = v334;
                                            if (((int)(NativeSupport.raw(4742, v333))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v214 = NativeSupport.newString(stack);
                                                v333 = v214.intern();
                                                v216 = NewGlobalRef(v333);
                                                v333 = sub_46EF4360ED20(env, 4742, v216);
                                            }
                                            xd.k[43] = v333;
                                            if (((int)(NativeSupport.raw(4744, v332))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v218 = NativeSupport.newString(stack);
                                                v332 = v218.intern();
                                                v220 = NewGlobalRef(v332);
                                                v332 = sub_46EF4360ED20(env, 4744, v220);
                                            }
                                            xd.k[44] = v332;
                                            if (((int)(NativeSupport.raw(4747, v331))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v222 = NativeSupport.newString(stack);
                                                v331 = v222.intern();
                                                v224 = NewGlobalRef(v331);
                                                v331 = sub_46EF4360ED20(env, 4747, v224);
                                            }
                                            xd.k[45] = v331;
                                            if (((int)(NativeSupport.raw(4749, v330))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v226 = NativeSupport.newString(stack);
                                                v330 = v226.intern();
                                                v228 = NewGlobalRef(v330);
                                                v330 = sub_46EF4360ED20(env, 4749, v228);
                                            }
                                            xd.k[46] = v330;
                                            if (((int)(NativeSupport.raw(4752, v329))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v230 = NativeSupport.newString(stack);
                                                v329 = v230.intern();
                                                v232 = NewGlobalRef(v329);
                                                v329 = sub_46EF4360ED20(env, 4752, v232);
                                            }
                                            xd.k[47] = v329;
                                            if (((int)(NativeSupport.raw(4754, v328))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v234 = NativeSupport.newString(stack);
                                                v328 = v234.intern();
                                                v236 = NewGlobalRef(v328);
                                                v328 = sub_46EF4360ED20(env, 4754, v236);
                                            }
                                            xd.k[48] = v328;
                                            if (((int)(NativeSupport.raw(4755, v327))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v238 = NativeSupport.newString(stack);
                                                v327 = v238.intern();
                                                v240 = NewGlobalRef(v327);
                                                v327 = sub_46EF4360ED20(env, 4755, v240);
                                            }
                                            xd.k[49] = v327;
                                            if (((int)(NativeSupport.raw(4756, v326))) != 0) {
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
                                                v242 = NativeSupport.newString(&0x15007C007E0036);
                                                v326 = v242.intern();
                                                v244 = NewGlobalRef(v326);
                                                v326 = sub_46EF4360ED20(env, 4756, v244);
                                            }
                                            xd.k[50] = v326;
                                            if (((int)(NativeSupport.raw(4759, v325))) != 0) {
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
                                                v246 = NativeSupport.newString(stack);
                                                v325 = v246.intern();
                                                v248 = NewGlobalRef(v325);
                                                v325 = sub_46EF4360ED20(env, 4759, v248);
                                            }
                                            xd.k[51] = v325;
                                            if (((int)(NativeSupport.raw(4761, v324))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v250 = NativeSupport.newString(stack);
                                                v324 = v250.intern();
                                                v252 = NewGlobalRef(v324);
                                                v324 = sub_46EF4360ED20(env, 4761, v252);
                                            }
                                            xd.k[52] = v324;
                                            if (((int)(NativeSupport.raw(4762, v323))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v254 = NativeSupport.newString(stack);
                                                v323 = v254.intern();
                                                v256 = NewGlobalRef(v323);
                                                v323 = sub_46EF4360ED20(env, 4762, v256);
                                            }
                                            xd.k[53] = v323;
                                            if (((int)(NativeSupport.raw(4764, v322))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v258 = NativeSupport.newString(stack);
                                                v322 = v258.intern();
                                                v260 = NewGlobalRef(v322);
                                                v322 = sub_46EF4360ED20(env, 4764, v260);
                                            }
                                            xd.k[54] = v322;
                                            if (((int)(NativeSupport.raw(4766, v321))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v262 = NativeSupport.newString(stack);
                                                v321 = v262.intern();
                                                v264 = NewGlobalRef(v321);
                                                v321 = sub_46EF4360ED20(env, 4766, v264);
                                            }
                                            xd.k[55] = v321;
                                            if (((int)(NativeSupport.raw(4768, v320))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v266 = NativeSupport.newString(stack);
                                                v320 = v266.intern();
                                                v268 = NewGlobalRef(v320);
                                                v320 = sub_46EF4360ED20(env, 4768, v268);
                                            }
                                            xd.k[56] = v320;
                                            if (((int)(NativeSupport.raw(4770, v319))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v270 = NativeSupport.newString(stack);
                                                v319 = v270.intern();
                                                v272 = NewGlobalRef(v319);
                                                v319 = sub_46EF4360ED20(env, 4770, v272);
                                            }
                                            xd.k[57] = v319;
                                            if (((int)(NativeSupport.raw(4772, v318))) != 0) {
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
                                                v274 = NativeSupport.newString(&0x5C002E0023007F);
                                                v318 = v274.intern();
                                                v276 = NewGlobalRef(v318);
                                                v318 = sub_46EF4360ED20(env, 4772, v276);
                                            }
                                            xd.k[58] = v318;
                                            if (((int)(NativeSupport.raw(4774, v317))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v278 = NativeSupport.newString(stack);
                                                v317 = v278.intern();
                                                v280 = NewGlobalRef(v317);
                                                v317 = sub_46EF4360ED20(env, 4774, v280);
                                            }
                                            xd.k[59] = v317;
                                            if (((int)(NativeSupport.raw(4777, v316))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v282 = NativeSupport.newString(stack);
                                                v316 = v282.intern();
                                                v284 = NewGlobalRef(v316);
                                                v316 = sub_46EF4360ED20(env, 4777, v284);
                                            }
                                            xd.k[60] = v316;
                                            if (((int)(NativeSupport.raw(4779, v315))) != 0) {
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
                                                v286 = NativeSupport.newString(&0x61000C0053003E);
                                                v315 = v286.intern();
                                                v288 = NewGlobalRef(v315);
                                                v315 = sub_46EF4360ED20(env, 4779, v288);
                                            }
                                            xd.k[61] = v315;
                                            if (((int)(NativeSupport.raw(4780, v314))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v290 = NativeSupport.newString(stack);
                                                v314 = v290.intern();
                                                v292 = NewGlobalRef(v314);
                                                v314 = sub_46EF4360ED20(env, 4780, v292);
                                            }
                                            xd.k[62] = v314;
                                            if (((int)(NativeSupport.raw(4781, v313))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v294 = NativeSupport.newString(stack);
                                                v313 = v294.intern();
                                                v296 = NewGlobalRef(v313);
                                                v313 = sub_46EF4360ED20(env, 4781, v296);
                                            }
                                            xd.k[63] = v313;
                                            if (((int)(NativeSupport.raw(4782, v312))) != 0) {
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
                                                v298 = NativeSupport.newString(&0x1B00520008007D);
                                                v312 = v298.intern();
                                                v300 = NewGlobalRef(v312);
                                                v312 = sub_46EF4360ED20(env, 4782, v300);
                                            }
                                            xd.k[64] = v312;
                                            if (((int)(NativeSupport.raw(4784, v311))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v302 = NativeSupport.newString(stack);
                                                v311 = v302.intern();
                                                v304 = NewGlobalRef(v311);
                                                v311 = sub_46EF4360ED20(env, 4784, v304);
                                            }
                                            xd.k[65] = v311;
                                            if (((int)(NativeSupport.raw(4785, v310))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v306 = NativeSupport.newString(stack);
                                                v310 = v306.intern();
                                                v308 = NewGlobalRef(v310);
                                                v310 = sub_46EF4360ED20(env, 4785, v308);
                                            }
                                            xd.k[66] = v310;
                                            return;
                                        }
        }
        }
                                // label LABEL_242:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v57 = NativeSupport.newString(stack);
                            v369 = v57.intern();
                            v59 = NewGlobalRef(v369);
                            v369 = sub_46EF4360ED20(env, 4690, v59);
                            if (xd.l != 0) {
                                // goto LABEL_42;
                            }
                        }
                        // goto LABEL_242;
                    }
                }
                // goto LABEL_242;
            }
        }
        // goto LABEL_242;
    }

    // native EA: 0x46ef427aac80  ((JJ)Ljava/lang/Class;)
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

        v53 = xd.a(arg0);
        v54 = v53;
        if (xd.k == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= xd.k.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((xd.k[0] == 0) || (v15 = xd.k[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((xd.k[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (xd.class == 0) {
            // goto LABEL_41;
        }
        if (xd.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (xd.l == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, xd.class, xd.l);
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
        if (xd.class == 0) {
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
        if (xd.class == 0) {
            // goto LABEL_41;
        }
        if (xd.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, xd.class, xd.k);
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

    // native EA: 0x46ef427ab460  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef427ab8e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (xd.class == 0) {
            // goto LABEL_4;
        }
        if (xd.a == 0) {
            // goto LABEL_4;
        }
        v30 = xd.a(arg0);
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
                if (xd.class == 0) {
                    // goto LABEL_4;
                }
                if (xd.b == 0) {
                    // goto LABEL_4;
                }
                v30 = xd.b(v30);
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

    // native EA: 0x46ef427abcc0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (xd.class == 0) {
            // goto LABEL_4;
        }
        if (xd.a == 0) {
            // goto LABEL_4;
        }
        v150 = xd.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xd.k == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (xd.k == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= xd.k.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (xd.k[0] != 0) {
            v16 = xd.k[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (xd.l == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (xd.l == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < xd.l.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (xd.l[0] != 0) {
                        v150 = xd.l[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (xd.l[0] != 0) {
                            v150 = xd.l[0].substring(v151);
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
                            if (xd.class == 0) {
                                // goto LABEL_4;
                            }
                            if (xd.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = xd.b(v150);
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
                            if (xd.l[0] != 0) {
                                v150 = xd.l[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (xd.l[0] != 0) {
                                    v150 = xd.l[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (xd.l[0] != 0) {
                                        v150 = xd.l[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = xd.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (xd.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = xd.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (xd.k == 0) {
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
                                                if (xd.k == 0) {
                                                    // goto LABEL_182;
                                                }
                                                xd.k[(int)v151] = v124;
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
                                                        if (xd.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (xd.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = xd.b(v150);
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
                                            if (xd.l[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = xd.l[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(4700, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 4700, v94);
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
                                                if (((int)(NativeSupport.raw(4704, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 4704, v148);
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
                                            if (xd.l[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = xd.l[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = xd.l[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (xd.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (xd.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = xd.b(&0x4BD7594A0C462);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = xd.l[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (xd.class == 0) {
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
        v108 = xd.k[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (xd.k[0] == 0) {
            // goto LABEL_182;
        }
        v150 = xd.k[0].getKey();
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

    // native EA: 0x46ef427adca0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef427ae420  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (xd.class == 0) {
            // goto LABEL_4;
        }
        if (xd.a == 0) {
            // goto LABEL_4;
        }
        v37 = xd.a(arg0);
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
                if (xd.class == 0) {
                    // goto LABEL_4;
                }
                if (xd.b == 0) {
                    // goto LABEL_4;
                }
                v37 = xd.b(v37);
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

    // native EA: 0x46ef427ae880  ((JJ)Ljava/lang/reflect/Method;)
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

        if (xd.class == 0) {
            // goto LABEL_4;
        }
        if (xd.a == 0) {
            // goto LABEL_4;
        }
        v315 = xd.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xd.k == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (xd.k == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= xd.k.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((xd.k[0] == 0) || (v16 = xd.k[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = xd.k[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (xd.k[0] != 0) {
                v315 = xd.k[0].getKey();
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
        if (xd.class == 0) {
            // goto LABEL_4;
        }
        if (xd.b == 0) {
            // goto LABEL_4;
        }
        v315 = xd.b(v315);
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
                if (xd.class == 0) {
                    // goto LABEL_4;
                }
                if (xd.b == 0) {
                    // goto LABEL_4;
                }
                v315 = xd.b(v315);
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
        if (xd.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (xd.a == 0) {
                // goto LABEL_4;
            }
            v315 = xd.a(&AbstractMap.SimpleImmutableEntry.l[0]);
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
            if (((int)(NativeSupport.raw(4711, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 4711, v105);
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
                v315 = xd.b(&0x4BD7594A0C462);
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
                            if (xd.class == 0) {
                                // goto LABEL_4;
                            }
                            if (xd.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = xd.b(v315);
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
                        if (xd.k == 0) {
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
                        if (xd.k == 0) {
                            // goto LABEL_289;
                        }
                        xd.k[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(4715, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 4715, v172);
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
                        if (((int)(NativeSupport.raw(4718, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 4718, v197);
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
                        if (xd.k[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = xd.k[0].getName();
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
                        if (xd.k[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = xd.k[0].getName();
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
                                if (((int)(NativeSupport.raw(4721, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 4721, v223);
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
                        if (xd.class == 0) {
                            // goto LABEL_4;
                        }
                        if (xd.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = xd.b(&0x4BD7594A0C462);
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
            if (xd.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.k == 0) {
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
        if (Class.k == 0) {
            // goto LABEL_289;
        }
        Class.k[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef427b1da0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 65)) > 0x2D) || (, !(_bittest64(&0x200200000001, (int)(v139 - 65))))) {
            if (((int)v139) != 239) {
                if (xd.class == 0) {
                    // goto LABEL_19;
                }
                if (xd.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (xd.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, xd.class, xd.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (xd.k == 0) {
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
                v139 = NativeSupport.raw(a1, xd.class, xd.k);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (xd.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, xd.class, xd.a, arg4);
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
                                    if (v139 == 199) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 206) {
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
        if (xd.class == 0) {
            // goto LABEL_19;
        }
        if (xd.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, xd.class, xd.c, arg4);
        v20 = env;
        if (xd.k == 0) {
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
        v139 = NativeSupport.raw(a1, xd.class, xd.k);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (xd.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, xd.class, xd.a, arg4);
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
                            case 239:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 110:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 65:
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
        if (((int)(NativeSupport.raw(4731, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 4731, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(4733, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 4733, v111);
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
        if (((int)(NativeSupport.raw(4734, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 4734, v114);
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

    // native EA: 0x46ef427b3bb0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = xd.a(arg0);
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

    // native EA: 0x46ef427b4230  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (xd.class == 0) {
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
        if (xd.class == 0) {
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
        if (((int)(NativeSupport.raw(4729, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 4729, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(4730, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 4730, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(4732, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 4732, v79);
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
            super.<init>(v86, xd.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef427b53e0  (()V)
    // lift confidence: low
    private static void _427ccf3372e6d3f21f8388526555baa6() {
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
            long v88;
            long v93;
            long v94;
            long v96;
            long v101;
            long v102;
            long v104;
            long v108;
            long v111;
            int v112;
            long v116;
            int v117;
            long v125;
            long v130;
            long v132;
            long v133;
            long v135;
            long v146;
            long v147;
            long v149;
            long v153;
            long v155;
            long v157;
            long v159;
            long v161;
            long v163;
            long v165;
            long v167;
            long v169;
            int v170;
            int v179;
            int v184;
            int v186;
            int v188;
            long v190;
            int v191;
            long v193;
            int v194;
            long v196;
            int v197;
            long v199;
            int v200;
            int v202;
            int v206;
            long v207;
            int v208;
            long v209;
            int v210;
            long v211;
            int v212;
            long v213;
            int v214;
            long v215;
            int v216;
            long v217;
            int v218;
            long v219;
            int v220;
            long v221;
            int v226;
            long v233;
            long v238;
            long v240;
            long v242;
            long v243;
            long v245;
            long v248;
            long v250;
            long v252;
            long v254;
            long v256;
            long v258;
            long v260;
            long v262;
            int v266;
            int v269;
            long v278;
            long v285;
            long v286;
            long v287;
            long v288;
            long v292;
            long v293;
            long v306;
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
            int v365;
            int v368;
            Object[] v369 = new Object[2];
            Object[] v371 = new Object[2];
            Object[] v373 = new Object[2];
            Object[] v375 = new Object[2];
            Object[] v376 = new Object[4];
            Object[] v378 = new Object[4];
            Object[] v379 = new Object[6];
            Object[] v380 = new Object[105];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v285 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v285 == 0) {
            // goto LABEL_317;
        }
        v285 = v285.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Dy == 0) {
            // goto LABEL_4;
        }
        v285 = odd.Dy(v285);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xd.class == 0) {
            // goto LABEL_4;
        }
        if (xd.a == 0) {
            // goto LABEL_4;
        }
        xd.a = v285;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v285 = 67;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v285 = new Object[(int)v285];
        if (v285 == 0) {
            // goto LABEL_4;
        }
        if (xd.k == 0) {
            // goto LABEL_4;
        }
        xd.k = v285;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v285 = 67;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v285 = new String[(int)v285];
        if (v285 == 0) {
            // goto LABEL_4;
        }
        if (xd.l == 0) {
            // goto LABEL_4;
        }
        xd.l = v285;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xd.a == 0) {
            // goto LABEL_4;
        }
        xd.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xd.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v23 = xd.a ^ 0x7A1B7FA81E9A;
        if (((int)(NativeSupport.raw(4740, v318))) != 0) {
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
            v318 = v42.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v44 = NewGlobalRef(v318);
            v24 = sub_46EF4360ED20(env, 4740, v44);
        }
        v285 = Cipher.getInstance(v24);
        v286 = (int)(((int)(v285 >>> 32)) >>> 32);
        v286 = 2;
        if (((int)(NativeSupport.raw(4743, v317))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v317 = v45.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v47 = NewGlobalRef(v317);
            v29 = sub_46EF4360ED20(env, 4743, v47);
        }
        v287.m256i_i64[0] = v29;
        v287.m256i_i64[0] = SecretKeyFactory.getInstance(v287);
        v287.m256i_i32[2] = 8;
        v33 = new byte[8];
        v287.m256i_i64[1] = v33;
        if (v33 != 0) {
            v287.m256i_i64[2] = v33;
            v287.m256i_i32[6] = 0;
            v35 = HIBYTE(xd.a);
            v288 = (int)(((int)(v35 >>> 32)) >>> 32);
            v306 = (byte)v35;
            v288 = (byte)v35;
            if ((v287.m256i_i32[6] >= v33.length) || (v287.m256i_i32[6] < 0)) {
                // goto LABEL_305;
            }
            NativeSupport.setByteArrayRegion(v33, v287.m256i_u32[6], 1, v288);
            do {
                v287.m256i_i64[2] = v287.m256i_i64[1];
                v287.m256i_i32[6] = 1;
                v288 = (int)((byte)(((long)(v23 << 8)) >> 56));
                if (v287.m256i_i64[1] == 0) {
                    // goto LABEL_317;
                }
                v52 = v287.m256i_i64[1].length;
                if ((v287.m256i_i32[6] >= v52) || (v287.m256i_i32[6] < 0)) {
                    // goto LABEL_305;
                }
                NativeSupport.setByteArrayRegion(v287.m256i_i64[1], v287.m256i_u32[6], 1, v288);
                if (0 >= 0xFF) {
                    v368 = *v287.m256i_i8;
                    *v287.m256i_i8 = v368;
                } else {
                    v49 = 0 + 1;
                }
                v287.m256i_i32[4] = ++v39;
                v287.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v287.m256i_i64[2] = new DESKeySpec();
            if (v287.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v287.m256i_u64[2]) = *(v287.m256i_u64[1]);
            v287.m256i_i64[1] = v287.m256i_i64[3];
            v287.m256i_i64[2] = v287.m256i_i64[3];
            v287.m256i_i64[3] = v287.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v287.m256i_i64[2] == 0) {
                // goto LABEL_317;
            }
            super.<init>(v287.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v287.m256i_i64[0] == 0) {
                // goto LABEL_317;
            }
            v287.m256i_i64[0] = v287.m256i_i64[0].generateSecret(v287.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v59 = new IvParameterSpec();
            v287.m256i_i64[1] = v59;
            if (v59 == 0) {
                // goto LABEL_4;
            }
            v287.m256i_i64[2] = v59;
            v287.m256i_i32[6] = 8;
            v287.m256i_i64[3] = new byte[8];
            if (v287.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v287.m256i_i64[2] == 0) {
                // goto LABEL_317;
            }
            super.<init>(v287.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v285 == 0) {
                // goto LABEL_317;
            }
            v285.init(v286);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(4746, v316))) != 0) {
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
                v316 = v77.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v79 = NewGlobalRef(v316);
                v64 = sub_46EF4360ED20(env, 4746, v79);
            }
            v286 = -1;
            if (((int)(NativeSupport.raw(4748, v315))) != 0) {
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
                v315 = v80.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v82 = NewGlobalRef(v315);
                v65 = sub_46EF4360ED20(env, 4748, v82);
            }
            v287.m256i_i64[0] = v65;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.getBytes == 0) {
                // goto LABEL_4;
            }
            if (v64 == 0) {
                // goto LABEL_317;
            }
            v286 = v64.getBytes(v287);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v287.m256i_i64[0] = v286;
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.doFinal == 0) {
                // goto LABEL_4;
            }
            if (v285 == 0) {
                // goto LABEL_317;
            }
            v286 = v285.doFinal(v287);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (xd.class == 0) {
                // goto LABEL_4;
            }
            if (xd.a == 0) {
                // goto LABEL_4;
            }
            v286 = xd.a(v286);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            if (v286 == 0) {
                // goto LABEL_317;
            }
            v286 = v286.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v49 == 255) {
            } else {
                v76 = v49 + 1;
            }
            if (xd.class == 0) {
                // goto LABEL_4;
            }
            if (xd.b == 0) {
                // goto LABEL_4;
            }
            xd.b = v286;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (HashMap.class == 0) {
                // goto LABEL_4;
            }
            v88 = new HashMap();
            if (v88 == 0) {
                // goto LABEL_4;
            }
            v287.m256i_i32[0] = 13;
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v88 == 0) {
                // goto LABEL_317;
            }
            super.<init>(v287);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (xd.class == 0) {
                // goto LABEL_4;
            }
            if (xd.h == 0) {
                // goto LABEL_4;
            }
            xd.h = v88;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(4750, v314))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v94 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v314 = v94.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v96 = NewGlobalRef(v314);
                v93 = sub_46EF4360ED20(env, 4750, v96);
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (Cipher.getInstance == 0) {
                // goto LABEL_4;
            }
            v285 = Cipher.getInstance(v93);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v286 = (int)(((int)(v285 >>> 32)) >>> 32);
            v286 = 2;
            if (((int)(NativeSupport.raw(4751, v313))) != 0) {
            } else {
                __rdtsc();
                v102 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v313 = v102.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v104 = NewGlobalRef(v313);
                v101 = sub_46EF4360ED20(env, 4751, v104);
            }
            v287.m256i_i64[0] = v101;
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.getInstance == 0) {
                // goto LABEL_4;
            }
            v287.m256i_i64[0] = SecretKeyFactory.getInstance(v287);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v287.m256i_i32[2] = 8;
            v108 = new byte[8];
            v287.m256i_i64[1] = v108;
            if (v108 == 0) {
                // goto LABEL_4;
            }
            v287.m256i_i64[2] = v108;
            v287.m256i_i32[6] = 0;
            v288 = __PAIR64__((int)(v35 >>> 32), v306);
            if ((v287.m256i_i32[6] >= v108.length) || (v287.m256i_i32[6] < 0)) {
                // label LABEL_305:
                // goto LABEL_318;
            }
            NativeSupport.setByteArrayRegion(v108, v287.m256i_u32[6], 1, v288);
            do {
                v287.m256i_i64[2] = v287.m256i_i64[1];
                v287.m256i_i32[6] = 1;
                v116 = ((long)(v23 << 8)) >> 56;
                v288 = (int)(((int)(v116 >>> 32)) >>> 32);
                v288 = (byte)v116;
                if (v287.m256i_i64[1] == 0) {
                    // goto LABEL_317;
                }
                v117 = v287.m256i_i64[1].length;
                if ((v287.m256i_i32[6] >= v117) || (v287.m256i_i32[6] < 0)) {
                    // goto LABEL_305;
                }
                NativeSupport.setByteArrayRegion(v287.m256i_i64[1], v287.m256i_u32[6], 1, v288);
                if (v76 >= 0xFF) {
                    v365 = *v287.m256i_i8;
                    *v287.m256i_i8 = v365;
                } else {
                    ++v76;
                }
                v287.m256i_i32[4] = ++v112;
                v287.m256i_i32[6] = 8;
                v111 = 8 + 8;
                v292 = 0;
            } while (v111 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v287.m256i_i64[2] = new DESKeySpec();
            if (v287.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v287.m256i_u64[2]) = *(v287.m256i_u64[1]);
            v287.m256i_i64[1] = v287.m256i_i64[3];
            v287.m256i_i64[2] = v287.m256i_i64[3];
            v287.m256i_i64[3] = v287.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v287.m256i_i64[2] == 0) {
                // goto LABEL_317;
            }
            super.<init>(v287.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v287.m256i_i64[0] == 0) {
                // goto LABEL_317;
            }
            v287.m256i_i64[0] = v287.m256i_i64[0].generateSecret(v287.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v125 = new IvParameterSpec();
            v287.m256i_i64[1] = v125;
            if (v125 == 0) {
                // goto LABEL_4;
            }
            v287.m256i_i64[2] = v125;
            v287.m256i_i32[6] = 8;
            v287.m256i_i64[3] = new byte[8];
            if (v287.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v287.m256i_i64[2] == 0) {
                // goto LABEL_317;
            }
            super.<init>(v287.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v285 == 0) {
                // goto LABEL_317;
            }
            v285.init(v286);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v285 = 50;
            v130 = new long[50];
            if (v130 == 0) {
                // goto LABEL_4;
            }
            v285 = 0;
            if (((int)(NativeSupport.raw(4753, v312))) != 0) {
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
                v133 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v312 = v133.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v135 = NewGlobalRef(v312);
                v132 = sub_46EF4360ED20(env, 4753, v135);
            }
            v285 = sub_46EF4360F510(env, v132);
            v286 = 0;
            v287.m256i_i32[0] = 8;
            // label LABEL_178:
            v293 = v285;
            v292 = 8;
            if (v132 == 0) {
                // goto LABEL_317;
            }
            v285 = v132.substring(v286);
            if (((int)(NativeSupport.raw(4771, v311))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v147 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v311 = v147.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v149 = NewGlobalRef(v311);
                v146 = sub_46EF4360ED20(env, 4771, v149);
            }
            if (v285 != 0) {
                v285 = v285.getBytes(v146);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v286 = 0;
                v287.m256i_i64[0] = v285;
                v287.m256i_i32[2] = 0;
                if (v285 != 0) {
                    if ((v287.m256i_i32[2] < v285.length) && (v287.m256i_i32[2] >= 0)) {
                        v153 = GetPrimitiveArrayCritical(v285, 0);
                        v287.m256i_i32[0] = *(v153 + v287.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v285, v153, 2);
                        v287.m256i_i64[0] = ((long)v287.m256i_u32[0]) << 56;
                        v287.m256i_i64[1] = v285;
                        v287.m256i_i32[4] = 1;
                        if ((v287.m256i_i32[4] < v285.length) && (v287.m256i_i32[4] >= 0)) {
                            v155 = GetPrimitiveArrayCritical(v285, 0);
                            v287.m256i_i32[2] = *(v155 + v287.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v285, v155, 2);
                            v287.m256i_i64[2] = 2;
                            v287.m256i_i64[0] = ((long)v287.m256i_u8[8]) << 48;
                            v287.m256i_i64[1] = v285;
                            if ((v287.m256i_i32[4] < v285.length) && (v287.m256i_i32[4] >= 0)) {
                                v157 = GetPrimitiveArrayCritical(v285, 0);
                                v287.m256i_i32[2] = *(v157 + v287.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v285, v157, 2);
                                v287.m256i_i64[2] = 3;
                                v287.m256i_i64[0] = ((long)v287.m256i_u8[8]) << 40;
                                v287.m256i_i64[1] = v285;
                                if ((v287.m256i_i32[4] < v285.length) && (v287.m256i_i32[4] >= 0)) {
                                    v159 = GetPrimitiveArrayCritical(v285, 0);
                                    v287.m256i_i32[2] = *(v159 + v287.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v285, v159, 2);
                                    v287.m256i_i64[2] = 4;
                                    v287.m256i_i64[0] = ((long)v287.m256i_u8[8]) << 32;
                                    v287.m256i_i64[1] = v285;
                                    if ((v287.m256i_i32[4] < v285.length) && (v287.m256i_i32[4] >= 0)) {
                                        v161 = GetPrimitiveArrayCritical(v285, 0);
                                        v287.m256i_i32[2] = *(v161 + v287.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v285, v161, 2);
                                        v287.m256i_i64[2] = 5;
                                        v287.m256i_i64[0] = (int)(v287.m256i_i32[2] << 24);
                                        v287.m256i_i64[1] = v285;
                                        if ((v287.m256i_i32[4] < v285.length) && (v287.m256i_i32[4] >= 0)) {
                                            v163 = GetPrimitiveArrayCritical(v285, 0);
                                            v287.m256i_i32[2] = *(v163 + v287.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v285, v163, 2);
                                            v287.m256i_i64[2] = 6;
                                            v287.m256i_i64[0] = v287.m256i_u8[8] << 16;
                                            v287.m256i_i64[1] = v285;
                                            if ((v287.m256i_i32[4] < v285.length) && (v287.m256i_i32[4] >= 0)) {
                                                v165 = GetPrimitiveArrayCritical(v285, 0);
                                                v287.m256i_i32[2] = *(v165 + v287.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v285, v165, 2);
                                                v287.m256i_i64[2] = 7;
                                                v287.m256i_i64[0] = (int)(v287.m256i_i16[4] << 8);
                                                v287.m256i_i64[1] = v285;
                                                if ((v287.m256i_i32[4] < v285.length) && (v287.m256i_i32[4] >= 0)) {
                                                    v167 = GetPrimitiveArrayCritical(v285, 0);
                                                    v287.m256i_i32[2] = *(v167 + v287.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v285, v167, 2);
                                                    v287.m256i_i64[0] = v287.m256i_u8[8];
                                                    v287.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v287.m256i_u64[1]) = *v287.m256i_i8;
                                                    v287.m256i_i64[0] = v287.m256i_i64[2];
                                                    v287.m256i_i32[2] = 8;
                                                    v169 = new byte[8];
                                                    v287.m256i_i64[1] = v169;
                                                    if (v169 != 0) {
                                                        v170 = 0 + 1;
                                                        while (1) {
                                                            v306 = v292;
                                                            v293 = v293;
                                                            v287.m256i_i64[2] = v169;
                                                            v287.m256i_i32[6] = 0;
                                                            v288 = (int)(SHIBYTE(v287.m256i_i64[1]));
                                                            v184 = jni_558(env);
                                                            if (v287.m256i_i32[6] >= v184) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v169, v287.m256i_u32[6], 1, v288, String.class);
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v287.m256i_i32[6] = 1;
                                                            v288 = (int)(SBYTE6(v287.m256i_i64[1]));
                                                            v186 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[6] >= v186) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v287.m256i_i64[1], v287.m256i_u32[6], 1, v288);
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v287.m256i_i32[6] = 2;
                                                            v288 = (int)(SBYTE5(v287.m256i_i64[1]));
                                                            v188 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[6] >= v188) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v287.m256i_i64[1], v287.m256i_u32[6], 1, v288);
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v287.m256i_i32[6] = 3;
                                                            v190 = (int)(v287.m256i_i64[1] >>> 32);
                                                            v190 = SBYTE4(v287.m256i_i64[1]);
                                                            v191 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[6] >= v191) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v287.m256i_i64[1], v287.m256i_u32[6], 1, v190);
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v287.m256i_i32[6] = 4;
                                                            v193 = v287.m256i_i64[1] >> 24;
                                                            v193 = SBYTE3(v287.m256i_i64[1]);
                                                            v194 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[6] >= v194) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v287.m256i_i64[1], v287.m256i_u32[6], 1, v193);
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v287.m256i_i32[6] = 5;
                                                            v196 = v287.m256i_i64[1] >> 16;
                                                            v196 = SBYTE2(v287.m256i_i64[1]);
                                                            v197 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[6] >= v197) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v287.m256i_i64[1], v287.m256i_u32[6], 1, v196);
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v287.m256i_i32[6] = 6;
                                                            v199 = v287.m256i_i64[1] >> 8;
                                                            v199 = SBYTE1(v287.m256i_i64[1]);
                                                            v200 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[6] >= v200) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v287.m256i_i64[1], v287.m256i_u32[6], 1, v199);
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v287.m256i_i32[6] = 7;
                                                            v288 = (int)(((int)(v287.m256i_i64[1] >>> 32)) >>> 32);
                                                            v288 = (byte)v287.m256i_i64[1];
                                                            v202 = v287.m256i_i64[1].length;
                                                            if ((v287.m256i_i32[6] >= v202) || (v287.m256i_i32[6] < 0)) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v287.m256i_i64[1], v287.m256i_u32[6], 1, v288);
                                                            v287.m256i_i64[1] = v285;
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v287.m256i_i64[1] == 0) {
                                                                // goto LABEL_317;
                                                            }
                                                            v287.m256i_i64[1] = v287.m256i_i64[1].doFinal(v287.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v287.m256i_i32[4] = 0;
                                                            if (v287.m256i_i64[1] == 0) {
                                                                // goto LABEL_317;
                                                            }
                                                            v206 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[4] >= v206) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v207 = GetPrimitiveArrayCritical(v287.m256i_i64[1], 0);
                                                            v287.m256i_i32[2] = *(v207 + v287.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v287.m256i_i64[1], v207, 2);
                                                            v287.m256i_i64[1] = ((long)v287.m256i_u32[2]) << 56;
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v287.m256i_i32[6] = 1;
                                                            v208 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[6] >= v208) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v209 = GetPrimitiveArrayCritical(v287.m256i_i64[1], 0);
                                                            v287.m256i_i32[4] = *(v209 + v287.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v287.m256i_i64[1], v209, 2);
                                                            v287.m256i_i64[3] = 2;
                                                            v287.m256i_i64[1] = ((long)v287.m256i_u8[16]) << 48;
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v210 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[6] >= v210) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v211 = GetPrimitiveArrayCritical(v287.m256i_i64[1], 0);
                                                            v287.m256i_i32[4] = *(v211 + v287.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v287.m256i_i64[1], v211, 2);
                                                            v287.m256i_i64[3] = 3;
                                                            v287.m256i_i64[1] = ((long)v287.m256i_u8[16]) << 40;
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v212 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[6] >= v212) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v213 = GetPrimitiveArrayCritical(v287.m256i_i64[1], 0);
                                                            v287.m256i_i32[4] = *(v213 + v287.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v287.m256i_i64[1], v213, 2);
                                                            v287.m256i_i64[3] = 4;
                                                            v287.m256i_i64[1] = ((long)v287.m256i_u8[16]) << 32;
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v214 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[6] >= v214) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v215 = GetPrimitiveArrayCritical(v287.m256i_i64[1], 0);
                                                            v287.m256i_i32[4] = *(v215 + v287.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v287.m256i_i64[1], v215, 2);
                                                            v287.m256i_i64[3] = 5;
                                                            v287.m256i_i64[1] = (int)(v287.m256i_i32[4] << 24);
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v216 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[6] >= v216) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v217 = GetPrimitiveArrayCritical(v287.m256i_i64[1], 0);
                                                            v287.m256i_i32[4] = *(v217 + v287.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v287.m256i_i64[1], v217, 2);
                                                            v287.m256i_i64[3] = 6;
                                                            v287.m256i_i64[1] = v287.m256i_u8[16] << 16;
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v218 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[6] >= v218) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v219 = GetPrimitiveArrayCritical(v287.m256i_i64[1], 0);
                                                            v287.m256i_i32[4] = *(v219 + v287.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v287.m256i_i64[1], v219, 2);
                                                            v287.m256i_i64[3] = 7;
                                                            v287.m256i_i64[1] = (int)(v287.m256i_i16[8] << 8);
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v220 = v287.m256i_i64[1].length;
                                                            if ((v287.m256i_i32[6] >= v220) || (v287.m256i_i32[6] < 0)) {
                                                                // goto LABEL_305;
                                                            }
                                                            v221 = GetPrimitiveArrayCritical(v287.m256i_i64[1], 0);
                                                            v287.m256i_i32[4] = *(v221 + v287.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v287.m256i_i64[1], v221, 2);
                                                            v287.m256i_i64[3] = 255;
                                                            v287.m256i_i64[1] = v287.m256i_u8[16];
                                                            *(v287.m256i_u64[1]) = *v287.m256i_i8;
                                                            v287.m256i_i64[0] = v287.m256i_i64[2];
                                                            if (v292 >= 0xFF) {
                                                            } else {
                                                                v226 = v292 + 1;
                                                            }
                                                            if (v287.m256i_i32[2] != 0) {
                                                                if (v130 == 0) {
                                                                    // goto LABEL_317;
                                                                }
                                                                if ((((int)v286) >= v130.length) || (((int)v286) < 0)) {
                                                                    // goto LABEL_305;
                                                                }
                                                                SetLongArrayRegion(v130, (int)v286, 1, v287.m256i_i64[0], Cipher.class);
                                                                v285 = v306;
                                                                v286 = v293;
                                                                if (((int)v306) < ((int)v293)) {
                                                                    if (v226 == 255) {
                                                                    } else {
                                                                        v266 = v226 + 1;
                                                                    }
                                                                    v286 = v306;
                                                                    v269 = v306 + 8;
                                                                    v287.m256i_i32[0] = v306 + 8;
                                                                    // goto LABEL_178;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(4775, v310))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v238 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v310 = v238.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v240 = NewGlobalRef(v310);
                                                                    v233 = sub_46EF4360ED20(env, 4775, v240);
                                                                }
                                                                v285 = sub_46EF4360F510(env, v233);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v285 == 0) {
                                                                    // goto LABEL_317;
                                                                }
                                                                if ((((int)v233) >= v285.length) || (((int)v233) < 0)) {
                                                                    // goto LABEL_305;
                                                                }
                                                                SetLongArrayRegion(v130, (int)v233, 1, v287.m256i_i64[0], String.class);
                                                                v285 = v306;
                                                                v286 = v293;
                                                                if (((int)v306) >= ((int)v293)) {
                                                                    xd.c = v130;
                                                                    v278 = new ConcurrentHashMap();
                                                                    if (v278 != 0) {
                                                                        if (v278 == 0) {
                                                                            // goto LABEL_317;
                                                                        }
                                                                        super.<init>();
                                                                        xd.d = v278;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v226 == 255) {
                                                                    // goto LABEL_269;
                                                                }
                                                                ++v226;
                                                            }
                                                            // label LABEL_269:
                                                            v292 = 0;
                                                            v293 = v293;
                                                            v286 = v306;
                                                            v179 = v306 + 8;
                                                            v287.m256i_i32[0] = v179;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v132 == 0) {
                                                                // goto LABEL_317;
                                                            }
                                                            v285 = v132.substring(v286);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(4778, v309))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v243 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v309 = v243.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v245 = NewGlobalRef(v309);
                                                                v242 = sub_46EF4360ED20(env, 4778, v245);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v285 == 0) {
                                                                // goto LABEL_317;
                                                            }
                                                            v285 = v285.getBytes(v242);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v286 = v170;
                                                            v287.m256i_i64[0] = v285;
                                                            v287.m256i_i32[2] = 0;
                                                            if (v285 == 0) {
                                                                // goto LABEL_317;
                                                            }
                                                            if (v287.m256i_i32[2] >= v285.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[2] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v248 = GetPrimitiveArrayCritical(v285, 0);
                                                            v287.m256i_i32[0] = *(v248 + v287.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v285, v248, 2);
                                                            v287.m256i_i64[0] = ((long)v287.m256i_u32[0]) << 56;
                                                            v287.m256i_i64[1] = v285;
                                                            v287.m256i_i32[4] = 1;
                                                            if (v287.m256i_i32[4] >= v285.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v250 = GetPrimitiveArrayCritical(v285, 0);
                                                            v287.m256i_i32[2] = *(v250 + v287.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v285, v250, 2);
                                                            v287.m256i_i64[2] = 2;
                                                            v287.m256i_i64[0] = ((long)v287.m256i_u8[8]) << 48;
                                                            v287.m256i_i64[1] = v285;
                                                            if (v287.m256i_i32[4] >= v285.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v252 = GetPrimitiveArrayCritical(v285, 0);
                                                            v287.m256i_i32[2] = *(v252 + v287.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v285, v252, 2);
                                                            v287.m256i_i64[2] = 3;
                                                            v287.m256i_i64[0] = ((long)v287.m256i_u8[8]) << 40;
                                                            v287.m256i_i64[1] = v285;
                                                            if (v287.m256i_i32[4] >= v285.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v254 = GetPrimitiveArrayCritical(v285, 0);
                                                            v287.m256i_i32[2] = *(v254 + v287.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v285, v254, 2);
                                                            v287.m256i_i64[2] = 4;
                                                            v287.m256i_i64[0] = ((long)v287.m256i_u8[8]) << 32;
                                                            v287.m256i_i64[1] = v285;
                                                            if (v287.m256i_i32[4] >= v285.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v256 = GetPrimitiveArrayCritical(v285, 0);
                                                            v287.m256i_i32[2] = *(v256 + v287.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v285, v256, 2);
                                                            v287.m256i_i64[2] = 5;
                                                            v287.m256i_i64[0] = (int)(v287.m256i_i32[2] << 24);
                                                            v287.m256i_i64[1] = v285;
                                                            if (v287.m256i_i32[4] >= v285.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v258 = GetPrimitiveArrayCritical(v285, 0);
                                                            v287.m256i_i32[2] = *(v258 + v287.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v285, v258, 2);
                                                            v287.m256i_i64[2] = 6;
                                                            v287.m256i_i64[0] = v287.m256i_u8[8] << 16;
                                                            v287.m256i_i64[1] = v285;
                                                            if (v287.m256i_i32[4] >= v285.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v260 = GetPrimitiveArrayCritical(v285, 0);
                                                            v287.m256i_i32[2] = *(v260 + v287.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v285, v260, 2);
                                                            v287.m256i_i64[2] = 7;
                                                            v287.m256i_i64[0] = (int)(v287.m256i_i16[4] << 8);
                                                            v287.m256i_i64[1] = v285;
                                                            if ((v287.m256i_i32[4] >= v285.length) || (v287.m256i_i32[4] < 0)) {
                                                                // goto LABEL_305;
                                                            }
                                                            v262 = GetPrimitiveArrayCritical(v285, 0);
                                                            v287.m256i_i32[2] = *(v262 + v287.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v285, v262, 2);
                                                            *v287.m256i_i8 = v287.m256i_u8[8] | ((int)v287.m256i_u64[0]);
                                                            *(v287.m256i_u64[1]) = *v287.m256i_i8;
                                                            v287.m256i_i64[0] = v287.m256i_i64[2];
                                                            v287.m256i_i32[2] = 8;
                                                            v287.m256i_i64[1] = new byte[8];
                                                            v170 = v170 + 1;
                                                            if (v287.m256i_i64[1] == 0) {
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
